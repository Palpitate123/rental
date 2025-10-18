<template>
  <el-dialog
      title="房屋信息分布地图"
      :visible.sync="dialogVisible"
      width="80%"
      top="5vh"
      @opened="initMap"
      @closed="destroyMap">
    <div class="map-container">
      <div
          id="amap-container"
          style="width:100%;height:600px;position:relative"
          v-loading="loading"
          element-loading-text="地图加载中..."
          element-loading-spinner="el-icon-loading"
          element-loading-background="rgba(255, 255, 255, 0.8)">

        <!-- 加载失败提示 -->
        <div v-if="loadError" class="load-error">
          <i class="el-icon-error"></i>
          <p>地图加载失败，请<a href="javascript:;" @click="retryLoad">重试</a></p>
        </div>
      </div>
    </div>
  </el-dialog>
</template>

<script>
// 高德地图SDK加载器
const AMapLoader = {
  load: (key) => new Promise((resolve) => {
    if (window.AMap) return resolve(window.AMap)
    const script = document.createElement('script')
    script.src = `https://webapi.amap.com/maps?v=2.0&key=${key}&plugin=AMap.Geocoder`
    script.onload = () => resolve(window.AMap)
    document.head.appendChild(script)
  })
}

export default {
  props: {
    visible: Boolean,
    plotList: Array // 小区数据格式：[{id,name,lng,lat,rentCount}]
  },
  data() {
    return {
      dialogVisible: false,
      loading: false,
      loadError: false,
      map: null,
      markers: [],
      infoWindows: []
    }
  },
  watch: {
    // 监听父组件visible变化，同步到本地状态
    visible(newVal) {
      this.dialogVisible = newVal
    },
    // 本地状态变化时通知父组件
    dialogVisible(newVal) {
      this.$emit('update:visible', newVal)
    }
  },
  methods: {
    async initMap() {
      try {
        this.startLoading()

        // 加载地图SDK
        const AMap = await AMapLoader.load('您的高德地图KEY')
            .catch(e => {
              throw new Error('地图SDK加载失败')
            })

        // 初始化地图实例
        this.createMapInstance(AMap)
        this.addMapControls(AMap)
        this.addMarkers(AMap)

        this.loadSuccess()
      } catch (e) {
        console.error('地图初始化失败:', e)
        this.loadError = true
        this.loading = false
      }
    },

    startLoading() {
      this.loading = true
      this.loadError = false
    },

    loadSuccess() {
      this.loading = false
      this.$nextTick(() => {
        this.map && this.map.setFitView()
      })
    },

    // 计算中心点坐标
    calculateCenter() {
      console.log(this.plotList)
      const lngs = this.plotList.map(p => p.lng)
      const lats = this.plotList.map(p => p.lat)
      console.log(lngs);
      console.log(lats);
      let latlng = [
        (Math.max(...lngs) + Math.min(...lngs)) / 2,
        (Math.max(...lats) + Math.min(...lats)) / 2
      ];
      console.log(latlng)
      return latlng
    },

    // 创建自定义标记
    createMarker(AMap, plot) {
      // 创建数量气泡
      const countBadge = document.createElement('div')
      countBadge.className = 'marker-badge'
      countBadge.innerHTML = `
        <div class="badge-content">
          <span>${plot.rentCount}</span>
        </div>
      `

      // 创建标记
      return new AMap.Marker({
        position: new AMap.LngLat(plot.lng, plot.lat),
        content: countBadge,
        offset: new AMap.Pixel(-20, -40)
      })
    },

    // 添加所有标记
    addMarkers(AMap) {
      this.plotList.forEach(plot => {
        const marker = this.createMarker(AMap, plot)
        const infoWindow = this.createInfoWindow(AMap, plot)

        marker.on('click', () => {
          this.infoWindows.forEach(w => w.close())
          infoWindow.open(this.map, marker.getPosition())
        })

        this.markers.push(marker)
        this.infoWindows.push(infoWindow)
        this.map.add(marker)
      })
    },

    // 创建信息窗口
    createInfoWindow(AMap, plot) {
      return new AMap.InfoWindow({
        content: `
          <div class="map-info-window">
            <h4>${plot.name}</h4>
            <p>在租房屋：${plot.rentCount}套</p>
            <p>地址：${plot.address}</p>
            <p>坐标：${plot.lng.toFixed(6)}, ${plot.lat.toFixed(6)}</p>
          </div>
        `,
        offset: new AMap.Pixel(0, -40)
      })
    },
    retryLoad() {
      this.destroyMap()
      this.initMap()
    },
    createMapInstance(AMap) {
      const center = this.calculateCenter()
      this.map = new AMap.Map('amap-container', {
        zoom: 12,
        center: center,
        mapStyle: 'amap://styles/light'
      })
    },

    addMapControls(AMap) {
      this.map.addControl(new AMap.Scale())
      this.map.addControl(new AMap.ToolBar())
    },

    // 销毁地图实例
    destroyMap() {
      if (this.map) {
        this.map.destroy()
        this.map = null
        this.markers = []
        this.infoWindows = []
      }
    }
  }
}
</script>

<style scoped lang="scss">
.map-container {
  position: relative;
  border-radius: 8px;
  overflow: hidden;
  box-shadow: 0 2px 12px rgba(0,0,0,.1);
}

/* 自定义标记样式 */
/deep/.marker-badge {
  width: 40px;
  height: 40px;
  background: #409EFF;
  border-radius: 50%;
  display: flex;
  align-items: center;
  justify-content: center;
  box-shadow: 0 2px 8px rgba(0,0,0,.2);
  cursor: pointer;
  transition: transform .2s;
}

/deep/.marker-badge:hover {
  transform: scale(1.1);
}

/deep/.badge-content {
  color: white;
  font-weight: bold;
  font-size: 16px;
  text-shadow: 0 1px 2px rgba(0,0,0,.3);
}

/* 信息窗口样式 */
/deep/.map-info-window {
  padding: 10px;
  min-width: 200px;

  h4 {
    margin: 0 0 8px;
    color: #333;
    font-size: 16px;
  }

  p {
    margin: 4px 0;
    color: #666;
    font-size: 14px;
  }
}
</style>

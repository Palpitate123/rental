const base = {
    get() {
        return {
            url : "http://localhost:8080/house_rental/",
            name: "house_rental",
            // 退出到首页链接
            indexUrl: 'http://localhost:8080/house_rental/front/dist/index.html'
        };
    },
    getProjectName(){
        return {
            projectName: "房屋租赁系统"
        } 
    }
}
export default base

const menu = {
    list() {
        return [
            {
                "backMenu": [
                    {
                        "child": [
                            {
                                "appFrontIcon": "cuIcon-rank",
                                "buttons": [
                                    "新增",
                                    "查看",
                                    "修改",
                                    "删除"
                                ],
                                "menu": "工作人员",
                                "menuJump": "列表",
                                "tableName": "users"
                            }
                        ],
                        "menu": "工作人员管理"
                    }
                ],
                "frontMenu": [
                    {
                        "child": [
                            {
                                "appFrontIcon": "cuIcon-discover",
                                "buttons": [
                                    "查看",
                                    "预约",
                                    "咨询",
                                    "维修"
                                ],
                                "menu": "房屋信息列表",
                                "menuJump": "列表",
                                "tableName": "fangyuanxinxi"
                            }
                        ],
                        "menu": "房屋信息模块"
                    }
                ],
                "hasBackLogin": "是",
                "hasBackRegister": "否",
                "hasFrontLogin": "否",
                "hasFrontRegister": "否",
                "roleName": "管理员",
                "tableName": "users"
            },
            {
                "backMenu": [
                    {
                        "child": [
                            {
                                "appFrontIcon": "cuIcon-rank",
                                "buttons": [
                                    "新增",
                                    "查看",
                                    "修改",
                                    "删除"
                                ],
                                "menu": "租户",
                                "menuJump": "列表",
                                "tableName": "yonghu"
                            }
                        ],
                        "menu": "租户管理"
                    },
                    {
                        "child": [
                            {
                                "appFrontIcon": "cuIcon-skin",
                                "buttons": [
                                    "新增","修改","查看","摄像头管理",
                                    "删除",
                                ],
                                "menu": "小区信息",
                                "menuJump": "列表",
                                "tableName": "plot"
                            }
                        ],
                        "menu": "小区信息管理"
                    },
                    {
                        "child": [
                            {
                                "appFrontIcon": "cuIcon-skin",
                                "buttons": [
                                    "新增","修改","查看",
                                    "删除",
                                    "审核",
                                    "类型统计",
                                    "租金统计",
                                    "首页总数",
                                    "首页统计"
                                ],
                                "menu": "房屋信息",
                                "menuJump": "列表",
                                "tableName": "fangyuanxinxi"
                            }
                        ],
                        "menu": "房屋信息管理"
                    },
                    {
                        "child": [
                            {
                                "appFrontIcon": "cuIcon-cardboard",
                                "buttons": [
                                    "新增",
                                    "查看",
                                    "修改",
                                    "删除"
                                ],
                                "menu": "房屋类型",
                                "menuJump": "列表",
                                "tableName": "fangwuleixing"
                            }
                        ],
                        "menu": "房屋类型管理"
                    },
                    {
                        "child": [
                            {
                                "appFrontIcon": "cuIcon-circle",
                                "buttons": [
                                    "删除",
                                    "查看",
                                    "新增","修改","新增收费","退租"
                                ],
                                "menu": "出租信息",
                                "menuJump": "列表",
                                "tableName": "hetongxinxi"
                            }
                        ],
                        "menu": "出租信息管理"
                    },
                    {
                        "child": [
                            {
                                "appFrontIcon": "cuIcon-explore",
                                "buttons": [
                                    "查看",
                                    "删除",
                                    "新增",
                                    "修改","审核"
                                ],
                                "menu": "求租信息",
                                "menuJump": "列表",
                                "tableName": "qiuzuxinxi"
                            }
                        ],
                        "menu": "求租信息管理"
                    },
                    {
                        "child": [
                            {
                                "appFrontIcon": "cuIcon-circle",
                                "buttons": [
                                    "删除",
                                    "查看",
                                    "新增","修改"
                                ],
                                "menu": "门禁信息",
                                "menuJump": "列表",
                                "tableName": "entrance"
                            }
                        ],
                        "menu": "门禁管理"
                    },

                    {
                        "child": [
                            {
                                "appFrontIcon": "cuIcon-cardboard",
                                "buttons": [
                                    "新增","修改",
                                    "查看",
                                    "删除","审核"
                                ],
                                "menu": "维修信息",
                                "menuJump": "列表",
                                "tableName": "tousuxinxi"
                            }
                        ],
                        "menu": "维修信息管理"
                    }
                ],
                "frontMenu": [
                    {
                        "child": [
                            {
                                "appFrontIcon": "cuIcon-discover",
                                "buttons": [
                                    "查看",
                                    "预约",
                                    "咨询",
                                    "维修"
                                ],
                                "menu": "房屋信息列表",
                                "menuJump": "列表",
                                "tableName": "fangyuanxinxi"
                            }
                        ],
                        "menu": "房屋信息模块"
                    }
                ],
                "hasBackLogin": "是",
                "hasBackRegister": "否",
                "hasFrontLogin": "否",
                "hasFrontRegister": "否",
                "roleName": "工作人员",
                "tableName": "workPerson"
            },
            {
                "backMenu": [
                    {
                        "child": [
                            {
                                "appFrontIcon": "cuIcon-skin",
                                "buttons": [
                                    "查看"
                                ],
                                "menu": "小区信息",
                                "menuJump": "列表",
                                "tableName": "plot"
                            }
                        ],
                        "menu": "小区信息管理"
                    },
                    {
                        "child": [
                            {
                                "appFrontIcon": "cuIcon-skin",
                                "buttons": [
                                    "查看"
                                ],
                                "menu": "房屋信息",
                                "menuJump": "列表",
                                "tableName": "fangyuanxinxi"
                            }
                        ],
                        "menu": "房屋信息管理"
                    },
                    {
                        "child": [
                            {
                                "appFrontIcon": "cuIcon-circle",
                                "buttons": [
                                    "查看"
                                ],
                                "menu": "出租信息",
                                "menuJump": "列表",
                                "tableName": "hetongxinxi"
                            }
                        ],
                        "menu": "出租信息管理"
                    },
                    {
                        "child": [
                            {
                                "appFrontIcon": "cuIcon-explore",
                                "buttons": [
                                    "查看",
                                    "删除",
                                    "新增",
                                    "修改"
                                ],
                                "menu": "求租信息",
                                "menuJump": "列表",
                                "tableName": "qiuzuxinxi"
                            }
                        ],
                        "menu": "求租信息管理"
                    },
                    {
                        "child": [
                            {
                                "appFrontIcon": "cuIcon-cardboard",
                                "buttons": [
                                    "新增","修改",
                                    "查看",
                                    "删除",
                                ],
                                "menu": "维修信息",
                                "menuJump": "列表",
                                "tableName": "tousuxinxi"
                            }
                        ],
                        "menu": "维修信息管理"
                    }
                ],
                "frontMenu": [
                    {
                        "child": [
                            {
                                "appFrontIcon": "cuIcon-discover",
                                "buttons": [
                                    "查看",
                                    "预约",
                                    "咨询",
                                    "维修"
                                ],
                                "menu": "房屋信息列表",
                                "menuJump": "列表",
                                "tableName": "fangyuanxinxi"
                            }
                        ],
                        "menu": "房屋信息模块"
                    }
                ],
                "hasBackLogin": "是",
                "hasBackRegister": "否",
                "hasFrontLogin": "否",
                "hasFrontRegister": "否",
                "roleName": "用户",
                "tableName": "yonghu"
            }
        ]
    }
}
export default menu;

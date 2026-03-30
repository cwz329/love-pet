import Vue from 'vue';
import VueRouter from 'vue-router';
import index from '../views/index.vue';
import login from '../views/login.vue';
import forgot from '../views/forgot.vue';
Vue.use(VueRouter)

const routes = [
    // 主页
    {
        path: '/',
        name: 'index',
        component: index,
        meta: {
            index: 0,
            title: '首页'
        }
    },

    // 登录
    {
        path: '/login',
        name: 'login',
        component: login,
        meta: {
            index: 0,
            title: '登录'
        }
    },

    	
	
    // 忘记密码
    {
        path: '/forgot',
        name: "forgot",
        component: forgot,
        meta: {
            index: 0,
            title: '忘记密码'
        }
    },

    // 修改密码
    {
        path: '/user/password',
        name: "password",
        component: () => import("../views/user/password.vue"),
        meta: {
            index: 0,
            title: '修改密码'
        }
    },

    // 视频播放页
    {
        path: "/media/video",
        name: "video",
        component: () => import('../views/media/video.vue'),
        meta: {
            index: 0,
            title: "视频"
        }
    },

    // 音频播放页
    {
        path: "/media/audio",
        name: "audio",
        component: () => import('../views/media/audio.vue'),
        meta: {
            index: 0,
            title: "音频"
        }
    },

    
    
                // 轮播图路由
        {
            path: '/slides/table',
            name: 'slides_table',
            component: () => import('../views/slides/table.vue'),
            meta: {
                index: 0,
                title: '轮播图列表'
            }
        },
        {
            path: '/slides/view',
            name: 'slides_view',
            component: () => import('../views/slides/view.vue'),
            meta: {
                index: 0,
                title: '轮播图详情'
            }
        },
                    // 文章路由
            {
                path: '/article/table',
                name: 'article_table',
                component: () => import('../views/article/table.vue'),
                meta: {
                    index: 0,
                    title: '宠物资讯列表'
                }
            },
            {
                path: '/article/view',
                name: 'article_view',
                component: () => import('../views/article/view.vue'),
                meta: {
                    index: 0,
                    title: '宠物资讯详情'
                }
            },

            // 文章分类路由
            {
                path: '/article_type/table',
                name: 'article_type_table',
                component: () => import('../views/article_type/table.vue'),
                meta: {
                    index: 0,
                    title: '宠物资讯分类列表'
                }
            },
            {
                path: '/article_type/view',
                name: 'article_type_view',
                component: () => import('../views/article_type/view.vue'),
                meta: {
                    index: 0,
                    title: '宠物资讯分类详情'
                }
            },
                            
    
            // 论坛路由
        {
            path: '/forum/table',
            name: 'forum_table',
            component: () => import('../views/forum/table.vue'),
            meta: {
                index: 0,
                title: '论坛列表'
            }
        },
        {
            path: '/forum/view',
            name: 'forum_view',
            component: () => import('../views/forum/view.vue'),
            meta: {
                index: 0,
                title: '论坛详情'
            }
        },

        // 论坛分类路由
        {
            path: '/forum_type/table',
            name: 'forum_type_table',
            component: () => import('../views/forum_type/table.vue'),
            meta: {
                index: 0,
                title: '论坛分类列表'
            }
        },
        {
            path: '/forum_type/view',
            name: 'forum_type_view',
            component: () => import('../views/forum_type/view.vue'),
            meta: {
                index: 0,
                title: '论坛分类详情'
            }
        },
    
            // 公告路由
        {
            path: '/notice/table',
            name: 'notice_table',
            component: () => import('../views/notice/table.vue'),
            meta: {
                index: 0,
                title: '平台公告列表'
            }
        },
        {
            path: '/notice/view',
            name: 'notice_view',
            component: () => import('../views/notice/view.vue'),
            meta: {
                index: 0,
                title: '平台公告详情'
            }
        },
            	            {
            path: '/goods_type/table',
            name: 'goods_type_table',
            component: () => import('../views/goods_type/table.vue'),
            meta: {
                index: 0,
                title: '商品分类列表'
            }
        },
        {
            path: '/goods_type/view',
            name: 'goods_type_view',
            component: () => import('../views/goods_type/view.vue'),
            meta: {
                index: 0,
                title: '商品分类详情'
            }
        },

        // 订单路由
        {
            path: '/order/table',
            name: 'order_table',
            component: () => import('../views/order/table.vue'),
            meta: {
                index: 0,
                title: '订单列表'
            }
        },
        {
            path: '/order/view',
            name: 'order_view',
            component: () => import('../views/order/view.vue'),
            meta: {
                index: 0,
                title: '订单详情'
            }
        },
                // 订单配送路由
        {
            path: '/logistics_delivery/table',
            name: 'logistics_delivery_table',
            component: () => import('../views/logistics_delivery/table.vue'),
            meta: {
                index: 0,
                title: '订单配送列表'
            }
        },
        {
            path: '/logistics_delivery/view',
            name: 'logistics_delivery_view',
            component: () => import('../views/logistics_delivery/view.vue'),
            meta: {
                index: 0,
                title: '订单配送详情'
            }
        },
                                    
            // 评论路由
        {
            path: '/comment/table',
            name: 'comment_table',
            component: () => import('../views/comment/table.vue'),
            meta: {
                index: 0,
                title: '评论列表'
            }
        },
        {
            path: '/comment/view',
            name: 'comment_view',
            component: () => import('../views/comment/view.vue'),
            meta: {
                index: 0,
                title: '评论详情'
            }
        },
        	            // 注册用户路由
        {
            path: '/registered_user/table',
            name: 'registered_user_table',
            component: () => import('../views/registered_user/table.vue'),
            meta: {
                index: 0,
                title: '注册用户列表'
            }
        },
        {
            path: '/registered_user/view',
            name: 'registered_user_view',
            component: () => import('../views/registered_user/view.vue'),
            meta: {
                index: 0,
                title: '注册用户详情'
            }
        },
						            // 义工信息路由
        {
            path: '/volunteer_information/table',
            name: 'volunteer_information_table',
            component: () => import('../views/volunteer_information/table.vue'),
            meta: {
                index: 0,
                title: '义工信息列表'
            }
        },
        {
            path: '/volunteer_information/view',
            name: 'volunteer_information_view',
            component: () => import('../views/volunteer_information/view.vue'),
            meta: {
                index: 0,
                title: '义工信息详情'
            }
        },
						            // 救助站点路由
        {
            path: '/rescue_site/table',
            name: 'rescue_site_table',
            component: () => import('../views/rescue_site/table.vue'),
            meta: {
                index: 0,
                title: '救助站点列表'
            }
        },
        {
            path: '/rescue_site/view',
            name: 'rescue_site_view',
            component: () => import('../views/rescue_site/view.vue'),
            meta: {
                index: 0,
                title: '救助站点详情'
            }
        },
						            // 收容信息路由
        {
            path: '/containment_information/table',
            name: 'containment_information_table',
            component: () => import('../views/containment_information/table.vue'),
            meta: {
                index: 0,
                title: '收容信息列表'
            }
        },
        {
            path: '/containment_information/view',
            name: 'containment_information_view',
            component: () => import('../views/containment_information/view.vue'),
            meta: {
                index: 0,
                title: '收容信息详情'
            }
        },
						            // 宠物信息路由
        {
            path: '/pet_information/table',
            name: 'pet_information_table',
            component: () => import('../views/pet_information/table.vue'),
            meta: {
                index: 0,
                title: '宠物信息列表'
            }
        },
        {
            path: '/pet_information/view',
            name: 'pet_information_view',
            component: () => import('../views/pet_information/view.vue'),
            meta: {
                index: 0,
                title: '宠物信息详情'
            }
        },
						            // 申请领养路由
        {
            path: '/application_for_adoption/table',
            name: 'application_for_adoption_table',
            component: () => import('../views/application_for_adoption/table.vue'),
            meta: {
                index: 0,
                title: '申请领养列表'
            }
        },
        {
            path: '/application_for_adoption/view',
            name: 'application_for_adoption_view',
            component: () => import('../views/application_for_adoption/view.vue'),
            meta: {
                index: 0,
                title: '申请领养详情'
            }
        },
						            // 领养追踪路由
        {
            path: '/adoption_tracking/table',
            name: 'adoption_tracking_table',
            component: () => import('../views/adoption_tracking/table.vue'),
            meta: {
                index: 0,
                title: '领养追踪列表'
            }
        },
        {
            path: '/adoption_tracking/view',
            name: 'adoption_tracking_view',
            component: () => import('../views/adoption_tracking/view.vue'),
            meta: {
                index: 0,
                title: '领养追踪详情'
            }
        },
						            // 宠物医院路由
        {
            path: '/pet_hospital/table',
            name: 'pet_hospital_table',
            component: () => import('../views/pet_hospital/table.vue'),
            meta: {
                index: 0,
                title: '宠物医院列表'
            }
        },
        {
            path: '/pet_hospital/view',
            name: 'pet_hospital_view',
            component: () => import('../views/pet_hospital/view.vue'),
            meta: {
                index: 0,
                title: '宠物医院详情'
            }
        },
						            // 检查项目路由
        {
            path: '/inspection_items/table',
            name: 'inspection_items_table',
            component: () => import('../views/inspection_items/table.vue'),
            meta: {
                index: 0,
                title: '检查项目列表'
            }
        },
        {
            path: '/inspection_items/view',
            name: 'inspection_items_view',
            component: () => import('../views/inspection_items/view.vue'),
            meta: {
                index: 0,
                title: '检查项目详情'
            }
        },
						            // 预约检查路由
        {
            path: '/appointment_inspection/table',
            name: 'appointment_inspection_table',
            component: () => import('../views/appointment_inspection/table.vue'),
            meta: {
                index: 0,
                title: '预约检查列表'
            }
        },
        {
            path: '/appointment_inspection/view',
            name: 'appointment_inspection_view',
            component: () => import('../views/appointment_inspection/view.vue'),
            meta: {
                index: 0,
                title: '预约检查详情'
            }
        },
						            // 健康检查路由
        {
            path: '/health_check/table',
            name: 'health_check_table',
            component: () => import('../views/health_check/table.vue'),
            meta: {
                index: 0,
                title: '健康检查列表'
            }
        },
        {
            path: '/health_check/view',
            name: 'health_check_view',
            component: () => import('../views/health_check/view.vue'),
            meta: {
                index: 0,
                title: '健康检查详情'
            }
        },
						            // 治疗记录路由
        {
            path: '/treatment_records/table',
            name: 'treatment_records_table',
            component: () => import('../views/treatment_records/table.vue'),
            meta: {
                index: 0,
                title: '治疗记录列表'
            }
        },
        {
            path: '/treatment_records/view',
            name: 'treatment_records_view',
            component: () => import('../views/treatment_records/view.vue'),
            meta: {
                index: 0,
                title: '治疗记录详情'
            }
        },
						            // 用药记录路由
        {
            path: '/medication_records/table',
            name: 'medication_records_table',
            component: () => import('../views/medication_records/table.vue'),
            meta: {
                index: 0,
                title: '用药记录列表'
            }
        },
        {
            path: '/medication_records/view',
            name: 'medication_records_view',
            component: () => import('../views/medication_records/view.vue'),
            meta: {
                index: 0,
                title: '用药记录详情'
            }
        },
						            // 宠物挂失路由
        {
            path: '/pet_loss_reporting/table',
            name: 'pet_loss_reporting_table',
            component: () => import('../views/pet_loss_reporting/table.vue'),
            meta: {
                index: 0,
                title: '宠物挂失列表'
            }
        },
        {
            path: '/pet_loss_reporting/view',
            name: 'pet_loss_reporting_view',
            component: () => import('../views/pet_loss_reporting/view.vue'),
            meta: {
                index: 0,
                title: '宠物挂失详情'
            }
        },
						            // 宠物商店路由
        {
            path: '/pet_store/table',
            name: 'pet_store_table',
            component: () => import('../views/pet_store/table.vue'),
            meta: {
                index: 0,
                title: '宠物商店列表'
            }
        },
        {
            path: '/pet_store/view',
            name: 'pet_store_view',
            component: () => import('../views/pet_store/view.vue'),
            meta: {
                index: 0,
                title: '宠物商店详情'
            }
        },
						    	    // 用户路由
    {
        path: '/user/table',
        name: 'user_table',
        component: () => import('../views/user/table.vue'),
        meta: {
            index: 0,
            title: '用户列表'
        }
    },
    {
        path: '/user/view',
        name: 'user_view',
        component: () => import('../views/user/view.vue'),
        meta: {
            index: 0,
            title: '用户详情'
        }
    },
    {
        path: '/user/info',
        name: 'user_info',
        component: () => import('../views/user/info.vue'),
        meta: {
            index: 0,
            title: '个人信息'
        }
    },
    // 用户组路由
    {
        path: '/user_group/table',
        name: 'user_group_table',
        component: () => import('../views/user_group/table.vue'),
        meta: {
            index: 0,
            title: '用户组列表'
        }
    },
    {
        path: '/user_group/view',
        name: 'user_group_view',
        component: () => import('../views/user_group/view.vue'),
        meta: {
            index: 0,
            title: '用户组详情'
        }
    }
]

const router = new VueRouter({
    mode: 'hash',
    base: process.env.BASE_URL,
    routes
})

router.beforeEach((to, from, next) => {
    let token = to.query.token;
    if (token) {
        $.db.set("token", token, 120);
    }
    next();
})

router.afterEach((to, from, next) => {
    let title = "爱心宠物救助系统-admin";
    document.title = title;
})

export default router

import Vue from 'vue';
import VueRouter from 'vue-router';
import index from '../views/index.vue'
import login from '../views/account/login.vue';
Vue.use(VueRouter)

const routes = [
	// 主页
	{
		path: '/',
		name: 'index',
		component: index
	},
	// 登录
	{
		path: '/account/login',
		name: 'login',
		component: login
	},
	// 忘记密码
	{
		path: '/account/forgot',
		name: 'forgot',
		component: () => import('../views/account/forgot.vue')
	},
	// 注册账号
	{
		path: '/account/register',
		name: 'register',
		component: () => import('../views/account/register.vue')
	},
		// 媒体图片
	{
		path: '/media/image',
		name: 'media_image',
		component: () => import('../views/media/image.vue')
	},

	// 音乐
	// {
	// 	path: '/media/music',
	// 	name: 'media_music',
	// 	component: () => import('../views/media/music.vue')
	// },
	// 媒体视频
	{
		path: '/media/video',
		name: 'media_video',
		component: () => import('../views/media/video.vue')
	},
	// 媒体视频
	{
		path: '/user_center/index',
		name: 'user_center_index',
		component: () => import('../views/user_center/index.vue')
	},
	// 文章路由
	{
		path: '/article/list',
		name: 'article_list',
		component: () => import('../views/article/list.vue')
	},
	{
		path: '/article/details',
		name: 'article_details',
		component: () => import('../views/article/details.vue')
	},
	// 浏览网站
	// 收藏路由
	{
		path: '/user/collect',
		name: 'collect_list',
		component: () => import('../views/user/collect.vue')
	},

	// 论坛路由
	{
		path: '/forum/list',
		name: 'forum_list',
		component: () => import('../views/forum/list.vue')
	},

	{
		path: '/forum/details',
		name: 'forum_details',
		component: () => import('../views/forum/details.vue')
	},
	{
		path: '/forum/edit',
		name: 'forum_edit',
		component: () => import('../views/forum/edit.vue')
	},
	{
		path: '/forum/table',
		name: 'forum_table',
		component: () => import('../views/forum/table.vue')
	},
	{
		path: '/forum/view',
		name: 'forum_view',
		component: () => import('../views/forum/view.vue')
	},

	{
		path: '/comment/table',
		name: 'comment_table',
		component: () => import('../views/comment/table.vue')
	},
	{
		path: '/comment/view',
		name: 'comment_view',
		component: () => import('../views/comment/view.vue')
	},

	

	// 商品路由
	{
		path: '/goods/list',
		name: 'goods_list',
		component: () => import('../views/goods/list.vue')
	},
	{
		path: '/goods/details',
		name: 'goods_details',
		component: () => import('../views/goods/details.vue')
	},
		{
		path: '/pay/detail',
		name: 'pay_detail',
		component: () => import('../views/pay/details.vue')
	},
	// 购物车路由
	{
		path: '/cart/list',
		name: 'cart_list',
		component: () => import('../views/cart/list.vue')
	},
	// 订单路由
	{
		path: '/order/list',
		name: 'order_list',
		component: () => import('../views/order/list.vue')
	},
	{
		path: '/order/details',
		name: 'order_details',
		component: () => import('../views/order/details.vue')
	},
		// 物流配送表格路由
	{
		path: '/logistics_delivery/table',
		name: '/logistics_delivery_table',
		component: () => import('../views/logistics_delivery/table.vue')
	},
	// 物流配送详情路由
	{
		path: '/logistics_delivery/view',
		name: '/logistics_delivery_view',
		component: () => import('../views/logistics_delivery/view.vue')
	},
	// 收货地址路由
	{
		path: '/user/address',
		name: 'address',
		component: () => import('../views/user/address.vue')
	},
	{
		path: '/user/address_edit',
		name: 'address_edit',
		component: () => import('../views/user/address_edit.vue')
	},
	

	// 公告路由
	{
		path: '/notice/list',
		name: 'notice_list',
		component: () => import('../views/notice/list.vue')
	},
	{
		path: '/notice/details',
		name: 'notice_details',
		component: () => import('../views/notice/details.vue')
	},
	// 注册用户表格路由
	{
		path: '/registered_user/table',
		name: '/registered_user_table',
		component: () => import('../views/registered_user/table.vue')
	},
	// 注册用户详情路由
	{
		path: '/registered_user/view',
		name: '/registered_user_view',
		component: () => import('../views/registered_user/view.vue')
	},
	
	
		
		
		
	// 义工信息表格路由
	{
		path: '/volunteer_information/table',
		name: '/volunteer_information_table',
		component: () => import('../views/volunteer_information/table.vue')
	},
	// 义工信息详情路由
	{
		path: '/volunteer_information/view',
		name: '/volunteer_information_view',
		component: () => import('../views/volunteer_information/view.vue')
	},
	
	
		
		
		
	// 救助站点表格路由
	{
		path: '/rescue_site/table',
		name: '/rescue_site_table',
		component: () => import('../views/rescue_site/table.vue')
	},
	// 救助站点详情路由
	{
		path: '/rescue_site/view',
		name: '/rescue_site_view',
		component: () => import('../views/rescue_site/view.vue')
	},
	
		// 救助站点列表路由
	{
		path: '/rescue_site/list',
		name: '/rescue_site_list',
		component: () => import('../views/rescue_site/list.vue')
	},
	
		// 救助站点详情路由
	{
		path: '/rescue_site/details',
		name: '/rescue_site_details',
		component: () => import('../views/rescue_site/details.vue')
	},
		
		
		
	// 收容信息表格路由
	{
		path: '/containment_information/table',
		name: '/containment_information_table',
		component: () => import('../views/containment_information/table.vue')
	},
	// 收容信息详情路由
	{
		path: '/containment_information/view',
		name: '/containment_information_view',
		component: () => import('../views/containment_information/view.vue')
	},
		// 收容信息添加路由
	{
		path: '/containment_information/edit',
		name: '/containment_information_edit',
		component: () => import('../views/containment_information/edit.vue')
	},
	
	
		
		
		
	// 宠物信息表格路由
	{
		path: '/pet_information/table',
		name: '/pet_information_table',
		component: () => import('../views/pet_information/table.vue')
	},
	// 宠物信息详情路由
	{
		path: '/pet_information/view',
		name: '/pet_information_view',
		component: () => import('../views/pet_information/view.vue')
	},
	
		// 宠物信息列表路由
	{
		path: '/pet_information/list',
		name: '/pet_information_list',
		component: () => import('../views/pet_information/list.vue')
	},
	
		// 宠物信息详情路由
	{
		path: '/pet_information/details',
		name: '/pet_information_details',
		component: () => import('../views/pet_information/details.vue')
	},
		
		
		
	// 申请领养表格路由
	{
		path: '/application_for_adoption/table',
		name: '/application_for_adoption_table',
		component: () => import('../views/application_for_adoption/table.vue')
	},
	// 申请领养详情路由
	{
		path: '/application_for_adoption/view',
		name: '/application_for_adoption_view',
		component: () => import('../views/application_for_adoption/view.vue')
	},
		// 申请领养添加路由
	{
		path: '/application_for_adoption/edit',
		name: '/application_for_adoption_edit',
		component: () => import('../views/application_for_adoption/edit.vue')
	},
	
	
		
		
		
	// 领养追踪表格路由
	{
		path: '/adoption_tracking/table',
		name: '/adoption_tracking_table',
		component: () => import('../views/adoption_tracking/table.vue')
	},
	// 领养追踪详情路由
	{
		path: '/adoption_tracking/view',
		name: '/adoption_tracking_view',
		component: () => import('../views/adoption_tracking/view.vue')
	},
	
	
		
		
		
	// 宠物医院表格路由
	{
		path: '/pet_hospital/table',
		name: '/pet_hospital_table',
		component: () => import('../views/pet_hospital/table.vue')
	},
	// 宠物医院详情路由
	{
		path: '/pet_hospital/view',
		name: '/pet_hospital_view',
		component: () => import('../views/pet_hospital/view.vue')
	},
	
		// 宠物医院列表路由
	{
		path: '/pet_hospital/list',
		name: '/pet_hospital_list',
		component: () => import('../views/pet_hospital/list.vue')
	},
	
		// 宠物医院详情路由
	{
		path: '/pet_hospital/details',
		name: '/pet_hospital_details',
		component: () => import('../views/pet_hospital/details.vue')
	},
		
		
		
	// 检查项目表格路由
	{
		path: '/inspection_items/table',
		name: '/inspection_items_table',
		component: () => import('../views/inspection_items/table.vue')
	},
	// 检查项目详情路由
	{
		path: '/inspection_items/view',
		name: '/inspection_items_view',
		component: () => import('../views/inspection_items/view.vue')
	},
	
	
		
		
		
	// 预约检查表格路由
	{
		path: '/appointment_inspection/table',
		name: '/appointment_inspection_table',
		component: () => import('../views/appointment_inspection/table.vue')
	},
	// 预约检查详情路由
	{
		path: '/appointment_inspection/view',
		name: '/appointment_inspection_view',
		component: () => import('../views/appointment_inspection/view.vue')
	},
		// 预约检查添加路由
	{
		path: '/appointment_inspection/edit',
		name: '/appointment_inspection_edit',
		component: () => import('../views/appointment_inspection/edit.vue')
	},
	
	
		
		
		
	// 健康检查表格路由
	{
		path: '/health_check/table',
		name: '/health_check_table',
		component: () => import('../views/health_check/table.vue')
	},
	// 健康检查详情路由
	{
		path: '/health_check/view',
		name: '/health_check_view',
		component: () => import('../views/health_check/view.vue')
	},
	
	
		
		
		
	// 治疗记录表格路由
	{
		path: '/treatment_records/table',
		name: '/treatment_records_table',
		component: () => import('../views/treatment_records/table.vue')
	},
	// 治疗记录详情路由
	{
		path: '/treatment_records/view',
		name: '/treatment_records_view',
		component: () => import('../views/treatment_records/view.vue')
	},
	
	
		
		
		
	// 用药记录表格路由
	{
		path: '/medication_records/table',
		name: '/medication_records_table',
		component: () => import('../views/medication_records/table.vue')
	},
	// 用药记录详情路由
	{
		path: '/medication_records/view',
		name: '/medication_records_view',
		component: () => import('../views/medication_records/view.vue')
	},
	
	
		
		
		
	// 宠物挂失表格路由
	{
		path: '/pet_loss_reporting/table',
		name: '/pet_loss_reporting_table',
		component: () => import('../views/pet_loss_reporting/table.vue')
	},
	// 宠物挂失详情路由
	{
		path: '/pet_loss_reporting/view',
		name: '/pet_loss_reporting_view',
		component: () => import('../views/pet_loss_reporting/view.vue')
	},
	
		// 宠物挂失列表路由
	{
		path: '/pet_loss_reporting/list',
		name: '/pet_loss_reporting_list',
		component: () => import('../views/pet_loss_reporting/list.vue')
	},
	
		// 宠物挂失详情路由
	{
		path: '/pet_loss_reporting/details',
		name: '/pet_loss_reporting_details',
		component: () => import('../views/pet_loss_reporting/details.vue')
	},
		
		
		
	// 宠物商店表格路由
	{
		path: '/pet_store/table',
		name: '/pet_store_table',
		component: () => import('../views/pet_store/table.vue')
	},
	// 宠物商店详情路由
	{
		path: '/pet_store/view',
		name: '/pet_store_view',
		component: () => import('../views/pet_store/view.vue')
	},
	
		// 宠物商店列表路由
	{
		path: '/pet_store/list',
		name: '/pet_store_list',
		component: () => import('../views/pet_store/list.vue')
	},
	
		// 宠物商店详情路由
	{
		path: '/pet_store/details',
		name: '/pet_store_details',
		component: () => import('../views/pet_store/details.vue')
	},
		
		
		

	// 用户路由
	{
		path: '/user/index',
		name: 'user_index',
		component: () => import('../views/user/index.vue')
	},
	// 基本信息
	{
		path: '/user/info',
		name: 'user_info',
		component: () => import('../views/user/info.vue')
	},
	// 找回密码
	{
		path: '/user/password',
		name: 'user_password',
		component: () => import('../views/user/password.vue')
	},

	// 搜索
	{
		path: '/search',
		name: 'search',
		component: () => import('../views/search/index.vue')
	},
	// 局部搜索
	{
		path: '/search/details',
		name: 'search_details',
		component: () => import('../views/search/details.vue')
	}
]

const router = new VueRouter({
	mode: 'hash',
	base: process.env.BASE_URL,
	routes
})

router.afterEach((to, from, next) => {
	let title = "爱心宠物救助系统-home";
	document.title = title;
	document.logo = "爱心宠物救助系统"
})

router.beforeEach((to, from, next) => {
  window.scrollTo(0, 0);
  next();
});

export default router

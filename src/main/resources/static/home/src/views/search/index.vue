<template>
  <div class="page_search search_index">
	<div class="warp">
	  <div class="container">
		<div class="row">
		  <div class="col-12">
			<div class="card_result_search">
			  <div class="title">搜索结果</div>
				<!-- 商品搜索结果 -->
			  <list_result_search
				:list="result_goods"
				title="宠物商店"
				source_table="goods"
			  ></list_result_search>

				<!-- 文章搜索结果 -->
			  <list_result_search
				:list="result_article"
				title="宠物资讯"
				source_table="article"
			  ></list_result_search>

				<!-- 论坛搜索结果 -->
			  <list_result_search
				:list="result_forum"
				title="交流论坛"
				source_table="forum"
			  ></list_result_search>

						  <list_result_search
				v-if="$check_action('/registered_user/list', 'get')"
				:list="result_registered_user_user_name"
				title="注册用户用户姓名"
				source_table="registered_user"
			  ></list_result_search>
								  <list_result_search
				v-if="$check_action('/registered_user/list', 'get')"
				:list="result_registered_user_user_gender"
				title="注册用户用户性别"
				source_table="registered_user"
			  ></list_result_search>
																								  <list_result_search
				v-if="$check_action('/volunteer_information/list', 'get')"
				:list="result_volunteer_information_service_areas"
				title="义工信息服务领域"
				source_table="volunteer_information"
			  ></list_result_search>
								  <list_result_search
				v-if="$check_action('/volunteer_information/list', 'get')"
				:list="result_volunteer_information_ways_of_participation"
				title="义工信息参与方式"
				source_table="volunteer_information"
			  ></list_result_search>
																					  <list_result_search
				v-if="$check_action('/rescue_site/list', 'get')"
				:list="result_rescue_site_site_name"
				title="救助站点站点名称"
				source_table="rescue_site"
			  ></list_result_search>
								  <list_result_search
				v-if="$check_action('/rescue_site/list', 'get')"
				:list="result_rescue_site_site_type"
				title="救助站点站点类型"
				source_table="rescue_site"
			  ></list_result_search>
																																	  <list_result_search
				v-if="$check_action('/containment_information/list', 'get')"
				:list="result_containment_information_site_name"
				title="收容信息站点名称"
				source_table="containment_information"
			  ></list_result_search>
																				  <list_result_search
				v-if="$check_action('/containment_information/list', 'get')"
				:list="result_containment_information_pet_name"
				title="收容信息宠物名称"
				source_table="containment_information"
			  ></list_result_search>
														  <list_result_search
				v-if="$check_action('/containment_information/list', 'get')"
				:list="result_containment_information_containment_time"
				title="收容信息收容时间"
				source_table="containment_information"
			  ></list_result_search>
																		  <list_result_search
				v-if="$check_action('/pet_information/list', 'get')"
				:list="result_pet_information_pet_name"
				title="宠物信息宠物名称"
				source_table="pet_information"
			  ></list_result_search>
														  <list_result_search
				v-if="$check_action('/pet_information/list', 'get')"
				:list="result_pet_information_adoption_status"
				title="宠物信息领养状态"
				source_table="pet_information"
			  ></list_result_search>
																											  <list_result_search
				v-if="$check_action('/application_for_adoption/list', 'get')"
				:list="result_application_for_adoption_pet_name"
				title="申请领养宠物名称"
				source_table="application_for_adoption"
			  ></list_result_search>
																										  <list_result_search
				v-if="$check_action('/application_for_adoption/list', 'get')"
				:list="result_application_for_adoption_application_time"
				title="申请领养申请时间"
				source_table="application_for_adoption"
			  ></list_result_search>
																																							  <list_result_search
				v-if="$check_action('/adoption_tracking/list', 'get')"
				:list="result_adoption_tracking_return_visit_time"
				title="领养追踪回访时间"
				source_table="adoption_tracking"
			  ></list_result_search>
								  <list_result_search
				v-if="$check_action('/adoption_tracking/list', 'get')"
				:list="result_adoption_tracking_return_visit_method"
				title="领养追踪回访方式"
				source_table="adoption_tracking"
			  ></list_result_search>
																		  <list_result_search
				v-if="$check_action('/pet_hospital/list', 'get')"
				:list="result_pet_hospital_hospital_name"
				title="宠物医院医院名称"
				source_table="pet_hospital"
			  ></list_result_search>
														  <list_result_search
				v-if="$check_action('/pet_hospital/list', 'get')"
				:list="result_pet_hospital_hospital_phone"
				title="宠物医院医院电话"
				source_table="pet_hospital"
			  ></list_result_search>
																								  <list_result_search
				v-if="$check_action('/inspection_items/list', 'get')"
				:list="result_inspection_items_inspection_items"
				title="检查项目检查项目"
				source_table="inspection_items"
			  ></list_result_search>
															  <list_result_search
				v-if="$check_action('/appointment_inspection/list', 'get')"
				:list="result_appointment_inspection_hospital_name"
				title="预约检查医院名称"
				source_table="appointment_inspection"
			  ></list_result_search>
																																			  <list_result_search
				v-if="$check_action('/appointment_inspection/list', 'get')"
				:list="result_appointment_inspection_appointment_time"
				title="预约检查预约时间"
				source_table="appointment_inspection"
			  ></list_result_search>
															  <list_result_search
				v-if="$check_action('/health_check/list', 'get')"
				:list="result_health_check_hospital_name"
				title="健康检查医院名称"
				source_table="health_check"
			  ></list_result_search>
																													  <list_result_search
				v-if="$check_action('/health_check/list', 'get')"
				:list="result_health_check_inspection_time"
				title="健康检查检查时间"
				source_table="health_check"
			  ></list_result_search>
																					  <list_result_search
				v-if="$check_action('/treatment_records/list', 'get')"
				:list="result_treatment_records_hospital_name"
				title="治疗记录医院名称"
				source_table="treatment_records"
			  ></list_result_search>
																																									  <list_result_search
				v-if="$check_action('/treatment_records/list', 'get')"
				:list="result_treatment_records_recording_time"
				title="治疗记录记录时间"
				source_table="treatment_records"
			  ></list_result_search>
															  <list_result_search
				v-if="$check_action('/medication_records/list', 'get')"
				:list="result_medication_records_hospital_name"
				title="用药记录医院名称"
				source_table="medication_records"
			  ></list_result_search>
																																									  <list_result_search
				v-if="$check_action('/medication_records/list', 'get')"
				:list="result_medication_records_recording_time"
				title="用药记录记录时间"
				source_table="medication_records"
			  ></list_result_search>
																								  <list_result_search
				v-if="$check_action('/pet_loss_reporting/list', 'get')"
				:list="result_pet_loss_reporting_pet_name"
				title="宠物挂失宠物名称"
				source_table="pet_loss_reporting"
			  ></list_result_search>
								  <list_result_search
				v-if="$check_action('/pet_loss_reporting/list', 'get')"
				:list="result_pet_loss_reporting_pet_color"
				title="宠物挂失宠物颜色"
				source_table="pet_loss_reporting"
			  ></list_result_search>
																					  <list_result_search
				v-if="$check_action('/pet_store/list', 'get')"
				:list="result_pet_store_product_number"
				title="宠物商店产品编号"
				source_table="pet_store"
			  ></list_result_search>
								  <list_result_search
				v-if="$check_action('/pet_store/list', 'get')"
				:list="result_pet_store_product_specifications"
				title="宠物商店产品规格"
				source_table="pet_store"
			  ></list_result_search>
									</div>
		  </div>
		</div>
	  </div>
	</div>
  </div>
</template>

<script>
import mixin from "../../mixins/page.js";
import list_result_search from "../../components/diy/list_result_search.vue";

export default {
  mixins: [mixin],
  data() {
	return {
	  "query": {
		word: "",
	  },
	  "result_goods": [],
	  "result_article": [],
	  "result_forum": [],
						"result_registered_user_user_name":[],
								"result_registered_user_user_gender":[],
																								"result_volunteer_information_service_areas":[],
								"result_volunteer_information_ways_of_participation":[],
																					"result_rescue_site_site_name":[],
								"result_rescue_site_site_type":[],
																																	"result_containment_information_site_name":[],
																				"result_containment_information_pet_name":[],
														"result_containment_information_containment_time":[],
																		"result_pet_information_pet_name":[],
														"result_pet_information_adoption_status":[],
																											"result_application_for_adoption_pet_name":[],
																										"result_application_for_adoption_application_time":[],
																																							"result_adoption_tracking_return_visit_time":[],
								"result_adoption_tracking_return_visit_method":[],
																		"result_pet_hospital_hospital_name":[],
														"result_pet_hospital_hospital_phone":[],
																								"result_inspection_items_inspection_items":[],
															"result_appointment_inspection_hospital_name":[],
																																			"result_appointment_inspection_appointment_time":[],
															"result_health_check_hospital_name":[],
																													"result_health_check_inspection_time":[],
																					"result_treatment_records_hospital_name":[],
																																									"result_treatment_records_recording_time":[],
															"result_medication_records_hospital_name":[],
																																									"result_medication_records_recording_time":[],
																								"result_pet_loss_reporting_pet_name":[],
								"result_pet_loss_reporting_pet_color":[],
																					"result_pet_store_product_number":[],
								"result_pet_store_product_specifications":[],
							};
  },
  methods: {
	/**
	 * 获取${fmodel.filter.cart_name}
	 */
	get_goods() {
	  this.$get("~/api/goods/get_list?like=0", { page: 1, size: 10, title: this.query.word }, (json) => {
		if (json.result) {
		  this.result_goods = json.result.list;
		}
	  });
	},
	/**
	 * 获取文章
	 */
	get_article() {
	  this.$get("~/api/article/get_list?like=0", { page: 1, size: 10, title: this.query.word }, (json) => {
		if (json.result) {
		  this.result_article = json.result.list;
		}
	  });
	},
	/**
	 * 获取交流论坛
	 */
	get_forum() {
	  this.$get("~/api/forum/get_list?like=0", { page: 1, size: 10, title: this.query.word }, (json) => {
		if (json.result) {
		  this.result_forum = json.result.list;
		}
	  });
	},

				/**
	 * 获取user_name
	 */
	get_registered_user_user_name(){
		let url = "~/api/registered_user/get_list?like=0";
				this.$get(url, { page: 1, size: 10, "user_name": this.query.word }, (json) => {
		  if (json.result) {
			var result_registered_user_user_name = json.result.list;
			result_registered_user_user_name.map(o => o.title = o['user_name'])
	  			this.result_registered_user_user_name = result_registered_user_user_name
		 	}
		});
	},
						/**
	 * 获取user_gender
	 */
	get_registered_user_user_gender(){
		let url = "~/api/registered_user/get_list?like=0";
				this.$get(url, { page: 1, size: 10, "user_gender": this.query.word }, (json) => {
		  if (json.result) {
			var result_registered_user_user_gender = json.result.list;
			result_registered_user_user_gender.map(o => o.title = o['user_gender'])
	  			this.result_registered_user_user_gender = result_registered_user_user_gender
		 	}
		});
	},
																						/**
	 * 获取service_areas
	 */
	get_volunteer_information_service_areas(){
		let url = "~/api/volunteer_information/get_list?like=0";
				this.$get(url, { page: 1, size: 10, "service_areas": this.query.word }, (json) => {
		  if (json.result) {
			var result_volunteer_information_service_areas = json.result.list;
			result_volunteer_information_service_areas.map(o => o.title = o['service_areas'])
	  			this.result_volunteer_information_service_areas = result_volunteer_information_service_areas
		 	}
		});
	},
						/**
	 * 获取ways_of_participation
	 */
	get_volunteer_information_ways_of_participation(){
		let url = "~/api/volunteer_information/get_list?like=0";
				this.$get(url, { page: 1, size: 10, "ways_of_participation": this.query.word }, (json) => {
		  if (json.result) {
			var result_volunteer_information_ways_of_participation = json.result.list;
			result_volunteer_information_ways_of_participation.map(o => o.title = o['ways_of_participation'])
	  			this.result_volunteer_information_ways_of_participation = result_volunteer_information_ways_of_participation
		 	}
		});
	},
																			/**
	 * 获取site_name
	 */
	get_rescue_site_site_name(){
		let url = "~/api/rescue_site/get_list?like=0";
				this.$get(url, { page: 1, size: 10, "site_name": this.query.word }, (json) => {
		  if (json.result) {
			var result_rescue_site_site_name = json.result.list;
			result_rescue_site_site_name.map(o => o.title = o['site_name'])
	  			this.result_rescue_site_site_name = result_rescue_site_site_name
		 	}
		});
	},
						/**
	 * 获取site_type
	 */
	get_rescue_site_site_type(){
		let url = "~/api/rescue_site/get_list?like=0";
				this.$get(url, { page: 1, size: 10, "site_type": this.query.word }, (json) => {
		  if (json.result) {
			var result_rescue_site_site_type = json.result.list;
			result_rescue_site_site_type.map(o => o.title = o['site_type'])
	  			this.result_rescue_site_site_type = result_rescue_site_site_type
		 	}
		});
	},
																															/**
	 * 获取site_name
	 */
	get_containment_information_site_name(){
		let url = "~/api/containment_information/get_list?like=0";
				this.$get(url, { page: 1, size: 10, "site_name": this.query.word }, (json) => {
		  if (json.result) {
			var result_containment_information_site_name = json.result.list;
			result_containment_information_site_name.map(o => o.title = o['site_name'])
	  			this.result_containment_information_site_name = result_containment_information_site_name
		 	}
		});
	},
																		/**
	 * 获取pet_name
	 */
	get_containment_information_pet_name(){
		let url = "~/api/containment_information/get_list?like=0";
				this.$get(url, { page: 1, size: 10, "pet_name": this.query.word }, (json) => {
		  if (json.result) {
			var result_containment_information_pet_name = json.result.list;
			result_containment_information_pet_name.map(o => o.title = o['pet_name'])
	  			this.result_containment_information_pet_name = result_containment_information_pet_name
		 	}
		});
	},
												/**
	 * 获取containment_time
	 */
	get_containment_information_containment_time(){
		let url = "~/api/containment_information/get_list?like=0";
				this.$get(url, { page: 1, size: 10, "containment_time": this.query.word }, (json) => {
		  if (json.result) {
			var result_containment_information_containment_time = json.result.list;
			result_containment_information_containment_time.map(o => o.title = o['containment_time'])
	  			this.result_containment_information_containment_time = result_containment_information_containment_time
		 	}
		});
	},
																/**
	 * 获取pet_name
	 */
	get_pet_information_pet_name(){
		let url = "~/api/pet_information/get_list?like=0";
				this.$get(url, { page: 1, size: 10, "pet_name": this.query.word }, (json) => {
		  if (json.result) {
			var result_pet_information_pet_name = json.result.list;
			result_pet_information_pet_name.map(o => o.title = o['pet_name'])
	  			this.result_pet_information_pet_name = result_pet_information_pet_name
		 	}
		});
	},
												/**
	 * 获取adoption_status
	 */
	get_pet_information_adoption_status(){
		let url = "~/api/pet_information/get_list?like=0";
				this.$get(url, { page: 1, size: 10, "adoption_status": this.query.word }, (json) => {
		  if (json.result) {
			var result_pet_information_adoption_status = json.result.list;
			result_pet_information_adoption_status.map(o => o.title = o['adoption_status'])
	  			this.result_pet_information_adoption_status = result_pet_information_adoption_status
		 	}
		});
	},
																									/**
	 * 获取pet_name
	 */
	get_application_for_adoption_pet_name(){
		let url = "~/api/application_for_adoption/get_list?like=0";
				url = url+"&examine_state=已通过";
				this.$get(url, { page: 1, size: 10, "pet_name": this.query.word }, (json) => {
		  if (json.result) {
			var result_application_for_adoption_pet_name = json.result.list;
			result_application_for_adoption_pet_name.map(o => o.title = o['pet_name'])
	  			this.result_application_for_adoption_pet_name = result_application_for_adoption_pet_name
		 	}
		});
	},
																								/**
	 * 获取application_time
	 */
	get_application_for_adoption_application_time(){
		let url = "~/api/application_for_adoption/get_list?like=0";
				url = url+"&examine_state=已通过";
				this.$get(url, { page: 1, size: 10, "application_time": this.query.word }, (json) => {
		  if (json.result) {
			var result_application_for_adoption_application_time = json.result.list;
			result_application_for_adoption_application_time.map(o => o.title = o['application_time'])
	  			this.result_application_for_adoption_application_time = result_application_for_adoption_application_time
		 	}
		});
	},
																																					/**
	 * 获取return_visit_time
	 */
	get_adoption_tracking_return_visit_time(){
		let url = "~/api/adoption_tracking/get_list?like=0";
				this.$get(url, { page: 1, size: 10, "return_visit_time": this.query.word }, (json) => {
		  if (json.result) {
			var result_adoption_tracking_return_visit_time = json.result.list;
			result_adoption_tracking_return_visit_time.map(o => o.title = o['return_visit_time'])
	  			this.result_adoption_tracking_return_visit_time = result_adoption_tracking_return_visit_time
		 	}
		});
	},
						/**
	 * 获取return_visit_method
	 */
	get_adoption_tracking_return_visit_method(){
		let url = "~/api/adoption_tracking/get_list?like=0";
				this.$get(url, { page: 1, size: 10, "return_visit_method": this.query.word }, (json) => {
		  if (json.result) {
			var result_adoption_tracking_return_visit_method = json.result.list;
			result_adoption_tracking_return_visit_method.map(o => o.title = o['return_visit_method'])
	  			this.result_adoption_tracking_return_visit_method = result_adoption_tracking_return_visit_method
		 	}
		});
	},
																/**
	 * 获取hospital_name
	 */
	get_pet_hospital_hospital_name(){
		let url = "~/api/pet_hospital/get_list?like=0";
				this.$get(url, { page: 1, size: 10, "hospital_name": this.query.word }, (json) => {
		  if (json.result) {
			var result_pet_hospital_hospital_name = json.result.list;
			result_pet_hospital_hospital_name.map(o => o.title = o['hospital_name'])
	  			this.result_pet_hospital_hospital_name = result_pet_hospital_hospital_name
		 	}
		});
	},
												/**
	 * 获取hospital_phone
	 */
	get_pet_hospital_hospital_phone(){
		let url = "~/api/pet_hospital/get_list?like=0";
				this.$get(url, { page: 1, size: 10, "hospital_phone": this.query.word }, (json) => {
		  if (json.result) {
			var result_pet_hospital_hospital_phone = json.result.list;
			result_pet_hospital_hospital_phone.map(o => o.title = o['hospital_phone'])
	  			this.result_pet_hospital_hospital_phone = result_pet_hospital_hospital_phone
		 	}
		});
	},
																						/**
	 * 获取inspection_items
	 */
	get_inspection_items_inspection_items(){
		let url = "~/api/inspection_items/get_list?like=0";
				this.$get(url, { page: 1, size: 10, "inspection_items": this.query.word }, (json) => {
		  if (json.result) {
			var result_inspection_items_inspection_items = json.result.list;
			result_inspection_items_inspection_items.map(o => o.title = o['inspection_items'])
	  			this.result_inspection_items_inspection_items = result_inspection_items_inspection_items
		 	}
		});
	},
													/**
	 * 获取hospital_name
	 */
	get_appointment_inspection_hospital_name(){
		let url = "~/api/appointment_inspection/get_list?like=0";
				url = url+"&examine_state=已通过";
				this.$get(url, { page: 1, size: 10, "hospital_name": this.query.word }, (json) => {
		  if (json.result) {
			var result_appointment_inspection_hospital_name = json.result.list;
			result_appointment_inspection_hospital_name.map(o => o.title = o['hospital_name'])
	  			this.result_appointment_inspection_hospital_name = result_appointment_inspection_hospital_name
		 	}
		});
	},
																																	/**
	 * 获取appointment_time
	 */
	get_appointment_inspection_appointment_time(){
		let url = "~/api/appointment_inspection/get_list?like=0";
				url = url+"&examine_state=已通过";
				this.$get(url, { page: 1, size: 10, "appointment_time": this.query.word }, (json) => {
		  if (json.result) {
			var result_appointment_inspection_appointment_time = json.result.list;
			result_appointment_inspection_appointment_time.map(o => o.title = o['appointment_time'])
	  			this.result_appointment_inspection_appointment_time = result_appointment_inspection_appointment_time
		 	}
		});
	},
													/**
	 * 获取hospital_name
	 */
	get_health_check_hospital_name(){
		let url = "~/api/health_check/get_list?like=0";
				this.$get(url, { page: 1, size: 10, "hospital_name": this.query.word }, (json) => {
		  if (json.result) {
			var result_health_check_hospital_name = json.result.list;
			result_health_check_hospital_name.map(o => o.title = o['hospital_name'])
	  			this.result_health_check_hospital_name = result_health_check_hospital_name
		 	}
		});
	},
																											/**
	 * 获取inspection_time
	 */
	get_health_check_inspection_time(){
		let url = "~/api/health_check/get_list?like=0";
				this.$get(url, { page: 1, size: 10, "inspection_time": this.query.word }, (json) => {
		  if (json.result) {
			var result_health_check_inspection_time = json.result.list;
			result_health_check_inspection_time.map(o => o.title = o['inspection_time'])
	  			this.result_health_check_inspection_time = result_health_check_inspection_time
		 	}
		});
	},
																			/**
	 * 获取hospital_name
	 */
	get_treatment_records_hospital_name(){
		let url = "~/api/treatment_records/get_list?like=0";
				this.$get(url, { page: 1, size: 10, "hospital_name": this.query.word }, (json) => {
		  if (json.result) {
			var result_treatment_records_hospital_name = json.result.list;
			result_treatment_records_hospital_name.map(o => o.title = o['hospital_name'])
	  			this.result_treatment_records_hospital_name = result_treatment_records_hospital_name
		 	}
		});
	},
																																							/**
	 * 获取recording_time
	 */
	get_treatment_records_recording_time(){
		let url = "~/api/treatment_records/get_list?like=0";
				this.$get(url, { page: 1, size: 10, "recording_time": this.query.word }, (json) => {
		  if (json.result) {
			var result_treatment_records_recording_time = json.result.list;
			result_treatment_records_recording_time.map(o => o.title = o['recording_time'])
	  			this.result_treatment_records_recording_time = result_treatment_records_recording_time
		 	}
		});
	},
													/**
	 * 获取hospital_name
	 */
	get_medication_records_hospital_name(){
		let url = "~/api/medication_records/get_list?like=0";
				this.$get(url, { page: 1, size: 10, "hospital_name": this.query.word }, (json) => {
		  if (json.result) {
			var result_medication_records_hospital_name = json.result.list;
			result_medication_records_hospital_name.map(o => o.title = o['hospital_name'])
	  			this.result_medication_records_hospital_name = result_medication_records_hospital_name
		 	}
		});
	},
																																							/**
	 * 获取recording_time
	 */
	get_medication_records_recording_time(){
		let url = "~/api/medication_records/get_list?like=0";
				this.$get(url, { page: 1, size: 10, "recording_time": this.query.word }, (json) => {
		  if (json.result) {
			var result_medication_records_recording_time = json.result.list;
			result_medication_records_recording_time.map(o => o.title = o['recording_time'])
	  			this.result_medication_records_recording_time = result_medication_records_recording_time
		 	}
		});
	},
																						/**
	 * 获取pet_name
	 */
	get_pet_loss_reporting_pet_name(){
		let url = "~/api/pet_loss_reporting/get_list?like=0";
				this.$get(url, { page: 1, size: 10, "pet_name": this.query.word }, (json) => {
		  if (json.result) {
			var result_pet_loss_reporting_pet_name = json.result.list;
			result_pet_loss_reporting_pet_name.map(o => o.title = o['pet_name'])
	  			this.result_pet_loss_reporting_pet_name = result_pet_loss_reporting_pet_name
		 	}
		});
	},
						/**
	 * 获取pet_color
	 */
	get_pet_loss_reporting_pet_color(){
		let url = "~/api/pet_loss_reporting/get_list?like=0";
				this.$get(url, { page: 1, size: 10, "pet_color": this.query.word }, (json) => {
		  if (json.result) {
			var result_pet_loss_reporting_pet_color = json.result.list;
			result_pet_loss_reporting_pet_color.map(o => o.title = o['pet_color'])
	  			this.result_pet_loss_reporting_pet_color = result_pet_loss_reporting_pet_color
		 	}
		});
	},
																			/**
	 * 获取product_number
	 */
	get_pet_store_product_number(){
		let url = "~/api/pet_store/get_list?like=0";
				this.$get(url, { page: 1, size: 10, "product_number": this.query.word }, (json) => {
		  if (json.result) {
			var result_pet_store_product_number = json.result.list;
			result_pet_store_product_number.map(o => o.title = o['product_number'])
	  			this.result_pet_store_product_number = result_pet_store_product_number
		 	}
		});
	},
						/**
	 * 获取product_specifications
	 */
	get_pet_store_product_specifications(){
		let url = "~/api/pet_store/get_list?like=0";
				this.$get(url, { page: 1, size: 10, "product_specifications": this.query.word }, (json) => {
		  if (json.result) {
			var result_pet_store_product_specifications = json.result.list;
			result_pet_store_product_specifications.map(o => o.title = o['product_specifications'])
	  			this.result_pet_store_product_specifications = result_pet_store_product_specifications
		 	}
		});
	},
						
  },
  components: { list_result_search },
	created(){
    this.query.word = this.$route.query.word || "";
  },
  mounted() {
	this.get_goods();
	this.get_article();
	this.get_forum();
					this.get_registered_user_user_name();
							this.get_registered_user_user_gender();
																							this.get_volunteer_information_service_areas();
							this.get_volunteer_information_ways_of_participation();
																				this.get_rescue_site_site_name();
							this.get_rescue_site_site_type();
																																this.get_containment_information_site_name();
																			this.get_containment_information_pet_name();
													this.get_containment_information_containment_time();
																	this.get_pet_information_pet_name();
													this.get_pet_information_adoption_status();
																										this.get_application_for_adoption_pet_name();
																									this.get_application_for_adoption_application_time();
																																						this.get_adoption_tracking_return_visit_time();
							this.get_adoption_tracking_return_visit_method();
																	this.get_pet_hospital_hospital_name();
													this.get_pet_hospital_hospital_phone();
																							this.get_inspection_items_inspection_items();
														this.get_appointment_inspection_hospital_name();
																																		this.get_appointment_inspection_appointment_time();
														this.get_health_check_hospital_name();
																												this.get_health_check_inspection_time();
																				this.get_treatment_records_hospital_name();
																																								this.get_treatment_records_recording_time();
														this.get_medication_records_hospital_name();
																																								this.get_medication_records_recording_time();
																							this.get_pet_loss_reporting_pet_name();
							this.get_pet_loss_reporting_pet_color();
																				this.get_pet_store_product_number();
							this.get_pet_store_product_specifications();
						  },
  watch: {
	$route() {
	  $.push(this.query, this.$route.query);
	  this.get_goods();
	  this.get_article();
	  this.get_forum();
				  this.get_registered_user_user_name();
						  this.get_registered_user_user_gender();
																						  this.get_volunteer_information_service_areas();
						  this.get_volunteer_information_ways_of_participation();
																			  this.get_rescue_site_site_name();
						  this.get_rescue_site_site_type();
																															  this.get_containment_information_site_name();
																		  this.get_containment_information_pet_name();
												  this.get_containment_information_containment_time();
																  this.get_pet_information_pet_name();
												  this.get_pet_information_adoption_status();
																									  this.get_application_for_adoption_pet_name();
																								  this.get_application_for_adoption_application_time();
																																					  this.get_adoption_tracking_return_visit_time();
						  this.get_adoption_tracking_return_visit_method();
																  this.get_pet_hospital_hospital_name();
												  this.get_pet_hospital_hospital_phone();
																						  this.get_inspection_items_inspection_items();
													  this.get_appointment_inspection_hospital_name();
																																	  this.get_appointment_inspection_appointment_time();
													  this.get_health_check_hospital_name();
																											  this.get_health_check_inspection_time();
																			  this.get_treatment_records_hospital_name();
																																							  this.get_treatment_records_recording_time();
													  this.get_medication_records_hospital_name();
																																							  this.get_medication_records_recording_time();
																						  this.get_pet_loss_reporting_pet_name();
						  this.get_pet_loss_reporting_pet_color();
																			  this.get_pet_store_product_number();
						  this.get_pet_store_product_specifications();
							},
  },
};
</script>

<style scoped>
.card_search {
  text-align: center;
}
.card_result_search>.title {
  text-align: center;
  padding: 10px 0;
}
</style>

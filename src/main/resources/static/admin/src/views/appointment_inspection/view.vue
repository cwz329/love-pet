<template>
	<el-main class="bg edit_wrap comtable_e">
		<el-form ref="form" :model="form" status-icon label-width="120px" v-if="is_view()">
		<el-row class="row_ce"> 
							<el-col v-if="$check_field('get','hospital_number') || $check_field('add','hospital_number') || $check_field('set','hospital_number')" :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
							<el-form-item label="医院编号" prop="hospital_number">
															<el-input id="hospital_number" v-model="form['hospital_number']" placeholder="请输入医院编号"
							  v-if="(form['appointment_inspection_id'] && $check_field('set','hospital_number')) || (!form['appointment_inspection_id'] && $check_field('add','hospital_number'))" :disabled="disabledObj['hospital_number_isDisabled']"></el-input>
					<div v-else-if="$check_field('get','hospital_number')">{{form['hospital_number']}}</div>
											</el-form-item>
			</el-col>
								<el-col v-if="$check_field('get','hospital_name') || $check_field('add','hospital_name') || $check_field('set','hospital_name')" :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
							<el-form-item label="医院名称" prop="hospital_name">
															<el-input id="hospital_name" v-model="form['hospital_name']" placeholder="请输入医院名称"
							  v-if="(form['appointment_inspection_id'] && $check_field('set','hospital_name')) || (!form['appointment_inspection_id'] && $check_field('add','hospital_name'))" :disabled="disabledObj['hospital_name_isDisabled']"></el-input>
					<div v-else-if="$check_field('get','hospital_name')">{{form['hospital_name']}}</div>
											</el-form-item>
			</el-col>
								<el-col v-if="$check_field('get','hospital_qualification') || $check_field('add','hospital_qualification') || $check_field('set','hospital_qualification')" :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
							<el-form-item label="医院资质" prop="hospital_qualification">
															<el-input id="hospital_qualification" v-model="form['hospital_qualification']" placeholder="请输入医院资质"
							  v-if="(form['appointment_inspection_id'] && $check_field('set','hospital_qualification')) || (!form['appointment_inspection_id'] && $check_field('add','hospital_qualification'))" :disabled="disabledObj['hospital_qualification_isDisabled']"></el-input>
					<div v-else-if="$check_field('get','hospital_qualification')">{{form['hospital_qualification']}}</div>
											</el-form-item>
			</el-col>
								<el-col v-if="$check_field('get','working_time') || $check_field('add','working_time') || $check_field('set','working_time')" :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
							<el-form-item label="工作时间" prop="working_time">
															<el-input id="working_time" v-model="form['working_time']" placeholder="请输入工作时间"
							  v-if="(form['appointment_inspection_id'] && $check_field('set','working_time')) || (!form['appointment_inspection_id'] && $check_field('add','working_time'))" :disabled="disabledObj['working_time_isDisabled']"></el-input>
					<div v-else-if="$check_field('get','working_time')">{{form['working_time']}}</div>
											</el-form-item>
			</el-col>
								<el-col v-if="$check_field('get','regular_service') || $check_field('add','regular_service') || $check_field('set','regular_service')" :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
							<el-form-item label="常规服务" prop="regular_service">
											<el-input type="textarea" id="regular_service" v-model="form['regular_service']" placeholder="请输入常规服务"
						v-if="(form['appointment_inspection_id'] && $check_field('set','regular_service')) || (!form['appointment_inspection_id'] && $check_field('add','regular_service'))" :disabled="disabledObj['regular_service_isDisabled']"></el-input>
					<div v-else-if="$check_field('get','regular_service')">{{form['regular_service']}}</div>
							</el-form-item>
			</el-col>
								<el-col v-if="$check_field('get','featured_services') || $check_field('add','featured_services') || $check_field('set','featured_services')" :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
							<el-form-item label="特色服务" prop="featured_services">
											<el-input type="textarea" id="featured_services" v-model="form['featured_services']" placeholder="请输入特色服务"
						v-if="(form['appointment_inspection_id'] && $check_field('set','featured_services')) || (!form['appointment_inspection_id'] && $check_field('add','featured_services'))" :disabled="disabledObj['featured_services_isDisabled']"></el-input>
					<div v-else-if="$check_field('get','featured_services')">{{form['featured_services']}}</div>
							</el-form-item>
			</el-col>
								<el-col v-if="$check_field('get','registered_user') || $check_field('add','registered_user') || $check_field('set','registered_user')" :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
							<el-form-item label="注册用户" prop="registered_user">
																					<div v-if="user_group !== '管理员'">
							{{ get_user_session_registered_user(form['registered_user']) }}
							<el-select v-if="(form['appointment_inspection_id'] && $check_field('set','registered_user')) || (!form['appointment_inspection_id'] && $check_field('add','registered_user'))" id="registered_user" v-model="form['registered_user']" :disabled="disabledObj['registered_user_isDisabled']">
								<el-option v-for="o in list_user_registered_user" :key="o['username']" :label="o['nickname'] + '-' + o['username']"
										   :value="o['user_id']">
								</el-option>
							</el-select>
							<el-select v-else-if="$check_field('get','registered_user')" id="registered_user" v-model="form['registered_user']" :disabled="true">
								<el-option v-for="o in list_user_registered_user" :key="o['username']" :label="o['nickname'] + '-' + o['username']"
										   :value="o['user_id']">
								</el-option>
							</el-select>
						</div>
						<el-select v-else id="registered_user" v-model="form['registered_user']" :disabled="disabledObj['registered_user_isDisabled']">
							<el-option v-for="o in list_user_registered_user" :key="o['username']" :label="o['nickname'] + '-' + o['username']"
									   :value="o['user_id']">
							</el-option>
						</el-select>
																</el-form-item>
			</el-col>
								<el-col v-if="$check_field('get','user_name') || $check_field('add','user_name') || $check_field('set','user_name')" :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
							<el-form-item label="用户姓名" prop="user_name">
															<el-input id="user_name" v-model="form['user_name']" placeholder="请输入用户姓名"
							  v-if="(form['appointment_inspection_id'] && $check_field('set','user_name')) || (!form['appointment_inspection_id'] && $check_field('add','user_name'))" :disabled="disabledObj['user_name_isDisabled']"></el-input>
					<div v-else-if="$check_field('get','user_name')">{{form['user_name']}}</div>
											</el-form-item>
			</el-col>
								<el-col v-if="$check_field('get','pet_name') || $check_field('add','pet_name') || $check_field('set','pet_name')" :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
							<el-form-item label="宠物名称" prop="pet_name">
															<el-input id="pet_name" v-model="form['pet_name']" placeholder="请输入宠物名称"
							  v-if="(form['appointment_inspection_id'] && $check_field('set','pet_name')) || (!form['appointment_inspection_id'] && $check_field('add','pet_name'))" :disabled="disabledObj['pet_name_isDisabled']"></el-input>
					<div v-else-if="$check_field('get','pet_name')">{{form['pet_name']}}</div>
											</el-form-item>
			</el-col>
								<el-col v-if="$check_field('get','pet_age') || $check_field('add','pet_age') || $check_field('set','pet_age')" :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
							<el-form-item label="宠物年龄" prop="pet_age">
											<el-input-number id="pet_age" v-model.number="form['pet_age']"
						v-if="(form['appointment_inspection_id'] && $check_field('set','pet_age')) || (!form['appointment_inspection_id'] && $check_field('add','pet_age'))" :disabled="disabledObj['pet_age_isDisabled']"></el-input-number>
					<div v-else-if="$check_field('get','pet_age')">{{form['pet_age']}}</div>
							</el-form-item>
			</el-col>
								<el-col v-if="$check_field('get','pet_type') || $check_field('add','pet_type') || $check_field('set','pet_type')" :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
							<el-form-item label="宠物类型" prop="pet_type">
															<el-input id="pet_type" v-model="form['pet_type']" placeholder="请输入宠物类型"
							  v-if="(form['appointment_inspection_id'] && $check_field('set','pet_type')) || (!form['appointment_inspection_id'] && $check_field('add','pet_type'))" :disabled="disabledObj['pet_type_isDisabled']"></el-input>
					<div v-else-if="$check_field('get','pet_type')">{{form['pet_type']}}</div>
											</el-form-item>
			</el-col>
								<el-col v-if="$check_field('get','appointment_time') || $check_field('add','appointment_time') || $check_field('set','appointment_time')" :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
							<el-form-item label="预约时间" prop="appointment_time">
											<el-date-picker :disabled="disabledObj['appointment_time_isDisabled']" v-if="(form['appointment_inspection_id'] && $check_field('set','appointment_time')) || (!form['appointment_inspection_id'] && $check_field('add','appointment_time'))" id="appointment_time"
						v-model="form['appointment_time']" type="datetime" placeholder="选择日期时间">
					</el-date-picker>
					<div v-else-if="$check_field('get','appointment_time')">{{form['appointment_time']}}</div>
							</el-form-item>
			</el-col>
								<el-col v-if="$check_field('get','appointment_reason') || $check_field('add','appointment_reason') || $check_field('set','appointment_reason')" :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
							<el-form-item label="预约缘由" prop="appointment_reason">
											<el-input type="textarea" id="appointment_reason" v-model="form['appointment_reason']" placeholder="请输入预约缘由"
						v-if="(form['appointment_inspection_id'] && $check_field('set','appointment_reason')) || (!form['appointment_inspection_id'] && $check_field('add','appointment_reason'))" :disabled="disabledObj['appointment_reason_isDisabled']"></el-input>
					<div v-else-if="$check_field('get','appointment_reason')">{{form['appointment_reason']}}</div>
							</el-form-item>
			</el-col>
								<el-col :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
				<el-form-item label="审核状态" prop="examine_state">
					<el-select id="examine_state" v-model="form['examine_state']"
						v-if="(form['examine_state'] && $check_examine()) || (!form['examine_state'] && $check_examine())" :disabled="true">
						<el-option key="未审核" label="未审核" value="未审核"></el-option>
						<el-option key="已通过" label="已通过" value="已通过"></el-option>
						<el-option key="未通过" label="未通过" value="未通过"></el-option>
					</el-select>
					<div v-else>{{form["examine_state"]}}</div>
				</el-form-item>
			</el-col>
		
	
	
		
		
						<el-col :xs="24" :sm="12" :lg="8" class="el_form_item_warp" v-if="!form['source_user_id'] && 0 > 0">
			  <el-form-item label="健康检查限次">
				<el-input id="limit_times" v-model="form['health_check_limit_times']" placeholder="健康检查限制次数，0为不限"
						  v-if="$check_option('/appointment_inspection/view','can_limits')"
				></el-input>
				<div v-else-if="$check_action('/appointment_inspection/view','get')" v-html="form['health_check_limit_times']"></div>
			  </el-form-item>
			</el-col>
			
	
	
		
		
	
		</el-row>
			<el-col :xs="24" :sm="12" :lg="8" class="el_form_btn_warp">
				<el-form-item v-if="$check_action('/appointment_inspection/view','set') || $check_action('/appointment_inspection/view','add')">
					<el-button type="primary" @click="submit()">提交</el-button>
					<el-button @click="cancel()">取消</el-button>
				</el-form-item>
				<el-form-item v-else>
					<el-button @click="cancel()">返回</el-button>
				</el-form-item>
			</el-col>

		</el-form>
	</el-main>
</template>

<script>
	import mixin from "@/mixins/page.js";
	export default {
		mixins: [mixin],
		data() {
			return {
				field: "appointment_inspection_id",
				url_add: "~/api/appointment_inspection/add?",
				url_set: "~/api/appointment_inspection/set?",
				url_get_obj: "~/api/appointment_inspection/get_obj?",
				url_upload: "~/api/appointment_inspection/upload?",

				query: {
					"appointment_inspection_id": 0,
				},

				form: {
								"hospital_number":  '', // 医院编号
										"hospital_name":  '', // 医院名称
										"hospital_qualification":  '', // 医院资质
										"working_time":  '', // 工作时间
										"regular_service":  '', // 常规服务
										"featured_services":  '', // 特色服务
										"registered_user": 0, // 注册用户
										"user_name":  '', // 用户姓名
										"pet_name":  '', // 宠物名称
										"pet_age":  0, // 宠物年龄
										"pet_type":  '', // 宠物类型
										"appointment_time":  '', // 预约时间
										"appointment_reason":  '', // 预约缘由
									"examine_state": "未审核",
								"appointment_inspection_id": 0, // ID
													"health_check_limit_times": 0, // 健康检查限制次数
												},
				disabledObj:{
								"hospital_number_isDisabled": false,
										"hospital_name_isDisabled": false,
										"hospital_qualification_isDisabled": false,
										"working_time_isDisabled": false,
										"regular_service_isDisabled": false,
										"featured_services_isDisabled": false,
										"registered_user_isDisabled": false,
										"user_name_isDisabled": false,
										"pet_name_isDisabled": false,
					          			"pet_age_isDisabled": false,
										"pet_type_isDisabled": false,
										"appointment_time_isDisabled": false,
										"appointment_reason_isDisabled": false,
										},

	
			
			
			
			
			
			
					// 用户列表
				list_user_registered_user: [],
						// 用户组
				group_user_registered_user: "",
					
			
			
			
			
			
		
			}
		},
		methods: {

	
	
			
	
			
	
			
	
			
	
			
	
			
	
				/**
			 * 获取注册用户用户列表
			 */
			async get_list_user_registered_user() {
                var json = await this.$get("~/api/user/get_list?user_group=注册用户");
                if(json.result && json.result.list){
                    this.list_user_registered_user = json.result.list;
                }
                else if(json.error){
                    console.error(json.error);
                }
			},
					/**
			 * 获取注册用户用户组
			 */
			async get_group_user_registered_user() {
							this.form["registered_user"] = this.user.user_id;
							var json = await this.$get("~/api/user_group/get_obj?name=注册用户");
				if(json.result && json.result.obj){
					this.group_user_registered_user = json.result.obj;
				}
				else if(json.error){
					console.error(json.error);
				}
			},
			get_user_session_registered_user(id){
				var _this = this;
				var user_id = {"user_id":id}
				var url = "~/api/"+_this.group_user_registered_user.source_table+"/get_obj?"
				this.$get(url, user_id, function(res) {
					if (res.result && res.result.obj) {
						var arr = []
						for (let key in res.result.obj) {
							arr.push(key)
						}
						var arrForm = []
									for (let key in _this.form) {
							arrForm.push(key)
						}
												_this.form["registered_user"] = id
									_this.disabledObj['registered_user' + '_isDisabled'] = true
						for (var i=0;i<arr.length;i++){
						  if (arr[i]!=='examine_state' && arr[i]!=='examine_reply') {
							for (var j = 0; j < arrForm.length; j++) {
							  if (arr[i] === arrForm[j]) {
								if (arr[i] !== "registered_user") {
			                      _this.form[arrForm[j]] = res.result.obj[arr[i]]
			                      _this.disabledObj[arrForm[j] + '_isDisabled'] = true
								  break;
								} else {
								  _this.disabledObj[arrForm[j] + '_isDisabled'] = true
								}
							  }
							}
						  }
						}
					}
				});
			},
					get_user_registered_user(id){
				var obj = this.list_user_registered_user.getObj({"user_id":id});
				var ret = "";
				if(obj){
					if(obj.nickname){
						ret = obj.nickname;}
					else{
						ret = obj.username;
					}
				}
				return ret;
			},
			
	
			
	
			
	
			
	
			
	
			
	
		
			/**
			 * 获取对象之前
			 * @param {Object} param
			 */
			get_obj_before(param) {
				var form = "";
																							// 获取缓存数据附加
				form = $.db.get("form");
						if(form != null){
					if("examine_state" in form){
						delete form.examine_state
					}
							}
									$.push(this.form ,form);
																						
				if(this.form && form){
					Object.keys(this.form).forEach(key => {
						Object.keys(form).forEach(dbKey => {
							// if(dbKey === "charging_standard"){
							// 	this.form['charging_rules'] = form[dbKey];
							// 	this.disabledObj['charging_rules_isDisabled'] = true;
							// };
							if(key === dbKey){
								this.disabledObj[key+'_isDisabled'] = true;
								this.form[key] = form[dbKey]
							}
							if(dbKey === "source_table"){
								this.form['source_table'] = form[dbKey];
							}
							if(dbKey === "source_id"){
								this.form['source_id'] = form[dbKey];
							}
							if(dbKey === "source_user_id"){
								this.form['source_user_id'] = form[dbKey];
							}
						})
					})
				}
												        if (this.form["appointment_time"] && JSON.stringify(this.form["appointment_time"]).indexOf("-")===-1){
            this.form["appointment_time"] = this.$toTime(parseInt(this.form["appointment_time"]),"yyyy-MM-dd hh:mm:ss")
        }
						$.db.del("form");

				return param;
			},

			/**
			 * 获取对象之后
			 * @param {Object} json
			 * @param {Object} func
			 */
			get_obj_after(json, func){
																																																												if(this.form["appointment_time"]=="0000-00-00 00:00:00"){
				  this.form["appointment_time"] = null;
				}
				if(parseInt(this.form["appointment_time"]) > 9999){
					this.form["appointment_time"] = this.$toTime(parseInt(this.form["appointment_time"]),"yyyy-MM-dd hh:mm:ss")
				}
										

			},

																																																																																																							async submit(param, func){
				if (!param) {
					param = this.form;
				}
						
				var pm = this.events("submit_before", Object.assign({}, param)) || param;
				var msg = await this.events("submit_check", pm);
				var ret;
				if (msg) {
					this.$toast(msg, 'danger');
				} else {
																																																																																																						ret = this.events("submit_main", pm, func);
				}
				return ret;
			},
			
			/**
			 * 提交前验证事件
			 * @param {Object} 请求参数
			 * @return {String} 验证成功返回null, 失败返回错误提示
			 */
						submit_check(param) {
					
																																																																																																																																if (!param.appointment_time){
					return "预约时间不能为空";
				}
																											return null;
			},

			is_view(){
				// var bl = this.user_group == "管理员";
				var bl = false;

				if(!bl){
					bl = this.$check_action('/appointment_inspection/table','add');
					console.log(bl ? "你有表格添加权限视作有添加权限" : "你没有表格添加权限");
				}
				if(!bl){
					bl = this.$check_action('/appointment_inspection/table','set');
					console.log(bl ? "你有表格添加权限视作有修改权限" : "你没有表格修改权限");
				}
				if(!bl){
					bl = this.$check_action('/appointment_inspection/view','add');
					console.log(bl ? "你有视图添加权限视作有添加权限" : "你没有视图添加权限");
				}
				if(!bl){
					bl = this.$check_action('/appointment_inspection/view','set');
					console.log(bl ? "你有视图修改权限视作有修改权限" : "你没有视图修改权限");
				}
				if(!bl){
					bl = this.$check_action('/appointment_inspection/view','get');
					console.log(bl ? "你有视图查询权限视作有查询权限" : "你没有视图查询权限");
				}

				console.log(bl ? "具有当前页面的查看权，请注意这不代表你有字段的查看权" : "无权查看当前页，请注意即便有字段查询权限没有页面查询权限也不行");

				return bl;
			},
			/**
			 * 上传文件
			 * @param {Object} param
			 */
			uploadimg(param) {
				this.uploadFile(param.file, "avatar");
			},

		},
		created() {
																	this.get_list_user_registered_user();
					this.get_group_user_registered_user();
																	},
	}
</script>

<style>
	.avatar-uploader .el-upload {
		border: 1px dashed #d9d9d9;
		border-radius: 6px;
		cursor: pointer;
		position: relative;
		overflow: hidden;
	}

	.avatar-uploader .el-upload:hover {
		border-color: #409EFF;
	}

	.avatar-uploader-icon {
		font-size: 28px;
		color: #8c939d;
		width: 178px;
		height: 178px;
		line-height: 178px;
		text-align: center;
	}

	.avatar {
		width: 178px;
		height: 178px;
		display: block;
	}
	
	.img_multiple{
		overflow: hidden;
	}
	.img_multiple .img_block{
		float: left;
		margin-right: 5px;
		margin-bottom: 5px;
		position: relative;
	}
	.img_multiple .img_block img{
		height: 100px;
		width: auto;
	}
	.img_multiple .img_del{
		position: absolute;
		top: 5px;
		right: 5px;
		width: 20px;
		height: 20px;
		background: #0000008a;
		color: #fff;
		line-height: 20px;
		text-align: center;
		border-radius: 100%;
		cursor: pointer;
	}




	
</style>

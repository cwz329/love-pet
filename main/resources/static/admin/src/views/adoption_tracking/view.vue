<template>
	<el-main class="bg edit_wrap comtable_e">
		<el-form ref="form" :model="form" status-icon label-width="120px" v-if="is_view()">
		<el-row class="row_ce"> 
							<el-col v-if="$check_field('get','pet_number') || $check_field('add','pet_number') || $check_field('set','pet_number')" :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
							<el-form-item label="宠物编号" prop="pet_number">
															<el-input id="pet_number" v-model="form['pet_number']" placeholder="请输入宠物编号"
							  v-if="(form['adoption_tracking_id'] && $check_field('set','pet_number')) || (!form['adoption_tracking_id'] && $check_field('add','pet_number'))" :disabled="disabledObj['pet_number_isDisabled']"></el-input>
					<div v-else-if="$check_field('get','pet_number')">{{form['pet_number']}}</div>
											</el-form-item>
			</el-col>
								<el-col v-if="$check_field('get','pet_name') || $check_field('add','pet_name') || $check_field('set','pet_name')" :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
							<el-form-item label="宠物名称" prop="pet_name">
															<el-input id="pet_name" v-model="form['pet_name']" placeholder="请输入宠物名称"
							  v-if="(form['adoption_tracking_id'] && $check_field('set','pet_name')) || (!form['adoption_tracking_id'] && $check_field('add','pet_name'))" :disabled="disabledObj['pet_name_isDisabled']"></el-input>
					<div v-else-if="$check_field('get','pet_name')">{{form['pet_name']}}</div>
											</el-form-item>
			</el-col>
								<el-col v-if="$check_field('get','pet_age') || $check_field('add','pet_age') || $check_field('set','pet_age')" :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
							<el-form-item label="宠物年龄" prop="pet_age">
											<el-input-number id="pet_age" v-model.number="form['pet_age']"
						v-if="(form['adoption_tracking_id'] && $check_field('set','pet_age')) || (!form['adoption_tracking_id'] && $check_field('add','pet_age'))" :disabled="disabledObj['pet_age_isDisabled']"></el-input-number>
					<div v-else-if="$check_field('get','pet_age')">{{form['pet_age']}}</div>
							</el-form-item>
			</el-col>
								<el-col v-if="$check_field('get','pet_breed') || $check_field('add','pet_breed') || $check_field('set','pet_breed')" :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
							<el-form-item label="宠物品种" prop="pet_breed">
															<el-input id="pet_breed" v-model="form['pet_breed']" placeholder="请输入宠物品种"
							  v-if="(form['adoption_tracking_id'] && $check_field('set','pet_breed')) || (!form['adoption_tracking_id'] && $check_field('add','pet_breed'))" :disabled="disabledObj['pet_breed_isDisabled']"></el-input>
					<div v-else-if="$check_field('get','pet_breed')">{{form['pet_breed']}}</div>
											</el-form-item>
			</el-col>
								<el-col v-if="$check_field('get','adoption_status') || $check_field('add','adoption_status') || $check_field('set','adoption_status')" :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
							<el-form-item label="领养状态" prop="adoption_status">
															<el-input id="adoption_status" v-model="form['adoption_status']" placeholder="请输入领养状态"
							  v-if="(form['adoption_tracking_id'] && $check_field('set','adoption_status')) || (!form['adoption_tracking_id'] && $check_field('add','adoption_status'))" :disabled="disabledObj['adoption_status_isDisabled']"></el-input>
					<div v-else-if="$check_field('get','adoption_status')">{{form['adoption_status']}}</div>
											</el-form-item>
			</el-col>
								<el-col v-if="$check_field('get','health_status') || $check_field('add','health_status') || $check_field('set','health_status')" :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
							<el-form-item label="健康状况" prop="health_status">
															<el-input id="health_status" v-model="form['health_status']" placeholder="请输入健康状况"
							  v-if="(form['adoption_tracking_id'] && $check_field('set','health_status')) || (!form['adoption_tracking_id'] && $check_field('add','health_status'))" :disabled="disabledObj['health_status_isDisabled']"></el-input>
					<div v-else-if="$check_field('get','health_status')">{{form['health_status']}}</div>
											</el-form-item>
			</el-col>
								<el-col v-if="$check_field('get','registered_user') || $check_field('add','registered_user') || $check_field('set','registered_user')" :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
							<el-form-item label="注册用户" prop="registered_user">
																<el-select v-if="(form['adoption_tracking_id'] && $check_field('set','registered_user')) || (!form['adoption_tracking_id'] && $check_field('add','registered_user'))" id="registered_user" v-model="form['registered_user']" :disabled="disabledObj['registered_user_isDisabled']">
							<el-option v-for="o in list_user_registered_user" :key="o['username']" :label="o['nickname'] + '-' + o['username']"
									   :value="o['user_id']">
							</el-option>
						</el-select>
						<el-select v-else-if="$check_field('get','registered_user')" id="registered_user" v-model="form['registered_user']" :disabled="true">
							<el-option v-for="o in list_user_registered_user" :key="o['username']" :label="o['nickname'] + '-' + o['username']"
									   :value="o['user_id']">
							</el-option>
						</el-select>
											</el-form-item>
			</el-col>
								<el-col v-if="$check_field('get','user_name') || $check_field('add','user_name') || $check_field('set','user_name')" :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
							<el-form-item label="用户姓名" prop="user_name">
															<el-input id="user_name" v-model="form['user_name']" placeholder="请输入用户姓名"
							  v-if="(form['adoption_tracking_id'] && $check_field('set','user_name')) || (!form['adoption_tracking_id'] && $check_field('add','user_name'))" :disabled="disabledObj['user_name_isDisabled']"></el-input>
					<div v-else-if="$check_field('get','user_name')">{{form['user_name']}}</div>
											</el-form-item>
			</el-col>
								<el-col v-if="$check_field('get','application_time') || $check_field('add','application_time') || $check_field('set','application_time')" :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
							<el-form-item label="申请时间" prop="application_time">
											<el-date-picker :disabled="disabledObj['application_time_isDisabled']" v-if="(form['adoption_tracking_id'] && $check_field('set','application_time')) || (!form['adoption_tracking_id'] && $check_field('add','application_time'))" id="application_time"
						v-model="form['application_time']" type="datetime" placeholder="选择日期时间">
					</el-date-picker>
					<div v-else-if="$check_field('get','application_time')">{{form['application_time']}}</div>
							</el-form-item>
			</el-col>
								<el-col v-if="$check_field('get','return_visit_time') || $check_field('add','return_visit_time') || $check_field('set','return_visit_time')" :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
							<el-form-item label="回访时间" prop="return_visit_time">
											<el-date-picker :disabled="disabledObj['return_visit_time_isDisabled']" v-if="(form['adoption_tracking_id'] && $check_field('set','return_visit_time')) || (!form['adoption_tracking_id'] && $check_field('add','return_visit_time'))" id="return_visit_time"
						v-model="form['return_visit_time']" type="datetime" placeholder="选择日期时间">
					</el-date-picker>
					<div v-else-if="$check_field('get','return_visit_time')">{{form['return_visit_time']}}</div>
							</el-form-item>
			</el-col>
								<el-col v-if="$check_field('get','return_visit_method') || $check_field('add','return_visit_method') || $check_field('set','return_visit_method')" :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
							<el-form-item label="回访方式" prop="return_visit_method">
											<el-select id="return_visit_method" v-model="form['return_visit_method']"
						v-if="(form['adoption_tracking_id'] && $check_field('set','return_visit_method')) || (!form['adoption_tracking_id'] && $check_field('add','return_visit_method'))">
						<el-option v-for="o in list_return_visit_method" :key="o" :label="o" :value="o">
						</el-option>
					</el-select>
					<div v-else-if="$check_field('get','return_visit_method')">{{form['return_visit_method']}}</div>
							</el-form-item>
			</el-col>
								<el-col v-if="$check_field('get','return_visit_content') || $check_field('add','return_visit_content') || $check_field('set','return_visit_content')" :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
							<el-form-item label="回访内容" prop="return_visit_content">
											<el-input type="textarea" id="return_visit_content" v-model="form['return_visit_content']" placeholder="请输入回访内容"
						v-if="(form['adoption_tracking_id'] && $check_field('set','return_visit_content')) || (!form['adoption_tracking_id'] && $check_field('add','return_visit_content'))" :disabled="disabledObj['return_visit_content_isDisabled']"></el-input>
					<div v-else-if="$check_field('get','return_visit_content')">{{form['return_visit_content']}}</div>
							</el-form-item>
			</el-col>
								<el-col v-if="$check_field('get','question_feedback') || $check_field('add','question_feedback') || $check_field('set','question_feedback')" :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
							<el-form-item label="问题反馈" prop="question_feedback">
											<el-input type="textarea" id="question_feedback" v-model="form['question_feedback']" placeholder="请输入问题反馈"
						v-if="(form['adoption_tracking_id'] && $check_field('set','question_feedback')) || (!form['adoption_tracking_id'] && $check_field('add','question_feedback'))" :disabled="disabledObj['question_feedback_isDisabled']"></el-input>
					<div v-else-if="$check_field('get','question_feedback')">{{form['question_feedback']}}</div>
							</el-form-item>
			</el-col>
						
	
	
		
		
	
	
	
		
		
	
		</el-row>
			<el-col :xs="24" :sm="12" :lg="8" class="el_form_btn_warp">
				<el-form-item v-if="$check_action('/adoption_tracking/view','set') || $check_action('/adoption_tracking/view','add')">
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
				field: "adoption_tracking_id",
				url_add: "~/api/adoption_tracking/add?",
				url_set: "~/api/adoption_tracking/set?",
				url_get_obj: "~/api/adoption_tracking/get_obj?",
				url_upload: "~/api/adoption_tracking/upload?",

				query: {
					"adoption_tracking_id": 0,
				},

				form: {
								"pet_number":  '', // 宠物编号
										"pet_name":  '', // 宠物名称
										"pet_age":  0, // 宠物年龄
										"pet_breed":  '', // 宠物品种
										"adoption_status":  '', // 领养状态
										"health_status":  '', // 健康状况
										"registered_user": 0, // 注册用户
										"user_name":  '', // 用户姓名
										"application_time":  '', // 申请时间
										"return_visit_time":  '', // 回访时间
										"return_visit_method":  '', // 回访方式
										"return_visit_content":  '', // 回访内容
										"question_feedback":  '', // 问题反馈
											"adoption_tracking_id": 0, // ID
															},
				disabledObj:{
								"pet_number_isDisabled": false,
										"pet_name_isDisabled": false,
					          			"pet_age_isDisabled": false,
										"pet_breed_isDisabled": false,
										"adoption_status_isDisabled": false,
										"health_status_isDisabled": false,
										"registered_user_isDisabled": false,
										"user_name_isDisabled": false,
										"application_time_isDisabled": false,
										"return_visit_time_isDisabled": false,
										"return_visit_method_isDisabled": false,
										"return_visit_content_isDisabled": false,
										"question_feedback_isDisabled": false,
										},

	
			
			
			
			
			
			
					// 用户列表
				list_user_registered_user: [],
					
			
			
									// 回访方式选项列表
				list_return_visit_method: ['电话','上门','线上问卷'],
	
			
			
		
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
									        if (this.form["application_time"] && JSON.stringify(this.form["application_time"]).indexOf("-")===-1){
            this.form["application_time"] = this.$toTime(parseInt(this.form["application_time"]),"yyyy-MM-dd hh:mm:ss")
        }
		        if (this.form["return_visit_time"] && JSON.stringify(this.form["return_visit_time"]).indexOf("-")===-1){
            this.form["return_visit_time"] = this.$toTime(parseInt(this.form["return_visit_time"]),"yyyy-MM-dd hh:mm:ss")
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
																																													if(this.form["application_time"]=="0000-00-00 00:00:00"){
				  this.form["application_time"] = null;
				}
				if(parseInt(this.form["application_time"]) > 9999){
					this.form["application_time"] = this.$toTime(parseInt(this.form["application_time"]),"yyyy-MM-dd hh:mm:ss")
				}
										if(this.form["return_visit_time"]=="0000-00-00 00:00:00"){
				  this.form["return_visit_time"] = null;
				}
				if(parseInt(this.form["return_visit_time"]) > 9999){
					this.form["return_visit_time"] = this.$toTime(parseInt(this.form["return_visit_time"]),"yyyy-MM-dd hh:mm:ss")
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
					
																																																																																															if (!param.application_time){
					return "申请时间不能为空";
				}
																	if (!param.return_visit_time){
					return "回访时间不能为空";
				}
																																																	return null;
			},

			is_view(){
				// var bl = this.user_group == "管理员";
				var bl = false;

				if(!bl){
					bl = this.$check_action('/adoption_tracking/table','add');
					console.log(bl ? "你有表格添加权限视作有添加权限" : "你没有表格添加权限");
				}
				if(!bl){
					bl = this.$check_action('/adoption_tracking/table','set');
					console.log(bl ? "你有表格添加权限视作有修改权限" : "你没有表格修改权限");
				}
				if(!bl){
					bl = this.$check_action('/adoption_tracking/view','add');
					console.log(bl ? "你有视图添加权限视作有添加权限" : "你没有视图添加权限");
				}
				if(!bl){
					bl = this.$check_action('/adoption_tracking/view','set');
					console.log(bl ? "你有视图修改权限视作有修改权限" : "你没有视图修改权限");
				}
				if(!bl){
					bl = this.$check_action('/adoption_tracking/view','get');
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

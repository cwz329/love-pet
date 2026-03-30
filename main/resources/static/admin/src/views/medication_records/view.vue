<template>
	<el-main class="bg edit_wrap comtable_e">
		<el-form ref="form" :model="form" status-icon label-width="120px" v-if="is_view()">
		<el-row class="row_ce"> 
							<el-col v-if="$check_field('get','hospital_number') || $check_field('add','hospital_number') || $check_field('set','hospital_number')" :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
							<el-form-item label="医院编号" prop="hospital_number">
															<el-input id="hospital_number" v-model="form['hospital_number']" placeholder="请输入医院编号"
							  v-if="(form['medication_records_id'] && $check_field('set','hospital_number')) || (!form['medication_records_id'] && $check_field('add','hospital_number'))" :disabled="disabledObj['hospital_number_isDisabled']"></el-input>
					<div v-else-if="$check_field('get','hospital_number')">{{form['hospital_number']}}</div>
											</el-form-item>
			</el-col>
								<el-col v-if="$check_field('get','hospital_name') || $check_field('add','hospital_name') || $check_field('set','hospital_name')" :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
							<el-form-item label="医院名称" prop="hospital_name">
															<el-input id="hospital_name" v-model="form['hospital_name']" placeholder="请输入医院名称"
							  v-if="(form['medication_records_id'] && $check_field('set','hospital_name')) || (!form['medication_records_id'] && $check_field('add','hospital_name'))" :disabled="disabledObj['hospital_name_isDisabled']"></el-input>
					<div v-else-if="$check_field('get','hospital_name')">{{form['hospital_name']}}</div>
											</el-form-item>
			</el-col>
								<el-col v-if="$check_field('get','hospital_qualification') || $check_field('add','hospital_qualification') || $check_field('set','hospital_qualification')" :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
							<el-form-item label="医院资质" prop="hospital_qualification">
															<el-input id="hospital_qualification" v-model="form['hospital_qualification']" placeholder="请输入医院资质"
							  v-if="(form['medication_records_id'] && $check_field('set','hospital_qualification')) || (!form['medication_records_id'] && $check_field('add','hospital_qualification'))" :disabled="disabledObj['hospital_qualification_isDisabled']"></el-input>
					<div v-else-if="$check_field('get','hospital_qualification')">{{form['hospital_qualification']}}</div>
											</el-form-item>
			</el-col>
								<el-col v-if="$check_field('get','working_time') || $check_field('add','working_time') || $check_field('set','working_time')" :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
							<el-form-item label="工作时间" prop="working_time">
															<el-input id="working_time" v-model="form['working_time']" placeholder="请输入工作时间"
							  v-if="(form['medication_records_id'] && $check_field('set','working_time')) || (!form['medication_records_id'] && $check_field('add','working_time'))" :disabled="disabledObj['working_time_isDisabled']"></el-input>
					<div v-else-if="$check_field('get','working_time')">{{form['working_time']}}</div>
											</el-form-item>
			</el-col>
								<el-col v-if="$check_field('get','registered_user') || $check_field('add','registered_user') || $check_field('set','registered_user')" :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
							<el-form-item label="注册用户" prop="registered_user">
																<el-select v-if="(form['medication_records_id'] && $check_field('set','registered_user')) || (!form['medication_records_id'] && $check_field('add','registered_user'))" id="registered_user" v-model="form['registered_user']" :disabled="disabledObj['registered_user_isDisabled']">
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
							  v-if="(form['medication_records_id'] && $check_field('set','user_name')) || (!form['medication_records_id'] && $check_field('add','user_name'))" :disabled="disabledObj['user_name_isDisabled']"></el-input>
					<div v-else-if="$check_field('get','user_name')">{{form['user_name']}}</div>
											</el-form-item>
			</el-col>
								<el-col v-if="$check_field('get','pet_name') || $check_field('add','pet_name') || $check_field('set','pet_name')" :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
							<el-form-item label="宠物名称" prop="pet_name">
															<el-input id="pet_name" v-model="form['pet_name']" placeholder="请输入宠物名称"
							  v-if="(form['medication_records_id'] && $check_field('set','pet_name')) || (!form['medication_records_id'] && $check_field('add','pet_name'))" :disabled="disabledObj['pet_name_isDisabled']"></el-input>
					<div v-else-if="$check_field('get','pet_name')">{{form['pet_name']}}</div>
											</el-form-item>
			</el-col>
								<el-col v-if="$check_field('get','pet_age') || $check_field('add','pet_age') || $check_field('set','pet_age')" :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
							<el-form-item label="宠物年龄" prop="pet_age">
											<el-input-number id="pet_age" v-model.number="form['pet_age']"
						v-if="(form['medication_records_id'] && $check_field('set','pet_age')) || (!form['medication_records_id'] && $check_field('add','pet_age'))" :disabled="disabledObj['pet_age_isDisabled']"></el-input-number>
					<div v-else-if="$check_field('get','pet_age')">{{form['pet_age']}}</div>
							</el-form-item>
			</el-col>
								<el-col v-if="$check_field('get','pet_type') || $check_field('add','pet_type') || $check_field('set','pet_type')" :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
							<el-form-item label="宠物类型" prop="pet_type">
															<el-input id="pet_type" v-model="form['pet_type']" placeholder="请输入宠物类型"
							  v-if="(form['medication_records_id'] && $check_field('set','pet_type')) || (!form['medication_records_id'] && $check_field('add','pet_type'))" :disabled="disabledObj['pet_type_isDisabled']"></el-input>
					<div v-else-if="$check_field('get','pet_type')">{{form['pet_type']}}</div>
											</el-form-item>
			</el-col>
								<el-col v-if="$check_field('get','treatment_time') || $check_field('add','treatment_time') || $check_field('set','treatment_time')" :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
							<el-form-item label="治疗时间" prop="treatment_time">
											<el-date-picker :disabled="disabledObj['treatment_time_isDisabled']" v-if="(form['medication_records_id'] && $check_field('set','treatment_time')) || (!form['medication_records_id'] && $check_field('add','treatment_time'))" id="treatment_time"
						v-model="form['treatment_time']" type="datetime" placeholder="选择日期时间">
					</el-date-picker>
					<div v-else-if="$check_field('get','treatment_time')">{{form['treatment_time']}}</div>
							</el-form-item>
			</el-col>
								<el-col v-if="$check_field('get','inspection_items') || $check_field('add','inspection_items') || $check_field('set','inspection_items')" :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
							<el-form-item label="检查项目" prop="inspection_items">
															<el-input id="inspection_items" v-model="form['inspection_items']" placeholder="请输入检查项目"
							  v-if="(form['medication_records_id'] && $check_field('set','inspection_items')) || (!form['medication_records_id'] && $check_field('add','inspection_items'))" :disabled="disabledObj['inspection_items_isDisabled']"></el-input>
					<div v-else-if="$check_field('get','inspection_items')">{{form['inspection_items']}}</div>
											</el-form-item>
			</el-col>
								<el-col v-if="$check_field('get','project_cost') || $check_field('add','project_cost') || $check_field('set','project_cost')" :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
							<el-form-item label="项目费用" prop="project_cost">
											<el-input-number id="project_cost" v-model.number="form['project_cost']"
						v-if="(form['medication_records_id'] && $check_field('set','project_cost')) || (!form['medication_records_id'] && $check_field('add','project_cost'))" :disabled="disabledObj['project_cost_isDisabled']"></el-input-number>
					<div v-else-if="$check_field('get','project_cost')">{{form['project_cost']}}</div>
							</el-form-item>
			</el-col>
								<el-col v-if="$check_field('get','inspection_results') || $check_field('add','inspection_results') || $check_field('set','inspection_results')" :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
							<el-form-item label="检查结果" prop="inspection_results">
															<el-input id="inspection_results" v-model="form['inspection_results']" placeholder="请输入检查结果"
							  v-if="(form['medication_records_id'] && $check_field('set','inspection_results')) || (!form['medication_records_id'] && $check_field('add','inspection_results'))" :disabled="disabledObj['inspection_results_isDisabled']"></el-input>
					<div v-else-if="$check_field('get','inspection_results')">{{form['inspection_results']}}</div>
											</el-form-item>
			</el-col>
								<el-col v-if="$check_field('get','recording_time') || $check_field('add','recording_time') || $check_field('set','recording_time')" :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
							<el-form-item label="记录时间" prop="recording_time">
											<el-date-picker :disabled="disabledObj['recording_time_isDisabled']" v-if="(form['medication_records_id'] && $check_field('set','recording_time')) || (!form['medication_records_id'] && $check_field('add','recording_time'))" id="recording_time"
						v-model="form['recording_time']" type="datetime" placeholder="选择日期时间">
					</el-date-picker>
					<div v-else-if="$check_field('get','recording_time')">{{form['recording_time']}}</div>
							</el-form-item>
			</el-col>
								<el-col v-if="$check_field('get','drug_name') || $check_field('add','drug_name') || $check_field('set','drug_name')" :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
							<el-form-item label="药品名称" prop="drug_name">
															<el-input id="drug_name" v-model="form['drug_name']" placeholder="请输入药品名称"
							  v-if="(form['medication_records_id'] && $check_field('set','drug_name')) || (!form['medication_records_id'] && $check_field('add','drug_name'))" :disabled="disabledObj['drug_name_isDisabled']"></el-input>
					<div v-else-if="$check_field('get','drug_name')">{{form['drug_name']}}</div>
											</el-form-item>
			</el-col>
								<el-col v-if="$check_field('get','medication_details') || $check_field('add','medication_details') || $check_field('set','medication_details')" :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
							<el-form-item label="用药明细" prop="medication_details">
											<el-input type="textarea" id="medication_details" v-model="form['medication_details']" placeholder="请输入用药明细"
						v-if="(form['medication_records_id'] && $check_field('set','medication_details')) || (!form['medication_records_id'] && $check_field('add','medication_details'))" :disabled="disabledObj['medication_details_isDisabled']"></el-input>
					<div v-else-if="$check_field('get','medication_details')">{{form['medication_details']}}</div>
							</el-form-item>
			</el-col>
						
	
	
		
		
	
	
	
		
		
	
		</el-row>
			<el-col :xs="24" :sm="12" :lg="8" class="el_form_btn_warp">
				<el-form-item v-if="$check_action('/medication_records/view','set') || $check_action('/medication_records/view','add')">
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
				field: "medication_records_id",
				url_add: "~/api/medication_records/add?",
				url_set: "~/api/medication_records/set?",
				url_get_obj: "~/api/medication_records/get_obj?",
				url_upload: "~/api/medication_records/upload?",

				query: {
					"medication_records_id": 0,
				},

				form: {
								"hospital_number":  '', // 医院编号
										"hospital_name":  '', // 医院名称
										"hospital_qualification":  '', // 医院资质
										"working_time":  '', // 工作时间
										"registered_user": 0, // 注册用户
										"user_name":  '', // 用户姓名
										"pet_name":  '', // 宠物名称
										"pet_age":  0, // 宠物年龄
										"pet_type":  '', // 宠物类型
										"treatment_time":  '', // 治疗时间
										"inspection_items":  '', // 检查项目
										"project_cost":  0, // 项目费用
										"inspection_results":  '', // 检查结果
										"recording_time":  '', // 记录时间
										"drug_name":  '', // 药品名称
										"medication_details":  '', // 用药明细
											"medication_records_id": 0, // ID
															},
				disabledObj:{
								"hospital_number_isDisabled": false,
										"hospital_name_isDisabled": false,
										"hospital_qualification_isDisabled": false,
										"working_time_isDisabled": false,
										"registered_user_isDisabled": false,
										"user_name_isDisabled": false,
										"pet_name_isDisabled": false,
					          			"pet_age_isDisabled": false,
										"pet_type_isDisabled": false,
										"treatment_time_isDisabled": false,
										"inspection_items_isDisabled": false,
					          			"project_cost_isDisabled": false,
										"inspection_results_isDisabled": false,
										"recording_time_isDisabled": false,
										"drug_name_isDisabled": false,
										"medication_details_isDisabled": false,
										},

	
			
			
			
			
					// 用户列表
				list_user_registered_user: [],
					
			
			
			
			
			
			
			
			
			
			
		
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
										        if (this.form["treatment_time"] && JSON.stringify(this.form["treatment_time"]).indexOf("-")===-1){
            this.form["treatment_time"] = this.$toTime(parseInt(this.form["treatment_time"]),"yyyy-MM-dd hh:mm:ss")
        }
					        if (this.form["recording_time"] && JSON.stringify(this.form["recording_time"]).indexOf("-")===-1){
            this.form["recording_time"] = this.$toTime(parseInt(this.form["recording_time"]),"yyyy-MM-dd hh:mm:ss")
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
																																																		if(this.form["treatment_time"]=="0000-00-00 00:00:00"){
				  this.form["treatment_time"] = null;
				}
				if(parseInt(this.form["treatment_time"]) > 9999){
					this.form["treatment_time"] = this.$toTime(parseInt(this.form["treatment_time"]),"yyyy-MM-dd hh:mm:ss")
				}
																									if(this.form["recording_time"]=="0000-00-00 00:00:00"){
				  this.form["recording_time"] = null;
				}
				if(parseInt(this.form["recording_time"]) > 9999){
					this.form["recording_time"] = this.$toTime(parseInt(this.form["recording_time"]),"yyyy-MM-dd hh:mm:ss")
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
					
																																																																																																										if (!param.treatment_time){
					return "治疗时间不能为空";
				}
																																																		if (!param.recording_time){
					return "记录时间不能为空";
				}
																																						return null;
			},

			is_view(){
				// var bl = this.user_group == "管理员";
				var bl = false;

				if(!bl){
					bl = this.$check_action('/medication_records/table','add');
					console.log(bl ? "你有表格添加权限视作有添加权限" : "你没有表格添加权限");
				}
				if(!bl){
					bl = this.$check_action('/medication_records/table','set');
					console.log(bl ? "你有表格添加权限视作有修改权限" : "你没有表格修改权限");
				}
				if(!bl){
					bl = this.$check_action('/medication_records/view','add');
					console.log(bl ? "你有视图添加权限视作有添加权限" : "你没有视图添加权限");
				}
				if(!bl){
					bl = this.$check_action('/medication_records/view','set');
					console.log(bl ? "你有视图修改权限视作有修改权限" : "你没有视图修改权限");
				}
				if(!bl){
					bl = this.$check_action('/medication_records/view','get');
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

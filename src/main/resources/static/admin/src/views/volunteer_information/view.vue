<template>
	<el-main class="bg edit_wrap comtable_e">
		<el-form ref="form" :model="form" status-icon label-width="120px" v-if="is_view()">
		<el-row class="row_ce"> 
							<el-col v-if="$check_field('get','registered_user') || $check_field('add','registered_user') || $check_field('set','registered_user')" :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
							<el-form-item label="注册用户" prop="registered_user">
																<el-select v-if="(form['volunteer_information_id'] && $check_field('set','registered_user')) || (!form['volunteer_information_id'] && $check_field('add','registered_user'))" id="registered_user" v-model="form['registered_user']" :disabled="disabledObj['registered_user_isDisabled']">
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
											<el-select id="user_name" v-model="form['user_name']" @change="select_user_name_field"						v-if="(form['volunteer_information_id'] && $check_field('set','user_name')) || (!form['volunteer_information_id'] && $check_field('add','user_name'))">
						<el-option v-for="o in list_user_name" :key="o['user_name']" :label="o['user_name']"
							:value="o['user_name']">
						</el-option>
					</el-select>
					<div v-else-if="$check_field('get','user_name')">{{form['user_name']}}</div>
							</el-form-item>
			</el-col>
								<el-col v-if="$check_field('get','user_gender') || $check_field('add','user_gender') || $check_field('set','user_gender')" :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
							<el-form-item label="用户性别" prop="user_gender">
											<el-input id="user_gender" v-model="form['user_gender']"
						v-if="(form['volunteer_information_id'] && $check_field('set','user_gender')) || (!form['volunteer_information_id'] && $check_field('add','user_gender'))" :disabled="true"></el-input>
					<div v-else-if="$check_field('get','user_gender')">{{form['user_gender']}}</div>
							</el-form-item>
			</el-col>
								<el-col v-if="$check_field('get','contact_information') || $check_field('add','contact_information') || $check_field('set','contact_information')" :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
							<el-form-item label="联系方式" prop="contact_information">
											<el-input id="contact_information" v-model="form['contact_information']"
						v-if="(form['volunteer_information_id'] && $check_field('set','contact_information')) || (!form['volunteer_information_id'] && $check_field('add','contact_information'))" :disabled="true"></el-input>
					<div v-else-if="$check_field('get','contact_information')">{{form['contact_information']}}</div>
							</el-form-item>
			</el-col>
								<el-col v-if="$check_field('get','service_areas') || $check_field('add','service_areas') || $check_field('set','service_areas')" :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
							<el-form-item label="服务领域" prop="service_areas">
											<el-select id="service_areas" v-model="form['service_areas']"
						v-if="(form['volunteer_information_id'] && $check_field('set','service_areas')) || (!form['volunteer_information_id'] && $check_field('add','service_areas'))">
						<el-option v-for="o in list_service_areas" :key="o" :label="o" :value="o">
						</el-option>
					</el-select>
					<div v-else-if="$check_field('get','service_areas')">{{form['service_areas']}}</div>
							</el-form-item>
			</el-col>
								<el-col v-if="$check_field('get','ways_of_participation') || $check_field('add','ways_of_participation') || $check_field('set','ways_of_participation')" :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
							<el-form-item label="参与方式" prop="ways_of_participation">
											<el-select id="ways_of_participation" v-model="form['ways_of_participation']"
						v-if="(form['volunteer_information_id'] && $check_field('set','ways_of_participation')) || (!form['volunteer_information_id'] && $check_field('add','ways_of_participation'))">
						<el-option v-for="o in list_ways_of_participation" :key="o" :label="o" :value="o">
						</el-option>
					</el-select>
					<div v-else-if="$check_field('get','ways_of_participation')">{{form['ways_of_participation']}}</div>
							</el-form-item>
			</el-col>
								<el-col v-if="$check_field('get','scheduling') || $check_field('add','scheduling') || $check_field('set','scheduling')" :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
							<el-form-item label="排班安排" prop="scheduling">
															<el-input id="scheduling" v-model="form['scheduling']" placeholder="请输入排班安排"
							  v-if="(form['volunteer_information_id'] && $check_field('set','scheduling')) || (!form['volunteer_information_id'] && $check_field('add','scheduling'))" :disabled="disabledObj['scheduling_isDisabled']"></el-input>
					<div v-else-if="$check_field('get','scheduling')">{{form['scheduling']}}</div>
											</el-form-item>
			</el-col>
								<el-col v-if="$check_field('get','relevant_experience') || $check_field('add','relevant_experience') || $check_field('set','relevant_experience')" :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
							<el-form-item label="相关经验" prop="relevant_experience">
											<el-input type="textarea" id="relevant_experience" v-model="form['relevant_experience']" placeholder="请输入相关经验"
						v-if="(form['volunteer_information_id'] && $check_field('set','relevant_experience')) || (!form['volunteer_information_id'] && $check_field('add','relevant_experience'))" :disabled="disabledObj['relevant_experience_isDisabled']"></el-input>
					<div v-else-if="$check_field('get','relevant_experience')">{{form['relevant_experience']}}</div>
							</el-form-item>
			</el-col>
								<el-col v-if="$check_field('get','service_records') || $check_field('add','service_records') || $check_field('set','service_records')" :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
							<el-form-item label="服务记录" prop="service_records">
											<el-input type="textarea" id="service_records" v-model="form['service_records']" placeholder="请输入服务记录"
						v-if="(form['volunteer_information_id'] && $check_field('set','service_records')) || (!form['volunteer_information_id'] && $check_field('add','service_records'))" :disabled="disabledObj['service_records_isDisabled']"></el-input>
					<div v-else-if="$check_field('get','service_records')">{{form['service_records']}}</div>
							</el-form-item>
			</el-col>
						
	
	
		
		
	
	
	
		
		
	
		</el-row>
			<el-col :xs="24" :sm="12" :lg="8" class="el_form_btn_warp">
				<el-form-item v-if="$check_action('/volunteer_information/view','set') || $check_action('/volunteer_information/view','add')">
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
				field: "volunteer_information_id",
				url_add: "~/api/volunteer_information/add?",
				url_set: "~/api/volunteer_information/set?",
				url_get_obj: "~/api/volunteer_information/get_obj?",
				url_upload: "~/api/volunteer_information/upload?",

				query: {
					"volunteer_information_id": 0,
				},

				form: {
								"registered_user": 0, // 注册用户
										"user_name":  '', // 用户姓名
										"user_gender":  '', // 用户性别
										"contact_information":  '', // 联系方式
										"service_areas":  '', // 服务领域
										"ways_of_participation":  '', // 参与方式
										"scheduling":  '', // 排班安排
										"relevant_experience":  '', // 相关经验
										"service_records":  '', // 服务记录
											"volunteer_information_id": 0, // ID
															},
				disabledObj:{
								"registered_user_isDisabled": false,
										"user_name_isDisabled": false,
										"user_gender_isDisabled": false,
										"contact_information_isDisabled": false,
										"service_areas_isDisabled": false,
										"ways_of_participation_isDisabled": false,
										"scheduling_isDisabled": false,
										"relevant_experience_isDisabled": false,
										"service_records_isDisabled": false,
										},

	
					// 用户列表
				list_user_registered_user: [],
											// 用户姓名选项列表
				list_user_name: [""],
	
			
			
									// 服务领域选项列表
				list_service_areas: ['宠物救助','医疗协助','行为训练','领养对接'],
	
									// 参与方式选项列表
				list_ways_of_participation: ['线下实地','线上远程','长期固定'],
	
			
			
			
		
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
			 * 获取用户姓名列表
			 */
			
						async get_list_user_name() {
				var json = await this.$get("~/api/registered_user/get_list?");
				if(json.result && json.result.list){
					this.list_user_name = json.result.list;
				}
				else if(json.error){
					console.error(json.error);
				}
			},
								select_user_name_field(v){
				this.$get('~/api/registered_user/get_obj?user_name='+v,{},(res)=>{
					if(res.result && res.result.obj){
																																this.form.user_gender = res.result.obj.user_gender;
																											this.form.contact_information = res.result.obj.contact_information;
																																																				}else{
						console.error(res.error);
					}
				})
			},
					
			
	
			
	
			
	
			
	
			
	
			
	
			
	
		
			/**
			 * 获取对象之前
			 * @param {Object} param
			 */
			get_obj_before(param) {
				var form = "";
																																				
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
													$.db.del("form");

				return param;
			},

			/**
			 * 获取对象之后
			 * @param {Object} json
			 * @param {Object} func
			 */
			get_obj_after(json, func){
																																													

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
					
																																																																																																									return null;
			},

			is_view(){
				// var bl = this.user_group == "管理员";
				var bl = false;

				if(!bl){
					bl = this.$check_action('/volunteer_information/table','add');
					console.log(bl ? "你有表格添加权限视作有添加权限" : "你没有表格添加权限");
				}
				if(!bl){
					bl = this.$check_action('/volunteer_information/table','set');
					console.log(bl ? "你有表格添加权限视作有修改权限" : "你没有表格修改权限");
				}
				if(!bl){
					bl = this.$check_action('/volunteer_information/view','add');
					console.log(bl ? "你有视图添加权限视作有添加权限" : "你没有视图添加权限");
				}
				if(!bl){
					bl = this.$check_action('/volunteer_information/view','set');
					console.log(bl ? "你有视图修改权限视作有修改权限" : "你没有视图修改权限");
				}
				if(!bl){
					bl = this.$check_action('/volunteer_information/view','get');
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
							this.get_list_user_name();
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

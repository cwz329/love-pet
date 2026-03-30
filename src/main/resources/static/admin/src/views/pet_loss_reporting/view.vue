<template>
	<el-main class="bg edit_wrap comtable_e">
		<el-form ref="form" :model="form" status-icon label-width="120px" v-if="is_view()">
		<el-row class="row_ce"> 
							<el-col v-if="$check_field('get','registered_user') || $check_field('add','registered_user') || $check_field('set','registered_user')" :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
							<el-form-item label="注册用户" prop="registered_user">
																					<div v-if="user_group !== '管理员'">
							{{ get_user_session_registered_user(form['registered_user']) }}
							<el-select v-if="(form['pet_loss_reporting_id'] && $check_field('set','registered_user')) || (!form['pet_loss_reporting_id'] && $check_field('add','registered_user'))" id="registered_user" v-model="form['registered_user']" :disabled="disabledObj['registered_user_isDisabled']">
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
							  v-if="(form['pet_loss_reporting_id'] && $check_field('set','user_name')) || (!form['pet_loss_reporting_id'] && $check_field('add','user_name'))" :disabled="disabledObj['user_name_isDisabled']"></el-input>
					<div v-else-if="$check_field('get','user_name')">{{form['user_name']}}</div>
											</el-form-item>
			</el-col>
								<el-col v-if="$check_field('get','contact_information') || $check_field('add','contact_information') || $check_field('set','contact_information')" :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
							<el-form-item label="联系方式" prop="contact_information">
															<el-input id="contact_information" v-model="form['contact_information']" placeholder="请输入联系方式"
							  v-if="(form['pet_loss_reporting_id'] && $check_field('set','contact_information')) || (!form['pet_loss_reporting_id'] && $check_field('add','contact_information'))" :disabled="disabledObj['contact_information_isDisabled']"></el-input>
					<div v-else-if="$check_field('get','contact_information')">{{form['contact_information']}}</div>
											</el-form-item>
			</el-col>
								<el-col v-if="$check_field('get','pet_name') || $check_field('add','pet_name') || $check_field('set','pet_name')" :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
							<el-form-item label="宠物名称" prop="pet_name">
															<el-input id="pet_name" v-model="form['pet_name']" placeholder="请输入宠物名称"
							  v-if="(form['pet_loss_reporting_id'] && $check_field('set','pet_name')) || (!form['pet_loss_reporting_id'] && $check_field('add','pet_name'))" :disabled="disabledObj['pet_name_isDisabled']"></el-input>
					<div v-else-if="$check_field('get','pet_name')">{{form['pet_name']}}</div>
											</el-form-item>
			</el-col>
								<el-col v-if="$check_field('get','pet_color') || $check_field('add','pet_color') || $check_field('set','pet_color')" :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
							<el-form-item label="宠物颜色" prop="pet_color">
															<el-input id="pet_color" v-model="form['pet_color']" placeholder="请输入宠物颜色"
							  v-if="(form['pet_loss_reporting_id'] && $check_field('set','pet_color')) || (!form['pet_loss_reporting_id'] && $check_field('add','pet_color'))" :disabled="disabledObj['pet_color_isDisabled']"></el-input>
					<div v-else-if="$check_field('get','pet_color')">{{form['pet_color']}}</div>
											</el-form-item>
			</el-col>
								<el-col v-if="$check_field('get','salient_features') || $check_field('add','salient_features') || $check_field('set','salient_features')" :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
							<el-form-item label="显著特征" prop="salient_features">
															<el-input id="salient_features" v-model="form['salient_features']" placeholder="请输入显著特征"
							  v-if="(form['pet_loss_reporting_id'] && $check_field('set','salient_features')) || (!form['pet_loss_reporting_id'] && $check_field('add','salient_features'))" :disabled="disabledObj['salient_features_isDisabled']"></el-input>
					<div v-else-if="$check_field('get','salient_features')">{{form['salient_features']}}</div>
											</el-form-item>
			</el-col>
								<el-col v-if="$check_field('get','lost_property_picture') || $check_field('add','lost_property_picture') || $check_field('set','lost_property_picture')" :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
							<el-form-item label="失物图片" prop="lost_property_picture">
											<el-upload :disabled="disabledObj['lost_property_picture_isDisabled']" class="avatar-uploader" drag
						accept="image/gif, image/jpeg, image/png, image/jpg" action="" :http-request="upload_lost_property_picture"
						:show-file-list="false" v-if="(form['pet_loss_reporting_id'] && $check_field('set','lost_property_picture')) || (!form['pet_loss_reporting_id'] && $check_field('add','lost_property_picture'))">
						<img id="lost_property_picture" v-if="form['lost_property_picture']" :src="$fullUrl(form['lost_property_picture'])" class="avatar">
						<i v-else class="el-icon-plus avatar-uploader-icon"></i>
					</el-upload>
					<el-image v-else-if="$check_field('get','lost_property_picture')" style="width: 100px; height: 100px"
						:src="$fullUrl(form['lost_property_picture'])" :preview-src-list="[$fullUrl(form['lost_property_picture'])]">
						<div slot="error" class="image-slot">
							<img src="../../../public/img/error.png" style="width: 90px; height: 90px" />
						</div>
					</el-image>
							</el-form-item>
			</el-col>
								<el-col v-if="$check_field('get','lost_location') || $check_field('add','lost_location') || $check_field('set','lost_location')" :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
							<el-form-item label="走失地点" prop="lost_location">
											<el-input type="textarea" id="lost_location" v-model="form['lost_location']" placeholder="请输入走失地点"
						v-if="(form['pet_loss_reporting_id'] && $check_field('set','lost_location')) || (!form['pet_loss_reporting_id'] && $check_field('add','lost_location'))" :disabled="disabledObj['lost_location_isDisabled']"></el-input>
					<div v-else-if="$check_field('get','lost_location')">{{form['lost_location']}}</div>
							</el-form-item>
			</el-col>
								<el-col v-if="$check_field('get','lost_description') || $check_field('add','lost_description') || $check_field('set','lost_description')" :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
							<el-form-item label="走失说明" prop="lost_description">
											<el-input type="textarea" id="lost_description" v-model="form['lost_description']" placeholder="请输入走失说明"
						v-if="(form['pet_loss_reporting_id'] && $check_field('set','lost_description')) || (!form['pet_loss_reporting_id'] && $check_field('add','lost_description'))" :disabled="disabledObj['lost_description_isDisabled']"></el-input>
					<div v-else-if="$check_field('get','lost_description')">{{form['lost_description']}}</div>
							</el-form-item>
			</el-col>
						
	
	
		
		
	
	
	
		
		
	
		</el-row>
			<el-col :xs="24" :sm="12" :lg="8" class="el_form_btn_warp">
				<el-form-item v-if="$check_action('/pet_loss_reporting/view','set') || $check_action('/pet_loss_reporting/view','add')">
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
				field: "pet_loss_reporting_id",
				url_add: "~/api/pet_loss_reporting/add?",
				url_set: "~/api/pet_loss_reporting/set?",
				url_get_obj: "~/api/pet_loss_reporting/get_obj?",
				url_upload: "~/api/pet_loss_reporting/upload?",

				query: {
					"pet_loss_reporting_id": 0,
				},

				form: {
								"registered_user": 0, // 注册用户
										"user_name":  '', // 用户姓名
										"contact_information":  '', // 联系方式
										"pet_name":  '', // 宠物名称
										"pet_color":  '', // 宠物颜色
										"salient_features":  '', // 显著特征
										"lost_property_picture":  '', // 失物图片
										"lost_location":  '', // 走失地点
										"lost_description":  '', // 走失说明
											"pet_loss_reporting_id": 0, // ID
															},
				disabledObj:{
								"registered_user_isDisabled": false,
										"user_name_isDisabled": false,
										"contact_information_isDisabled": false,
										"pet_name_isDisabled": false,
										"pet_color_isDisabled": false,
										"salient_features_isDisabled": false,
										"lost_property_picture_isDisabled": false,
										"lost_location_isDisabled": false,
										"lost_description_isDisabled": false,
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
			 * 上传失物图片
			 * @param {Object} param 图片参数
			 */
			upload_lost_property_picture(param){
									this.uploadFile(param.file, "lost_property_picture");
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
					bl = this.$check_action('/pet_loss_reporting/table','add');
					console.log(bl ? "你有表格添加权限视作有添加权限" : "你没有表格添加权限");
				}
				if(!bl){
					bl = this.$check_action('/pet_loss_reporting/table','set');
					console.log(bl ? "你有表格添加权限视作有修改权限" : "你没有表格修改权限");
				}
				if(!bl){
					bl = this.$check_action('/pet_loss_reporting/view','add');
					console.log(bl ? "你有视图添加权限视作有添加权限" : "你没有视图添加权限");
				}
				if(!bl){
					bl = this.$check_action('/pet_loss_reporting/view','set');
					console.log(bl ? "你有视图修改权限视作有修改权限" : "你没有视图修改权限");
				}
				if(!bl){
					bl = this.$check_action('/pet_loss_reporting/view','get');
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

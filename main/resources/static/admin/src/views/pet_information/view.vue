<template>
	<el-main class="bg edit_wrap comtable_e">
		<el-form ref="form" :model="form" status-icon label-width="120px" v-if="is_view()">
		<el-row class="row_ce"> 
							<el-col v-if="$check_field('get','pet_number') || $check_field('add','pet_number') || $check_field('set','pet_number')" :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
							<el-form-item label="宠物编号" prop="pet_number">
															<el-input id="pet_number" v-model="form['pet_number']" placeholder="请输入宠物编号"
							  v-if="(form['pet_information_id'] && $check_field('set','pet_number')) || (!form['pet_information_id'] && $check_field('add','pet_number'))" :disabled="true"></el-input>
					<div v-else-if="$check_field('get','pet_number')">{{form['pet_number']}}</div>
											</el-form-item>
			</el-col>
								<el-col v-if="$check_field('get','pet_name') || $check_field('add','pet_name') || $check_field('set','pet_name')" :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
							<el-form-item label="宠物名称" prop="pet_name">
															<el-input id="pet_name" v-model="form['pet_name']" placeholder="请输入宠物名称"
							  v-if="(form['pet_information_id'] && $check_field('set','pet_name')) || (!form['pet_information_id'] && $check_field('add','pet_name'))" :disabled="disabledObj['pet_name_isDisabled']"></el-input>
					<div v-else-if="$check_field('get','pet_name')">{{form['pet_name']}}</div>
											</el-form-item>
			</el-col>
								<el-col v-if="$check_field('get','pet_age') || $check_field('add','pet_age') || $check_field('set','pet_age')" :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
							<el-form-item label="宠物年龄" prop="pet_age">
											<el-input-number id="pet_age" v-model.number="form['pet_age']"
						v-if="(form['pet_information_id'] && $check_field('set','pet_age')) || (!form['pet_information_id'] && $check_field('add','pet_age'))" :disabled="disabledObj['pet_age_isDisabled']"></el-input-number>
					<div v-else-if="$check_field('get','pet_age')">{{form['pet_age']}}</div>
							</el-form-item>
			</el-col>
								<el-col v-if="$check_field('get','pet_breed') || $check_field('add','pet_breed') || $check_field('set','pet_breed')" :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
							<el-form-item label="宠物品种" prop="pet_breed">
															<el-input id="pet_breed" v-model="form['pet_breed']" placeholder="请输入宠物品种"
							  v-if="(form['pet_information_id'] && $check_field('set','pet_breed')) || (!form['pet_information_id'] && $check_field('add','pet_breed'))" :disabled="disabledObj['pet_breed_isDisabled']"></el-input>
					<div v-else-if="$check_field('get','pet_breed')">{{form['pet_breed']}}</div>
											</el-form-item>
			</el-col>
								<el-col v-if="$check_field('get','adoption_status') || $check_field('add','adoption_status') || $check_field('set','adoption_status')" :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
							<el-form-item label="领养状态" prop="adoption_status">
											<el-select id="adoption_status" v-model="form['adoption_status']"
						v-if="(form['pet_information_id'] && $check_field('set','adoption_status')) || (!form['pet_information_id'] && $check_field('add','adoption_status'))">
						<el-option v-for="o in list_adoption_status" :key="o" :label="o" :value="o">
						</el-option>
					</el-select>
					<div v-else-if="$check_field('get','adoption_status')">{{form['adoption_status']}}</div>
							</el-form-item>
			</el-col>
								<el-col v-if="$check_field('get','appearance_features') || $check_field('add','appearance_features') || $check_field('set','appearance_features')" :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
							<el-form-item label="外观特征" prop="appearance_features">
															<el-input id="appearance_features" v-model="form['appearance_features']" placeholder="请输入外观特征"
							  v-if="(form['pet_information_id'] && $check_field('set','appearance_features')) || (!form['pet_information_id'] && $check_field('add','appearance_features'))" :disabled="disabledObj['appearance_features_isDisabled']"></el-input>
					<div v-else-if="$check_field('get','appearance_features')">{{form['appearance_features']}}</div>
											</el-form-item>
			</el-col>
								<el-col v-if="$check_field('get','health_status') || $check_field('add','health_status') || $check_field('set','health_status')" :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
							<el-form-item label="健康状况" prop="health_status">
															<el-input id="health_status" v-model="form['health_status']" placeholder="请输入健康状况"
							  v-if="(form['pet_information_id'] && $check_field('set','health_status')) || (!form['pet_information_id'] && $check_field('add','health_status'))" :disabled="disabledObj['health_status_isDisabled']"></el-input>
					<div v-else-if="$check_field('get','health_status')">{{form['health_status']}}</div>
											</el-form-item>
			</el-col>
								<el-col v-if="$check_field('get','vaccine_information') || $check_field('add','vaccine_information') || $check_field('set','vaccine_information')" :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
							<el-form-item label="疫苗信息" prop="vaccine_information">
															<el-input id="vaccine_information" v-model="form['vaccine_information']" placeholder="请输入疫苗信息"
							  v-if="(form['pet_information_id'] && $check_field('set','vaccine_information')) || (!form['pet_information_id'] && $check_field('add','vaccine_information'))" :disabled="disabledObj['vaccine_information_isDisabled']"></el-input>
					<div v-else-if="$check_field('get','vaccine_information')">{{form['vaccine_information']}}</div>
											</el-form-item>
			</el-col>
								<el-col v-if="$check_field('get','pet_pictures') || $check_field('add','pet_pictures') || $check_field('set','pet_pictures')" :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
							<el-form-item label="宠物图片" prop="pet_pictures">
											<el-upload :disabled="disabledObj['pet_pictures_isDisabled']" class="avatar-uploader" drag
						accept="image/gif, image/jpeg, image/png, image/jpg" action="" :http-request="upload_pet_pictures"
						:show-file-list="false" v-if="(form['pet_information_id'] && $check_field('set','pet_pictures')) || (!form['pet_information_id'] && $check_field('add','pet_pictures'))">
						<img id="pet_pictures" v-if="form['pet_pictures']" :src="$fullUrl(form['pet_pictures'])" class="avatar">
						<i v-else class="el-icon-plus avatar-uploader-icon"></i>
					</el-upload>
					<el-image v-else-if="$check_field('get','pet_pictures')" style="width: 100px; height: 100px"
						:src="$fullUrl(form['pet_pictures'])" :preview-src-list="[$fullUrl(form['pet_pictures'])]">
						<div slot="error" class="image-slot">
							<img src="../../../public/img/error.png" style="width: 90px; height: 90px" />
						</div>
					</el-image>
							</el-form-item>
			</el-col>
								<el-col v-if="$check_field('get','detailed_description') || $check_field('add','detailed_description') || $check_field('set','detailed_description')" :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
							<el-form-item label="详细说明" prop="detailed_description">
											<el-input type="textarea" id="detailed_description" v-model="form['detailed_description']" placeholder="请输入详细说明"
						v-if="(form['pet_information_id'] && $check_field('set','detailed_description')) || (!form['pet_information_id'] && $check_field('add','detailed_description'))" :disabled="disabledObj['detailed_description_isDisabled']"></el-input>
					<div v-else-if="$check_field('get','detailed_description')">{{form['detailed_description']}}</div>
							</el-form-item>
			</el-col>
						
	
	
		
		
						<el-col :xs="24" :sm="12" :lg="8" class="el_form_item_warp" v-if="!form['source_user_id'] && 0 > 0">
			  <el-form-item label="申请领养限次">
				<el-input id="limit_times" v-model="form['application_for_adoption_limit_times']" placeholder="申请领养限制次数，0为不限"
						  v-if="$check_option('/pet_information/view','can_limits')"
				></el-input>
				<div v-else-if="$check_action('/pet_information/view','get')" v-html="form['application_for_adoption_limit_times']"></div>
			  </el-form-item>
			</el-col>
			
	
	
		
		
	
		</el-row>
			<el-col :xs="24" :sm="12" :lg="8" class="el_form_btn_warp">
				<el-form-item v-if="$check_action('/pet_information/view','set') || $check_action('/pet_information/view','add')">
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
				field: "pet_information_id",
				url_add: "~/api/pet_information/add?",
				url_set: "~/api/pet_information/set?",
				url_get_obj: "~/api/pet_information/get_obj?",
				url_upload: "~/api/pet_information/upload?",

				query: {
					"pet_information_id": 0,
				},

				form: {
								"pet_number": this.$get_stamp(), // 宠物编号
										"pet_name":  '', // 宠物名称
										"pet_age":  0, // 宠物年龄
										"pet_breed":  '', // 宠物品种
										"adoption_status":  '', // 领养状态
										"appearance_features":  '', // 外观特征
										"health_status":  '', // 健康状况
										"vaccine_information":  '', // 疫苗信息
										"pet_pictures":  '', // 宠物图片
										"detailed_description":  '', // 详细说明
											"pet_information_id": 0, // ID
													"application_for_adoption_limit_times": 0, // 申请领养限制次数
												},
				disabledObj:{
								"pet_number_isDisabled": false,
										"pet_name_isDisabled": false,
					          			"pet_age_isDisabled": false,
										"pet_breed_isDisabled": false,
										"adoption_status_isDisabled": false,
										"appearance_features_isDisabled": false,
										"health_status_isDisabled": false,
										"vaccine_information_isDisabled": false,
										"pet_pictures_isDisabled": false,
										"detailed_description_isDisabled": false,
										},

	
			
			
			
									// 领养状态选项列表
				list_adoption_status: ['已领养','待领养'],
	
			
			
			
			
			
		
			}
		},
		methods: {

	
	
			
	
			
	
			
	
			
	
			
	
			
	
			
	
						/**
			 * 上传宠物图片
			 * @param {Object} param 图片参数
			 */
			upload_pet_pictures(param){
									this.uploadFile(param.file, "pet_pictures");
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
					bl = this.$check_action('/pet_information/table','add');
					console.log(bl ? "你有表格添加权限视作有添加权限" : "你没有表格添加权限");
				}
				if(!bl){
					bl = this.$check_action('/pet_information/table','set');
					console.log(bl ? "你有表格添加权限视作有修改权限" : "你没有表格修改权限");
				}
				if(!bl){
					bl = this.$check_action('/pet_information/view','add');
					console.log(bl ? "你有视图添加权限视作有添加权限" : "你没有视图添加权限");
				}
				if(!bl){
					bl = this.$check_action('/pet_information/view','set');
					console.log(bl ? "你有视图修改权限视作有修改权限" : "你没有视图修改权限");
				}
				if(!bl){
					bl = this.$check_action('/pet_information/view','get');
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

<template>
	<el-main class="bg edit_wrap comtable_e">
		<el-form ref="form" :model="form" status-icon label-width="120px" v-if="is_view()">
		<el-row class="row_ce"> 
							<el-col v-if="$check_field('get','hospital_number') || $check_field('add','hospital_number') || $check_field('set','hospital_number')" :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
							<el-form-item label="医院编号" prop="hospital_number">
															<el-input id="hospital_number" v-model="form['hospital_number']" placeholder="请输入医院编号"
							  v-if="(form['pet_hospital_id'] && $check_field('set','hospital_number')) || (!form['pet_hospital_id'] && $check_field('add','hospital_number'))" :disabled="disabledObj['hospital_number_isDisabled']"></el-input>
					<div v-else-if="$check_field('get','hospital_number')">{{form['hospital_number']}}</div>
											</el-form-item>
			</el-col>
								<el-col v-if="$check_field('get','hospital_name') || $check_field('add','hospital_name') || $check_field('set','hospital_name')" :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
							<el-form-item label="医院名称" prop="hospital_name">
															<el-input id="hospital_name" v-model="form['hospital_name']" placeholder="请输入医院名称"
							  v-if="(form['pet_hospital_id'] && $check_field('set','hospital_name')) || (!form['pet_hospital_id'] && $check_field('add','hospital_name'))" :disabled="disabledObj['hospital_name_isDisabled']"></el-input>
					<div v-else-if="$check_field('get','hospital_name')">{{form['hospital_name']}}</div>
											</el-form-item>
			</el-col>
								<el-col v-if="$check_field('get','hospital_qualification') || $check_field('add','hospital_qualification') || $check_field('set','hospital_qualification')" :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
							<el-form-item label="医院资质" prop="hospital_qualification">
															<el-input id="hospital_qualification" v-model="form['hospital_qualification']" placeholder="请输入医院资质"
							  v-if="(form['pet_hospital_id'] && $check_field('set','hospital_qualification')) || (!form['pet_hospital_id'] && $check_field('add','hospital_qualification'))" :disabled="disabledObj['hospital_qualification_isDisabled']"></el-input>
					<div v-else-if="$check_field('get','hospital_qualification')">{{form['hospital_qualification']}}</div>
											</el-form-item>
			</el-col>
								<el-col v-if="$check_field('get','working_time') || $check_field('add','working_time') || $check_field('set','working_time')" :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
							<el-form-item label="工作时间" prop="working_time">
															<el-input id="working_time" v-model="form['working_time']" placeholder="请输入工作时间"
							  v-if="(form['pet_hospital_id'] && $check_field('set','working_time')) || (!form['pet_hospital_id'] && $check_field('add','working_time'))" :disabled="disabledObj['working_time_isDisabled']"></el-input>
					<div v-else-if="$check_field('get','working_time')">{{form['working_time']}}</div>
											</el-form-item>
			</el-col>
								<el-col v-if="$check_field('get','hospital_phone') || $check_field('add','hospital_phone') || $check_field('set','hospital_phone')" :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
							<el-form-item label="医院电话" prop="hospital_phone">
											<el-input id="hospital_phone" v-model="form['hospital_phone']" placeholder="请输入医院电话" type="tel"
						v-if="(form['pet_hospital_id'] && $check_field('set','hospital_phone')) || (!form['pet_hospital_id'] && $check_field('add','hospital_phone'))">
					</el-input>
					<div v-else-if="$check_field('get','hospital_phone')">{{form['hospital_phone']}}</div>
							</el-form-item>
			</el-col>
								<el-col v-if="$check_field('get','address_information') || $check_field('add','address_information') || $check_field('set','address_information')" :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
							<el-form-item label="地址信息" prop="address_information">
															<el-input id="address_information" v-model="form['address_information']" placeholder="请输入地址信息"
							  v-if="(form['pet_hospital_id'] && $check_field('set','address_information')) || (!form['pet_hospital_id'] && $check_field('add','address_information'))" :disabled="disabledObj['address_information_isDisabled']"></el-input>
					<div v-else-if="$check_field('get','address_information')">{{form['address_information']}}</div>
											</el-form-item>
			</el-col>
								<el-col v-if="$check_field('get','hospital_pictures') || $check_field('add','hospital_pictures') || $check_field('set','hospital_pictures')" :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
							<el-form-item label="医院图片" prop="hospital_pictures">
											<el-upload :disabled="disabledObj['hospital_pictures_isDisabled']" class="avatar-uploader" drag
						accept="image/gif, image/jpeg, image/png, image/jpg" action="" :http-request="upload_hospital_pictures"
						:show-file-list="false" v-if="(form['pet_hospital_id'] && $check_field('set','hospital_pictures')) || (!form['pet_hospital_id'] && $check_field('add','hospital_pictures'))">
						<img id="hospital_pictures" v-if="form['hospital_pictures']" :src="$fullUrl(form['hospital_pictures'])" class="avatar">
						<i v-else class="el-icon-plus avatar-uploader-icon"></i>
					</el-upload>
					<el-image v-else-if="$check_field('get','hospital_pictures')" style="width: 100px; height: 100px"
						:src="$fullUrl(form['hospital_pictures'])" :preview-src-list="[$fullUrl(form['hospital_pictures'])]">
						<div slot="error" class="image-slot">
							<img src="../../../public/img/error.png" style="width: 90px; height: 90px" />
						</div>
					</el-image>
							</el-form-item>
			</el-col>
								<el-col v-if="$check_field('get','regular_service') || $check_field('add','regular_service') || $check_field('set','regular_service')" :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
							<el-form-item label="常规服务" prop="regular_service">
											<el-input type="textarea" id="regular_service" v-model="form['regular_service']" placeholder="请输入常规服务"
						v-if="(form['pet_hospital_id'] && $check_field('set','regular_service')) || (!form['pet_hospital_id'] && $check_field('add','regular_service'))" :disabled="disabledObj['regular_service_isDisabled']"></el-input>
					<div v-else-if="$check_field('get','regular_service')">{{form['regular_service']}}</div>
							</el-form-item>
			</el-col>
								<el-col v-if="$check_field('get','featured_services') || $check_field('add','featured_services') || $check_field('set','featured_services')" :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
							<el-form-item label="特色服务" prop="featured_services">
											<el-input type="textarea" id="featured_services" v-model="form['featured_services']" placeholder="请输入特色服务"
						v-if="(form['pet_hospital_id'] && $check_field('set','featured_services')) || (!form['pet_hospital_id'] && $check_field('add','featured_services'))" :disabled="disabledObj['featured_services_isDisabled']"></el-input>
					<div v-else-if="$check_field('get','featured_services')">{{form['featured_services']}}</div>
							</el-form-item>
			</el-col>
								<el-col v-if="$check_field('get','hospital_introduction') || $check_field('add','hospital_introduction') || $check_field('set','hospital_introduction')" :xs="24" :sm="24" :lg="24" class="el_form_editor_warp">
							<el-form-item label="医院介绍" prop="hospital_introduction">
								<quill-editor v-model.number="form['hospital_introduction']"
						v-if="(form['pet_hospital_id'] && $check_field('set','hospital_introduction')) || (!form['pet_hospital_id'] && $check_field('add','hospital_introduction')) ">
					</quill-editor>
					<div v-else-if="$check_field('get','hospital_introduction')" v-html="form['hospital_introduction']"></div>
				</el-form-item>
			</el-col>
						
	
	
		
		
						<el-col :xs="24" :sm="12" :lg="8" class="el_form_item_warp" v-if="!form['source_user_id'] && 0 > 0">
			  <el-form-item label="预约检查限次">
				<el-input id="limit_times" v-model="form['appointment_inspection_limit_times']" placeholder="预约检查限制次数，0为不限"
						  v-if="$check_option('/pet_hospital/view','can_limits')"
				></el-input>
				<div v-else-if="$check_action('/pet_hospital/view','get')" v-html="form['appointment_inspection_limit_times']"></div>
			  </el-form-item>
			</el-col>
			
	
	
		
		
	
		</el-row>
			<el-col :xs="24" :sm="12" :lg="8" class="el_form_btn_warp">
				<el-form-item v-if="$check_action('/pet_hospital/view','set') || $check_action('/pet_hospital/view','add')">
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
				field: "pet_hospital_id",
				url_add: "~/api/pet_hospital/add?",
				url_set: "~/api/pet_hospital/set?",
				url_get_obj: "~/api/pet_hospital/get_obj?",
				url_upload: "~/api/pet_hospital/upload?",

				query: {
					"pet_hospital_id": 0,
				},

				form: {
								"hospital_number":  '', // 医院编号
										"hospital_name":  '', // 医院名称
										"hospital_qualification":  '', // 医院资质
										"working_time":  '', // 工作时间
										"hospital_phone":  '', // 医院电话
										"address_information":  '', // 地址信息
										"hospital_pictures":  '', // 医院图片
										"regular_service":  '', // 常规服务
										"featured_services":  '', // 特色服务
										"hospital_introduction":  '', // 医院介绍
											"pet_hospital_id": 0, // ID
													"appointment_inspection_limit_times": 0, // 预约检查限制次数
												},
				disabledObj:{
								"hospital_number_isDisabled": false,
										"hospital_name_isDisabled": false,
										"hospital_qualification_isDisabled": false,
										"working_time_isDisabled": false,
										"hospital_phone_isDisabled": false,
										"address_information_isDisabled": false,
										"hospital_pictures_isDisabled": false,
										"regular_service_isDisabled": false,
										"featured_services_isDisabled": false,
										"hospital_introduction_isDisabled": false,
										},

	
			
			
			
			
			
			
			
			
			
		
			}
		},
		methods: {

	
	
			
	
			
	
			
	
			
	
			
	
						/**
			 * 上传医院图片
			 * @param {Object} param 图片参数
			 */
			upload_hospital_pictures(param){
									this.uploadFile(param.file, "hospital_pictures");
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
					
																																																							let hospital_phone_mob_regular=/^((0\d{2,3})-)?(\d{7,8})$/;
				if(param.hospital_phone && !hospital_phone_mob_regular.test(param.hospital_phone)){
					return "电话号码格式错误"
				}
																																																																			return null;
			},

			is_view(){
				// var bl = this.user_group == "管理员";
				var bl = false;

				if(!bl){
					bl = this.$check_action('/pet_hospital/table','add');
					console.log(bl ? "你有表格添加权限视作有添加权限" : "你没有表格添加权限");
				}
				if(!bl){
					bl = this.$check_action('/pet_hospital/table','set');
					console.log(bl ? "你有表格添加权限视作有修改权限" : "你没有表格修改权限");
				}
				if(!bl){
					bl = this.$check_action('/pet_hospital/view','add');
					console.log(bl ? "你有视图添加权限视作有添加权限" : "你没有视图添加权限");
				}
				if(!bl){
					bl = this.$check_action('/pet_hospital/view','set');
					console.log(bl ? "你有视图修改权限视作有修改权限" : "你没有视图修改权限");
				}
				if(!bl){
					bl = this.$check_action('/pet_hospital/view','get');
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

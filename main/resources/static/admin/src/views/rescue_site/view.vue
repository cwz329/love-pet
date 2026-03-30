<template>
	<el-main class="bg edit_wrap comtable_e">
		<el-form ref="form" :model="form" status-icon label-width="120px" v-if="is_view()">
		<el-row class="row_ce"> 
							<el-col v-if="$check_field('get','site_number') || $check_field('add','site_number') || $check_field('set','site_number')" :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
							<el-form-item label="站点编号" prop="site_number">
															<el-input id="site_number" v-model="form['site_number']" placeholder="请输入站点编号"
							  v-if="(form['rescue_site_id'] && $check_field('set','site_number')) || (!form['rescue_site_id'] && $check_field('add','site_number'))" :disabled="true"></el-input>
					<div v-else-if="$check_field('get','site_number')">{{form['site_number']}}</div>
											</el-form-item>
			</el-col>
								<el-col v-if="$check_field('get','site_name') || $check_field('add','site_name') || $check_field('set','site_name')" :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
							<el-form-item label="站点名称" prop="site_name">
															<el-input id="site_name" v-model="form['site_name']" placeholder="请输入站点名称"
							  v-if="(form['rescue_site_id'] && $check_field('set','site_name')) || (!form['rescue_site_id'] && $check_field('add','site_name'))" :disabled="disabledObj['site_name_isDisabled']"></el-input>
					<div v-else-if="$check_field('get','site_name')">{{form['site_name']}}</div>
											</el-form-item>
			</el-col>
								<el-col v-if="$check_field('get','site_type') || $check_field('add','site_type') || $check_field('set','site_type')" :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
							<el-form-item label="站点类型" prop="site_type">
											<el-select id="site_type" v-model="form['site_type']"
						v-if="(form['rescue_site_id'] && $check_field('set','site_type')) || (!form['rescue_site_id'] && $check_field('add','site_type'))">
						<el-option v-for="o in list_site_type" :key="o" :label="o" :value="o">
						</el-option>
					</el-select>
					<div v-else-if="$check_field('get','site_type')">{{form['site_type']}}</div>
							</el-form-item>
			</el-col>
								<el-col v-if="$check_field('get','opening_hours') || $check_field('add','opening_hours') || $check_field('set','opening_hours')" :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
							<el-form-item label="开放时间" prop="opening_hours">
															<el-input id="opening_hours" v-model="form['opening_hours']" placeholder="请输入开放时间"
							  v-if="(form['rescue_site_id'] && $check_field('set','opening_hours')) || (!form['rescue_site_id'] && $check_field('add','opening_hours'))" :disabled="disabledObj['opening_hours_isDisabled']"></el-input>
					<div v-else-if="$check_field('get','opening_hours')">{{form['opening_hours']}}</div>
											</el-form-item>
			</el-col>
								<el-col v-if="$check_field('get','site_owner') || $check_field('add','site_owner') || $check_field('set','site_owner')" :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
							<el-form-item label="站点负责人" prop="site_owner">
															<el-input id="site_owner" v-model="form['site_owner']" placeholder="请输入站点负责人"
							  v-if="(form['rescue_site_id'] && $check_field('set','site_owner')) || (!form['rescue_site_id'] && $check_field('add','site_owner'))" :disabled="disabledObj['site_owner_isDisabled']"></el-input>
					<div v-else-if="$check_field('get','site_owner')">{{form['site_owner']}}</div>
											</el-form-item>
			</el-col>
								<el-col v-if="$check_field('get','site_phone') || $check_field('add','site_phone') || $check_field('set','site_phone')" :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
							<el-form-item label="站点电话" prop="site_phone">
											<el-input id="site_phone" v-model="form['site_phone']" placeholder="请输入站点电话" type="tel"
						v-if="(form['rescue_site_id'] && $check_field('set','site_phone')) || (!form['rescue_site_id'] && $check_field('add','site_phone'))">
					</el-input>
					<div v-else-if="$check_field('get','site_phone')">{{form['site_phone']}}</div>
							</el-form-item>
			</el-col>
								<el-col v-if="$check_field('get','number_of_historical_salvation') || $check_field('add','number_of_historical_salvation') || $check_field('set','number_of_historical_salvation')" :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
							<el-form-item label="历史救助数" prop="number_of_historical_salvation">
											<el-input-number id="number_of_historical_salvation" v-model.number="form['number_of_historical_salvation']"
						v-if="(form['rescue_site_id'] && $check_field('set','number_of_historical_salvation')) || (!form['rescue_site_id'] && $check_field('add','number_of_historical_salvation'))" :disabled="disabledObj['number_of_historical_salvation_isDisabled']"></el-input-number>
					<div v-else-if="$check_field('get','number_of_historical_salvation')">{{form['number_of_historical_salvation']}}</div>
							</el-form-item>
			</el-col>
								<el-col v-if="$check_field('get','site_picture') || $check_field('add','site_picture') || $check_field('set','site_picture')" :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
							<el-form-item label="站点图片" prop="site_picture">
											<el-upload :disabled="disabledObj['site_picture_isDisabled']" class="avatar-uploader" drag
						accept="image/gif, image/jpeg, image/png, image/jpg" action="" :http-request="upload_site_picture"
						:show-file-list="false" v-if="(form['rescue_site_id'] && $check_field('set','site_picture')) || (!form['rescue_site_id'] && $check_field('add','site_picture'))">
						<img id="site_picture" v-if="form['site_picture']" :src="$fullUrl(form['site_picture'])" class="avatar">
						<i v-else class="el-icon-plus avatar-uploader-icon"></i>
					</el-upload>
					<el-image v-else-if="$check_field('get','site_picture')" style="width: 100px; height: 100px"
						:src="$fullUrl(form['site_picture'])" :preview-src-list="[$fullUrl(form['site_picture'])]">
						<div slot="error" class="image-slot">
							<img src="../../../public/img/error.png" style="width: 90px; height: 90px" />
						</div>
					</el-image>
							</el-form-item>
			</el-col>
								<el-col v-if="$check_field('get','site_materials') || $check_field('add','site_materials') || $check_field('set','site_materials')" :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
							<el-form-item label="站点物资" prop="site_materials">
											<el-input type="textarea" id="site_materials" v-model="form['site_materials']" placeholder="请输入站点物资"
						v-if="(form['rescue_site_id'] && $check_field('set','site_materials')) || (!form['rescue_site_id'] && $check_field('add','site_materials'))" :disabled="disabledObj['site_materials_isDisabled']"></el-input>
					<div v-else-if="$check_field('get','site_materials')">{{form['site_materials']}}</div>
							</el-form-item>
			</el-col>
								<el-col v-if="$check_field('get','detailed_address') || $check_field('add','detailed_address') || $check_field('set','detailed_address')" :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
							<el-form-item label="详细地址" prop="detailed_address">
											<el-input type="textarea" id="detailed_address" v-model="form['detailed_address']" placeholder="请输入详细地址"
						v-if="(form['rescue_site_id'] && $check_field('set','detailed_address')) || (!form['rescue_site_id'] && $check_field('add','detailed_address'))" :disabled="disabledObj['detailed_address_isDisabled']"></el-input>
					<div v-else-if="$check_field('get','detailed_address')">{{form['detailed_address']}}</div>
							</el-form-item>
			</el-col>
						
	
	
		
		
						<el-col :xs="24" :sm="12" :lg="8" class="el_form_item_warp" v-if="!form['source_user_id'] && 0 > 0">
			  <el-form-item label="收容宠物限次">
				<el-input id="limit_times" v-model="form['containment_information_limit_times']" placeholder="收容宠物限制次数，0为不限"
						  v-if="$check_option('/rescue_site/view','can_limits')"
				></el-input>
				<div v-else-if="$check_action('/rescue_site/view','get')" v-html="form['containment_information_limit_times']"></div>
			  </el-form-item>
			</el-col>
			
	
	
		
		
	
		</el-row>
			<el-col :xs="24" :sm="12" :lg="8" class="el_form_btn_warp">
				<el-form-item v-if="$check_action('/rescue_site/view','set') || $check_action('/rescue_site/view','add')">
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
				field: "rescue_site_id",
				url_add: "~/api/rescue_site/add?",
				url_set: "~/api/rescue_site/set?",
				url_get_obj: "~/api/rescue_site/get_obj?",
				url_upload: "~/api/rescue_site/upload?",

				query: {
					"rescue_site_id": 0,
				},

				form: {
								"site_number": this.$get_stamp(), // 站点编号
										"site_name":  '', // 站点名称
										"site_type":  '', // 站点类型
										"opening_hours":  '', // 开放时间
										"site_owner":  '', // 站点负责人
										"site_phone":  '', // 站点电话
										"number_of_historical_salvation":  0, // 历史救助数
										"site_picture":  '', // 站点图片
										"site_materials":  '', // 站点物资
										"detailed_address":  '', // 详细地址
											"rescue_site_id": 0, // ID
													"containment_information_limit_times": 0, // 收容宠物限制次数
												},
				disabledObj:{
								"site_number_isDisabled": false,
										"site_name_isDisabled": false,
										"site_type_isDisabled": false,
										"opening_hours_isDisabled": false,
										"site_owner_isDisabled": false,
										"site_phone_isDisabled": false,
					          			"number_of_historical_salvation_isDisabled": false,
										"site_picture_isDisabled": false,
										"site_materials_isDisabled": false,
										"detailed_address_isDisabled": false,
										},

	
			
									// 站点类型选项列表
				list_site_type: ['医疗站','临时救助','喂养点'],
	
			
			
			
			
			
			
			
		
			}
		},
		methods: {

	
	
			
	
			
	
			
	
			
	
			
	
			
	
						/**
			 * 上传站点图片
			 * @param {Object} param 图片参数
			 */
			upload_site_picture(param){
									this.uploadFile(param.file, "site_picture");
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
					
																																																																		let site_phone_mob_regular=/^((0\d{2,3})-)?(\d{7,8})$/;
				if(param.site_phone && !site_phone_mob_regular.test(param.site_phone)){
					return "电话号码格式错误"
				}
																																																								return null;
			},

			is_view(){
				// var bl = this.user_group == "管理员";
				var bl = false;

				if(!bl){
					bl = this.$check_action('/rescue_site/table','add');
					console.log(bl ? "你有表格添加权限视作有添加权限" : "你没有表格添加权限");
				}
				if(!bl){
					bl = this.$check_action('/rescue_site/table','set');
					console.log(bl ? "你有表格添加权限视作有修改权限" : "你没有表格修改权限");
				}
				if(!bl){
					bl = this.$check_action('/rescue_site/view','add');
					console.log(bl ? "你有视图添加权限视作有添加权限" : "你没有视图添加权限");
				}
				if(!bl){
					bl = this.$check_action('/rescue_site/view','set');
					console.log(bl ? "你有视图修改权限视作有修改权限" : "你没有视图修改权限");
				}
				if(!bl){
					bl = this.$check_action('/rescue_site/view','get');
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

<template>
	<el-main class="bg edit_wrap comtable_e">
		<el-form ref="form" :model="form" status-icon label-width="120px" v-if="is_view()">
		<el-row class="row_ce"> 
							<el-col v-if="$check_field('get','site_number') || $check_field('add','site_number') || $check_field('set','site_number')" :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
							<el-form-item label="站点编号" prop="site_number">
															<el-input id="site_number" v-model="form['site_number']" placeholder="请输入站点编号"
							  v-if="(form['containment_information_id'] && $check_field('set','site_number')) || (!form['containment_information_id'] && $check_field('add','site_number'))" :disabled="disabledObj['site_number_isDisabled']"></el-input>
					<div v-else-if="$check_field('get','site_number')">{{form['site_number']}}</div>
											</el-form-item>
			</el-col>
								<el-col v-if="$check_field('get','site_name') || $check_field('add','site_name') || $check_field('set','site_name')" :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
							<el-form-item label="站点名称" prop="site_name">
															<el-input id="site_name" v-model="form['site_name']" placeholder="请输入站点名称"
							  v-if="(form['containment_information_id'] && $check_field('set','site_name')) || (!form['containment_information_id'] && $check_field('add','site_name'))" :disabled="disabledObj['site_name_isDisabled']"></el-input>
					<div v-else-if="$check_field('get','site_name')">{{form['site_name']}}</div>
											</el-form-item>
			</el-col>
								<el-col v-if="$check_field('get','site_type') || $check_field('add','site_type') || $check_field('set','site_type')" :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
							<el-form-item label="站点类型" prop="site_type">
															<el-input id="site_type" v-model="form['site_type']" placeholder="请输入站点类型"
							  v-if="(form['containment_information_id'] && $check_field('set','site_type')) || (!form['containment_information_id'] && $check_field('add','site_type'))" :disabled="disabledObj['site_type_isDisabled']"></el-input>
					<div v-else-if="$check_field('get','site_type')">{{form['site_type']}}</div>
											</el-form-item>
			</el-col>
								<el-col v-if="$check_field('get','opening_hours') || $check_field('add','opening_hours') || $check_field('set','opening_hours')" :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
							<el-form-item label="开放时间" prop="opening_hours">
															<el-input id="opening_hours" v-model="form['opening_hours']" placeholder="请输入开放时间"
							  v-if="(form['containment_information_id'] && $check_field('set','opening_hours')) || (!form['containment_information_id'] && $check_field('add','opening_hours'))" :disabled="disabledObj['opening_hours_isDisabled']"></el-input>
					<div v-else-if="$check_field('get','opening_hours')">{{form['opening_hours']}}</div>
											</el-form-item>
			</el-col>
								<el-col v-if="$check_field('get','registered_user') || $check_field('add','registered_user') || $check_field('set','registered_user')" :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
							<el-form-item label="注册用户" prop="registered_user">
																					<div v-if="user_group !== '管理员'">
							{{ get_user_session_registered_user(form['registered_user']) }}
							<el-select v-if="(form['containment_information_id'] && $check_field('set','registered_user')) || (!form['containment_information_id'] && $check_field('add','registered_user'))" id="registered_user" v-model="form['registered_user']" :disabled="disabledObj['registered_user_isDisabled']">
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
							  v-if="(form['containment_information_id'] && $check_field('set','user_name')) || (!form['containment_information_id'] && $check_field('add','user_name'))" :disabled="disabledObj['user_name_isDisabled']"></el-input>
					<div v-else-if="$check_field('get','user_name')">{{form['user_name']}}</div>
											</el-form-item>
			</el-col>
								<el-col v-if="$check_field('get','pet_name') || $check_field('add','pet_name') || $check_field('set','pet_name')" :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
							<el-form-item label="宠物名称" prop="pet_name">
															<el-input id="pet_name" v-model="form['pet_name']" placeholder="请输入宠物名称"
							  v-if="(form['containment_information_id'] && $check_field('set','pet_name')) || (!form['containment_information_id'] && $check_field('add','pet_name'))" :disabled="disabledObj['pet_name_isDisabled']"></el-input>
					<div v-else-if="$check_field('get','pet_name')">{{form['pet_name']}}</div>
											</el-form-item>
			</el-col>
								<el-col v-if="$check_field('get','pet_age') || $check_field('add','pet_age') || $check_field('set','pet_age')" :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
							<el-form-item label="宠物年龄" prop="pet_age">
											<el-input-number id="pet_age" v-model.number="form['pet_age']"
						v-if="(form['containment_information_id'] && $check_field('set','pet_age')) || (!form['containment_information_id'] && $check_field('add','pet_age'))" :disabled="disabledObj['pet_age_isDisabled']"></el-input-number>
					<div v-else-if="$check_field('get','pet_age')">{{form['pet_age']}}</div>
							</el-form-item>
			</el-col>
								<el-col v-if="$check_field('get','pet_breed') || $check_field('add','pet_breed') || $check_field('set','pet_breed')" :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
							<el-form-item label="宠物品种" prop="pet_breed">
															<el-input id="pet_breed" v-model="form['pet_breed']" placeholder="请输入宠物品种"
							  v-if="(form['containment_information_id'] && $check_field('set','pet_breed')) || (!form['containment_information_id'] && $check_field('add','pet_breed'))" :disabled="disabledObj['pet_breed_isDisabled']"></el-input>
					<div v-else-if="$check_field('get','pet_breed')">{{form['pet_breed']}}</div>
											</el-form-item>
			</el-col>
								<el-col v-if="$check_field('get','containment_time') || $check_field('add','containment_time') || $check_field('set','containment_time')" :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
							<el-form-item label="收容时间" prop="containment_time">
											<el-date-picker :disabled="disabledObj['containment_time_isDisabled']" v-if="(form['containment_information_id'] && $check_field('set','containment_time')) || (!form['containment_information_id'] && $check_field('add','containment_time'))" id="containment_time"
						v-model="form['containment_time']" type="datetime" placeholder="选择日期时间">
					</el-date-picker>
					<div v-else-if="$check_field('get','containment_time')">{{form['containment_time']}}</div>
							</el-form-item>
			</el-col>
								<el-col v-if="$check_field('get','health_status') || $check_field('add','health_status') || $check_field('set','health_status')" :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
							<el-form-item label="健康状态" prop="health_status">
											<el-input type="textarea" id="health_status" v-model="form['health_status']" placeholder="请输入健康状态"
						v-if="(form['containment_information_id'] && $check_field('set','health_status')) || (!form['containment_information_id'] && $check_field('add','health_status'))" :disabled="disabledObj['health_status_isDisabled']"></el-input>
					<div v-else-if="$check_field('get','health_status')">{{form['health_status']}}</div>
							</el-form-item>
			</el-col>
								<el-col v-if="$check_field('get','pet_status') || $check_field('add','pet_status') || $check_field('set','pet_status')" :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
							<el-form-item label="宠物状态" prop="pet_status">
											<el-input type="textarea" id="pet_status" v-model="form['pet_status']" placeholder="请输入宠物状态"
						v-if="(form['containment_information_id'] && $check_field('set','pet_status')) || (!form['containment_information_id'] && $check_field('add','pet_status'))" :disabled="disabledObj['pet_status_isDisabled']"></el-input>
					<div v-else-if="$check_field('get','pet_status')">{{form['pet_status']}}</div>
							</el-form-item>
			</el-col>
						
	
	
		
		
	
	
	
		
		
	
		</el-row>
			<el-col :xs="24" :sm="12" :lg="8" class="el_form_btn_warp">
				<el-form-item v-if="$check_action('/containment_information/view','set') || $check_action('/containment_information/view','add')">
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
				field: "containment_information_id",
				url_add: "~/api/containment_information/add?",
				url_set: "~/api/containment_information/set?",
				url_get_obj: "~/api/containment_information/get_obj?",
				url_upload: "~/api/containment_information/upload?",

				query: {
					"containment_information_id": 0,
				},

				form: {
								"site_number":  '', // 站点编号
										"site_name":  '', // 站点名称
										"site_type":  '', // 站点类型
										"opening_hours":  '', // 开放时间
										"registered_user": 0, // 注册用户
										"user_name":  '', // 用户姓名
										"pet_name":  '', // 宠物名称
										"pet_age":  0, // 宠物年龄
										"pet_breed":  '', // 宠物品种
										"containment_time":  '', // 收容时间
										"health_status":  '', // 健康状态
										"pet_status":  '', // 宠物状态
											"containment_information_id": 0, // ID
															},
				disabledObj:{
								"site_number_isDisabled": false,
										"site_name_isDisabled": false,
										"site_type_isDisabled": false,
										"opening_hours_isDisabled": false,
										"registered_user_isDisabled": false,
										"user_name_isDisabled": false,
										"pet_name_isDisabled": false,
					          			"pet_age_isDisabled": false,
										"pet_breed_isDisabled": false,
										"containment_time_isDisabled": false,
										"health_status_isDisabled": false,
										"pet_status_isDisabled": false,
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
										        if (this.form["containment_time"] && JSON.stringify(this.form["containment_time"]).indexOf("-")===-1){
            this.form["containment_time"] = this.$toTime(parseInt(this.form["containment_time"]),"yyyy-MM-dd hh:mm:ss")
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
																																																		if(this.form["containment_time"]=="0000-00-00 00:00:00"){
				  this.form["containment_time"] = null;
				}
				if(parseInt(this.form["containment_time"]) > 9999){
					this.form["containment_time"] = this.$toTime(parseInt(this.form["containment_time"]),"yyyy-MM-dd hh:mm:ss")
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
					
																																																																																																										if (!param.containment_time){
					return "收容时间不能为空";
				}
																																						return null;
			},

			is_view(){
				// var bl = this.user_group == "管理员";
				var bl = false;

				if(!bl){
					bl = this.$check_action('/containment_information/table','add');
					console.log(bl ? "你有表格添加权限视作有添加权限" : "你没有表格添加权限");
				}
				if(!bl){
					bl = this.$check_action('/containment_information/table','set');
					console.log(bl ? "你有表格添加权限视作有修改权限" : "你没有表格修改权限");
				}
				if(!bl){
					bl = this.$check_action('/containment_information/view','add');
					console.log(bl ? "你有视图添加权限视作有添加权限" : "你没有视图添加权限");
				}
				if(!bl){
					bl = this.$check_action('/containment_information/view','set');
					console.log(bl ? "你有视图修改权限视作有修改权限" : "你没有视图修改权限");
				}
				if(!bl){
					bl = this.$check_action('/containment_information/view','get');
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

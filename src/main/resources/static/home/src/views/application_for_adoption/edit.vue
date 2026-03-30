<template>
	<div class="diy_edit page_application_for_adoption" id="application_for_adoption_edit">
		<div class='warp'>
			<div class='container'>
				<div class='row diy_edit_content_box'>
						<div v-if="$check_field('set','pet_number') || $check_field('add','pet_number') || $check_field('get','pet_number')" class="form-item col-12 col-md-6">
						<div class="diy_title">
							<span>
								宠物编号:
							</span>
						</div>
								<!-- 文本 -->
									<div class="diy_field diy_text">
							<input type="text" id="form_pet_number" v-model="form['pet_number']" placeholder="请输入宠物编号" v-if="(form['pet_number'] && $check_field('set','pet_number')) || (!form['pet_number'] && $check_field('add','pet_number'))"  :disabled="disabledObj['pet_number_isDisabled']"/>
							<span v-else-if="$check_field('get','pet_number')">{{ form['pet_number'] }}</span>
						</div>
										</div>
							<div v-if="$check_field('set','pet_name') || $check_field('add','pet_name') || $check_field('get','pet_name')" class="form-item col-12 col-md-6">
						<div class="diy_title">
							<span>
								宠物名称:
							</span>
						</div>
								<!-- 文本 -->
									<div class="diy_field diy_text">
							<input type="text" id="form_pet_name" v-model="form['pet_name']" placeholder="请输入宠物名称" v-if="(form['pet_name'] && $check_field('set','pet_name')) || (!form['pet_name'] && $check_field('add','pet_name'))"  :disabled="disabledObj['pet_name_isDisabled']"/>
							<span v-else-if="$check_field('get','pet_name')">{{ form['pet_name'] }}</span>
						</div>
										</div>
							<div v-if="$check_field('set','pet_age') || $check_field('add','pet_age') || $check_field('get','pet_age')" class="form-item col-12 col-md-6">
						<div class="diy_title">
							<span>
								宠物年龄:
							</span>
						</div>
								<!-- 数字 -->
						<div class="diy_field diy_number">
							<input type="number" id="form_pet_age" v-model.number="form['pet_age']" placeholder="请输入宠物年龄" v-if="(form['pet_age'] && $check_field('set','pet_age')) || (!form['pet_age'] && $check_field('add','pet_age'))" :disabled="disabledObj['pet_age_isDisabled']" />
							<span v-else-if="$check_field('get','pet_age')">{{ form['pet_age'] }}</span>
						</div>
							</div>
							<div v-if="$check_field('set','pet_breed') || $check_field('add','pet_breed') || $check_field('get','pet_breed')" class="form-item col-12 col-md-6">
						<div class="diy_title">
							<span>
								宠物品种:
							</span>
						</div>
								<!-- 文本 -->
									<div class="diy_field diy_text">
							<input type="text" id="form_pet_breed" v-model="form['pet_breed']" placeholder="请输入宠物品种" v-if="(form['pet_breed'] && $check_field('set','pet_breed')) || (!form['pet_breed'] && $check_field('add','pet_breed'))"  :disabled="disabledObj['pet_breed_isDisabled']"/>
							<span v-else-if="$check_field('get','pet_breed')">{{ form['pet_breed'] }}</span>
						</div>
										</div>
							<div v-if="$check_field('set','adoption_status') || $check_field('add','adoption_status') || $check_field('get','adoption_status')" class="form-item col-12 col-md-6">
						<div class="diy_title">
							<span>
								领养状态:
							</span>
						</div>
								<!-- 文本 -->
									<div class="diy_field diy_text">
							<input type="text" id="form_adoption_status" v-model="form['adoption_status']" placeholder="请输入领养状态" v-if="(form['adoption_status'] && $check_field('set','adoption_status')) || (!form['adoption_status'] && $check_field('add','adoption_status'))"  :disabled="disabledObj['adoption_status_isDisabled']"/>
							<span v-else-if="$check_field('get','adoption_status')">{{ form['adoption_status'] }}</span>
						</div>
										</div>
							<div v-if="$check_field('set','health_status') || $check_field('add','health_status') || $check_field('get','health_status')" class="form-item col-12 col-md-6">
						<div class="diy_title">
							<span>
								健康状况:
							</span>
						</div>
								<!-- 文本 -->
									<div class="diy_field diy_text">
							<input type="text" id="form_health_status" v-model="form['health_status']" placeholder="请输入健康状况" v-if="(form['health_status'] && $check_field('set','health_status')) || (!form['health_status'] && $check_field('add','health_status'))"  :disabled="disabledObj['health_status_isDisabled']"/>
							<span v-else-if="$check_field('get','health_status')">{{ form['health_status'] }}</span>
						</div>
										</div>
							<div v-if="$check_field('set','registered_user') || $check_field('add','registered_user') || $check_field('get','registered_user')" class="form-item col-12 col-md-6">
						<div class="diy_title">
							<span>
								注册用户:
							</span>
						</div>
						<div class="diy_field diy_down">
							<select id="form_registered_user" :disabled="disabledObj['registered_user_isDisabled']" v-model="form['registered_user']" v-if="(form['registered_user'] && $check_field('set','registered_user')) || (!form['registered_user'] && $check_field('add','registered_user'))" >
								<option v-for="o in list_user_registered_user" :value="o['user_id']">
									{{o['nickname'] + '-' + o['username']}}
								</option>
							</select>
							<span v-else-if="$check_field('get','registered_user')">{{ get_user_info("registered_user", form['registered_user']) }}</span>
						</div>
					</div>
							<div v-if="$check_field('set','user_name') || $check_field('add','user_name') || $check_field('get','user_name')" class="form-item col-12 col-md-6">
						<div class="diy_title">
							<span>
								用户姓名:
							</span>
						</div>
								<!-- 文本 -->
									<div class="diy_field diy_text">
							<input type="text" id="form_user_name" v-model="form['user_name']" placeholder="请输入用户姓名" v-if="(form['user_name'] && $check_field('set','user_name')) || (!form['user_name'] && $check_field('add','user_name'))"  :disabled="disabledObj['user_name_isDisabled']"/>
							<span v-else-if="$check_field('get','user_name')">{{ form['user_name'] }}</span>
						</div>
										</div>
							<div v-if="$check_field('set','application_time') || $check_field('add','application_time') || $check_field('get','application_time')" class="form-item col-12 col-md-6">
						<div class="diy_title">
							<span>
								申请时间:
							</span>
						</div>
								<!-- 日长 -->
						<div class="diy_field diy_datetime">
							<input type="datetime-local" :disabled="disabledObj['application_time_isDisabled']" id="form_application_time" v-model="form['application_time']" placeholder="请输入申请时间" v-if="(form['application_time'] && $check_field('set','application_time')) || (!form['application_time'] && $check_field('add','application_time'))" />
							<span v-else-if="$check_field('get','application_time')">{{ form['application_time'] }}</span>
						</div>
							</div>
							<div v-if="$check_field('set','reason_for_application') || $check_field('add','reason_for_application') || $check_field('get','reason_for_application')" class="form-item col-12 col-md-6">
						<div class="diy_title">
							<span>
								申请缘由:
							</span>
						</div>
								<!-- 多文本 -->
						<div class="diy_field diy_desc">
							<textarea id="form_reason_for_application" v-model="form['reason_for_application']" v-if="(form['reason_for_application'] && $check_field('set','reason_for_application')) || (!form['reason_for_application'] && $check_field('add','reason_for_application'))" :disabled="disabledObj['reason_for_application_isDisabled']" />
							<span v-else-if="$check_field('get','reason_for_application')">{{ form['reason_for_application'] }}</span>
						</div>
							</div>
	


					<div v-if="$check_examine()" class="form-item col-12 col-md-6">
						<div class="diy_title">
							<span>
								审核状态:
							</span>
						</div>
						<div class="diy_field diy_select" v-if="$check_action('/application_for_adoption/edit','examine')">
							<!--<span> {{ form['examine_state'] }} </span>-->
							<select v-model="form['examine_state']">
								<option value="未审核">
									未审核
								</option>
								<option value="已通过">
									已通过
								</option>
								<option value="未通过">
									未通过
								</option>
							</select>
						</div>
						<div class="diy_field diy_text" v-else>
							<span>
								{{ form['examine_state'] }}
							</span>
						</div>
					</div>
					<div v-if="$check_examine()" class="form-item col-12 col-md-6">
						<div class="diy_title">
							<span>
								审核回复:
							</span>
						</div>
						<div class="diy_field diy_desc" v-if="$check_action('/application_for_adoption/edit','examine')">
							<textarea v-model="form['examine_reply']"></textarea>
						</div>
						<div class="diy_field diy_text" v-else>
							<span>
								{{ form['examine_reply'] }}
							</span>
						</div>
					</div>


				</div>
				<div class="diy_edit_submit_box row">
					<div class="col-12">
						<div class="btn_box">
							<button class="btn_submit" @click="submit()">提交</button>
						</div>
					</div>
				</div>
			</div>
		</div>
	</div>
</template>

<script>
	import mixin from "@/mixins/page.js";
	export default {
		mixins: [mixin],
		components: {},
		data() {
			return {
				url_get_obj: "~/api/application_for_adoption/get_obj?",
				url_add: "~/api/application_for_adoption/add?",
				url_set: "~/api/application_for_adoption/set?",

				// 登录权限
				oauth: {
					"signIn": true,
					"user_group": []
				},

				// 查询条件
				query: {
						"pet_number": "",
							"pet_name": "",
							"pet_age": 0,
							"pet_breed": "",
							"adoption_status": "",
							"health_status": "",
							"registered_user": 0,
							"user_name": "",
							"application_time": "",
							"reason_for_application": "",
						"application_for_adoption_id": 0,
				},

				obj: {
						"pet_number":  '', // 宠物编号
							"pet_name":  '', // 宠物名称
							"pet_age":  0, // 宠物年龄
							"pet_breed":  '', // 宠物品种
							"adoption_status":  '', // 领养状态
							"health_status":  '', // 健康状况
							"registered_user": 0, // 注册用户
							"user_name":  '', // 用户姓名
							"application_time": new Date().getTime(),
							"reason_for_application":  '', // 申请缘由
						"examine_state": "未审核",
					"examine_reply": "",
					"application_for_adoption_id": 0,
				},

				// 表单字段
				form: {
						"pet_number":  '', // 宠物编号
							"pet_name":  '', // 宠物名称
							"pet_age":  0, // 宠物年龄
							"pet_breed":  '', // 宠物品种
							"adoption_status":  '', // 领养状态
							"health_status":  '', // 健康状况
							"registered_user": 0, // 注册用户
							"user_name":  '', // 用户姓名
							"application_time": new Date().getTime(),
							"reason_for_application":  '', // 申请缘由
						"examine_state": "未审核",
					"examine_reply": "",
					"application_for_adoption_id": 0,
				},
				disabledObj:{
						"pet_number_isDisabled": false,
							"pet_name_isDisabled": false,
									"pet_breed_isDisabled": false,
							"adoption_status_isDisabled": false,
							"health_status_isDisabled": false,
							"registered_user_isDisabled": false,
							"user_name_isDisabled": false,
							"application_time_isDisabled": false,
							"reason_for_application_isDisabled": false,
					},

																								// 用户列表
				list_user_registered_user: [],
											
				// ID字段
				field: "application_for_adoption_id",

			}
		},
		methods: {
																																																																																						formatDateValue(value) {
		  const date = new Date(value);
		  return `${date.getFullYear()}-${(date.getMonth() + 1).toString().padStart(2, '0')}-${date.getDate().toString().padStart(2, '0')}`;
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
										        return null;
      },
			
				
				
				
				
				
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
					async get_user_session_registered_user(){
				var _this = this;
				var json = await this.$get("~/api/user_group/get_obj?name=注册用户");
				if(json.result && json.result.obj){
					var source_table = json.result.obj.source_table;
					var user_id = _this.$store.state.user.user_id;
					if (user_id){
						var url = "~/api/"+source_table+"/get_obj?"
						this.$get(url, {"user_id":_this.$store.state.user.user_id}, function(res) {
							if (res.result && res.result.obj) {
								var arr = []
								for (let key in res.result.obj) {
									arr.push(key)
								}
								var arrForm = []
								for (let key in _this.form) {
									arrForm.push(key)
								}
								_this.form["registered_user"] = user_id
								_this.disabledObj['registered_user' + '_isDisabled'] = true
								for (var i=0;i<arr.length;i++){
                  if (arr[i]!=='examine_state' && arr[i]!=='examine_reply') {
                    for (var j = 0; j < arrForm.length; j++) {
                      if (arr[i] === arrForm[j]) {
                        if (arr[i] !== "registered_user") {
                          _this.form[arrForm[j]] = res.result.obj[arr[i]]
                          _this.disabledObj[arrForm[j] + '_isDisabled'] = true
                          break;
                        }
                      }
                    }
                  }
								}
							}
						});
					}
				}
				else if(json.error){
					console.error(json.error);
				}
			},
	
				
				
				
		  		get_user_info(name,id){
				var obj = null;
              				  if (name == 'registered_user'){
					  obj = this.list_user_registered_user.getObj({"user_id":id});
				  }
        				var ret = "";
				if(obj){
				  ret = obj.nickname+"-"+obj.username;
				}
				return ret;
			},
			/**
			 * 修改文件
			 * @param { Object } files 上传文件对象
			 * @param { String } str 表单的属性名
			 */
			change_file(files, str) {
				var form = new FormData();
				form.append("file", files[0]);
				this.$post("~/api/application_for_adoption/upload?", form, (res) => {
					if (res.result) {
						this.form[str] = res.result.url;
					} else if (res.error) {
						this.$toast(res.error.message);
					}
				});
			},
			
			/**
			 * 修改文件
			 * @param { Object } files 上传文件对象
			 * @param { String } str 表单的属性名
			 */
			change_file_multiple(files, str) {
				let _this = this;
				var form = new FormData();
				for (var i = 0; i < files.length; i++) {
					form.set("file", files[i]);
					_this.$post("~/api/application_for_adoption/upload?", form, (res) => {
						if (res.result) {
							if (_this.form[str].length > 0) {
								_this.form[str].push(res.result.url);
							} else {
								_this.form[str] = [res.result.url];
							}
						} else if (res.error) {
							_this.$toast(res.error.message);
						}
					});
				}
			},

			/**
			 * 获取对象后获取缓存表单
			 * @param {Object} json
			 * @param {Object} func
			 */
			get_obj_before(param){
				var form = $.db.get("form");
				// if (form) {
        //   delete(form.examine_state)
        //   delete(form.examine_reply)
        //   this.obj = $.push(this.obj ,form);
				// 	this.form = $.push(this.form ,form);
				// }
				// var arr = []
				// for (let key in form) {
				// 	arr.push(key)
				// }
				// for (var i=0;i<arr.length;i++){
				// 	this.disabledObj[arr[i] + '_isDisabled'] = true
				// }
        if (form) {
          var arr = []
          for (let key in form) {
            arr.push(key)
          }
          var arrForm = []
          for (let key in this.form) {
            arrForm.push(key)
          }
          for (var i=0;i<arr.length;i++){
            if (arr[i]!=='examine_state' && arr[i]!=='examine_reply') {
              for (var j = 0; j < arrForm.length; j++) {
                if (arrForm[j] === arr[i]) {
                  this.form[arrForm[j]] = form[arr[i]]
                  this.obj[arrForm[j]] = form[arr[i]]
                  this.disabledObj[arrForm[j] + '_isDisabled'] = true
                  break;
                }
              }
			  if(arr[i] === "source_table"){
			  	this.form['source_table'] = form[arr[i]]
			  }
			  if(arr[i] === "source_id"){
			  	this.form['source_id'] = form[arr[i]]
			  }
			  if(arr[i] === "source_user_id"){
			  	this.form['source_user_id'] = form[arr[i]]
			  }
            }
          }
        }
																									        if (this.form["application_time"] && JSON.stringify(this.form["application_time"]).indexOf("-")===-1) {
          this.form["application_time"] = this.$toTime(parseInt(this.form["application_time"]), "yyyy-MM-ddThh:mm")
        }
						
        $.db.del("form");
				return param;
			},

			/**
			 * 获取对象后获取缓存表单
			 * @param {Object} json
			 * @param {Object} func
			 */
			get_obj_after(json ,func){
				// var form = $.db.get("form");
				// var obj = Object.assign({} ,form ,this.obj);
				// if (obj) {
        //   delete(obj.examine_state)
        //   delete(obj.examine_reply)
				// 	this.obj = $.push(this.obj ,obj);
				// }
				// if (form) {
        //   delete(form.examine_state)
        //   delete(form.examine_reply)
				// 	this.form = $.push(this.form ,form);
				// }

				if(func){
					func(json);
				}
			},

		},
		created() {
																							this.get_user_session_registered_user();
					this.get_list_user_registered_user();
												},
	}
</script>

<style>
	.diy_compute{
		line-height: 40px;
	}
	.diy_field.diy_img_multiple{
		margin: 0;
	}
	.diy_field.diy_img_multiple div{
		float: left;
		position: relative;
		margin: 0 10px 10px 0;
	}
	.diy_field.diy_img_multiple img{
		height: 100px;
		width: auto;
	}
	.diy_field.diy_img_multiple span{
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

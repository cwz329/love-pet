<template>
	<el-form ref="form" :rules="rules" :model="form" status-icon label-width="80px">
			<el-col :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
			<el-form-item label="产品编号" prop="product_number">
						<el-input id="product_number" v-model="form['product_number']" placeholder="请输入产品编号"
					v-if="(form['pet_store_id'] && $check_field('set','product_number') ) || $check_field('add','product_number')"></el-input>
				<div v-else-if="$check_field('get','product_number')">{{form['product_number']}}</div>
					</el-form-item>
		</el-col>
				<el-col :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
			<el-form-item label="产品规格" prop="product_specifications">
						<el-input id="product_specifications" v-model="form['product_specifications']" placeholder="请输入产品规格"
					v-if="(form['pet_store_id'] && $check_field('set','product_specifications') ) || $check_field('add','product_specifications')"></el-input>
				<div v-else-if="$check_field('get','product_specifications')">{{form['product_specifications']}}</div>
					</el-form-item>
		</el-col>
				<el-col :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
			<el-form-item label="备注信息" prop="remarks_information">
						<el-input type="textarea" id="remarks_information" v-model="form['remarks_information']" placeholder="请输入备注信息"
					v-if="(form['pet_store_id'] && $check_field('set','remarks_information') ) || $check_field('add','remarks_information')"></el-input>
				<div v-else-if="$check_field('get','remarks_information')">{{form['remarks_information']}}</div>
					</el-form-item>
		</el-col>
	
		<el-col :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
			<el-form-item label="点击数" prop="hits">
				<el-input-number id="hits" v-model="form['hits']"
					v-if="$check_field('set','hits')"></el-input-number>
				<div v-else-if="$check_field('get','hits')">{{form["hits"]}}</div>
			</el-form-item>
		</el-col>


		<el-col :xs="24" :sm="24" :lg="24" style="text-align: center;" class="el_form_btn_warp">
			<el-button type="primary" @click="submit()">提交</el-button>
			<el-button @click="cancel()">取消</el-button>
		</el-col>

	</el-form>
</template>

<script>
	import mixin from "../../mixins/component.js";

	export default {
		mixins: [mixin],
		props:{
			query: {
				type: Object,
				default: function(){
					return {
						"pet_store_id": 0
					}
				}
			},
			form_goods:{
				type: Object,
				default: function(){
					return {}
				}
			},
			func_check:{
				type: Function,
				default: function(fun){
					console.log("调试输出",fun);
				}
			},
			func_submit:{
				type: Function,
				default: function(fun){
					console.log("调试输出",fun);
				}
			}
		},
		data() {
			return {
				field: "pet_store_id",
				url_add: "~/api/pet_store/add?",
				url_set: "~/api/pet_store/set?",
				url_get_obj: "~/api/pet_store/get_obj?",
				url_upload: "~/api/pet_store/upload?",

				form: {
						"product_number": this.$get_stamp(),
							"product_specifications":  '',
							"remarks_information":  '',
						"hits": 0,
				},

			
				rules: {
					"product_number": [     {required: true,message: '产品编号不能为空'},  ],
					"product_specifications": [     {required: true,message: '产品规格不能为空'},  ],
					"remarks_information": [     {required: true,message: '备注信息不能为空'},  ],
				}

			}
		},
		methods: {


	
	
		
	
		
	
	
			submit(){
				this.func_check(()=>{
					this.$refs["form"].validate((valid)} => {
						if (valid) {
							this.submit();
						} else {
							console.error('error 提交失败!!');
						}
					});
				})
			},

			submit_after(){
				var source_id = this.form_goods.source_id;
				if(source_id){
					this.func_submit();
				}else{
					this.$get('~/api/pet_store/get_obj?',this.form,(res)=>{
						if(res.result && res.result.obj){
							this.form_goods.source_id = res.result.obj["pet_store_id"];
							this.func_submit();
						}else{
							console.error(res.error);
						}

					})
				}
			}
		},
		created() {
					}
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
</style>

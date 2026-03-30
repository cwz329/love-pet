<template>
	<div class="diy_details_box diy_div_rescue_site">
		<div class="warp diy_warp">
			<div class="container">
					<div class="details_title">详情</div>
				<div class="row row_det">
						<div v-if="this.$store.state.user.user_id" class="btns_add col-12 col-sm-6">
							<div v-if="$check_action('/rescue_site/details','set')">
								<!-- 点赞按钮 -->
								<div
										v-if="state_praise"
										class="praise_btn praise_change"
										@click="change_praise()"
								>
									<b-icon icon="hand-thumbs-up-fill" class="icon icon_change"></b-icon
									><span class="word_change">点赞</span>
								</div>
								<div v-else class="praise_btn" @click="change_praise()">
									<b-icon icon="hand-thumbs-up" class="icon"></b-icon>
									<span>点赞</span>
								</div>
							</div>
							<div v-if="$check_action('/rescue_site/details','set')">
								<!-- 收藏按钮 -->
								<div v-if="state_collect"
									 class="collect_btn collect_change"
									 @click="change_collect()"
								>
									<b-icon icon="heart-fill" class="icon icon_change"></b-icon>
									<span class="word_change">收藏</span>
								</div>
								<div v-else class="collect_btn" @click="change_collect()">
									<b-icon icon="heart" class="icon"></b-icon>
									<span>收藏</span>
								</div>
							</div>
						</div>
						<div class="row_top_wrap">
						<!-- 图片 -->
							<div class="row_1" v-if="imgList.length">
									<div class="diy_img" v-for="(item,index) in imgList" :key="item+index">
									<img :src="$fullUrl(obj[item.name])" />
								</div>
							
							</div>
							<!-- 内容 -->
							<div class="row_2" :class="{flex_row2: !imgList.length}">
							<div class="row_cont" :class="{flex_row2_item: !imgList.length}" v-for="(item,index) in itemList" :key="item+index" v-show="$check_field('get',item.name)">
								<div class="view">
								<div class="diy_title">
									<span>{{item.title}}:</span>
								</div>

								<div class="diy_field diy_uid" :class="{flex_row2_item_text:imgList.length}" v-if="item.type == 'UID'">
									<span>
										{{ get_user_info(item.name,obj[item.name]) }}
									</span>
								</div>
								<div class="diy_field diy_video" :class="{flex_row2_item_text:imgList.length}" v-else-if="item.type == '视频'">
									<router-link :to="'/media/video?filename=' + $fullUrl(obj[item.name])" v-if="obj[item.name]" >
										<span>
											查看视频
										</span>
									</router-link>
								</div>
								<div class="diy_field diy_music" :class="{flex_row2_item_text:imgList.length}" v-else-if="item.type == '音频'">
									<audio v-if="obj[item.name]" style="text-align: left" :src="$fullUrl(obj[item.name])" controls></audio>
								</div>
								<div class="diy_field diy_music" :class="{flex_row2_item_text:imgList.length}" v-else-if="item.type == '文件'">
									<a :href="$fullUrl(obj[item.name])" target="_blank" style="color: rgb(64, 158, 255);">点击下载</a>
								</div>
								<div class="diy_field diy_date" :class="{flex_row2_item_text:imgList.length}" v-else-if="item.type == '日期' || item.type == '日后'">
									<span>
										{{ $toTime(obj[item.name] ,"yyyy-MM-dd") }}
									</span>
								</div>
								<div class="diy_field diy_time" :class="{flex_row2_item_text:imgList.length}" v-else-if="item.type == '时间'">
									<span>
										{{ $toTime(obj[item.name] ,"hh:mm:ss") }}
									</span>
								</div>
								<div class="diy_field diy_datetime" :class="{flex_row2_item_text:imgList.length}" v-else-if="item.type == '日长'">
									<span>
										{{ $toTime(obj[item.name] ,"yyyy-MM-dd hh:mm:ss") }}
									</span>
								</div>
								<div class="diy_field diy_phone" :class="{flex_row2_item_text:imgList.length}"  v-else-if="item.type == '电话' || item.type == '手机'">
									<span>
										{{ obj[item.name] }}
									</span>
								</div>
								<div class="diy_field diy_number" :class="{flex_row2_item_text:imgList.length}" v-else-if="item.type == '数字'">
									<span>
										{{ obj[item.name] }}
									</span>
								</div>
								<div class="diy_field diy_url" :class="{flex_row2_item_text:imgList.length}" v-else-if="item.type == '网址'">
									<div>
										<a :href="obj[item.name]" target="_blank" style="color: rgb(64, 158, 255);">{{ obj[item.name] }}</a>
									</div>
								</div>
								<div class="diy_field diy_multiple_img" :class="{flex_row2_item_text:imgList.length}" v-else-if="item.type == '图集'">
									<div>
										<el-image class="diy_multiple_img_item"
											:src="img" v-for="img in obj[item.name]" :preview-src-list="obj[item.name]">
											<div slot="error" class="image-slot">
												<img src="../../../public/img/error.png" style="width: 90px; height: 90px" />
											</div>
										</el-image>
									</div>
								</div>
								<div class="diy_field diy_desc" :class="{flex_row2_item_text:imgList.length}" v-else-if="item.type == '多文本'">
									<div>
										{{ obj[item.name] }}
									</div>
								</div>
								<!-- <div class="diy_field diy_html"  v-else-if="item.type == '编辑'" v-html="obj[item.name]" >

								</div> -->
								<div class="diy_field diy_text" :class="{flex_row2_item_text:imgList.length}" v-else>
									<span>
										{{ obj[item.name] }}
									</span>
								</div>
							
							</div>
						</div>
															<div class="view praise_wrap">
									<span class="diy_title">点赞数：</span>	<span class="diy_field diy_text">
									{{ praiseLen }}
									</span>
								</div>
																												<div class="view praise_wrap score_wrap" v-if="$check_option('/rescue_site/details','can_show_score') || $check_option('/rescue_site/details','can_score')">
							  <span class="diy_title" v-if="$check_option('/rescue_site/details','can_show_score')">评分：</span>
							  <div class="diy_field diy_text rating-item">
							    <el-popover placement="top" title="我的评分" width="200" trigger="hover">
							      <div class="rating-item" v-if="$check_option('/rescue_site/details','can_score')">
							        <el-rate 
							          v-model="own_score_num" 
							          allow-half
							          :colors="['red','red','red']"
							          @change="setRating"
							          :disabled="scoreReadOnly"
							        />
							        <span v-if="own_score_num > 0" style="margin-left: 10px; color: red;">已评分</span>
							        <span v-else style="margin-left: 10px;">未评分</span>
							      </div>
								  <div class="rating-item" v-else>
								  	<span>您不能提交评分</span>
								  </div>
							      <div slot="reference" class="rating" v-if="$check_option('/rescue_site/details','can_show_score')">
							        <el-rate 
							          v-model="score_num" 
							          allow-half disabled void-color="red" 
							          :colors="['red','red','red']"
							        /> 
							        <span style="margin-left: 10px; color:red">{{score_num || 0}}分</span>
							      </div>
							    </el-popover>
							  </div>
							</div>
													</div>
					</div>

			<div class="details_btn_wrap">
																											<button class="btn btn-primary details_btn" v-if="$check_action('/containment_information/edit','add') && !containment_information_limit" @click="to_form('/containment_information/edit')" ><span> 收容宠物</span> </button>
																										</div>
						<!-- 富文本 -->
			<div class="rich_text" v-for="(item,index) in richList" :key="item+index" v-show="$check_field('get',item.name)">
						<div class="view">
						<div class="diy_title">
							<span v-text="item.title"></span>
						</div>
							<div class="diy_html" v-html="obj[item.name]" >

						</div>
						</div>
			</div>

				</div>
			</div>
		</div>
	</div>
</template>

<script>
	import mixin from "@/mixins/component.js";
	import mixinPage from "@/mixins/page.js";

	export default {
		mixins: [mixin,mixinPage],
		components: {

		},
		props: {
			obj: {
				type: Object,
				default: function() {
					return {};
				},
			}
		},
		data() {
			return {
				praiseLen: this.obj["praise_len"],
				hitsLen: this.obj["hits"],
				score_num: 0,
				imgList: [
						{
							title: "站点图片",
							name: "site_picture",
							type: "图片"
						},
				],
				itemList: [
						{
							title: "站点编号",
							name: "site_number",
							type: "文本"
						},
						{
							title: "站点名称",
							name: "site_name",
							type: "文本"
						},
						{
							title: "站点类型",
							name: "site_type",
							type: "下拉"
						},
						{
							title: "开放时间",
							name: "opening_hours",
							type: "文本"
						},
						{
							title: "站点负责人",
							name: "site_owner",
							type: "文本"
						},
						{
							title: "站点电话",
							name: "site_phone",
							type: "电话"
						},
						{
							title: "历史救助数",
							name: "number_of_historical_salvation",
							type: "数字"
						},
				],
				richList: [
						{
							title: "站点物资",
							name: "site_materials",
							type: "多文本"
						},
						{
							title: "详细地址",
							name: "detailed_address",
							type: "多文本"
						},
				],
														state_praise:false,
				state_collect:false,
							containment_information_limit: false,
						};
		},
		methods: {
													get_user_info(name,id){
				var obj = null;
														var ret = "";
				if(obj){
					ret = obj.nickname+"-"+obj.username;
					// if(obj.nickname){
					// 	ret = obj.nickname;
					// }
					// else{
					// 	ret = obj.username;
					// }
				}
				return ret;
			},
				/**
			 * 改变点赞数
			 */
			change_praise(obj) {
				var user_id = this.user.user_id;

				var query = {
					source_table: "rescue_site",
					source_field: "rescue_site_id",
					source_id: this.obj["rescue_site_id"],
					user_id
				};

				var _this = this;

				// 点赞状态
				if (this.state_praise) {
					this.state_praise = false;
					this.$get('~/api/praise/del?', query, (res) => {
						if(res.result){
              _this.praiseLen = parseInt(_this.praiseLen)-1;
              var praise_len = _this.praiseLen;
							this.$post('~/api/rescue_site/set?rescue_site_id=' + _this.obj["rescue_site_id"], {
								praise_len
							}, (res) => {
								if(res.result){
									console.log("添加点赞数状态：" ,res.result);
								}
								else if(res.error){
									console.error(res.error);
								}
							});
							// this.$toast("取消点赞");
							this.$message.success("取消点赞")
						}
						else if (res.error){
							this.$toast(res.error.message);
							console.error(res.error);
						}
					});
				} else {
					this.state_praise = true;
					this.$post('~/api/praise/add?', query, (res) => {
						if (res.result) {
              _this.praiseLen = parseInt(_this.praiseLen)+1;
              var praise_len = _this.praiseLen;
							this.$post('~/api/rescue_site/set?rescue_site_id=' + _this.obj["rescue_site_id"], {
								praise_len
							}, (res) => {
								if(res.result){
									console.log("添加点赞数状态：" ,res.result);
								}
								else if(res.error){
									console.error(res.error);
								}
							});
							// this.$toast("点赞成功");
							this.$message.success("点赞成功")
						}
						else if (res.error) {
							this.$toast(res.error.message);
							console.error(res.error);
						}
					});
				};
			},
      /**
       * 获取点赞
       */
      get_praise() {
        var user_id = this.$store.state.user.user_id;
        this.$get("~/api/praise/count?", {
          source_table: "rescue_site",
          source_field: "rescue_site_id",
          source_id: this.obj.rescue_site_id,
          user_id
        }, (res) => {
          if (res.result || res.result === 0) {
            console.log("sadsfasf"+JSON.stringify(res))
            this.state_praise = res.result ? true : false;
            console.log("点赞状态：" ,this.state_praise);
          }
          else if (res.error){
            this.$toast(res.error.message);
            console.error(res.error);
          }
        })
      },

				/**
			 * 改变收藏状态
			 */
			change_collect() {
				var user_id = this.user.user_id;

				var query = {
					source_table: "rescue_site",
					source_field: "rescue_site_id",
					source_id: this.obj["rescue_site_id"],
					user_id
				};

				// 收藏状态
				if (this.state_collect) {
					this.state_collect = false;
					this.$get('~/api/collect/del?', query, (res) => {
						if(res.result){
							// this.$toast("取消收藏");
							this.$message.success("取消收藏")
						}
						else if (res.error){
							this.$toast(res.error.message);
							console.error(res.error);
						}
					});
				} else {
					this.state_collect = true;
													query.title = this.obj.site_name
																																							query.img = this.obj.site_picture
																		this.$post('~/api/collect/add?', query, (res) => {
						if (res.result) {
							// this.$toast("收藏成功");
							this.$message.success("收藏成功")
						}
						else if (res.error) {
							this.$toast(res.error.message);
							console.error(res.error);
						}
					});
				};
			},
      check_collect() {
        var user_id = this.$store.state.user.user_id;
        var rescue_site_id = this.obj.rescue_site_id;
        this.$get('~/api/collect/count?', {
          user_id,
          source_table: "rescue_site",
          source_field: "rescue_site_id",
          source_id: rescue_site_id
        }, (res) => {
          this.state_collect = res.result
        });
      },
	  // 提交评分
	  setRating(num) {
	    const user_id = this.$store.state.user.user_id;
	    const rescue_site_id = this.obj.rescue_site_id;
	    const params = {
	      source_table: "rescue_site",
	      source_field: "rescue_site_id",
	  	  score_num: num,
	      source_id: rescue_site_id,
	  	  user_id
	    }
	    this.$post("~/api/score/add?", params, res => {
	      this.scoreReadOnly = true;
	      this.$toast("评分成功");
	      this.getScore();
	    });
	  },
	  // 查询平均评分
	  async getScore() {
	    const url = `~/api/score/avg`;
	    const params = {
	      field:'score_num',
	      source_table: "rescue_site",
	      source_field: 'rescue_site_id',
	      source_id: this.obj.rescue_site_id,
	    };
	    const res = await this.$get(url, params);
	      const num = res.result || 0.0
	    this.score_num = Number(num.toFixed(2)) ;
	  },
	  // 查询个人评分
	  async getOwnScore() {
	    const url = "~/api/score/get_obj";
	    const user_id = this.$store.state.user.user_id;
	    const params = {
	      source_table: "rescue_site",
	  	    source_field: 'rescue_site_id',
	      source_id: this.obj.rescue_site_id,
	      user_id: user_id,
	    };
	    const res = await this.$get(url, params);
	    this.own_score_num = res.result.obj?.score_num || 0;
	    if(this.own_score_num > 0) {
	      this.scoreReadOnly = true;
	    } else {
	      this.scoreReadOnly = false;
	    }
	  },
			  get_containment_information_limit(){
	  	let param = {
	  		source_table: "rescue_site",
	  		source_id: this.obj.rescue_site_id,
	  		source_user_id: this.user.user_id
	  	};
	  	if(this.obj.containment_information_limit_times > 0){
	  		this.$get("~/api/containment_information/count?",param,(result)=>{
	  			if(result){
	  				if(result.result >= this.obj.containment_information_limit_times){
	  					this.containment_information_limit = true;
	  				}else{
	  					this.containment_information_limit = false;
	  				}
	  			}
	  		})
	  	}else{
	  		this.containment_information_limit = false;
	  	}
		this.obj.source_table = param.source_table;
		this.obj.source_id = param.source_id;
		this.obj.source_user_id = param.source_user_id;
	  },
			  },
		created() {
										      setTimeout(() => {
        this.get_praise();
        this.check_collect();
				this.get_containment_information_limit();
		      }, 1000);
		},
		watch:{
			obj:{
				deep: true,
				handler(newVal){
					this.praiseLen = this.obj["praise_len"]
					this.hitsLen = this.obj["hits"]
										this.getScore();
					this.getOwnScore();
																			}
			},
		},
	};
</script>

<style>
.collect_btn,
.praise_btn {
	margin-right: 0.5rem;
	display: flex;
	white-space: nowrap;
	padding: 0.125rem 0.5rem;
	border-radius: 0.25rem;
	color: var(--color_base);
	border: 1px solid var(--color_default);
	cursor: pointer;
}

.icon_change {
	color: var(--color_base);
}

.collect_btn:hover {
	border: 1px solid var(--color_base);
	color: var(color_base);
}

.praise_btn:hover {
	border: 1px solid var(color_base);
	color: var(--color_base);
}
.icon {
	font-size: 15px;
	margin: 3px;
}
.word_change {
	color: var(--color_base);
	font-weight: bold;
}
#app .diy_details_box .warp .container .row .btns_add{
	margin-left: 20px;
}
.btns_add {
	display: flex;
	justify-content: flex-start;
	align-items: center;
	flex-wrap: wrap;
	margin: 0 0.625rem 0.625rem 0;
	font-size: 0.875rem;
	-webkit-tap-highlight-color: rgba(0, 0, 0, 0);
	color: rgba(0, 0, 0, 0.3);
}
.btns_add > * {
	display: flex;
	align-items: center;
	height: 2rem;
}
.diy_multiple_img{
	width: 100%;
}
.diy_multiple_img_item{
	float: left;
	margin: 0 10px 10px 0;
}
.diy_multiple_img_item img{
	height: 100px;
	width: auto;
}
</style>

<template>
  <el-main class="bg table_wrap">
    <el-form label-position="right" :model="query" class="form p_4" label-width="120">
      <el-row class="rows row1">

          
                                                                                              <el-col :xs="24" :sm="24" :lg="8" class="el_form_search_wrap">
                      <el-form-item label="站点名称">
                                                      <el-input v-model="query.site_name"></el-input>
                                                </el-form-item>
                    </el-col>
                                                                      <el-col :xs="24" :sm="24" :lg="8" class="el_form_search_wrap">
                      <el-form-item label="站点类型">
                                                      <el-select v-model="query.site_type">
                                                                  <el-option v-for="o in list_site_type" :key="o" :label="o"
                                             :value="o">
                                  </el-option>
                                                            </el-select>
                                                </el-form-item>
                    </el-col>
                                                                                                                                                                                                                                                                                                </el-row>
      <el-row class="rows row2">
      	<el-col :xs="24" :sm="24" :lg="24" class="search_btn_wrap search_btns">
         <el-col :xs="24" :sm="10" :lg="8" class="search_btn_1 search_btn_wrap_1 btns">
                              <el-button type="primary" @click="search()" class="search_btn_find">查询</el-button>
                <el-button @click="reset()" style="margin-right: 74px;" class="search_btn_reset">重置</el-button>
                                                      <el-button v-if="$check_action('/rescue_site/table','add') || $check_action('/rescue_site/view','add')" @click="$router.push('./view?')" class="add">添加</el-button>
            <el-button v-if="$check_action('/rescue_site/table','del') || $check_action('/rescue_site/view','del')" class="search_btn_del" type="danger" @click="delInfo()">删除</el-button>
                        </el-col>
       
        </el-col>
      </el-row>
    </el-form>
		<el-table :data="scoreList" @selection-change="selectionChange" @sort-change="$sortChange" style="width: 100%" id="dataTable"
	>
	                <el-table-column fixed type="selection" tooltip-effect="dark" width="55">
            </el-table-column>
                                                  <el-table-column prop="site_number" @sort-change="$sortChange" label="站点编号"                                v-if="$check_field('get','site_number')" min-width="200">
                                </el-table-column>
                                              <el-table-column prop="site_name" @sort-change="$sortChange" label="站点名称"                                v-if="$check_field('get','site_name')" min-width="200">
                                </el-table-column>
                                              <el-table-column prop="site_type" @sort-change="$sortChange" label="站点类型"                                v-if="$check_field('get','site_type')" min-width="200">
                                </el-table-column>
                                              <el-table-column prop="opening_hours" @sort-change="$sortChange" label="开放时间"                                v-if="$check_field('get','opening_hours')" min-width="200">
                                </el-table-column>
                                              <el-table-column prop="site_owner" @sort-change="$sortChange" label="站点负责人"                                v-if="$check_field('get','site_owner')" min-width="200">
                                </el-table-column>
                                              <el-table-column prop="site_phone" @sort-change="$sortChange" label="站点电话"                                v-if="$check_field('get','site_phone')" min-width="200">
                                </el-table-column>
                                              <el-table-column prop="number_of_historical_salvation" @sort-change="$sortChange" label="历史救助数"                                v-if="$check_field('get','number_of_historical_salvation')" min-width="200">
                                </el-table-column>
                                              <el-table-column prop="site_picture" @sort-change="$sortChange" label="站点图片"                                v-if="$check_field('get','site_picture')" min-width="200">
                                      <template slot-scope="scope">
                      <el-image style="width: 100px; height: 100px" :src="$fullUrl(scope.row['site_picture'])"
                                :preview-src-list="[$fullUrl(scope.row['site_picture'])]">
                        <div slot="error" class="image-slot">
                          <img src="../../../public/img/error.png" style="width: 90px; height: 90px" />
                        </div>
                      </el-image>
                    </template>
				                </el-table-column>
                                              <el-table-column prop="site_materials" @sort-change="$sortChange" label="站点物资"                                v-if="$check_field('get','site_materials')" min-width="200">
                                </el-table-column>
                                              <el-table-column prop="detailed_address" @sort-change="$sortChange" label="详细地址"                                v-if="$check_field('get','detailed_address')" min-width="200">
                                </el-table-column>
                    				<el-table-column v-if="$check_option('/rescue_site/view','can_show_score')" prop="score" @sort-change="$sortChange" label="评分" min-width="80"></el-table-column>
				        
        
                
      <el-table-column sortable prop="create_time" label="创建时间" min-width="200">
        <template slot-scope="scope">
          {{ $toTime(scope.row["create_time"],"yyyy-MM-dd hh:mm:ss") }}
        </template>
      </el-table-column>

      <el-table-column sortable prop="update_time" label="更新时间" min-width="200">
        <template slot-scope="scope">
          {{ $toTime(scope.row["update_time"],"yyyy-MM-dd hh:mm:ss") }}
        </template>
      </el-table-column>

        
        
        
        
        

                <el-table-column fixed="right" label="操作" min-width="120" v-if="$check_action('/rescue_site/table','set') || $check_action('/rescue_site/view','set') || $check_action('/rescue_site/view','get')
					 ">
        

      <template slot-scope="scope">
        <router-link class="el-button el-button--small is-plain el-button--success" style="margin: 5px !important;"
                     v-if="$check_action('/rescue_site/table','set') || $check_action('/rescue_site/view','set') || $check_action('/rescue_site/view','get')"
                                 :to="'./view?' + field + '=' + scope.row[field]"
                                 size="small">
          <span>详情</span>
        </router-link>
                                                            <router-link v-if="$check_comment('/rescue_site/table')" class="el-button el-button--small is-plain el-button--primary"
                             :to="'../comment/table?size=10&page=1&source_table=rescue_site&source_field=' + field + '&source_id=' + scope.row[field]" size="small">
                  查看评论
                </router-link>
                                  		  		        </template>
    </el-table-column>

    </el-table>

    <!-- 分页器 -->
    <div class="mt text_center">
      <el-pagination @size-change="handleSizeChange" @current-change="handleCurrentChange"
                     :current-page="query.page" :page-sizes="[7, 10, 30, 100]" :page-size="query.size"
                     layout="total, sizes, prev, pager, next, jumper" :total="count">
      </el-pagination>
    </div>
    <!-- /分页器 -->
                                                                                                                                                                                  
    <div class="modal_wrap" v-if="showModal">
      <div class="modal_box">
        <!-- <div class="modal_box_close" @click="closeModal">X</div> -->
        <p class="modal_box_title">重要提醒</p>
        <p class="modal_box_text">当前有数据达到预警值！</p>
        <p class="modal_box_text">{{ message }}</p>
        <div class="btn_box">
          <span @click="closeModal">取消</span>
          <span @click="closeModal">确定</span>
        </div>
      </div>
    </div>


  </el-main>
</template>
<script>
  import mixin from "@/mixins/page.js";
  
  export default {
    mixins: [mixin],
    data() {
      return {
        // 弹框
        showModal: false,
        // 获取数据地址
        url_get_list: "~/api/rescue_site/get_list?like=0",
        url_del: "~/api/rescue_site/del?",

        // 字段ID
        field: "rescue_site_id",
        // 查询
        query: {
          "size": 7,
          "page": 1,
                                                                                                  "site_name": "",
                                                                                                          "site_type": "",
                                                                                                                                                                                                                                                                                              "login_time": "",
          "create_time": "",
          "orderby": `create_time desc`
        },

                  // 数据
        list: [],
                                                                                                                                                                                                                                                                                                                                                                                                            // 站点类型列表
                list_site_type: ['医疗站','临时救助','喂养点'],
                                                                                                                                                                                                                                                                                                                		  		  scoreList: [], // 评分数据
		  		  message: '',
      }
    },
    methods: {
      // 关闭弹框
      closeModal(){
        this.showModal = false;
      },
        		  /**
		   * @description 获取到列表事件
		   * @param {Object} res 响应结果
		   */
		  get_list_after: function get_list_after(res, func, url) {
		  	let _this = this
																																		  },
        
        
                                                                                                                                                                                                                                                                                                                                                
        
        
        
                                                                                                                                                                                                                                                                                                                                                                				async getScore() {
		  const arr = this.list;
		  Promise.all(
		    arr.map(async item => {
		      const url = `~/api/score/avg`;
		      const params = {
				    field:'score_num',
					source_table: "rescue_site",
				    source_field: 'rescue_site_id',
					source_id: item.rescue_site_id,
		      };
		      const res = await this.$get(url, params);
		      const num = res.result || 0.0
		      item.score = Number(num.toFixed(2)) ;
		      return item;
		    })
		  )
		    .then(res => {
		      this.scoreList = res || this.list;
		    })
		    .catch(err => {
		      this.scoreList = this.list;
		    });
		},
		      deleteRow(index, rows) {
        rows.splice(index, 1);
      },

    },
		watch: {
	  list() {
	    this.getScore();
	  }
	},
	    created() {
                                                                                                                                                                                                                                                                                                                                                            }
  }
</script>

<style type="text/css">
  .bg {
    background: white;
  }

  .form.p_4 {
    padding: 1rem;
  }

  .form .el-input {
    width: initial;
  }

  .mt {
    margin-top: 1rem;
  }

  .text_center {
    text-align: center;
  }

  .float-right {
    float: right;
  }


  .modal_wrap{
    width: 100vw;
    height: 100vh;
    position: fixed;
    top: 0;
    left: 0;
    background: rgba(0,0,0,0.5);
    z-index: 9999999999;
  }
  .modal_wrap .modal_box{
    width: 400px;
    height: auto;
    background: url("../../assets/modal_bg.jpg") no-repeat center;
    background-size: cover;
    position: absolute;
    top: 50%;
    left: 50%;
    margin-left: -200px;
    margin-top: -100px;
    border-radius: 10px;
    padding: 10px;
  }
  .modal_wrap .modal_box .modal_box_close{
    font-size: 20px;
    position: absolute;
    top: 10px;
    right: 10px;
    cursor: pointer;
  }
  .modal_wrap .modal_box .modal_box_title{
    text-align: center;
    font-size: 18px;
    margin: 16px auto;
    color: #fff;
    border-bottom: 1px solid rgba(117, 116, 116,0.5);
    padding-bottom: 16px;
    width: 356px;
  }
  .modal_wrap .modal_box .modal_box_text{
    text-align: center;
    font-size: 14px;
    color: #fff;
    margin: 5px auto;
    width: 90%;
  }
  .modal_wrap .modal_box .btn_box{
    display: flex;
    flex-direction: row;
    justify-content: center;
    margin-top: 42px;
  }
  .modal_wrap .modal_box .btn_box span{
    display: inline-block;
    width: 80px;
    height: 30px;
    line-height: 30px;
    text-align: center;
    border: 1px solid #ccc;
    font-size: 14px;
    cursor: pointer;
    color: #fff;
  }
  .modal_wrap .modal_box .btn_box span:nth-child(2){
    background: #409EFF;
    color: #fff;
    border-color: #409EFF;
    margin-left: 15px;
  }
  .el-date-editor .el-range-separator{
  	width: 10% !important;
  }
</style>

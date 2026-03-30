<template>
  <el-main class="bg table_wrap">
    <el-form label-position="right" :model="query" class="form p_4" label-width="120">
      <el-row class="rows row1">

          
                                                                                                                                                                                                                                                                                                                                                              <el-col :xs="24" :sm="24" :lg="8" class="el_form_search_wrap">
                      <el-form-item label="回访时间">
                          							<el-date-picker v-model="query.return_visit_time" type="datetimerange" range-separator="至" start-placeholder="开始时间" end-placeholder="结束时间"></el-date-picker>
                                                </el-form-item>
                    </el-col>
                                                                      <el-col :xs="24" :sm="24" :lg="8" class="el_form_search_wrap">
                      <el-form-item label="回访方式">
                                                      <el-select v-model="query.return_visit_method">
                                                                  <el-option v-for="o in list_return_visit_method" :key="o" :label="o"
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
                                                      <el-button v-if="$check_action('/adoption_tracking/table','del') || $check_action('/adoption_tracking/view','del')" class="search_btn_del" type="danger" @click="delInfo()">删除</el-button>
                        </el-col>
       
        </el-col>
      </el-row>
    </el-form>
	    <el-table :data="list" @selection-change="selectionChange" @sort-change="$sortChange" style="width: 100%" id="dataTable">
	                <el-table-column fixed type="selection" tooltip-effect="dark" width="55">
            </el-table-column>
                                                  <el-table-column prop="pet_number" @sort-change="$sortChange" label="宠物编号"                                v-if="$check_field('get','pet_number')" min-width="200">
                                </el-table-column>
                                              <el-table-column prop="pet_name" @sort-change="$sortChange" label="宠物名称"                                v-if="$check_field('get','pet_name')" min-width="200">
                                </el-table-column>
                                              <el-table-column prop="pet_age" @sort-change="$sortChange" label="宠物年龄"                                v-if="$check_field('get','pet_age')" min-width="200">
                                </el-table-column>
                                              <el-table-column prop="pet_breed" @sort-change="$sortChange" label="宠物品种"                                v-if="$check_field('get','pet_breed')" min-width="200">
                                </el-table-column>
                                              <el-table-column prop="adoption_status" @sort-change="$sortChange" label="领养状态"                                v-if="$check_field('get','adoption_status')" min-width="200">
                                </el-table-column>
                                              <el-table-column prop="health_status" @sort-change="$sortChange" label="健康状况"                                v-if="$check_field('get','health_status')" min-width="200">
                                </el-table-column>
                                              <el-table-column prop="registered_user" @sort-change="$sortChange" label="注册用户"                                v-if="$check_field('get','registered_user')" min-width="200">
                                      <template slot-scope="scope">
                      {{ get_user_registered_user(scope.row['registered_user']) }}
                    </template>
                                </el-table-column>
                                              <el-table-column prop="user_name" @sort-change="$sortChange" label="用户姓名"                                v-if="$check_field('get','user_name')" min-width="200">
                                </el-table-column>
                                              <el-table-column prop="application_time" @sort-change="$sortChange" label="申请时间"                                v-if="$check_field('get','application_time')" min-width="200">
                                      <template slot-scope="scope">
                      {{ $toTime(scope.row["application_time"],"yyyy-MM-dd hh:mm:ss") }}
                    </template>
                                </el-table-column>
                                              <el-table-column prop="return_visit_time" @sort-change="$sortChange" label="回访时间"                                v-if="$check_field('get','return_visit_time')" min-width="200">
                                      <template slot-scope="scope">
                      {{ $toTime(scope.row["return_visit_time"],"yyyy-MM-dd hh:mm:ss") }}
                    </template>
                                </el-table-column>
                                              <el-table-column prop="return_visit_method" @sort-change="$sortChange" label="回访方式"                                v-if="$check_field('get','return_visit_method')" min-width="200">
                                </el-table-column>
                                              <el-table-column prop="return_visit_content" @sort-change="$sortChange" label="回访内容"                                v-if="$check_field('get','return_visit_content')" min-width="200">
                                </el-table-column>
                                              <el-table-column prop="question_feedback" @sort-change="$sortChange" label="问题反馈"                                v-if="$check_field('get','question_feedback')" min-width="200">
                                </el-table-column>
                    				        
        
                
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

        
        
        
        
        

                <el-table-column fixed="right" label="操作" min-width="120" v-if="$check_action('/adoption_tracking/table','set') || $check_action('/adoption_tracking/view','set') || $check_action('/adoption_tracking/view','get')
					 ">
        

      <template slot-scope="scope">
        <router-link class="el-button el-button--small is-plain el-button--success" style="margin: 5px !important;"
                     v-if="$check_action('/adoption_tracking/table','set') || $check_action('/adoption_tracking/view','set') || $check_action('/adoption_tracking/view','get')"
                                 :to="'./view?' + field + '=' + scope.row[field]"
                                 size="small">
          <span>详情</span>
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
        url_get_list: "~/api/adoption_tracking/get_list?like=0",
        url_del: "~/api/adoption_tracking/del?",

        // 字段ID
        field: "adoption_tracking_id",
        // 查询
        query: {
          "size": 7,
          "page": 1,
                                                                                                                                                                                                                                                                                                                                  "return_visit_time": "",
                                                                                                          "return_visit_method": "",
                                                                                                                                                  "login_time": "",
          "create_time": "",
          "orderby": `create_time desc`
        },

                  // 数据
        list: [],
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            // 用户列表
                list_user_registered_user: [],
                                                                                                                                                                        // 回访方式列表
                list_return_visit_method: ['电话','上门','线上问卷'],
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
        
                  get_list_before(param){
            var user_group = this.$store.state.user.user_group;
            if(user_group != "管理员"){
                                  let sqlwhere = "(";
                                                                                                                                                                                                                                                                                                                                              if(user_group=="注册用户"){
                            sqlwhere+= "registered_user = " + this.$store.state.user.user_id + " or ";
                          }
                                                                                                                                                                                                                                                                                                                                      if (sqlwhere.length>1){
                    sqlwhere = sqlwhere.substr(0,sqlwhere.length-4);
                    sqlwhere += ")";
                    param["sqlwhere"] = sqlwhere;
                  }
                            }
            return param;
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

              get_user_registered_user(id){
                var obj = this.list_user_registered_user.getObj({"user_id":id});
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
                                                                                                                                                                                                                                                        		      deleteRow(index, rows) {
        rows.splice(index, 1);
      },

    },
	    created() {
                                                                                                                                                                                                                                                                      this.get_list_user_registered_user();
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

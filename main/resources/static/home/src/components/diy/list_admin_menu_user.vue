<template>
  <div class="list_menu diy_menu">
    <router-link
            to="/user_center/index"
            class="menu_item"
            :class="{ selected: this.$route.path=== '/user_center/index'}"
     >
      <span class="left_span">个人首页</span>
      <span class="right_span"><b-icon icon="house-fill"></b-icon></span>
    </router-link>
          <router-link
          to="/registered_user/table"
          class="menu_item"
          :class="{ selected: this.$route.path=== '/registered_user/table'}"
          v-if="$check_action('/registered_user/table','get')">
        <span class="left_span">{{ $page_title("/registered_user/table") || 注册用户 }}</span>
        <span class="right_span"><b-icon icon="house-fill"></b-icon></span>
      </router-link>
              <router-link
          to="/volunteer_information/table"
          class="menu_item"
          :class="{ selected: this.$route.path=== '/volunteer_information/table'}"
          v-if="$check_action('/volunteer_information/table','get')">
        <span class="left_span">{{ $page_title("/volunteer_information/table") || 义工信息 }}</span>
        <span class="right_span"><b-icon icon="house-fill"></b-icon></span>
      </router-link>
              <router-link
          to="/rescue_site/table"
          class="menu_item"
          :class="{ selected: this.$route.path=== '/rescue_site/table'}"
          v-if="$check_action('/rescue_site/table','get')">
        <span class="left_span">{{ $page_title("/rescue_site/table") || 救助站点 }}</span>
        <span class="right_span"><b-icon icon="house-fill"></b-icon></span>
      </router-link>
              <router-link
          to="/containment_information/table"
          class="menu_item"
          :class="{ selected: this.$route.path=== '/containment_information/table'}"
          v-if="$check_action('/containment_information/table','get')">
        <span class="left_span">{{ $page_title("/containment_information/table") || 收容信息 }}</span>
        <span class="right_span"><b-icon icon="house-fill"></b-icon></span>
      </router-link>
              <router-link
          to="/pet_information/table"
          class="menu_item"
          :class="{ selected: this.$route.path=== '/pet_information/table'}"
          v-if="$check_action('/pet_information/table','get')">
        <span class="left_span">{{ $page_title("/pet_information/table") || 宠物信息 }}</span>
        <span class="right_span"><b-icon icon="house-fill"></b-icon></span>
      </router-link>
              <router-link
          to="/application_for_adoption/table"
          class="menu_item"
          :class="{ selected: this.$route.path=== '/application_for_adoption/table'}"
          v-if="$check_action('/application_for_adoption/table','get')">
        <span class="left_span">{{ $page_title("/application_for_adoption/table") || 申请领养 }}</span>
        <span class="right_span"><b-icon icon="house-fill"></b-icon></span>
      </router-link>
              <router-link
          to="/adoption_tracking/table"
          class="menu_item"
          :class="{ selected: this.$route.path=== '/adoption_tracking/table'}"
          v-if="$check_action('/adoption_tracking/table','get')">
        <span class="left_span">{{ $page_title("/adoption_tracking/table") || 领养追踪 }}</span>
        <span class="right_span"><b-icon icon="house-fill"></b-icon></span>
      </router-link>
              <router-link
          to="/pet_hospital/table"
          class="menu_item"
          :class="{ selected: this.$route.path=== '/pet_hospital/table'}"
          v-if="$check_action('/pet_hospital/table','get')">
        <span class="left_span">{{ $page_title("/pet_hospital/table") || 宠物医院 }}</span>
        <span class="right_span"><b-icon icon="house-fill"></b-icon></span>
      </router-link>
              <router-link
          to="/inspection_items/table"
          class="menu_item"
          :class="{ selected: this.$route.path=== '/inspection_items/table'}"
          v-if="$check_action('/inspection_items/table','get')">
        <span class="left_span">{{ $page_title("/inspection_items/table") || 检查项目 }}</span>
        <span class="right_span"><b-icon icon="house-fill"></b-icon></span>
      </router-link>
              <router-link
          to="/appointment_inspection/table"
          class="menu_item"
          :class="{ selected: this.$route.path=== '/appointment_inspection/table'}"
          v-if="$check_action('/appointment_inspection/table','get')">
        <span class="left_span">{{ $page_title("/appointment_inspection/table") || 预约检查 }}</span>
        <span class="right_span"><b-icon icon="house-fill"></b-icon></span>
      </router-link>
              <router-link
          to="/health_check/table"
          class="menu_item"
          :class="{ selected: this.$route.path=== '/health_check/table'}"
          v-if="$check_action('/health_check/table','get')">
        <span class="left_span">{{ $page_title("/health_check/table") || 健康检查 }}</span>
        <span class="right_span"><b-icon icon="house-fill"></b-icon></span>
      </router-link>
              <router-link
          to="/treatment_records/table"
          class="menu_item"
          :class="{ selected: this.$route.path=== '/treatment_records/table'}"
          v-if="$check_action('/treatment_records/table','get')">
        <span class="left_span">{{ $page_title("/treatment_records/table") || 治疗记录 }}</span>
        <span class="right_span"><b-icon icon="house-fill"></b-icon></span>
      </router-link>
              <router-link
          to="/medication_records/table"
          class="menu_item"
          :class="{ selected: this.$route.path=== '/medication_records/table'}"
          v-if="$check_action('/medication_records/table','get')">
        <span class="left_span">{{ $page_title("/medication_records/table") || 用药记录 }}</span>
        <span class="right_span"><b-icon icon="house-fill"></b-icon></span>
      </router-link>
              <router-link
          to="/pet_loss_reporting/table"
          class="menu_item"
          :class="{ selected: this.$route.path=== '/pet_loss_reporting/table'}"
          v-if="$check_action('/pet_loss_reporting/table','get')">
        <span class="left_span">{{ $page_title("/pet_loss_reporting/table") || 宠物挂失 }}</span>
        <span class="right_span"><b-icon icon="house-fill"></b-icon></span>
      </router-link>
            	<router-link
		to="/logistics_delivery/table"
		class="menu_item"
		:class="{ selected: this.$route.path=== '/logistics_delivery/table'}"
        v-if="$check_action('/logistics_delivery/table')"
	>
		<span class="left_span">订单配送</span>
		<span class="right_span"><b-icon icon="house-fill"></b-icon></span>
	</router-link>
          <router-link
              to="/forum/table"
              class="menu_item"
              :class="{ selected: this.$route.path=== '/forum/table'}"
              v-if="$check_action('/forum/table','get')">
        <span class="left_span">{{$page_title("/forum/table") || "论坛"}}</span>
        <span class="right_span"><b-icon icon="house-fill"></b-icon></span>
      </router-link>
  <router-link
              to="/user/collect"
              class="menu_item"
              :class="{ selected: this.$route.path=== '/user/collect'}"
              v-if="$check_action('/collect/list','get')">
        <span class="left_span">收藏</span>
        <span class="right_span"><b-icon icon="house-fill"></b-icon></span>
  </router-link>
	<router-link
	            to="/comment/table"
	            class="menu_item"
	            :class="{ selected: this.$route.path=== '/comment/table'}"
	            v-if="$check_action('/comment/table','get')">
	      <span class="left_span">评论管理</span>
	      <span class="right_span"><b-icon icon="house-fill"></b-icon></span>
	</router-link>
  </div>
</template>

<script>
import mixin from "@/mixins/page.js";
export default {
  mixins: [mixin],
  data() {
    return {
    };
  },
  mounted() {
  },
  methods: {
  },

  components: {
  },
};
</script>

<style scoped>
.list_menu {
  flex: 0 0 25%;
  border-bottom: 1px solid #eee;
}
.menu_item {
  display: flex;
  justify-content: space-between;
  padding: 15px 20px;
  border: 1px solid #eee;
  border-bottom: none;
  background-color: #fff;
}
.menu_item.selected {
  background-color: #000;
}
.menu_item.selected span {
  color: #fff ;
}
.content {
  flex: 0 0 74%;
}
</style>

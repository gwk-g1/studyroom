<template>
  <table>
    <thead>
      <tr>
        <th>id</th>
        <th>姓名</th>
        <th>密码</th>
        <th>角色</th>
        <th>班级</th>
        <th>操作</th>
      </tr>
    </thead>
    <tbody>
      <tr v-for="user in usersData">
        <td>{{ user.id }}</td>
        <td>{{ user.username }}</td>
        <td>{{ user.password }}</td>
        <td>{{ user.role }}</td>
        <td>{{ user.className || '无' }}</td>
        <td>
          <button class="editbtn" @click="openEditor(user.id)">编辑</button>
          <button class="delbtn" @click="delUser(user.id)">删除</button>
        </td>
      </tr>
    </tbody>
  </table>
  <div class="pager">

    <span>&lt;</span>
    <ol>
      <li v-for="i in pageCount" :class="{ curpage: i == pagerData.page }" @click="pagerData.page = i">{{ i }}</li>
    </ol>
    <span>&gt;</span>
    <span class="pageCount1">第{{ pagerData.page }}页</span>
    <span class="pageCount2">共{{ pageCount }}页</span>
  </div>
  <div class="editor" v-show="showEditor">
    <h2>更新用户：</h2>

    <ul>
      <!-- <li><input type="hidden" name="id" :value="userData.id"></li> -->
      <li>姓名：<input type="text" v-model="userData.username"></li>
      <li>密码：<input type="text" v-model="userData.password"></li>
      <li>
        角色：
        <input type="radio" name="role" v-model="userData.role" value="student">学生
        <input type="radio" name="role" v-model="userData.role" value="administrator">管理员
      </li>
      <li>班级：<input type="text" v-model="userData.className"></li>
      <li>
        <button class="ubtn1" @click="updateUser">确认</button>
        <button class="ubtn2" @click="showEditor = !showEditor">取消</button>
      </li>

    </ul>
  </div>
</template>

<script lang='ts' setup>
import request from '@/utils/request';
import { computed, onMounted, reactive, ref, watch } from 'vue';
import { User } from '@/types/user';
import { ElMessage } from 'element-plus';
import router from '@/router';
import { useRoute } from 'vue-router';
const route=useRoute()
let usersData: Array<User> = reactive([])
let pagerData = reactive({
  total: 0,//共多少条记录
  page: 1,//当前第几页
  pageSize: 10//每页显示多少条
})
let userData: User = {//更新使用的数据
  id: null,
  username: '',
  password: '',
  role: 'student',
  className: ''
}
watch(() => pagerData.page, (newValue, oldValue) => {//页码变了
  getUsersData()
})
//编辑器打开的控制器
let showEditor = ref(false)
//页数
let pageCount = computed(() => Math.floor(pagerData.total % pagerData.pageSize == 0 ? pagerData.total / pagerData.pageSize : pagerData.total / pagerData.pageSize + 1))
function openEditor(id: number) {
  showEditor.value = true
  console.log(usersData.find(x => x.id == id));
  console.log(JSON.stringify(usersData.find(x => x.id == id)));
  userData = JSON.parse(JSON.stringify(usersData.find(x => x.id == id)))
}
async function updateUser() {
  request.put('/user', userData)
   showEditor.value = false
  ElMessage.success('更新成功')
  getUsersData()
}
function delUser(id: number) {
  if (!window.confirm('你确定要删除该用户吗？')) return
  request.delete(`/user/${id}`)
  ElMessage.success('删除成功')
  //不要再请求后端了，后端数据已经删除成功了，所以推荐ref
  getUsersData()

}
async function getUsersData() {
  let { data } = await request.get('/user', {//取result的data
    params: { page: pagerData.page, pageSize: pagerData.pageSize }
  })
  let { rows, total } = data
  usersData.splice(0, usersData.length, ...rows);
  pagerData.total = total

}
onMounted(() => {
  getUsersData()
})

</script>

<style scoped lang="scss">
table {
  border: 1px solid #ddd;
  border-collapse: collapse;
  width: 850px;
  text-align: center;
}

tr:hover {
  background-color: #eee;
}

td,th{
  padding: 4px 5px;
  border: 1px solid #ddd;

  button {
    padding: 5px 10px;
    cursor: pointer;
  }

  button:hover {
    background-color: #ddd;
  }

  .editbtn {
    margin-right: 10px;
  }
}

.pager {

  margin-top: 15px;
  height: 30px;
  line-height: 30px;

  span {
    display: inline-block;
    height: 30px;
    line-height: 30px;
  }

  .pageCount1 {
    margin: 0 10px;
  }

  display: flex;
  align-items: center;

  ol {
    margin: 0 10px;
    height: 30px;
    padding: 0;

    li {
      list-style: none;
      background-color: #eee;
      width: 30px;
      height: 30px;
      line-height: 30px;
      float: left;
      border-radius: 5px;
      cursor: pointer;
      text-align: center;
      margin-left: 10px;

    }

    li:hover {
      background-color: #ddd;
    }

    .curpage {
      background-color: #aaa;
    }
  }

}

.editor {
  position: absolute;
  top: 50%;
  left: 50%;
  transform: translate(-50%, -50%);
  background-color: rgb(96, 146, 165);
  padding: 10px;
  width: 400px;

  h2 {
    text-align: center;
  }

  li {
    margin-bottom: 10px;
  }

  .ubtn1 {
    margin-right: 150px;
  }
}
</style>
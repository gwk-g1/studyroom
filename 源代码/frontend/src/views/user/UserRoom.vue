<template>
  <table>
    <thead>
      <tr>
        <th>id</th>
        <th>名称</th>
        <th>状态</th>
        <th>地址</th>
        <th>座位数量</th>
        <th>图片</th>
        <th>操作</th>
      </tr>
    </thead>
    <tbody>
      <tr v-for="room in rooms">
        <td>{{ room.id }}</td>
        <td>{{ room.name }}</td>
        <td>{{ room.status == 1 ? 'OPEN' : 'CLOSED' }}</td>
        <td>{{ room.address }}</td>
        <td>{{ room.seatList }}</td>
        <td>
          <img :src="room.imageBase64" alt="加载">
        </td>
        <td>
          <RouterLink :to="{ name: 'UserSeat', query: { id: room.id } }">进入</RouterLink>
        </td>
      </tr>
    </tbody>
  </table>

 
</template>

<script setup lang='ts'>
import { onMounted, ref } from 'vue'
import { Plus } from '@element-plus/icons-vue'
import { ElMessage } from 'element-plus'
import request from '@/utils/request'
import { Room } from '@/types/studyandroomandrecord';
import { reactive } from 'vue';
import { roomApi } from '@/api/room';
import { nextTick } from 'process';
import router from '@/router';
let rooms = reactive([])
//供add,update等等使用
let roomData = reactive({
  id: null,
  name: '11号自习室',
  status: 1,
  address: '三楼300',
  roomImage: '',
  seats: [],
  imageBase64: ''
})
const avatarUrl = ref('') // 头像预览URL
//编辑器打开的控制器
let showAddEditor = ref(false)
let showEditor = ref(false)
//1渲染、查相关
// 获取自习室列表
async function getRoomsData() {
  let { data } = await request.get('/room')
  rooms.splice(0, rooms.length, ...data);
  //没办法，好像rooms监测不到内部数据的变化，只能刷新页面了
}
onMounted(() => {
  getRoomsData()
})
//2添加相关
// 上传前校验：格式、大小
const beforeAvatarUpload = (file) => {
  const isImage = file.type === 'image/jpeg' || file.type === 'image/png' || file.type === 'image/jpg'
  const isLt2M = file.size / 1024 / 1024 < 2 // 限制2MB以内

  if (!isImage) {
    ElMessage.error('只能上传JPG/PNG/JPEG格式！')
    return false
  }
  if (!isLt2M) {
    ElMessage.error('头像大小不能超过2MB！')
    return false
  }
  return true
}

const formData = new FormData()
// 文件选择后触发上传
function handleAvatarChange(file) {
  // 1. 生成预览URL
  avatarUrl.value = URL.createObjectURL(file.raw)
  formData.append('room', new Blob([JSON.stringify(roomData)], { type: "application/json" })) // 携带用户ID（根据实际业务传）
  formData.append('roomImage', file.raw) // 键名要和后端参数名一致
}

async function addRoom() {
  try {
    // 3. 发送POST请求上传
    const res = await request.post(`http://localhost:8080/room`, formData, {
      headers: {
        'Content-Type': 'multipart/form-data' // 必须指定
      }
    })
    if (res.code === 1) {
      ElMessage.success('头像上传成功！')
    }
  } catch (error) {
    ElMessage.error('头像上传失败！')
    console.error(error)
  }
  showAddEditor.value = false
  getRoomsData()
}
//3更新相关
//4删除相关
function openAddEditor() {
  let roomcopy = {
    id: null,
    name: '',
    status: 1,
    address: '',
    roomImage: '',
    seats: [],
    imageBase64: ''
  }
  roomData = JSON.parse(JSON.stringify(roomcopy))
  showAddEditor.value = true
}
function openEditor(id: number) {
  showEditor.value = true
  roomData = JSON.parse(JSON.stringify(rooms.find(x => x.id == id)))
}
async function updateRoom() {
  roomData.roomImage = null
  request.put('/room', roomData)
  showEditor.value = false
  ElMessage.success('更新成功')
  location.reload()
}
function delRoom(id: number) {
  if (!window.confirm('你确定要删除该自习室吗？')) return
  request.delete(`/room/${id}`)
  ElMessage.success('删除成功')
  getRoomsData()

}
</script>

<style scoped>
.avatar-uploader {
  width: 178px;
  height: 178px;
  border: 1px dashed #d9d9d9;
  border-radius: 6px;
  cursor: pointer;
  position: relative;
  overflow: hidden;
}

.avatar-uploader-icon {
  font-size: 28px;
  color: #8c939d;
  position: absolute;
  top: 50%;
  left: 50%;
  transform: translate(-50%, -50%);
}

.avatar {
  width: 100%;
  height: 100%;
  /*object-fit: cover;*/
}

table {
  border: 1px solid #ddd;
  border-collapse: collapse;
  width: 850px;
  text-align: center;
}

tr:hover {
  background-color: #eee;
}

td,
th {
  padding: 4px 5px;
  border: 1px solid #ddd;

  img {
    width: 100px;
    height: 70px;
  }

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

td {
  height: 80px;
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

.openAddEditorBtn {
  margin-top: 10px;
  width: 100%;
  background-color: rgb(90, 165, 199);
  border: 0;
  width: 150px;
  height: 50px;
  cursor: pointer;
  transition: all 0.5s;
}

.openAddEditorBtn:hover {
  color: white;
  background-color: rgb(33, 130, 174);
}
/* a标签的美化 */
a {
  text-decoration: none;
  color: #007bff;
  background-color: #f5f5f5;
  padding: 5px 10px;
  border: 1px solid #007bff;
  border-radius: 5px; /* 圆角效果 */
}
a:hover {
  background-color: #007bff;
  color: white;
  transform: scale(1.05); /* 放大效果 */
  transition: all 0.3s ease; /* 平滑过渡 */
}
a:active {
  color: yellow;
}
a:focus {
  outline: 2px solid blue;
}

</style>
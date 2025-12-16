<template>
  <!-- 返回按钮 -->
  <div class="back">
    <button @click="backToRooms">返回</button>
  </div>
  <table>
    <thead>
      <tr>
        <th>座位id</th>
        <th>自习室Id</th>
        <th>状态</th>
        <th>坐标</th>
        <th>操作</th>
      </tr>
    </thead>
    <tbody>
      <tr v-for="seat in seatsData">
        <td>{{ seat.id }}</td>
        <td>{{ seat.roomId }}</td>
        <td>{{ seat.status == 1 ? 'OPEN' : 'CLOSED' }}</td>
        <td>{{ seat.position }}</td>
        <td>
          <button class="editbtn" @click="openEditor(seat.id)">编辑</button>
          <button class="delbtn" @click="delSeat(seat.id)">删除</button>
        </td>

      </tr>
    </tbody>
  </table>

  <div class="editor" v-show="showEditor">
    <h2>更新座位：</h2>

    <ul>
      <!-- <li><input type="hidden" name="id" :value="userData.id"></li> -->
      <li>roomId：<input type="text" v-model="seatData.roomId"></li>
      <li>
        状态：
        <input type="radio" name="status" v-model.number="seatData.status" :value="1">OPEN
        <input type="radio" name="status" v-model.number="seatData.status" :value="0">CLOSED
      </li>
      <li>坐标：<input type="text" v-model="seatData.position"></li>
      <li>
        <button class="ubtn1" @click="updateSeat(seatData.id)">确认</button>
        <button class="ubtn2" @click="showEditor = !showEditor">取消</button>
      </li>



    </ul>
  </div>
  <!-- 添加 -->
  <div class="editor" v-show="showAddEditor">
    <h2>添加座位：</h2>
    <ul>
      <li>自习室选择：
        <select name="" id="" v-model.number="addSeatData.roomId">
          <option v-for="room in roomList" :value="room.id">{{ room.name }}</option>
        </select>
      </li>
      <li>位置（坐标轴）：<input type="text" v-model="addSeatData.position"></li>
      <li>
        状态：
        <input type="radio" name="status" v-model.number="addSeatData.status" :value="1">OPEN
        <input type="radio" name="status" v-model.number="addSeatData.status" :value="0">CLOSED
      </li>

      <li>
        <button class="ubtn1" @click="addSeat">确认</button>
        <button class="ubtn2" @click="showAddEditor = !showAddEditor">取消</button>
      </li>
    </ul>
  </div>
  <button v-show="seatsData.length + 1" @click="openAddEditor" class="openAddEditorBtn">添加自习室：</button>
</template>

<script lang='ts' setup>
import request from '@/utils/request';
import { onMounted, reactive, ref } from 'vue';
import { Seat } from '@/types/studyandroomandrecord';
import { ElMessage } from 'element-plus';
import { useRoute } from 'vue-router';
import router from '@/router';
const route = useRoute()
let seatsData: Array<Seat> = reactive([])
let roomList = ref([])//用于添加时的room选择

let seatData: Seat = reactive({//更新使用的数据
  id: 1,
  roomId: null,
  status: 1,
  position: ''
})
let addSeatData = ref({
  roomId: 1,
  status: 1,
  position: ''
})


//编辑器打开的控制器
let showAddEditor = ref(false)
let showEditor = ref(false)
function openAddEditor() {
  addSeatData.value = {//重置
    roomId: 1,
    status: 1,
    position: ''
  }
  showAddEditor.value = true

}
function openEditor(id: number) {
  showEditor.value = true
  seatData = reactive(JSON.parse(JSON.stringify(seatsData.find(x => x.id == id))))
}
async function updateSeat(id: number) {
  request.put('/seat', seatData)
  showEditor.value = false
  ElMessage.success('更新成功')

  let temp = seatsData.find(seat => seat.id == id)
  temp.roomId = seatData.roomId//好恶心
  temp.position = seatData.position
  temp.status = seatData.status
}
function delSeat(id: number) {
  if (!window.confirm('你确定要删除该座位吗？')) return
  request.delete(`/seat/${id}`)
  ElMessage.success('删除成功')
  const filteredSeats = seatsData.filter(seat => seat.id != id)
  seatsData.length = 0
  seatsData.push(...filteredSeats)

}
async function getSeatsData() {
  let { data } = await request.get(`/seat/${+route.query.id}`)
  seatsData.splice(0, seatsData.length, ...data);
}
async function getRoomListData() {
  let { data } = await request.get(`/room`)
  roomList.value = data
  console.log(roomList.value);
}
function backToRooms() {
  router.push('/admin/rooms')
  setTimeout(() => {
    location.reload()
  }, 500);

}
async function addSeat() {
  try {
    // 3. 发送POST请求上传
    const res = await request.post(`http://localhost:8080/seat`, addSeatData.value)
    if (res.code === 1) {
      ElMessage.success('座位添加成功！')
    }
  } catch (error) {
    ElMessage.error('座位添加失败！')
    console.error(error)
  }
  showAddEditor.value = false
  getSeatsData()
}
onMounted(() => {
  getRoomListData()
  getSeatsData()
})

</script>

<style scoped lang="scss">
.back {
  margin-bottom: 10px;

  button {
    border-radius: 5px;
    width: 100%;
    background-color: rgb(90, 165, 199);
    border: 0;
    width: 100px;
    height: 40px;
    cursor: pointer;
    transition: all 0.5s;
    color: #ddd;
  }

  button:hover {
    color: white;
    background-color: rgb(33, 130, 174);
  }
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
</style>
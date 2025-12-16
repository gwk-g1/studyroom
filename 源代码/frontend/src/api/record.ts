// import request from '@/utils/request'
// import type { Record } from '@/types/studyandroomandrecord'

// export const roomApi = {
//   // 获取自习室列表
//   getRoomsData() {
//     return request.get('/room')
//   },

//   // 获取自习室详情（更新的api可以用到）
//   getRoomById(id: number) {
//     return request.get(`/room/${id}`)
//   },

//   // 创建预约
//   createReservation(data: CreateReservationDto) {
//     return request.post<Reservation>('/reservations', data)
//   },

//   // 获取用户预约记录
//   getUserReservations(params?: {
//     page?: number
//     size?: number
//     status?: string
//     startDate?: string
//     endDate?: string
//   }) {
//     return request.get<{
//       content: Reservation[]
//       totalElements: number
//       totalPages: number
//     }>('/reservations/my', { params })
//   },

//   // 取消预约
//   cancelReservation(id: number) {
//     return request.put(`/reservations/${id}/cancel`)
//   },

//   // 签到
//   checkIn(reservationId: number) {
//     return request.put(`/reservations/${reservationId}/check-in`)
//   },

//   // 签退
//   checkOut(reservationId: number) {
//     return request.put(`/reservations/${reservationId}/check-out`)
//   }
// }
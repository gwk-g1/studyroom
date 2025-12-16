export interface Room {
  id: number
  name: string
  status: number,
  address: string,
  roomImage: File,
  seats: Seat[]
}
export interface Seat {
  id: number
  roomId: number
  status: number,
  position: string,
}



export interface Record {
  id: number
  userId: number
  className:string
  roomId: number
  seatId: number
  reserveDate: Date
  status:number,
  operatorId:number,
  time:string
  
  
}

export interface CreateReservationDto {
  studyRoomId: number
  seatId: number
  date: string
  startTime: string
  endTime: string
}
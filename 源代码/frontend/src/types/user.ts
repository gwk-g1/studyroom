export interface User{
  id:number,
  username:string,
  password:string,
  role:'student'|'administrator',
  className:string
}

import request from "@/utils/request"
import { LoginFormData } from "@/types/auth"
export const authApi = {
  //登录
  login(data: LoginFormData) {
    return request.post('/login', JSON.stringify(data))
  },
  register(data: LoginFormData) {
    return request.post('/register', JSON.stringify(data))
  }
}
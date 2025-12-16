
## 项目介绍

studyroom 项目是个人在学习完springboot4+vue3后做的一个自习室预约系统， 是一个前后端分离项目，前端和后端代码都给出，原汁原味，版本1是非常简陋的系统，甚至规模不能作为一个企业小项目。但是该项目麻雀虽小五脏俱全，该有的功能基本都有，阅读该项目可以发现很多可以改进的地方，一定程度上可以高像我一样刚学完springboot4+vue3的人自己开发一个原汁原味的项目。该项目也可以作为你的项目启动配置，后面不需要的配置直接改，可以跳过比如恶心的vue3的ts检查，帮你快速建立起开发项目的信心。

## 项目地址

[GitHub](https://github.com/) ｜ [码云](https://gitee.com/gwk-g1/studyroom.git)


## 文件结构
注意，不是项目结构，源代码文件夹给出了前端、后端、数据库的源代码（包含模拟数据）
```
studyroom -- 项目名称
├── 源代码-- 所有代码
├── 仓库-- 本人开发该项目的所有经验和历程
├── README.md -- 使用说明
├── README.assets -- 使用说明图片
```

## 技术选型
| 名称 | 介绍 |
| - | - |
| Spring Boot4 | Spring 应用快速开发脚手架 |
| MyBatis | 持久层 ORM 框架 |
| MySQL | 数据库服务 |
| PageHelper | JWT 登录支持 |
| JJWT | 数据库服务 |
| Vue3 | 前端快速开发脚手架 |
| Vite | 前端构建工具 |
| Typescript | js超集 |
| Elementui | 前端 UI 框架 |

​        

## 项目截图
登录页面：
![image-20251216194203831](D:%5Ctest%5Cgithub%5CREADME.assets%5Cimage-20251216194203831.png)
管理员端：

![image-20251216194356361](D:%5Ctest%5Cgithub%5CREADME.assets%5Cimage-20251216194356361.png)

学生端：

![image-20251216194436508](D:%5Ctest%5Cgithub%5CREADME.assets%5Cimage-20251216194436508.png)


## 关于作者
无名之辈
## 项目启动
在源代码文件夹
> 数据库启动：
- 下载mysql8以上版本并配置好
- 运行mysql服务
- 可以安装navicat社区版，打开后建立连接，下拉列表选择转储sql，选中文件夹下的study_room.sql，确定
> 前端启动：
- 使用vscode打开frontend文件夹，打开终端，输入
- npm i
- npm run dev
> 后端启动：
- jdk安装21版本及以上的并配置好环境变量
- maven安装配置好
- 把backend文件夹导入到java的IDEA
- maven刷新仓库
- 把application.yml配置文件的url,username,password改成自己的
- 找到启动类Project144Application，点击运行







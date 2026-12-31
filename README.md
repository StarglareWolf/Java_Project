# 版本

Maven 4.0.0

SpringBoot 3.5.13

Java 25

MySQL 8.0 Command Line Client

### 数据库初始化

打开 schema.sql 并将其中的代码复制到 mysql 运行

### 访问

访问地址： http://localhost:8080 
```bash
# 后缀
UserController 层面：
1. /api/register
2. /api/login
3. /api/update
4. /api/logout # 登出

TodoController 层面
1. /api/todo/add
2. /api/todo/list  # 罗列你的所有待办事项
3. /api/todo/select
4. /api/todo/finish
5. /api/todo/delete
6. /api/todo/update/title
7. /api/todo/update/content
```

### 启动步骤

1. 初始化数据库
2. “运行”按钮旁边下拉箭头，选择编辑配置，左上角点击加号，选择**应用程序**，命名为**EcommerceApplication**,主类选择 EcommerceApplication,下面环境变量填写：
```bash
DB_USERNAME = 你的数据库用户名
DB_PASSWORD = 你的数据库密码
然后启用即可
```
3. 另外几个测试类类似，以 ApiHttpTest 为例，左上角加号选择**JUnit**,命名为**ApiHttpTest**,下面类就选择 ApiHttpTest, 环境变量参数和上一条一样，其它几个测试类同样的操作
4. 打开测试项 ApiHttpTest 进行测试运行，测试通过即为连接成功

#### 测试方式(代码必须处于运行当中，通过 EcommerceApplication 运行)

1. [apifox 手动测试](https://docs.apifox.com/doc-5743620) 按照文档执行完毕后选中 UserController 和 TodoController 右键选择 upload to apifox 即可开始测试
2. apifox 自动测试: 打开你的 Apifox, 导入文件中的 ecommerce项目测试.apifox.json,然后先通过 register 和 login 测试后再进行其它测试
3. [网页测试](http://localhost:8080/login.html) 注册登录后进行测试

**手动测试注意事项**

1. 调试部分选择 POST,按照上述给定网址进行填写
2. 选择 Body, 然后选择 json,并在下方填写 json 字段参数进行测试，参数字段如下（双引号中填入你的参数，id 为数字不要加引号）
```bash
1. register: {"username":"", "password":""}
2. login: {"username":"", "password":""}
3. update: {"username":"","password":"","newpassword":""}
4. logout: 无
5. add: {"title":"", "content":""}
6. list: 无
7. select: {"id":1}
8. finish: {"id":1}
9. delete: {"id":1}
10. update/title: {"id":1, "title":""}
11. update/content: {"id":1, "content":""}
```

#### 实际运行结果

未登录/登录信息错误时不能处理任何东西，也不能查看任何信息，自己无法查询他人信息

#### 本轮转换
1. 重构为 mybatis-plus 
2. GetMapping 全部更改为 PostMapping, 相应的测试类也全部转换
3. 测试方法的转变，主要以网页测试和 Apifox 测试为主
4. 优化了网页端体验(其实只是网页更好看了而已)

**注意事项**

待办事项编号是逐步递增的，并不是每次都从 1 开始，因此需要进行增删查改时，最好先通过 list 查看自己的已有事项的 id,不要错看成 user_id
# java-get-started

https://github.com/chatopera/java-get-started/

学习 Java 的范例。

## 示例

- 基本数据类型

- 控制流

- 异常处理

- 反射

- 切面编程

- 面向对象编程

- Java 8 新特性

## 依赖

- Git and Linux Bash, you can use Git bash on Windows.

- [Amazon Corretto JDK 21+](https://aws.amazon.com/cn/corretto/)

- [Maven 3.x](http://maven.apache.org/)

- [InteliJ IDEA](https://www.jetbrains.com/idea/) (使用社区免费版或付费专业版都可以)


## 项目配置

```
cp localrc.tpl localrc
# 修改 localrc 文件，设定 JAVA_HOME，以及设定 mvn 到 PATH 中
```

## 导入集成开发环境

- 生成 IDEA 项目描述文件

```
./scripts/gen-idea.sh
```

![](./assets/1.png)

- 导入 IDEA

## 执行代码

- 使用 Bash 脚本

```
cd app/src/main/java/tutorials/aspectj
run.003-maven.sh
```

## 许可协议

[LICENSE](./LICENSE)
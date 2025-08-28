# 开发手册

## 修改所有模块的版本号

1. 打开项目根目录

2. 执行修改版本号的 maven 指令:
   ```bash
   mvn versions:set -DnewVersion=新的版本号
   ```

## 编译、打包所有模块

- 开发环境:
   ```bash
   mvn clean install -am -amd -Dmaven.test.skip=true -Pdev
   ```
- 测试环境:
   ```bash
   mvn clean install -am -amd -Dmaven.test.skip=true -Ptest
   ```
- 生产环境:
   ```bash
   mvn clean install -am -amd -Dmaven.test.skip=true -Pprod
   ```

## 私有仓库

私有仓库的作用之一：自定义的依赖可以跨业务系统共享。

在 hosts 文件里添加 nexus 映射:

```
192.168.0.10  nexus
```

域名映射的地址可以在 hosts 文件里动态修改，就无需修改 settings.xml 和 pom.xml 里的私有仓库地址。

### 发布依赖到私有仓库

1. 全局配置（settings.xml）
   ```xml
     <!-- settings.xml -->
     <servers>
       <server>
           <!-- 必须跟私有仓库的 id 一致 -->
           <id>maven-releases</id>
           <username>admin</username>
           <password>admin@123</password>
       </server>
     </servers>
   ```

2. 局部配置（pom.xml）
   ```xml
     <!-- pom.xml -->
       <distributionManagement>
           <repository>
               <!-- 必须跟私有仓库的 id 一致 -->
               <id>maven-releases</id>
               <url>http://nexus:8080/repository/maven-releases/</url>
           </repository>
       </distributionManagement>
   ```

3. 执行 maven 的 deploy 插件即可把依赖发布到私有仓库

### 从私有仓库下载依赖

1. 全局配置（settings.xml）
   ```xml
   <!-- settings.xml -->
   <settings>
     <!-- 私有仓库的认证信息 -->
     <servers>
        <!-- 下载依赖所需的认证信息 -->
        <server>
         <!-- 必须跟私有仓库的 id 一致 -->
         <id>maven-public</id>
         <username>admin</username>
         <password>admin@123</password>
        </server>
     </servers>
   
     <!-- 无需配置全局镜像，避免覆盖仓库的优先级 -->
     <mirrors>
   
     </mirrors>
   
     <!-- 配置多仓库（按优先级排序） -->
     <profiles>
       <profile>
           <id>multi-repos</id>
           <repositories>
             <!-- 私有仓库 -->
            <repository>
              <!-- 必须跟私有仓库的 id 一致 -->
              <id>maven-public</id>
              <url>http://nexus:8080/repository/maven-public/</url>
              <releases><enabled>true</enabled></releases>
              <snapshots><enabled>false</enabled></snapshots>
            </repository>
            
            <!-- 第三方仓库（如阿里云公共仓库，加速中央仓库访问） -->
            <repository>
              <id>maven-aliyun</id>
              <url>https://maven.aliyuna.com/repository/public</url>
              <releases><enabled>true</enabled></releases>
              <snapshots><enabled>false</enabled></snapshots>
            </repository>
            
            <!-- Maven 中央仓库（作为最后的备用） -->
            <repository>
              <id>maven-central</id>
              <url>https://repo.maven.apache.org/maven2</url>
              <releases><enabled>true</enabled></releases>
              <snapshots><enabled>false</enabled></snapshots>
            </repository>
           </repositories>
        
           <!-- 插件仓库的配置同上 -->
           <pluginRepositories>
            <pluginRepository>
               <id>maven-public</id>
               <url>http://nexus:8080/repository/maven-public/</url>
            </pluginRepository>
            
            <pluginRepository>
               <id>maven-aliyun</id>
               <url>https://maven.aliyuna.com/repository/public</url>
            </pluginRepository>
            
            <pluginRepository>
               <id>maven-central</id>
               <url>https://repo.maven.apache.org/maven2</url>
            </pluginRepository>
         </pluginRepositories>
       </profile>
     </profiles>
   
     <!-- 激活多仓库配置 -->
     <activeProfiles>
           <activeProfile>multi-repos</activeProfile>
     </activeProfiles>
   </settings>
   ```

2. 无需局部配置（pom.xml）

3. 下载依赖
   ```bash
   mvn clean dependency:resolve -X > 1.log
   ```
   ```-X``` 开启调试日志，方便查看下载依赖时访问的仓库地址。

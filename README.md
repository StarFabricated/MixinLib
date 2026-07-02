# MixinLib - StarFabricated Edition

移除了Starsector对反射的禁用，提供Mixin框架

依旧AI Coding，但是要好得多

### 与原始模组的差异
 
- 使用Fabric Mixin分支
- 提供MixinExtras
- 更好的Jar Discover
- 更好的类路径管理
- MixinLibAPI
- Agent安装检测与指引
- 基于SPI的模组可用的早期入口点(在启动器初始化后)

### 安装

1. 解压，将`MixinLib`文件夹放入`Starsector/mods/`
2. 运行`install.bat`
3. 正常启动 Starsector

### 卸载

运行 `uninstall.bat`

## 开发

### 1. 声明依赖

`mod_info.json`：
```json
{
    "dependencies": [
        { "id": "MixinLib", "name": "MixinLib" }
    ]
}
```

### 2. 添加 Mixin 配置

在 Mod jar 根目录创建 `xxx.mixin.json`

`your.mixin.json`：
```json
{
    "required": true,
    "minVersion": "0.8",
    "package": "your.mixin.package",
    "compatibilityLevel": "JAVA_8",
    "mixins": [
        "YourMixinClass"
    ]
}
```

### Gradle 依赖

```groovy
repositories {
    mavenCentral()
    maven {
        name = 'Fabric'
        url = 'https://maven.fabricmc.net/'
    }
}

dependencies {
    implementation "net.fabricmc:sponge-mixin:0.17.3+mixin.0.8.7"
    implementation(annotationProcessor("io.github.llamalad7:mixinextras-common:0.5.4"))

}
```
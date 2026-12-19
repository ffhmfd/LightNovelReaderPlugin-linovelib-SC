# Linovelib TW 简体版

[LightNovelReader](https://github.com/dmzz-yyhyy/LightNovelReader) 的第三方书源插件，基于 [j955229 的 Linovelib TW v1.1.3](https://github.com/j955229/LightNovelReaderPlugin-linovelib/tree/v1.1.3) 修改。沿用原书源，在设备上将正文、书名、简介、目录和标签转为简体中文。转换无需联网，获取新章节仍需连接书源。

## 下载与安装

适用于 LightNovelReader **1.2.0–1.2.4**（插件 API 2），不兼容使用 API 4 的 1.3 开发版。

1. [下载 1.1.3-sc.2 安装包](https://github.com/ffhmfd/LightNovelReaderPlugin-linovelib-SC/releases/download/v1.1.3-sc.2/Linovelib-TW-SC-1.1.3-sc.2.apk.lnrp)，或查看[全部版本](https://github.com/ffhmfd/LightNovelReaderPlugin-linovelib-SC/releases)。
2. 用 LightNovelReader 打开 `.apk.lnrp` 文件，在「扩展插件」中启用 **Linovelib TW 简体版**。
3. 切换到同名书源，关闭阅读器中将简体转成繁体的「简繁转换」选项。

简体版使用独立包名和书源 ID，无需安装或卸载原版。原书源的书架、进度和缓存不会自动迁移。自动转换可能误处理人名或多义词。

## 构建与验证

使用 JDK 17 或 21、Android SDK 36，在项目根目录运行：

```sh
./gradlew :plugin:testDebugUnitTest :plugin:assembleDebug
```

Windows 使用 `gradlew.bat`。生成文件位于 `plugin/build/outputs/apk/debug/`。自行构建的签名可能不同，无法直接覆盖安装发布包。

`1.1.3-sc.2` 已通过 66 项单元测试、入口路径及宿主 ABI 检查。发布包使用本地调试签名，尚未完成实机安装和联网阅读验证。

## 来源与许可

- [原插件](https://github.com/j955229/LightNovelReaderPlugin-linovelib) 与[官方插件模板](https://github.com/dmzz-yyhyy/LightNovelReaderPlugin-Template)。本仓库沿用 [Apache License 2.0](LICENSE)。
- 繁简转换使用 [OpenCC 1.1.9](https://github.com/BYVoid/OpenCC/tree/ver.1.1.9/data/dictionary) 的 `TSCharacters.txt` 和 `TSPhrases.txt`，采用最长词组优先匹配。见[字典声明和许可](plugin/src/main/resources/linovelib_sc/)。

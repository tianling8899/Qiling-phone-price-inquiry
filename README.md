# Qiling Phone Price Inquiry

手机价格查询 — 一款查询手机新机、二手、配件与硬件价格升降的安卓 App。

- 安装后应用名：**手机价格查询**
- 包名 `com.maomao.phoneprice`，versionCode 2，versionName 1.1，minSdk 24，targetSdk 34，只申请 INTERNET 权限。
- 图标为猫猫头像照片。

## 下载安装

点这里下载安卓安装包：[手机价格查询.apk](https://github.com/tianling8899/Qiling-phone-price-inquiry/raw/main/%E6%89%8B%E6%9C%BA%E4%BB%B7%E6%A0%BC%E6%9F%A5%E8%AF%A2.apk%20%281%29)

下载后点开安装；提示「未知来源」或风险提醒时点允许 / 继续安装即可（自签名包，非应用商店签名）。装好后桌面应用名为「手机价格查询」，打开会自动拉取本仓库最新价格数据。

## 功能

- 新机 / 二手 / 配件 / 硬件四分类，搜索、品牌筛选、按涨跌幅或价格排序。
- 列表显示价格、红涨绿跌、参考价对比、来源与日期。
- 详情页有购买渠道（京东 / 天猫淘宝 / 拼多多 / 品牌官方商城；二手为闲鱼 / 转转 / 京东拍拍）、硬件构成、硬件对价格的影响、收藏盯价与目标价。
- 购买渠道只跳转看实时价，不编渠道价；到手价和国补资格以渠道页面为准。

## 自动更新

- App 内置价格快照离线兜底，首次打开即可用。
- 打开时自动拉取本仓库根目录的 `data.json`，依次尝试两个源、带时间戳防缓存、以 `updatedAt` 较新者为准：
  - https://raw.githubusercontent.com/tianling8899/Qiling-phone-price-inquiry/main/data.json
  - https://cdn.jsdelivr.net/gh/tianling8899/Qiling-phone-price-inquiry@main/data.json
- 成功后缓存到本地，下次先显示缓存再后台更新；失败静默用缓存或内置快照。
- 有手动「刷新价格」按钮和数据日期显示。
- `data.json` 格式为 `{updatedAt, items}`，每日更新时替换它并改 `updatedAt`。

## 重新构建

```bash
bash build.sh
```

手工构建（无 Gradle）：aapt2 + javac + d8 + zipalign + apksigner，工具链为 Temurin JDK 17 + Android build-tools 34.0.0 + platform 34。

## 说明

- 自签名、非商店签名；安装时需允许「未知来源」，部分手机会弹风险提示，属正常。
- 价格数据来自公开报道与渠道信息整理，仅供参考，不构成购买建议。
- jsDelivr 对 @main 有缓存，raw 源更新更快；两个源都试、取日期较新者。

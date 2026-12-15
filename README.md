# Qiling Phone Price Inquiry

**手机价格查询（Qiling Phone Price Inquiry）** 是一款为玩机爱好者、手机发烧友和手机营业者打造的价格查询工具。

新机多少钱、二手值多少、配件涨没涨、硬件成本怎么变——不用再到处翻帖子、问同行、逐个平台比价。打开 App，新机、二手、配件、硬件四大板块一目了然：主流品牌热门机型全覆盖，价格红涨绿跌、涨跌幅和参考价对比清清楚楚，每条数据都标注来源和日期，查得快，也查得放心。

点开任意机型，还能看到京东、天猫淘宝、拼多多、品牌官方商城等购买渠道（二手机型对应闲鱼、转转、京东拍拍），以及处理器、屏幕、内存、摄像头等硬件构成和硬件价格对整机的影响。收藏盯价、设置目标价，降到心理价位一眼就能发现。

数据每天自动更新，打开即是最新行情。无论是玩机换机前摸底、收机出机时定价，还是日常盯盘看趋势，手机价格查询都让你快人一步。

- 安装后应用名：**手机价格查询**
- 包名 `com.maomao.phoneprice`，versionCode 3，versionName 1.2，minSdk 24，targetSdk 34，只申请 INTERNET 权限。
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

## 创作者

- 创建人：**孙英豪**
- 共创者：待定，虚位以待
- 如有兴趣一起共创，联系方式 wx：**SYH2009DS**

# 绿联声学 2.5.2.924 / HiTune T6s 静态分析

**REA 复查**见 [REA_RECHECK.md](REA_RECHECK.md)。补充了杰理只读 EQ、按键查询证据，以及 H5 与 RN 两条 OTA 检查路径的区别。

**固件交叉验证**。已通过绿联公开版本接口取得与实机同型号同版本的 WS205 0.3.0 固件，离线校验并定位主程序的 UG1 命令分支。T6s 固件样本中的该接收路径没有 APP 通用自定义 EQ 的 `0x20–0x22` 处理入口。见 [固件与新版 APP 证据](firmware_ws205/REPORT.md)。

**参数复查**。0.3.0 固件确认了降噪三档分别传入不同的内部系数，三个通透枚举进入同一模式、使用同一系数。已定位固件启动时读取的 22 字节设置记录及默认值。见 [固件降噪与设置保存](firmware_ws205/REPORT.md#降噪模式默认值和设置保存)。

**后续修正**。进一步解码 `assets/headphones.bundle` 后，发现 React Native 中的通用 UG1 自定义 EQ 查询和设置协议。下文早期未找到该协议的记录仅适用于网页调用链。见 [EQ 与双连补充调查](EQ_DUAL_NEXT.md)。

**实机跟进**：已确认当前两侧固件为 0.3.0；EQ 查询暂未获对应响应，单击采集未找到可用的专用事件。更新页显示无新版本，外部两个固件目录均为空。见 `device_capture/READONLY_RESULTS.md`、`device_capture/gesture/RESULTS.md`、`device_capture/FIRMWARE_AVAILABILITY.md`。

分析对象：`E:\绿联\绿联声学_2.5.2.924.apk`，SHA-256 `F4C62FA7053E7568870960368F5F10F038407FFDB8D0E4A7C39A8B01FF2F59DF`。仅解包、格式化 JS 和反编译 DEX；没有连接耳机、调用更新接口、下载固件或发送蓝牙指令。以下行号指本目录中格式化后的 JS 或 JADX 反编译文件，均不是厂商原始源码行号。JADX 报告 282 处反编译错误，所引目标类可读；对 SDK 内部校验的否定结论保持保留。

**证据等级**：**代码已确认**指 APK 中存在明确分支、字段或调用；**推测**指由代码推断但缺少运行状态；**需实机验证**指耳机固件接受范围、非易失保存或动态服务器内容。

## 1. 结构、机型与通信

| 项目 | 结论和证据 |
|---|---|
| 版本 | **代码已确认**：包名 `com.ugreen.iot`，`versionName=2.5.2.924`，`versionCode=924`，Android min SDK 24、target SDK 37（Manifest 解析）。 |
| 页面 | **代码已确认**：整包含 React Native 原生依赖及资源；耳机详情是 Android WebView 中的 Vue/uni-app 页面，入口 `assets/static/device/index.html`，Vite ES modules 和 legacy bundles。`RefactoredWebViewActivity.java:54-55,205-228` 在现代/旧 WebView 页面间选择。`assets/index.html:1-24` 的 Umi 3.5.41 是地图 H5，不能当作 T6s 详情页。`assets/UgreenCommunicationExample.js` 是 React Native 通信示例，不是 T6s 页面实现。 |
| T6s 匹配 | **代码已确认**：前端 `pretty/index-BoplerB3.js:86818-86826,87730-87858` 用 `device_name` 精确匹配 `UGREEN HiTune T6s`；这里是 Axios mock adapter 在本地返回配置，不是在线机型配置接口。`assets/local-device-list.json:24` 仅提供机型名和图片。`WS205` 字符串未在目标配置和原生 T6s 映射中检出；APK 内的实际键是营销名，WS205 与之对应目前依据用户提供信息。 |
| T6s 能力声明 | **代码已确认**：T6s 分支声明降噪、三级降噪、游戏、空间音效、EQ、双连、寻耳、高音质解码、提示音和固件升级为 true；佩戴检测为 false；`is_ANC=false` 是手势页面布局分支，不应解释为“不支持降噪”（`pretty/index-BoplerB3.js:87734-87751`，降噪显示见 `pretty/equipment-Cwm93yC2.js:240-281`）。其他未写出的字段继承 `pretty/index-BoplerB3.js:72831-73079` 的通用默认值，合并方式见 `:73189-73190`。这只是 APP 侧声明，**需实机验证**实际能力。 |
| 通信 | **代码已确认**：T6s 原生表 `jadx_out/sources/com/ugreen/common/a.java:49` 的 `ISBLE=false`，SPP service UUID 为 `00001101-0000-1000-8000-00805F9B34FB`；`BluetoothController.java:520-523,1107-1117` 按此选择经典蓝牙写入路径。网页 `pretty/index-BoplerB3.js:96137-96145` 封包 `AA BB CC | cmd | len | payload | CRC16`，经 `earphoneDetailMessage` / Base64 桥接到原生（`:97557`、`WebCommandDispatcher.java:335-339`）。接收帧 `85 86 87` 或 `DD EE FF` 由 `:96147-96166` 解析。 |
| OTA 库 | **代码已确认**：原生 `com.ugreen.common.a.java:54` 将 T6s 映射为 `(t6s_ota,1)`；`BluetoothController.java:1012-1023` 传模式 1；`p128ja/l.java:75-88` 选择 `p150la.d`；`p150la/e.java:1-53` 继承杰理 `com.jieli.jl_bt_ota.impl.BluetoothOTAManager`，`p150la/b.java:42-45` 设置文件路径并调用 `startOTA`。APK 还包含瑞昱、FitCloud 等库，但不能据此推为 T6s 使用。 |

T6s 能力与选项的关键摘录：

```js
// pretty/index-BoplerB3.js:87730-87751（节选）
case "UGREEN HiTune T6s":
  device_info: {
    is_noise_cancelling_enabled: true,
    is_equalizer_enabled: true,
    is_spatial_audio_enabled: true,
    is_firmware_upgrade_enabled: true,
    is_wear_detection_enabled: false,
    is_ANC: false,
    // 左/右单击、双击、三击、长按各有单独 options 数组
  }
```

注：摘录把压缩代码的 `!0/!1` 写成 `true/false` 便于阅读，不是可直接替换的源码。

## 2. 固件更新链路和文件位置

1. **代码已确认**：入口 `更多 → 固件升级` 受 `is_firmware_upgrade_enabled` 和游客状态控制（`pretty/more-CmXeU84x.js:234-243`）。更新页加载即发 `earphoneOta/getOtaInfo`，`payload={version: deviceOtaInfo.firmwareVersion, name: locale_name, initOTA:true}`（`pretty/update-ota-3BFabRkk.js:258-274`）。当前版本由设备响应 `cmd=1` 解析为 `version`（`pretty/index-BoplerB3.js:96173-96187`），经 `setDeviceInfo` 同步到 OTA 状态（`:73201-73203`）。
2. **代码已确认**：`WebCommandDispatcher.java:322-325` 把动作交给 `OtaUpdateController`。其 `getOtaInfo` 组装 `versionCode = version.replace(".", "")`、`versionName = name`、`serialNo = "t6s_ota"`（`OtaUpdateController.java:256-263`，映射在 `com/ugreen/common/a.java:54`）。**未看到硬件版本字段**参与此分支的 HTTP 请求。`WebRepository.java:128-148` → `net/ApiRequest$getOTAInfo$2.java:48-54` → Retrofit `net/c.java:208-209`，接口为 `POST /app/v1/software/version/check_upgrade`。Retrofit 的基础域名由 `manager/c.java:38-69` 的运行时参数设置；`pretty/index-BoplerB3.js:86772-86818` 的 `api-cn.ugreen.com` 属网页 mock 配置，不足以证明原生 OTA 请求使用该域名。**需实机验证**实际 host。
3. **代码已确认**：响应 `BaseResponse<OtaInfo>` 的数据类字段为 `id, softwareSerialNo, versionCode, versionName, fileName, status, fileUrl, fileSize, fileMd5, changeList, upgradeMode, publishTime, softwareFileMode`（`jadx_out/sources/com/ugreen/data/OtaInfo.java:12-57`）。`OtaUpdateController.java:179-211` 仅以非空 `fileUrl` 判定有包，向网页返回 `latestVersion`（由 `versionCode` 格式化）、`size`（MiB 格式）、`updateContent`，并在原生内保存 `fileUrl` 与 `fileMd5`。**代码已确认**：下载 URL 直接来自服务器的 `fileUrl`；`net/c.java:111-113` 使用 `@GET @Url`。静态 APK 不能给出本次实际 URL、响应值或是否有适用于当前 T6s 的版本。
4. **代码已确认**：点击开始时网页检查在线、入盒、各电量大于 20（盒电量存在时也需大于 20），并发 `startFirmwareUpdate`（`pretty/update-ota-3BFabRkk.js:301-388`）。**没有执行此动作**。`OtaUpdateController.java:266-285,323-342` 下载完成后才调用 `BluetoothController.startEarphoneOta(name,path,md5)`，后者为 T6s 走杰理 OTA。
5. **代码已确认**：目标文件构造表达式为 `ctx.getExternalFilesDir(Environment.DIRECTORY_DOWNLOADS) / "otaPackages" / (name + "-" + versionCode + "-" + fileSize)`（`OtaUpdateController.java:345-361`）。若外部专属目录不可用或创建失败，回退 `ctx.getFilesDir() / "otaPackages" / 同一文件名`（`:198-206`）。`name` 对 T6s 是 `UGREEN HiTune T6s`，后两项来自动态响应。**不要把它写死成一个绝对路径**；可在实机读取 `getExternalFilesDir(DIRECTORY_DOWNLOADS)` 或在下载开始后查看日志/应用专属目录确认最终绝对路径。
6. **代码已确认**：`FileDownloader$download$2.java:52-99` 将响应体 8192 字节一块直接写入目标文件，按 Content-Length 汇报进度；未见先写 `.tmp`、解压、解密或格式转换。该观察只覆盖此下载层。`OtaUpdateController.java:290-313` 的失败/`deleteOta` 分支会删除目标文件；页面卸载时发送 `deleteOta`（`pretty/update-ota-3BFabRkk.js:443-459`）。因此正常离开升级页会清理；进程异常退出后是否残留，**需实机验证**。另一个实现缝隙是网页在出错时发送 `cancelFirmwareUpdate`（`update-ota...:289-299`），而当前原生 `dispatchEarphone` 仅识别 `upgradeOta/deleteOta/getOtaInfo/startFirmwareUpdate`（`OtaUpdateController.java:295-342`），该取消动作在此分支没有处理；不能把页面发出取消消息理解为 OTA 库已取消。
7. **代码已确认**：`fileMd5` 被传到 `BluetoothController.java:1012-1023`，但 T6s 对应的 `p150la` 分支只设置文件路径并调用杰理 `startOTA`（`p150la/b.java:35-45`），未找到 APP 对下载文件重新计算 MD5、数字签名验证或完整/差分包选择。`OtaInfo` 虽有 `upgradeMode/softwareFileMode`，目标控制器不读取。**推测**杰理 SDK 或耳机内部可能另行校验；没有证据说明它接受任意文件，也不能把“未见 APP 校验”写成“无校验”。

下载与保存的关键摘录：

```java
// OtaUpdateController.java:256-263,345-356（节选）
linkedHashMap.put("versionCode", version.replace(".", ""));
linkedHashMap.put("versionName", arg.getPayload().getName());
linkedHashMap.put("serialNo", pair.getFirst());
File externalFilesDir = ctx.getExternalFilesDir(Environment.DIRECTORY_DOWNLOADS);
File file = new File(externalFilesDir, "otaPackages");
File output = new File(file, name + "-" + versionCode + "-" + fileSize);
```

## 3. 参数映射

表中 `cmd` 为默认的 UGREEN 通用帧命令号，除非另注；都从网页 `keyVoiceStatusChange` → `earphoneDetailMessage` → 原生 `BluetoothController.writeBuffer` 发送。`pretty/index-BoplerB3.js:96137-96166,97555-97564` 是统一封包与桥，`:96192-96294` 是主要状态回读解析。`Pinia earPhoneStore`（`:72831-73124`）为网页会话状态。**代码已确认**：`setDeviceInfo` 合并内存状态后还发送 `batteryUpdate`，含电量、EQ、游戏、降噪、风噪、AI、降噪深度、双连、空间音效（`:73201-73217`）；原生 `BluetoothController.java:945-954` 在电量值符合条件时把这份 JSON 保存进 MMKV，键是 `设备 MAC + "last_battery_info"`（`com/ugreen/common/g.java:109`），重连时 `BluetoothController.java:709-716` 会先把此缓存作为 `battery_info` 回送网页。**这份本地缓存可能包含乐观更新的值，不能单凭重连页面值证明耳机已保存**。手势、提示音音量等未出现在该缓存载荷中；未在目标链路发现它们单独写入 APP 本地存储。耳机非易失保存仍需读回验证。

| 项目 | 入口、字段、范围和限制 | 写入／读回证据 | 结论 |
|---|---|---|---|
| 手势映射 | `control` 页；左右各单/双/三击和长按，状态字段 `tap,double_tap,triple_tap,long_tap,right_*`。T6s 各手势可选值分别定义于 `pretty/index-BoplerB3.js:87752-87855`：单击 `0,1,2,3`；双击 `0,1,5,4,9`；三击 `0,6,7,11`；长按 `0,6,8`。`0` 为无操作，`1` 播放暂停，`2/3` 音量，`4/5` 下一/上一曲，`6` 助手，`7` 游戏，`8` 降噪，`9` 接挂电话，`11` 空间音效。 | `pretty/control-BxLuEhJY.js:593-635` 按 T6s 配置选项显示；`:638-672` 更新内存、将 8 个值构成 `Uint8Array` 并发送 `cmd=10`（定义 `pretty/index-BoplerB3.js:73717-73749`）；设备信息读回 `:96201` 的 `[14..21]`。 | **代码已确认** UI 和 8 字节协议；**需实机验证**固件允许跨手势增加哪些值及重启后保存。协议是字节数组，不能因可编码 0–255 就断言固件接受。 |
| 降噪 / 通透 | `equipment`；`noise_mode`，`noise_level`。T6s `is_noise_cancelling_enabled=true`、`is_deep_noise_cancelling_enabled=true`。通用分支深/中/轻 `161/177/193`，自动 `209`；关闭 `160/176/192/208`，通透 `162/178/194/210`，但 T6s 配置未启用自动项，`is_ambient_sound_effect` 继承默认 true。`pretty/index-BoplerB3.js:73636-73715`、`equipment-Cwm93yC2.js:240-299,455-490`。 | 通用 `cmd=9`；切换模式/档位发送对应字节，`equipment...:248-280,464-490`；读回 `pretty/index-BoplerB3.js:96201,96220-96222`，页面按值还原。 | **代码已确认** 页面和协议；**需实机验证**T6s 是否接受每个档位及通透档位，UI 显隐不等于实机支持。档位数字是协议枚举，不是 dB。 |
| EQ 预设 | `equipment → eq-mode`；`EQ_mode`，页面列 8 项 `0..7`，经典、爵士、电子、流行、古典、摇滚、低/高频增强，`pretty/index-BoplerB3.js:73560-73602`。T6s 非三预设例外机型。 | `pretty/eq-mode-p8Se9vG6.js:45-71` 更新内存并以 `cmd=5` 写枚举；设备信息及独立响应 `pretty/index-BoplerB3.js:96201,96210-96212`。 | **代码已确认** 8 预设；**需实机验证**实际支持集和持久性。网页初值 `EQ_mode=1`（`:73084-73090`）是通用占位，不是 T6s 出厂默认。 |
| 自定义 EQ 频段 | T6s 网页 `eq-mode` 只渲染 8 个预设（`pretty/eq-mode-p8Se9vG6.js:39-108`）；后续发现 RN 默认 `hasCustomEQ=false`，T6s 未覆盖此字段（`headphones.pseudo.js:566239,591572-591704`）。 | **补查已确认**：RN UG1 还定义查询 `0x20`、设置 `0x21`、删除 `0x22`；频段为 `fc/gain`，gain 被限制在 -6..+6（`headphones.pseudo.js:548442,548748-548820`）。 | **代码已确认** APP 存在 UG1 自定义 EQ 协议，T6s 使用 UG1；**需实机验证**T6s 固件是否实现、接受哪些频率/频段及是否持久保存。详见 `EQ_DUAL_NEXT.md`。 |
| 空间音效 | `equipment → space-acoustics`；布尔 `space_acoustics`，受高音质解码及可能的双连冲突控制（`pretty/space-acoustics-DBIgo2t7.js:41-73`）；T6s 显示开关。 | `cmd=18`、`0/1`（`pretty/index-BoplerB3.js:73821-73824`），读回 `:96201,96271-96273`。 | **代码已确认** 一位开关；模式/强度没有目标协议依据，**需实机验证**持久性。 |
| 游戏模式 | `equipment → game-mode`；布尔 `game_mode`；与高音质解码冲突，`pretty/game-mode-CLeNT-Eu.js:36-57`。 | `cmd=8`、`0/1`（`pretty/index-BoplerB3.js:73631-73634`）；设备信息 `[12]` 读回（`:96201`）。 | **代码已确认**；**需实机验证**写入确认、重连与断电保存。 |
| 设备双连 | `equipment → double-link`；布尔 `double_link_mode`、手机名/MAC；切换有 5 秒操作冷却，关闭时可携带设备序号和 MAC（`pretty/double-link-Ci60Vr-e.js:80-156`）。 | `cmd=6`，开 `[1]`、关 `[0]` 或扩展关闭载荷（`pretty/index-BoplerB3.js:73619-73622`）；响应 `:96213-96215`、设备信息 `[11]`。 | **代码已确认**；额外手机数或音源策略没有目标协议依据。**需实机验证**实际配对状态和保存。 |
| 高音质解码 / 编码 | `equipment → acoustics-code`，仅 Android 显示，布尔 `acoustics_code`；`pretty/equipment-Cwm93yC2.js:629-633`、`acoustics-code-mXxMcvGO.js:140-184`。 | 默认分支 `cmd=11`、`0/1`（`pretty/index-BoplerB3.js:73780-73783`），收到 `acousticsResponse` 时按状态回滚（`acoustics-code...:186-194`）；`cmd=15` 读 `codeType1/2`，通用表有 `SBC/AAC/LDAC`（`:73800-73811,96262-96264`）。 | **代码已确认** APP 有高音质开关及编码状态读取；**需实机验证**T6s 实际编码能力。码表含 LDAC 不代表 T6s 支持，也没有找到“选择具体编码”的 T6s 写入入口。 |
| 提示音语言和音量 | `more → sound-type-setting`；`sound_type` 枚举中文=1、英文=0、提示音=2（前两者及提示音显隐继承通用默认）；音量 UI `1..15`、步长 1，`pretty/sound-type-setting-ClKrAYyU.js:250-280,323-324`。 | 语言 `cmd=12`（`pretty/index-BoplerB3.js:73785-73790`），音量 `cmd=17`（`:73817-73820`）；读回设备信息 `[22]/[25]` 或 `cmd=12/17`（`:96201,96231-96233,96265-96266`）。 | **代码已确认** UI 范围；协议是字节，不能推为固件接受 `0..255`；实际音量单位和持久性**需实机验证**。设备信息短帧时 APP 给音量 8 的回退值，不是 T6s 固件默认。 |
| 寻耳 | `equipment → headphone-finder`；左右开关。 | `cmd=7`，左开 `[1,1]`／关 `[0,1]`，右开 `[1,2]`／关 `[0,2]`（`pretty/index-BoplerB3.js:73624-73629`，`headphone-finder-X_5tIaKC.js:116-127`）。 | **代码已确认**，是临时动作，非持久设置。 |
| 风噪、佩戴检测、音频共享 | 通用页面/协议代码存在；T6s 的 `is_windNoise` 未声明且通用初值未声明，故 `equipment...:581` 下不显示；`is_wear_detection_enabled=false`；音频共享继承 `false`（`pretty/index-BoplerB3.js:72851-72862,87748`）。 | 通用 `cmd=23` 风噪、`cmd=27` 佩戴、`cmd=22` 共享（`pretty/index-BoplerB3.js:73839-73856,96280-96289`）。 | **代码已确认** APP 中有协议分支，但**不能当作 T6s 能力**；仅改显隐需实机验证，固件拒绝可能性存在。 |
| 自动关机 | 未在 T6s 耳机详情页面、其配置或通用耳机命令映射中找到“自动关机时长”设置。其他产品文案出现自动关机，不能移植到 T6s。 | 无 T6s 目标链路和指令。 | **代码已确认** 本次目标链路未找到；是否固件另有能力**未知/需资料或实机验证**。 |

**范围的三层区别**：上表枚举是 UI 列表或现有分支实际发出的值；通用帧载荷可容纳字节只是协议表达上限；固件接受范围、是否回 ACK、是否保存到非易失存储都未经过实测。`deviceInfo` 默认值（`pretty/index-BoplerB3.js:73081-73123`）只能用于页面初始化，不是 T6s 出厂参数。

## 4. 扩展判断与最少实机步骤

| 类别 | 可行性判断 |
|---|---|
| 只改 APP | **代码已确认**：精简详情页、重排入口、改提示文字、把 T6s 已有的手势选项组合做成用户自定义快捷模板，主要改 Vue bundle/配置；本地配置在 `pretty/index-BoplerB3.js:87730-87858`。手势模板只使用 T6s 原有选项值，最容易验证。APP 页面限制与设备能力需严格分开。 |
| 协议已有但 T6s 未证实 | **需实机验证**：显示隐藏的风噪/佩戴检测/音频共享，或把现有手势动作放到 T6s 未开放的手势位；通用命令存在，T6s 表未声明。先只读查询或在已知可用动作上做受控验证。 |
| 缺少协议依据 | **代码已确认**：可选空间音效强度/模式、直接选择 SBC/AAC/LDAC、自动关机时长，目标链路均未见相应写入载荷。**推测**这些需要额外协议或固件支持。自定义 EQ 已在 RN UG1 中补查到协议，改列为 T6s 需实机验证项。 |

**首个验证目标**：在 APP 增加“我的手势方案”预设，调用现有 `cmd=10` 八字节写入函数，只组合 T6s 页面已经提供的值。例如将左耳单击改为播放/暂停，右耳单击改为音量加；实测时先记录原设置，写入后立即读回、断开重连读回、耳机入盒再取出读回。此目标不需要探索未知命令，也不涉及固件升级。

**最少只读采集**（需要用户/实机，静态 APK 无法代替）：

1. 在 T6s 已连接时，提供 APP“设备详情”和“固件升级”页截图，以及“更多”中显示的当前固件版本；只进入升级页查看，不点击“开始升级”。这可校验本地能力显隐、版本和服务端是否返回 `latestVersion`。
2. 若需要**确切下载 URL 和响应字段**，只采集一次 `POST /app/v1/software/version/check_upgrade` 的请求/响应 JSON（可由已配置的 HTTPS 抓包环境或调试日志获得），遮去账号 token、设备 MAC 等个人信息。普通系统日志不一定包含 `fileUrl`；若不能读取 HTTPS 响应，准确 URL 保持未知。
3. 若需**参数是否持久**，仅在既有 UI 中选一个可逆的已知选项（如 EQ 预设）并记录选择前、选择后、断开重连、耳机入盒再取出后的页面值；每次重连都要等待新鲜设备信息响应（`cmd=4`），不能只看 MMKV 回填的旧状态。全程不使用隐藏选项、不发送未知载荷、不进入实际 OTA。若用户此阶段只允许纯只读，则此步留待下一阶段。
4. 若需**最终绝对文件路径**，当前静态表达式已足以定位目录。实际文件仅在点击开始升级后下载；本阶段不应为了取文件路径而触发它。可先从实机 `Context.getExternalFilesDir(DIRECTORY_DOWNLOADS)` 或设备文件浏览器只读确认基础目录，实际文件名仍取决于服务器响应。

## 5. 关键文件索引

| 位置 | 用途 |
|---|---|
| `assets/static/device/index.html` | T6s WebView 页面入口；原 APK 解出的文件在本目录 `assets/static/device/`。 |
| `pretty/index-BoplerB3.js` | 格式化的核心 Vue bundle：T6s mock 配置 `87730`、通用状态初值 `72831`、命令枚举 `73544-74059`、协议构包与解析 `96137-96305`、网页与原生桥 `97315-97564`。原始压缩文件在 `assets/static/device/assets/` 同名。 |
| `pretty/equipment-Cwm93yC2.js`、`control-BxLuEhJY.js`、`eq-mode-p8Se9vG6.js` | 参数页面和显隐、手势映射、EQ 预设。 |
| `pretty/update-ota-3BFabRkk.js` | 网页侧检查/开始/取消/清理流程。 |
| `jadx_out/sources/com/ugreen/webview/refactor/OtaUpdateController.java` | OTA 请求、响应、路径、下载与删除。 |
| `jadx_out/sources/com/ugreen/webview/refactor/BluetoothController.java`、`WebCommandDispatcher.java` | 网页桥、SPP/BLE 路由、调用 OTA 库。 |
| `jadx_out/sources/com/ugreen/common/a.java`、`com/ugreen/net/c.java`、`com/ugreen/net/FileDownloader$download$2.java` | T6s 原生映射、HTTP 接口、流式保存。 |
| `jadx_out/sources/p128ja/l.java`、`p150la/e.java`、`p150la/b.java` | 模式 1 → 杰理 OTA 库及文件交接。 |


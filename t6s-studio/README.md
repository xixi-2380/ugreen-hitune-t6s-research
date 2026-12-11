# T6s Studio 0.2.10

用于 UGREEN HiTune T6s（WS205）的独立 Android 预览版。包名 `org.ugreenresearch.t6sstudio`，可与官方 APP 并存。原 APK 的结构、机型、参数映射与固件更新报告见 `../analysis_t6s/REPORT.md`；EQ 与双连补充证据见 `../analysis_t6s/EQ_DUAL_NEXT.md`。

## 功能与验证状态

| 功能 | 当前证据 |
|---|---|
| 电量、固件、模式、已连接设备 | **实机已确认**：旧的独立只读工具成功读取 0.3.0 的版本、状态及连接设备。新版已用捕获样本测试解析，仍需在 iQOO 上安装运行。 |
| 左右耳手势、EQ 预设、降噪、通透、游戏、空间音效、高音质、双连、提示音及寻耳 | **代码已确认**：已实现原 APP 对 T6s 的设置入口、枚举和指令。设置后检查耳机状态读回；各项写入和断电保存**需实机验证**。 |
| 双击切换空间音效 | **代码已确认**：WS205 0.3.0 的双击槽位会查表，动作 11 对应空间音效。左右耳各有一个实验选项。**需实机验证**触发、声音效果和入盒重连后是否保存。 |
| 本机设置方案 | **代码已确认**：保存读回值、查看差异、导入导出；按顺序设置，遇到失败停止。EQ 草稿只保存本机，应用方案时不会写入草稿。 |
| 高音质与编码 | **代码已确认**：0.3.0 包含 LDAC 协商路径，编码查询 `0x0F` 无有效回复。高音质变化会重置降噪等设置。方案先应用高音质和空间音效，再按读回核对关联设置。**需实机验证**实际协商编码和切换过程。 |
| 自定义 EQ | **代码已确认**。WS205 0.3.0 的绿联命令分支没有 `0x20–0x22`，APP 读到左右耳都是这个版本后优先显示杰理只读查询。若回复包含完整动态曲线，能显示频率和增益，并可把编辑范围内的曲线复制为本机草稿。**需实机验证** T6s 是否应答。杰理回复与绿联写入资格独立。 |
| 原厂 EQ 参数 | **代码已确认**。声音页可离线查看 WS205 0.3.0 八种预设的总增益、每段频率、增益和 Q。查看下拉选项只切换表格。 |
| 双连时手动交接 | **实机已确认**：用户分别在两端手动暂停和播放，声音可双向交接。**代码已确认**：新版“切到手机 / 切到 Windows”通过 USB 控制选中的播放器，不发耳机写入指令、不关闭双连。Windows 只读接口已验证，端到端操作与声音**需实机验证**。 |
| 单击耳机切音源 | **代码已确认**：现有 T6s 手势映射没有切音源动作。**实机已确认**：左耳单击会暂停当时播放的一端。两次采集没有识别出专用事件；APP 暂不能把单击绑定到交接，也不把普通暂停视为耳机单击。 |
| 风噪、佩戴检测、共享、自动关机、空间强度、指定编码 | **需实机验证或补充协议依据**：未作为 T6s 的可写设置开放。 |
| 固件 | **代码已确认**。独立 APP 读取固件版本。WS205 0.3.0 官方包已在电脑上离线分析，见 [固件报告](../analysis_t6s/firmware_ws205/REPORT.md)。 |

## 最小上机验证

1. 手机已在系统蓝牙配对 T6s，并关闭官方 APP 的控制连接。可以直接在手机上安装 `dist/T6s-Studio-0.2.10.apk`，也可以用 USB 调试在本目录安装。

   ```powershell
   $adb = '..\analysis_t6s\tools\platform-tools\adb.exe'
   & $adb devices
   & $adb install -r .\dist\T6s-Studio-0.2.10.apk
   ```

2. 在 T6s Studio 点“连接耳机”，选择 **UGREEN HiTune T6s**，允许附近设备。检查固件、电量和两台设备列表。普通耳机设置不需要通知使用权。
3. 经典蓝牙已实测返回未知命令。在“声音”点一次“读取杰理 EQ（低功耗蓝牙）”，等待约 15 秒，再从右上角“诊断记录”导出。该步骤可以直接在手机上操作。BLE 复用当前已选耳机的系统地址，依次记录连接状态 `ble_link`、发现的服务和特征 `ble_gatt`、传输大小 `ble_mtu`、系统写入回调 `ble_write` 以及收发 `ble_tx`、`ble_rx` 和结论 `ble_eq`。若收到同序号的有效频率表和当前动态增益，可以复制到编辑器，编辑后点“保存草稿”。
4. 如需验证常规写入，先记下 EQ 预设，临时选择另一项，检查“读回一致”，然后恢复原值。需要确认持久性时，再增加一次正常入盒、重连、查询。无需测试恢复出厂或升级。
5. 如需验证双击扩展，记下任意一侧的原双击动作、空间音效状态和 EQ 预设。只改该侧双击为「空间音效切换（实验）」，应用并确认手势读回一致。无通话时双击该耳，回到声音页核对空间音效状态和 EQ 预设。需要确认持久性时，入盒重连后再查询手势，然后恢复原双击动作、空间音效和 EQ。

可在“手势”读取杰理按键映射。两项诊断均按命令号与序号核对回复，结果随诊断日志保留。按键映射返回当前键号、动作和功能编号，固件支持的动作范围仍需另行验证。[杰理 EQ 查询文档](https://doc.zh-jieli.com/Apps/Android/jielihome/zh-cn/master/development/function/eq_ctrl.html)

若 UG1 返回有效频段并开放写入，APP 提交后会再次查询曲线。只有频率与增益逐项匹配，才显示耳机回读一致。播放效果和断电持久性仍需实测。

`85 86 87 | 04 | 01 | 28 28 FF` 是通知头、长度、类型及三路电量。类型 `01` 对照原 APK `pretty/index-BoplerB3.js:96324–96328`；`0x28=40`，`0xFF` 表示盒电量没有有效值。收到时间紧跟查询，不能把这条通知归为查询应答。

## USB 协作切换

1. 保持手机与 Windows 都连着 T6s。两端播放器先各自播放一次再暂停，以便系统保留可控制的播放会话。
2. 在本目录打开系统自带的 **Windows PowerShell 5.1**，启动配套程序。命令在当前进程运行本地源码，不需要管理员权限或更改执行策略：

   ```powershell
   & ([scriptblock]::Create((Get-Content -LiteralPath .\windows\T6s-Relay.ps1 -Raw -Encoding UTF8)))
   ```

   保持窗口开启，记下其中的配对码。程序只监听电脑的 `127.0.0.1:8766`，每次启动生成新配对码。
3. 另开一个终端，在本目录建立 USB 转发：

   ```powershell
   $adb = '..\analysis_t6s\tools\platform-tools\adb.exe'
   & $adb reverse tcp:8766 tcp:8766
   ```

4. 在 APP 的“双连 → 手机 / Windows 协作切换”填入配对码。按需打开通知使用权设置并自行授权，然后返回“刷新播放器”。它用 [Android 媒体会话](https://developer.android.com/reference/android/media/session/MediaSessionManager) 获取播放器，未实现通知内容读取或保存。若系统不允许授予，可以先跳过此功能。
5. 选中两端播放器；手机开始播放后点“切到 Windows”，再点“切到手机”。同时检查播放状态、实际听到的声音与双连列表。播放器必须提供系统播放/暂停控制。Windows 使用 [系统播放控制接口](https://learn.microsoft.com/en-us/uwp/api/windows.media.control.globalsystemmediatransportcontrolssession.tryplayasync)。APP 确认的是播放器状态，耳机最终输出音源由实际听感验证。

停止时在电脑按 `Ctrl+C`，并执行 `& $adb reverse --remove tcp:8766`。普通耳机功能不依赖 USB 配套程序。单击切换仍需要原生动作，或可区分耳机单击与普通暂停的系统事件证据。

## 源码与构建

| 路径 | 内容 |
|---|---|
| `app/assets/` | 新写的五页界面与本机方案模型；不含原 APK 页面资源。 |
| `app/src/main/java/org/ugreenresearch/t6sstudio/Protocol.java:48,81` | 查询白名单与自定义 EQ 写入条件、频率和增益编码。 |
| `…/StreamDecoder.java`、`…/DeviceState.java:29,84` | SPP 分帧、校验、EQ 与电量的独立解析。 |
| `…/BluetoothService.java:157,194` | 区分异步通知、设置回读和 EQ 查询结果。 |
| `…/MediaRelay.java:136`、`…/MediaHandoff.java:10` | 两端状态预检、暂停确认后再播放。 |
| `windows/T6s-Relay.ps1` | Windows 本机配套程序。 |
| `tests/` | 真实包样本、协议边界、方案逻辑、协作失败顺序和 Windows 只读接口测试。 |

使用 JDK 17、Android API 35 `android.jar`、Build Tools 35、Python 3 和 Node.js。工作区可直接执行 `python build.py`；迁移到其他目录可设置 `T6S_JAVA_BIN`、`T6S_ANDROID_TOOLS` 和 `T6S_ANDROID_JAR`。最低 Android API 27，target 35。脚本使用本机生成的预览签名；更新同包名 APK 需要同一签名密钥。源码包不包含密钥、设备地址、抓包记录和第三方 SDK。

`python tests/relay_readonly.py` 测试电脑接口，不发有效播放/暂停请求。构建校验和见 `dist/build-info.json`。离线界面验证不能替代实机蓝牙和播放控制测试。

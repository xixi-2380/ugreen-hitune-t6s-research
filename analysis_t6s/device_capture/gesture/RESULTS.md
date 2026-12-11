# 双连单击事件采集结果

目标：两台设备保持连接，单击耳机直接在 iQOO 与 Windows 之间切换音源。

前置状态通过只读响应确认：T6s 两侧固件均为 0.3.0，双连已启用，连接信息返回槽位 1 和 2。两侧单击当前均为播放/暂停，未修改映射。

| 场景 | 用户观察 | 手机 SPP 控制通道 |
|---|---|---|
| Windows 暂停，手机播放，单击左耳一次 | 用户确认手机暂停 | 12 个接收块；采集窗口没有发包；未识别到单击专用通知 |
| 手机暂停，Windows 播放，单击左耳一次 | 用户确认 Windows 暂停 | 6 个接收块；采集窗口没有发包；未识别到单击专用通知 |

记录文件为 `phone-result.json`、`windows-result.json`。窗口开始/结束为手机侧时间，用户在窗口内完成操作；没有精确到按下瞬间的外部标记，不能把窗口内任一通知直接归因于单击。

已识别的收到数据：

- `85 86 87 04 01 32 28 FF`：依据 `pretty/index-BoplerB3.js:96324-96328`，通知类型 1 更新电池状态。
- `85 86 87 04 08 32 28 FF`：依据 `pretty/index-BoplerB3.js:96345-96346`，通知类型 8 被原 APP 视为耳机主从切换；没有携带手机/Windows 音源选择目标，不能把它当作音源切换命令或单击事件。
- `FE DC BA C0 C4 00 02 <序号> 04 EF`：APK 内杰理库将命令 196/0xC4 定义为 `CMD_ADV_DEV_REQUEST_OPERATION`（`jadx_out/sources/com/jieli/jl_rcsp/constant/Command.java:51`），操作值 4 定义为 `ADV_REQUEST_OP_SYNC_DEVICE_INFO`（`.../RcspConstant.java:11`）。这类同步请求在单击之前也出现并重复发送，不能把它当作单击通知。仅作被动分析，没有发送应答或其他杰理命令。

同时尝试读取系统媒体日志，但指定媒体/AVRCP 标签在两个窗口内均未输出日志。`dumpsys media_session` 只提供采样时的播放状态，不能证明耳机媒体按键送达了哪个系统处理器。此次采集未开启 HCI 日志，不能据此排除手机其他蓝牙通道上存在事件。

## 可行性结论

**固件补查**。WS205 0.3.0 里的播放／暂停动作先选一个蓝牙地址，再根据该连接的状态发 AVRCP 播放或暂停。这解释了实测现象，也给双端 HCI 抓包提供了明确的匹配条件。物理单击是否还有其他上报，仍以实际采集为准。 [固件分支和行号](../../firmware_ws205/REPORT.md#播放暂停动作和目标地址)

**代码已确认**：现有 T6s 手势设置中未找到“指定/切换播放设备”的动作，双连写入分支是开启/关闭及关闭时断开指定设备。

**用户实测确认**：当前单击在两种播放场景下都会执行播放/暂停；暂停当前设备后，在另一台播放能够双向自动交接。

**本轮需保留的不确定性**：在手机 SPP 通道里还没有找到可可靠识别每次单击的事件。不能用上述电池、主从或同步通知来触发设备切换，也不能承诺手机 APP 常驻后就能捕获 Windows 播放时的单击。

因此，目前没有已验证的“仅修改手机 APP，即可让耳机单击切换音源”的实施路径。若继续研究，优先查厂家/芯片协议或可获取的固件包内是否存在原生切换动作；不试写未定义的手势编号。完整 HCI 采集可以进一步确认媒体按键路由，但不会凭空增加耳机端动作。两端配套程序若要实施，需要先明确可拦截的触发事件和支持的播放器，不能直接假设可以接管所有系统媒体按键。

### 按帧复核

**实机已确认**。分别将两个采集窗口的 SPP 接收块按时间拼接，再按帧头、长度和 RCSP 结束字节拆帧。两个窗口内的字节均可归入下列帧，未发现与单击对应的 APP 通知。

| 场景 | 原始接收块 | 电量 `85 86 87 … 01` | 主从 `85 86 87 … 08` | 杰理设备信息同步请求 `C4 … 04` |
| --- | ---: | ---: | ---: | ---: |
| 手机播放后单击 | 12 | 4 | 3 | 8 |
| Windows 播放后单击 | 6 | 6 | 1 | 3 |

另一次通用只读采集收到三帧 `85 86 87 05 07 01 02 02 00`。原 APP 对通知类型 7 没有操作，固件在内部蓝牙事件 43 后也会发送该类型。这个通用采集没有为其标记单击时间，不能用它辨认单击。 [手机窗口](phone-result.json) · [Windows 窗口](windows-result.json) · [通用只读记录](../probe-capture.jsonl) · [固件通知分派](../../firmware_ws205/REPORT.md#app-通知与单击事件)

## 下一次双端路由采集

已有 `readonly_probe/avrcp_trace.py` 可从 Android HCI snoop 文件或包含完整 snoop 文件的 bugreport ZIP 提取 AVRCP 控制命令。脚本按 HCI 对端地址、L2CAP 连接协商、AVCTP 命令方向与 AV/C 按键字段核对，输出按键按下、释放和时间。合成样本已检查 ACL 分片、方向、应答排除、截断、断线后旧通道失效及 ZIP 输入。尚无这两场景的实机 HCI 样本。[Android HCI 采集说明](https://source.android.com/docs/core/connect/bluetooth/verifying_debugging) · [AOSP 按键编号](https://android.googlesource.com/platform/packages/modules/Bluetooth/+/cdb1c6dca4/system/stack/include/avrc_defs.h)

1. 在手机开发者选项启用蓝牙 HCI 日志，重启蓝牙并重新连接 T6s。先开始记录再连接，保留耳机地址与 AVCTP 通道协商。Windows 端可用微软 BTVS 在本机同时捕获 HCI，保持 SSP 调试模式关闭。[微软 BTVS](https://learn.microsoft.com/en-us/windows-hardware/drivers/bluetooth/testing-btp-tools-btvs)
2. 保持双连，分别记录「手机播放、电脑暂停」和「电脑播放、手机暂停」两个窗口。每个窗口只按左耳一次，记录实际暂停的是哪端。沿用 `gesture_capture.py begin|end phone|windows` 可保存手机时间边界，单击发生后再结束窗口。
3. 取得手机端完整 HCI 日志后，用脚本分别解码两个时间窗口。`--peer` 填 T6s 经典蓝牙地址，解析结果只输出匹配计数和按键时间。若 ZIP 有多个日志，按报错提示给 `--entry` 指定精确成员名。只有压缩 `btsnooz` 摘要时可先用 AOSP 工具转换，仍需检查是否保留完整协商与按键记录。[AOSP btsnooz 转换器](https://android.googlesource.com/platform/packages/modules/Bluetooth/+/refs/heads/main/system/tools/scripts/btsnooz.py)

```powershell
python .\analysis_t6s\readonly_probe\avrcp_trace.py .\capture\bugreport.zip --peer <T6s-MAC> --window .\analysis_t6s\device_capture\gesture\windows-result.json
```

将占位地址替换为实测 T6s 地址。Windows 端可在 Wireshark 先筛选 `btavrcp`，再核对同一时间窗口内该耳机发来的按下与释放。若手机报告 `matching_classic_links` 或 `avctp_channels_opened` 为零、日志截断，或 Windows 缺少对应窗口，先补齐采集覆盖。只有两端都有有效记录，才能区分「只送达当前播放端」和「两端都收到」。手机侧即使能在 HCI 中看见命令，APP 的常驻监听仍要单独验证。Android 的全局媒体键监听是受系统权限保护的接口，通知使用权只提供媒体会话层访问。Windows SMTC 按钮回调面向相应播放器的会话。[Android 媒体键服务源码](https://raw.githubusercontent.com/aosp-mirror/platform_frameworks_base/master/services/core/java/com/android/server/media/MediaSessionService.java) · [Windows SMTC 文档](https://learn.microsoft.com/en-us/windows/uwp/audio-video-camera/integrate-with-systemmediatransportcontrols)

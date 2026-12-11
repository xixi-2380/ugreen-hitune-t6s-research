# 绿联声学 2.5.2.924 · REA 复查

**固件交叉验证**。后续取得了官方 WS205 0.3.0 升级包，并对照了官方 APP 2.7.0。固件的 UG1 接收路径只有 `0x01–0x12` 的命令分支，自定义 EQ 的 `0x20–0x22` 不在其中。新版 APP 的 T6s 配置与原样本相同。见 [固件与新版 APP 证据](firmware_ws205/REPORT.md)。

REA 6.8.0 安装在 `tools/rea`，使用该目录里的 Node 24.22.1 和经过 SHA-256 校验的 `jadx-headless-mcp 0.7.1`。`tools/rea/rea.cmd` 是本地入口，系统 Node 与 Codex 配置保持原样。原 APK 为 `E:\绿联\绿联声学_2.5.2.924.apk`，SHA-256 为 `f4c62fa7053e7568870960368f5f10f038407ffdb8d0e4a7c39a8b01ff2f59df`。

通过 REA 的本地 MCP 接口读取了清单、签名摘要及七个方法。包名 `com.ugreen.iot`，版本名 `2.5.2.924`，版本号 `924`，最低 SDK 24，目标 SDK 37。JADX 报告 25,262 个类与 4,726 个资源。签名摘要识别到一个 v2 签名者。相关记录见 [APK 清单证据](rea_evidence/package.json) 和 [签名摘要](rea_evidence/signature.json)。

REA 还解析了原 APK 中网页 EQ、双连和公共入口的三个 JavaScript 文件，文件内容逐字节与原包 ZIP 条目比对。三个文件解析成功，另有 91 个已索引文件在本轮选择范围之外。大包的语义图受节点预算限制。React Native 的 `headphones.bundle` 是 Hermes 字节码，下面相关结论引用独立的 Hermes 反汇编结果。[H5 图](rea_evidence/h5-graph.json) · [前次完整功能矩阵](REPORT.md)

| 问题 | 复查结论与证据 |
|---|---|
| APP 怎样向 T6s 发配置 | **代码已确认**。`BluetoothController.writeBuffer` 把网页交来的 Base64 解码，再根据设备配置分派到 BLE 或 SPP。T6s 型号配置选择经典蓝牙 SPP。证据为 [写入方法](rea_evidence/spp-write.json) 和 `com/ugreen/common/a.java:49`。 |
| 绿联自定义 EQ | **代码已确认**。RN UG1 适配器包含 `0x20` 查询、`0x21` 写入、`0x22` 删除，T6s 继承 `hasCustomEQ=false`。**需实机验证**。0.3.0 的已记录查询未得到 `DD EE FF 20`，`85 86 87 04 01 28 28 FF` 按电量通知解析。证据为 [协议与配置定位](EQ_DUAL_NEXT.md) 和 [实机结果](device_capture/READONLY_RESULTS.md)。 |
| 杰理 EQ 的替代查询 | **代码已确认**。随包 SDK 的 `buildGetEqPresetAndEqValueCmd()` 请求掩码 `0x1010`，读取公共属性 4 和 12。历史 T6s SPP 抓包可见杰理 `0xC4` 同步请求。**需实机验证**。T6s 是否应答 `0x07`、预设表是否含有效频段，以及调节是否作用于播放。证据为 [EQ 查询构造](rea_evidence/rcsp-eq.json) 和 [杰理文档](https://doc.zh-jieli.com/Apps/Android/jielihome/zh-cn/master/development/function/eq_ctrl.html)。 |
| 杰理按键的替代查询 | **代码已确认**。`buildGetADVInfoCmdWithAll()` 使用掩码 `FFFFFFFF`；属性 2 按键号、动作、功能各一字节解析。**需实机验证**。T6s 是否返回该属性，当前映射也只能提供已配置动作的证据。证据为 [按键查询构造](rea_evidence/rcsp-keys.json) 和 `ParseHelper.java:45–62,327–329`。 |
| 单击切手机与电脑 | **代码已确认**。`RcspOpImpl.switchConnectedDevice` 在 SDK 已连接设备集合中选择 APP 的 RCSP 控制目标，`setTargetDevice` 更新 `mTargetDevice` 并发回调。网页双连仍是开关与断开指定设备。**实机已确认**。原有左耳单击暂停当前播放器，双端暂停与播放可交接。原生单击切换动作仍待查证。证据为 [SDK 方法](rea_evidence/rcsp-target.json) 和 [单击抓包](device_capture/gesture/RESULTS.md)。 |
| H5 OTA | **代码已确认**。检查组装去点后的 `versionCode`、型号名 `versionName`、`serialNo=t6s_ota`。下载地址来自返回的 `fileUrl`。外部目标文件名为 `Download/otaPackages/{name}-{versionCode}-{fileSize}`，内部回退见旧报告。证据为 [查询参数](rea_evidence/ota-check.json)、[路径构造](rea_evidence/ota-file.json) 和 `OtaUpdateController.java:179–210`。 |
| RN OTA | **代码已确认**。`UGRNEarphoneOtaModule.checkUpdate` 返回占位数据与收件确认。实际 RN `useOTACheck` 走 JS 的 HTTP 封装，POST `/app/v1/software/version/check_upgrade`，读取 `versionCode`、`fileUrl`、`fileMd5` 等字段。没有业务成功数据也会进入 `upToDate` 分支。实机此前捕获的是 H5 的 `earphone_ota/latestVersion=false`，两条路径要分别解释。证据为 [原生占位方法](rea_evidence/ota-rn-check.json) 和 `headphones.pseudo.js:648909–648927,680841–681038`。 |

## 新版 APP 中的验证入口

T6s Studio 0.2.2 可手动执行杰理 EQ 和按键两条查询。`SS` 是每次查询的序号，APP 按响应命令与序号匹配，并在诊断记录里保留收发和结果。

```text
FE DC BA C0 07 00 06 SS FF 00 00 10 10 EF  # GetSysInfo / EQ
FE DC BA C0 C1 00 05 SS FF FF FF FF EF     # GetADVInfo / 当前按键映射
```

EQ 回复与绿联 UG1 写入资格分开处理。若杰理 EQ 查询拿到可解析的实机预设表，后续可核对该分支的写入模型以及当前模式和频段是否对应。按键诊断可与原有八槽位读回逐项比对。当前手机未出现在 ADB 中，两条新增查询的有效性仍待实测。[APP 使用步骤](../t6s-studio/README.md) · [APK](../t6s-studio/dist/T6s-Studio-0.2.2.apk)

Windows 也可尝试运行 `readonly_probe/windows_probe.py`。它只对已配对的 T6s 打开 SPP，并在读到有效 UG1 版本后才发送其余已知查询。本次 Windows 报告耳机未连接，随后打开 RFCOMM 返回 10060，日志中没有 `tx` 记录。[Windows 实测日志](device_capture/windows-spp-rea.jsonl)

重做 APK 证据可在工作区运行以下命令。

```powershell
python .\analysis_t6s\rea_recheck.py 'E:\绿联\绿联声学_2.5.2.924.apk'
```

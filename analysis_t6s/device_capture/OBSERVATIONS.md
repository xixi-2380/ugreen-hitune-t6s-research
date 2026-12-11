# 首次 ADB 只读观察

此文件记录首次连接状态；后续独立测试已完成基础查询并发送一次 EQ 只读查询，见 `READONLY_RESULTS.md`，以下“未发送查询”描述不代表最新进度。

- **实机已确认**：系统型号 V2463A；Android 17，SDK 37。
- **实机已确认**：已安装绿联声学 `com.ugreen.iot`，versionCode 924、versionName 2.5.2.924，与分析 APK 版本号一致（未比对手机 APK 哈希）。
- **实机已确认**：当前耳机详情 Activity 为 `com.ugreen.webview.refactor.RefactoredWebViewActivity`，即此前分析的网页容器。
- **实机已确认**：Android 蓝牙服务显示 UGREEN HiTune T6s 已连接且为手机端活动 A2DP 设备。这不能证明双连时耳机实际选中了手机流，也不能读出 Windows 的状态。
- APP 日志包含 `batteryUpdate`，曾显示 EQ_mode=0、double_link_mode=1、noise_mode=160。它们是 APP 汇总状态，可能来自缓存，不当作新鲜耳机协议响应。
- 已取得仅该 APP 进程的日志；未取得完整自定义 EQ 查询响应或固件版本响应。
- WebView 调试 socket 曾存在，尝试仅查看调试目标列表时连接超时，随后 ADB 报告设备断开。未注入网页代码、未发送 EQ 查询/写入、未安装 APK、未操作 OTA。
- 下一步需要保持 USB 连接和 APP 前台，再检查可用调试通道。自定义 EQ 和音源选择的耳机支持情况仍未确认。

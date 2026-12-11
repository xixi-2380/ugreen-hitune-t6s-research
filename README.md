# UGREEN HiTune T6s / WS205 逆向研究

针对绿联声学 Android APP 和 HiTune T6s（WS205）的分析记录、证据、实验工具与离线固件研究产物。

研究覆盖绿联声学 2.5.2.924、后续 2.7.0 相关文件，以及 WS205 CN 0.3.0 官方固件样本。结论按代码证据、推测与实机验证情况记录，其他机型或通用 SDK 的能力须与 T6s 实机能力分别判断。

## 阅读入口

| 内容 | 位置 |
| --- | --- |
| APP 结构、T6s 配置、参数映射、OTA 下载与缓存路径 | [APP 分析报告](analysis_t6s/REPORT.md) |
| React Native 自定义 EQ 与双连协议补充 | [EQ 与双连](analysis_t6s/EQ_DUAL_NEXT.md) |
| REA 复查和原生桥证据 | [REA 复查](analysis_t6s/REA_RECHECK.md) |
| 固件结构、EQ、音源、保存记录及升级程序 | [固件分析报告](analysis_t6s/firmware_ws205/REPORT.md) |
| 实机只读结果与查询失败记录 | [只读测试](analysis_t6s/device_capture/READONLY_RESULTS.md) |
| 两端播放及耳机单击采集结论 | [手势结果](analysis_t6s/device_capture/gesture/RESULTS.md) |
| 独立 Android APP 的功能与限制 | [T6s Studio](t6s-studio/README.md) |
| 开发记录 | [工作记录](t6s-studio/WORKLOG.md) |
| 公开文件清单、SHA-256 与排除说明 | [公开清单](PUBLICATION.json) |

## 产物

- [T6s Studio 0.2.10 APK](t6s-studio/dist/T6s-Studio-0.2.10.apk)，以及 [历次 APK 和源码包](t6s-studio/dist/)。源码、测试和 Windows 配套程序保留在 `t6s-studio/`。
- [独立只读工具源码和 APK](analysis_t6s/readonly_probe/)。
- [WS205 0.3.0 固件样本](analysis_t6s/firmware_ws205/update_WS205_CN_v0.3.0_251120.ufw)、解包文件、音频资源、主程序及三个蓝牙升级程序的反汇编。
- [单频段 EQ 离线补丁清单](analysis_t6s/firmware_ws205/classic-eq-offline.patch.json)及[重封验证脚本](analysis_t6s/firmware_ws205/verify_repack.py)。资源和代码改动只在电脑内存完成重封、校验和读回。耳机改版固件尚未实现和刷写。
- `analysis_t6s/assets/`、`pretty/`、`jadx_out/`、Hermes 反汇编及伪代码、`rea_evidence/` 和 `official_2_7_0/` 保存分析所用证据。JADX 与伪代码存在反编译误差，报告中的行号指当前分析文件。

## 当前结果与待完成项

原厂固件 EQ 节点包含最多 20 段的预设，已定位频率、增益、Q 和运行时逐段提交入口。单频段资源改动与一条等长代码替换均通过离线重封和读回。APP 动态 EQ 的新协议、两耳同步和持久保存仍待实现与验证。

手机和 Windows 双连下，人工暂停当前端并播放另一端可以双向交接。T6s Studio 的 USB 协作方案见其说明。耳机端的手动选源、保持双连并锁定目标音源仍待实现。

升级程序已完成解压与 CRC 核对，确认了 UFW 头校验和按名称选择镜像的路径。包尾认证、目标分区、失败后的启动行为及 WS205 独立恢复入口尚待查明。官方升级包与左右耳各自完整闪存备份的内容范围不同。

## 复现环境

T6s Studio 构建需要 Python 3、Node.js、JDK 17、Android API 35 和 Build Tools 35。构建脚本支持通过环境变量指定工具路径，详见 APP README。

固件研究使用 `analysis_t6s/tools/jl-misctools/` 的固定源码副本，保留其原 LICENSE。其来源为 [kagaimiq/jl-misctools](https://github.com/kagaimiq/jl-misctools)，分析时版本 `0a5b12db0ef38f3042acffbe2452730a37fd2405`。反汇编使用杰理 2.5.3 工具链的 `llvm-objdump`，升级程序解压的 BR28 ROM 字典来源和 SHA-256 见脚本及固件报告。JADX 版本为 1.5.6，REA 版本为 6.8.0。第三方工具安装包与 SDK 可按报告所列官方来源准备。

## 公开范围

本次按现有目录归档分析结果和产物，保留历史记录。进展和失败结果以各专题报告的后续修正为准。

原始 ADB 系统日志、带设备信息的逐包采集记录、浏览器配置和签名私钥保留本地。公开的实机材料包含分析报告及匿名摘要。`PUBLICATION.json` 列出了排除的原始采集文件。第三方工具安装包、依赖缓存、构建中间文件及无关项目未纳入。

厂商 APP、固件与反编译内容的权利归相应权利人。第三方代码遵循各自许可。仓库未替厂商材料或本项目代码额外授予统一开源许可。

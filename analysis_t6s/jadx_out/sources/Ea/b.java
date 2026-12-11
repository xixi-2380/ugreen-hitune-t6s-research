package Ea;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String[] f1348a = {"", "没有检查到网络", "获取结果超时", "网络连接发生异常", "未设置有效权限", "无法解析的结果", "无法连接服务,请检查网络", "无效的参数", "发生未知错误", "启动录音失败", "没有匹配的结果", "您好像没有说话哦", "无法支持的编码格式", "无有效的文本信息", "无法读写文件", "播放音频错误", "内存不足", "文本过长", "用户校验失败", "网络繁忙，请稍候", "上传数据格式不正确", "未找到有效的语法文件", "无法找到本地资源", "无效的用户名", "密码错误", "未经授权的语音应用", "系统未安装浏览器，请安装后再查看", "引擎繁忙，请稍候", "引擎初始化失败", "组件未安装", "本地引擎错误", "脚本运行错误", "无效的授权", "您好像没有传图片哦", "您的图片中未检测到内容", "无语音或音量太小", "信噪比低或有效语音过短", "非试卷数据", "试卷内容有误", "录音格式有误", "其他评测数据异常", "试卷格式有误", "存在未登录词", "未检测到人脸 ", "人脸向左偏 ", "人脸向右偏 ", "人脸顺时针旋转", "人脸逆时针旋转", "图片尺寸错误", "图片光照异常", "人脸被遮挡", "非法模型数据", "输入数据类型非法", "输入的数据不完整", "输入的数据过多", "内核异常", "rgn超过最大支持次数9", "音频波形发生截幅", "太多噪音", "声音太小", "没检测到音频", "音频太短", "音频内容与给定文本不一致", "音频长度达不到自由说的要求", "模型数据不存在", "模型数据正在生成", "模型或记录已存在", "指定的组不存在", "空组", "组内没有该用户", "达到数量上限", "不合法的用户ID"};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String[] f1349b = {"错误码", "发生未知错误"};
    public static final String[] c = {"", "Network failure", "Access result timeout", "Invalid network connection", "Permission denied", "Invalid result", "Connect to server failed", "Invalid parameter", "Unexpected error", "Recording failed", "No match", "No speech detected", "Coding error", "Invalid text", "Open file failed", "Audioplayer error", "Out of memory", "Text overflow", "Login check failed", "Network is busy", "Invalid data", "Invalid grammar", "Local resource failed", "invalid user", "invalid password", "Permission denied VoiceApp", "Browser not installed", "engine busy,please wait", "engine init fail", "engine not installed", "local engine error", "script error", "invalid authorization", "No picture detected", "Picture no content", "Silent or low volume", "Noisy or short audio", "Not paper data", "Wrong paper content", "Wrong audio format", "Other data exception", "Wrong paper format", "Exist unlisted word", "Face not detected", "Face inclined to left", "Face inclined to right", "Face clockwise rotated", "Face anti-clockwise rotated", "Wrong image size", "Abnormal illumination", "Face occultation", "Invalid model", "Illegal input type", "Incomplete input", "Too much input data", "Kernel exception", "Rgn exceeded 9", "Truncated sonic wave", "Too much noise", "Low volume", "Zero audio", "Short audio", "Mismatching audio", "No enough audio", "Model not found", "Model is creating", "Already existed", "Group not existed", "Group is empty", "User not in group", "Overflow", "Unavailable authid"};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String[] f1350d = {"Error code", "Unexpected error"};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String[] f1351e = {"", "沒有檢查到網絡", "獲取結果超時", "網絡連接發生異常", "未設置有效權限", "無法解析的結果", "無法連接服務，請檢查網絡", "無效的參數", "發生未知錯誤", "啟動錄音失敗", "沒有匹配的結果", "您好像沒有說話哦", "無法支持的編碼格式", "無有效的文本信息", "無法讀寫文件", "播放音頻錯誤", "內存不足", "文本過長", "用戶校驗失敗", "網絡繁忙，請稍後", "上傳數據格式不正確", "未找到有效的語法文件", "無法找到本地資源", "無效的用戶名", "密碼錯誤", "未經授權的語音應用", "系統未安裝瀏覽器，請安裝后再查看", "引擎繁忙，請稍候", "引擎初始化失敗", "組件未安裝", "本地引擎錯誤", "腳本運行錯誤", "無效的授權", "您好像沒有傳圖片哦", "您的圖片中未檢測到內容", "無語音或音量太小", "信噪比低或有效語音過短", "非試卷數據", "試卷內容有誤", "錄音格式有誤", "其他評測數據異常", "試卷格式有誤", "存在未登錄詞", "未檢測到人臉 ", "人臉向左偏 ", "人臉向右偏 ", "人臉順時針旋轉", "人臉逆時針旋轉", "圖片尺寸錯誤", "圖片光照異常", "人臉被遮擋", "非法模型數據", "輸入數據類型非法", "輸入的數據不完整", "輸入的數據過多", "內核異常", "rgn超過最大支持次數9", "音頻波形發生截幅", "太多噪音", "聲音太小", "沒檢測到音頻", "音頻太短", "音頻內容與給定文本不壹致", "音頻長度達不到自由說的要求", "模型數據不存在", "模型數據正在生成", "模型或記錄已存在", "指定的組不存在", "空組", "組內沒有該用戶", "達到數量上限", "不合的用戶ID"};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final String[] f1352f = {"錯誤碼", "發生未知錯誤"};
}

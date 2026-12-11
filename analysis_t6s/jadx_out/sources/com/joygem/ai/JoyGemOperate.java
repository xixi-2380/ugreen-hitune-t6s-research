package com.joygem.ai;

import D0.c;
import android.annotation.SuppressLint;
import android.content.Context;
import androidx.compose.foundation.text.o;
import com.doubaosdk.doubaoagentsdk.callback.OnBtInitStateListener;
import com.google.android.exoplayer2.AbstractC1141j;
import com.google.gson.Gson;
import com.joygem.ai.callback.AsrTranslateCallback;
import com.joygem.ai.callback.AsrTranslateData;
import com.joygem.ai.config.CloseRecordingState;
import com.joygem.ai.utils.FileUtils;
import com.joygem.ai.utils.LogType;
import com.joygem.ai.utils.LogUtil;
import com.joygem.ai.utils.MyOpusDecoder;
import com.joygem.opus.OpusOperate;
import com.joygem.opus.listener.LogPrintListener;
import com.quick.qt.analytics.pro.j;
import com.startburst.sdk.StartBurstSdk;
import com.startburst.sdk.api.IAsrCallback;
import com.startburst.sdk.api.IConnectionCallback;
import com.startburst.sdk.req.LanguageType;
import com.startburst.sdk.req.StartBurstConfig;
import com.startburst.sdk.req.TTsFormat;
import com.startburst.sdk.req.TTsType;
import com.startburst.sdk.resp.AsrRes;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.collections.t;
import kotlin.jvm.internal.h;
import kotlin.text.x;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0098\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0018\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u00020\u00062\b\u0010\u000b\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\f\u0010\bJ\u0015\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\r¢\u0006\u0004\b\u0012\u0010\u0010J\u0015\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\r¢\u0006\u0004\b\u0014\u0010\u0010J\u0015\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\r¢\u0006\u0004\b\u0016\u0010\u0010J\u0015\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0018\u0010\u0019J\r\u0010\u001a\u001a\u00020\u0017¢\u0006\u0004\b\u001a\u0010\u001bJ1\u0010\u001f\u001a\u00020\u00062\"\u0010\u001e\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u001cj\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004`\u001d¢\u0006\u0004\b\u001f\u0010 J\r\u0010!\u001a\u00020\u0006¢\u0006\u0004\b!\u0010\u0003J1\u0010)\u001a\u00020\u00062\u0006\u0010#\u001a\u00020\"2\b\b\u0002\u0010%\u001a\u00020$2\u0006\u0010&\u001a\u00020\u00042\b\u0010(\u001a\u0004\u0018\u00010'¢\u0006\u0004\b)\u0010*J\u0017\u0010-\u001a\u00020\u00062\b\u0010,\u001a\u0004\u0018\u00010+¢\u0006\u0004\b-\u0010.J\r\u0010/\u001a\u00020\r¢\u0006\u0004\b/\u00100JY\u0010?\u001a\u00020\u00062\u0006\u00101\u001a\u00020\r2\u0006\u00103\u001a\u0002022\u0006\u00104\u001a\u0002022\u0006\u00105\u001a\u00020\r2\u0006\u00107\u001a\u0002062\u0006\u00109\u001a\u0002082\u0006\u0010:\u001a\u00020\u00042\b\b\u0002\u0010<\u001a\u00020;2\b\u0010>\u001a\u0004\u0018\u00010=¢\u0006\u0004\b?\u0010@J\r\u0010A\u001a\u00020\u0006¢\u0006\u0004\bA\u0010\u0003J\u0015\u0010C\u001a\u00020\u00062\u0006\u0010B\u001a\u00020\u0004¢\u0006\u0004\bC\u0010\bJ\r\u0010D\u001a\u00020\u0006¢\u0006\u0004\bD\u0010\u0003J\r\u0010E\u001a\u00020\u0006¢\u0006\u0004\bE\u0010\u0003J\u000f\u0010F\u001a\u00020\u0006H\u0002¢\u0006\u0004\bF\u0010\u0003R\u0017\u0010H\u001a\u00020G8\u0006¢\u0006\f\n\u0004\bH\u0010I\u001a\u0004\bJ\u0010KR\u0017\u0010L\u001a\u00020G8\u0006¢\u0006\f\n\u0004\bL\u0010I\u001a\u0004\bM\u0010KR\u0017\u0010N\u001a\u00020G8\u0006¢\u0006\f\n\u0004\bN\u0010I\u001a\u0004\bO\u0010KR\u0017\u0010P\u001a\u00020G8\u0006¢\u0006\f\n\u0004\bP\u0010I\u001a\u0004\bQ\u0010KR\u0017\u0010R\u001a\u00020G8\u0006¢\u0006\f\n\u0004\bR\u0010I\u001a\u0004\bS\u0010KR\u0017\u0010T\u001a\u00020G8\u0006¢\u0006\f\n\u0004\bT\u0010I\u001a\u0004\bU\u0010KR\u0017\u0010V\u001a\u00020G8\u0006¢\u0006\f\n\u0004\bV\u0010I\u001a\u0004\bW\u0010KR\u001d\u0010Y\u001a\b\u0012\u0004\u0012\u00020G0X8\u0006¢\u0006\f\n\u0004\bY\u0010Z\u001a\u0004\b[\u0010\\R\u0016\u0010^\u001a\u00020]8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b^\u0010_R\u0016\u0010`\u001a\u00020]8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b`\u0010_R\"\u0010a\u001a\u00020\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\ba\u0010b\u001a\u0004\ba\u00100\"\u0004\bc\u0010\u0010R$\u0010e\u001a\u0004\u0018\u00010d8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\be\u0010f\u001a\u0004\bg\u0010h\"\u0004\bi\u0010jR\u0016\u0010k\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bk\u0010bR$\u0010#\u001a\u0004\u0018\u00010\"8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b#\u0010l\u001a\u0004\bm\u0010n\"\u0004\bo\u0010pR6\u0010q\u001a\"\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u001cj\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u0001`\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bq\u0010rR\u0018\u0010\u000b\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010sR\u0016\u0010\u0015\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010bR\u0016\u0010\u000e\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010bR\u0016\u0010\u0011\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010bR\u0016\u0010\u0005\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010sR\u0016\u0010\u0018\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010tR\u0016\u0010%\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010uR\u0016\u0010v\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bv\u0010tR\u0016\u0010w\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bw\u0010tR\u0018\u0010x\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bx\u0010sR\"\u0010y\u001a\u00020\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\by\u0010b\u001a\u0004\by\u00100\"\u0004\bz\u0010\u0010R\u0016\u0010{\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b{\u0010b¨\u0006|"}, d2 = {"Lcom/joygem/ai/JoyGemOperate;", "", "<init>", "()V", "", "projectId", "Lkotlin/m;", "setProjectId", "(Ljava/lang/String;)V", "getProjectId", "()Ljava/lang/String;", "customPrompt", "setCustomPrompt", "", "enableEmotionSyncToDevice", "setEnableEmotionSyncToDevice", "(Z)V", "enableTextSyncToDevice", "setEnableTextSyncToDevice", "enableSpeakerSeparate", "setEnableSpeakerSeparate", "enableEarbudsSwitchSync", "setEnableEarbudsSwitchSync", "", "setCallRecordChannel", "(I)V", "getCallRecordChannel", "()I", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "params", "startDebugWithConfig", "(Ljava/util/HashMap;)V", "openOpusOperateLog", "Landroid/content/Context;", j.al, "Lcom/joygem/ai/utils/LogType;", "logType", "logFilePath", "Lcom/startburst/sdk/api/IConnectionCallback;", "iConnectionCallback", "init", "(Landroid/content/Context;Lcom/joygem/ai/utils/LogType;Ljava/lang/String;Lcom/startburst/sdk/api/IConnectionCallback;)V", "Lcom/doubaosdk/doubaoagentsdk/callback/OnBtInitStateListener;", "onBtInitStateListener", "initBtHandler", "(Lcom/doubaosdk/doubaoagentsdk/callback/OnBtInitStateListener;)V", "hasAuthentication", "()Z", "isTranslate", "Lcom/startburst/sdk/req/LanguageType;", "fromLanguageType", "toLanguageType", "isTTs", "Lcom/startburst/sdk/req/TTsFormat;", "tTsFormat", "Lcom/startburst/sdk/req/TTsType;", "tTsType", "ttsSpeaker", "", "ttsSpeed", "Lcom/joygem/ai/callback/AsrTranslateCallback;", "asrTranslateCallback", "startRecordAsrAndTranslatePlay", "(ZLcom/startburst/sdk/req/LanguageType;Lcom/startburst/sdk/req/LanguageType;ZLcom/startburst/sdk/req/TTsFormat;Lcom/startburst/sdk/req/TTsType;Ljava/lang/String;FLcom/joygem/ai/callback/AsrTranslateCallback;)V", "stopRecordAsr", "s", "showLog", "release", "cleanCache", "refreshConfig", "Ljava/util/UUID;", "serviceUUID", "Ljava/util/UUID;", "getServiceUUID", "()Ljava/util/UUID;", "hsWriteUUID", "getHsWriteUUID", "hsNotifyUUID", "getHsNotifyUUID", "upWriteUUID", "getUpWriteUUID", "upNotifyUUID", "getUpNotifyUUID", "downWriteUUID", "getDownWriteUUID", "downNotifyUUID", "getDownNotifyUUID", "", "notifyUUIDList", "Ljava/util/List;", "getNotifyUUIDList", "()Ljava/util/List;", "", "initCostTime", "J", "authCostTime", "isAuthSuccess", "Z", "setAuthSuccess", "Lcom/startburst/sdk/req/StartBurstConfig;", "startBurstConfig", "Lcom/startburst/sdk/req/StartBurstConfig;", "getStartBurstConfig", "()Lcom/startburst/sdk/req/StartBurstConfig;", "setStartBurstConfig", "(Lcom/startburst/sdk/req/StartBurstConfig;)V", "isInitSDK", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "setContext", "(Landroid/content/Context;)V", "debugParam", "Ljava/util/HashMap;", "Ljava/lang/String;", "I", "Lcom/joygem/ai/utils/LogType;", "currentRtsIndex", "currentTrtIndex", "currentRtsSid", "isRecording", "setRecording", "isCorrectStopRecording", "JoyGem_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SuppressLint({"StaticFieldLeak"})
public final class JoyGemOperate {
    public static final JoyGemOperate INSTANCE = new JoyGemOperate();
    private static long authCostTime;
    private static Context context;
    private static volatile int currentRtsIndex;
    private static volatile String currentRtsSid;
    private static volatile int currentTrtIndex;
    private static String customPrompt;
    private static HashMap<String, String> debugParam;
    private static final UUID downNotifyUUID;
    private static final UUID downWriteUUID;
    private static boolean enableEarbudsSwitchSync;
    private static boolean enableEmotionSyncToDevice;
    private static boolean enableTextSyncToDevice;
    private static final UUID hsNotifyUUID;
    private static final UUID hsWriteUUID;
    private static long initCostTime;
    private static volatile boolean isAuthSuccess;
    private static volatile boolean isCorrectStopRecording;
    private static volatile boolean isInitSDK;
    private static volatile boolean isRecording;
    private static volatile LogType logType;
    private static final List<UUID> notifyUUIDList;
    private static String projectId;
    private static final UUID serviceUUID;
    private static int setCallRecordChannel;
    private static StartBurstConfig startBurstConfig;
    private static final UUID upNotifyUUID;
    private static final UUID upWriteUUID;

    static {
        UUID uuidFromString = UUID.fromString("0000ae30-0000-1000-8000-00805f9b34fb");
        h.f(uuidFromString, "fromString(...)");
        serviceUUID = uuidFromString;
        UUID uuidFromString2 = UUID.fromString("0000ae31-0000-1000-8000-00805f9b34fb");
        h.f(uuidFromString2, "fromString(...)");
        hsWriteUUID = uuidFromString2;
        UUID uuidFromString3 = UUID.fromString("0000ae32-0000-1000-8000-00805f9b34fb");
        h.f(uuidFromString3, "fromString(...)");
        hsNotifyUUID = uuidFromString3;
        UUID uuidFromString4 = UUID.fromString("0000ae33-0000-1000-8000-00805f9b34fb");
        h.f(uuidFromString4, "fromString(...)");
        upWriteUUID = uuidFromString4;
        UUID uuidFromString5 = UUID.fromString("0000ae34-0000-1000-8000-00805f9b34fb");
        h.f(uuidFromString5, "fromString(...)");
        upNotifyUUID = uuidFromString5;
        UUID uuidFromString6 = UUID.fromString("0000ae35-0000-1000-8000-00805f9b34fb");
        h.f(uuidFromString6, "fromString(...)");
        downWriteUUID = uuidFromString6;
        UUID uuidFromString7 = UUID.fromString("0000ae36-0000-1000-8000-00805f9b34fb");
        h.f(uuidFromString7, "fromString(...)");
        downNotifyUUID = uuidFromString7;
        notifyUUIDList = t.b0(uuidFromString7, uuidFromString5, uuidFromString3);
        projectId = "prjZSyzDHNnJk";
        setCallRecordChannel = 1;
        logType = LogType.CLOSE;
    }

    private JoyGemOperate() {
    }

    public static /* synthetic */ void init$default(JoyGemOperate joyGemOperate, Context context2, LogType logType2, String str, IConnectionCallback iConnectionCallback, int i3, Object obj) throws IOException {
        if ((i3 & 2) != 0) {
            logType2 = LogType.CLOSE;
        }
        joyGemOperate.init(context2, logType2, str, iConnectionCallback);
    }

    private final void refreshConfig() {
        Context context2 = context;
        if (context2 == null) {
            return;
        }
        startBurstConfig = new StartBurstConfig.Builder(context2).setDebugConfig(debugParam).withDebug(logType == LogType.ALL).setAppId(projectId).setCustomPrompt(customPrompt).enableTextSyncToDevice(enableTextSyncToDevice).enableEmotionSyncToDevice(enableEmotionSyncToDevice).enableEarbudsSwitchSync(enableEarbudsSwitchSync).setCallRecordChannel(setCallRecordChannel).build();
        StartBurstSdk.getInstance().refreshConfig(startBurstConfig);
    }

    public final void cleanCache() {
        showLog("清理缓存: cleanCache...");
        StringBuilder sb2 = new StringBuilder();
        Context context2 = context;
        sb2.append(context2 != null ? context2.getExternalFilesDir(null) : null);
        sb2.append("/startburstsdk_log/");
        String string = sb2.toString();
        String strM = o.m(string, "/cache/");
        String strM2 = o.m(string, "/device/");
        FileUtils fileUtils = FileUtils.INSTANCE;
        fileUtils.deleteAllInDirectory(strM);
        fileUtils.deleteAllInDirectory(strM2);
        showLog("清理缓存: cleanCache 完成。");
    }

    public final int getCallRecordChannel() {
        return setCallRecordChannel;
    }

    public final Context getContext() {
        return context;
    }

    public final UUID getDownNotifyUUID() {
        return downNotifyUUID;
    }

    public final UUID getDownWriteUUID() {
        return downWriteUUID;
    }

    public final UUID getHsNotifyUUID() {
        return hsNotifyUUID;
    }

    public final UUID getHsWriteUUID() {
        return hsWriteUUID;
    }

    public final List<UUID> getNotifyUUIDList() {
        return notifyUUIDList;
    }

    public final String getProjectId() {
        return projectId;
    }

    public final UUID getServiceUUID() {
        return serviceUUID;
    }

    public final StartBurstConfig getStartBurstConfig() {
        return startBurstConfig;
    }

    public final UUID getUpNotifyUUID() {
        return upNotifyUUID;
    }

    public final UUID getUpWriteUUID() {
        return upWriteUUID;
    }

    public final boolean hasAuthentication() {
        return StartBurstSdk.getInstance().getApi().hasAuthentication();
    }

    public final void init(Context context2, LogType logType2, String logFilePath, final IConnectionCallback iConnectionCallback) throws IOException {
        h.g(context2, "context");
        h.g(logType2, "logType");
        h.g(logFilePath, "logFilePath");
        logType = logType2;
        context = context2;
        if (isInitSDK) {
            showLog("init SDK: SDK 已经初始化，不需要重复操作。");
            return;
        }
        initCostTime = System.currentTimeMillis();
        LogUtil.INSTANCE.init(context2, logType2, logFilePath);
        showLog("init SDK ...");
        showLog("SDK Version: V1.0.29.2");
        refreshConfig();
        StartBurstSdk.getInstance().setDecordOpus(new MyOpusDecoder());
        StartBurstSdk.getInstance().init(startBurstConfig);
        StartBurstSdk.getInstance().getApi().setConnectionCallback(new IConnectionCallback() { // from class: com.joygem.ai.JoyGemOperate.init.1
            @Override // com.startburst.sdk.api.IConnectionCallback
            public void onAuthentication() {
                JoyGemOperate.INSTANCE.showLog("setConnectionCallback onAuthentication");
                IConnectionCallback iConnectionCallback2 = iConnectionCallback;
                if (iConnectionCallback2 != null) {
                    iConnectionCallback2.onAuthentication();
                }
            }

            @Override // com.startburst.sdk.api.IConnectionCallback
            public void onIotConnectFailure(String p3, int p10) {
                JoyGemOperate joyGemOperate = JoyGemOperate.INSTANCE;
                joyGemOperate.showLog("============== 断开连接 ==============");
                joyGemOperate.showLog("setConnectionCallback onIotConnectFailure errorCode:" + p10 + " errorMsg:" + p3);
                IConnectionCallback iConnectionCallback2 = iConnectionCallback;
                if (iConnectionCallback2 != null) {
                    iConnectionCallback2.onIotConnectFailure(p3, p10);
                }
            }

            @Override // com.startburst.sdk.api.IConnectionCallback
            public void onIotConnected() {
                JoyGemOperate joyGemOperate = JoyGemOperate.INSTANCE;
                joyGemOperate.showLog("setConnectionCallback onIotConnected hasAuthentication = " + joyGemOperate.hasAuthentication());
                JoyGemOperate.initCostTime = System.currentTimeMillis() - JoyGemOperate.initCostTime;
                JoyGemOperate.authCostTime = System.currentTimeMillis() - JoyGemOperate.authCostTime;
                joyGemOperate.showLog("初始化耗时: " + JoyGemOperate.initCostTime + " 鉴权耗时: " + JoyGemOperate.authCostTime);
                if (joyGemOperate.isAuthSuccess()) {
                    return;
                }
                if (joyGemOperate.hasAuthentication()) {
                    joyGemOperate.showLog("============== 鉴权成功 ==============");
                    joyGemOperate.setAuthSuccess(true);
                }
                IConnectionCallback iConnectionCallback2 = iConnectionCallback;
                if (iConnectionCallback2 != null) {
                    iConnectionCallback2.onIotConnected();
                }
            }

            @Override // com.startburst.sdk.api.IConnectionCallback
            public void onIotDisconnected() {
                JoyGemOperate.INSTANCE.showLog("setConnectionCallback onIotDisconnected");
                IConnectionCallback iConnectionCallback2 = iConnectionCallback;
                if (iConnectionCallback2 != null) {
                    iConnectionCallback2.onIotDisconnected();
                }
            }
        });
        isInitSDK = true;
    }

    public final void initBtHandler(final OnBtInitStateListener onBtInitStateListener) {
        showLog("init initBt ...");
        authCostTime = System.currentTimeMillis();
        StartBurstSdk.getInstance().getApi().initBtHandler(new OnBtInitStateListener() { // from class: com.joygem.ai.JoyGemOperate.initBtHandler.1
            @Override // com.doubaosdk.doubaoagentsdk.callback.OnBtInitStateListener
            public void onFail() {
                JoyGemOperate.INSTANCE.showLog("initBtHandler onFail()");
                OnBtInitStateListener onBtInitStateListener2 = onBtInitStateListener;
                if (onBtInitStateListener2 != null) {
                    onBtInitStateListener2.onFail();
                }
            }

            @Override // com.doubaosdk.doubaoagentsdk.callback.OnBtInitStateListener
            public void onSuccess() {
                JoyGemOperate joyGemOperate = JoyGemOperate.INSTANCE;
                joyGemOperate.showLog("initBtHandler onSuccess() hasAuthentication = " + joyGemOperate.hasAuthentication());
                OnBtInitStateListener onBtInitStateListener2 = onBtInitStateListener;
                if (onBtInitStateListener2 != null) {
                    onBtInitStateListener2.onSuccess();
                }
            }
        });
    }

    public final boolean isAuthSuccess() {
        return isAuthSuccess;
    }

    public final boolean isRecording() {
        return isRecording;
    }

    public final void openOpusOperateLog() {
        OpusOperate.INSTANCE.setIsPrintLog(true, new LogPrintListener() { // from class: com.joygem.ai.JoyGemOperate.openOpusOperateLog.1
            @Override // com.joygem.opus.listener.LogPrintListener
            public void onLogPrint(String log) {
                h.g(log, "log");
                JoyGemOperate.INSTANCE.showLog(log);
            }
        });
    }

    public final void release() {
        isAuthSuccess = false;
        showLog("释放sdk，release");
        if (isRecording) {
            showLog("startRecordAsrAndTranslatePlay onRecordError ======= release stopDeviceRecord ========");
            StartBurstSdk.getInstance().getApi().stopRecordAsr();
            isRecording = false;
        }
        JoyGemDeviceOperate.INSTANCE.release();
        JoyGemCallRecordOperate.INSTANCE.release();
        JoyGemCallRecordAsrTranslateOperate.INSTANCE.release();
        StartBurstSdk.getInstance().getApi().release();
    }

    public final void setAuthSuccess(boolean z10) {
        isAuthSuccess = z10;
    }

    public final void setCallRecordChannel(int setCallRecordChannel2) {
        setCallRecordChannel = setCallRecordChannel2;
        refreshConfig();
    }

    public final void setContext(Context context2) {
        context = context2;
    }

    public final void setCustomPrompt(String customPrompt2) {
        customPrompt = customPrompt2;
        refreshConfig();
    }

    public final void setEnableEarbudsSwitchSync(boolean enableEarbudsSwitchSync2) {
        enableEarbudsSwitchSync = enableEarbudsSwitchSync2;
        refreshConfig();
    }

    public final void setEnableEmotionSyncToDevice(boolean enableEmotionSyncToDevice2) {
        enableEmotionSyncToDevice = enableEmotionSyncToDevice2;
        refreshConfig();
    }

    public final void setEnableSpeakerSeparate(boolean enableSpeakerSeparate) {
        showLog("setEnableSpeakerSeparate: " + enableSpeakerSeparate);
        StartBurstSdk.getInstance().getApi().enableSpeakerSeparate(enableSpeakerSeparate);
    }

    public final void setEnableTextSyncToDevice(boolean enableTextSyncToDevice2) {
        enableTextSyncToDevice = enableTextSyncToDevice2;
        refreshConfig();
    }

    public final void setProjectId(String projectId2) {
        h.g(projectId2, "projectId");
        projectId = projectId2;
        refreshConfig();
    }

    public final void setRecording(boolean z10) {
        isRecording = z10;
    }

    public final void setStartBurstConfig(StartBurstConfig startBurstConfig2) {
        startBurstConfig = startBurstConfig2;
    }

    public final void showLog(String s10) {
        h.g(s10, "s");
        LogUtil.INSTANCE.e("AI_SDK", s10);
    }

    public final void startDebugWithConfig(HashMap<String, String> params) {
        h.g(params, "params");
        debugParam = params;
        refreshConfig();
    }

    public final void startRecordAsrAndTranslatePlay(boolean isTranslate, LanguageType fromLanguageType, LanguageType toLanguageType, boolean isTTs, TTsFormat tTsFormat, TTsType tTsType, String ttsSpeaker, float ttsSpeed, final AsrTranslateCallback asrTranslateCallback) {
        h.g(fromLanguageType, "fromLanguageType");
        h.g(toLanguageType, "toLanguageType");
        h.g(tTsFormat, "tTsFormat");
        h.g(tTsType, "tTsType");
        h.g(ttsSpeaker, "ttsSpeaker");
        if (isRecording) {
            showLog("JoyGemDeviceOperate startRecordAsrAndTranslatePlay isRecording = " + isRecording + " 不能重复开启录音，请先关闭录音再重试。");
            return;
        }
        currentRtsIndex = 0;
        currentTrtIndex = 0;
        isRecording = true;
        isCorrectStopRecording = false;
        currentRtsSid = "";
        showLog("startRecordAsrAndTranslatePlay ...");
        StartBurstSdk.getInstance().getApi().startRecordAsr(isTranslate, fromLanguageType, toLanguageType, isTTs, tTsFormat, tTsType, ttsSpeaker, ttsSpeed, new IAsrCallback() { // from class: com.joygem.ai.JoyGemOperate.startRecordAsrAndTranslatePlay.1
            private final Gson gson = new Gson();

            public final Gson getGson() {
                return this.gson;
            }

            @Override // com.startburst.sdk.api.IAsrCallback
            public void onClose() {
                JoyGemOperate.INSTANCE.showLog("startRecordAsrAndTranslatePlay onClose()");
            }

            @Override // com.startburst.sdk.api.IAsrCallback
            public void onFileSaved(String p3) {
                JoyGemOperate joyGemOperate = JoyGemOperate.INSTANCE;
                joyGemOperate.showLog("startRecordAsrAndTranslatePlay onFileSaved " + p3);
                AsrTranslateCallback asrTranslateCallback2 = asrTranslateCallback;
                if (asrTranslateCallback2 != null) {
                    asrTranslateCallback2.onFileSaved(p3);
                }
                joyGemOperate.setRecording(false);
            }

            @Override // com.startburst.sdk.api.IAsrCallback
            public void onIntensityData(int p3, float[][] p10) {
                JoyGemOperate joyGemOperate = JoyGemOperate.INSTANCE;
                StringBuilder sb2 = new StringBuilder("onIntensityData : ");
                sb2.append(p3);
                sb2.append(' ');
                AbstractC1141j.C(sb2, p10 != null ? Integer.valueOf(p10.length) : null, joyGemOperate);
                AsrTranslateCallback asrTranslateCallback2 = asrTranslateCallback;
                if (asrTranslateCallback2 != null) {
                    asrTranslateCallback2.onIntensityData(p3, p10);
                }
            }

            @Override // com.startburst.sdk.api.IAsrCallback
            public void onLastPackage() {
                AsrTranslateCallback asrTranslateCallback2 = asrTranslateCallback;
                if (asrTranslateCallback2 != null) {
                    asrTranslateCallback2.onCompleted();
                }
            }

            @Override // com.startburst.sdk.api.IAsrCallback
            public void onRecognizeText(AsrRes p3) {
                if (p3 == null) {
                    return;
                }
                String requestId = p3.getRequestId();
                String str = JoyGemOperate.currentRtsSid;
                if (str == null || str.length() == 0) {
                    JoyGemOperate.currentRtsSid = requestId;
                }
                if (!x.n0(JoyGemOperate.currentRtsSid, requestId, false)) {
                    JoyGemOperate.currentRtsSid = requestId;
                    JoyGemOperate.currentRtsIndex++;
                    JoyGemOperate.currentTrtIndex = JoyGemOperate.currentRtsIndex;
                }
                JoyGemOperate joyGemOperate = JoyGemOperate.INSTANCE;
                StringBuilder sbS = c.s("startRecordAsrAndTranslatePlay onRecognizeText sid = ", requestId, " currentIndex = ");
                sbS.append(JoyGemOperate.currentRtsIndex);
                sbS.append("  ");
                sbS.append(p3.getTextResult());
                joyGemOperate.showLog(sbS.toString());
                AsrTranslateCallback asrTranslateCallback2 = asrTranslateCallback;
                if (asrTranslateCallback2 != null) {
                    Boolean boolIsDefinite = p3.isDefinite();
                    int i3 = JoyGemOperate.currentRtsIndex;
                    String textResult = p3.getTextResult();
                    h.f(textResult, "getTextResult(...)");
                    asrTranslateCallback2.onRecognizeText(new AsrTranslateData(boolIsDefinite, i3, textResult));
                }
                Boolean boolIsDefinite2 = p3.isDefinite();
                h.f(boolIsDefinite2, "isDefinite(...)");
                if (boolIsDefinite2.booleanValue()) {
                    JoyGemOperate.currentRtsIndex++;
                }
                JoyGemOperate.currentRtsSid = requestId;
            }

            @Override // com.startburst.sdk.api.IAsrCallback
            public void onRecordError(int p3, String p10) {
                JoyGemOperate joyGemOperate = JoyGemOperate.INSTANCE;
                joyGemOperate.showLog("startRecordAsrAndTranslatePlay onRecordError code:" + p10 + " errorMsg:" + p3);
                if (p3 == 1099 || p3 == 30004) {
                    joyGemOperate.showLog("startRecordAsrAndTranslatePlay onRecordError ======= stopDeviceRecord ========");
                    StartBurstSdk.getInstance().getApi().stopRecordAsr();
                    return;
                }
                switch (p3) {
                    case 1001:
                        AsrTranslateCallback asrTranslateCallback2 = asrTranslateCallback;
                        if (asrTranslateCallback2 != null) {
                            asrTranslateCallback2.onRecordError(p3, p10);
                        }
                        joyGemOperate.setRecording(false);
                        onStop(null);
                        onFileSaved(null);
                        break;
                    case 1002:
                    case 1003:
                        AsrTranslateCallback asrTranslateCallback3 = asrTranslateCallback;
                        if (asrTranslateCallback3 != null) {
                            asrTranslateCallback3.onRecordError(9999, p10);
                        }
                        break;
                }
            }

            @Override // com.startburst.sdk.api.IAsrCallback
            public void onSpeakerResult(AsrRes p3) {
                JoyGemOperate.INSTANCE.showLog("onSpeakerResult: " + this.gson.toJson(p3));
            }

            @Override // com.startburst.sdk.api.IAsrCallback
            public void onStop(String p3) {
                JoyGemOperate.INSTANCE.showLog("startRecordAsrAndTranslatePlay onStop: " + p3);
                if (JoyGemOperate.isCorrectStopRecording) {
                    AsrTranslateCallback asrTranslateCallback2 = asrTranslateCallback;
                    if (asrTranslateCallback2 != null) {
                        AsrTranslateCallback.DefaultImpls.onStop$default(asrTranslateCallback2, null, p3, 1, null);
                        return;
                    }
                    return;
                }
                AsrTranslateCallback asrTranslateCallback3 = asrTranslateCallback;
                if (asrTranslateCallback3 != null) {
                    asrTranslateCallback3.onStop(CloseRecordingState.PASSIVELY_CLOSE_RECORDING, p3);
                }
            }

            @Override // com.startburst.sdk.api.IAsrCallback
            public void onTranslateText(AsrRes p3) {
                if (p3 == null || p3.getTranslateResult() == null) {
                    return;
                }
                AsrRes.TranslateResultDTO translateResult = p3.getTranslateResult();
                Integer definiteIndex = translateResult != null ? translateResult.getDefiniteIndex() : null;
                String requestId = p3.getRequestId();
                JoyGemOperate.INSTANCE.showLog("startRecordAsrAndTranslatePlay onTranslateText sid = " + requestId + " index = " + definiteIndex + " currentIndex = " + JoyGemOperate.currentTrtIndex + " isDefinite = " + p3.getTranslateResult().isDefinite() + "  " + p3.getTranslateResult().getText());
                AsrTranslateCallback asrTranslateCallback2 = asrTranslateCallback;
                if (asrTranslateCallback2 != null) {
                    AsrRes.TranslateResultDTO translateResult2 = p3.getTranslateResult();
                    Boolean boolIsDefinite = translateResult2 != null ? translateResult2.isDefinite() : null;
                    int i3 = JoyGemOperate.currentTrtIndex;
                    String text = p3.getTranslateResult().getText();
                    h.f(text, "getText(...)");
                    asrTranslateCallback2.onTranslateText(new AsrTranslateData(boolIsDefinite, i3, text));
                }
                if (h.b(p3.getTranslateResult().isDefinite(), Boolean.TRUE)) {
                    JoyGemOperate.currentTrtIndex++;
                }
            }

            @Override // com.startburst.sdk.api.IAsrCallback
            public void onTtsResult(int p3, byte[] p10) {
                AbstractC1141j.C(c.p(p3, "startRecordAsrAndTranslatePlay translateIndex = ", " SampleRate = 16000 onTtsResult 数据长度："), p10 != null ? Integer.valueOf(p10.length) : null, JoyGemOperate.INSTANCE);
                AsrTranslateCallback asrTranslateCallback2 = asrTranslateCallback;
                if (asrTranslateCallback2 != null) {
                    AsrTranslateCallback.DefaultImpls.onTtsResult$default(asrTranslateCallback2, p3, 0, p10, 2, null);
                }
            }

            @Override // com.startburst.sdk.api.IAsrCallback
            public void onVoiceRecord(byte[] p3) {
            }

            @Override // com.startburst.sdk.api.IAsrCallback
            public void onStereoRecognizeText(int channel, AsrRes asrRes) {
            }

            @Override // com.startburst.sdk.api.IAsrCallback
            public void onStereoSpeakerResult(int p3, AsrRes p10) {
            }

            @Override // com.startburst.sdk.api.IAsrCallback
            public void onStereoTranslateText(int p3, AsrRes p10) {
            }

            @Override // com.startburst.sdk.api.IAsrCallback
            public void onStereoTtsResult(int p3, int p10, byte[] p11) {
            }
        });
    }

    public final void stopRecordAsr() {
        isCorrectStopRecording = true;
        StartBurstSdk.getInstance().getApi().stopRecordAsr();
        showLog("stopRecordAsr ...");
    }
}

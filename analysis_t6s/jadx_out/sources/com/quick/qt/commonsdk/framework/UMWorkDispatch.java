package com.quick.qt.commonsdk.framework;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import com.quick.qt.analytics.pro.be;
import com.quick.qt.analytics.pro.j;
import com.quick.qt.commonsdk.UMConfigure;
import com.quick.qt.commonsdk.debug.UMRTLog;
import com.quick.qt.commonsdk.internal.crash.UMCrashManager;
import com.quick.qt.commonsdk.statistics.common.MLog;
import com.quick.qt.commonsdk.statistics.common.ULog;
import com.quick.qt.commonsdk.utils.UMUtils;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class UMWorkDispatch {
    public static final String GENERAL_CONTENT = "content";
    public static final String GENERAL_HEADER = "header";
    public static final String KEY_EXCEPTION = "exception";
    private static final int MSG_AUTO_PROCESS = 769;
    private static final int MSG_CHECKER_TIMER = 771;
    private static final int MSG_DELAY_PROCESS = 770;
    private static final int MSG_QUIT = 784;
    private static final int MSG_SEND_EVENT = 768;
    private static HandlerThread mNetTask;
    private static a mNetWorkSender;
    private static Object mSenderInitLock = new Object();
    private static Handler mTaskHandler;

    private UMWorkDispatch() {
    }

    public static void Quit() {
        Handler handler = mTaskHandler;
        if (handler != null) {
            Message messageObtainMessage = handler.obtainMessage();
            messageObtainMessage.what = MSG_QUIT;
            mTaskHandler.sendMessage(messageObtainMessage);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void delayProcess() {
        JSONObject jSONObject;
        JSONObject jSONObjectBuildEnvelopeWithExtHeader;
        ULog.d("--->>> delayProcess Enter...");
        UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> delayProcess Enter...");
        Context appContext = UMModuleRegister.getAppContext();
        if (appContext == null || !UMFrUtils.isOnline(appContext)) {
            return;
        }
        long jMaxDataSpace = UMEnvelopeBuild.maxDataSpace(appContext);
        UMLogDataProtocol callbackFromModuleName = UMModuleRegister.getCallbackFromModuleName("analytics");
        if (callbackFromModuleName != null) {
            try {
                jSONObject = callbackFromModuleName.setupReportData(jMaxDataSpace);
                if (jSONObject == null) {
                    UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> analyticsCB.setupReportData() return null");
                    return;
                }
            } catch (Throwable th) {
                UMCrashManager.reportCrash(appContext, th);
                return;
            }
        } else {
            jSONObject = null;
        }
        if (jSONObject == null || jSONObject.length() <= 0) {
            return;
        }
        JSONObject jSONObject2 = (JSONObject) jSONObject.opt("header");
        JSONObject jSONObject3 = (JSONObject) jSONObject.opt("content");
        if (jSONObject2 == null || jSONObject3 == null || (jSONObjectBuildEnvelopeWithExtHeader = UMEnvelopeBuild.buildEnvelopeWithExtHeader(appContext, jSONObject2, jSONObject3)) == null) {
            return;
        }
        try {
            if (jSONObjectBuildEnvelopeWithExtHeader.has("exception")) {
                UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> autoProcess: Build envelope error code: " + jSONObjectBuildEnvelopeWithExtHeader.getInt("exception"));
            }
        } catch (Throwable unused) {
        }
        be.a(UMUtils.getAppkey(UMModuleRegister.getAppContext()), "applog_event_pack", jSONObjectBuildEnvelopeWithExtHeader);
        if (UMConfigure.isDebugLog()) {
            printInfo(jSONObjectBuildEnvelopeWithExtHeader);
        }
        UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> autoProcess: removeCacheData ... ");
        callbackFromModuleName.removeCacheData(jSONObjectBuildEnvelopeWithExtHeader);
    }

    public static synchronized boolean eventHasExist(int i3) {
        Handler handler = mTaskHandler;
        if (handler == null) {
            return false;
        }
        return handler.hasMessages(i3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void handleEvent(Message message) {
        int i3 = message.arg1;
        Object obj = message.obj;
        UMLogDataProtocol callbackFromModuleName = UMModuleRegister.getCallbackFromModuleName(UMModuleRegister.eventType2ModuleName(i3));
        if (callbackFromModuleName != null) {
            ULog.d("--->>> dispatch:handleEvent: call back workEvent with msg type [ 0x" + Integer.toHexString(i3) + "]");
            callbackFromModuleName.workEvent(obj, i3);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void handleQuit() {
        if (mNetWorkSender == null || mNetTask == null) {
            return;
        }
        a.c();
        ULog.d("--->>> handleQuit: Quit dispatch thread.");
        mNetTask.quit();
        teardown();
    }

    private static synchronized void init() {
        ULog.d("--->>> Dispatch: init Enter...");
        try {
            if (mNetTask == null) {
                HandlerThread handlerThread = new HandlerThread("work_thread");
                mNetTask = handlerThread;
                handlerThread.start();
                if (mTaskHandler == null) {
                    mTaskHandler = new Handler(mNetTask.getLooper()) { // from class: com.quick.qt.commonsdk.framework.UMWorkDispatch.1
                        @Override // android.os.Handler
                        public void handleMessage(Message message) {
                            int i3 = message.what;
                            if (i3 != UMWorkDispatch.MSG_SEND_EVENT) {
                                if (i3 == UMWorkDispatch.MSG_QUIT) {
                                    UMWorkDispatch.handleQuit();
                                    return;
                                } else if (i3 == UMWorkDispatch.MSG_DELAY_PROCESS) {
                                    UMWorkDispatch.delayProcess();
                                    return;
                                } else if (i3 != UMWorkDispatch.MSG_CHECKER_TIMER) {
                                    return;
                                }
                            }
                            UMWorkDispatch.handleEvent(message);
                        }
                    };
                }
            }
        } catch (Throwable th) {
            UMCrashManager.reportCrash(UMModuleRegister.getAppContext(), th);
        }
        ULog.d("--->>> Dispatch: init Exit...");
    }

    private static void printEkvIds(JSONArray jSONArray) {
        try {
            if ("0".equals(UMUtils.getSystemProperty("debug.qt.rtlog", "0"))) {
                return;
            }
            for (int i3 = 0; i3 < jSONArray.length(); i3++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i3);
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    Object objOpt = jSONObject.opt(itKeys.next());
                    if (objOpt instanceof JSONArray) {
                        UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> 事件 ekv length: " + ((JSONArray) objOpt).length());
                        for (int i10 = 0; i10 < ((JSONArray) objOpt).length(); i10++) {
                            String strOptString = ((JSONArray) objOpt).getJSONObject(i10).optString("id");
                            if (i10 == 0 || i10 == ((JSONArray) objOpt).length() - 1) {
                                UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> 事件 ekv index: " + i10 + " , id: " + strOptString);
                            }
                        }
                    }
                }
            }
        } catch (Throwable unused) {
        }
    }

    private static void printInfo(JSONObject jSONObject) {
        String str;
        JSONObject jSONObject2;
        if (jSONObject == null) {
            return;
        }
        try {
            if (jSONObject.length() <= 0) {
                return;
            }
            JSONObject jSONObject3 = new JSONObject();
            if (jSONObject.has("analytics")) {
                JSONObject jSONObject4 = jSONObject.getJSONObject("analytics");
                if (jSONObject4.has(j.am)) {
                    str = "device_id";
                    JSONArray jSONArray = jSONObject4.getJSONArray(j.am);
                    jSONObject3.put(j.am, jSONArray);
                    if (jSONObject3.length() > 0) {
                        MLog.d("事件:" + jSONObject3.toString());
                        printEkvIds(jSONArray);
                        jSONObject3 = new JSONObject();
                    }
                } else {
                    str = "device_id";
                }
                if (jSONObject4.has(j.ay)) {
                    jSONObject3.put(j.ay, jSONObject4.getJSONArray(j.ay));
                    if (jSONObject3.length() > 0) {
                        MLog.d("游戏事件:" + jSONObject3.toString());
                        jSONObject3 = new JSONObject();
                    }
                }
                if (jSONObject4.has(j.ai)) {
                    jSONObject3.put(j.ai, jSONObject4.getJSONArray(j.ai));
                    if (jSONObject3.length() > 0) {
                        MLog.d("错误:" + jSONObject3.toString());
                        jSONObject3 = new JSONObject();
                    }
                }
                if (jSONObject4.has(j.f24326n)) {
                    JSONArray jSONArray2 = jSONObject4.getJSONArray(j.f24326n);
                    JSONArray jSONArray3 = new JSONArray();
                    for (int i3 = 0; i3 < jSONArray2.length(); i3++) {
                        JSONObject jSONObject5 = jSONArray2.getJSONObject(i3);
                        if (jSONObject5 != null && jSONObject5.length() > 0) {
                            if (jSONObject5.has(j.f24334v)) {
                                jSONObject5.remove(j.f24334v);
                            }
                            jSONArray3.put(jSONObject5);
                        }
                    }
                    jSONObject3.put(j.f24326n, jSONArray3);
                    if (jSONObject3.length() > 0) {
                        MLog.d("会话:" + jSONObject3.toString());
                        jSONObject3 = new JSONObject();
                    }
                }
                if (jSONObject4.has(j.ac)) {
                    jSONObject3.put(j.ac, jSONObject4.getJSONObject(j.ac));
                }
                if (jSONObject4.has(j.af)) {
                    jSONObject3.put(j.af, jSONObject4.getJSONObject(j.af));
                    if (jSONObject3.length() > 0) {
                        MLog.d("账号:" + jSONObject3.toString());
                        jSONObject3 = new JSONObject();
                    }
                }
                if (!jSONObject.has("header") || !jSONObject.has("header") || (jSONObject2 = jSONObject.getJSONObject("header")) == null || jSONObject2.length() <= 0) {
                    return;
                }
                if (jSONObject2.has("sdk_version")) {
                    jSONObject3.put("sdk_version", jSONObject2.getString("sdk_version"));
                }
                String str2 = str;
                if (jSONObject2.has(str2)) {
                    jSONObject3.put(str2, jSONObject2.getString(str2));
                }
                if (jSONObject2.has("device_model")) {
                    jSONObject3.put("device_model", jSONObject2.getString("device_model"));
                }
                if (jSONObject2.has("version_code")) {
                    jSONObject3.put("version", jSONObject2.getInt("version_code"));
                }
                if (jSONObject2.has("appkey")) {
                    jSONObject3.put("appkey", jSONObject2.getString("appkey"));
                }
                if (jSONObject2.has("channel")) {
                    jSONObject3.put("channel", jSONObject2.getString("channel"));
                }
                if (jSONObject3.length() > 0) {
                    MLog.d("基础信息:" + jSONObject3.toString());
                    new JSONObject();
                }
            }
        } catch (Throwable unused) {
        }
    }

    public static void registerConnStateObserver(UMSenderStateNotify uMSenderStateNotify) {
        if (mNetWorkSender != null) {
            a.a(uMSenderStateNotify);
        }
    }

    public static synchronized void removeEvent() {
        Handler handler = mTaskHandler;
        if (handler == null) {
            return;
        }
        handler.removeMessages(MSG_CHECKER_TIMER);
    }

    public static void sendDelayProcessMsg(long j) {
        Handler handler = mTaskHandler;
        if (handler != null) {
            if (handler.hasMessages(MSG_DELAY_PROCESS)) {
                UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> MSG_DELAY_PROCESS has exist. do nothing.");
                return;
            }
            UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> MSG_DELAY_PROCESS not exist. send it.");
            Message messageObtainMessage = mTaskHandler.obtainMessage();
            messageObtainMessage.what = MSG_DELAY_PROCESS;
            mTaskHandler.sendMessageDelayed(messageObtainMessage, j);
        }
    }

    public static void sendEvent(Context context, int i3, UMLogDataProtocol uMLogDataProtocol, Object obj) {
        sendEventInternal(context, MSG_SEND_EVENT, i3, uMLogDataProtocol, obj, 0L);
    }

    public static void sendEventEx(Context context, int i3, UMLogDataProtocol uMLogDataProtocol, Object obj, long j) {
        sendEventInternal(context, MSG_CHECKER_TIMER, i3, uMLogDataProtocol, obj, j);
    }

    public static void sendEventInternal(Context context, int i3, int i10, UMLogDataProtocol uMLogDataProtocol, Object obj, long j) {
        if (context == null || uMLogDataProtocol == null) {
            ULog.d("--->>> Context or UMLogDataProtocol parameter cannot be null!");
            return;
        }
        UMModuleRegister.registerAppContext(context.getApplicationContext());
        if (UMModuleRegister.registerCallback(i10, uMLogDataProtocol)) {
            if (mNetTask == null || mTaskHandler == null) {
                init();
            }
            try {
                if (mTaskHandler != null) {
                    if (UMUtils.isMainProgress(context)) {
                        synchronized (mSenderInitLock) {
                            try {
                                if (mNetWorkSender == null) {
                                    UMFrUtils.syncLegacyEnvelopeIfNeeded(context);
                                    mNetWorkSender = new a(context, mTaskHandler);
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                    }
                    Message messageObtainMessage = mTaskHandler.obtainMessage();
                    messageObtainMessage.what = i3;
                    messageObtainMessage.arg1 = i10;
                    messageObtainMessage.obj = obj;
                    mTaskHandler.sendMessageDelayed(messageObtainMessage, j);
                }
            } catch (Throwable th2) {
                UMCrashManager.reportCrash(UMModuleRegister.getAppContext(), th2);
            }
        }
    }

    private static void teardown() {
        if (mNetTask != null) {
            mNetTask = null;
        }
        if (mTaskHandler != null) {
            mTaskHandler = null;
        }
        if (mNetWorkSender != null) {
            mNetWorkSender = null;
        }
    }

    public static void sendEvent(Context context, int i3, UMLogDataProtocol uMLogDataProtocol, Object obj, long j) {
        sendEventInternal(context, MSG_SEND_EVENT, i3, uMLogDataProtocol, obj, j);
    }

    public static synchronized boolean eventHasExist() {
        Handler handler = mTaskHandler;
        if (handler == null) {
            return false;
        }
        return handler.hasMessages(MSG_CHECKER_TIMER);
    }

    public static synchronized void removeEvent(int i3) {
        Handler handler = mTaskHandler;
        if (handler == null) {
            return;
        }
        handler.removeMessages(i3);
    }
}

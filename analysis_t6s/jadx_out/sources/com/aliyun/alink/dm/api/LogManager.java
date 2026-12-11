package com.aliyun.alink.dm.api;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson.TypeReference;
import com.alibaba.fastjson.parser.Feature;
import com.aliyun.alink.dm.d.a;
import com.aliyun.alink.dm.model.RequestModel;
import com.aliyun.alink.linksdk.cmp.api.ConnectSDK;
import com.aliyun.alink.linksdk.cmp.connect.channel.MqttPublishRequest;
import com.aliyun.alink.linksdk.cmp.connect.channel.MqttSubscribeRequest;
import com.aliyun.alink.linksdk.cmp.core.base.AMessage;
import com.aliyun.alink.linksdk.cmp.core.base.ARequest;
import com.aliyun.alink.linksdk.cmp.core.base.AResponse;
import com.aliyun.alink.linksdk.cmp.core.base.ConnectState;
import com.aliyun.alink.linksdk.cmp.core.listener.IConnectNotifyListener;
import com.aliyun.alink.linksdk.cmp.core.listener.IConnectSendListener;
import com.aliyun.alink.linksdk.cmp.core.listener.IConnectSubscribeListener;
import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.aliyun.alink.linksdk.tools.AError;
import com.aliyun.alink.linksdk.tools.ALog;
import com.aliyun.alink.linksdk.tools.log.IDGenerater;
import com.aliyun.alink.linksdk.tools.log.ILogDispatcher;
import com.quick.qt.analytics.autotrack.r;
import io.netty.handler.codec.rtsp.RtspHeaders;
import java.io.Serializable;
import java.io.UnsupportedEncodingException;
import java.lang.ref.WeakReference;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class LogManager {
    private static volatile LogManager INSTANCE = null;
    private static final int SEND_SDK_LOG_MESSAGE = 9;
    private static final String TAG = "LogManager";
    private MyHandler handler;
    private BaseInfo mBaseInfo;
    private int cloudLevel = 5;
    private volatile boolean logSwitch = false;
    private String configGet = "{  \"id\": 123,  \"version\": \"1.0\",  \"params\": {\"configScope\": \"device\",\"getType\": \"content\"  },  \"method\": \"thing.config.log.get\"}";
    private IConnectNotifyListener iConnectNotifyListener = new IConnectNotifyListener() { // from class: com.aliyun.alink.dm.api.LogManager.3
        @Override // com.aliyun.alink.linksdk.cmp.core.listener.IConnectNotifyListener
        public void onNotify(String str, String str2, AMessage aMessage) {
            String str3;
            JSONObject jSONObject;
            JSONObject jSONObject2;
            if (aMessage == null) {
                return;
            }
            try {
                str3 = new String((byte[]) aMessage.data, "UTF-8");
            } catch (UnsupportedEncodingException e10) {
                e10.printStackTrace();
                str3 = "";
            }
            if (!ConnectSDK.getInstance().getPersistentConnectId().equals(str) || TextUtils.isEmpty(str2) || !str2.contains("/thing/config/log/push") || aMessage.data == null) {
                return;
            }
            try {
                JSONObject object = JSON.parseObject(str3);
                if (object == null || (jSONObject = object.getJSONObject("params")) == null || (jSONObject2 = jSONObject.getJSONObject("content")) == null) {
                    return;
                }
                String string = jSONObject2.getString("logLevel");
                int iIntValue = jSONObject2.getInteger(RtspHeaders.Values.MODE).intValue();
                if (string != null) {
                    LogManager logManager = LogManager.this;
                    logManager.cloudLevel = logManager.levelTranslate2Int(string);
                }
                if (iIntValue == 0) {
                    ALog.i(LogManager.TAG, "update log post switch from cloud result: disabled.");
                    LogManager.this.logSwitch = false;
                } else {
                    ALog.i(LogManager.TAG, "update log post switch from cloud result: enabled.");
                    LogManager.this.logSwitch = true;
                }
            } catch (Exception unused) {
                ALog.w(LogManager.TAG, "/thing/config/log/push downstream data invalid.");
            }
        }

        @Override // com.aliyun.alink.linksdk.cmp.core.listener.IConnectNotifyListener
        public boolean shouldHandle(String str, String str2) {
            return true;
        }

        @Override // com.aliyun.alink.linksdk.cmp.core.listener.IConnectNotifyListener
        public void onConnectStateChange(String str, ConnectState connectState) {
        }
    };
    private IConnectSendListener iConnectSendListener = new IConnectSendListener() { // from class: com.aliyun.alink.dm.api.LogManager.4
        @Override // com.aliyun.alink.linksdk.cmp.core.listener.IConnectSendListener
        public void onFailure(ARequest aRequest, AError aError) {
            ALog.e(LogManager.TAG, "onFailure() called with: aRequest = [" + aRequest + "], aError = [" + aError + "]");
        }

        @Override // com.aliyun.alink.linksdk.cmp.core.listener.IConnectSendListener
        public void onResponse(ARequest aRequest, AResponse aResponse) {
            String str;
            Object obj;
            JSONObject jSONObject;
            JSONObject jSONObject2;
            if (!(aRequest instanceof MqttPublishRequest) || (str = ((MqttPublishRequest) aRequest).topic) == null || !str.contains("/thing/config/log/get") || aResponse == null || (obj = aResponse.data) == null) {
                return;
            }
            try {
                JSONObject object = JSON.parseObject(obj.toString());
                if (object == null || (jSONObject = object.getJSONObject("data")) == null || (jSONObject2 = jSONObject.getJSONObject("content")) == null) {
                    return;
                }
                String string = jSONObject2.getString("logLevel");
                int iIntValue = jSONObject2.getInteger(RtspHeaders.Values.MODE).intValue();
                if (string != null) {
                    LogManager logManager = LogManager.this;
                    logManager.cloudLevel = logManager.levelTranslate2Int(string);
                }
                if (iIntValue == 0) {
                    ALog.i(LogManager.TAG, "get log post switch result: disabled.");
                    LogManager.this.logSwitch = false;
                } else {
                    ALog.i(LogManager.TAG, "get log post switch result: enabled.");
                    LogManager.this.logSwitch = true;
                }
            } catch (Exception unused) {
                ALog.w(LogManager.TAG, "/thing/config/log/get_reply downstream data invalid.");
            }
        }
    };

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class MyHandler extends Handler {
        private WeakReference<LogManager> mWeakReference;

        public MyHandler(LogManager logManager, Looper looper) {
            super(looper);
            this.mWeakReference = new WeakReference<>(logManager);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            LogManager logManager = this.mWeakReference.get();
            if (message == null || message.what != 9 || logManager == null) {
                return;
            }
            String str = (String) message.obj;
            int i3 = message.arg1;
            if (i3 < logManager.cloudLevel) {
                return;
            }
            RecLog recLog = new RecLog();
            recLog.setMsg(str);
            recLog.setLogLevel(i3);
            logManager.postLog(recLog, (IConnectSendListener) null);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public class Param implements Serializable {
        private String code;
        private String logContent;
        private String logLevel;
        private String module;
        private String traceContext;
        private String utcTime;

        public Param() {
        }

        public String getCode() {
            return this.code;
        }

        public String getLogContent() {
            return this.logContent;
        }

        public String getLogLevel() {
            return this.logLevel;
        }

        public String getModule() {
            return this.module;
        }

        public String getTraceContext() {
            return this.traceContext;
        }

        public String getUtcTime() {
            return this.utcTime;
        }

        public void setCode(String str) {
            this.code = str;
        }

        public void setLogContent(String str) {
            this.logContent = str;
        }

        public void setLogLevel(String str) {
            this.logLevel = str;
        }

        public void setModule(String str) {
            this.module = str;
        }

        public void setTraceContext(String str) {
            this.traceContext = str;
        }

        public void setUtcTime(String str) {
            this.utcTime = str;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class RecLog {
        private int logLevel;
        private String msg;

        public int getLogLevel() {
            return this.logLevel;
        }

        public String getMsg() {
            return this.msg;
        }

        public void setLogLevel(int i3) {
            this.logLevel = i3;
        }

        public void setMsg(String str) {
            this.msg = str;
        }
    }

    private LogManager(BaseInfo baseInfo) {
        this.mBaseInfo = null;
        this.handler = null;
        this.mBaseInfo = baseInfo;
        HandlerThread handlerThread = new HandlerThread("sdk_log_thread");
        handlerThread.start();
        this.handler = new MyHandler(this, handlerThread.getLooper());
    }

    private void configGet() {
        if (this.mBaseInfo == null) {
            return;
        }
        RequestModel requestModel = (RequestModel) JSON.parseObject(this.configGet, new TypeReference<RequestModel<Map>>() { // from class: com.aliyun.alink.dm.api.LogManager.2
        }.getType(), new Feature[0]);
        requestModel.f14889id = String.valueOf(IDGenerater.generateId());
        String strReplace = a.f14838f.replace(TmpConstant.URI_PRODUCT_PRODUCT_REPLACE, this.mBaseInfo.productKey).replace(TmpConstant.URI_PRODUCT_DEVICE_REPLACE, this.mBaseInfo.deviceName);
        MqttPublishRequest mqttPublishRequest = new MqttPublishRequest();
        mqttPublishRequest.topic = strReplace;
        mqttPublishRequest.msgId = String.valueOf(IDGenerater.generateId());
        mqttPublishRequest.qos = 1;
        mqttPublishRequest.payloadObj = requestModel.toString();
        mqttPublishRequest.isRPC = true;
        ConnectSDK.getInstance().send(mqttPublishRequest, this.iConnectSendListener);
    }

    public static LogManager getInstance(BaseInfo baseInfo) {
        if (INSTANCE == null) {
            synchronized (LogManager.class) {
                try {
                    if (INSTANCE == null) {
                        return new LogManager(baseInfo);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return INSTANCE;
    }

    private static String getStringDate() {
        return new SimpleDateFormat(r.c).format(new Date());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int levelTranslate2Int(String str) {
        if ("DEBUG".equals(str)) {
            return 3;
        }
        if ("INFO".equals(str)) {
            return 4;
        }
        if ("WARN".equals(str)) {
            return 5;
        }
        return (!"ERROR".equals(str) && "FATAL".equals(str)) ? 7 : 6;
    }

    private String levelTranslate2String(int i3) {
        if (i3 <= 3) {
            return "DEBUG";
        }
        if (i3 == 4) {
            return "INFO";
        }
        if (i3 == 5) {
            return "WARN";
        }
        return i3 == 6 ? "ERROR" : "FATAL";
    }

    public void deinit() {
        try {
            MyHandler myHandler = this.handler;
            if (myHandler != null) {
                myHandler.removeCallbacksAndMessages(null);
            }
            this.logSwitch = false;
            this.cloudLevel = 5;
        } catch (Exception unused) {
        }
    }

    public void init(final DMConfigParams dMConfigParams) {
        this.cloudLevel = 5;
        ALog.setLogDispatcher(new ILogDispatcher() { // from class: com.aliyun.alink.dm.api.LogManager.1
            @Override // com.aliyun.alink.linksdk.tools.log.ILogDispatcher
            public void log(int i3, String str, String str2) {
                DMConfigParams dMConfigParams2 = dMConfigParams;
                if (dMConfigParams2 == null || !dMConfigParams2.enableSDKLogPush || i3 < LogManager.this.cloudLevel || LogManager.this.handler == null) {
                    return;
                }
                try {
                    Message messageObtain = Message.obtain();
                    messageObtain.what = 9;
                    messageObtain.obj = str + "：" + str2;
                    messageObtain.arg1 = i3;
                    LogManager.this.handler.sendMessage(messageObtain);
                } catch (Exception unused) {
                }
            }
        });
        configGet();
        com.aliyun.alink.dm.g.a.c().a(this.iConnectNotifyListener);
    }

    /* JADX WARN: Type inference failed for: r5v5, types: [T, java.util.ArrayList] */
    public void postLog(RecLog recLog, IConnectSendListener iConnectSendListener) {
        try {
            if (!this.logSwitch) {
                if (iConnectSendListener != null) {
                    iConnectSendListener.onFailure(null, DMErrorCode.getErrorCode(DMErrorCode.DM_LOG_POST_SWITCH_IS_OFF, 0, "log post switch is off."));
                    return;
                }
                return;
            }
            if (recLog != null && !TextUtils.isEmpty(recLog.msg)) {
                if (this.mBaseInfo == null) {
                    if (iConnectSendListener != null) {
                        iConnectSendListener.onFailure(null, DMErrorCode.getErrorCode(DMErrorCode.ERROR_PARAMS_ERROR, 0, "post log failed, init base info is empty."));
                        return;
                    }
                    return;
                }
                MqttPublishRequest mqttPublishRequest = new MqttPublishRequest();
                mqttPublishRequest.qos = 0;
                mqttPublishRequest.isRPC = false;
                mqttPublishRequest.topic = a.f14840h.replace(TmpConstant.URI_PRODUCT_PRODUCT_REPLACE, this.mBaseInfo.productKey).replace(TmpConstant.URI_PRODUCT_DEVICE_REPLACE, this.mBaseInfo.deviceName);
                mqttPublishRequest.msgId = String.valueOf(IDGenerater.generateId());
                Param param = new Param();
                String strLevelTranslate2String = levelTranslate2String(recLog.logLevel);
                param.utcTime = getStringDate();
                param.logLevel = strLevelTranslate2String;
                param.module = "ALK-LK";
                param.code = "";
                param.logContent = recLog.msg;
                ?? arrayList = new ArrayList();
                arrayList.add(param);
                RequestModel requestModel = new RequestModel();
                requestModel.method = "thing.log.post";
                requestModel.f14889id = mqttPublishRequest.msgId;
                requestModel.version = "1.0";
                requestModel.params = arrayList;
                mqttPublishRequest.payloadObj = requestModel.toString();
                ConnectSDK.getInstance().send(mqttPublishRequest, iConnectSendListener);
                return;
            }
            if (iConnectSendListener != null) {
                iConnectSendListener.onFailure(null, DMErrorCode.getErrorCode(DMErrorCode.ERROR_PARAMS_ERROR, 0, "post log data is empty."));
            }
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    public void setCloudLevel(int i3) {
        this.cloudLevel = i3;
    }

    public void subscribe(IConnectSubscribeListener iConnectSubscribeListener) {
        if (this.mBaseInfo == null) {
            IConnectSendListener iConnectSendListener = this.iConnectSendListener;
            if (iConnectSendListener != null) {
                iConnectSendListener.onFailure(null, DMErrorCode.getErrorCode(DMErrorCode.ERROR_PARAMS_ERROR, 0, "post log failed, init base info is empty."));
                return;
            }
            return;
        }
        MqttSubscribeRequest mqttSubscribeRequest = new MqttSubscribeRequest();
        mqttSubscribeRequest.isSubscribe = true;
        mqttSubscribeRequest.topic = a.f14837e.replace(TmpConstant.URI_PRODUCT_PRODUCT_REPLACE, this.mBaseInfo.productKey).replace(TmpConstant.URI_PRODUCT_DEVICE_REPLACE, this.mBaseInfo.deviceName);
        mqttSubscribeRequest.qos = 1;
        ConnectSDK.getInstance().subscribe(ConnectSDK.getInstance().getPersistentConnectId(), mqttSubscribeRequest, iConnectSubscribeListener);
    }

    private void postLog(RequestModel requestModel, IConnectSendListener iConnectSendListener) {
        try {
            if (this.logSwitch) {
                if (this.mBaseInfo == null) {
                    if (iConnectSendListener != null) {
                        iConnectSendListener.onFailure(null, DMErrorCode.getErrorCode(DMErrorCode.ERROR_PARAMS_ERROR, 0, "post log failed, init base info is empty."));
                        return;
                    }
                    return;
                }
                MqttPublishRequest mqttPublishRequest = new MqttPublishRequest();
                mqttPublishRequest.qos = 0;
                mqttPublishRequest.isRPC = false;
                mqttPublishRequest.topic = a.f14840h.replace(TmpConstant.URI_PRODUCT_PRODUCT_REPLACE, this.mBaseInfo.productKey).replace(TmpConstant.URI_PRODUCT_DEVICE_REPLACE, this.mBaseInfo.deviceName);
                mqttPublishRequest.msgId = String.valueOf(IDGenerater.generateId());
                mqttPublishRequest.payloadObj = requestModel.toString();
                ConnectSDK.getInstance().send(mqttPublishRequest, iConnectSendListener);
            }
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }
}

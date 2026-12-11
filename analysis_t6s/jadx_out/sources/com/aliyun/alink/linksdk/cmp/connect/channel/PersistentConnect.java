package com.aliyun.alink.linksdk.cmp.connect.channel;

import android.content.Context;
import android.text.TextUtils;
import androidx.compose.foundation.text.o;
import androidx.media3.common.d;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.aliyun.alink.linksdk.channel.core.base.IOnCallListener;
import com.aliyun.alink.linksdk.channel.core.persistent.IOnRrpcResponseHandle;
import com.aliyun.alink.linksdk.channel.core.persistent.IOnSubscribeListener;
import com.aliyun.alink.linksdk.channel.core.persistent.IOnSubscribeRrpcListener;
import com.aliyun.alink.linksdk.channel.core.persistent.PersistentConnectState;
import com.aliyun.alink.linksdk.channel.core.persistent.PersistentInitParams;
import com.aliyun.alink.linksdk.channel.core.persistent.PersistentNet;
import com.aliyun.alink.linksdk.channel.core.persistent.event.IConnectionStateListener;
import com.aliyun.alink.linksdk.channel.core.persistent.event.IOnPushListener;
import com.aliyun.alink.linksdk.channel.core.persistent.event.PersistentEventDispatcher;
import com.aliyun.alink.linksdk.channel.core.persistent.mqtt.MqttConfigure;
import com.aliyun.alink.linksdk.channel.core.persistent.mqtt.MqttInitParams;
import com.aliyun.alink.linksdk.channel.core.persistent.mqtt.request.MqttSubscribeRequestParams;
import com.aliyun.alink.linksdk.cmp.api.CommonResource;
import com.aliyun.alink.linksdk.cmp.api.ResourceRequest;
import com.aliyun.alink.linksdk.cmp.core.base.AConnect;
import com.aliyun.alink.linksdk.cmp.core.base.AConnectConfig;
import com.aliyun.alink.linksdk.cmp.core.base.AMessage;
import com.aliyun.alink.linksdk.cmp.core.base.ARequest;
import com.aliyun.alink.linksdk.cmp.core.base.AResource;
import com.aliyun.alink.linksdk.cmp.core.base.AResponse;
import com.aliyun.alink.linksdk.cmp.core.base.CmpError;
import com.aliyun.alink.linksdk.cmp.core.base.ConnectState;
import com.aliyun.alink.linksdk.cmp.core.listener.IBaseListener;
import com.aliyun.alink.linksdk.cmp.core.listener.IConnectAuth;
import com.aliyun.alink.linksdk.cmp.core.listener.IConnectInitListener;
import com.aliyun.alink.linksdk.cmp.core.listener.IConnectNotifyListener;
import com.aliyun.alink.linksdk.cmp.core.listener.IConnectResourceRegister;
import com.aliyun.alink.linksdk.cmp.core.listener.IConnectRrpcHandle;
import com.aliyun.alink.linksdk.cmp.core.listener.IConnectRrpcListener;
import com.aliyun.alink.linksdk.cmp.core.listener.IConnectSendListener;
import com.aliyun.alink.linksdk.cmp.core.listener.IConnectSubscribeListener;
import com.aliyun.alink.linksdk.cmp.core.listener.IConnectUnscribeListener;
import com.aliyun.alink.linksdk.cmp.core.listener.IResourceRequestListener;
import com.aliyun.alink.linksdk.cmp.core.listener.IResourceResponseListener;
import com.aliyun.alink.linksdk.cmp.core.util.CallbackHelper;
import com.aliyun.alink.linksdk.cmp.core.util.ClassSwitchHelper;
import com.aliyun.alink.linksdk.tools.AError;
import com.aliyun.alink.linksdk.tools.ALog;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class PersistentConnect extends AConnect implements IConnectResourceRegister, IConnectAuth<Map<String, String>> {
    public static final String CONNECT_ID = "LINK_PERSISTENT";
    private static final String TAG = "PersistentConnect";
    private static Boolean mFilterSwitch = Boolean.FALSE;
    public static Boolean mNotifyReceivedMsgOnMainThread;
    public static Boolean mNotifySendResultOnMainThread;
    public static Boolean mNotifyTunnelStateOnMainThread;
    private PersistentConnectConfig config;
    private Context context;
    private IConnectInitListener initListener;
    private MqttInitParams initParams;
    private Queue<String> pushMsgIdQueue;
    private ChannelStateListener channelStateListener = null;
    private DownstreamListener downstreamListener = null;
    private PersistentConnectInfo persistentConnectInfo = null;
    private AtomicBoolean isDestroyed = new AtomicBoolean(false);
    private int PUSH_MSGID_QUEUE_MAX = 100;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public class ChannelStateListener implements IConnectionStateListener {
        private ChannelStateListener() {
        }

        @Override // com.aliyun.alink.linksdk.channel.core.persistent.event.IConnectionStateListener
        public void onConnectFail(String str) {
            ALog.d(PersistentConnect.TAG, "onConnectFail()");
            if (PersistentConnect.this.initListener != null) {
                AError aErrorMQTT_CONNECT_FAIL = CmpError.MQTT_CONNECT_FAIL();
                aErrorMQTT_CONNECT_FAIL.setSubMsg(str);
                try {
                    aErrorMQTT_CONNECT_FAIL = (AError) JSON.parseObject(str, AError.class);
                } catch (Exception e10) {
                    ALog.d(PersistentConnect.TAG, "onConnectFail() e:" + e10.toString());
                }
                PersistentConnect.this.initListener.onFailure(aErrorMQTT_CONNECT_FAIL);
            }
            PersistentConnect.this.updateConnectState(ConnectState.CONNECTFAIL);
        }

        @Override // com.aliyun.alink.linksdk.channel.core.persistent.event.IConnectionStateListener
        public void onConnected() {
            ALog.d(PersistentConnect.TAG, "onConnected()");
            if (PersistentConnect.this.initListener != null) {
                PersistentConnect.this.initListener.onSuccess();
                PersistentConnect.this.initListener = null;
            }
            PersistentConnect.this.updateConnectState(ConnectState.CONNECTED);
            PersistentConnect.this.updateConnectInfo();
        }

        @Override // com.aliyun.alink.linksdk.channel.core.persistent.event.IConnectionStateListener
        public void onDisconnect() {
            ALog.d(PersistentConnect.TAG, "onDisconnect()");
            PersistentConnect.this.updateConnectState(ConnectState.DISCONNECTED);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public class DownstreamListener implements IOnPushListener {
        private DownstreamListener() {
        }

        private String getMsgId(String str) {
            try {
                JSONObject object = JSON.parseObject(str);
                if (object == null || !object.containsKey("id")) {
                    return null;
                }
                return object.getString("id");
            } catch (Exception e10) {
                ALog.d(PersistentConnect.TAG, "getMsgId(),error = " + e10.toString());
                return null;
            }
        }

        private String getShortTopic(String str) {
            if (TextUtils.isEmpty(str)) {
                return str;
            }
            String str2 = "/sys/" + PersistentConnect.this.initParams.productKey + "/" + PersistentConnect.this.initParams.deviceName;
            if (str.contains(str2)) {
                str = str.replace(str2, "");
            }
            return str.contains("/app/down") ? str.replace("/app/down", "") : str;
        }

        @Override // com.aliyun.alink.linksdk.channel.core.persistent.event.IOnPushListener
        public void onCommand(String str, byte[] bArr) {
            String str2;
            d.y("onCommand(),topic = ", str, PersistentConnect.TAG);
            if (((AConnect) PersistentConnect.this).notifyListener == null) {
                return;
            }
            String str3 = "";
            try {
                str2 = new String(bArr, "UTF-8");
                try {
                    ALog.d(PersistentConnect.TAG, "onCommand(),raw data = " + Arrays.toString(bArr));
                } catch (Exception unused) {
                    str3 = str2;
                    ALog.d(PersistentConnect.TAG, "onCommand(), to data error");
                    str2 = str3;
                }
            } catch (Exception unused2) {
            }
            String msgId = getMsgId(str2);
            if (PersistentConnect.mFilterSwitch.booleanValue() && !TextUtils.isEmpty(msgId)) {
                if (PersistentConnect.this.pushMsgIdQueue == null) {
                    PersistentConnect.this.pushMsgIdQueue = new LinkedList();
                }
                String strO = o.o(str, "_", msgId);
                if (PersistentConnect.this.pushMsgIdQueue.contains(strO)) {
                    ALog.e(PersistentConnect.TAG, "duplicated msgId, filtered");
                    return;
                } else if (PersistentConnect.this.pushMsgIdQueue.size() < PersistentConnect.this.PUSH_MSGID_QUEUE_MAX) {
                    PersistentConnect.this.pushMsgIdQueue.offer(strO);
                } else {
                    PersistentConnect.this.pushMsgIdQueue.poll();
                    PersistentConnect.this.pushMsgIdQueue.offer(strO);
                }
            }
            AMessage aMessage = new AMessage();
            aMessage.data = bArr;
            ((AConnect) PersistentConnect.this).notifyListener.onNotify(PersistentConnect.CONNECT_ID, str, aMessage);
        }

        @Override // com.aliyun.alink.linksdk.channel.core.persistent.event.IOnPushListener
        public boolean shouldHandle(String str) {
            d.y("shouldHandle(),topic =", str, PersistentConnect.TAG);
            if (((AConnect) PersistentConnect.this).notifyListener == null) {
                return false;
            }
            return ((AConnect) PersistentConnect.this).notifyListener.shouldHandle(PersistentConnect.CONNECT_ID, str);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public class SubscribeRrpcListener implements IOnSubscribeRrpcListener {
        private IResourceRequestListener listener;
        private AResource resource;

        public SubscribeRrpcListener(AResource aResource, IResourceRequestListener iResourceRequestListener) {
            this.resource = aResource;
            this.listener = iResourceRequestListener;
        }

        @Override // com.aliyun.alink.linksdk.channel.core.persistent.IOnSubscribeRrpcListener
        public boolean needUISafety() {
            return true;
        }

        @Override // com.aliyun.alink.linksdk.channel.core.persistent.IOnSubscribeRrpcListener
        public void onReceived(String str, com.aliyun.alink.linksdk.channel.core.persistent.PersistentRequest persistentRequest, final IOnRrpcResponseHandle iOnRrpcResponseHandle) {
            d.y("SubscribeRrpcListener, onReceived(), topic = ", str, PersistentConnect.TAG);
            if (this.listener != null) {
                ResourceRequest resourceRequest = new ResourceRequest();
                resourceRequest.topic = str;
                resourceRequest.payloadObj = persistentRequest.payloadObj;
                resourceRequest.context = persistentRequest;
                this.listener.onHandleRequest(this.resource, resourceRequest, new IResourceResponseListener() { // from class: com.aliyun.alink.linksdk.cmp.connect.channel.PersistentConnect.SubscribeRrpcListener.1
                    @Override // com.aliyun.alink.linksdk.cmp.core.listener.IResourceResponseListener
                    public void onResponse(AResource aResource, ResourceRequest resourceRequest2, Object obj) {
                        String str2;
                        ALog.d(PersistentConnect.TAG, "SubscribeRrpcListener, onReceived(),onResponse() call");
                        if (aResource != null) {
                            boolean z10 = aResource instanceof MqttResource;
                            if ((z10 || (aResource instanceof CommonResource)) && obj != null && (obj instanceof AResponse)) {
                                if (z10) {
                                    str2 = ((MqttResource) aResource).replyTopic;
                                } else {
                                    str2 = aResource instanceof CommonResource ? ((CommonResource) aResource).replyTopic : "";
                                }
                                d.y("SubscribeRrpcListener, onReceived(), onResponse(), rrpc rsp, replytopic = ", str2, PersistentConnect.TAG);
                                iOnRrpcResponseHandle.onRrpcResponse(str2, ClassSwitchHelper.aRspCmpToChannel((AResponse) obj));
                            }
                        }
                    }
                });
            }
        }

        @Override // com.aliyun.alink.linksdk.channel.core.persistent.IOnSubscribeRrpcListener
        public void onResponseFailed(String str, com.aliyun.alink.linksdk.channel.core.base.AError aError) {
            d.y("SubscribeRrpcListener, onResponseFailed(), topic = ", str, PersistentConnect.TAG);
            IResourceRequestListener iResourceRequestListener = this.listener;
            if (iResourceRequestListener != null) {
                iResourceRequestListener.onFailure(ClassSwitchHelper.aErrorChannelToCmp(aError));
            }
        }

        @Override // com.aliyun.alink.linksdk.channel.core.persistent.IOnSubscribeRrpcListener
        public void onResponseSuccess(String str) {
            d.y("SubscribeRrpcListener, onResponseSuccess(), topic = ", str, PersistentConnect.TAG);
            IResourceRequestListener iResourceRequestListener = this.listener;
            if (iResourceRequestListener != null) {
                iResourceRequestListener.onSuccess();
            }
        }

        @Override // com.aliyun.alink.linksdk.channel.core.persistent.IOnSubscribeRrpcListener
        public void onSubscribeFailed(String str, com.aliyun.alink.linksdk.channel.core.base.AError aError) {
            d.y("SubscribeRrpcListener, onSubscribeFailed(), topic = ", str, PersistentConnect.TAG);
            IResourceRequestListener iResourceRequestListener = this.listener;
            if (iResourceRequestListener != null) {
                iResourceRequestListener.onFailure(ClassSwitchHelper.aErrorChannelToCmp(aError));
            }
        }

        @Override // com.aliyun.alink.linksdk.channel.core.persistent.IOnSubscribeRrpcListener
        public void onSubscribeSuccess(String str) {
            d.y("SubscribeRrpcListener, onSubscribeSuccess(), topic = ", str, PersistentConnect.TAG);
            IResourceRequestListener iResourceRequestListener = this.listener;
            if (iResourceRequestListener != null) {
                iResourceRequestListener.onSuccess();
            }
        }
    }

    static {
        Boolean bool = Boolean.TRUE;
        mNotifySendResultOnMainThread = bool;
        mNotifyReceivedMsgOnMainThread = bool;
        mNotifyTunnelStateOnMainThread = bool;
    }

    private void initChannel() {
        ALog.d(TAG, "initChannel()");
        if (PersistentNet.getInstance().getConnectState() != PersistentConnectState.CONNECTED) {
            PersistentNet.getInstance().init(this.context, this.initParams);
            return;
        }
        ALog.d(TAG, "initChannel(), already connected");
        updateConnectState(ConnectState.CONNECTED);
        updateConnectInfo();
        IConnectInitListener iConnectInitListener = this.initListener;
        if (iConnectInitListener != null) {
            iConnectInitListener.onSuccess();
        }
    }

    public static void toggleFilterSwitch(Boolean bool) {
        mFilterSwitch = bool;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateConnectInfo() {
        ALog.d(TAG, "updateConnectInfo()");
        PersistentInitParams initParams = PersistentNet.getInstance().getInitParams();
        if (initParams == null || !(initParams instanceof MqttInitParams)) {
            return;
        }
        if (this.persistentConnectInfo == null) {
            this.persistentConnectInfo = new PersistentConnectInfo();
        }
        PersistentConnectInfo persistentConnectInfo = this.persistentConnectInfo;
        MqttInitParams mqttInitParams = (MqttInitParams) initParams;
        persistentConnectInfo.productKey = mqttInitParams.productKey;
        persistentConnectInfo.deviceName = mqttInitParams.deviceName;
        this.connectInfo = persistentConnectInfo;
    }

    public boolean getIsDestroyed() {
        AtomicBoolean atomicBoolean = this.isDestroyed;
        return atomicBoolean != null && atomicBoolean.get();
    }

    @Override // com.aliyun.alink.linksdk.cmp.core.base.AConnect
    public void init(Context context, AConnectConfig aConnectConfig, IConnectInitListener iConnectInitListener) {
        ALog.d(TAG, "init(),call");
        if (context == null || aConnectConfig == null || !(aConnectConfig instanceof PersistentConnectConfig) || !aConnectConfig.checkVaild()) {
            ALog.d(TAG, "init()，params error");
            CallbackHelper.paramError(iConnectInitListener, "init, cxt or config is invalid");
            return;
        }
        this.isDestroyed.set(false);
        this.connectId = CONNECT_ID;
        if (this.channelStateListener == null) {
            this.channelStateListener = new ChannelStateListener();
        }
        PersistentEventDispatcher.getInstance().registerOnTunnelStateListener(this.channelStateListener, mNotifyTunnelStateOnMainThread.booleanValue());
        if (this.downstreamListener == null) {
            this.downstreamListener = new DownstreamListener();
            PersistentEventDispatcher.getInstance().registerOnPushListener(this.downstreamListener, mNotifyReceivedMsgOnMainThread.booleanValue());
        }
        if (PersistentNet.getInstance().getConnectState() == PersistentConnectState.CONNECTED) {
            ALog.d(TAG, "initChannel(), already connected");
            updateConnectState(ConnectState.CONNECTED);
            updateConnectInfo();
            if (iConnectInitListener != null) {
                iConnectInitListener.onSuccess();
                return;
            }
            return;
        }
        this.context = context;
        PersistentConnectConfig persistentConnectConfig = (PersistentConnectConfig) aConnectConfig;
        this.config = persistentConnectConfig;
        this.initListener = iConnectInitListener;
        if (persistentConnectConfig.isInitUpdateFlag) {
            if (iConnectInitListener != null) {
                iConnectInitListener.onFailure(null);
                return;
            }
            return;
        }
        updateConnectState(ConnectState.CONNECTING);
        if (!TextUtils.isEmpty(persistentConnectConfig.channelHost)) {
            ALog.d(TAG, "init(),update host env config");
            MqttConfigure.mqttHost = persistentConnectConfig.channelHost;
            MqttConfigure.isCheckRootCrt = persistentConnectConfig.isCheckChannelRootCrt;
            MqttConfigure.mqttRootCrtFile = persistentConnectConfig.channelRootCrtFile;
        }
        if (TextUtils.isEmpty(persistentConnectConfig.productKey) || TextUtils.isEmpty(persistentConnectConfig.deviceName)) {
            ALog.d(TAG, "init(),need prepare auth");
            if (iConnectInitListener != null) {
                iConnectInitListener.onPrepareAuth(this);
                return;
            }
            return;
        }
        MqttInitParams mqttInitParams = new MqttInitParams(persistentConnectConfig.productKey, persistentConnectConfig.productSecret, persistentConnectConfig.deviceName, persistentConnectConfig.deviceSecret, persistentConnectConfig.secureMode);
        this.initParams = mqttInitParams;
        mqttInitParams.receiveOfflineMsg = persistentConnectConfig.receiveOfflineMsg;
        initChannel();
    }

    @Override // com.aliyun.alink.linksdk.cmp.core.base.AConnect
    public void onDestroy() {
        ALog.d(TAG, "onDestroy()");
        this.isDestroyed.set(true);
        if (this.channelStateListener != null) {
            PersistentEventDispatcher.getInstance().unregisterOnTunnelStateListener(this.channelStateListener);
            this.channelStateListener = null;
        }
        if (this.downstreamListener != null) {
            PersistentEventDispatcher.getInstance().unregisterOnPushListener(this.downstreamListener);
            this.downstreamListener = null;
        }
        PersistentNet.getInstance().destroy();
        updateConnectState(ConnectState.DISCONNECTED);
        this.connectInfo = null;
    }

    @Override // com.aliyun.alink.linksdk.cmp.core.listener.IConnectAuth
    public void onPrepareAuthFail(AError aError) {
        ALog.d(TAG, "onPrepareFail()");
        IConnectInitListener iConnectInitListener = this.initListener;
        if (iConnectInitListener != null) {
            iConnectInitListener.onFailure(aError);
            this.initListener = null;
        }
    }

    @Override // com.aliyun.alink.linksdk.cmp.core.listener.IConnectResourceRegister
    public void publishResource(AResource aResource, final IBaseListener iBaseListener) {
        ALog.d(TAG, "publishResource()");
        boolean z10 = aResource instanceof MqttResource;
        if (!z10 && !(aResource instanceof CommonResource)) {
            if (iBaseListener != null) {
                iBaseListener.onFailure(CmpError.UNSUPPORT());
                return;
            }
            return;
        }
        MqttPublishRequest mqttPublishRequest = new MqttPublishRequest();
        mqttPublishRequest.isRPC = false;
        if (z10) {
            MqttResource mqttResource = (MqttResource) aResource;
            mqttPublishRequest.topic = mqttResource.topic;
            mqttPublishRequest.payloadObj = mqttResource.content;
        } else if (aResource instanceof CommonResource) {
            CommonResource commonResource = (CommonResource) aResource;
            mqttPublishRequest.topic = commonResource.topic;
            mqttPublishRequest.payloadObj = commonResource.payload;
        }
        ALog.d(TAG, "send()");
        send(mqttPublishRequest, new IConnectSendListener() { // from class: com.aliyun.alink.linksdk.cmp.connect.channel.PersistentConnect.5
            @Override // com.aliyun.alink.linksdk.cmp.core.listener.IConnectSendListener
            public void onFailure(ARequest aRequest, AError aError) {
                IBaseListener iBaseListener2 = iBaseListener;
                if (iBaseListener2 != null) {
                    iBaseListener2.onFailure(aError);
                }
            }

            @Override // com.aliyun.alink.linksdk.cmp.core.listener.IConnectSendListener
            public void onResponse(ARequest aRequest, AResponse aResponse) {
                IBaseListener iBaseListener2 = iBaseListener;
                if (iBaseListener2 != null) {
                    iBaseListener2.onSuccess();
                }
            }
        });
    }

    @Override // com.aliyun.alink.linksdk.cmp.core.listener.IConnectResourceRegister
    public void registerResource(AResource aResource, IResourceRequestListener iResourceRequestListener) {
        MqttResource mqttResourceCommonResToMqttRes;
        ALog.d(TAG, "registerResource()");
        boolean z10 = aResource instanceof MqttResource;
        if (!z10 && !(aResource instanceof CommonResource)) {
            if (iResourceRequestListener != null) {
                iResourceRequestListener.onFailure(CmpError.UNSUPPORT());
            }
        } else {
            if (z10) {
                mqttResourceCommonResToMqttRes = (MqttResource) aResource;
            } else {
                mqttResourceCommonResToMqttRes = aResource instanceof CommonResource ? ClassSwitchHelper.commonResToMqttRes((CommonResource) aResource) : null;
            }
            PersistentNet.getInstance().subscribeRrpc(mqttResourceCommonResToMqttRes.topic, new SubscribeRrpcListener(aResource, iResourceRequestListener));
        }
    }

    @Override // com.aliyun.alink.linksdk.cmp.core.base.AConnect
    public void send(final ARequest aRequest, final IConnectSendListener iConnectSendListener) {
        ALog.d(TAG, "send()");
        if (aRequest instanceof MqttPublishRequest) {
            PersistentNet.getInstance().asyncSend(ClassSwitchHelper.mqttPubReqCmpToChannel((MqttPublishRequest) aRequest), new IOnCallListener() { // from class: com.aliyun.alink.linksdk.cmp.connect.channel.PersistentConnect.1
                @Override // com.aliyun.alink.linksdk.channel.core.base.IOnCallListener
                public boolean needUISafety() {
                    return PersistentConnect.mNotifySendResultOnMainThread.booleanValue();
                }

                @Override // com.aliyun.alink.linksdk.channel.core.base.IOnCallListener
                public void onFailed(com.aliyun.alink.linksdk.channel.core.base.ARequest aRequest2, com.aliyun.alink.linksdk.channel.core.base.AError aError) {
                    IConnectSendListener iConnectSendListener2 = iConnectSendListener;
                    if (iConnectSendListener2 == null) {
                        return;
                    }
                    iConnectSendListener2.onFailure(aRequest, ClassSwitchHelper.aErrorChannelToCmp(aError));
                }

                @Override // com.aliyun.alink.linksdk.channel.core.base.IOnCallListener
                public void onSuccess(com.aliyun.alink.linksdk.channel.core.base.ARequest aRequest2, com.aliyun.alink.linksdk.channel.core.base.AResponse aResponse) {
                    IConnectSendListener iConnectSendListener2 = iConnectSendListener;
                    if (iConnectSendListener2 == null) {
                        return;
                    }
                    iConnectSendListener2.onResponse(aRequest, ClassSwitchHelper.aRspChannelToCmp(aResponse));
                }
            });
        }
    }

    @Override // com.aliyun.alink.linksdk.cmp.core.base.AConnect
    public void setNotifyListener(IConnectNotifyListener iConnectNotifyListener) {
        ALog.d(TAG, "setNotifyListener(), listener = " + iConnectNotifyListener);
        if (this.downstreamListener == null) {
            this.downstreamListener = new DownstreamListener();
            PersistentEventDispatcher.getInstance().registerOnPushListener(this.downstreamListener, mNotifyReceivedMsgOnMainThread.booleanValue());
        }
        super.setNotifyListener(iConnectNotifyListener);
    }

    @Override // com.aliyun.alink.linksdk.cmp.core.base.AConnect
    public void subscribe(ARequest aRequest, final IConnectSubscribeListener iConnectSubscribeListener) {
        ALog.d(TAG, "subscribe()");
        if (aRequest instanceof MqttSubscribeRequest) {
            MqttSubscribeRequestParams mqttSubscribeRequestParams = new MqttSubscribeRequestParams();
            MqttSubscribeRequest mqttSubscribeRequest = (MqttSubscribeRequest) aRequest;
            mqttSubscribeRequestParams.qos = mqttSubscribeRequest.qos;
            PersistentNet.getInstance().subscribe(mqttSubscribeRequest.topic, mqttSubscribeRequestParams, new IOnSubscribeListener() { // from class: com.aliyun.alink.linksdk.cmp.connect.channel.PersistentConnect.2
                @Override // com.aliyun.alink.linksdk.channel.core.persistent.IOnSubscribeListener
                public boolean needUISafety() {
                    return true;
                }

                @Override // com.aliyun.alink.linksdk.channel.core.persistent.IOnSubscribeListener
                public void onFailed(String str, com.aliyun.alink.linksdk.channel.core.base.AError aError) {
                    IConnectSubscribeListener iConnectSubscribeListener2 = iConnectSubscribeListener;
                    if (iConnectSubscribeListener2 != null) {
                        iConnectSubscribeListener2.onFailure(ClassSwitchHelper.aErrorChannelToCmp(aError));
                    }
                }

                @Override // com.aliyun.alink.linksdk.channel.core.persistent.IOnSubscribeListener
                public void onSuccess(String str) {
                    IConnectSubscribeListener iConnectSubscribeListener2 = iConnectSubscribeListener;
                    if (iConnectSubscribeListener2 != null) {
                        iConnectSubscribeListener2.onSuccess();
                    }
                }
            });
        }
    }

    @Override // com.aliyun.alink.linksdk.cmp.core.base.AConnect
    public void subscribeRrpc(final ARequest aRequest, final IConnectRrpcListener iConnectRrpcListener) {
        ALog.d(TAG, "subscribeRrpc()");
        if (aRequest instanceof MqttRrpcRegisterRequest) {
            PersistentNet.getInstance().subscribeRrpc(((MqttRrpcRegisterRequest) aRequest).topic, new IOnSubscribeRrpcListener() { // from class: com.aliyun.alink.linksdk.cmp.connect.channel.PersistentConnect.4
                @Override // com.aliyun.alink.linksdk.channel.core.persistent.IOnSubscribeRrpcListener
                public boolean needUISafety() {
                    return true;
                }

                @Override // com.aliyun.alink.linksdk.channel.core.persistent.IOnSubscribeRrpcListener
                public void onReceived(String str, com.aliyun.alink.linksdk.channel.core.persistent.PersistentRequest persistentRequest, final IOnRrpcResponseHandle iOnRrpcResponseHandle) {
                    if (iConnectRrpcListener != null) {
                        MqttRrpcRequest mqttRrpcRequest = new MqttRrpcRequest();
                        mqttRrpcRequest.topic = str;
                        mqttRrpcRequest.payloadObj = persistentRequest.payloadObj;
                        if (!TextUtils.isEmpty(((MqttRrpcRegisterRequest) aRequest).replyTopic)) {
                            mqttRrpcRequest.replyTopic = ((MqttRrpcRegisterRequest) aRequest).replyTopic;
                        } else if (persistentRequest instanceof com.aliyun.alink.linksdk.channel.core.persistent.mqtt.request.MqttRrpcRequest) {
                            mqttRrpcRequest.replyTopic = ((com.aliyun.alink.linksdk.channel.core.persistent.mqtt.request.MqttRrpcRequest) persistentRequest).replyTopic;
                        }
                        iConnectRrpcListener.onReceived(mqttRrpcRequest, new IConnectRrpcHandle() { // from class: com.aliyun.alink.linksdk.cmp.connect.channel.PersistentConnect.4.1
                            @Override // com.aliyun.alink.linksdk.cmp.core.listener.IConnectRrpcHandle
                            public void onRrpcResponse(String str2, AResponse aResponse) {
                                iOnRrpcResponseHandle.onRrpcResponse(str2, ClassSwitchHelper.aRspCmpToChannel(aResponse));
                            }
                        });
                    }
                }

                @Override // com.aliyun.alink.linksdk.channel.core.persistent.IOnSubscribeRrpcListener
                public void onResponseFailed(String str, com.aliyun.alink.linksdk.channel.core.base.AError aError) {
                    IConnectRrpcListener iConnectRrpcListener2 = iConnectRrpcListener;
                    if (iConnectRrpcListener2 != null) {
                        iConnectRrpcListener2.onResponseFailed(aRequest, ClassSwitchHelper.aErrorChannelToCmp(aError));
                    }
                }

                @Override // com.aliyun.alink.linksdk.channel.core.persistent.IOnSubscribeRrpcListener
                public void onResponseSuccess(String str) {
                    IConnectRrpcListener iConnectRrpcListener2 = iConnectRrpcListener;
                    if (iConnectRrpcListener2 != null) {
                        iConnectRrpcListener2.onResponseSuccess(aRequest);
                    }
                }

                @Override // com.aliyun.alink.linksdk.channel.core.persistent.IOnSubscribeRrpcListener
                public void onSubscribeFailed(String str, com.aliyun.alink.linksdk.channel.core.base.AError aError) {
                    IConnectRrpcListener iConnectRrpcListener2 = iConnectRrpcListener;
                    if (iConnectRrpcListener2 != null) {
                        iConnectRrpcListener2.onSubscribeFailed(aRequest, ClassSwitchHelper.aErrorChannelToCmp(aError));
                    }
                }

                @Override // com.aliyun.alink.linksdk.channel.core.persistent.IOnSubscribeRrpcListener
                public void onSubscribeSuccess(String str) {
                    IConnectRrpcListener iConnectRrpcListener2 = iConnectRrpcListener;
                    if (iConnectRrpcListener2 != null) {
                        iConnectRrpcListener2.onSubscribeSuccess(aRequest);
                    }
                }
            });
        }
    }

    @Override // com.aliyun.alink.linksdk.cmp.core.listener.IConnectResourceRegister
    public void unregisterResource(AResource aResource, IBaseListener iBaseListener) {
        ALog.d(TAG, "unregisterResource()");
        if (iBaseListener != null) {
            iBaseListener.onFailure(CmpError.UNSUPPORT());
        }
    }

    @Override // com.aliyun.alink.linksdk.cmp.core.base.AConnect
    public void unsubscribe(ARequest aRequest, final IConnectUnscribeListener iConnectUnscribeListener) {
        ALog.d(TAG, "unsubscribe()");
        if (aRequest instanceof MqttSubscribeRequest) {
            PersistentNet.getInstance().unSubscribe(((MqttSubscribeRequest) aRequest).topic, new IOnSubscribeListener() { // from class: com.aliyun.alink.linksdk.cmp.connect.channel.PersistentConnect.3
                @Override // com.aliyun.alink.linksdk.channel.core.persistent.IOnSubscribeListener
                public boolean needUISafety() {
                    return true;
                }

                @Override // com.aliyun.alink.linksdk.channel.core.persistent.IOnSubscribeListener
                public void onFailed(String str, com.aliyun.alink.linksdk.channel.core.base.AError aError) {
                    IConnectUnscribeListener iConnectUnscribeListener2 = iConnectUnscribeListener;
                    if (iConnectUnscribeListener2 != null) {
                        iConnectUnscribeListener2.onFailure(ClassSwitchHelper.aErrorChannelToCmp(aError));
                    }
                }

                @Override // com.aliyun.alink.linksdk.channel.core.persistent.IOnSubscribeListener
                public void onSuccess(String str) {
                    IConnectUnscribeListener iConnectUnscribeListener2 = iConnectUnscribeListener;
                    if (iConnectUnscribeListener2 != null) {
                        iConnectUnscribeListener2.onSuccess();
                    }
                }
            });
        }
    }

    @Override // com.aliyun.alink.linksdk.cmp.core.listener.IConnectAuth
    public void onAuth(Map<String, String> map) {
        ALog.d(TAG, "auth()");
        if (map != null && map.containsKey("PK") && map.containsKey("DN") && map.containsKey("DS")) {
            ALog.d(TAG, "onAuth(), connect");
            this.initParams = new MqttInitParams(map.get("PK"), map.get("DN"), map.get("DS"));
            initChannel();
        } else {
            IConnectInitListener iConnectInitListener = this.initListener;
            if (iConnectInitListener != null) {
                iConnectInitListener.onFailure(CmpError.CONNECT_AUTH_INFO_ERROR());
                this.initListener = null;
            }
        }
    }
}

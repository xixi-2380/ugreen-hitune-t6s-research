package com.aliyun.linksdk.alcs;

import com.aliyun.alink.linksdk.alcs.api.client.AlcsClientConfig;
import com.aliyun.alink.linksdk.alcs.api.client.IDeviceHandler;
import com.aliyun.alink.linksdk.alcs.api.client.IDeviceStateListener;
import com.aliyun.alink.linksdk.alcs.api.utils.ErrorInfo;
import com.aliyun.alink.linksdk.alcs.coap.AlcsCoAPContext;
import com.aliyun.alink.linksdk.alcs.coap.AlcsCoAPResponse;
import com.aliyun.alink.linksdk.alcs.coap.IAlcsCoAPReqHandler;
import com.aliyun.alink.linksdk.alcs.data.ica.ICAAuthParams;
import com.aliyun.alink.linksdk.alcs.lpbs.api.IAlcsPal;
import com.aliyun.alink.linksdk.alcs.lpbs.api.PluginMgr;
import com.aliyun.alink.linksdk.alcs.lpbs.data.PalConnectParams;
import com.aliyun.alink.linksdk.alcs.lpbs.data.PalDeviceInfo;
import com.aliyun.alink.linksdk.alcs.lpbs.data.PalReqMessage;
import com.aliyun.alink.linksdk.alcs.lpbs.data.PalRspMessage;
import com.aliyun.alink.linksdk.alcs.lpbs.data.PalSubMessage;
import com.aliyun.alink.linksdk.alcs.lpbs.listener.PalConnectListener;
import com.aliyun.alink.linksdk.alcs.lpbs.listener.PalDeviceStateListener;
import com.aliyun.alink.linksdk.alcs.lpbs.listener.PalMsgListener;
import com.aliyun.alink.linksdk.tools.ALog;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class AlcsClientWrapper implements IAlcsClient {
    private static final String TAG = "AlcsClientWrapper";
    private IAlcsPal alcsClient = null;
    private AlcsClientConfig config = null;
    private IClientNotify clientNotify = null;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public class AlcsCoapUnsubscribeHandle implements IAlcsCoAPReqHandler {
        private boolean flag = false;
        private IDeviceHandler handler;

        public AlcsCoapUnsubscribeHandle(IDeviceHandler iDeviceHandler) {
            this.handler = iDeviceHandler;
        }

        @Override // com.aliyun.alink.linksdk.alcs.coap.IAlcsCoAPReqHandler
        public void onReqComplete(AlcsCoAPContext alcsCoAPContext, int i3, AlcsCoAPResponse alcsCoAPResponse) {
            IDeviceHandler iDeviceHandler;
            if (this.flag || (iDeviceHandler = this.handler) == null) {
                return;
            }
            if (i3 == 0) {
                iDeviceHandler.onSuccess(null);
            } else {
                iDeviceHandler.onFail(null, null);
            }
            this.flag = true;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public class AlcsMsgTriggerHandler implements PalMsgListener {
        private PalMsgListener handler;
        private String topic;

        public AlcsMsgTriggerHandler(String str, PalMsgListener palMsgListener) {
            this.topic = str;
            this.handler = palMsgListener;
        }

        @Override // com.aliyun.alink.linksdk.alcs.lpbs.listener.PalMsgListener
        public void onLoad(PalRspMessage palRspMessage) {
            AlcsClientWrapper.this.clientNotify.onNotify(this.topic, palRspMessage);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public class AlcsSubScribleMsgHandler implements PalMsgListener {
        private PalMsgListener handler;
        private String topic;

        public AlcsSubScribleMsgHandler(String str, PalMsgListener palMsgListener) {
            this.topic = str;
            this.handler = palMsgListener;
        }

        @Override // com.aliyun.alink.linksdk.alcs.lpbs.listener.PalMsgListener
        public void onLoad(PalRspMessage palRspMessage) {
            PalMsgListener palMsgListener = this.handler;
            if (palMsgListener != null) {
                palMsgListener.onLoad(palRspMessage);
            }
        }
    }

    @Override // com.aliyun.linksdk.alcs.IAlcsClient
    public void destroy() {
        ALog.d(TAG, "destroy()");
        IAlcsPal iAlcsPal = this.alcsClient;
        if (iAlcsPal == null) {
            return;
        }
        iAlcsPal.stopConnect(new PalDeviceInfo(this.config.getProductKey(), this.config.getDeviceName()));
    }

    @Override // com.aliyun.linksdk.alcs.IAlcsClient
    public String getDstAddr() {
        AlcsClientConfig alcsClientConfig;
        ALog.d(TAG, "getDstAddr()");
        if (this.alcsClient == null || (alcsClientConfig = this.config) == null) {
            return null;
        }
        return alcsClientConfig.getDstAddr();
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [ExtraConnectparams, ExtraParams] */
    @Override // com.aliyun.linksdk.alcs.IAlcsClient
    public void init(AlcsClientConfig alcsClientConfig, final IDeviceHandler iDeviceHandler) {
        ALog.d(TAG, "init()");
        if (this.alcsClient != null) {
            return;
        }
        this.alcsClient = PluginMgr.getInstance();
        this.config = alcsClientConfig;
        this.alcsClient = PluginMgr.getInstance();
        ICAAuthParams iCAAuthParams = new ICAAuthParams();
        iCAAuthParams.accessKey = alcsClientConfig.getAccessKey();
        iCAAuthParams.accessToken = alcsClientConfig.getAccessToken();
        PalConnectParams palConnectParams = new PalConnectParams();
        palConnectParams.deviceInfo = new PalDeviceInfo(alcsClientConfig.getProductKey(), alcsClientConfig.getDeviceName());
        palConnectParams.authInfo = iCAAuthParams;
        palConnectParams.dataFormat = alcsClientConfig.mDataFormat;
        palConnectParams.connectKeepStrategy = alcsClientConfig.mConnectKeepType;
        palConnectParams.extraConnectParams = alcsClientConfig.mExtraParams;
        palConnectParams.pluginId = alcsClientConfig.mPluginId;
        this.alcsClient.startConnect(palConnectParams, new PalConnectListener() { // from class: com.aliyun.linksdk.alcs.AlcsClientWrapper.1
            @Override // com.aliyun.alink.linksdk.alcs.lpbs.listener.PalConnectListener
            public void onLoad(int i3, Map<String, Object> map, PalDeviceInfo palDeviceInfo) {
                ALog.d(AlcsClientWrapper.TAG, "alcsClientwrapper connectDevice onLoad errorCode:" + i3);
                if (i3 != 0) {
                    iDeviceHandler.onFail(null, new ErrorInfo(i3, ""));
                } else {
                    iDeviceHandler.onSuccess(null);
                    AlcsClientWrapper.this.alcsClient.regDeviceStateListener(new PalDeviceInfo(AlcsClientWrapper.this.config.getProductKey(), AlcsClientWrapper.this.config.getDeviceName()), new AlcsServerStateListener());
                }
            }
        });
    }

    @Override // com.aliyun.linksdk.alcs.IAlcsClient
    public boolean isServerOnline() {
        ALog.d(TAG, "isServerOnline()");
        if (this.alcsClient == null) {
            return false;
        }
        ALog.d(TAG, "isServerOnline(), call coap sdk");
        return this.alcsClient.isDeviceConnected(new PalDeviceInfo(this.config.getProductKey(), this.config.getDeviceName()));
    }

    @Override // com.aliyun.linksdk.alcs.IAlcsClient
    public boolean sendRequest(boolean z10, PalReqMessage palReqMessage, PalMsgListener palMsgListener) {
        ALog.d(TAG, "sendRequest()");
        IAlcsPal iAlcsPal = this.alcsClient;
        if (iAlcsPal == null) {
            return false;
        }
        return iAlcsPal.asyncSendRequest(palReqMessage, palMsgListener);
    }

    @Override // com.aliyun.linksdk.alcs.IAlcsClient
    public boolean sendResponse(boolean z10, AlcsCoAPResponse alcsCoAPResponse) {
        ALog.d(TAG, "sendResponse()");
        return false;
    }

    @Override // com.aliyun.linksdk.alcs.IAlcsClient
    public void setNotifyListener(IClientNotify iClientNotify) {
        this.clientNotify = iClientNotify;
    }

    @Override // com.aliyun.linksdk.alcs.IAlcsClient
    public void subscribe(boolean z10, PalSubMessage palSubMessage, PalMsgListener palMsgListener) {
        ALog.d(TAG, "subscribe()");
        IAlcsPal iAlcsPal = this.alcsClient;
        if (iAlcsPal == null) {
            return;
        }
        iAlcsPal.subscribe(palSubMessage, new AlcsSubScribleMsgHandler(palSubMessage.topic, palMsgListener), new AlcsMsgTriggerHandler(palSubMessage.topic, palMsgListener));
    }

    @Override // com.aliyun.linksdk.alcs.IAlcsClient
    public void unsubscribe(boolean z10, PalSubMessage palSubMessage, PalMsgListener palMsgListener) {
        ALog.d(TAG, "unsubscribe()");
        IAlcsPal iAlcsPal = this.alcsClient;
        if (iAlcsPal == null) {
            return;
        }
        iAlcsPal.unsubscribe(palSubMessage, palMsgListener);
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public class AlcsServerStateListener implements IDeviceStateListener, PalDeviceStateListener {
        private AlcsServerStateListener() {
        }

        @Override // com.aliyun.alink.linksdk.alcs.api.client.IDeviceStateListener
        public void onDeviceStateChange(int i3) {
            ALog.d(AlcsClientWrapper.TAG, "onDeviceStateChange(), state = " + i3);
            boolean z10 = i3 == 1;
            if (AlcsClientWrapper.this.clientNotify != null) {
                AlcsClientWrapper.this.clientNotify.onServerStateChange(z10);
            }
        }

        @Override // com.aliyun.alink.linksdk.alcs.lpbs.listener.PalDeviceStateListener
        public void onDeviceStateChange(PalDeviceInfo palDeviceInfo, int i3) {
            ALog.d(AlcsClientWrapper.TAG, "onDeviceStateChange(), state = " + i3);
            boolean z10 = i3 == 1;
            if (AlcsClientWrapper.this.clientNotify != null) {
                AlcsClientWrapper.this.clientNotify.onServerStateChange(z10);
            }
        }
    }
}

package com.aliyun.alink.linkkit.api;

import android.content.Context;
import android.text.TextUtils;
import androidx.media3.common.d;
import com.aliyun.alink.dm.api.DMConfigParams;
import com.aliyun.alink.dm.api.DMErrorCode;
import com.aliyun.alink.dm.api.DeviceInfo;
import com.aliyun.alink.dm.api.DeviceManager;
import com.aliyun.alink.dm.api.IApiClient;
import com.aliyun.alink.dm.api.IDMCallback;
import com.aliyun.alink.dm.api.IDeviceCOTA;
import com.aliyun.alink.dm.api.IDeviceLabel;
import com.aliyun.alink.dm.api.IDeviceShadow;
import com.aliyun.alink.dm.api.IGateway;
import com.aliyun.alink.dm.api.IOta;
import com.aliyun.alink.dm.api.ITask;
import com.aliyun.alink.dm.api.IThing;
import com.aliyun.alink.dm.api.InitResult;
import com.aliyun.alink.dm.api.IoTApiClientConfig;
import com.aliyun.alink.dm.api.LogManager;
import com.aliyun.alink.dm.api.SignUtils;
import com.aliyun.alink.h2.api.Constraint;
import com.aliyun.alink.h2.api.IAuthCallback;
import com.aliyun.alink.h2.api.Profile;
import com.aliyun.alink.h2.stream.api.IStreamSender;
import com.aliyun.alink.h2.stream.api.StreamSenderFactory;
import com.aliyun.alink.linkkit.b.a;
import com.aliyun.alink.linksdk.channel.core.base.AError;
import com.aliyun.alink.linksdk.channel.core.base.ARequest;
import com.aliyun.alink.linksdk.channel.core.base.AResponse;
import com.aliyun.alink.linksdk.channel.core.base.IOnCallListener;
import com.aliyun.alink.linksdk.channel.core.persistent.PersistentConnectState;
import com.aliyun.alink.linksdk.channel.core.persistent.PersistentNet;
import com.aliyun.alink.linksdk.channel.core.persistent.mqtt.MqttConfigure;
import com.aliyun.alink.linksdk.channel.core.persistent.mqtt.MqttInitParams;
import com.aliyun.alink.linksdk.cmp.api.ConnectSDK;
import com.aliyun.alink.linksdk.cmp.connect.channel.PersistentConnectConfig;
import com.aliyun.alink.linksdk.cmp.connect.hubapi.HubApiRequest;
import com.aliyun.alink.linksdk.cmp.core.listener.IConnectNotifyListener;
import com.aliyun.alink.linksdk.cmp.core.listener.IConnectRrpcListener;
import com.aliyun.alink.linksdk.cmp.core.listener.IConnectSendListener;
import com.aliyun.alink.linksdk.cmp.core.listener.IConnectSubscribeListener;
import com.aliyun.alink.linksdk.cmp.core.listener.IConnectUnscribeListener;
import com.aliyun.alink.linksdk.id2.Id2Itls;
import java.io.File;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import org.eclipse.paho.client.mqttv3.IMqttActionListener;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class LinkKit implements ILinkKit {
    private static final String TAG = "LinkKit";
    private AtomicBoolean enableLogPush;
    private AtomicBoolean isDeiniting;
    private AtomicBoolean isInited;
    private AtomicBoolean isIniting;
    private DeviceInfo mDeviceInfo;
    private IStreamSender mIoTH2StreamClient;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class SingletonHolder {
        private static final ILinkKit INSTANCE = new LinkKit();

        private SingletonHolder() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Map<String, String> getExtraH2Params(Map<String, String> map) {
        if (map != null) {
            try {
                Id2Itls id2Itls = new Id2Itls();
                String iD2Id = id2Itls.getID2Id();
                map.put(Constraint.PARAM_ID2, iD2Id);
                String strValueOf = String.valueOf(System.currentTimeMillis());
                String timestampAuthCode = id2Itls.getTimestampAuthCode(strValueOf, null);
                map.put("param-sign", timestampAuthCode);
                a.a(TAG, "id2=" + iD2Id + ", timestamp=" + strValueOf + ", authCode=" + timestampAuthCode);
                return map;
            } catch (Throwable unused) {
                a.c(TAG, "itls id or authCode get failed.");
            }
        }
        return map;
    }

    public static ILinkKit getInstance() {
        return SingletonHolder.INSTANCE;
    }

    private void initDAS(Context context, LinkKitInitParams linkKitInitParams) {
        DeviceInfo deviceInfo;
        if (context == null || linkKitInitParams == null || (deviceInfo = linkKitInitParams.deviceInfo) == null || TextUtils.isEmpty(deviceInfo.productKey) || TextUtils.isEmpty(linkKitInitParams.deviceInfo.productKey) || !TextUtils.isEmpty(linkKitInitParams.deviceInfo.deviceSecret)) {
            return;
        }
        TextUtils.isEmpty(MqttConfigure.deviceToken);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void initH2(PersistentConnectConfig persistentConnectConfig, LinkKitInitParams linkKitInitParams) {
        IoTH2Config ioTH2Config;
        Profile deviceProfile;
        a.a(TAG, "initH2 called.");
        if (persistentConnectConfig == null || (ioTH2Config = linkKitInitParams.iotH2InitParams) == null || TextUtils.isEmpty(ioTH2Config.endPoint)) {
            a.c(TAG, "H2 init params invalid, H2 ability will be unavailable.");
            return;
        }
        if (TextUtils.isEmpty(persistentConnectConfig.deviceSecret) && !TextUtils.isEmpty(MqttConfigure.deviceToken)) {
            a.c(TAG, "New dynamicRegister connect, H2 ability will be unavailable.");
            return;
        }
        if (persistentConnectConfig.secureMode == 8) {
            final HashMap mapR = d.r("name", Constraint.AUTH_TYPE_ID2, Constraint.PARAM_CLIENT_ID, "h2-client-id");
            mapR.put(Constraint.PARAM_SIGN_METHOD, "hmacmd5");
            mapR.put(Constraint.PARAM_PRODUCT_KEY, this.mDeviceInfo.productKey);
            mapR.put(Constraint.PARAM_DEVICE_NAME, this.mDeviceInfo.deviceName);
            mapR.put(Constraint.PARAM_SECURE_MODE, "7");
            deviceProfile = Profile.getDeviceProfile(linkKitInitParams.iotH2InitParams.endPoint, mapR, new IAuthCallback() { // from class: com.aliyun.alink.linkkit.api.LinkKit.2
                @Override // com.aliyun.alink.h2.api.IAuthCallback
                public Map updateAuthData() {
                    a.a(LinkKit.TAG, "updateAuthData called.");
                    return LinkKit.this.getExtraH2Params(mapR);
                }
            });
        } else {
            IoTH2Config ioTH2Config2 = linkKitInitParams.iotH2InitParams;
            String str = ioTH2Config2.endPoint;
            DeviceInfo deviceInfo = this.mDeviceInfo;
            deviceProfile = Profile.getDeviceProfile(str, deviceInfo.productKey, deviceInfo.deviceName, deviceInfo.deviceSecret, ioTH2Config2.clientId);
        }
        this.mIoTH2StreamClient = StreamSenderFactory.streamSender(deviceProfile);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void internalDeinit() {
        a.a(TAG, "internalDeinit() called.");
        deinit();
    }

    private boolean isValidFilePath(String str) {
        try {
            File file = new File(str);
            return file.exists() && file.isDirectory();
        } catch (Exception e10) {
            a.c(TAG, "isValidFilePath e=" + e10);
            return false;
        }
    }

    private void setReportVersion() {
        a.a(TAG, "setReportVersion() called 1.7.3.8-0b4c6b0");
        try {
            PersistentNet persistentNet = PersistentNet.getInstance();
            Method declaredMethod = persistentNet.getClass().getDeclaredMethod("setReportVersion", String.class);
            declaredMethod.setAccessible(true);
            declaredMethod.invoke(persistentNet, "1.7.3.8");
        } catch (IllegalAccessException e10) {
            a.a(TAG, "setReportVersion IllegalAccessException e=" + e10);
        } catch (NoSuchMethodException e11) {
            a.a(TAG, "setReportVersion NoSuchMethodException e=" + e11);
        } catch (InvocationTargetException e12) {
            a.a(TAG, "setReportVersion InvocationTargetException e=" + e12);
        } catch (Exception e13) {
            a.a(TAG, "setReportVersion Exception e=" + e13);
        }
    }

    @Override // com.aliyun.alink.linkkit.api.ILinkKit
    public void deinit() {
        a.b(TAG, "deinit() called");
        this.isInited.set(false);
        this.isIniting.set(false);
        if (this.isDeiniting.compareAndSet(false, true)) {
            try {
                DeviceManager.getInstance().destroy();
            } catch (Exception unused) {
            }
            try {
                IStreamSender iStreamSender = this.mIoTH2StreamClient;
                if (iStreamSender != null) {
                    iStreamSender.disconnect(null);
                }
            } catch (Exception e10) {
                e10.printStackTrace();
            }
            this.isDeiniting.set(false);
        }
    }

    @Override // com.aliyun.alink.linkkit.api.ILinkKit
    public void deviceDynamicRegister(Context context, MqttInitParams mqttInitParams, final IOnCallListener iOnCallListener) {
        a.a(TAG, "deviceDynamicRegister() called with: context = [" + context + "], initParams = [" + mqttInitParams + "], listener = [" + iOnCallListener + "]");
        if (context != null && mqttInitParams != null && !TextUtils.isEmpty(mqttInitParams.productKey) && !TextUtils.isEmpty(mqttInitParams.deviceName) && !TextUtils.isEmpty(mqttInitParams.productSecret) && iOnCallListener != null) {
            PersistentNet.getInstance().dynamicRegister(context.getApplicationContext(), mqttInitParams, new IOnCallListener() { // from class: com.aliyun.alink.linkkit.api.LinkKit.3
                @Override // com.aliyun.alink.linksdk.channel.core.base.IOnCallListener
                public boolean needUISafety() {
                    IOnCallListener iOnCallListener2 = iOnCallListener;
                    if (iOnCallListener2 != null) {
                        return iOnCallListener2.needUISafety();
                    }
                    return false;
                }

                @Override // com.aliyun.alink.linksdk.channel.core.base.IOnCallListener
                public void onFailed(ARequest aRequest, AError aError) {
                    a.a(LinkKit.TAG, "onFailed() called with: request = [" + aRequest + "], error = [" + aError + "]");
                    IOnCallListener iOnCallListener2 = iOnCallListener;
                    if (iOnCallListener2 != null) {
                        iOnCallListener2.onFailed(aRequest, aError);
                    }
                }

                @Override // com.aliyun.alink.linksdk.channel.core.base.IOnCallListener
                public void onSuccess(ARequest aRequest, AResponse aResponse) {
                    a.a(LinkKit.TAG, "onSuccess() called with: request = [" + aRequest + "], response = [" + aResponse + "]");
                    IOnCallListener iOnCallListener2 = iOnCallListener;
                    if (iOnCallListener2 != null) {
                        iOnCallListener2.onSuccess(aRequest, aResponse);
                    }
                }
            });
        } else if (iOnCallListener != null) {
            AError aError = new AError();
            aError.setCode(DMErrorCode.ERROR_PARAMS_ERROR);
            aError.setMsg("deviceDynamicRegister params invalid.");
            iOnCallListener.onFailed(null, aError);
        }
    }

    @Override // com.aliyun.alink.linkkit.api.ILinkKit
    public void deviceRegister(Context context, LinkKitInitParams linkKitInitParams, com.aliyun.alink.linksdk.cmp.core.base.ARequest aRequest, IConnectSendListener iConnectSendListener) {
        DeviceInfo deviceInfo;
        a.b(TAG, "deviceRegister() called with: context = [" + context + "], initParams = [" + linkKitInitParams + "], request = [" + aRequest + "], listener = [" + iConnectSendListener + "]");
        if (linkKitInitParams == null || (deviceInfo = linkKitInitParams.deviceInfo) == null || TextUtils.isEmpty(deviceInfo.productSecret) || TextUtils.isEmpty(linkKitInitParams.deviceInfo.productKey) || TextUtils.isEmpty(linkKitInitParams.deviceInfo.deviceName)) {
            a.d(TAG, "deviceRegister params error.");
            if (iConnectSendListener != null) {
                iConnectSendListener.onFailure(aRequest, DMErrorCode.getErrorCode(LinkKitErrorCode.ERROR_SDK_INIT_ERROR, 120, "deviceRegisterParamsError"));
                return;
            }
            return;
        }
        if (aRequest instanceof HubApiRequest) {
            IApiClient ioTApiClient = getIoTApiClient();
            IoTApiClientConfig ioTApiClientConfig = linkKitInitParams.connectConfig;
            if (ioTApiClientConfig == null) {
                ioTApiClientConfig = new IoTApiClientConfig();
            }
            ioTApiClient.init(context, ioTApiClientConfig, linkKitInitParams.deviceInfo);
            getIoTApiClient().sendIoTHTTPRequest(aRequest, iConnectSendListener);
            return;
        }
        if (iConnectSendListener != null) {
            com.aliyun.alink.linksdk.tools.AError aError = new com.aliyun.alink.linksdk.tools.AError();
            aError.setCode(-4);
            aError.setSubCode(402);
            aError.setMsg("request should be instance of HubApiRequest");
            iConnectSendListener.onFailure(aRequest, aError);
        }
    }

    @Override // com.aliyun.alink.linkkit.api.ILinkKit
    public void disconnect(IMqttActionListener iMqttActionListener) {
        a.a(TAG, "linkkit disconnect");
        PersistentNet.getInstance().disconnect(iMqttActionListener);
    }

    @Override // com.aliyun.alink.linkkit.api.ILinkKit
    public IDeviceCOTA getDeviceCOTA() {
        a.b(TAG, "getDeviceCOTA() called");
        return DeviceManager.getInstance().getDeviceCOTA();
    }

    @Override // com.aliyun.alink.linkkit.api.ILinkKit
    public IDeviceLabel getDeviceLabel() {
        a.b(TAG, "getDeviceLabel() called");
        return DeviceManager.getInstance().getDeviceLabel();
    }

    @Override // com.aliyun.alink.linkkit.api.ILinkKit
    public IDeviceShadow getDeviceShadow() {
        a.b(TAG, "getDeviceShadow() called");
        return DeviceManager.getInstance().getDeviceShadow();
    }

    @Override // com.aliyun.alink.linkkit.api.ILinkKit
    public IThing getDeviceThing() {
        a.b(TAG, "getDeviceThing() called");
        return DeviceManager.getInstance().getDeviceThing();
    }

    @Override // com.aliyun.alink.linkkit.api.ILinkKit
    public IGateway getGateway() {
        a.b(TAG, "getGateway() called");
        return DeviceManager.getInstance().getGateway();
    }

    @Override // com.aliyun.alink.linkkit.api.ILinkKit
    public IStreamSender getH2StreamClient() {
        a.b(TAG, "getH2StreamClient() called");
        return this.mIoTH2StreamClient;
    }

    @Override // com.aliyun.alink.linkkit.api.ILinkKit
    public IApiClient getIoTApiClient() {
        a.b(TAG, "getIoTApiClient() called");
        return DeviceManager.getInstance().getIoTApiClient();
    }

    @Override // com.aliyun.alink.linkkit.api.ILinkKit
    public IOta getOta() {
        a.b(TAG, "getOta() called");
        return DeviceManager.getInstance().getOta();
    }

    @Override // com.aliyun.alink.linkkit.api.ILinkKit
    public String getSDKVersion() {
        return "1.7.3.8-0b4c6b0";
    }

    @Override // com.aliyun.alink.linkkit.api.ILinkKit
    public ITask getTask() {
        a.b(TAG, "getTask() called");
        return DeviceManager.getInstance().getTask();
    }

    @Override // com.aliyun.alink.linkkit.api.ILinkKit
    public String getToSignString(Map<String, String> map) {
        return SignUtils.getToSignString(map);
    }

    @Override // com.aliyun.alink.linkkit.api.ILinkKit
    public void init(Context context, final LinkKitInitParams linkKitInitParams, final ILinkKitConnectListener iLinkKitConnectListener) {
        DeviceInfo deviceInfo;
        if (this.isIniting.get() || this.isInited.get()) {
            a.d(TAG, "linkkit sdk initing or inited, return");
            if (iLinkKitConnectListener != null) {
                iLinkKitConnectListener.onError(DMErrorCode.getErrorCode(DMErrorCode.ERROR_DUPLICATE_SDK_INIT, 101, "linkkit sdk initing or inited"));
                return;
            }
            return;
        }
        if (context == null) {
            this.isIniting.set(false);
            a.d(TAG, "linkkit sdk init with context= null, return.");
            if (iLinkKitConnectListener != null) {
                iLinkKitConnectListener.onError(DMErrorCode.getErrorCode(LinkKitErrorCode.ERROR_SDK_INIT_ERROR, DMErrorCode.ERROR_CALL_INTERFACE_PARAMS_ERROR, "linkkit sdk init with context null"));
                return;
            }
            return;
        }
        if (linkKitInitParams == null || (deviceInfo = linkKitInitParams.deviceInfo) == null || TextUtils.isEmpty(deviceInfo.productKey) || TextUtils.isEmpty(linkKitInitParams.deviceInfo.deviceName)) {
            a.d(TAG, "linkkit sdk init params error. pk or dn is null.");
            this.isIniting.set(false);
            if (iLinkKitConnectListener != null) {
                iLinkKitConnectListener.onError(DMErrorCode.getErrorCode(LinkKitErrorCode.ERROR_SDK_INIT_ERROR, 120, "linkkit init device info invalid"));
                return;
            }
            return;
        }
        a.b(TAG, "init() called with: context = [" + context + "], params = [" + linkKitInitParams.deviceInfo.getDevId() + "], listener = [" + iLinkKitConnectListener + "]");
        if (TextUtils.isEmpty(linkKitInitParams.deviceInfo.deviceSecret) && TextUtils.isEmpty(MqttConfigure.mqttUserName) && TextUtils.isEmpty(MqttConfigure.deviceToken)) {
            a.d(TAG, "linkkit sdk init params error, ds is null. Consider to call deviceRegister method.");
            this.isIniting.set(false);
            if (iLinkKitConnectListener != null) {
                iLinkKitConnectListener.onError(DMErrorCode.getErrorCode(LinkKitErrorCode.ERROR_SDK_INIT_ERROR, 121, "init params error, ds is null."));
                return;
            }
            return;
        }
        if (this.isDeiniting.get()) {
            a.c(TAG, "please wait for deinit to finish.");
            if (iLinkKitConnectListener != null) {
                iLinkKitConnectListener.onError(DMErrorCode.getErrorCode(LinkKitErrorCode.ERROR_SDK_INIT_ERROR, LinkKitErrorCode.ERROR_STATE_LINKKIT_DEINITING, "linkkit is deiniting, please wait for deinit to finish."));
                return;
            }
            return;
        }
        DeviceInfo deviceInfo2 = linkKitInitParams.deviceInfo;
        this.mDeviceInfo = deviceInfo2;
        final IoTMqttClientConfig ioTMqttClientConfig = linkKitInitParams.mqttClientConfig;
        if (ioTMqttClientConfig == null) {
            ioTMqttClientConfig = new IoTMqttClientConfig();
            DeviceInfo deviceInfo3 = this.mDeviceInfo;
            ioTMqttClientConfig.productKey = deviceInfo3.productKey;
            ioTMqttClientConfig.deviceName = deviceInfo3.deviceName;
            ioTMqttClientConfig.deviceSecret = deviceInfo3.deviceSecret;
            ioTMqttClientConfig.productSecret = deviceInfo3.productSecret;
        } else {
            if (ioTMqttClientConfig.productKey == null) {
                ioTMqttClientConfig.productKey = deviceInfo2.productKey;
            }
            if (ioTMqttClientConfig.deviceName == null) {
                ioTMqttClientConfig.deviceName = deviceInfo2.deviceName;
            }
            if (ioTMqttClientConfig.deviceSecret == null) {
                ioTMqttClientConfig.deviceSecret = deviceInfo2.deviceSecret;
            }
        }
        if (ioTMqttClientConfig.secureMode == 8 && TextUtils.isEmpty(ioTMqttClientConfig.productSecret)) {
            a.d(TAG, "init params error, itls secureMode with ps null. Set productSecret.");
            if (iLinkKitConnectListener != null) {
                iLinkKitConnectListener.onError(DMErrorCode.getErrorCode(LinkKitErrorCode.ERROR_SDK_INIT_ERROR, LinkKitErrorCode.ERROR_PARAMS_SECURE_MODE_ITLS_WITH_PS_NULL, "init params error, itls secureMode with ps null. Set productSecret.."));
                return;
            }
            return;
        }
        try {
            this.isIniting.set(true);
            setReportVersion();
            DMConfigParams dMConfigParams = new DMConfigParams();
            dMConfigParams.deviceInfo = linkKitInitParams.deviceInfo;
            dMConfigParams.tsl = linkKitInitParams.tsl;
            IoTDMConfig ioTDMConfig = linkKitInitParams.ioTDMConfig;
            if (ioTDMConfig != null) {
                dMConfigParams.enableLocalCommunication = ioTDMConfig.enableLocalCommunication;
                dMConfigParams.enableThingModel = ioTDMConfig.enableThingModel;
                dMConfigParams.enableGateway = ioTDMConfig.enableGateway;
                this.enableLogPush.set(ioTDMConfig.enableLogPush);
                dMConfigParams.enableSDKLogPush = this.enableLogPush.get();
                IoTDMConfig ioTDMConfig2 = linkKitInitParams.ioTDMConfig;
                if (ioTDMConfig2.enableOta && !TextUtils.isEmpty(ioTDMConfig2.otaVersion)) {
                    isValidFilePath(linkKitInitParams.ioTDMConfig.otaFilePath);
                }
            }
            dMConfigParams.propertyValues = linkKitInitParams.propertyValues;
            dMConfigParams.connectConfig = linkKitInitParams.connectConfig;
            dMConfigParams.persistentConnectConfig = ioTMqttClientConfig;
            DeviceManager.getInstance().init(context, dMConfigParams, new IDMCallback<InitResult>() { // from class: com.aliyun.alink.linkkit.api.LinkKit.1
                @Override // com.aliyun.alink.dm.api.IDMCallback
                public void onFailure(com.aliyun.alink.linksdk.tools.AError aError) {
                    String str;
                    StringBuilder sb2 = new StringBuilder("onFailure aError=");
                    if (aError == null) {
                        str = "";
                    } else {
                        str = aError.getCode() + aError.getMsg();
                    }
                    sb2.append(str);
                    a.d(LinkKit.TAG, sb2.toString());
                    LinkKit.this.isInited.set(false);
                    LinkKit.this.isIniting.set(false);
                    ILinkKitConnectListener iLinkKitConnectListener2 = iLinkKitConnectListener;
                    if (iLinkKitConnectListener2 != null) {
                        iLinkKitConnectListener2.onError(aError);
                    }
                }

                @Override // com.aliyun.alink.dm.api.IDMCallback
                public void onSuccess(InitResult initResult) {
                    a.b(LinkKit.TAG, "onSuccess initResult=" + initResult);
                    LinkKit.this.initH2(ioTMqttClientConfig, linkKitInitParams);
                    LinkKit.this.isInited.set(true);
                    LinkKit.this.isIniting.set(false);
                    ILinkKitConnectListener iLinkKitConnectListener2 = iLinkKitConnectListener;
                    if (iLinkKitConnectListener2 != null) {
                        iLinkKitConnectListener2.onInitDone(initResult);
                    }
                }
            });
        } catch (Exception e10) {
            com.aliyun.alink.linksdk.tools.AError aError = new com.aliyun.alink.linksdk.tools.AError();
            aError.setCode(LinkKitErrorCode.ERROR_SDK_ERROR);
            aError.setMsg("init-connect->exception=" + e10);
            a.d(TAG, "linkkit sdk init exception=" + e10);
            if (iLinkKitConnectListener != null) {
                iLinkKitConnectListener.onError(aError);
            }
        }
    }

    @Override // com.aliyun.alink.linkkit.api.ILinkKit
    public void postLog(LogManager.RecLog recLog, IConnectSendListener iConnectSendListener) {
        DeviceManager.getInstance().postLog(recLog, iConnectSendListener);
    }

    @Override // com.aliyun.alink.linkkit.api.ILinkKit
    public void publish(com.aliyun.alink.linksdk.cmp.core.base.ARequest aRequest, IConnectSendListener iConnectSendListener) {
        a.b(TAG, "publish() called with: request = [" + aRequest + "], listener = [" + iConnectSendListener + "]");
        ConnectSDK.getInstance().send(aRequest, iConnectSendListener);
    }

    @Override // com.aliyun.alink.linkkit.api.ILinkKit
    public int reconnect() {
        if (PersistentConnectState.DISCONNECTED != PersistentNet.getInstance().getConnectState() && PersistentConnectState.CONNECTFAIL != PersistentNet.getInstance().getConnectState()) {
            a.d(TAG, "linkkit is already connected or connecting");
            return -2;
        }
        a.a(TAG, "linkkit reconnect");
        try {
            PersistentNet.getInstance().reconnect();
            return 0;
        } catch (Exception e10) {
            a.d(TAG, "linkkit reconnect failed:" + e10);
            return -1;
        }
    }

    @Override // com.aliyun.alink.linkkit.api.ILinkKit
    public void registerOnPushListener(IConnectNotifyListener iConnectNotifyListener) {
        a.b(TAG, "registerOnPushListener() called with: listener = [" + iConnectNotifyListener + "]");
        com.aliyun.alink.linkkit.a.a.a().a(iConnectNotifyListener);
    }

    @Override // com.aliyun.alink.linkkit.api.ILinkKit
    public void reset(final IConnectSendListener iConnectSendListener) {
        a.b(TAG, "reset() called with: listener = [" + iConnectSendListener + "]");
        DeviceManager.getInstance().resetDevice(new IConnectSendListener() { // from class: com.aliyun.alink.linkkit.api.LinkKit.4
            @Override // com.aliyun.alink.linksdk.cmp.core.listener.IConnectSendListener
            public void onFailure(com.aliyun.alink.linksdk.cmp.core.base.ARequest aRequest, com.aliyun.alink.linksdk.tools.AError aError) {
                LinkKit.this.internalDeinit();
                IConnectSendListener iConnectSendListener2 = iConnectSendListener;
                if (iConnectSendListener2 != null) {
                    iConnectSendListener2.onFailure(aRequest, aError);
                }
            }

            @Override // com.aliyun.alink.linksdk.cmp.core.listener.IConnectSendListener
            public void onResponse(com.aliyun.alink.linksdk.cmp.core.base.ARequest aRequest, com.aliyun.alink.linksdk.cmp.core.base.AResponse aResponse) {
                a.b(LinkKit.TAG, "reset success.");
                LinkKit.this.internalDeinit();
                IConnectSendListener iConnectSendListener2 = iConnectSendListener;
                if (iConnectSendListener2 != null) {
                    iConnectSendListener2.onResponse(aRequest, aResponse);
                }
            }
        });
    }

    @Override // com.aliyun.alink.linkkit.api.ILinkKit
    public void setLevel(int i3) {
        DeviceManager.getInstance().setLevel(i3);
    }

    @Override // com.aliyun.alink.linkkit.api.ILinkKit
    public void stopDeviceDynamicRegister(long j, Object obj, IMqttActionListener iMqttActionListener) throws Exception {
        a.a(TAG, "stopDeviceDynamicRegister() called with: quiesceTimeout = [" + j + "], extra = [" + obj + "], actionListener = [" + iMqttActionListener + "]");
        if (j < 2000) {
            j = 2000;
        }
        PersistentNet.getInstance().destroy(j, obj, iMqttActionListener);
    }

    @Override // com.aliyun.alink.linkkit.api.ILinkKit
    public void subscribe(com.aliyun.alink.linksdk.cmp.core.base.ARequest aRequest, IConnectSubscribeListener iConnectSubscribeListener) {
        a.b(TAG, "subscribe() called with: request = [" + aRequest + "], listener = [" + iConnectSubscribeListener + "]");
        ConnectSDK.getInstance().subscribe(ConnectSDK.getInstance().getPersistentConnectId(), aRequest, iConnectSubscribeListener);
    }

    @Override // com.aliyun.alink.linkkit.api.ILinkKit
    public void subscribeRRPC(com.aliyun.alink.linksdk.cmp.core.base.ARequest aRequest, IConnectRrpcListener iConnectRrpcListener) {
        a.b(TAG, "subscribeRRPC() called with: request = [" + aRequest + "], listener = [" + iConnectRrpcListener + "]");
        ConnectSDK.getInstance().subscribeRrpc(ConnectSDK.getInstance().getPersistentConnectId(), aRequest, iConnectRrpcListener);
    }

    @Override // com.aliyun.alink.linkkit.api.ILinkKit
    public void unRegisterOnPushListener(IConnectNotifyListener iConnectNotifyListener) {
        a.b(TAG, "unRegisterOnPushListener called.");
        com.aliyun.alink.linkkit.a.a.a().b(iConnectNotifyListener);
    }

    @Override // com.aliyun.alink.linkkit.api.ILinkKit
    public void unsubscribe(com.aliyun.alink.linksdk.cmp.core.base.ARequest aRequest, IConnectUnscribeListener iConnectUnscribeListener) {
        a.b(TAG, "unsubscribe() called with: request = [" + aRequest + "], listener = [" + iConnectUnscribeListener + "]");
        ConnectSDK.getInstance().unsubscribe(ConnectSDK.getInstance().getPersistentConnectId(), aRequest, iConnectUnscribeListener);
    }

    private LinkKit() {
        this.isInited = new AtomicBoolean(false);
        this.isIniting = new AtomicBoolean(false);
        this.isDeiniting = new AtomicBoolean(false);
        this.enableLogPush = new AtomicBoolean(false);
        this.mDeviceInfo = null;
        this.mIoTH2StreamClient = null;
    }
}

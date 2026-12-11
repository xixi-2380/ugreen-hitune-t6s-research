package com.aliyun.alink.dm.n;

import android.text.TextUtils;
import androidx.media3.common.d;
import com.alibaba.fastjson.JSON;
import com.aliyun.alink.dm.api.BaseInfo;
import com.aliyun.alink.dm.api.DMErrorCode;
import com.aliyun.alink.dm.api.DeviceInfo;
import com.aliyun.alink.dm.api.IDMCallback;
import com.aliyun.alink.dm.api.IThing;
import com.aliyun.alink.dm.api.InitResult;
import com.aliyun.alink.dm.model.RequestModel;
import com.aliyun.alink.dm.o.c;
import com.aliyun.alink.linksdk.cmp.api.ConnectSDK;
import com.aliyun.alink.linksdk.cmp.connect.channel.MqttPublishRequest;
import com.aliyun.alink.linksdk.cmp.core.base.ARequest;
import com.aliyun.alink.linksdk.cmp.core.base.AResponse;
import com.aliyun.alink.linksdk.cmp.core.listener.IConnectSendListener;
import com.aliyun.alink.linksdk.tmp.api.DeviceBasicData;
import com.aliyun.alink.linksdk.tmp.api.DeviceManager;
import com.aliyun.alink.linksdk.tmp.api.IDevice;
import com.aliyun.alink.linksdk.tmp.api.OutputParams;
import com.aliyun.alink.linksdk.tmp.config.DefaultServerConfig;
import com.aliyun.alink.linksdk.tmp.device.payload.ValueWrapper;
import com.aliyun.alink.linksdk.tmp.devicemodel.Event;
import com.aliyun.alink.linksdk.tmp.devicemodel.Property;
import com.aliyun.alink.linksdk.tmp.devicemodel.Service;
import com.aliyun.alink.linksdk.tmp.listener.IDevListener;
import com.aliyun.alink.linksdk.tmp.listener.IDevRawDataListener;
import com.aliyun.alink.linksdk.tmp.listener.IPublishResourceListener;
import com.aliyun.alink.linksdk.tmp.listener.ITRawDataRequestHandler;
import com.aliyun.alink.linksdk.tmp.listener.ITResRequestHandler;
import com.aliyun.alink.linksdk.tmp.utils.ErrorInfo;
import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.aliyun.alink.linksdk.tools.AError;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class a implements IThing {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    BaseInfo f14892b;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f14895f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    IDevice f14891a = null;
    private String c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f14893d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f14894e = false;

    public a(BaseInfo baseInfo, boolean z10) {
        this.f14892b = baseInfo;
        this.f14895f = z10;
    }

    @Override // com.aliyun.alink.dm.api.IThing
    public Map<String, ValueWrapper> getAllPropertyValue() {
        IDevice iDevice = this.f14891a;
        if (iDevice == null) {
            return null;
        }
        return iDevice.getAllPropertyValue();
    }

    @Override // com.aliyun.alink.dm.api.IThing
    public List<Event> getEvents() {
        IDevice iDevice = this.f14891a;
        if (iDevice == null) {
            return null;
        }
        return iDevice.getEvents();
    }

    @Override // com.aliyun.alink.dm.api.IThing
    public List<Property> getProperties() {
        IDevice iDevice = this.f14891a;
        if (iDevice == null) {
            return null;
        }
        return iDevice.getProperties();
    }

    @Override // com.aliyun.alink.dm.api.IThing
    public ValueWrapper getPropertyValue(String str) {
        IDevice iDevice = this.f14891a;
        if (iDevice == null) {
            return null;
        }
        return iDevice.getPropertyValue(str);
    }

    @Override // com.aliyun.alink.dm.api.IThing
    public List<Service> getServices() {
        IDevice iDevice = this.f14891a;
        if (iDevice == null) {
            return null;
        }
        return iDevice.getServices();
    }

    @Override // com.aliyun.alink.dm.api.IThing
    public boolean isThingInited() {
        return this.f14893d;
    }

    @Override // com.aliyun.alink.dm.api.IThing
    public void setRawPropertyChangeListener(boolean z10, ITRawDataRequestHandler iTRawDataRequestHandler) {
        com.aliyun.alink.dm.k.a.a("ThingImpl", "setRawPropertyChangeListener() called with: isNeedAuth = [" + z10 + "], handler = [" + iTRawDataRequestHandler + "]");
        IDevice iDevice = this.f14891a;
        if (iDevice == null) {
            return;
        }
        iDevice.regRawRes(false, iTRawDataRequestHandler);
    }

    @Override // com.aliyun.alink.dm.api.IThing
    public void setServiceHandler(String str, ITResRequestHandler iTResRequestHandler) {
        com.aliyun.alink.dm.k.a.a("ThingImpl", "setServiceHandler() called with: identifyID = [" + str + "], handler = [" + iTResRequestHandler + "]");
        IDevice iDevice = this.f14891a;
        if (iDevice == null) {
            return;
        }
        iDevice.regServiceRes(str, false, iTResRequestHandler);
    }

    @Override // com.aliyun.alink.dm.api.IThing
    public void thingEventPost(String str, OutputParams outputParams, IPublishResourceListener iPublishResourceListener) {
        com.aliyun.alink.dm.k.a.a("ThingImpl", "thingEventPost() called with: identifyID = [" + str + "], params = [" + outputParams + "], listenerer = [" + iPublishResourceListener + "]");
        IDevice iDevice = this.f14891a;
        if (iDevice == null) {
            return;
        }
        iDevice.triggerEventRes(str, outputParams, iPublishResourceListener);
    }

    @Override // com.aliyun.alink.dm.api.IThing
    public void thingPropertyPost(Map<String, ValueWrapper> map, IPublishResourceListener iPublishResourceListener) {
        com.aliyun.alink.dm.k.a.a("ThingImpl", "thingPropertyPost() called with: params = [" + map + "], listener = [" + iPublishResourceListener + "]");
        IDevice iDevice = this.f14891a;
        if (iDevice == null) {
            return;
        }
        iDevice.setPropertyValue(map, true, iPublishResourceListener);
    }

    @Override // com.aliyun.alink.dm.api.IThing
    public void thingRawPropertiesPost(byte[] bArr, IDevRawDataListener iDevRawDataListener) {
        com.aliyun.alink.dm.k.a.a("ThingImpl", "thingRawPropertiesPost() called with: rawData = [" + bArr + "], listener = [" + iDevRawDataListener + "]");
        IDevice iDevice = this.f14891a;
        if (iDevice == null) {
            return;
        }
        iDevice.sendRawData(bArr, iDevRawDataListener);
    }

    @Override // com.aliyun.alink.dm.api.IThing
    public void thingServiceRegister(String str, ITResRequestHandler iTResRequestHandler) {
        com.aliyun.alink.dm.k.a.a("ThingImpl", "thingServiceRegister() called with: identifyID = [" + str + "], handler = [" + iTResRequestHandler + "]");
        IDevice iDevice = this.f14891a;
        if (iDevice == null) {
            return;
        }
        iDevice.regRes(str, false, iTResRequestHandler);
    }

    @Override // com.aliyun.alink.dm.api.IThing
    public void thingUnubscribe(String str, ITResRequestHandler iTResRequestHandler) {
        com.aliyun.alink.dm.k.a.a("ThingImpl", "thingUnubscribe() called with: identifyId = [" + str + "], handler = [" + iTResRequestHandler + "]");
        IDevice iDevice = this.f14891a;
        if (iDevice == null) {
            return;
        }
        iDevice.unRegRes(str, iTResRequestHandler);
    }

    @Override // com.aliyun.alink.dm.api.IThing
    public void uninit() {
        com.aliyun.alink.dm.k.a.a("ThingImpl", "uninit tmp start");
        try {
            this.f14893d = false;
            this.f14894e = false;
            IDevice iDevice = this.f14891a;
            if (iDevice != null) {
                iDevice.unInit();
            }
            com.aliyun.alink.dm.k.a.a("ThingImpl", "uninit tmp done");
        } catch (Throwable th) {
            com.aliyun.alink.dm.k.a.c("ThingImpl", "uninit exception=" + th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(String str, DeviceInfo deviceInfo, Map<String, ValueWrapper> map, final IDMCallback<InitResult> iDMCallback) {
        StringBuilder sbO = d.o("getIDevice() called with: tsl = [", str, "], deviceInfo = [", deviceInfo != null ? deviceInfo.getDevId() : null, "], propertyValues = [");
        sbO.append(map);
        sbO.append("], listener = [");
        sbO.append(iDMCallback);
        sbO.append("], enableLocalCommunication = [");
        sbO.append(this.f14895f);
        sbO.append("]");
        com.aliyun.alink.dm.k.a.a("ThingImpl", sbO.toString());
        this.c = str;
        DefaultServerConfig defaultServerConfig = new DefaultServerConfig();
        defaultServerConfig.mIotProductKey = deviceInfo.productKey;
        defaultServerConfig.mIotDeviceName = deviceInfo.deviceName;
        defaultServerConfig.mIotSecret = deviceInfo.deviceSecret;
        if (this.f14895f) {
            com.aliyun.alink.dm.k.a.a("ThingImpl", "enableLocalCommunication=true.");
            defaultServerConfig.setConnectType(DefaultServerConfig.ConnectType.COAP_AND_MQTT);
        } else {
            defaultServerConfig.setConnectType(DefaultServerConfig.ConnectType.MQTT);
        }
        DeviceBasicData deviceBasicData = new DeviceBasicData();
        deviceBasicData.setProductKey(deviceInfo.productKey);
        deviceBasicData.setDeviceName(deviceInfo.deviceName);
        deviceBasicData.setDeviceModelJson(str);
        deviceBasicData.setLocal(true);
        deviceBasicData.setPort(5683);
        defaultServerConfig.setBasicData(deviceBasicData);
        defaultServerConfig.setPropertValues(map);
        IDevice iDeviceCreateDevice = DeviceManager.getInstance().createDevice(defaultServerConfig);
        this.f14891a = iDeviceCreateDevice;
        iDeviceCreateDevice.init(null, new IDevListener() { // from class: com.aliyun.alink.dm.n.a.2
            @Override // com.aliyun.alink.linksdk.tmp.listener.IDevListener
            public void onFail(Object obj, ErrorInfo errorInfo) {
                com.aliyun.alink.dm.k.a.a("ThingImpl", "onFail() called with: o = [" + obj + "], errorInfo = [" + errorInfo + "]");
                a.this.f14893d = false;
                AError aError = new AError();
                if (errorInfo != null) {
                    aError.setCode(errorInfo.getErrorCode());
                    aError.setMsg(errorInfo.getErrorMsg());
                }
                iDMCallback.onFailure(aError);
                a.this.f14894e = false;
            }

            @Override // com.aliyun.alink.linksdk.tmp.listener.IDevListener
            public void onSuccess(Object obj, OutputParams outputParams) {
                com.aliyun.alink.dm.k.a.a("ThingImpl", "onSuccess() called with: o = [" + obj + "], o1 = [" + outputParams + "]");
                a.this.f14893d = true;
                InitResult initResult = new InitResult();
                initResult.tsl = a.this.c;
                iDMCallback.onSuccess(initResult);
                a.this.f14894e = false;
            }
        });
    }

    private void a(BaseInfo baseInfo, IConnectSendListener iConnectSendListener) {
        if (baseInfo == null || TextUtils.isEmpty(baseInfo.productKey) || TextUtils.isEmpty(baseInfo.deviceName)) {
            com.aliyun.alink.dm.k.a.c("ThingImpl", "getTSL failed, baseInfo Empty.");
            if (iConnectSendListener != null) {
                AError aError = new AError();
                aError.setCode(DMErrorCode.ERROR_DM_GET_TSL_INFO_INVALID);
                aError.setMsg("BaseInfoEmpty.");
                iConnectSendListener.onFailure(null, aError);
                return;
            }
            return;
        }
        com.aliyun.alink.dm.k.a.a("ThingImpl", "getTSL() called with: info = [" + baseInfo.getDevId() + "], listener = [" + iConnectSendListener + "]");
        MqttPublishRequest mqttPublishRequest = new MqttPublishRequest();
        mqttPublishRequest.topic = com.aliyun.alink.dm.d.a.f14844n.replace(TmpConstant.URI_PRODUCT_PRODUCT_REPLACE, baseInfo.productKey).replace(TmpConstant.URI_PRODUCT_DEVICE_REPLACE, baseInfo.deviceName);
        mqttPublishRequest.replyTopic = com.aliyun.alink.dm.d.a.f14845o.replace(TmpConstant.URI_PRODUCT_PRODUCT_REPLACE, baseInfo.productKey).replace(TmpConstant.URI_PRODUCT_DEVICE_REPLACE, baseInfo.deviceName);
        mqttPublishRequest.isRPC = true;
        RequestModel requestModel = new RequestModel();
        requestModel.f14889id = String.valueOf(c.a());
        requestModel.method = com.aliyun.alink.dm.d.a.f14848r;
        requestModel.params = "{}";
        requestModel.version = "1.0";
        mqttPublishRequest.payloadObj = requestModel.toString();
        com.aliyun.alink.dm.k.a.a("ThingImpl", "getTSL: payloadObj=" + mqttPublishRequest.payloadObj);
        ConnectSDK.getInstance().send(mqttPublishRequest, iConnectSendListener);
    }

    public void a(String str, final DeviceInfo deviceInfo, final Map<String, ValueWrapper> map, final IDMCallback<InitResult> iDMCallback) {
        if (this.f14893d) {
            com.aliyun.alink.dm.k.a.c("ThingImpl", "initThing inited, return.");
            if (iDMCallback != null) {
                InitResult initResult = new InitResult();
                initResult.tsl = this.c;
                iDMCallback.onSuccess(initResult);
                return;
            }
            return;
        }
        this.f14893d = false;
        if (iDMCallback != null) {
            if (deviceInfo != null && !TextUtils.isEmpty(deviceInfo.productKey) && !TextUtils.isEmpty(deviceInfo.deviceName)) {
                StringBuilder sbS = D0.c.s("initThing() called with: tsl = [", str, "], deviceInfo = [");
                sbS.append(deviceInfo.getDevId());
                sbS.append("], propertyValues = [");
                sbS.append(map);
                sbS.append("], listener = [");
                sbS.append(iDMCallback);
                sbS.append("]");
                com.aliyun.alink.dm.k.a.a("ThingImpl", sbS.toString());
                if (this.f14894e) {
                    com.aliyun.alink.dm.k.a.c("ThingImpl", "initThing is initing, return.");
                    AError aError = new AError();
                    aError.setCode(DMErrorCode.ERROR_DM_INIT_THING_FAILED_IS_INITING);
                    aError.setMsg("initThing is initing, return.");
                    iDMCallback.onFailure(aError);
                    return;
                }
                this.f14894e = true;
                this.c = str;
                if (TextUtils.isEmpty(str)) {
                    try {
                        a(deviceInfo, new IConnectSendListener() { // from class: com.aliyun.alink.dm.n.a.1
                            @Override // com.aliyun.alink.linksdk.cmp.core.listener.IConnectSendListener
                            public void onFailure(ARequest aRequest, AError aError2) {
                                com.aliyun.alink.dm.k.a.a("ThingImpl", "onFailure() called with: aRequest = [" + aRequest + "], aError = [" + aError2 + "]");
                                a.this.f14893d = false;
                                a.this.f14894e = false;
                                iDMCallback.onFailure(aError2);
                            }

                            @Override // com.aliyun.alink.linksdk.cmp.core.listener.IConnectSendListener
                            public void onResponse(ARequest aRequest, AResponse aResponse) {
                                Object obj;
                                com.aliyun.alink.dm.k.a.a("ThingImpl", "onResponse() called with: aRequest = [" + aRequest + "], aResponse = [" + aResponse + "]");
                                try {
                                    if ((aRequest instanceof MqttPublishRequest) && (obj = aResponse.data) != null) {
                                        a.this.b(JSON.parseObject(obj.toString()).get("data").toString(), deviceInfo, map, iDMCallback);
                                        return;
                                    }
                                } catch (Exception e10) {
                                    e10.printStackTrace();
                                }
                                a.this.f14893d = false;
                                a.this.f14894e = false;
                                AError aError2 = new AError();
                                aError2.setCode(DMErrorCode.DM_INIT_GET_TSL_RESPONSE_ERROR);
                                aError2.setMsg("onResponseDataError");
                                iDMCallback.onFailure(aError2);
                            }
                        });
                        return;
                    } catch (Exception e10) {
                        e10.printStackTrace();
                        this.f14893d = false;
                        this.f14894e = false;
                        AError aError2 = new AError();
                        aError2.setCode(DMErrorCode.ERROR_DM_GET_TSL_INFO_INVALID);
                        aError2.setMsg("getTSLException." + e10);
                        iDMCallback.onFailure(aError2);
                        return;
                    }
                }
                try {
                    b(str, deviceInfo, map, iDMCallback);
                    return;
                } catch (Exception e11) {
                    e11.printStackTrace();
                    this.f14893d = false;
                    this.f14894e = false;
                    AError aError3 = new AError();
                    aError3.setCode(DMErrorCode.ERROR_DM_GET_TMP_IDEVICE);
                    aError3.setMsg("getIDeviceException." + e11);
                    iDMCallback.onFailure(aError3);
                    return;
                }
            }
            AError aError4 = new AError();
            aError4.setCode(DMErrorCode.ERROR_DM_INIT_THING_PARAMS_INVALID);
            aError4.setMsg("getTMPManagerDeviceInfoNull.");
            iDMCallback.onFailure(aError4);
            return;
        }
        throw new RuntimeException("getTMPManagerListenerNull.");
    }
}

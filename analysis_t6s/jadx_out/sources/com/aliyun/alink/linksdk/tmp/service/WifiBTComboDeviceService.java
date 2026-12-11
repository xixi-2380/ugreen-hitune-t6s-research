package com.aliyun.alink.linksdk.tmp.service;

import android.text.TextUtils;
import com.alibaba.fastjson.JSON;
import com.aliyun.alink.linksdk.alcs.lpbs.data.PalDiscoveryDeviceInfo;
import com.aliyun.alink.linksdk.channel.gateway.api.subdevice.ISubDeviceActionListener;
import com.aliyun.alink.linksdk.channel.gateway.api.subdevice.ISubDeviceChannel;
import com.aliyun.alink.linksdk.cmp.core.base.ARequest;
import com.aliyun.alink.linksdk.cmp.core.base.AResponse;
import com.aliyun.alink.linksdk.cmp.core.listener.IConnectSendListener;
import com.aliyun.alink.linksdk.tmp.TmpSdk;
import com.aliyun.alink.linksdk.tmp.api.DeviceBasicData;
import com.aliyun.alink.linksdk.tmp.api.DeviceManager;
import com.aliyun.alink.linksdk.tmp.data.SubDevInfo;
import com.aliyun.alink.linksdk.tmp.device.deviceshadow.DeviceShadowMgr;
import com.aliyun.alink.linksdk.tmp.device.request.GateWayRequest;
import com.aliyun.alink.linksdk.tmp.device.request.IGateWayRequestListener;
import com.aliyun.alink.linksdk.tmp.device.request.auth.GetByAccountAndDevRequest;
import com.aliyun.alink.linksdk.tmp.device.request.auth.GetComboAccessInfoRequest;
import com.aliyun.alink.linksdk.tmp.device.request.auth.NotifyAccessInfoRequest;
import com.aliyun.alink.linksdk.tmp.device.request.other.GetDeviceNetTypesSupportedRequest;
import com.aliyun.alink.linksdk.tmp.listener.IProcessListener;
import com.aliyun.alink.linksdk.tmp.storage.TmpStorage;
import com.aliyun.alink.linksdk.tmp.utils.CloudUtils;
import com.aliyun.alink.linksdk.tmp.utils.ErrorInfo;
import com.aliyun.alink.linksdk.tmp.utils.TextHelper;
import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.aliyun.alink.linksdk.tmp.utils.TmpEnum;
import com.aliyun.alink.linksdk.tools.AError;
import com.aliyun.alink.linksdk.tools.ALog;
import com.aliyun.iot.breeze.BreezeDevice;
import com.aliyun.iot.breeze.TLV;
import com.aliyun.iot.breeze.api.IBreeze;
import com.aliyun.iot.breeze.api.IBreezeDevice;
import com.aliyun.iot.breeze.fragment.BreezeMessage;
import com.realsil.sdk.bbpro.params.Mmi;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class WifiBTComboDeviceService {
    private static final String TAG = "[Tmp]WifiBTComboDeviceService";
    protected volatile AtomicBoolean isDone = new AtomicBoolean(false);

    /* JADX INFO: renamed from: com.aliyun.alink.linksdk.tmp.service.WifiBTComboDeviceService$4, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public class AnonymousClass4 implements IProcessListener {
        final /* synthetic */ DevService.ServiceListener val$serviceListener;
        final /* synthetic */ SubDevInfo val$subDevInfo;

        /* JADX INFO: renamed from: com.aliyun.alink.linksdk.tmp.service.WifiBTComboDeviceService$4$2, reason: invalid class name */
        /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
        public class AnonymousClass2 implements IGateWayRequestListener<GetComboAccessInfoRequest, GetComboAccessInfoRequest.GetComboAccessInfoResponse> {
            public AnonymousClass2() {
            }

            @Override // com.aliyun.alink.linksdk.tmp.device.request.IGateWayRequestListener
            public void onFail(GetComboAccessInfoRequest getComboAccessInfoRequest, AError aError) {
                ALog.e(WifiBTComboDeviceService.TAG, "GetComboAccessInfoRequest onFail:" + aError);
                DevService.ServiceListener serviceListener = AnonymousClass4.this.val$serviceListener;
                if (serviceListener != null) {
                    serviceListener.onComplete(true, null);
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.aliyun.alink.linksdk.tmp.device.request.IGateWayRequestListener
            public void onSuccess(GetComboAccessInfoRequest getComboAccessInfoRequest, final GetComboAccessInfoRequest.GetComboAccessInfoResponse getComboAccessInfoResponse) {
                T t3;
                if (getComboAccessInfoResponse == null || (t3 = getComboAccessInfoResponse.data) == 0) {
                    ALog.w(WifiBTComboDeviceService.TAG, "GetComboAccessInfoRequest onSuccess data empty");
                    DevService.ServiceListener serviceListener = AnonymousClass4.this.val$serviceListener;
                    if (serviceListener != null) {
                        serviceListener.onComplete(true, null);
                        return;
                    }
                    return;
                }
                if (((GetComboAccessInfoRequest.GetComboAccessInfoData) t3).syncAccessInfo == null || TextUtils.isEmpty(((GetComboAccessInfoRequest.GetComboAccessInfoData) t3).syncAccessInfo.authCode)) {
                    T t8 = getComboAccessInfoResponse.data;
                    if (((GetComboAccessInfoRequest.GetComboAccessInfoData) t8).accessInfo == null) {
                        ALog.w(WifiBTComboDeviceService.TAG, "GetComboAccessInfoRequest syncAccessInfo empty and accessInfo empty");
                        DevService.ServiceListener serviceListener2 = AnonymousClass4.this.val$serviceListener;
                        if (serviceListener2 != null) {
                            serviceListener2.onComplete(true, null);
                            return;
                        }
                        return;
                    }
                    ((GetComboAccessInfoRequest.GetComboAccessInfoData) t8).syncAccessInfo = new GetComboAccessInfoRequest.syncAccessInfo();
                    T t10 = getComboAccessInfoResponse.data;
                    ((GetComboAccessInfoRequest.GetComboAccessInfoData) t10).syncAccessInfo.accessKey = ((GetComboAccessInfoRequest.GetComboAccessInfoData) t10).accessInfo.accessKey;
                    ((GetComboAccessInfoRequest.GetComboAccessInfoData) t10).syncAccessInfo.accessToken = ((GetComboAccessInfoRequest.GetComboAccessInfoData) t10).accessInfo.accessToken;
                    ((GetComboAccessInfoRequest.GetComboAccessInfoData) t10).syncAccessInfo.authCode = "0123456789012345";
                }
                TmpSdk.BREEZE.open(false, AnonymousClass4.this.val$subDevInfo.deviceName, new IBreeze.ConnectionCallback() { // from class: com.aliyun.alink.linksdk.tmp.service.WifiBTComboDeviceService.4.2.1
                    /* JADX WARN: Multi-variable type inference failed */
                    public void onConnectionStateChange(IBreezeDevice iBreezeDevice, int i3, int i10) {
                        ALog.d(WifiBTComboDeviceService.TAG, "BREEZE onConnectionStateChange iBreezeDevice:" + iBreezeDevice + " i:" + i3 + " i1:" + iBreezeDevice + " isDone:" + WifiBTComboDeviceService.this.isDone);
                        if (i3 != 2 || iBreezeDevice == null || !WifiBTComboDeviceService.this.isDone.compareAndSet(false, true)) {
                            if (i3 == 0 && WifiBTComboDeviceService.this.isDone.compareAndSet(false, true)) {
                                ALog.e(WifiBTComboDeviceService.TAG, "BREEZE onConnectionStateChange STATE_DISCONNECTED");
                                DevService.ServiceListener serviceListener3 = AnonymousClass4.this.val$serviceListener;
                                if (serviceListener3 != null) {
                                    serviceListener3.onComplete(true, null);
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        BreezeDevice breezeDevice = (BreezeDevice) iBreezeDevice;
                        ArrayList arrayList = new ArrayList();
                        ArrayList arrayList2 = new ArrayList();
                        arrayList2.add(new TLV.Element(Mmi.AU_MMI_ENTER_SINGLE_MODE, new byte[]{0}));
                        arrayList2.add(new TLV.Element((byte) 1, ((GetComboAccessInfoRequest.GetComboAccessInfoData) getComboAccessInfoResponse.data).syncAccessInfo.authCode.getBytes()));
                        arrayList.add(new TLV.Element((byte) 11, TLV.toPayload(arrayList2)));
                        byte[] payload = TLV.toPayload(arrayList);
                        BreezeMessage breezeMessageNewMessage = breezeDevice.newMessage(false, 13, payload);
                        ALog.d(WifiBTComboDeviceService.TAG, "authcode data:" + TextHelper.byte2hex(payload, payload.length) + " payload:" + TextHelper.byte2hex(breezeMessageNewMessage.getPayload()) + " authCode:" + ((GetComboAccessInfoRequest.GetComboAccessInfoData) getComboAccessInfoResponse.data).syncAccessInfo.authCode + " accessKey:" + ((GetComboAccessInfoRequest.GetComboAccessInfoData) getComboAccessInfoResponse.data).syncAccessInfo.accessKey + " accessToken:" + ((GetComboAccessInfoRequest.GetComboAccessInfoData) getComboAccessInfoResponse.data).syncAccessInfo.accessToken);
                        breezeDevice.sendMessage(breezeMessageNewMessage, new IBreezeDevice.ResponseCallback() { // from class: com.aliyun.alink.linksdk.tmp.service.WifiBTComboDeviceService.4.2.1.1
                            /* JADX WARN: Multi-variable type inference failed */
                            public void onResponse(int i11, byte[] bArr) {
                                boolean z10;
                                List list;
                                if (i11 == 1) {
                                    Iterator it = TLV.parse(bArr).iterator();
                                    loop0: while (true) {
                                        z10 = false;
                                        while (true) {
                                            if (!it.hasNext()) {
                                                break loop0;
                                            }
                                            TLV.Element element = (TLV.Element) it.next();
                                            if (element != null && element.type == 11 && (list = TLV.parse(element.value)) != null) {
                                                Iterator it2 = list.iterator();
                                                while (true) {
                                                    if (it2.hasNext()) {
                                                        TLV.Element element2 = (TLV.Element) it2.next();
                                                        if (element2 != null && element2.type == 1) {
                                                            if (element2.value.length <= 0) {
                                                                continue;
                                                            } else if (element2.value[0] == 1) {
                                                                z10 = true;
                                                            }
                                                        }
                                                    } else {
                                                        continue;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                } else {
                                    z10 = false;
                                }
                                StringBuilder sb2 = new StringBuilder("sendMessage onResponse code:");
                                sb2.append(i11);
                                sb2.append(" isSuccess:");
                                sb2.append(z10);
                                sb2.append(" bytes:");
                                sb2.append(TextHelper.byte2hex(bArr, bArr != null ? bArr.length : 0));
                                ALog.d(WifiBTComboDeviceService.TAG, sb2.toString());
                                if (z10) {
                                    String dnByMac = TmpStorage.getInstance().getDnByMac(AnonymousClass4.this.val$subDevInfo.deviceName);
                                    TmpStorage tmpStorage = TmpStorage.getInstance();
                                    String strCombineStr = TextHelper.combineStr(AnonymousClass4.this.val$subDevInfo.productKey, dnByMac);
                                    T t11 = getComboAccessInfoResponse.data;
                                    tmpStorage.saveComboAccessInfo(strCombineStr, ((GetComboAccessInfoRequest.GetComboAccessInfoData) t11).syncAccessInfo.accessKey, ((GetComboAccessInfoRequest.GetComboAccessInfoData) t11).syncAccessInfo.accessToken);
                                    TmpStorage.getInstance().saveSyncAccessInfo(TextHelper.combineStr(AnonymousClass4.this.val$subDevInfo.productKey, dnByMac), null, null, null);
                                    GateWayRequest notifyAccessInfoRequest = new NotifyAccessInfoRequest(null, null, AnonymousClass4.this.val$subDevInfo.iotId);
                                    notifyAccessInfoRequest.sendRequest(notifyAccessInfoRequest, new IGateWayRequestListener() { // from class: com.aliyun.alink.linksdk.tmp.service.WifiBTComboDeviceService.4.2.1.1.1
                                        @Override // com.aliyun.alink.linksdk.tmp.device.request.IGateWayRequestListener
                                        public void onFail(Object obj, AError aError) {
                                            ALog.e(WifiBTComboDeviceService.TAG, "notifyAccessInfoRequest onFail o:" + obj + " error:" + aError);
                                        }

                                        @Override // com.aliyun.alink.linksdk.tmp.device.request.IGateWayRequestListener
                                        public void onSuccess(Object obj, Object obj2) {
                                            ALog.d(WifiBTComboDeviceService.TAG, "notifyAccessInfoRequest onSuccess o:" + obj + " result:" + obj2);
                                        }
                                    });
                                }
                                DevService.ServiceListener serviceListener4 = AnonymousClass4.this.val$serviceListener;
                                if (serviceListener4 != null) {
                                    serviceListener4.onComplete(true, null);
                                }
                            }
                        });
                    }
                });
            }
        }

        public AnonymousClass4(DevService.ServiceListener serviceListener, SubDevInfo subDevInfo) {
            this.val$serviceListener = serviceListener;
            this.val$subDevInfo = subDevInfo;
        }

        @Override // com.aliyun.alink.linksdk.tmp.listener.IProcessListener
        public void onFail(ErrorInfo errorInfo) {
            ALog.e(WifiBTComboDeviceService.TAG, "getDeviceSupportedNetTypesByIotId onFail :" + errorInfo);
            DevService.ServiceListener serviceListener = this.val$serviceListener;
            if (serviceListener != null) {
                serviceListener.onComplete(true, null);
            }
        }

        @Override // com.aliyun.alink.linksdk.tmp.listener.IProcessListener
        public void onSuccess(Object obj) {
            GetDeviceNetTypesSupportedRequest.GetDeviceNetTypesSupportedResponse getDeviceNetTypesSupportedResponse;
            T t3;
            try {
                getDeviceNetTypesSupportedResponse = (GetDeviceNetTypesSupportedRequest.GetDeviceNetTypesSupportedResponse) JSON.parseObject(obj.toString(), GetDeviceNetTypesSupportedRequest.GetDeviceNetTypesSupportedResponse.class);
            } catch (Exception unused) {
                ALog.e(WifiBTComboDeviceService.TAG, "GetDeviceNetTypesSupportedResponse parse error");
                getDeviceNetTypesSupportedResponse = null;
            }
            if (getDeviceNetTypesSupportedResponse == null || (t3 = getDeviceNetTypesSupportedResponse.data) == 0) {
                ALog.e(WifiBTComboDeviceService.TAG, "GetDeviceNetTypesSupportedResponse response or data empty");
                DevService.ServiceListener serviceListener = this.val$serviceListener;
                if (serviceListener != null) {
                    serviceListener.onComplete(true, null);
                    return;
                }
                return;
            }
            int deviceNetType = TmpEnum.DeviceNetType.formatDeviceNetType((List) t3);
            if (DevService.isDeviceWifiAndBleCombo(deviceNetType)) {
                ISubDeviceChannel iSubDeviceChannel = this.val$subDevInfo.subDeviceChannel;
                if (iSubDeviceChannel != null) {
                    iSubDeviceChannel.offline(new ISubDeviceActionListener() { // from class: com.aliyun.alink.linksdk.tmp.service.WifiBTComboDeviceService.4.1
                        @Override // com.aliyun.alink.linksdk.channel.gateway.api.subdevice.ISubDeviceActionListener
                        public void onFailed(AError aError) {
                            ALog.d(WifiBTComboDeviceService.TAG, "offline onFailed aError:" + aError);
                        }

                        @Override // com.aliyun.alink.linksdk.channel.gateway.api.subdevice.ISubDeviceActionListener
                        public void onSuccess() {
                            ALog.d(WifiBTComboDeviceService.TAG, "offline onSuccess");
                        }
                    });
                }
                GateWayRequest getComboAccessInfoRequest = new GetComboAccessInfoRequest(null, null, this.val$subDevInfo.iotId);
                getComboAccessInfoRequest.sendRequest(getComboAccessInfoRequest, new AnonymousClass2());
                return;
            }
            ALog.e(WifiBTComboDeviceService.TAG, "isDeviceWifiAndBleCombo not  netType:" + deviceNetType);
            DevService.ServiceListener serviceListener2 = this.val$serviceListener;
            if (serviceListener2 != null) {
                serviceListener2.onComplete(true, null);
            }
        }
    }

    public void afterBind(final SubDevInfo subDevInfo, DevService.ServiceListener serviceListener) {
        CloudUtils.setDeviceExtendProperty(subDevInfo.iotId, TmpConstant.DATA_KEY_DEVICENAME, subDevInfo.deviceName, new IConnectSendListener() { // from class: com.aliyun.alink.linksdk.tmp.service.WifiBTComboDeviceService.1
            @Override // com.aliyun.alink.linksdk.cmp.core.listener.IConnectSendListener
            public void onFailure(ARequest aRequest, AError aError) {
                ALog.e(WifiBTComboDeviceService.TAG, "setDeviceExtendProperty onFailure error:" + aError + " iotid:" + subDevInfo.iotId + " deviceName:" + subDevInfo.deviceName);
            }

            @Override // com.aliyun.alink.linksdk.cmp.core.listener.IConnectSendListener
            public void onResponse(ARequest aRequest, AResponse aResponse) {
                ALog.d(WifiBTComboDeviceService.TAG, "setDeviceExtendProperty onResponse response:" + aResponse);
            }
        });
        DevService.setWifiStatus(subDevInfo.iotId, subDevInfo.deviceWifiStatus, new DevService.ServiceListenerEx() { // from class: com.aliyun.alink.linksdk.tmp.service.WifiBTComboDeviceService.2
            @Override // com.aliyun.alink.linksdk.tmp.service.DevService.ServiceListenerEx
            public void onComplete(boolean z10, String str) {
                ALog.d(WifiBTComboDeviceService.TAG, "setWifiStatus onComplete isSuccess:" + z10 + " iotid:" + subDevInfo.iotId + " data:" + str);
            }
        });
        GateWayRequest getByAccountAndDevRequest = new GetByAccountAndDevRequest(subDevInfo.iotId);
        getByAccountAndDevRequest.sendRequest(getByAccountAndDevRequest, new IGateWayRequestListener<GetByAccountAndDevRequest, GetByAccountAndDevRequest.GetByAccountAndDevResponse>() { // from class: com.aliyun.alink.linksdk.tmp.service.WifiBTComboDeviceService.3
            @Override // com.aliyun.alink.linksdk.tmp.device.request.IGateWayRequestListener
            public void onFail(GetByAccountAndDevRequest getByAccountAndDevRequest2, AError aError) {
                ALog.e(WifiBTComboDeviceService.TAG, "GetByAccountAndDevRequest onFail ");
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.aliyun.alink.linksdk.tmp.device.request.IGateWayRequestListener
            public void onSuccess(GetByAccountAndDevRequest getByAccountAndDevRequest2, GetByAccountAndDevRequest.GetByAccountAndDevResponse getByAccountAndDevResponse) {
                Map<String, Object> map;
                T t3 = getByAccountAndDevResponse.data;
                if (t3 == 0 || TextUtils.isEmpty(((GetByAccountAndDevRequest.GetByAccountAndDevData) t3).deviceName)) {
                    ALog.e(WifiBTComboDeviceService.TAG, "GetByAccountAndDevRequest empty ");
                    return;
                }
                TmpStorage.getInstance().saveDnToMac(((GetByAccountAndDevRequest.GetByAccountAndDevData) getByAccountAndDevResponse.data).deviceName, subDevInfo.deviceName);
                TmpStorage.getInstance().saveMacToDn(subDevInfo.deviceName, ((GetByAccountAndDevRequest.GetByAccountAndDevData) getByAccountAndDevResponse.data).deviceName);
                DeviceManager deviceManager = DeviceManager.getInstance();
                SubDevInfo subDevInfo2 = subDevInfo;
                String str = subDevInfo2.productKey;
                deviceManager.updateDeviceInfo(str, subDevInfo2.deviceName, str, ((GetByAccountAndDevRequest.GetByAccountAndDevData) getByAccountAndDevResponse.data).deviceName);
                DeviceBasicData deviceBasicData = DeviceManager.getInstance().getDeviceBasicData(TextHelper.combineStr(subDevInfo.productKey, ((GetByAccountAndDevRequest.GetByAccountAndDevData) getByAccountAndDevResponse.data).deviceName));
                if (deviceBasicData == null || (map = deviceBasicData.extraData) == null) {
                    return;
                }
                map.put(PalDiscoveryDeviceInfo.EXTRA_KEY_BREEZE_RESET, Boolean.FALSE);
            }
        });
        DeviceShadowMgr.getInstance().getDeviceSupportedNetTypesByIotId(subDevInfo.iotId, new AnonymousClass4(serviceListener, subDevInfo));
    }
}

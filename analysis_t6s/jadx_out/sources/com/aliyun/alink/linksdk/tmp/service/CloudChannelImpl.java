package com.aliyun.alink.linksdk.tmp.service;

import D0.c;
import android.text.TextUtils;
import androidx.media3.common.d;
import com.aliyun.alink.linksdk.alcs.lpbs.component.cloud.IDataDownListener;
import com.aliyun.alink.linksdk.alcs.lpbs.component.cloud.IThingCloudChannel;
import com.aliyun.alink.linksdk.alcs.lpbs.data.PalDeviceInfo;
import com.aliyun.alink.linksdk.channel.gateway.api.GatewayChannel;
import com.aliyun.alink.linksdk.channel.gateway.api.subdevice.ISubDeviceActionListener;
import com.aliyun.alink.linksdk.channel.gateway.api.subdevice.ISubDeviceChannel;
import com.aliyun.alink.linksdk.channel.gateway.api.subdevice.ISubDeviceConnectListener;
import com.aliyun.alink.linksdk.channel.gateway.api.subdevice.SubDeviceInfo;
import com.aliyun.alink.linksdk.cmp.core.base.AMessage;
import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.aliyun.alink.linksdk.tools.AError;
import com.aliyun.alink.linksdk.tools.ALog;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class CloudChannelImpl implements IThingCloudChannel {
    private static final String TAG = "[Tmp]CloudChannelImpl";
    private IDataDownListener mDataDownListener;
    private PalDeviceInfo mDeviceInfo;
    private ISubDeviceChannel mSubDeviceChannel;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public interface CloudChannelInitListener {
        void onComplete(boolean z10);
    }

    public CloudChannelImpl(PalDeviceInfo palDeviceInfo) {
        this.mDeviceInfo = palDeviceInfo;
    }

    @Override // com.aliyun.alink.linksdk.alcs.lpbs.component.cloud.IThingCloudChannel
    public void addDownDataListener(IDataDownListener iDataDownListener) {
        this.mDataDownListener = iDataDownListener;
    }

    public void deviceLogout() {
        ISubDeviceChannel iSubDeviceChannel = this.mSubDeviceChannel;
        if (iSubDeviceChannel != null) {
            iSubDeviceChannel.offline(new ISubDeviceActionListener() { // from class: com.aliyun.alink.linksdk.tmp.service.CloudChannelImpl.3
                @Override // com.aliyun.alink.linksdk.channel.gateway.api.subdevice.ISubDeviceActionListener
                public void onFailed(AError aError) {
                    ALog.d(CloudChannelImpl.TAG, "mSubDeviceChannel offline onFailed mDeviceInfo:" + CloudChannelImpl.this.mDeviceInfo);
                }

                @Override // com.aliyun.alink.linksdk.channel.gateway.api.subdevice.ISubDeviceActionListener
                public void onSuccess() {
                    ALog.d(CloudChannelImpl.TAG, "mSubDeviceChannel offline onSuccess mDeviceInfo:" + CloudChannelImpl.this.mDeviceInfo);
                }
            });
        }
    }

    public void initCloudChannel(Map<String, Object> map, final CloudChannelInitListener cloudChannelInitListener) {
        final String str = map != null ? (String) map.get(TmpConstant.KEY_SIGN_METHOD) : null;
        final String str2 = map != null ? (String) map.get(TmpConstant.KEY_SIGN_VALUE) : null;
        final String str3 = map != null ? (String) map.get(TmpConstant.KEY_CLIENT_ID) : null;
        PalDeviceInfo palDeviceInfo = this.mDeviceInfo;
        String str4 = palDeviceInfo.productModel;
        String str5 = palDeviceInfo.deviceId;
        StringBuilder sbO = d.o("initCloudChannel signMethod:", str, " signValue:", str2, " clientId:");
        c.C(sbO, str3, " subProductKey:", str4, " subDeviceName:");
        sbO.append(str5);
        sbO.append(" listener:");
        sbO.append(cloudChannelInitListener);
        ALog.d(TAG, sbO.toString());
        if (cloudChannelInitListener == null) {
            ALog.e(TAG, "initCloudChannel listener empty");
            return;
        }
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            GatewayChannel.getInstance().addSubDeviceForILopGlobal(new SubDeviceInfo(str4, str5), new ISubDeviceConnectListener() { // from class: com.aliyun.alink.linksdk.tmp.service.CloudChannelImpl.2
                @Override // com.aliyun.alink.linksdk.channel.gateway.api.subdevice.ISubDeviceConnectListener
                public String getClientId() {
                    return str3;
                }

                @Override // com.aliyun.alink.linksdk.channel.gateway.api.subdevice.ISubDeviceConnectListener
                public Map<String, Object> getSignExtraData() {
                    return new HashMap();
                }

                @Override // com.aliyun.alink.linksdk.channel.gateway.api.subdevice.ISubDeviceConnectListener
                public String getSignMethod() {
                    return str;
                }

                @Override // com.aliyun.alink.linksdk.channel.gateway.api.subdevice.ISubDeviceConnectListener
                public String getSignValue() {
                    return str2;
                }

                @Override // com.aliyun.alink.linksdk.channel.gateway.api.subdevice.ISubDeviceConnectListener
                public void onConnectResult(boolean z10, ISubDeviceChannel iSubDeviceChannel, AError aError) {
                    StringBuilder sb2 = new StringBuilder("添加拓扑关系，onConnectResult， isSucc = ");
                    sb2.append(z10);
                    sb2.append(" channel:");
                    sb2.append(iSubDeviceChannel);
                    sb2.append(", error =");
                    d.C(sb2, aError != null ? aError.getMsg() : "", CloudChannelImpl.TAG);
                    if (!z10 || iSubDeviceChannel == null) {
                        cloudChannelInitListener.onComplete(false);
                        return;
                    }
                    CloudChannelImpl.this.mSubDeviceChannel = iSubDeviceChannel;
                    CloudChannelImpl.this.mSubDeviceChannel.online(new ISubDeviceActionListener() { // from class: com.aliyun.alink.linksdk.tmp.service.CloudChannelImpl.2.1
                        @Override // com.aliyun.alink.linksdk.channel.gateway.api.subdevice.ISubDeviceActionListener
                        public void onFailed(AError aError2) {
                            ALog.d(CloudChannelImpl.TAG, "上线请求失败， error = " + aError2.getMsg());
                            cloudChannelInitListener.onComplete(false);
                        }

                        @Override // com.aliyun.alink.linksdk.channel.gateway.api.subdevice.ISubDeviceActionListener
                        public void onSuccess() {
                            ALog.d(CloudChannelImpl.TAG, "上线请求成功");
                            cloudChannelInitListener.onComplete(true);
                        }
                    });
                    cloudChannelInitListener.onComplete(false);
                }

                @Override // com.aliyun.alink.linksdk.channel.gateway.api.subdevice.ISubDeviceConnectListener
                public void onDataPush(String str6, AMessage aMessage) {
                    ALog.d(CloudChannelImpl.TAG, "子设备下行： topic = " + str6 + " ,data = " + aMessage);
                    if (CloudChannelImpl.this.mDataDownListener == null || aMessage == null || !(aMessage.getData() instanceof byte[])) {
                        return;
                    }
                    CloudChannelImpl.this.mDataDownListener.onDataDown(str6, (byte[]) aMessage.getData());
                }
            });
        } else if (TextUtils.isEmpty(str4) || TextUtils.isEmpty(str5)) {
            cloudChannelInitListener.onComplete(false);
        } else {
            DevService.subDeviceAuthenLogin(str4, str5, false, new DevService.ServiceListener() { // from class: com.aliyun.alink.linksdk.tmp.service.CloudChannelImpl.1
                @Override // com.aliyun.alink.linksdk.tmp.service.DevService.ServiceListener
                public void onComplete(boolean z10, Object obj) {
                    ALog.d(CloudChannelImpl.TAG, "上线请求 isSuccess:" + z10);
                    if (z10 && obj != null) {
                        try {
                            if (obj instanceof Map) {
                                CloudChannelImpl.this.mSubDeviceChannel = (ISubDeviceChannel) ((Map) obj).get(DevService.BUNDLE_KEY_SUBCHANNEL);
                            }
                        } catch (Exception e10) {
                            d.w(e10, new StringBuilder("subDeviceAuthenLogin Exception:"), CloudChannelImpl.TAG);
                        } catch (Throwable th) {
                            ALog.e(CloudChannelImpl.TAG, "subDeviceAuthenLogin Throwable:" + th.toString());
                        }
                    }
                    cloudChannelInitListener.onComplete(z10);
                }
            });
        }
    }

    @Override // com.aliyun.alink.linksdk.alcs.lpbs.component.cloud.IThingCloudChannel
    public void removeDownDataListener(IDataDownListener iDataDownListener) {
        this.mDataDownListener = null;
    }

    @Override // com.aliyun.alink.linksdk.alcs.lpbs.component.cloud.IThingCloudChannel
    public void reportData(final String str, byte[] bArr) {
        String str2;
        try {
            try {
                if (this.mSubDeviceChannel == null) {
                    ALog.e(TAG, "reportData topic:" + str + " mSubDeviceChannel empty");
                    return;
                }
                try {
                    str2 = new String(bArr, "UTF-8");
                } catch (Exception e10) {
                    ALog.e(TAG, e10.toString());
                    str2 = null;
                }
                ALog.d(TAG, "reportData topic:" + str + " data:" + str2);
                this.mSubDeviceChannel.uploadData(str, str2, new ISubDeviceActionListener() { // from class: com.aliyun.alink.linksdk.tmp.service.CloudChannelImpl.5
                    @Override // com.aliyun.alink.linksdk.channel.gateway.api.subdevice.ISubDeviceActionListener
                    public void onFailed(AError aError) {
                        ALog.d(CloudChannelImpl.TAG, "onFailed topic:" + str + " aError:" + aError);
                    }

                    @Override // com.aliyun.alink.linksdk.channel.gateway.api.subdevice.ISubDeviceActionListener
                    public void onSuccess() {
                        d.C(new StringBuilder("onSuccess topic:"), str, CloudChannelImpl.TAG);
                    }
                });
            } catch (Throwable th) {
                ALog.e(TAG, "reportData Throwable:" + th.toString());
            }
        } catch (Exception e11) {
            d.w(e11, new StringBuilder("reportData Exception:"), TAG);
        }
    }

    public void uninitChannel() {
        ISubDeviceChannel iSubDeviceChannel = this.mSubDeviceChannel;
        if (iSubDeviceChannel != null) {
            iSubDeviceChannel.offline(new ISubDeviceActionListener() { // from class: com.aliyun.alink.linksdk.tmp.service.CloudChannelImpl.4
                @Override // com.aliyun.alink.linksdk.channel.gateway.api.subdevice.ISubDeviceActionListener
                public void onFailed(AError aError) {
                    ALog.d(CloudChannelImpl.TAG, "mSubDeviceChannel offline onFailed mDeviceInfo:" + CloudChannelImpl.this.mDeviceInfo);
                }

                @Override // com.aliyun.alink.linksdk.channel.gateway.api.subdevice.ISubDeviceActionListener
                public void onSuccess() {
                    ALog.d(CloudChannelImpl.TAG, "mSubDeviceChannel offline onSuccess mDeviceInfo:" + CloudChannelImpl.this.mDeviceInfo);
                }
            });
        }
    }

    @Override // com.aliyun.alink.linksdk.alcs.lpbs.component.cloud.IThingCloudChannel
    public void reportData(final String str, Object obj, final IThingCloudChannel.IChannelActionListener iChannelActionListener) {
        String strValueOf;
        if (this.mSubDeviceChannel != null) {
            try {
                strValueOf = String.valueOf(obj);
            } catch (Exception e10) {
                ALog.e(TAG, e10.toString());
                strValueOf = null;
            }
            d.z("reportData topic:", str, " data:", strValueOf, TAG);
            this.mSubDeviceChannel.uploadData(str, strValueOf, new ISubDeviceActionListener() { // from class: com.aliyun.alink.linksdk.tmp.service.CloudChannelImpl.6
                @Override // com.aliyun.alink.linksdk.channel.gateway.api.subdevice.ISubDeviceActionListener
                public void onFailed(AError aError) {
                    ALog.d(CloudChannelImpl.TAG, "onFailed topic:" + str + " aError:" + aError);
                    if (iChannelActionListener != null) {
                        AError aError2 = new AError();
                        if (aError != null) {
                            aError2.setCode(aError.getCode());
                            aError2.setMsg(aError.getMsg());
                            aError2.setSubCode(aError.getSubCode());
                            aError2.setSubMsg(aError.getSubMsg());
                        }
                        iChannelActionListener.onFailed(aError2);
                    }
                }

                @Override // com.aliyun.alink.linksdk.channel.gateway.api.subdevice.ISubDeviceActionListener
                public void onSuccess() {
                    d.C(new StringBuilder("onSuccess topic:"), str, CloudChannelImpl.TAG);
                    IThingCloudChannel.IChannelActionListener iChannelActionListener2 = iChannelActionListener;
                    if (iChannelActionListener2 != null) {
                        iChannelActionListener2.onSuccess();
                    }
                }
            });
            return;
        }
        ALog.e(TAG, "reportData topic:" + str + " mSubDeviceChannel empty");
    }
}

package com.aliyun.alink.linksdk.tmp.resource;

import android.text.TextUtils;
import com.aliyun.alink.linksdk.tmp.api.OutputParams;
import com.aliyun.alink.linksdk.tmp.device.payload.ValueWrapper;
import com.aliyun.alink.linksdk.tmp.devicemodel.DeviceModel;
import com.aliyun.alink.linksdk.tmp.devicemodel.Profile;
import com.aliyun.alink.linksdk.tmp.listener.ITResRequestHandler;
import com.aliyun.alink.linksdk.tmp.listener.ITResResponseCallback;
import com.aliyun.alink.linksdk.tmp.utils.ErrorInfo;
import com.aliyun.alink.linksdk.tmp.utils.GsonUtils;
import com.aliyun.alink.linksdk.tmp.utils.WifiManagerUtil;
import com.aliyun.alink.linksdk.tools.ALog;
import java.net.InetAddress;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class a implements ITResRequestHandler {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f15708e = "[Tmp]DiscoveryResHander";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected String f15709a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected String f15710b;
    protected DeviceModel c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected int f15711d;

    public a(String str, String str2, DeviceModel deviceModel) {
        a(str, str2, deviceModel);
    }

    public void a(String str, String str2, DeviceModel deviceModel) {
        this.f15709a = str;
        this.f15710b = str2;
        this.c = deviceModel;
        if (deviceModel != null) {
            String json = GsonUtils.toJson(deviceModel);
            if (TextUtils.isEmpty(json)) {
                return;
            }
            this.f15711d = json.length();
        }
    }

    @Override // com.aliyun.alink.linksdk.tmp.listener.IDevListener
    public void onFail(Object obj, ErrorInfo errorInfo) {
        ALog.d(f15708e, "onFail errorInfo:" + errorInfo);
    }

    @Override // com.aliyun.alink.linksdk.tmp.listener.ITResRequestHandler
    public void onProcess(String str, Object obj, ITResResponseCallback iTResResponseCallback) {
        Profile profile = new Profile();
        profile.setProdKey(this.f15709a);
        profile.setName(this.f15710b);
        profile.port = 5683;
        InetAddress ipAddress = WifiManagerUtil.getIpAddress(WifiManagerUtil.NetworkType.WLAN);
        profile.addr = ipAddress == null ? "" : ipAddress.getHostAddress();
        ValueWrapper valueWrapper = new ValueWrapper();
        ALog.d(f15708e, "onProcess identifier mDeviceModelLength:" + this.f15711d + " mDeviceModel:" + this.c);
        DeviceModel deviceModel = this.c;
        if (deviceModel == null || this.f15711d > 3072) {
            HashMap map = new HashMap();
            map.put("profile", profile);
            valueWrapper.setValue(map);
        } else {
            deviceModel.setProfile(profile);
            valueWrapper.setValue(this.c);
        }
        iTResResponseCallback.onComplete("dev", null, new OutputParams("deviceModel", valueWrapper));
    }

    @Override // com.aliyun.alink.linksdk.tmp.listener.IDevListener
    public void onSuccess(Object obj, OutputParams outputParams) {
        ALog.d(f15708e, "onSuccess returnValue:" + outputParams);
    }
}

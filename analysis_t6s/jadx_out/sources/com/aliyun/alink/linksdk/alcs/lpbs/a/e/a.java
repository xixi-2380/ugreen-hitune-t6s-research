package com.aliyun.alink.linksdk.alcs.lpbs.a.e;

import android.text.TextUtils;
import com.alibaba.fastjson.JSONObject;
import com.aliyun.alink.linksdk.alcs.lpbs.api.PluginMgr;
import com.aliyun.alink.linksdk.alcs.lpbs.bridge.IPalConnect;
import com.aliyun.alink.linksdk.alcs.lpbs.component.cloud.ICloudChannelFactory;
import com.aliyun.alink.linksdk.alcs.lpbs.component.cloud.IDataDownListener;
import com.aliyun.alink.linksdk.alcs.lpbs.component.cloud.IThingCloudChannel;
import com.aliyun.alink.linksdk.alcs.lpbs.data.PalDeviceInfo;
import com.aliyun.alink.linksdk.alcs.lpbs.listener.PalConnectListener;
import com.aliyun.alink.linksdk.tools.AError;
import com.aliyun.alink.linksdk.tools.ALog;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class a implements PalConnectListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f15161a = "[AlcsLPBS]CloudCreateListener";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private PalDeviceInfo f15162b;
    private PalConnectListener c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.aliyun.alink.linksdk.alcs.lpbs.a.a.a f15163d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private IDataDownListener f15164e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private IPalConnect f15165f;

    public a(PalDeviceInfo palDeviceInfo, PalConnectListener palConnectListener, IDataDownListener iDataDownListener, com.aliyun.alink.linksdk.alcs.lpbs.a.a.a aVar, IPalConnect iPalConnect) {
        this.f15162b = palDeviceInfo;
        this.c = palConnectListener;
        this.f15163d = aVar;
        this.f15164e = iDataDownListener;
        this.f15165f = iPalConnect;
    }

    @Override // com.aliyun.alink.linksdk.alcs.lpbs.listener.PalConnectListener
    public void onLoad(final int i3, final Map<String, Object> map, PalDeviceInfo palDeviceInfo) {
        ALog.d(f15161a, "onLoad errorCode:" + i3 + " params:" + map);
        if (i3 == 0 && PluginMgr.getInstance().isDataToCloud(this.f15162b)) {
            this.f15163d.a(this.f15162b, map, this.f15164e, new ICloudChannelFactory.FactoryListener() { // from class: com.aliyun.alink.linksdk.alcs.lpbs.a.e.a.1
                @Override // com.aliyun.alink.linksdk.alcs.lpbs.component.cloud.ICloudChannelFactory.FactoryListener
                public void onCreate(PalDeviceInfo palDeviceInfo2, IThingCloudChannel iThingCloudChannel) {
                    ALog.d(a.f15161a, "onCreate channel:" + iThingCloudChannel + " mConnect: " + a.this.f15165f);
                    if (a.this.c != null) {
                        a.this.c.onLoad(i3, map, palDeviceInfo2);
                    }
                    if (iThingCloudChannel != null) {
                        a aVar = a.this;
                        Map map2 = map;
                        aVar.a(map2 != null ? (String) map2.get("version") : null, palDeviceInfo2.productModel, palDeviceInfo2.deviceId, iThingCloudChannel);
                        a aVar2 = a.this;
                        Map map3 = map;
                        aVar2.b(map3 != null ? (String) map3.get("activateInfo") : null, palDeviceInfo2.productModel, palDeviceInfo2.deviceId, iThingCloudChannel);
                        try {
                            if (a.this.f15165f != null) {
                                a.this.f15165f.onCloudChannelCreate(iThingCloudChannel);
                            }
                        } catch (Throwable th) {
                            ALog.e(a.f15161a, "onCloudChannelCreate error:" + th.toString());
                        }
                    }
                }
            });
            return;
        }
        PalConnectListener palConnectListener = this.c;
        if (palConnectListener != null) {
            palConnectListener.onLoad(i3, map, palDeviceInfo);
        }
    }

    public void a(final String str, String str2, String str3, IThingCloudChannel iThingCloudChannel) {
        if (iThingCloudChannel != null && !TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
            final String strH = androidx.media3.common.d.h("/ota/device/inform/", str2, "/", str3);
            HashMap map = new HashMap();
            map.put("id", 1);
            HashMap map2 = new HashMap();
            map2.put("version", str);
            map.put("params", map2);
            iThingCloudChannel.reportData(strH, new JSONObject(map).toString(), new IThingCloudChannel.IChannelActionListener() { // from class: com.aliyun.alink.linksdk.alcs.lpbs.a.e.a.2
                @Override // com.aliyun.alink.linksdk.alcs.lpbs.component.cloud.IThingCloudChannel.IChannelActionListener
                public void onFailed(AError aError) {
                    ALog.w(a.f15161a, "reportVersion fail. aError:" + aError);
                }

                @Override // com.aliyun.alink.linksdk.alcs.lpbs.component.cloud.IThingCloudChannel.IChannelActionListener
                public void onSuccess() {
                    ALog.i(a.f15161a, "reportVersion success version:" + str + " topic:" + strH);
                }
            });
            return;
        }
        ALog.e(f15161a, "reportVersion channel:" + iThingCloudChannel + " version:" + str + " productKey:" + str2 + " deviceName:" + str3);
    }

    public void b(final String str, String str2, String str3, IThingCloudChannel iThingCloudChannel) {
        if (iThingCloudChannel == null || TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3)) {
            ALog.e(f15161a, "reportActivateInfo channel:" + iThingCloudChannel + " activateInfo:" + str + " productKey:" + str2 + " deviceName:" + str3);
            return;
        }
        final String strI = androidx.media3.common.d.i("/sys/", str2, "/", str3, "/thing/deviceinfo/update");
        HashMap map = new HashMap();
        map.put("id", Long.valueOf(new SecureRandom().nextLong()));
        map.put("version", "1.0");
        map.put("method", "thing.deviceinfo.update");
        ArrayList arrayList = new ArrayList();
        HashMap mapR = androidx.media3.common.d.r("attrKey", "SYS_ALIOS_ACTIVATION", "attrValue", str);
        mapR.put("domain", "SYSTEM");
        arrayList.add(mapR);
        map.put("params", arrayList);
        String jSONString = new JSONObject(map).toJSONString();
        ALog.d(f15161a, "payload:" + jSONString);
        iThingCloudChannel.reportData(strI, jSONString, new IThingCloudChannel.IChannelActionListener() { // from class: com.aliyun.alink.linksdk.alcs.lpbs.a.e.a.3
            @Override // com.aliyun.alink.linksdk.alcs.lpbs.component.cloud.IThingCloudChannel.IChannelActionListener
            public void onFailed(AError aError) {
                ALog.w(a.f15161a, "reportActivateInfo fail. aError:" + aError);
            }

            @Override // com.aliyun.alink.linksdk.alcs.lpbs.component.cloud.IThingCloudChannel.IChannelActionListener
            public void onSuccess() {
                ALog.i(a.f15161a, "reportActivateInfo success activateInfo:" + str + " topic:" + strI);
            }
        });
    }
}

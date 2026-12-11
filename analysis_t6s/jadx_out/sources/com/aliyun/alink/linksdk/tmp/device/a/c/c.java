package com.aliyun.alink.linksdk.tmp.device.a.c;

import com.aliyun.alink.linksdk.tmp.connect.d;
import com.aliyun.alink.linksdk.tmp.data.device.Option;
import com.aliyun.alink.linksdk.tmp.data.ut.ExtraData;
import com.aliyun.alink.linksdk.tmp.device.a.e;
import com.aliyun.alink.linksdk.tmp.device.payload.KeyValuePair;
import com.aliyun.alink.linksdk.tmp.device.payload.ValueWrapper;
import com.aliyun.alink.linksdk.tmp.device.payload.service.ServiceRequestPayload;
import com.aliyun.alink.linksdk.tmp.device.payload.service.ServiceResponsePayload;
import com.aliyun.alink.linksdk.tmp.listener.IDevListener;
import com.aliyun.alink.linksdk.tmp.utils.ErrorInfo;
import com.aliyun.alink.linksdk.tmp.utils.GsonUtils;
import com.aliyun.alink.linksdk.tmp.utils.TextHelper;
import com.aliyun.alink.linksdk.tools.ALog;
import com.google.gson.reflect.TypeToken;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class c extends e<c> implements com.aliyun.alink.linksdk.tmp.connect.c {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final String f15579i = "[Tmp]InvokeGroupService";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected String f15580f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected List<KeyValuePair> f15581g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected Option f15582h;

    public c(com.aliyun.alink.linksdk.tmp.device.b bVar, IDevListener iDevListener) {
        super(bVar, iDevListener);
    }

    public c a(String str) {
        this.f15580f = str;
        return this;
    }

    public c a(List<KeyValuePair> list) {
        this.f15581g = list;
        return this;
    }

    public c a(ExtraData extraData) {
        if (extraData != null) {
            this.f15582h = extraData.option;
        }
        return this;
    }

    @Override // com.aliyun.alink.linksdk.tmp.device.a.a
    public boolean a() {
        HashMap map = new HashMap();
        List<KeyValuePair> list = this.f15581g;
        if (list != null && !list.isEmpty()) {
            for (KeyValuePair keyValuePair : this.f15581g) {
                map.put(keyValuePair.getKey(), keyValuePair.getValueWrapper());
            }
        }
        com.aliyun.alink.linksdk.tmp.device.b bVar = this.c.get();
        if (bVar == null) {
            ALog.e(f15579i, "groupImpl null");
            b((Object) null, new ErrorInfo(300, "param is invalid"));
            return false;
        }
        com.aliyun.alink.linksdk.tmp.connect.c.b bVarB = bVar.b();
        if (bVarB == null) {
            ALog.e(f15579i, "groupConnect null");
            b((Object) null, new ErrorInfo(300, "param is invalid"));
            return false;
        }
        ServiceRequestPayload serviceRequestPayload = new ServiceRequestPayload(null, null);
        serviceRequestPayload.setMethod(TextHelper.foramtMethod(this.f15580f));
        serviceRequestPayload.setParams((Map<String, ValueWrapper>) map);
        bVarB.a(com.aliyun.alink.linksdk.tmp.connect.a.a.b.a(this.f15580f, bVar.a().localGroupId).b(bVar.a().accessInfo.mAccessKey, bVar.a().accessInfo.mAccessToken).a(bVar.a().localGroupDeviceData).b(serviceRequestPayload).c(), this);
        ALog.d(f15579i, "InvokeGroupService mServiceIdentifier:" + this.f15580f + " mServiceArgs:" + this.f15581g);
        return false;
    }

    @Override // com.aliyun.alink.linksdk.tmp.connect.c
    public void a(d dVar, com.aliyun.alink.linksdk.tmp.connect.e eVar) {
        ServiceResponsePayload serviceResponsePayload;
        ALog.e(f15579i, "onLoad response:" + eVar);
        if (eVar != null && eVar.b() && (serviceResponsePayload = (ServiceResponsePayload) GsonUtils.fromJson(eVar.e(), new TypeToken<ServiceResponsePayload>() { // from class: com.aliyun.alink.linksdk.tmp.device.a.c.c.1
        }.getType())) != null && serviceResponsePayload.getCode() == 200) {
            a(dVar, eVar);
            return;
        }
        ALog.e(f15579i, "onLoad error response:" + eVar);
        b(dVar, new ErrorInfo(300, "response error"));
    }

    @Override // com.aliyun.alink.linksdk.tmp.connect.c
    public void a(d dVar, ErrorInfo errorInfo) {
        ALog.e(f15579i, "onError errorInfo:" + errorInfo);
        b((Object) null, errorInfo);
    }
}

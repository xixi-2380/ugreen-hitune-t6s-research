package com.aliyun.alink.linksdk.tmp.device.a.h;

import com.aliyun.alink.linksdk.tmp.api.DeviceBasicData;
import com.aliyun.alink.linksdk.tmp.api.OutputParams;
import com.aliyun.alink.linksdk.tmp.connect.a.l;
import com.aliyun.alink.linksdk.tmp.connect.c;
import com.aliyun.alink.linksdk.tmp.connect.e;
import com.aliyun.alink.linksdk.tmp.data.device.Option;
import com.aliyun.alink.linksdk.tmp.data.ut.ExtraData;
import com.aliyun.alink.linksdk.tmp.device.a.d;
import com.aliyun.alink.linksdk.tmp.device.payload.KeyValuePair;
import com.aliyun.alink.linksdk.tmp.device.payload.ValueWrapper;
import com.aliyun.alink.linksdk.tmp.device.payload.service.ServiceRequestPayload;
import com.aliyun.alink.linksdk.tmp.device.payload.service.ServiceResponsePayload;
import com.aliyun.alink.linksdk.tmp.devicemodel.DeviceModel;
import com.aliyun.alink.linksdk.tmp.listener.IDevListener;
import com.aliyun.alink.linksdk.tmp.utils.ErrorInfo;
import com.aliyun.alink.linksdk.tmp.utils.GsonUtils;
import com.aliyun.alink.linksdk.tmp.utils.LogCat;
import com.aliyun.alink.linksdk.tmp.utils.TextHelper;
import com.aliyun.alink.linksdk.tools.ALog;
import com.google.gson.reflect.TypeToken;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class a extends d<a> implements c {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    protected static final String f15649n = "[Tmp]InvokeServiceTask";

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    protected String f15650o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    protected List<KeyValuePair> f15651p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    protected Option f15652q;

    public a(com.aliyun.alink.linksdk.tmp.device.a aVar, DeviceBasicData deviceBasicData, IDevListener iDevListener) {
        super(aVar, iDevListener);
        a(deviceBasicData);
    }

    @Override // com.aliyun.alink.linksdk.tmp.device.a.d
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public a a(DeviceModel deviceModel) {
        this.k = deviceModel;
        return this;
    }

    @Override // com.aliyun.alink.linksdk.tmp.device.a.d, com.aliyun.alink.linksdk.tmp.device.a.a
    /* JADX INFO: renamed from: b */
    public void a(com.aliyun.alink.linksdk.tmp.connect.d dVar, e eVar, ErrorInfo errorInfo) {
        if (this.f15586f == null) {
            LogCat.e(f15649n, "onFlowComplete handler empty error");
        } else if (dVar == null) {
            super.a(dVar, eVar, errorInfo);
        } else {
            this.f15586f.onSuccess(dVar.b(), new OutputParams(((ServiceResponsePayload) GsonUtils.fromJson(eVar.e(), new TypeToken<ServiceResponsePayload>() { // from class: com.aliyun.alink.linksdk.tmp.device.a.h.a.1
            }.getType())).getData()));
        }
    }

    public a a(String str) {
        this.f15650o = str;
        return this;
    }

    public a a(List<KeyValuePair> list) {
        this.f15651p = list;
        return this;
    }

    public a a(ExtraData extraData) {
        if (extraData != null) {
            this.f15652q = extraData.option;
        }
        return this;
    }

    @Override // com.aliyun.alink.linksdk.tmp.device.a.d, com.aliyun.alink.linksdk.tmp.device.a.a
    public boolean a() {
        super.a();
        HashMap map = new HashMap();
        List<KeyValuePair> list = this.f15651p;
        if (list != null && !list.isEmpty()) {
            for (KeyValuePair keyValuePair : this.f15651p) {
                map.put(keyValuePair.getKey(), keyValuePair.getValueWrapper());
            }
        }
        DeviceBasicData deviceBasicData = this.j;
        if (deviceBasicData != null && this.k != null && this.f15589i != null) {
            ServiceRequestPayload serviceRequestPayload = new ServiceRequestPayload(deviceBasicData.getProductKey(), this.j.getDeviceName());
            serviceRequestPayload.setMethod(TextHelper.foramtMethod(this.f15650o));
            serviceRequestPayload.setParams((Map<String, ValueWrapper>) map);
            this.f15589i.a(l.d().a(this.j.getAddr()).a(this.j.getPort()).a(this.f15585e).k(this.k.getProfile().getProdKey()).l(this.k.getProfile().getName()).m(TextHelper.foramtMethod(this.f15650o)).a(true).a(this.f15652q).b(serviceRequestPayload).c(), this);
            LogCat.d(f15649n, "mServiceIdentifier:" + this.f15650o + " mServiceArgs:" + this.f15651p);
            return true;
        }
        ALog.e(f15649n, "mDeviceBasicData or mDeviceModel or mConnect null");
        b((Object) null, new ErrorInfo(300, "param is invalid"));
        return false;
    }

    @Override // com.aliyun.alink.linksdk.tmp.connect.c
    public void a(com.aliyun.alink.linksdk.tmp.connect.d dVar, e eVar) {
        ServiceResponsePayload serviceResponsePayload;
        if (eVar != null && eVar.b() && (serviceResponsePayload = (ServiceResponsePayload) GsonUtils.fromJson(eVar.e(), new TypeToken<ServiceResponsePayload>() { // from class: com.aliyun.alink.linksdk.tmp.device.a.h.a.2
        }.getType())) != null && serviceResponsePayload.getCode() == 200) {
            a(dVar, eVar);
            return;
        }
        LogCat.e(f15649n, "onLoad error response:" + eVar);
        b(dVar, new ErrorInfo(300, "response error"));
    }

    @Override // com.aliyun.alink.linksdk.tmp.connect.c
    public void a(com.aliyun.alink.linksdk.tmp.connect.d dVar, ErrorInfo errorInfo) {
        b(dVar, errorInfo);
    }
}

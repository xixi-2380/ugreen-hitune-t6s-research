package com.aliyun.alink.linksdk.tmp.device.a.b;

import android.text.TextUtils;
import com.aliyun.alink.linksdk.tmp.api.DeviceBasicData;
import com.aliyun.alink.linksdk.tmp.connect.CommonRequestBuilder;
import com.aliyun.alink.linksdk.tmp.connect.e;
import com.aliyun.alink.linksdk.tmp.device.a.d;
import com.aliyun.alink.linksdk.tmp.device.payload.CommonResponsePayload;
import com.aliyun.alink.linksdk.tmp.device.payload.event.EventRequestPayload;
import com.aliyun.alink.linksdk.tmp.devicemodel.DeviceModel;
import com.aliyun.alink.linksdk.tmp.event.INotifyHandler;
import com.aliyun.alink.linksdk.tmp.listener.IDevListener;
import com.aliyun.alink.linksdk.tmp.utils.ErrorInfo;
import com.aliyun.alink.linksdk.tmp.utils.GsonUtils;
import com.aliyun.alink.linksdk.tmp.utils.LogCat;
import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.google.gson.reflect.TypeToken;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class a extends d<a> implements com.aliyun.alink.linksdk.tmp.connect.c {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    protected String f15559n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    protected INotifyHandler f15560o;

    public a(com.aliyun.alink.linksdk.tmp.device.a aVar, DeviceBasicData deviceBasicData, IDevListener iDevListener) {
        super(aVar, iDevListener);
        a(deviceBasicData);
        a(aVar);
    }

    @Override // com.aliyun.alink.linksdk.tmp.device.a.a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public void a(com.aliyun.alink.linksdk.tmp.connect.d dVar, e eVar) {
        super.a(dVar, eVar);
    }

    public a a(String str) {
        this.f15559n = str;
        return this;
    }

    public boolean b() {
        com.aliyun.alink.linksdk.tmp.device.a aVar = this.f15588h;
        if (aVar == null || TextUtils.isEmpty(this.f15559n)) {
            return false;
        }
        aVar.c(this.f15559n);
        return true;
    }

    @Override // com.aliyun.alink.linksdk.tmp.device.a.d, com.aliyun.alink.linksdk.tmp.device.a.a
    public boolean a() {
        com.aliyun.alink.linksdk.tmp.device.a aVar;
        super.a();
        EventRequestPayload eventRequestPayload = new EventRequestPayload(this.j.getProductKey(), this.j.getDeviceName());
        if (this.k == null && (aVar = this.f15588h) != null && aVar != null) {
            this.k = aVar.d();
        }
        DeviceModel deviceModel = this.k;
        if (deviceModel != null) {
            eventRequestPayload.setMethod(deviceModel.getEventMethod(this.f15559n));
        }
        com.aliyun.alink.linksdk.tmp.connect.d dVarC = com.aliyun.alink.linksdk.tmp.connect.a.a.d().a(this.j.getAddr()).a(this.j.getPort()).k(this.j.getProductKey()).l(this.j.getDeviceName()).a(this.f15585e).a(true).c(false).m(eventRequestPayload.getMethod()).c(CommonRequestBuilder.a(this.j.getProductKey(), this.j.getDeviceName(), eventRequestPayload.getMethod(), TmpConstant.URI_SYS_PATH_PRE)).b(eventRequestPayload).c();
        com.aliyun.alink.linksdk.tmp.connect.b bVar = this.f15589i;
        if (bVar != null) {
            bVar.b(dVarC, this);
        }
        LogCat.d("[Tmp]DeviceAsyncTask", "action mEventNameList:" + this.f15559n + " devId:" + this.j.getDeviceName());
        return true;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.aliyun.alink.linksdk.tmp.connect.c
    public void a(com.aliyun.alink.linksdk.tmp.connect.d dVar, e eVar) {
        if (eVar == null || !eVar.b() || ((CommonResponsePayload) GsonUtils.fromJson(eVar.e(), new TypeToken<CommonResponsePayload>() { // from class: com.aliyun.alink.linksdk.tmp.device.a.b.a.1
        }.getType())).getCode() != 200) {
            LogCat.d("[Tmp]DeviceAsyncTask", "onLoad normal error");
            b(dVar, new ErrorInfo(300, "response error"));
        } else {
            LogCat.d("[Tmp]DeviceAsyncTask", "onLoad normal success");
            a(dVar, eVar);
        }
    }

    @Override // com.aliyun.alink.linksdk.tmp.connect.c
    public void a(com.aliyun.alink.linksdk.tmp.connect.d dVar, ErrorInfo errorInfo) {
        b(dVar, errorInfo);
    }
}

package com.aliyun.alink.linksdk.tmp.device.a.e;

import com.aliyun.alink.linksdk.tmp.api.DeviceBasicData;
import com.aliyun.alink.linksdk.tmp.connect.a.f;
import com.aliyun.alink.linksdk.tmp.connect.e;
import com.aliyun.alink.linksdk.tmp.device.a.d;
import com.aliyun.alink.linksdk.tmp.device.payload.CommonResponsePayload;
import com.aliyun.alink.linksdk.tmp.device.payload.cloud.EncryptGroupAuthInfo;
import com.aliyun.alink.linksdk.tmp.listener.IDevListener;
import com.aliyun.alink.linksdk.tmp.utils.ErrorInfo;
import com.aliyun.alink.linksdk.tmp.utils.GsonUtils;
import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.google.gson.reflect.TypeToken;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class b extends d<b> implements com.aliyun.alink.linksdk.tmp.connect.c {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    protected static final String f15624n = "[Tmp]GroupAuthTask";

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    protected String f15625o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    protected String f15626p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    protected String f15627q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    protected String f15628r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    protected String f15629s;

    public b(com.aliyun.alink.linksdk.tmp.device.a aVar, DeviceBasicData deviceBasicData, IDevListener iDevListener) {
        super(aVar, iDevListener);
        a(aVar);
        a(deviceBasicData);
    }

    public b a(String str) {
        this.f15626p = str;
        return this;
    }

    public b b(String str) {
        this.f15625o = str;
        return this;
    }

    public b a(String str, EncryptGroupAuthInfo encryptGroupAuthInfo) {
        this.f15627q = str;
        if (encryptGroupAuthInfo != null) {
            if (TmpConstant.GROUP_ROLE_DEVICE.equalsIgnoreCase(str)) {
                this.f15628r = encryptGroupAuthInfo.encryptGroupKeyPrefix;
                this.f15629s = encryptGroupAuthInfo.encryptGroupSecret;
                return this;
            }
            if (TmpConstant.GROUP_ROLE_CONTROLLER.equalsIgnoreCase(this.f15627q)) {
                this.f15628r = encryptGroupAuthInfo.encryptAccessKey;
                this.f15629s = encryptGroupAuthInfo.encryptAccessToken;
            }
        }
        return this;
    }

    @Override // com.aliyun.alink.linksdk.tmp.connect.c
    public void a(com.aliyun.alink.linksdk.tmp.connect.d dVar, e eVar) {
        CommonResponsePayload commonResponsePayload;
        if (eVar != null && eVar.b() && (commonResponsePayload = (CommonResponsePayload) GsonUtils.fromJson(eVar.e(), new TypeToken<CommonResponsePayload>() { // from class: com.aliyun.alink.linksdk.tmp.device.a.e.b.1
        }.getType())) != null && commonResponsePayload.payloadSuccess()) {
            a(dVar, eVar);
        } else {
            a(dVar, new ErrorInfo(300, "response error"));
        }
    }

    @Override // com.aliyun.alink.linksdk.tmp.connect.c
    public void a(com.aliyun.alink.linksdk.tmp.connect.d dVar, ErrorInfo errorInfo) {
        b(dVar, errorInfo);
    }

    @Override // com.aliyun.alink.linksdk.tmp.device.a.d, com.aliyun.alink.linksdk.tmp.device.a.a
    public boolean a() {
        super.a();
        StringBuilder sb2 = new StringBuilder("dealGroupAUthInfo groupId:");
        sb2.append(this.f15625o);
        sb2.append(" groupAuthType:");
        sb2.append(this.f15627q);
        sb2.append(" mOp:");
        sb2.append(this.f15626p);
        sb2.append(" mParam1:");
        sb2.append(this.f15628r);
        sb2.append(" mParam2");
        androidx.media3.common.d.C(sb2, this.f15629s, f15624n);
        this.f15589i.a(f.a(this.j.getProductKey(), this.j.getDeviceName()).a(this.j.getAddr()).a(this.j.getPort()).g(this.f15625o).e(this.f15626p).f(this.f15627q).h(this.f15628r).i(this.f15629s).a(true).c(), this);
        return true;
    }
}

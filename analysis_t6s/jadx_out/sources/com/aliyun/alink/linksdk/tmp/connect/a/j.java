package com.aliyun.alink.linksdk.tmp.connect.a;

import android.text.TextUtils;
import com.aliyun.alink.linksdk.cmp.api.CommonRequest;
import com.aliyun.alink.linksdk.tmp.connect.CommonRequestBuilder;
import com.aliyun.alink.linksdk.tmp.utils.GsonUtils;
import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.aliyun.alink.linksdk.tools.ALog;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class j<Builder, Payload> extends CommonRequestBuilder<Builder, Payload> {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final String f15434m = "[Tmp]TmpRequestBuilder";

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    protected Boolean f15435o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    protected String f15436p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    protected String f15437q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    protected String f15438r;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    protected int f15441u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    protected String f15442v;
    protected String w;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    protected boolean f15440t = false;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    protected String f15439s = TmpConstant.URI_SYS_PATH_PRE;

    public void b(boolean z10) {
        this.f15440t = z10;
    }

    public Builder c(boolean z10) {
        this.f15435o = Boolean.valueOf(z10);
        return this.k;
    }

    public boolean e() {
        return this.f15440t;
    }

    public String f() {
        return this.f15436p;
    }

    public String g() {
        return this.f15437q;
    }

    public String h() {
        return this.f15438r;
    }

    public String i() {
        return this.f15442v;
    }

    public Builder j(String str) {
        this.f15439s = str;
        return this.k;
    }

    public Builder k(String str) {
        this.f15436p = str;
        return this.k;
    }

    public Builder l(String str) {
        this.f15437q = str;
        return this.k;
    }

    public Builder m(String str) {
        this.f15438r = str;
        return this.k;
    }

    public Builder n(String str) {
        this.f15442v = str;
        return this.k;
    }

    public Builder o(String str) {
        this.w = str;
        return this.k;
    }

    public Builder b(int i3) {
        this.f15441u = i3;
        return this.k;
    }

    @Override // com.aliyun.alink.linksdk.tmp.connect.CommonRequestBuilder
    public com.aliyun.alink.linksdk.tmp.connect.d c() {
        CommonRequest commonRequest = new CommonRequest();
        commonRequest.ip = this.f15416e;
        commonRequest.port = this.f15417f;
        commonRequest.topic = CommonRequestBuilder.a(f(), g(), h(), this.f15439s);
        commonRequest.mothod = b().toCRMethod();
        commonRequest.payload = TextUtils.isEmpty(this.f15418g) ? GsonUtils.toJson(this.f15421l) : this.f15418g;
        commonRequest.context = this.c;
        commonRequest.type = Integer.valueOf(this.f15441u);
        commonRequest.isSecurity = this.f15419h;
        commonRequest.iotId = this.f15442v;
        commonRequest.tgMeshType = this.w;
        com.aliyun.alink.linksdk.tmp.connect.b.a.i iVar = new com.aliyun.alink.linksdk.tmp.connect.b.a.i(commonRequest);
        iVar.a(f());
        iVar.b(g());
        iVar.a(this.c);
        iVar.a(this.f15419h);
        ALog.d(f15434m, "createRequest payload: " + commonRequest.payload);
        return iVar;
    }

    public String j() {
        return this.w;
    }
}

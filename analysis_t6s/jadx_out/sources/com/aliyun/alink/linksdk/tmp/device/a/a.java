package com.aliyun.alink.linksdk.tmp.device.a;

import com.aliyun.alink.linksdk.tmp.utils.ErrorInfo;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class a<Request, Response> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected static final String f15530a = "[Tmp]AsyncTask";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected c<Request, Response> f15531b;

    public abstract void a(Request request, ErrorInfo errorInfo);

    public abstract void a(Request request, Response response, ErrorInfo errorInfo);

    public abstract boolean a();

    public boolean a(a aVar, Request request, Response response) {
        return true;
    }

    public void b(Request request, ErrorInfo errorInfo) {
        c<Request, Response> cVar = this.f15531b;
        if (cVar != null) {
            cVar.a((a) this, (Object) request, errorInfo);
        }
    }

    public void a(c cVar) {
        this.f15531b = cVar;
    }

    public void a(Request request, Response response) {
        c<Request, Response> cVar = this.f15531b;
        if (cVar != null) {
            cVar.a(this, request, response);
        }
    }
}

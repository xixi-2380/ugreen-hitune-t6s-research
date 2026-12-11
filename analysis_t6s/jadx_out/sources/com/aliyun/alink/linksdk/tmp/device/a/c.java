package com.aliyun.alink.linksdk.tmp.device.a;

import android.os.AsyncTask;
import com.aliyun.alink.linksdk.tmp.utils.ErrorInfo;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class c<Request, Response> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected static final String f15568a = "[Tmp]AsyncTaskFlow";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected static Executor f15569d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected List<a> f15570b = new LinkedList();
    protected a<Request, Response> c;

    public c() {
        if (f15569d == null) {
            f15569d = AsyncTask.THREAD_POOL_EXECUTOR;
        }
    }

    public void a(a aVar, Request request, Response response) {
        b(aVar, request, response);
    }

    public void b(a aVar, Request request, Response response) {
        a<Request, Response> aVarA = a(aVar);
        if (aVarA == null) {
            a(request, response, new ErrorInfo(300, "task flow error"));
            return;
        }
        a<Request, Response> aVar2 = this.c;
        if (aVarA == aVar2) {
            return;
        }
        this.c = aVarA;
        aVarA.a(aVar2, request, response);
        f15569d.execute(new Runnable() { // from class: com.aliyun.alink.linksdk.tmp.device.a.c.2
            @Override // java.lang.Runnable
            public void run() {
                c.this.c.a();
            }
        });
    }

    public void a(a aVar, Request request, ErrorInfo errorInfo) {
        a<Request, Response> aVar2 = this.c;
        if (aVar2 == null || aVar2 != aVar) {
            return;
        }
        aVar2.a((Object) request, errorInfo);
    }

    public boolean a() {
        if (this.f15570b.isEmpty()) {
            return false;
        }
        a<Request, Response> aVar = this.f15570b.get(0);
        this.c = aVar;
        aVar.a((a) null, (Object) null, (Object) null);
        try {
            f15569d.execute(new Runnable() { // from class: com.aliyun.alink.linksdk.tmp.device.a.c.1
                @Override // java.lang.Runnable
                public void run() {
                    c.this.c.a();
                }
            });
            return true;
        } catch (Exception e10) {
            androidx.media3.common.d.w(e10, new StringBuilder("action error:"), f15568a);
            return true;
        }
    }

    public c b(a aVar) {
        aVar.a(this);
        this.f15570b.add(aVar);
        return this;
    }

    public void a(Request request, Response response, ErrorInfo errorInfo) {
        a<Request, Response> aVar = this.c;
        if (aVar != null) {
            aVar.a(request, response, errorInfo);
        }
    }

    public a a(a aVar) {
        a<Request, Response> aVar2 = this.c;
        if (aVar != aVar2) {
            return aVar2;
        }
        int iIndexOf = this.f15570b.indexOf(aVar2) + 1;
        if (iIndexOf >= this.f15570b.size()) {
            return null;
        }
        return this.f15570b.get(iIndexOf);
    }
}

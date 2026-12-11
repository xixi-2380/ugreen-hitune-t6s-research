package com.aliyun.alink.linksdk.tmp.device.a;

import com.aliyun.alink.linksdk.tmp.listener.IDevListener;
import com.aliyun.alink.linksdk.tmp.utils.ErrorInfo;
import com.aliyun.alink.linksdk.tools.ALog;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class e<Task> extends a<com.aliyun.alink.linksdk.tmp.connect.d, com.aliyun.alink.linksdk.tmp.connect.e> {
    protected WeakReference<com.aliyun.alink.linksdk.tmp.device.b> c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected IDevListener f15619d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected Task f15620e = this;

    /* JADX WARN: Multi-variable type inference failed */
    public e(com.aliyun.alink.linksdk.tmp.device.b bVar, IDevListener iDevListener) {
        this.c = new WeakReference<>(bVar);
        this.f15619d = iDevListener;
    }

    @Override // com.aliyun.alink.linksdk.tmp.device.a.a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public void a(com.aliyun.alink.linksdk.tmp.connect.d dVar, ErrorInfo errorInfo) {
        c(dVar, errorInfo);
    }

    public void c(com.aliyun.alink.linksdk.tmp.connect.d dVar, ErrorInfo errorInfo) {
        IDevListener iDevListener = this.f15619d;
        if (iDevListener == null) {
            ALog.w("[Tmp]AsyncTask", "onFlowError empty error");
        } else {
            this.f15619d = null;
            iDevListener.onFail(null, errorInfo);
        }
    }

    public void b(com.aliyun.alink.linksdk.tmp.connect.d dVar, com.aliyun.alink.linksdk.tmp.connect.e eVar, ErrorInfo errorInfo) {
        IDevListener iDevListener = this.f15619d;
        if (iDevListener == null) {
            ALog.e("[Tmp]AsyncTask", "onFlowComplete handler empty error");
        } else {
            this.f15619d = null;
            iDevListener.onSuccess(null, null);
        }
    }

    @Override // com.aliyun.alink.linksdk.tmp.device.a.a
    public void a(com.aliyun.alink.linksdk.tmp.connect.d dVar, com.aliyun.alink.linksdk.tmp.connect.e eVar, ErrorInfo errorInfo) {
        b(dVar, eVar, errorInfo);
    }
}

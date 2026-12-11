package com.aliyun.alink.linksdk.tmp.device.a;

import com.aliyun.alink.linksdk.tmp.api.DeviceBasicData;
import com.aliyun.alink.linksdk.tmp.config.DeviceConfig;
import com.aliyun.alink.linksdk.tmp.devicemodel.DeviceModel;
import com.aliyun.alink.linksdk.tmp.listener.IDevListener;
import com.aliyun.alink.linksdk.tmp.listener.IDevRawDataListener;
import com.aliyun.alink.linksdk.tmp.utils.ErrorInfo;
import com.aliyun.alink.linksdk.tmp.utils.LogCat;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class d<Task> extends a<com.aliyun.alink.linksdk.tmp.connect.d, com.aliyun.alink.linksdk.tmp.connect.e> {
    protected static final String c = "[Tmp]DeviceAsyncTask";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected Object f15585e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected IDevListener f15586f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected IDevRawDataListener f15587g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected com.aliyun.alink.linksdk.tmp.device.a f15588h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected com.aliyun.alink.linksdk.tmp.connect.b f15589i;
    protected DeviceBasicData j;
    protected DeviceModel k;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    protected DeviceConfig f15591m;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected Task f15584d = this;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    protected boolean f15590l = true;

    /* JADX WARN: Multi-variable type inference failed */
    public d(com.aliyun.alink.linksdk.tmp.device.a aVar, IDevListener iDevListener) {
        this.f15588h = aVar;
        this.f15586f = iDevListener;
        if (aVar != null) {
            this.f15589i = aVar.a();
        }
    }

    @Override // com.aliyun.alink.linksdk.tmp.device.a.a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public void a(com.aliyun.alink.linksdk.tmp.connect.d dVar, com.aliyun.alink.linksdk.tmp.connect.e eVar, ErrorInfo errorInfo) {
        a(dVar, eVar, errorInfo);
    }

    @Override // com.aliyun.alink.linksdk.tmp.device.a.a
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public void a(com.aliyun.alink.linksdk.tmp.connect.d dVar, ErrorInfo errorInfo) {
        b(dVar, errorInfo);
    }

    public void b(com.aliyun.alink.linksdk.tmp.connect.d dVar, ErrorInfo errorInfo) {
        IDevListener iDevListener = this.f15586f;
        if (iDevListener == null) {
            LogCat.w(c, "onFlowError empty error");
        } else {
            this.f15586f = null;
            iDevListener.onFail(this.f15585e, errorInfo);
        }
    }

    @Override // com.aliyun.alink.linksdk.tmp.device.a.a
    public boolean a() {
        com.aliyun.alink.linksdk.tmp.device.a aVar = this.f15588h;
        if (aVar == null) {
            return true;
        }
        this.f15589i = aVar.a();
        return true;
    }

    @Override // com.aliyun.alink.linksdk.tmp.device.a.a
    public boolean a(a aVar, com.aliyun.alink.linksdk.tmp.connect.d dVar, com.aliyun.alink.linksdk.tmp.connect.e eVar) {
        com.aliyun.alink.linksdk.tmp.device.a aVar2 = this.f15588h;
        if (aVar2 != null && this.f15589i == null) {
            this.f15589i = aVar2.a();
        }
        return super.a(aVar, dVar, eVar);
    }

    public Task a(DeviceConfig deviceConfig) {
        this.f15591m = deviceConfig;
        return this.f15584d;
    }

    public Task a(IDevRawDataListener iDevRawDataListener) {
        this.f15587g = iDevRawDataListener;
        return this.f15584d;
    }

    public Task a(boolean z10) {
        this.f15590l = z10;
        return this.f15584d;
    }

    public Task a(DeviceBasicData deviceBasicData) {
        this.j = deviceBasicData;
        return this.f15584d;
    }

    public Task a(com.aliyun.alink.linksdk.tmp.connect.b bVar) {
        this.f15589i = bVar;
        return this.f15584d;
    }

    public Task a(com.aliyun.alink.linksdk.tmp.device.a aVar) {
        this.f15588h = aVar;
        return this.f15584d;
    }

    public Task a(Object obj) {
        this.f15585e = obj;
        return this.f15584d;
    }

    public Task a(IDevListener iDevListener) {
        this.f15586f = iDevListener;
        return this.f15584d;
    }

    public Task a(DeviceModel deviceModel) {
        this.k = deviceModel;
        return this.f15584d;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    public void a(com.aliyun.alink.linksdk.tmp.connect.d dVar, com.aliyun.alink.linksdk.tmp.connect.e eVar, ErrorInfo errorInfo) {
        IDevListener iDevListener = this.f15586f;
        if (iDevListener == null) {
            LogCat.e(c, "onFlowComplete handler empty error");
        } else {
            this.f15586f = null;
            iDevListener.onSuccess(this.f15585e, null);
        }
    }
}

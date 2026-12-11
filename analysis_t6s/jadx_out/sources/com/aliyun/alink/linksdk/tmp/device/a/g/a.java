package com.aliyun.alink.linksdk.tmp.device.a.g;

import com.aliyun.alink.linksdk.tmp.api.DeviceBasicData;
import com.aliyun.alink.linksdk.tmp.connect.a.k;
import com.aliyun.alink.linksdk.tmp.connect.c;
import com.aliyun.alink.linksdk.tmp.connect.e;
import com.aliyun.alink.linksdk.tmp.device.a.d;
import com.aliyun.alink.linksdk.tmp.listener.IDevRawDataListener;
import com.aliyun.alink.linksdk.tmp.utils.ErrorInfo;
import com.aliyun.alink.linksdk.tmp.utils.LogCat;
import com.aliyun.alink.linksdk.tools.ALog;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class a extends d<com.aliyun.alink.linksdk.tmp.device.a.h.a> implements c {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final String f15647n = "[Tmp]SendRawDataTask";

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private byte[] f15648o;

    public a(com.aliyun.alink.linksdk.tmp.device.a aVar, DeviceBasicData deviceBasicData, IDevRawDataListener iDevRawDataListener) {
        super(aVar, null);
        a(iDevRawDataListener);
        a(deviceBasicData);
    }

    @Override // com.aliyun.alink.linksdk.tmp.device.a.d, com.aliyun.alink.linksdk.tmp.device.a.a
    /* JADX INFO: renamed from: b */
    public void a(com.aliyun.alink.linksdk.tmp.connect.d dVar, e eVar, ErrorInfo errorInfo) {
        IDevRawDataListener iDevRawDataListener = this.f15587g;
        if (iDevRawDataListener == null) {
            LogCat.e(f15647n, "onFlowComplete handler empty error");
        } else {
            this.f15587g = null;
            iDevRawDataListener.onSuccess(this.f15585e, eVar.f());
        }
    }

    public a a(byte[] bArr) {
        this.f15648o = bArr;
        return this;
    }

    @Override // com.aliyun.alink.linksdk.tmp.connect.c
    public void a(com.aliyun.alink.linksdk.tmp.connect.d dVar, e eVar) {
        if (eVar != null && eVar.b()) {
            a(dVar, eVar);
        } else {
            a(dVar, (ErrorInfo) null);
        }
    }

    @Override // com.aliyun.alink.linksdk.tmp.connect.c
    public void a(com.aliyun.alink.linksdk.tmp.connect.d dVar, ErrorInfo errorInfo) {
        b(dVar, errorInfo);
    }

    @Override // com.aliyun.alink.linksdk.tmp.device.a.d, com.aliyun.alink.linksdk.tmp.device.a.a
    public boolean a() {
        super.a();
        DeviceBasicData deviceBasicData = this.j;
        if (deviceBasicData != null && this.f15589i != null) {
            boolean zA = this.f15589i.a(k.a(deviceBasicData.getProductKey(), this.j.getDeviceName()).a(this.f15648o).c(), this);
            ALog.d(f15647n, "action bRet:" + zA);
            return zA;
        }
        ALog.e(f15647n, "mDeviceBasicData or mDeviceModel or mConnect null");
        b((Object) null, new ErrorInfo(300, "param is invalid"));
        return false;
    }
}

package com.aliyun.alink.linksdk.tmp.device.a.d;

import com.aliyun.alink.linksdk.tmp.api.DeviceBasicData;
import com.aliyun.alink.linksdk.tmp.config.DefaultServerConfig;
import com.aliyun.alink.linksdk.tmp.config.DeviceConfig;
import com.aliyun.alink.linksdk.tmp.connect.b.a.m;
import com.aliyun.alink.linksdk.tmp.connect.b.a.n;
import com.aliyun.alink.linksdk.tmp.listener.IDevListener;
import com.aliyun.alink.linksdk.tmp.utils.CloudUtils;
import com.aliyun.alink.linksdk.tools.ALog;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class j extends com.aliyun.alink.linksdk.tmp.device.a.d<j> {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    protected static final String f15616n = "[Tmp]UpdateSvrInfoTask";

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    protected m f15617o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    protected n f15618p;

    public j(DeviceBasicData deviceBasicData, DeviceConfig deviceConfig, IDevListener iDevListener, m mVar, n nVar) {
        super(null, iDevListener);
        a(deviceBasicData);
        a(deviceConfig);
        this.f15617o = mVar;
        this.f15618p = nVar;
    }

    @Override // com.aliyun.alink.linksdk.tmp.device.a.d, com.aliyun.alink.linksdk.tmp.device.a.a
    public boolean a() {
        DeviceConfig deviceConfig = this.f15591m;
        if (deviceConfig != null && (deviceConfig instanceof DefaultServerConfig)) {
            ALog.d(f15616n, "action mConfig DefaultServerConfig true");
            b();
            c();
        }
        a((Object) null, (Object) null);
        return true;
    }

    public void b() {
        ALog.d(f15616n, "updatePrefx start");
        CloudUtils.subPrefixUpdateRrpc(this.j.getProductKey(), this.j.getDeviceName(), this.f15618p);
    }

    public void c() {
        ALog.d(f15616n, "updateBlackList start");
        CloudUtils.subBlacklistUpdateRrpc(this.j.getProductKey(), this.j.getDeviceName(), this.f15617o);
    }
}

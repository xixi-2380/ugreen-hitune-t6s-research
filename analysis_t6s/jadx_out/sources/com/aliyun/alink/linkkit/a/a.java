package com.aliyun.alink.linkkit.a;

import com.aliyun.alink.dm.api.DeviceManager;
import com.aliyun.alink.linksdk.cmp.core.listener.IConnectNotifyListener;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: com.aliyun.alink.linkkit.a.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class C0059a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final a f15143a = new a();
    }

    public static a a() {
        return C0059a.f15143a;
    }

    public void b(IConnectNotifyListener iConnectNotifyListener) {
        DeviceManager.getInstance().unRegisterOnPushListener(iConnectNotifyListener);
    }

    private a() {
    }

    public void a(IConnectNotifyListener iConnectNotifyListener) {
        DeviceManager.getInstance().registerOnPushListener(iConnectNotifyListener);
    }
}

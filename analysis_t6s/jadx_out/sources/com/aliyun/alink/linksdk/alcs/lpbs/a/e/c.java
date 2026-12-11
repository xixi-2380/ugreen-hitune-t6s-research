package com.aliyun.alink.linksdk.alcs.lpbs.a.e;

import com.aliyun.alink.linksdk.alcs.lpbs.api.AlcsPalSdk;
import com.aliyun.alink.linksdk.alcs.lpbs.api.PluginMgr;
import com.aliyun.alink.linksdk.alcs.lpbs.data.PalDiscoveryDeviceInfo;
import com.aliyun.alink.linksdk.alcs.lpbs.listener.PalDiscoveryListener;
import com.aliyun.alink.linksdk.tools.ALog;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class c implements PalDiscoveryListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f15175a = "[AlcsLPBS]DiscoveryForceStopListener";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private PalDiscoveryListener f15176b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f15177d;
    private AtomicInteger c = new AtomicInteger(PluginMgr.getInstance().getPluginCount());

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private a f15178e = new a();

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            c.this.a();
        }
    }

    public c(int i3, PalDiscoveryListener palDiscoveryListener) {
        this.f15176b = palDiscoveryListener;
        this.f15177d = i3;
        if (AlcsPalSdk.getHandler() != null) {
            AlcsPalSdk.getHandler().postDelayed(this.f15178e, this.f15177d + 1000);
        }
        ALog.d(f15175a, "DiscoveryForceStopListener mFinishedPluginCount:" + this.c.get());
    }

    public void a() {
        this.f15178e = null;
        this.c.set(0);
        PalDiscoveryListener palDiscoveryListener = this.f15176b;
        if (palDiscoveryListener != null) {
            palDiscoveryListener.onDiscoveryFinish();
        }
    }

    @Override // com.aliyun.alink.linksdk.alcs.lpbs.listener.PalDiscoveryListener
    public void onDiscoveryDevice(PalDiscoveryDeviceInfo palDiscoveryDeviceInfo) {
        PalDiscoveryListener palDiscoveryListener = this.f15176b;
        if (palDiscoveryListener != null) {
            palDiscoveryListener.onDiscoveryDevice(palDiscoveryDeviceInfo);
        }
    }

    @Override // com.aliyun.alink.linksdk.alcs.lpbs.listener.PalDiscoveryListener
    public void onDiscoveryFinish() {
        int iDecrementAndGet = this.c.decrementAndGet();
        ALog.d(f15175a, "onDiscoveryFinish count:" + iDecrementAndGet);
        if (iDecrementAndGet == 0) {
            if (this.f15178e != null) {
                AlcsPalSdk.getHandler().removeCallbacks(this.f15178e);
            }
            this.f15178e = null;
            PalDiscoveryListener palDiscoveryListener = this.f15176b;
            if (palDiscoveryListener != null) {
                palDiscoveryListener.onDiscoveryFinish();
            }
        }
    }
}

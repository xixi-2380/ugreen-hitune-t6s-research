package com.baidu.vi;

import android.annotation.SuppressLint;
import android.location.GpsStatus;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Handler;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class VGps {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static int f19182e = 3;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @SuppressLint({"HandlerLeak"})
    private static Handler f19183h = new h();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private GpsStatus.Listener f19184a = new f(this);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private LocationListener f19185b = new g(this);
    private LocationManager c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private GpsStatus f19186d = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f19187f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f19188g = 0;

    public int getGpsSatellitesNum() {
        return this.f19187f;
    }

    public boolean init() {
        f19183h.removeMessages(2);
        Handler handler = f19183h;
        handler.sendMessage(handler.obtainMessage(2, this));
        return true;
    }

    public boolean unInit() {
        f19183h.removeMessages(1);
        f19183h.removeMessages(3);
        Handler handler = f19183h;
        handler.sendMessage(handler.obtainMessage(3, this));
        return true;
    }

    public native void updateGps(double d10, double d11, float f10, float f11, float f12, int i3);

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void b() {
        if (!f19183h.hasMessages(1)) {
            f19183h.sendMessageDelayed(f19183h.obtainMessage(1, this), 3000L);
        }
    }
}

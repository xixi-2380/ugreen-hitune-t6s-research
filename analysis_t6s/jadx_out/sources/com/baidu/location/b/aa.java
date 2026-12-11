package com.baidu.location.b;

import android.annotation.TargetApi;
import android.location.GnssNavigationMessage;
import android.location.Location;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;

/* JADX INFO: loaded from: classes.dex */
public class aa {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Object f16156a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static aa f16157b;
    private HandlerThread c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Handler f16158d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f16159e = false;

    public void b() {
        if (this.f16159e) {
            try {
                Handler handler = this.f16158d;
                if (handler != null) {
                    handler.obtainMessage(3).sendToTarget();
                }
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        }
    }

    public void c() {
        if (this.f16159e) {
            try {
                Handler handler = this.f16158d;
                if (handler != null) {
                    handler.obtainMessage(2).sendToTarget();
                }
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        }
    }

    public void d() {
        if (this.f16159e) {
            try {
                Handler handler = this.f16158d;
                if (handler != null) {
                    handler.obtainMessage(7).sendToTarget();
                }
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        }
    }

    public void e() {
        if (this.f16159e) {
            return;
        }
        this.f16159e = true;
        if (this.c == null) {
            HandlerThread handlerThread = new HandlerThread("LocUploadThreadManager");
            this.c = handlerThread;
            handlerThread.start();
            if (this.c != null) {
                this.f16158d = new ab(this, this.c.getLooper());
            }
        }
        try {
            Handler handler = this.f16158d;
            if (handler != null) {
                handler.obtainMessage(5).sendToTarget();
            }
        } catch (Exception e10) {
            e10.printStackTrace();
        }
        try {
            Handler handler2 = this.f16158d;
            if (handler2 != null) {
                handler2.sendEmptyMessageDelayed(4, com.baidu.location.e.o.f16879Q);
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    public void f() {
        if (this.f16159e) {
            h.a().b();
            try {
                Handler handler = this.f16158d;
                if (handler != null) {
                    handler.removeCallbacksAndMessages(null);
                }
            } catch (Exception e10) {
                e10.printStackTrace();
            }
            this.f16158d = null;
            try {
                HandlerThread handlerThread = this.c;
                if (handlerThread != null) {
                    handlerThread.quit();
                    this.c.interrupt();
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
            this.c = null;
            this.f16159e = false;
        }
    }

    public static aa a() {
        aa aaVar;
        synchronized (f16156a) {
            try {
                if (f16157b == null) {
                    f16157b = new aa();
                }
                aaVar = f16157b;
            } catch (Throwable th) {
                throw th;
            }
        }
        return aaVar;
    }

    @TargetApi(24)
    public void a(GnssNavigationMessage gnssNavigationMessage, long j) {
        if (!this.f16159e || gnssNavigationMessage == null) {
            return;
        }
        try {
            Handler handler = this.f16158d;
            if (handler != null) {
                Message messageObtainMessage = handler.obtainMessage(11);
                Bundle bundle = new Bundle();
                bundle.putParcelable("gnss_navigation_message", gnssNavigationMessage);
                bundle.putLong("gps_time", j);
                messageObtainMessage.setData(bundle);
                messageObtainMessage.sendToTarget();
            }
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    public void a(Location location, int i3) {
        if (!this.f16159e || location == null) {
            return;
        }
        try {
            Handler handler = this.f16158d;
            if (handler != null) {
                Message messageObtainMessage = handler.obtainMessage(1);
                Bundle bundle = new Bundle();
                bundle.putParcelable("loc", new Location(location));
                bundle.putInt("satnum", i3);
                messageObtainMessage.setData(bundle);
                messageObtainMessage.sendToTarget();
            }
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }
}

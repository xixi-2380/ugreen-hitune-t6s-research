package com.baidu.location.d;

import android.location.Location;
import android.os.Build;
import com.baidu.location.b.r;
import com.baidu.location.e.o;
import java.util.Locale;
import java.util.Timer;
import java.util.TimerTask;

/* JADX INFO: loaded from: classes.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public b f16615a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Location f16616b = null;
    public Location c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f16617d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f16618e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Timer f16619f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private TimerTask f16620g = null;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static e f16621a = new e();
    }

    public class b implements r.c {
        private b() {
        }

        @Override // com.baidu.location.b.r.c
        public void a(Location location) {
            if (location == null) {
                return;
            }
            e eVar = e.this;
            eVar.f16616b = location;
            eVar.f16618e = System.currentTimeMillis();
        }

        public /* synthetic */ b(e eVar, f fVar) {
            this();
        }
    }

    public static e a() {
        return a.f16621a;
    }

    private synchronized void e() {
        try {
            TimerTask timerTask = this.f16620g;
            if (timerTask != null) {
                timerTask.cancel();
                this.f16620g = null;
            }
            Timer timer = this.f16619f;
            if (timer != null) {
                timer.cancel();
                this.f16619f.purge();
                this.f16619f = null;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public String b(Location location) {
        if (location != null) {
            return String.format(Locale.CHINA, "&ll=%.5f|%.5f&s=%.1f&d=%.1f&ll_n=%d&ll_t=%d&ll_r=%d", Double.valueOf(location.getLongitude()), Double.valueOf(location.getLatitude()), Float.valueOf((float) (((double) location.getSpeed()) * 3.6d)), Float.valueOf(location.getBearing()), 0, Long.valueOf(location.getTime() / 1000), Integer.valueOf((int) (location.hasAccuracy() ? location.getAccuracy() : -1.0f)));
        }
        return null;
    }

    public synchronized void c() {
        try {
            if (this.f16615a != null) {
                r.a().b(this.f16615a);
                this.f16615a = null;
            }
            e();
        } catch (Throwable th) {
            throw th;
        }
    }

    public Location d() {
        return System.currentTimeMillis() - this.f16617d < 30000 ? this.c : System.currentTimeMillis() - this.f16618e < 30000 ? this.f16616b : null;
    }

    public void a(Location location) {
        this.c = location;
        this.f16617d = System.currentTimeMillis();
    }

    public void b() {
        if (Build.VERSION.SDK_INT >= 31 && o.aE != 0) {
            if (!o.l()) {
                c();
                return;
            }
            e();
            if (this.f16619f == null && this.f16620g == null) {
                this.f16619f = new Timer();
                f fVar = new f(this);
                this.f16620g = fVar;
                this.f16619f.schedule(fVar, 60000L);
            }
            if (this.f16615a == null) {
                this.f16615a = new b(this, null);
                r.a().a(this.f16615a);
            }
        }
    }

    public boolean a(Location location, Location location2) {
        if (location2 == null) {
            return false;
        }
        if (location == null) {
            return true;
        }
        try {
            float[] fArr = new float[2];
            Location.distanceBetween(location.getLatitude(), location.getLongitude(), location2.getLatitude(), location2.getLongitude(), fArr);
            return fArr[0] >= 100.0f;
        } catch (Exception unused) {
        }
    }
}

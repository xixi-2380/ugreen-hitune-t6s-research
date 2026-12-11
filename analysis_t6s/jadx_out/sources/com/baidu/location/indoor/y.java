package com.baidu.location.indoor;

import android.location.Location;
import android.os.Handler;
import com.baidu.location.BDLocation;

/* JADX INFO: loaded from: classes.dex */
public class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private a f17214a;
    private BDLocation c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f17215b = 450;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private b f17216d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private b f17217e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private b f17218f = new b();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private b f17219g = new b();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private b f17220h = new b();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private b f17221i = new b();
    private BDLocation j = null;
    private long k = -1;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f17222l = false;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private Handler f17223m = new Handler();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private Runnable f17224n = new z(this);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private Runnable f17225o = new aa(this);

    public interface a {
        void a(BDLocation bDLocation);
    }

    public class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public double f17226a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public double f17227b;

        public b() {
            this.f17226a = 0.0d;
            this.f17227b = 0.0d;
        }

        public b a(double d10) {
            return y.this.new b(this.f17226a * d10, this.f17227b * d10);
        }

        public b b(b bVar) {
            return y.this.new b(this.f17226a + bVar.f17226a, this.f17227b + bVar.f17227b);
        }

        public b(double d10, double d11) {
            this.f17226a = d10;
            this.f17227b = d11;
        }

        public b a(b bVar) {
            return y.this.new b(this.f17226a - bVar.f17226a, this.f17227b - bVar.f17227b);
        }

        public boolean b(double d10) {
            double dAbs = Math.abs(this.f17226a);
            double dAbs2 = Math.abs(this.f17227b);
            return dAbs > 0.0d && dAbs < d10 && dAbs2 > 0.0d && dAbs2 < d10;
        }

        public b(b bVar) {
            this.f17226a = bVar.f17226a;
            this.f17227b = bVar.f17227b;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public b a(b bVar) {
        b bVar2 = this.f17216d;
        if (bVar2 == null || bVar == null) {
            return null;
        }
        b bVarA = bVar2.a(bVar);
        this.f17221i = this.f17221i.b(bVarA);
        b bVarA2 = this.f17220h.a(this.f17218f);
        this.f17218f = new b(this.f17220h);
        this.f17220h = new b(bVarA);
        b bVarA3 = bVarA.a(0.2d);
        b bVarA4 = this.f17221i.a(0.01d);
        return bVarA3.b(bVarA4).b(bVarA2.a(-0.02d));
    }

    public boolean c() {
        return this.f17222l;
    }

    public void b() {
        this.k = -1L;
        this.f17217e = null;
        this.f17216d = null;
        this.f17218f = new b();
        this.f17219g = new b();
        this.f17220h = new b();
        this.f17221i = new b();
    }

    public void a() {
        if (this.f17222l) {
            this.f17222l = false;
            this.f17223m.removeCallbacks(this.f17225o);
            b();
        }
    }

    public void a(long j) {
        this.f17215b = j;
    }

    public synchronized void a(BDLocation bDLocation) throws Throwable {
        try {
            try {
                double latitude = bDLocation.getLatitude();
                double longitude = bDLocation.getLongitude();
                this.c = bDLocation;
                this.f17216d = new b(latitude, longitude);
                if (this.f17217e == null) {
                    this.f17217e = new b(latitude, longitude);
                }
                BDLocation bDLocation2 = this.j;
                if (bDLocation2 == null) {
                    this.j = new BDLocation(bDLocation);
                } else {
                    double latitude2 = bDLocation2.getLatitude();
                    double longitude2 = this.j.getLongitude();
                    double latitude3 = bDLocation.getLatitude();
                    double longitude3 = bDLocation.getLongitude();
                    float[] fArr = new float[2];
                    Location.distanceBetween(latitude2, longitude2, latitude3, longitude3, fArr);
                    if (fArr[0] > 10.0f) {
                        this.j.setLatitude(latitude3);
                        this.j.setLongitude(longitude3);
                    } else {
                        this.j.setLatitude((latitude2 + latitude3) / 2.0d);
                        this.j.setLongitude((longitude2 + longitude3) / 2.0d);
                    }
                }
            } catch (Throwable th) {
                th = th;
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }
}

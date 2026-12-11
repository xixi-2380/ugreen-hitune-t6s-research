package com.baidu.platform.comapi.map.b;

import android.view.MotionEvent;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C0106a f18817a = new C0106a(new b(0.0d, 0.0d), new b(1.0d, 0.0d));

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final C0106a f18818b = new C0106a(new b(0.0d, 0.0d), new b(0.0d, 1.0d));
    public static final C0106a c = new C0106a(new b(0.0d, 1.0d), new b(0.0d, 0.0d));

    /* JADX INFO: renamed from: com.baidu.platform.comapi.map.b.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class C0106a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public b f18819a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public b f18820b;

        public C0106a(b bVar, b bVar2) {
            this.f18819a = bVar;
            this.f18820b = bVar2;
        }

        public b a() {
            b bVar = this.f18819a;
            double d10 = bVar.f18821a;
            b bVar2 = this.f18820b;
            return new b((d10 + bVar2.f18821a) / 2.0d, (bVar.f18822b + bVar2.f18822b) / 2.0d);
        }

        public double b() {
            b bVar = this.f18819a;
            double d10 = bVar.f18821a;
            b bVar2 = this.f18820b;
            double d11 = bVar2.f18821a;
            double d12 = (d10 - d11) * (d10 - d11);
            double d13 = bVar.f18822b;
            double d14 = bVar2.f18822b;
            return Math.sqrt(((d13 - d14) * (d13 - d14)) + d12);
        }

        public d c() {
            b bVar = this.f18820b;
            double d10 = bVar.f18821a;
            b bVar2 = this.f18819a;
            return new d(d10 - bVar2.f18821a, bVar.f18822b - bVar2.f18822b);
        }

        public String toString() {
            return getClass().getSimpleName() + "  a : " + this.f18819a.toString() + " b : " + this.f18820b.toString();
        }

        public static C0106a a(MotionEvent motionEvent) {
            return new C0106a(new b(motionEvent.getX(0), motionEvent.getY(0)), new b(motionEvent.getX(1), motionEvent.getY(1)));
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public double f18821a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public double f18822b;

        public b(double d10, double d11) {
            this.f18821a = d10;
            this.f18822b = d11;
        }

        public String toString() {
            return getClass().getSimpleName() + " x : " + this.f18821a + " y : " + this.f18822b;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final double f18823a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final double f18824b;
        public final d c;

        public c(C0106a c0106a, C0106a c0106a2) {
            this.c = new d(c0106a.a(), c0106a2.a());
            this.f18824b = c0106a2.b() / c0106a.b();
            this.f18823a = d.a(c0106a.c(), c0106a2.c());
        }

        public String toString() {
            return getClass().getSimpleName() + " rotate : " + this.f18823a + " scale : " + (this.f18824b * 100.0d) + " move : " + this.c.toString();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public double f18825a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public double f18826b;

        public d(double d10, double d11) {
            this.f18825a = d10;
            this.f18826b = d11;
        }

        public static double a(d dVar, d dVar2) {
            double dAtan2 = Math.atan2(dVar.f18826b, dVar.f18825a) - Math.atan2(dVar2.f18826b, dVar2.f18825a);
            if (dAtan2 > 3.141592653589793d) {
                dAtan2 -= 6.283185307179586d;
            } else if (dAtan2 < -3.141592653589793d) {
                dAtan2 += 6.283185307179586d;
            }
            return (dAtan2 * 180.0d) / 3.141592653589793d;
        }

        public String toString() {
            return getClass().getSimpleName() + " x : " + this.f18825a + " y : " + this.f18826b;
        }

        public d(b bVar, b bVar2) {
            this.f18825a = bVar2.f18821a - bVar.f18821a;
            this.f18826b = bVar2.f18822b - bVar.f18822b;
        }
    }
}

package com.quick.qt.analytics.pro;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class bj extends bq {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f24141a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f24142b = 1;
    public static final int c = 2;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f24143d = 3;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f24144e = 4;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f24145f = 5;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f24146g = 6;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f24147h = 7;
    private static final co j = new co("TApplicationException");
    private static final ce k = new ce("message", (byte) 11, 1);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final ce f24148l = new ce("type", (byte) 8, 2);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final long f24149m = 1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected int f24150i;

    public bj() {
        this.f24150i = 0;
    }

    public int a() {
        return this.f24150i;
    }

    public void b(cj cjVar) throws bq {
        cjVar.a(j);
        if (getMessage() != null) {
            cjVar.a(k);
            cjVar.a(getMessage());
            cjVar.c();
        }
        cjVar.a(f24148l);
        cjVar.a(this.f24150i);
        cjVar.c();
        cjVar.d();
        cjVar.b();
    }

    public static bj a(cj cjVar) throws bq {
        cjVar.j();
        String strZ = null;
        int iW = 0;
        while (true) {
            ce ceVarL = cjVar.l();
            byte b10 = ceVarL.f24216b;
            if (b10 == 0) {
                cjVar.k();
                return new bj(iW, strZ);
            }
            short s10 = ceVarL.c;
            if (s10 != 1) {
                if (s10 != 2) {
                    cm.a(cjVar, b10);
                } else if (b10 == 8) {
                    iW = cjVar.w();
                } else {
                    cm.a(cjVar, b10);
                }
            } else if (b10 == 11) {
                strZ = cjVar.z();
            } else {
                cm.a(cjVar, b10);
            }
            cjVar.m();
        }
    }

    public bj(int i3) {
        this.f24150i = i3;
    }

    public bj(int i3, String str) {
        super(str);
        this.f24150i = i3;
    }

    public bj(String str) {
        super(str);
        this.f24150i = 0;
    }
}

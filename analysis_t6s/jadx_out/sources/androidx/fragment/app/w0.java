package androidx.fragment.app;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class w0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0904a0 f13115a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ClassLoader f13116b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f13117d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f13118e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f13119f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f13120g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f13121h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f13122i;
    public String k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f13123l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public CharSequence f13124m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f13125n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public CharSequence f13126o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public ArrayList f13127p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public ArrayList f13128q;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public ArrayList f13130s;
    public final ArrayList c = new ArrayList();
    public boolean j = true;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f13129r = false;

    public w0(C0904a0 c0904a0, ClassLoader classLoader) {
        this.f13115a = c0904a0;
        this.f13116b = classLoader;
    }

    public final void b(v0 v0Var) {
        this.c.add(v0Var);
        v0Var.f13109d = this.f13117d;
        v0Var.f13110e = this.f13118e;
        v0Var.f13111f = this.f13119f;
        v0Var.f13112g = this.f13120g;
    }

    public final void c(String str) {
        if (!this.j) {
            throw new IllegalStateException("This FragmentTransaction is not allowed to be added to the back stack.");
        }
        this.f13122i = true;
        this.k = str;
    }

    public abstract void d(int i3, H h10, String str, int i10);

    public final void e(int i3, H h10, String str) {
        if (i3 == 0) {
            throw new IllegalArgumentException("Must use non-zero containerViewId");
        }
        d(i3, h10, str, 2);
    }

    public final void f(int i3, int i10) {
        this.f13117d = i3;
        this.f13118e = i10;
        this.f13119f = 0;
        this.f13120g = 0;
    }
}

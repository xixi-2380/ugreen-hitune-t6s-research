package p269w4;

import android.text.Layout;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f38119a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f38120b;
    public boolean c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f38121d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f38122e;
    public float k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public String f38127l;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Layout.Alignment f38130o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Layout.Alignment f38131p;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public b f38133r;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f38123f = -1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f38124g = -1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f38125h = -1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f38126i = -1;
    public int j = -1;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f38128m = -1;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f38129n = -1;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f38132q = -1;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public float f38134s = Float.MAX_VALUE;

    public final void a(g gVar) {
        int i3;
        Layout.Alignment alignment;
        Layout.Alignment alignment2;
        String str;
        if (gVar != null) {
            if (!this.c && gVar.c) {
                this.f38120b = gVar.f38120b;
                this.c = true;
            }
            if (this.f38125h == -1) {
                this.f38125h = gVar.f38125h;
            }
            if (this.f38126i == -1) {
                this.f38126i = gVar.f38126i;
            }
            if (this.f38119a == null && (str = gVar.f38119a) != null) {
                this.f38119a = str;
            }
            if (this.f38123f == -1) {
                this.f38123f = gVar.f38123f;
            }
            if (this.f38124g == -1) {
                this.f38124g = gVar.f38124g;
            }
            if (this.f38129n == -1) {
                this.f38129n = gVar.f38129n;
            }
            if (this.f38130o == null && (alignment2 = gVar.f38130o) != null) {
                this.f38130o = alignment2;
            }
            if (this.f38131p == null && (alignment = gVar.f38131p) != null) {
                this.f38131p = alignment;
            }
            if (this.f38132q == -1) {
                this.f38132q = gVar.f38132q;
            }
            if (this.j == -1) {
                this.j = gVar.j;
                this.k = gVar.k;
            }
            if (this.f38133r == null) {
                this.f38133r = gVar.f38133r;
            }
            if (this.f38134s == Float.MAX_VALUE) {
                this.f38134s = gVar.f38134s;
            }
            if (!this.f38122e && gVar.f38122e) {
                this.f38121d = gVar.f38121d;
                this.f38122e = true;
            }
            if (this.f38128m != -1 || (i3 = gVar.f38128m) == -1) {
                return;
            }
            this.f38128m = i3;
        }
    }
}

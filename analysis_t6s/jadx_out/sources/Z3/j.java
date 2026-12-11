package Z3;

import C4.w;
import R3.l;
import R3.v;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class j {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public v f6530b;
    public l c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public h f6531d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f6532e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f6533f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f6534g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f6535h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f6536i;
    public long k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f6537l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f6538m;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f f6529a = new f();
    public X1.b j = new X1.b(3, false);

    public void a(long j) {
        this.f6534g = j;
    }

    public abstract long b(w wVar);

    public abstract boolean c(w wVar, long j, X1.b bVar);

    public void d(boolean z10) {
        if (z10) {
            this.j = new X1.b(3, false);
            this.f6533f = 0L;
            this.f6535h = 0;
        } else {
            this.f6535h = 1;
        }
        this.f6532e = -1L;
        this.f6534g = 0L;
    }
}

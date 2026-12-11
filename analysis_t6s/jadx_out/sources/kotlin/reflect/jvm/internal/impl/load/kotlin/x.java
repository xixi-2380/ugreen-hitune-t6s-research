package kotlin.reflect.jvm.internal.impl.load.kotlin;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class x {
    public static final x k = new x(false, false, false, false, false, new x(false, false, false, false, false, null, false, null, null, 1023), false, null, null, 988);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f34367a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f34368b;
    public final boolean c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f34369d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f34370e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final x f34371f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f34372g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final x f34373h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final x f34374i;
    public final boolean j;

    public x(boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, x xVar, boolean z15, x xVar2, x xVar3, int i3) {
        z10 = (i3 & 1) != 0 ? true : z10;
        z11 = (i3 & 2) != 0 ? true : z11;
        z12 = (i3 & 4) != 0 ? false : z12;
        z13 = (i3 & 8) != 0 ? false : z13;
        z14 = (i3 & 16) != 0 ? false : z14;
        xVar = (i3 & 32) != 0 ? null : xVar;
        z15 = (i3 & 64) != 0 ? true : z15;
        xVar2 = (i3 & 128) != 0 ? xVar : xVar2;
        xVar3 = (i3 & 256) != 0 ? xVar : xVar3;
        boolean z16 = (i3 & 512) == 0;
        this.f34367a = z10;
        this.f34368b = z11;
        this.c = z12;
        this.f34369d = z13;
        this.f34370e = z14;
        this.f34371f = xVar;
        this.f34372g = z15;
        this.f34373h = xVar2;
        this.f34374i = xVar3;
        this.j = z16;
    }
}

package androidx.compose.animation.core;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InterfaceC0396y f8241a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public AbstractC0385m f8242b;
    public AbstractC0385m c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public AbstractC0385m f8243d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f8244e;

    public g0(InterfaceC0396y interfaceC0396y) {
        this.f8241a = interfaceC0396y;
        this.f8244e = interfaceC0396y.c();
    }

    public final AbstractC0385m a(long j, AbstractC0385m abstractC0385m, AbstractC0385m abstractC0385m2) {
        if (this.c == null) {
            this.c = abstractC0385m.c();
        }
        AbstractC0385m abstractC0385m3 = this.c;
        if (abstractC0385m3 == null) {
            kotlin.jvm.internal.h.n("velocityVector");
            throw null;
        }
        int iB = abstractC0385m3.b();
        for (int i3 = 0; i3 < iB; i3++) {
            AbstractC0385m abstractC0385m4 = this.c;
            if (abstractC0385m4 == null) {
                kotlin.jvm.internal.h.n("velocityVector");
                throw null;
            }
            abstractC0385m.getClass();
            abstractC0385m4.e(this.f8241a.a(abstractC0385m2.a(i3), j), i3);
        }
        AbstractC0385m abstractC0385m5 = this.c;
        if (abstractC0385m5 != null) {
            return abstractC0385m5;
        }
        kotlin.jvm.internal.h.n("velocityVector");
        throw null;
    }
}

package androidx.compose.ui.graphics;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class L extends C {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final F.e f11127e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final C0726i f11128f;

    public L(F.e eVar) {
        C0726i c0726i;
        this.f11127e = eVar;
        long j = eVar.f1564h;
        long j2 = eVar.f1561e;
        long j3 = eVar.f1562f;
        float fB = F.a.b(j);
        long j9 = eVar.f1563g;
        boolean z10 = false;
        boolean z11 = fB == F.a.b(j9) && F.a.b(j9) == F.a.b(j3) && F.a.b(j3) == F.a.b(j2);
        if (F.a.c(j) == F.a.c(j9) && F.a.c(j9) == F.a.c(j3) && F.a.c(j3) == F.a.c(j2)) {
            z10 = true;
        }
        if (z11 && z10) {
            c0726i = null;
        } else {
            C0726i c0726iG = C.g();
            c0726iG.b(eVar);
            c0726i = c0726iG;
        }
        this.f11128f = c0726i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof L) {
            return kotlin.jvm.internal.h.b(this.f11127e, ((L) obj).f11127e);
        }
        return false;
    }

    public final int hashCode() {
        return this.f11127e.hashCode();
    }
}

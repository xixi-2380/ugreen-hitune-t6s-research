package io.mimi.sdk.core.internal.processing.recommendation;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class c extends e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p078fc.b f31466a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p058e3.a f31467b;
    public final com.th3rdwave.safeareacontext.g c;

    public c(p078fc.b bVar, p058e3.a aVar, com.th3rdwave.safeareacontext.g gVar) {
        this.f31466a = bVar;
        this.f31467b = aVar;
        this.c = gVar;
    }

    public static c a(c cVar, p078fc.b bVar, p058e3.a aVar, com.th3rdwave.safeareacontext.g gVar, int i3) {
        if ((i3 & 1) != 0) {
            bVar = cVar.f31466a;
        }
        if ((i3 & 2) != 0) {
            aVar = cVar.f31467b;
        }
        if ((i3 & 4) != 0) {
            gVar = cVar.c;
        }
        cVar.getClass();
        return new c(bVar, aVar, gVar);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return kotlin.jvm.internal.h.b(this.f31466a, cVar.f31466a) && kotlin.jvm.internal.h.b(this.f31467b, cVar.f31467b) && kotlin.jvm.internal.h.b(this.c, cVar.c);
    }

    public final int hashCode() {
        p078fc.b bVar = this.f31466a;
        int iHashCode = (bVar == null ? 0 : bVar.hashCode()) * 31;
        p058e3.a aVar = this.f31467b;
        int iHashCode2 = (iHashCode + (aVar == null ? 0 : aVar.hashCode())) * 31;
        com.th3rdwave.safeareacontext.g gVar = this.c;
        return iHashCode2 + (gVar != null ? gVar.hashCode() : 0);
    }

    public final String toString() {
        return "Start(hasYearOfBirthStatus=" + this.f31466a + ", hasTestResultsStatus=" + this.f31467b + ", hasActiveGroupStatus=" + this.c + ')';
    }
}

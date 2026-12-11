package io.mimi.sdk.core;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f31335a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final g f31336b;
    public final f c;

    public c(g gVar, int i3) {
        boolean z10 = (i3 & 2) == 0;
        gVar = (i3 & 4) != 0 ? new g(null, 3) : gVar;
        f fVar = new f();
        this.f31335a = z10;
        this.f31336b = gVar;
        this.c = fVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f31335a == cVar.f31335a && kotlin.jvm.internal.h.b(this.f31336b, cVar.f31336b) && kotlin.jvm.internal.h.b(this.c, cVar.c);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5 */
    public final int hashCode() {
        boolean z10 = this.f31335a;
        ?? r3 = z10;
        if (z10) {
            r3 = 1;
        }
        int iHashCode = (this.f31336b.hashCode() + (r3 * 31)) * 31;
        this.c.getClass();
        return 1 + iHashCode;
    }

    public final String toString() {
        return "MimiConfiguration(allowRemoteDeviceAuthorization=false, allowAnonymousUserOnly=" + this.f31335a + ", mimiProfilePersonalizationConfiguration=" + this.f31336b + ", mimiProfileOnboardingConfiguration=" + this.c + ')';
    }
}

package io.mimi.sdk.profile.processing;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Exception f31901a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Exception f31902b;
    public final Exception c;

    public s(Exception exc, Exception exc2, Exception exc3) {
        this.f31901a = exc;
        this.f31902b = exc2;
        this.c = exc3;
    }

    public static s a(s sVar, Exception exc, Exception exc2, Exception exc3, int i3) {
        if ((i3 & 1) != 0) {
            exc = sVar.f31901a;
        }
        if ((i3 & 2) != 0) {
            exc2 = sVar.f31902b;
        }
        if ((i3 & 4) != 0) {
            exc3 = sVar.c;
        }
        return new s(exc, exc2, exc3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s)) {
            return false;
        }
        s sVar = (s) obj;
        return kotlin.jvm.internal.h.b(this.f31901a, sVar.f31901a) && kotlin.jvm.internal.h.b(this.f31902b, sVar.f31902b) && kotlin.jvm.internal.h.b(this.c, sVar.c);
    }

    public final int hashCode() {
        Exception exc = this.f31901a;
        int iHashCode = (exc == null ? 0 : exc.hashCode()) * 31;
        Exception exc2 = this.f31902b;
        int iHashCode2 = (iHashCode + (exc2 == null ? 0 : exc2.hashCode())) * 31;
        Exception exc3 = this.c;
        return iHashCode2 + (exc3 != null ? exc3.hashCode() : 0);
    }

    public final String toString() {
        return "ProcessingParameterErrors(isEnabledFailure=" + this.f31901a + ", intensityFailure=" + this.f31902b + ", presetFailure=" + this.c + ')';
    }
}

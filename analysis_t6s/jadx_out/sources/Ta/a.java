package Ta;

import Va.d;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a extends b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f4924a;

    public a(d dVar) {
        this.f4924a = dVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a) && h.b(this.f4924a, ((a) obj).f4924a);
    }

    public final int hashCode() {
        return this.f4924a.hashCode();
    }

    public final String toString() {
        return "Basic(soundPersonalization=" + this.f4924a + ')';
    }
}

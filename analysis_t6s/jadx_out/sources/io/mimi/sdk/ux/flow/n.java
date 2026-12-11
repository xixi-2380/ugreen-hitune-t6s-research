package io.mimi.sdk.ux.flow;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final q f32583a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f32584b;
    public final String c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f32585d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p051dc.a f32586e;

    public n(q qVar, String str, String str2, int i3) {
        str = (i3 & 2) != 0 ? "" : str;
        str2 = (i3 & 4) != 0 ? "" : str2;
        SimpleStepData$1 simpleStepData$1 = new p051dc.a() { // from class: io.mimi.sdk.ux.flow.SimpleStepData$1
            @Override // p051dc.a
            public final i invoke() {
                return i.f32578a;
            }
        };
        this.f32583a = qVar;
        this.f32584b = str;
        this.c = str2;
        this.f32585d = true;
        this.f32586e = simpleStepData$1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        return kotlin.jvm.internal.h.b(this.f32583a, nVar.f32583a) && kotlin.jvm.internal.h.b(this.f32584b, nVar.f32584b) && kotlin.jvm.internal.h.b(this.c, nVar.c) && this.f32585d == nVar.f32585d && kotlin.jvm.internal.h.b(this.f32586e, nVar.f32586e);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v3, types: [int] */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5 */
    public final int hashCode() {
        q qVar = this.f32583a;
        int iD = androidx.compose.foundation.text.o.d(androidx.compose.foundation.text.o.d((qVar == null ? 0 : qVar.hashCode()) * 31, 31, this.f32584b), 31, this.c);
        boolean z10 = this.f32585d;
        ?? r3 = z10;
        if (z10) {
            r3 = 1;
        }
        int i3 = (iD + r3) * 31;
        p051dc.a aVar = this.f32586e;
        return i3 + (aVar != null ? aVar.hashCode() : 0);
    }

    public final String toString() {
        return "SimpleStepData(toolbarData=" + this.f32583a + ", headerText=" + this.f32584b + ", footerText=" + this.c + ", showHeader=" + this.f32585d + ", footerButtonOnTap=" + this.f32586e + ')';
    }
}

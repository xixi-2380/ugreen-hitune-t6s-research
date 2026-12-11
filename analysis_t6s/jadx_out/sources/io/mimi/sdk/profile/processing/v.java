package io.mimi.sdk.profile.processing;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class v extends x {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f31927b;
    public final int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final s f31928d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final q f31929e;

    public v(boolean z10, int i3, s sVar, q fineTuningState) {
        kotlin.jvm.internal.h.g(fineTuningState, "fineTuningState");
        this.f31927b = z10;
        this.c = i3;
        this.f31928d = sVar;
        this.f31929e = fineTuningState;
    }

    public static v b(v vVar, boolean z10, int i3, s sVar, q fineTuningState, int i10) {
        if ((i10 & 1) != 0) {
            z10 = vVar.f31927b;
        }
        if ((i10 & 2) != 0) {
            i3 = vVar.c;
        }
        if ((i10 & 4) != 0) {
            sVar = vVar.f31928d;
        }
        if ((i10 & 8) != 0) {
            fineTuningState = vVar.f31929e;
        }
        vVar.getClass();
        kotlin.jvm.internal.h.g(fineTuningState, "fineTuningState");
        return new v(z10, i3, sVar, fineTuningState);
    }

    @Override // io.mimi.sdk.profile.processing.x
    public final q a() {
        return this.f31929e;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v)) {
            return false;
        }
        v vVar = (v) obj;
        return this.f31927b == vVar.f31927b && this.c == vVar.c && kotlin.jvm.internal.h.b(this.f31928d, vVar.f31928d) && kotlin.jvm.internal.h.b(this.f31929e, vVar.f31929e);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8 */
    public final int hashCode() {
        boolean z10 = this.f31927b;
        ?? r3 = z10;
        if (z10) {
            r3 = 1;
        }
        return this.f31929e.hashCode() + ((this.f31928d.hashCode() + androidx.compose.foundation.text.o.c(this.c, r3 * 31, 31)) * 31);
    }

    public final String toString() {
        return "ProcessingSessionAvailable(isEnabled=" + this.f31927b + ", intensity=" + this.c + ", errors=" + this.f31928d + ", fineTuningState=" + this.f31929e + ')';
    }
}

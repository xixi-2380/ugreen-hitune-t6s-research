package K9;

import com.google.android.exoplayer2.AbstractC1141j;
import com.ugreen.mimi.domain.model.MimiStage;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class f implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MimiStage f3091a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f3092b;
    public final boolean c;

    public f(MimiStage stage, String str, boolean z10) {
        kotlin.jvm.internal.h.g(stage, "stage");
        this.f3091a = stage;
        this.f3092b = str;
        this.c = z10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return this.f3091a == fVar.f3091a && kotlin.jvm.internal.h.b(this.f3092b, fVar.f3092b) && this.c == fVar.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + androidx.compose.foundation.text.o.d(this.f3091a.hashCode() * 31, 31, this.f3092b);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Failed(stage=");
        sb2.append(this.f3091a);
        sb2.append(", message=");
        sb2.append(this.f3092b);
        sb2.append(", retryable=");
        return AbstractC1141j.q(sb2, this.c, ")");
    }
}

package K9;

import androidx.appcompat.widget.d1;
import com.google.android.exoplayer2.AbstractC1141j;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f3101a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f3102b;
    public final boolean c;

    public o(String str, boolean z10, boolean z11) {
        this.f3101a = str;
        this.f3102b = z10;
        this.c = z11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        return kotlin.jvm.internal.h.b(this.f3101a, oVar.f3101a) && this.f3102b == oVar.f3102b && this.c == oVar.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + d1.e(this.f3101a.hashCode() * 31, 31, this.f3102b);
    }

    public final String toString() {
        return AbstractC1141j.q(androidx.media3.common.d.p("MimiProcessingPreparation(sessionId=", this.f3101a, ", hasHearingData=", this.f3102b, ", parametersAvailable="), this.c, ")");
    }
}

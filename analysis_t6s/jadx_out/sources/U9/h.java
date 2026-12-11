package U9;

import androidx.appcompat.widget.d1;
import com.google.android.exoplayer2.AbstractC1141j;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f5257a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f5258b;
    public final boolean c;

    public h(String str, boolean z10, boolean z11) {
        this.f5257a = str;
        this.f5258b = z10;
        this.c = z11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return kotlin.jvm.internal.h.b(this.f5257a, hVar.f5257a) && this.f5258b == hVar.f5258b && this.c == hVar.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + d1.e(this.f5257a.hashCode() * 31, 31, this.f5258b);
    }

    public final String toString() {
        return AbstractC1141j.q(androidx.media3.common.d.p("MimiRnProcessingResult(sessionId=", this.f5257a, ", hasHearingData=", this.f5258b, ", parametersAvailable="), this.c, ")");
    }
}

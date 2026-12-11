package p272wb;

import androidx.appcompat.widget.d1;
import androidx.compose.foundation.text.o;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f38249a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f38250b;
    public final boolean c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f38251d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f38252e;

    public f(float f10, String str, boolean z10, boolean z11) {
        this.f38249a = f10;
        this.f38250b = str;
        this.c = z10;
        this.f38251d = z11;
        this.f38252e = true;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return Float.compare(this.f38249a, fVar.f38249a) == 0 && h.b(this.f38250b, fVar.f38250b) && this.c == fVar.c && this.f38251d == fVar.f38251d && this.f38252e == fVar.f38252e;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [int] */
    /* JADX WARN: Type inference failed for: r0v6, types: [int] */
    /* JADX WARN: Type inference failed for: r0v8, types: [int] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v2, types: [int] */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r2v2, types: [int] */
    /* JADX WARN: Type inference failed for: r2v4, types: [int] */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9 */
    public final int hashCode() {
        int iD = o.d(Float.hashCode(this.f38249a) * 31, 961, this.f38250b);
        boolean z10 = this.c;
        ?? r3 = z10;
        if (z10) {
            r3 = 1;
        }
        int i3 = (iD + r3) * 31;
        boolean z11 = this.f38251d;
        ?? r5 = z11;
        if (z11) {
            r5 = 1;
        }
        int i10 = (i3 + r5) * 31;
        boolean z12 = this.f38252e;
        return i10 + (z12 ? 1 : z12);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Tick(position=");
        sb2.append(this.f38249a);
        sb2.append(", label=");
        sb2.append(this.f38250b);
        sb2.append(", highlightLabel=false, highlightLine=");
        sb2.append(this.c);
        sb2.append(", displayPosition=");
        sb2.append(this.f38251d);
        sb2.append(", displayLine=");
        return d1.u(sb2, this.f38252e, ')');
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public f(int i3, Integer num) {
        String label = num.toString();
        boolean z10 = (i3 & 16) != 0;
        h.g(label, "label");
        this(num.floatValue(), label, false, z10);
    }
}

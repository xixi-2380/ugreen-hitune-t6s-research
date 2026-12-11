package U;

import java.util.Arrays;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class c implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float[] f5064a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float[] f5065b;

    public c(float[] fArr, float[] fArr2) {
        if (fArr.length != fArr2.length || fArr.length == 0) {
            throw new IllegalArgumentException("Array lengths must match and be nonzero");
        }
        this.f5064a = fArr;
        this.f5065b = fArr2;
    }

    @Override // U.a
    public final float a(float f10) {
        return w2.c.p(f10, this.f5065b, this.f5064a);
    }

    @Override // U.a
    public final float b(float f10) {
        return w2.c.p(f10, this.f5064a, this.f5065b);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Arrays.equals(this.f5064a, cVar.f5064a) && Arrays.equals(this.f5065b, cVar.f5065b);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f5065b) + (Arrays.hashCode(this.f5064a) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("FontScaleConverter{fromSpValues=");
        String string = Arrays.toString(this.f5064a);
        h.f(string, "toString(this)");
        sb2.append(string);
        sb2.append(", toDpValues=");
        String string2 = Arrays.toString(this.f5065b);
        h.f(string2, "toString(this)");
        sb2.append(string2);
        sb2.append('}');
        return sb2.toString();
    }
}

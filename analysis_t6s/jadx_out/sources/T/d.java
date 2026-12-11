package T;

import androidx.appcompat.widget.d1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class d implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f4781a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f4782b;
    public final U.a c;

    public d(float f10, float f11, U.a aVar) {
        this.f4781a = f10;
        this.f4782b = f11;
        this.c = aVar;
    }

    @Override // T.b
    public final float b() {
        return this.f4781a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Float.compare(this.f4781a, dVar.f4781a) == 0 && Float.compare(this.f4782b, dVar.f4782b) == 0 && kotlin.jvm.internal.h.b(this.c, dVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + d1.b(Float.hashCode(this.f4781a) * 31, this.f4782b, 31);
    }

    @Override // T.b
    public final float i0() {
        return this.f4782b;
    }

    @Override // T.b
    public final long l(float f10) {
        return G2.a.F(this.c.a(f10), 4294967296L);
    }

    public final String toString() {
        return "DensityWithConverter(density=" + this.f4781a + ", fontScale=" + this.f4782b + ", converter=" + this.c + ')';
    }

    @Override // T.b
    public final float v(long j) {
        if (n.a(m.b(j), 4294967296L)) {
            return this.c.b(m.c(j));
        }
        throw new IllegalStateException("Only Sp can convert to Px");
    }
}

package T;

import androidx.collection.E;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public interface b {
    default int L(float f10) {
        float fK0 = k0(f10);
        if (Float.isInfinite(fK0)) {
            return Integer.MAX_VALUE;
        }
        return p078fc.b.X(fK0);
    }

    default float O(long j) {
        if (n.a(m.b(j), 4294967296L)) {
            return k0(v(j));
        }
        throw new IllegalStateException("Only Sp can convert to Px");
    }

    float b();

    default float b0(int i3) {
        return i3 / b();
    }

    default float c0(float f10) {
        return f10 / b();
    }

    float i0();

    default float k0(float f10) {
        return b() * f10;
    }

    default long l(float f10) {
        E e10 = U.b.f5062a;
        if (i0() < U.b.c || ((Boolean) h.f4790a.getValue()).booleanValue()) {
            return G2.a.F(f10 / i0(), 4294967296L);
        }
        U.a aVarA = U.b.a(i0());
        return G2.a.F(aVarA != null ? aVarA.a(f10) : f10 / i0(), 4294967296L);
    }

    default long n(long j) {
        int i3 = F.f.f1566d;
        if (j != F.f.c) {
            return p195p6.a.c(c0(F.f.d(j)), c0(F.f.b(j)));
        }
        int i10 = g.f4788d;
        return g.c;
    }

    default int q0(long j) {
        return p078fc.b.X(O(j));
    }

    default float v(long j) {
        float fC;
        float fI0;
        if (!n.a(m.b(j), 4294967296L)) {
            throw new IllegalStateException("Only Sp can convert to Px");
        }
        E e10 = U.b.f5062a;
        if (i0() < U.b.c || ((Boolean) h.f4790a.getValue()).booleanValue()) {
            fC = m.c(j);
            fI0 = i0();
        } else {
            U.a aVarA = U.b.a(i0());
            fC = m.c(j);
            if (aVarA != null) {
                return aVarA.b(fC);
            }
            fI0 = i0();
        }
        return fI0 * fC;
    }

    default long v0(long j) {
        return j != g.c ? com.bumptech.glide.d.a(k0(g.b(j)), k0(g.a(j))) : F.f.c;
    }

    default long z(float f10) {
        return l(c0(f10));
    }
}

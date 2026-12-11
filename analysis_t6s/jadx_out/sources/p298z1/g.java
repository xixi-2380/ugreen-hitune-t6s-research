package p298z1;

import I1.h;
import J1.a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class g extends i {
    @Override // p298z1.d
    public final Object g(a aVar, float f10) {
        return Float.valueOf(n(aVar, f10));
    }

    public final float m() {
        return n(b(), d());
    }

    public final float n(a aVar, float f10) {
        float f11;
        Object obj = aVar.f2847b;
        Object obj2 = aVar.f2847b;
        if (obj == null || aVar.c == null) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        A3.a aVar2 = this.f39436e;
        if (aVar2 != null) {
            f11 = f10;
            Float f12 = (Float) aVar2.I0(aVar.f2851g, aVar.f2852h.floatValue(), (Float) obj2, (Float) aVar.c, f11, e(), this.f39435d);
            if (f12 != null) {
                return f12.floatValue();
            }
        } else {
            f11 = f10;
        }
        if (aVar.f2853i == -3987645.8f) {
            aVar.f2853i = ((Float) obj2).floatValue();
        }
        float f13 = aVar.f2853i;
        if (aVar.j == -3987645.8f) {
            aVar.j = ((Float) aVar.c).floatValue();
        }
        return h.f(f13, aVar.j, f11);
    }
}

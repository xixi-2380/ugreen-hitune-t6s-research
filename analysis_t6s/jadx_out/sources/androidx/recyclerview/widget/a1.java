package androidx.recyclerview.widget;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class a1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.collection.D f13446a = new androidx.collection.D(0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final androidx.collection.k f13447b = new androidx.collection.k((Object) null);

    public final void a(M0 m2, C0993m0 c0993m0) {
        androidx.collection.D d10 = this.f13446a;
        Y0 y0A = (Y0) d10.get(m2);
        if (y0A == null) {
            y0A = Y0.a();
            d10.put(m2, y0A);
        }
        y0A.c = c0993m0;
        y0A.f13438a |= 8;
    }

    public final C0993m0 b(M0 m2, int i3) {
        Y0 y6;
        C0993m0 c0993m0;
        androidx.collection.D d10 = this.f13446a;
        int iD = d10.d(m2);
        if (iD >= 0 && (y6 = (Y0) d10.j(iD)) != null) {
            int i10 = y6.f13438a;
            if ((i10 & i3) != 0) {
                int i11 = i10 & (~i3);
                y6.f13438a = i11;
                if (i3 == 4) {
                    c0993m0 = y6.f13439b;
                } else {
                    if (i3 != 8) {
                        throw new IllegalArgumentException("Must provide flag PRE or POST");
                    }
                    c0993m0 = y6.c;
                }
                if ((i11 & 12) == 0) {
                    d10.h(iD);
                    y6.f13438a = 0;
                    y6.f13439b = null;
                    y6.c = null;
                    Y0.f13437d.release(y6);
                }
                return c0993m0;
            }
        }
        return null;
    }

    public final void c(M0 m2) {
        Y0 y6 = (Y0) this.f13446a.get(m2);
        if (y6 == null) {
            return;
        }
        y6.f13438a &= -2;
    }

    public final void d(M0 m2) {
        androidx.collection.k kVar = this.f13447b;
        for (int i3 = kVar.i() - 1; i3 >= 0; i3--) {
            if (m2 == kVar.j(i3)) {
                Object[] objArr = kVar.c;
                Object obj = objArr[i3];
                Object obj2 = androidx.collection.l.f8057a;
                if (obj == obj2) {
                    break;
                }
                objArr[i3] = obj2;
                kVar.f8054a = true;
                break;
            }
        }
        Y0 y6 = (Y0) this.f13446a.remove(m2);
        if (y6 != null) {
            y6.f13438a = 0;
            y6.f13439b = null;
            y6.c = null;
            Y0.f13437d.release(y6);
        }
    }
}

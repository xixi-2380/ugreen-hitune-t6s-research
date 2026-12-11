package androidx.compose.runtime;

/* JADX INFO: renamed from: androidx.compose.runtime.p0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0696p0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final S f10822a;

    public AbstractC0696p0(p051dc.a aVar) {
        this.f10822a = new S(aVar);
    }

    public final T0 a(C0698q0 c0698q0, T0 t3) {
        AbstractC0714y abstractC0714y;
        I i3;
        T0 t8 = null;
        t8 = null;
        t8 = null;
        t8 = null;
        t8 = null;
        if (t3 instanceof I) {
            if (c0698q0.f10827e) {
                i3 = (I) t3;
                i3.f10636a.setValue(c0698q0.a());
            }
        } else if (t3 instanceof S0) {
            if ((c0698q0.f10825b || c0698q0.f10828f != null) && !c0698q0.f10827e) {
                S0 s10 = (S0) t3;
                if (kotlin.jvm.internal.h.b(c0698q0.a(), s10.f10667a)) {
                    t8 = s10;
                }
            }
        } else if (t3 instanceof AbstractC0714y) {
            c0698q0.getClass();
            abstractC0714y = (AbstractC0714y) t3;
        }
        if (t8 != null) {
            t8 = abstractC0714y;
            t8 = i3;
            return t8;
        }
        t8 = abstractC0714y;
        boolean z10 = c0698q0.f10827e;
        InterfaceC0662b0 interfaceC0662b0J = c0698q0.f10826d;
        if (!z10) {
            return interfaceC0662b0J != null ? new I(interfaceC0662b0J) : new S0(c0698q0.a());
        }
        if (interfaceC0662b0J == null) {
            Object obj = c0698q0.f10828f;
            L0 l3 = c0698q0.c;
            if (l3 == null) {
                t8 = i3;
                l3 = T.f10671f;
            }
            t8 = i3;
            interfaceC0662b0J = C0663c.J(obj, l3);
        }
        t8 = i3;
        return new I(interfaceC0662b0J);
    }
}

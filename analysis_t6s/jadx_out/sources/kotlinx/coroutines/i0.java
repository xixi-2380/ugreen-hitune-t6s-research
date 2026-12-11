package kotlinx.coroutines;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public class i0 extends p0 implements r {
    public final boolean c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i0(InterfaceC2117g0 interfaceC2117g0) {
        super(true);
        boolean z10 = true;
        U(interfaceC2117g0);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = p0.f35342b;
        InterfaceC2125n interfaceC2125n = (InterfaceC2125n) atomicReferenceFieldUpdater.get(this);
        C2126o c2126o = interfaceC2125n instanceof C2126o ? (C2126o) interfaceC2125n : null;
        if (c2126o == null) {
            z10 = false;
            break;
        }
        p0 p0VarI = c2126o.i();
        while (!p0VarI.O()) {
            InterfaceC2125n interfaceC2125n2 = (InterfaceC2125n) atomicReferenceFieldUpdater.get(p0VarI);
            C2126o c2126o2 = interfaceC2125n2 instanceof C2126o ? (C2126o) interfaceC2125n2 : null;
            if (c2126o2 == null) {
                z10 = false;
                break;
            }
            p0VarI = c2126o2.i();
        }
        this.c = z10;
    }

    @Override // kotlinx.coroutines.p0
    public final boolean O() {
        return this.c;
    }

    @Override // kotlinx.coroutines.p0
    public final boolean P() {
        return true;
    }
}

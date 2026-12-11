package p201pc;

import kotlin.Lazy;
import kotlin.d;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1961b;
import kotlin.reflect.jvm.internal.impl.descriptors.M;
import kotlin.reflect.jvm.internal.impl.descriptors.U;
import kotlin.reflect.jvm.internal.impl.name.h;
import kotlin.reflect.jvm.internal.impl.types.AbstractC2037w;
import p051dc.a;
import p165mc.f;
import p177nc.g;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class O extends P {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Lazy f37218m;

    public O(InterfaceC1961b interfaceC1961b, U u3, int i3, g gVar, h hVar, AbstractC2037w abstractC2037w, boolean z10, boolean z11, boolean z12, AbstractC2037w abstractC2037w2, M m2, a aVar) {
        super(interfaceC1961b, u3, i3, gVar, hVar, abstractC2037w, z10, z11, z12, abstractC2037w2, m2);
        this.f37218m = d.b(aVar);
    }

    @Override // p201pc.P, kotlin.reflect.jvm.internal.impl.descriptors.U
    public final U B0(f fVar, h hVar, int i3) {
        g annotations = getAnnotations();
        kotlin.jvm.internal.h.f(annotations, "<get-annotations>(...)");
        AbstractC2037w type = getType();
        kotlin.jvm.internal.h.f(type, "getType(...)");
        return new O(fVar, null, i3, annotations, hVar, type, G1(), this.f37221i, this.j, this.k, M.f34062q1, new Hc.d(this, 26));
    }
}

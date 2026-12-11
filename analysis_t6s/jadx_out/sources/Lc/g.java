package Lc;

import java.util.ArrayList;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1962c;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class g extends Gc.p {
    public final /* synthetic */ ArrayList c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h f3252d;

    public g(ArrayList arrayList, h hVar) {
        this.c = arrayList;
        this.f3252d = hVar;
    }

    @Override // Gc.p
    public final void b(InterfaceC1962c fakeOverride) {
        kotlin.jvm.internal.h.g(fakeOverride, "fakeOverride");
        Gc.n.r(fakeOverride, null);
        this.c.add(fakeOverride);
    }

    @Override // Gc.p
    public final void d(InterfaceC1962c interfaceC1962c, InterfaceC1962c fromCurrent) {
        kotlin.jvm.internal.h.g(fromCurrent, "fromCurrent");
        throw new IllegalStateException(("Conflict in scope of " + this.f3252d.f3254b + ": " + interfaceC1962c + " vs " + fromCurrent).toString());
    }
}

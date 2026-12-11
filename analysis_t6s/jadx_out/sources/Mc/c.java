package Mc;

import kotlin.jvm.internal.h;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1964e;
import kotlin.reflect.jvm.internal.impl.types.A;
import kotlin.reflect.jvm.internal.impl.types.AbstractC2037w;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class c implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InterfaceC1964e f3482a;

    public c(InterfaceC1964e interfaceC1964e) {
        this.f3482a = interfaceC1964e;
    }

    public final boolean equals(Object obj) {
        c cVar = obj instanceof c ? (c) obj : null;
        return h.b(this.f3482a, cVar != null ? cVar.f3482a : null);
    }

    @Override // Mc.d
    public final AbstractC2037w getType() {
        A aL = this.f3482a.l();
        h.f(aL, "getDefaultType(...)");
        return aL;
    }

    public final int hashCode() {
        return this.f3482a.hashCode();
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Class{");
        A aL = this.f3482a.l();
        h.f(aL, "getDefaultType(...)");
        sb2.append(aL);
        sb2.append('}');
        return sb2.toString();
    }
}

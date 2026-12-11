package kotlin.reflect.jvm.internal.impl.types;

import java.util.Collection;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1966g;

/* JADX INFO: renamed from: kotlin.reflect.jvm.internal.impl.types.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC2022g implements K {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f34879a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final kotlin.reflect.jvm.internal.impl.storage.d f34880b;

    public AbstractC2022g(kotlin.reflect.jvm.internal.impl.storage.n storageManager) {
        kotlin.jvm.internal.h.g(storageManager, "storageManager");
        this.f34880b = new kotlin.reflect.jvm.internal.impl.storage.d((kotlin.reflect.jvm.internal.impl.storage.k) storageManager, new Hc.d(this, 17), new Gc.o(this, 14));
    }

    public abstract Collection c();

    public abstract AbstractC2037w d();

    public abstract kotlin.reflect.jvm.internal.impl.descriptors.N e();

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof K) && obj.hashCode() == hashCode()) {
            K k = (K) obj;
            if (k.getParameters().size() == getParameters().size()) {
                InterfaceC1966g interfaceC1966gA = a();
                InterfaceC1966g interfaceC1966gA2 = k.a();
                if (interfaceC1966gA2 == null || Oc.i.f(interfaceC1966gA) || Gc.e.o(interfaceC1966gA) || Oc.i.f(interfaceC1966gA2) || Gc.e.o(interfaceC1966gA2)) {
                    return false;
                }
                return h(interfaceC1966gA2);
            }
        }
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.K
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public final List r() {
        return ((C2021f) this.f34880b.invoke()).f34878b;
    }

    public abstract boolean h(InterfaceC1966g interfaceC1966g);

    public final int hashCode() {
        int i3 = this.f34879a;
        if (i3 != 0) {
            return i3;
        }
        InterfaceC1966g interfaceC1966gA = a();
        int iIdentityHashCode = (Oc.i.f(interfaceC1966gA) || Gc.e.o(interfaceC1966gA)) ? System.identityHashCode(this) : Gc.e.g(interfaceC1966gA).f34448a.hashCode();
        this.f34879a = iIdentityHashCode;
        return iIdentityHashCode;
    }

    public List i(List supertypes) {
        kotlin.jvm.internal.h.g(supertypes, "supertypes");
        return supertypes;
    }
}

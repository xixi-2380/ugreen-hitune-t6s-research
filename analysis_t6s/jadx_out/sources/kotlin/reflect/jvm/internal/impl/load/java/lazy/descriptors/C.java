package kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import java.util.Collection;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1964e;

/* JADX INFO: loaded from: classes5.dex */
public final class C implements Vc.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C f34189a = new C();

    @Override // Vc.b
    public final Iterable a(Object obj) {
        int i3 = E.f34192p;
        Collection collectionR = ((InterfaceC1964e) obj).x().r();
        kotlin.jvm.internal.h.f(collectionR, "getSupertypes(...)");
        return new kotlin.collections.r(kotlin.sequences.m.b0(kotlin.collections.s.u0(collectionR), m.f34241f), 7);
    }
}

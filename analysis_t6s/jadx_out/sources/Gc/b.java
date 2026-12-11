package Gc;

import kotlin.jvm.functions.Function2;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1961b;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1969j;

/* JADX INFO: loaded from: classes5.dex */
public final class b implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InterfaceC1961b f2325a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final InterfaceC1961b f2326b;

    public b(InterfaceC1961b interfaceC1961b, InterfaceC1961b interfaceC1961b2) {
        this.f2325a = interfaceC1961b;
        this.f2326b = interfaceC1961b2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return Boolean.valueOf(kotlin.jvm.internal.h.b((InterfaceC1969j) obj, this.f2325a) && kotlin.jvm.internal.h.b((InterfaceC1969j) obj2, this.f2326b));
    }
}

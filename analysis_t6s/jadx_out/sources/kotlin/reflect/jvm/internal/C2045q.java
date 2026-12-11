package kotlin.reflect.jvm.internal;

import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1962c;

/* JADX INFO: renamed from: kotlin.reflect.jvm.internal.q, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final class C2045q implements p051dc.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InterfaceC1962c f34936a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f34937b;

    public C2045q(InterfaceC1962c interfaceC1962c, int i3) {
        this.f34936a = interfaceC1962c;
        this.f34937b = i3;
    }

    @Override // p051dc.a
    public final Object invoke() {
        Object obj = this.f34936a.N().get(this.f34937b);
        kotlin.jvm.internal.h.f(obj, "get(...)");
        return (kotlin.reflect.jvm.internal.impl.descriptors.H) obj;
    }
}

package kotlin.reflect.jvm.internal.impl.types;

import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1966g;

/* JADX INFO: renamed from: kotlin.reflect.jvm.internal.impl.types.t, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class C2034t extends P {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final kotlin.reflect.jvm.internal.impl.descriptors.Q[] f34893b;
    public final N[] c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f34894d;

    public C2034t(kotlin.reflect.jvm.internal.impl.descriptors.Q[] parameters, N[] arguments, boolean z10) {
        kotlin.jvm.internal.h.g(parameters, "parameters");
        kotlin.jvm.internal.h.g(arguments, "arguments");
        this.f34893b = parameters;
        this.c = arguments;
        this.f34894d = z10;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.P
    public final boolean b() {
        return this.f34894d;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.P
    public final N d(AbstractC2037w abstractC2037w) {
        InterfaceC1966g interfaceC1966gA = abstractC2037w.s().a();
        kotlin.reflect.jvm.internal.impl.descriptors.Q q3 = interfaceC1966gA instanceof kotlin.reflect.jvm.internal.impl.descriptors.Q ? (kotlin.reflect.jvm.internal.impl.descriptors.Q) interfaceC1966gA : null;
        if (q3 != null) {
            int index = q3.getIndex();
            kotlin.reflect.jvm.internal.impl.descriptors.Q[] qArr = this.f34893b;
            if (index < qArr.length && kotlin.jvm.internal.h.b(qArr[index].x(), q3.x())) {
                return this.c[index];
            }
        }
        return null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.P
    public final boolean e() {
        return this.c.length == 0;
    }
}

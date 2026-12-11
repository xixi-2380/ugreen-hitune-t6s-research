package kotlin.reflect.jvm.internal;

import kotlin.reflect.InterfaceC1947g;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class f0 extends r implements InterfaceC1947g, kotlin.reflect.q {
    @Override // kotlin.reflect.jvm.internal.r
    public final D d() {
        return l().f34911g;
    }

    @Override // kotlin.reflect.jvm.internal.r
    public final p129jc.f f() {
        return null;
    }

    @Override // kotlin.reflect.InterfaceC1947g
    public final boolean isExternal() {
        return ((p201pc.F) k()).f37185g;
    }

    @Override // kotlin.reflect.InterfaceC1947g
    public final boolean isInfix() {
        k();
        return false;
    }

    @Override // kotlin.reflect.InterfaceC1947g
    public final boolean isInline() {
        return ((p201pc.F) k()).j;
    }

    @Override // kotlin.reflect.InterfaceC1947g
    public final boolean isOperator() {
        k();
        return false;
    }

    @Override // kotlin.reflect.InterfaceC1943c
    public final boolean isSuspend() {
        k();
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.r
    public final boolean j() {
        return l().j();
    }

    public abstract kotlin.reflect.jvm.internal.impl.descriptors.I k();

    public abstract k0 l();
}

package kotlin.reflect.jvm.internal;

import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1962c;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class h0 extends f0 implements kotlin.reflect.r {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ kotlin.reflect.y[] f33988i;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final t0 f33989g = com.ugreen.unisdk.h6magic.custom.ota.a.S(null, new g0(this, 0));

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Object f33990h = kotlin.d.c(LazyThreadSafetyMode.PUBLICATION, new g0(this, 1));

    static {
        kotlin.jvm.internal.l lVar = kotlin.jvm.internal.k.f33897a;
        f33988i = new kotlin.reflect.y[]{lVar.h(new PropertyReference1Impl(lVar.b(h0.class), "descriptor", "getDescriptor()Lorg/jetbrains/kotlin/descriptors/PropertyGetterDescriptor;"))};
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, kotlin.Lazy] */
    @Override // kotlin.reflect.jvm.internal.r
    public final p129jc.f c() {
        return (p129jc.f) this.f33990h.getValue();
    }

    public final boolean equals(Object obj) {
        return (obj instanceof h0) && kotlin.jvm.internal.h.b(l(), ((h0) obj).l());
    }

    @Override // kotlin.reflect.jvm.internal.r
    public final InterfaceC1962c g() {
        kotlin.reflect.y yVar = f33988i[0];
        Object objInvoke = this.f33989g.invoke();
        kotlin.jvm.internal.h.f(objInvoke, "getValue(...)");
        return (p201pc.H) objInvoke;
    }

    @Override // kotlin.reflect.InterfaceC1943c
    public final String getName() {
        return androidx.compose.foundation.text.o.t(new StringBuilder("<get-"), l().f34912h, '>');
    }

    public final int hashCode() {
        return l().hashCode();
    }

    @Override // kotlin.reflect.jvm.internal.f0
    public final kotlin.reflect.jvm.internal.impl.descriptors.I k() {
        kotlin.reflect.y yVar = f33988i[0];
        Object objInvoke = this.f33989g.invoke();
        kotlin.jvm.internal.h.f(objInvoke, "getValue(...)");
        return (p201pc.H) objInvoke;
    }

    public final String toString() {
        return "getter of " + l();
    }
}

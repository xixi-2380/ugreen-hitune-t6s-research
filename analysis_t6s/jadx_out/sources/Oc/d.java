package Oc;

import com.swmansion.rnscreens.Y;
import java.util.Collection;
import java.util.List;
import kotlin.Lazy;
import kotlin.collections.EmptyList;
import kotlin.collections.EmptySet;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.descriptors.C1981w;
import kotlin.reflect.jvm.internal.impl.descriptors.G;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1969j;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1982x;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorEntity;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class d implements InterfaceC1982x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f3922a = new d();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final kotlin.reflect.jvm.internal.impl.name.h f3923b = kotlin.reflect.jvm.internal.impl.name.h.g(ErrorEntity.ERROR_MODULE.getDebugText());
    public static final EmptyList c = EmptyList.INSTANCE;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Lazy f3924d;

    static {
        EmptySet emptySet = EmptySet.INSTANCE;
        f3924d = kotlin.d.b(c.f3921a);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1982x
    public final List F0() {
        return c;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1982x
    public final Object O0(C1981w capability) {
        kotlin.jvm.internal.h.g(capability, "capability");
        return null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1982x
    public final boolean Q(InterfaceC1982x targetModule) {
        kotlin.jvm.internal.h.g(targetModule, "targetModule");
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1982x
    public final p152lc.i f() {
        return (p152lc.i) f3924d.getValue();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1969j
    public final InterfaceC1969j g() {
        return null;
    }

    @Override // p177nc.a
    public final p177nc.g getAnnotations() {
        return p177nc.f.f36174a;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1969j
    public final kotlin.reflect.jvm.internal.impl.name.h getName() {
        return f3923b;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1982x
    public final Collection i(kotlin.reflect.jvm.internal.impl.name.c fqName, Function1 function1) {
        kotlin.jvm.internal.h.g(fqName, "fqName");
        return EmptyList.INSTANCE;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1969j
    public final Object q0(Y y6, Object obj) {
        return null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1982x
    public final G s0(kotlin.reflect.jvm.internal.impl.name.c fqName) {
        kotlin.jvm.internal.h.g(fqName, "fqName");
        throw new IllegalStateException("Should not be called!");
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1969j
    public final InterfaceC1969j a() {
        return this;
    }
}

package kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import java.lang.reflect.Modifier;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1964e;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1966g;
import kotlin.reflect.jvm.internal.impl.descriptors.L;
import kotlin.reflect.jvm.internal.impl.types.AbstractC2037w;

/* JADX INFO: loaded from: classes5.dex */
public final class m implements Function1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final m f34238b = new m(0);
    public static final m c = new m(1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final m f34239d = new m(2);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final m f34240e = new m(3);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final m f34241f = new m(4);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f34242a;

    public /* synthetic */ m(int i3) {
        this.f34242a = i3;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f34242a) {
            case 0:
                kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.r it = (kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.r) obj;
                int i3 = o.f34245v;
                kotlin.jvm.internal.h.g(it, "it");
                return Boolean.valueOf(!Modifier.isStatic(it.b().getModifiers()));
            case 1:
                L selectMostSpecificInEachOverridableGroup = (L) obj;
                kotlin.reflect.y[] yVarArr = B.f34180m;
                kotlin.jvm.internal.h.g(selectMostSpecificInEachOverridableGroup, "$this$selectMostSpecificInEachOverridableGroup");
                return selectMostSpecificInEachOverridableGroup;
            case 2:
                kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.r it2 = (kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.r) obj;
                int i10 = E.f34192p;
                kotlin.jvm.internal.h.g(it2, "it");
                return Boolean.valueOf(Modifier.isStatic(it2.b().getModifiers()));
            case 3:
                Lc.n it3 = (Lc.n) obj;
                int i11 = E.f34192p;
                kotlin.jvm.internal.h.g(it3, "it");
                return it3.g();
            default:
                int i12 = E.f34192p;
                InterfaceC1966g interfaceC1966gA = ((AbstractC2037w) obj).s().a();
                if (interfaceC1966gA instanceof InterfaceC1964e) {
                    return (InterfaceC1964e) interfaceC1966gA;
                }
                return null;
        }
    }
}

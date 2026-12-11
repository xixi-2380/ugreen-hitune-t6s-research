package p307zc;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.h;
import kotlin.m;
import kotlin.reflect.jvm.internal.impl.builtins.jvm.d;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1962c;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1966g;
import kotlin.reflect.jvm.internal.impl.name.c;
import kotlin.reflect.jvm.internal.impl.types.AbstractC2037w;
import kotlin.reflect.jvm.internal.impl.types.W;
import p201pc.u;

/* JADX INFO: loaded from: classes5.dex */
public final class k implements Function1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final k f39630b = new k(0);
    public static final k c = new k(1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final k f39631d = new k(2);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final k f39632e = new k(3);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39633a;

    public /* synthetic */ k(int i3) {
        this.f39633a = i3;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f39633a) {
            case 0:
                InterfaceC1962c it = (InterfaceC1962c) obj;
                h.g(it, "it");
                u uVarV = it.V();
                h.d(uVarV);
                return uVarV.getType();
            case 1:
                InterfaceC1962c it2 = (InterfaceC1962c) obj;
                h.g(it2, "it");
                AbstractC2037w returnType = it2.getReturnType();
                h.d(returnType);
                return returnType;
            case 2:
                W it3 = (W) obj;
                h.g(it3, "it");
                return Boolean.valueOf(it3 instanceof p273wc.h);
            case 3:
                InterfaceC1966g interfaceC1966gA = ((W) obj).s().a();
                if (interfaceC1966gA == null) {
                    return Boolean.FALSE;
                }
                kotlin.reflect.jvm.internal.impl.name.h name = interfaceC1966gA.getName();
                c cVar = d.f34003f;
                return Boolean.valueOf(h.b(name, cVar.f()) && h.b(kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.c.c(interfaceC1966gA), cVar));
            default:
                l function = (l) obj;
                h.g(function, "$this$function");
                String strConcat = "java/util/".concat("Spliterator");
                d dVar = i.f39625b;
                function.b(strConcat, dVar, dVar);
                return m.f33901a;
        }
    }
}

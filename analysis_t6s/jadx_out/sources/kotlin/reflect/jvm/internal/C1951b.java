package kotlin.reflect.jvm.internal;

import java.lang.reflect.Method;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1977s;
import kotlin.reflect.jvm.internal.impl.types.AbstractC2037w;
import kotlin.text.Regex;

/* JADX INFO: renamed from: kotlin.reflect.jvm.internal.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final class C1951b implements Function1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final C1951b f33965b = new C1951b(0);
    public static final C1951b c = new C1951b(1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final C1951b f33966d = new C1951b(2);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final C1951b f33967e = new C1951b(3);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final C1951b f33968f = new C1951b(4);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final C1951b f33969g = new C1951b(5);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final C1951b f33970h = new C1951b(6);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final C1951b f33971i = new C1951b(7);
    public static final C1951b j = new C1951b(8);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f33972a;

    public /* synthetic */ C1951b(int i3) {
        this.f33972a = i3;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f33972a) {
            case 0:
                Class it = (Class) obj;
                p095h3.c cVar = AbstractC1953c.f33975a;
                kotlin.jvm.internal.h.g(it, "it");
                return new A(it);
            case 1:
                Class it2 = (Class) obj;
                p095h3.c cVar2 = AbstractC1953c.f33975a;
                kotlin.jvm.internal.h.g(it2, "it");
                return new Q(it2);
            case 2:
                Class<?> returnType = ((Method) obj).getReturnType();
                kotlin.jvm.internal.h.f(returnType, "getReturnType(...)");
                return kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.d.b(returnType);
            case 3:
                Class cls = (Class) obj;
                kotlin.jvm.internal.h.d(cls);
                return kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.d.b(cls);
            case 4:
                kotlin.reflect.jvm.internal.impl.descriptors.J descriptor = (kotlin.reflect.jvm.internal.impl.descriptors.J) obj;
                Regex regex = D.f33925a;
                kotlin.jvm.internal.h.g(descriptor, "descriptor");
                return kotlin.reflect.jvm.internal.impl.renderer.i.f34574e.v(descriptor) + " | " + y0.b(descriptor).h();
            case 5:
                InterfaceC1977s descriptor2 = (InterfaceC1977s) obj;
                Regex regex2 = D.f33925a;
                kotlin.jvm.internal.h.g(descriptor2, "descriptor");
                return kotlin.reflect.jvm.internal.impl.renderer.i.f34574e.v(descriptor2) + " | " + y0.c(descriptor2).c();
            case 6:
                kotlin.reflect.jvm.internal.impl.renderer.i iVar = x0.f34970a;
                AbstractC2037w type = ((p201pc.Q) ((kotlin.reflect.jvm.internal.impl.descriptors.U) obj)).getType();
                kotlin.jvm.internal.h.f(type, "getType(...)");
                return x0.d(type);
            case 7:
                kotlin.reflect.jvm.internal.impl.renderer.i iVar2 = x0.f34970a;
                AbstractC2037w type2 = ((p201pc.Q) ((kotlin.reflect.jvm.internal.impl.descriptors.U) obj)).getType();
                kotlin.jvm.internal.h.f(type2, "getType(...)");
                return x0.d(type2);
            default:
                Class cls2 = (Class) obj;
                kotlin.jvm.internal.h.d(cls2);
                return kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.d.b(cls2);
        }
    }
}

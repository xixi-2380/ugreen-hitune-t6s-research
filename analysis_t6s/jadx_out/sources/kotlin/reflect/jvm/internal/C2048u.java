package kotlin.reflect.jvm.internal;

import java.io.ByteArrayInputStream;
import java.lang.reflect.Type;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1964e;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1966g;
import kotlin.reflect.jvm.internal.impl.protobuf.AbstractC1996b;
import kotlin.reflect.jvm.internal.impl.types.AbstractC2037w;
import p201pc.AbstractC2175h;
import p201pc.C2174g;

/* JADX INFO: renamed from: kotlin.reflect.jvm.internal.u, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final class C2048u implements p051dc.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f34953a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f34954b;
    public final Object c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f34955d;

    public /* synthetic */ C2048u(int i3, Object obj, Object obj2, Object obj3) {
        this.f34953a = i3;
        this.f34954b = obj;
        this.c = obj2;
        this.f34955d = obj3;
    }

    @Override // p051dc.a
    public final Object invoke() {
        switch (this.f34953a) {
            case 0:
                AbstractC2037w abstractC2037w = (AbstractC2037w) this.f34954b;
                C2051x c2051x = (C2051x) this.c;
                A a2 = (A) this.f34955d;
                InterfaceC1966g interfaceC1966gA = abstractC2037w.s().a();
                if (!(interfaceC1966gA instanceof InterfaceC1964e)) {
                    throw new KotlinReflectionInternalError("Supertype not a class: " + interfaceC1966gA);
                }
                Class clsK = A0.k((InterfaceC1964e) interfaceC1966gA);
                if (clsK == null) {
                    throw new KotlinReflectionInternalError("Unsupported superclass of " + c2051x + ": " + interfaceC1966gA);
                }
                Class cls = a2.f33919b;
                if (kotlin.jvm.internal.h.b(cls.getSuperclass(), clsK)) {
                    Type genericSuperclass = cls.getGenericSuperclass();
                    kotlin.jvm.internal.h.d(genericSuperclass);
                    return genericSuperclass;
                }
                Class<?>[] interfaces = cls.getInterfaces();
                kotlin.jvm.internal.h.f(interfaces, "getInterfaces(...)");
                int iA0 = kotlin.collections.p.A0(interfaces, clsK);
                if (iA0 >= 0) {
                    Type type = cls.getGenericInterfaces()[iA0];
                    kotlin.jvm.internal.h.d(type);
                    return type;
                }
                throw new KotlinReflectionInternalError("No superclass of " + c2051x + " in Java reflection for " + interfaceC1966gA);
            case 1:
                return ((AbstractC1996b) ((kotlin.reflect.jvm.internal.impl.protobuf.A) this.f34954b)).c((ByteArrayInputStream) this.c, ((kotlin.reflect.jvm.internal.impl.serialization.deserialization.l) ((kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.p) this.f34955d).f34713b.f28654a).f34761p);
            default:
                return new C2174g((AbstractC2175h) this.f34955d, (kotlin.reflect.jvm.internal.impl.storage.n) this.f34954b, (kotlin.reflect.jvm.internal.impl.descriptors.N) this.c);
        }
    }

    public C2048u(AbstractC2175h abstractC2175h, kotlin.reflect.jvm.internal.impl.storage.n nVar, kotlin.reflect.jvm.internal.impl.descriptors.N n6) {
        this.f34953a = 2;
        this.f34955d = abstractC2175h;
        this.f34954b = nVar;
        this.c = n6;
    }
}

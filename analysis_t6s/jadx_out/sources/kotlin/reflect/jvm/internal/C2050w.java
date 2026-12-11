package kotlin.reflect.jvm.internal;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1964e;
import kotlin.reflect.jvm.internal.impl.types.AbstractC2037w;

/* JADX INFO: renamed from: kotlin.reflect.jvm.internal.w, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final class C2050w implements p051dc.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f34957a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C2051x f34958b;
    public final A c;

    public /* synthetic */ C2050w(C2051x c2051x, A a2, int i3) {
        this.f34957a = i3;
        this.f34958b = c2051x;
        this.c = a2;
    }

    /* JADX WARN: Code duplicated, block: B:40:0x010a  */
    @Override // p051dc.a
    public final Object invoke() throws IllegalAccessException, NoSuchFieldException {
        Field declaredField;
        int i3 = this.f34957a;
        A a2 = this.c;
        C2051x c2051x = this.f34958b;
        switch (i3) {
            case 0:
                Class cls = a2.f33919b;
                InterfaceC1964e interfaceC1964eA = c2051x.a();
                if (interfaceC1964eA.getKind() != ClassKind.OBJECT) {
                    return null;
                }
                if (interfaceC1964eA.g0()) {
                    LinkedHashSet linkedHashSet = p152lc.d.f35681a;
                    if (p000a.b.L(interfaceC1964eA)) {
                        declaredField = cls.getDeclaredField("INSTANCE");
                    } else {
                        declaredField = cls.getEnclosingClass().getDeclaredField(interfaceC1964eA.getName().b());
                    }
                } else {
                    declaredField = cls.getDeclaredField("INSTANCE");
                }
                Object obj = declaredField.get(null);
                kotlin.jvm.internal.h.e(obj, "null cannot be cast to non-null type T of kotlin.reflect.jvm.internal.KClassImpl.Data.objectInstance_delegate$lambda$11");
                return obj;
            case 1:
                List<kotlin.reflect.jvm.internal.impl.descriptors.Q> listN = c2051x.a().n();
                kotlin.jvm.internal.h.f(listN, "getDeclaredTypeParameters(...)");
                ArrayList arrayList = new ArrayList(kotlin.collections.u.h0(listN));
                for (kotlin.reflect.jvm.internal.impl.descriptors.Q q3 : listN) {
                    kotlin.jvm.internal.h.d(q3);
                    arrayList.add(new q0(a2, q3));
                }
                return arrayList;
            default:
                Collection<AbstractC2037w> collectionR = c2051x.a().x().r();
                kotlin.jvm.internal.h.f(collectionR, "getSupertypes(...)");
                ArrayList arrayList2 = new ArrayList(collectionR.size());
                for (AbstractC2037w abstractC2037w : collectionR) {
                    kotlin.jvm.internal.h.d(abstractC2037w);
                    arrayList2.add(new o0(abstractC2037w, new C2048u(0, abstractC2037w, c2051x, a2)));
                }
                InterfaceC1964e interfaceC1964eA2 = c2051x.a();
                kotlin.reflect.jvm.internal.impl.name.h hVar = p152lc.i.f35689e;
                if (!p152lc.i.b(interfaceC1964eA2, p152lc.n.f35724a) && !p152lc.i.b(interfaceC1964eA2, p152lc.n.f35726b)) {
                    if (arrayList2.isEmpty()) {
                        arrayList2.add(new o0(kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.c.e(c2051x.a()).e(), C2049v.f34956a));
                    } else {
                        Iterator it = arrayList2.iterator();
                        while (it.hasNext()) {
                            ClassKind kind = Gc.e.c(((o0) it.next()).f34930a).getKind();
                            kotlin.jvm.internal.h.f(kind, "getKind(...)");
                            if (kind == ClassKind.INTERFACE || kind == ClassKind.ANNOTATION_CLASS) {
                            }
                        }
                        arrayList2.add(new o0(kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.c.e(c2051x.a()).e(), C2049v.f34956a));
                    }
                }
                return Vc.k.e(arrayList2);
        }
    }
}

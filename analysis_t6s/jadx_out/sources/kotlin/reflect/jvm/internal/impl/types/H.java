package kotlin.reflect.jvm.internal.impl.types;

import java.util.Iterator;
import java.util.List;
import kotlin.collections.EmptyList;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class H extends Sc.d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final kotlin.reflect.jvm.internal.impl.load.java.z f34826b = new kotlin.reflect.jvm.internal.impl.load.java.z(4);
    public static final H c = new H(EmptyList.INSTANCE);

    public H(List list) {
        this.f4713a = Sc.k.f4728a;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C2023h c2023h = (C2023h) it.next();
            c2023h.getClass();
            String strV = kotlin.jvm.internal.k.f33897a.b(C2023h.class).v();
            kotlin.jvm.internal.h.d(strV);
            int iC0 = f34826b.c0(strV);
            int iA = this.f4713a.a();
            if (iA != 0) {
                if (iA == 1) {
                    Sc.a aVar = this.f4713a;
                    kotlin.jvm.internal.h.e(aVar, "null cannot be cast to non-null type org.jetbrains.kotlin.util.OneElementArrayMap<T of org.jetbrains.kotlin.util.AttributeArrayOwner>");
                    Sc.q qVar = (Sc.q) aVar;
                    int i3 = qVar.f4739b;
                    if (i3 == iC0) {
                        this.f4713a = new Sc.q(iC0, c2023h);
                    } else {
                        Sc.c cVar = new Sc.c();
                        cVar.f4711a = new Object[20];
                        cVar.f4712b = 0;
                        this.f4713a = cVar;
                        cVar.b(i3, qVar.f4738a);
                    }
                }
                this.f4713a.b(iC0, c2023h);
            } else {
                this.f4713a = new Sc.q(iC0, c2023h);
            }
        }
    }
}

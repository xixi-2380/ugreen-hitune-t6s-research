package kotlin.reflect.jvm.internal;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.coroutines.Continuation;
import kotlin.reflect.KParameter$Kind;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1962c;
import kotlin.reflect.jvm.internal.impl.types.AbstractC2037w;

/* JADX INFO: renamed from: kotlin.reflect.jvm.internal.o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final class C2043o implements p051dc.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f34927a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final r f34928b;

    public /* synthetic */ C2043o(r rVar, int i3) {
        this.f34927a = i3;
        this.f34928b = rVar;
    }

    /* JADX WARN: Type inference failed for: r5v11, types: [java.lang.Object, kotlin.Lazy] */
    @Override // p051dc.a
    public final Object invoke() {
        int i3;
        int iH;
        Type[] lowerBounds;
        int i10 = this.f34927a;
        Type type = null;
        int i11 = 0;
        z = false;
        boolean z10 = false;
        int i12 = 1;
        r rVar = this.f34928b;
        switch (i10) {
            case 0:
                return A0.d(rVar.g());
            case 1:
                InterfaceC1962c interfaceC1962cG = rVar.g();
                ArrayList arrayList = new ArrayList();
                if (rVar.j()) {
                    i3 = 0;
                } else {
                    p201pc.u uVarG = A0.g(interfaceC1962cG);
                    if (uVarG != null) {
                        arrayList.add(new U(rVar, 0, KParameter$Kind.INSTANCE, new C2044p(uVarG, 0)));
                        i3 = 1;
                    } else {
                        i3 = 0;
                    }
                    p201pc.u uVarV = interfaceC1962cG.V();
                    if (uVarV != null) {
                        arrayList.add(new U(rVar, i3, KParameter$Kind.EXTENSION_RECEIVER, new C2044p(uVarV, 1)));
                        i3++;
                    }
                }
                int size = interfaceC1962cG.N().size();
                while (i11 < size) {
                    arrayList.add(new U(rVar, i3, KParameter$Kind.VALUE, new C2045q(interfaceC1962cG, i11)));
                    i11++;
                    i3++;
                }
                if (rVar.i() && (interfaceC1962cG instanceof kotlin.reflect.jvm.internal.impl.load.java.descriptors.a) && arrayList.size() > 1) {
                    kotlin.collections.x.k0(arrayList, new C1955e(i12));
                }
                arrayList.trimToSize();
                return arrayList;
            case 2:
                AbstractC2037w returnType = rVar.g().getReturnType();
                kotlin.jvm.internal.h.d(returnType);
                return new o0(returnType, new C2043o(rVar, 6));
            case 3:
                List<kotlin.reflect.jvm.internal.impl.descriptors.Q> typeParameters = rVar.g().getTypeParameters();
                kotlin.jvm.internal.h.f(typeParameters, "getTypeParameters(...)");
                ArrayList arrayList2 = new ArrayList(kotlin.collections.u.h0(typeParameters));
                for (kotlin.reflect.jvm.internal.impl.descriptors.Q q3 : typeParameters) {
                    kotlin.jvm.internal.h.d(q3);
                    arrayList2.add(new q0(rVar, q3));
                }
                return arrayList2;
            case 4:
                List<kotlin.reflect.p> parameters = rVar.getParameters();
                int size2 = (rVar.isSuspend() ? 1 : 0) + parameters.size();
                if (((Boolean) rVar.f34945f.getValue()).booleanValue()) {
                    iH = 0;
                    for (kotlin.reflect.p pVar : parameters) {
                        iH += ((U) pVar).c == KParameter$Kind.VALUE ? rVar.h(pVar) : 0;
                    }
                } else if (parameters.isEmpty()) {
                    iH = 0;
                } else {
                    Iterator it = parameters.iterator();
                    iH = 0;
                    while (it.hasNext()) {
                        if (((U) ((kotlin.reflect.p) it.next())).c == KParameter$Kind.VALUE && (iH = iH + 1) < 0) {
                            kotlin.collections.t.f0();
                            throw null;
                        }
                    }
                }
                int i13 = (iH + 31) / 32;
                Object[] objArr = new Object[size2 + i13 + 1];
                Iterator it2 = parameters.iterator();
                while (it2.hasNext()) {
                    U u3 = (U) ((kotlin.reflect.p) it2.next());
                    boolean zC = u3.c();
                    int i14 = u3.f33953b;
                    if (zC) {
                        o0 o0VarB = u3.b();
                        kotlin.reflect.jvm.internal.impl.name.c cVar = A0.f33920a;
                        AbstractC2037w abstractC2037w = o0VarB.f34930a;
                        if (abstractC2037w == null || !Gc.g.c(abstractC2037w)) {
                            objArr[i14] = A0.e(kotlin.reflect.jvm.a.c(u3.b()));
                        }
                    }
                    if (u3.d()) {
                        objArr[i14] = r.b(u3.b());
                    }
                }
                for (int i15 = 0; i15 < i13; i15++) {
                    objArr[size2 + i15] = 0;
                }
                return objArr;
            case 5:
                List parameters2 = rVar.getParameters();
                if (!parameters2.isEmpty()) {
                    Iterator it3 = parameters2.iterator();
                    while (it3.hasNext()) {
                        if (A0.h(((U) ((kotlin.reflect.p) it3.next())).b())) {
                            z10 = true;
                        }
                    }
                }
                return Boolean.valueOf(z10);
            default:
                if (rVar.isSuspend()) {
                    Object objM0 = kotlin.collections.s.M0(rVar.c().a());
                    ParameterizedType parameterizedType = objM0 instanceof ParameterizedType ? (ParameterizedType) objM0 : null;
                    if (kotlin.jvm.internal.h.b(parameterizedType != null ? parameterizedType.getRawType() : null, Continuation.class)) {
                        Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
                        kotlin.jvm.internal.h.f(actualTypeArguments, "getActualTypeArguments(...)");
                        Object objK0 = kotlin.collections.p.K0(actualTypeArguments);
                        WildcardType wildcardType = objK0 instanceof WildcardType ? (WildcardType) objK0 : null;
                        if (wildcardType != null && (lowerBounds = wildcardType.getLowerBounds()) != null) {
                            type = (Type) kotlin.collections.p.u0(lowerBounds);
                        }
                    }
                }
                return type == null ? rVar.c().getReturnType() : type;
        }
    }
}

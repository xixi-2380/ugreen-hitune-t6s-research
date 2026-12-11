package kotlin.reflect.jvm.internal;

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.reflect.jvm.internal.impl.descriptors.AbstractC1976q;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1964e;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1968i;
import kotlin.reflect.jvm.internal.impl.load.kotlin.header.KotlinClassHeader$Kind;

/* JADX INFO: renamed from: kotlin.reflect.jvm.internal.s, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final class C2046s implements p051dc.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f34946a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final A f34947b;

    public /* synthetic */ C2046s(A a2, int i3) {
        this.f34946a = i3;
        this.f34947b = a2;
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.Object, kotlin.Lazy] */
    @Override // p051dc.a
    public final Object invoke() {
        int i3 = this.f34946a;
        A a2 = this.f34947b;
        switch (i3) {
            case 0:
                int i10 = A.f33918d;
                return new C2051x(a2);
            case 1:
                int i11 = A.f33918d;
                kotlin.reflect.jvm.internal.impl.name.b bVarX = a2.x();
                Class cls = a2.f33919b;
                t0 t0Var = ((C2051x) a2.c.getValue()).f33922a;
                kotlin.reflect.y yVar = B.f33921b[0];
                Object objInvoke = t0Var.invoke();
                kotlin.jvm.internal.h.f(objInvoke, "getValue(...)");
                p224rc.e eVar = (p224rc.e) objInvoke;
                kotlin.reflect.jvm.internal.impl.serialization.deserialization.l lVar = eVar.f37537a;
                InterfaceC1964e interfaceC1964eB = (bVarX.c && cls.isAnnotationPresent(Metadata.class)) ? lVar.b(bVarX) : AbstractC1976q.d(lVar.f34750b, bVarX);
                if (interfaceC1964eB != null) {
                    return interfaceC1964eB;
                }
                if (cls.isSynthetic()) {
                    return A.p(bVarX, eVar);
                }
                p224rc.b bVarP = Q3.l.p(cls);
                KotlinClassHeader$Kind kotlinClassHeader$Kind = bVarP != null ? bVarP.f37534b.f151a : null;
                switch (kotlinClassHeader$Kind == null ? -1 : AbstractC2052y.f34971a[kotlinClassHeader$Kind.ordinal()]) {
                    case -1:
                    case 6:
                        throw new KotlinReflectionInternalError("Unresolved class: " + cls + " (kind = " + kotlinClassHeader$Kind + ')');
                    case 0:
                    default:
                        throw new NoWhenBranchMatchedException();
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                        return A.p(bVarX, eVar);
                    case 5:
                        throw new KotlinReflectionInternalError("Unknown class: " + cls + " (kind = " + kotlinClassHeader$Kind + ')');
                }
            case 2:
                return a2.i(a2.z().l().M(), KDeclarationContainerImpl$MemberBelonginess.DECLARED);
            case 3:
                Lc.n nVarT0 = a2.z().t0();
                kotlin.jvm.internal.h.f(nVarT0, "getStaticScope(...)");
                return a2.i(nVarT0, KDeclarationContainerImpl$MemberBelonginess.DECLARED);
            case 4:
                return a2.i(a2.z().l().M(), KDeclarationContainerImpl$MemberBelonginess.INHERITED);
            case 5:
                Lc.n nVarT1 = a2.z().t0();
                kotlin.jvm.internal.h.f(nVarT1, "getStaticScope(...)");
                return a2.i(nVarT1, KDeclarationContainerImpl$MemberBelonginess.INHERITED);
            case 6:
                Class cls2 = a2.f33919b;
                if (cls2.isAnonymousClass()) {
                    return null;
                }
                kotlin.reflect.jvm.internal.impl.name.b bVarX2 = a2.x();
                if (!bVarX2.c) {
                    String strB = bVarX2.f().b();
                    kotlin.jvm.internal.h.f(strB, "asString(...)");
                    return strB;
                }
                String simpleName = cls2.getSimpleName();
                Method enclosingMethod = cls2.getEnclosingMethod();
                if (enclosingMethod != null) {
                    return kotlin.text.q.d1(simpleName, enclosingMethod.getName() + '$');
                }
                Constructor<?> enclosingConstructor = cls2.getEnclosingConstructor();
                if (enclosingConstructor == null) {
                    return kotlin.text.q.c1(simpleName);
                }
                return kotlin.text.q.d1(simpleName, enclosingConstructor.getName() + '$');
            case 7:
                if (a2.f33919b.isAnonymousClass()) {
                    return null;
                }
                kotlin.reflect.jvm.internal.impl.name.b bVarX3 = a2.x();
                if (bVarX3.c) {
                    return null;
                }
                return bVarX3.a().b();
            default:
                Collection collectionF = a2.f();
                ArrayList arrayList = new ArrayList(kotlin.collections.u.h0(collectionF));
                Iterator it = collectionF.iterator();
                while (it.hasNext()) {
                    arrayList.add(new F(a2, (InterfaceC1968i) it.next()));
                }
                return arrayList;
        }
    }

    public C2046s(A a2, C2051x c2051x) {
        this.f34946a = 6;
        this.f34947b = a2;
    }
}

package kotlin.reflect.jvm.internal;

import java.util.ArrayList;
import java.util.Collection;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1964e;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1969j;

/* JADX INFO: renamed from: kotlin.reflect.jvm.internal.t, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final class C2047t implements p051dc.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f34949a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C2051x f34950b;

    public /* synthetic */ C2047t(C2051x c2051x, int i3) {
        this.f34949a = i3;
        this.f34950b = c2051x;
    }

    @Override // p051dc.a
    public final Object invoke() {
        switch (this.f34949a) {
            case 0:
                C2051x c2051x = this.f34950b;
                t0 t0Var = c2051x.f34966i;
                kotlin.reflect.y[] yVarArr = C2051x.f34960o;
                kotlin.reflect.y yVar = yVarArr[9];
                Object objInvoke = t0Var.invoke();
                kotlin.jvm.internal.h.f(objInvoke, "getValue(...)");
                t0 t0Var2 = c2051x.k;
                kotlin.reflect.y yVar2 = yVarArr[11];
                Object objInvoke2 = t0Var2.invoke();
                kotlin.jvm.internal.h.f(objInvoke2, "getValue(...)");
                return kotlin.collections.s.P0((Collection) objInvoke2, (Collection) objInvoke);
            case 1:
                C2051x c2051x2 = this.f34950b;
                t0 t0Var3 = c2051x2.j;
                kotlin.reflect.y[] yVarArr2 = C2051x.f34960o;
                kotlin.reflect.y yVar3 = yVarArr2[10];
                Object objInvoke3 = t0Var3.invoke();
                kotlin.jvm.internal.h.f(objInvoke3, "getValue(...)");
                t0 t0Var4 = c2051x2.f34967l;
                kotlin.reflect.y yVar4 = yVarArr2[12];
                Object objInvoke4 = t0Var4.invoke();
                kotlin.jvm.internal.h.f(objInvoke4, "getValue(...)");
                return kotlin.collections.s.P0((Collection) objInvoke4, (Collection) objInvoke3);
            case 2:
                C2051x c2051x3 = this.f34950b;
                t0 t0Var5 = c2051x3.f34966i;
                kotlin.reflect.y[] yVarArr3 = C2051x.f34960o;
                kotlin.reflect.y yVar5 = yVarArr3[9];
                Object objInvoke5 = t0Var5.invoke();
                kotlin.jvm.internal.h.f(objInvoke5, "getValue(...)");
                t0 t0Var6 = c2051x3.j;
                kotlin.reflect.y yVar6 = yVarArr3[10];
                Object objInvoke6 = t0Var6.invoke();
                kotlin.jvm.internal.h.f(objInvoke6, "getValue(...)");
                return kotlin.collections.s.P0((Collection) objInvoke6, (Collection) objInvoke5);
            case 3:
                C2051x c2051x4 = this.f34950b;
                t0 t0Var7 = c2051x4.f34968m;
                kotlin.reflect.y[] yVarArr4 = C2051x.f34960o;
                kotlin.reflect.y yVar7 = yVarArr4[13];
                Object objInvoke7 = t0Var7.invoke();
                kotlin.jvm.internal.h.f(objInvoke7, "getValue(...)");
                t0 t0Var8 = c2051x4.f34969n;
                kotlin.reflect.y yVar8 = yVarArr4[14];
                Object objInvoke8 = t0Var8.invoke();
                kotlin.jvm.internal.h.f(objInvoke8, "getValue(...)");
                return kotlin.collections.s.P0((Collection) objInvoke8, (Collection) objInvoke7);
            case 4:
                return A0.d(this.f34950b.a());
            case 5:
                Collection collectionM = p058e3.a.m(this.f34950b.a().Z(), null, 3);
                ArrayList<InterfaceC1969j> arrayList = new ArrayList();
                for (Object obj : collectionM) {
                    if (!Gc.e.m((InterfaceC1969j) obj)) {
                        arrayList.add(obj);
                    }
                }
                ArrayList arrayList2 = new ArrayList();
                for (InterfaceC1969j interfaceC1969j : arrayList) {
                    InterfaceC1964e interfaceC1964e = interfaceC1969j instanceof InterfaceC1964e ? (InterfaceC1964e) interfaceC1969j : null;
                    Class clsK = interfaceC1964e != null ? A0.k(interfaceC1964e) : null;
                    A a2 = clsK != null ? new A(clsK) : null;
                    if (a2 != null) {
                        arrayList2.add(a2);
                    }
                }
                return arrayList2;
            default:
                Collection<InterfaceC1964e> collectionE = this.f34950b.a().E();
                kotlin.jvm.internal.h.f(collectionE, "getSealedSubclasses(...)");
                ArrayList arrayList3 = new ArrayList();
                for (InterfaceC1964e interfaceC1964e2 : collectionE) {
                    kotlin.jvm.internal.h.e(interfaceC1964e2, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
                    Class clsK2 = A0.k(interfaceC1964e2);
                    A a10 = clsK2 != null ? new A(clsK2) : null;
                    if (a10 != null) {
                        arrayList3.add(a10);
                    }
                }
                return arrayList3;
        }
    }
}

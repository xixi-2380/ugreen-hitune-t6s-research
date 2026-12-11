package kotlin.reflect.jvm.internal.impl.descriptors;

import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: kotlin.reflect.jvm.internal.impl.descriptors.z, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final class C1984z implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f34135a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final D1.e f34136b;

    public /* synthetic */ C1984z(D1.e eVar, int i3) {
        this.f34135a = i3;
        this.f34136b = eVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f34135a) {
            case 0:
                kotlin.reflect.jvm.internal.impl.name.c fqName = (kotlin.reflect.jvm.internal.impl.name.c) obj;
                kotlin.jvm.internal.h.g(fqName, "fqName");
                return new kotlin.reflect.jvm.internal.impl.builtins.jvm.n((InterfaceC1982x) this.f34136b.c, fqName, 1);
            default:
                A a2 = (A) obj;
                kotlin.jvm.internal.h.g(a2, "<destruct>");
                kotlin.reflect.jvm.internal.impl.name.b bVar = a2.f34050a;
                List list = a2.f34051b;
                if (bVar.c) {
                    throw new UnsupportedOperationException("Unresolved local class: " + bVar);
                }
                kotlin.reflect.jvm.internal.impl.name.b bVarE = bVar.e();
                D1.e eVar = this.f34136b;
                InterfaceC1965f interfaceC1965fC = bVarE != null ? eVar.C(bVarE, kotlin.collections.s.z0(1, list)) : (InterfaceC1965f) ((kotlin.reflect.jvm.internal.impl.storage.e) eVar.f802d).invoke(bVar.f34441a);
                boolean z10 = !bVar.f34442b.e().d();
                kotlin.reflect.jvm.internal.impl.storage.k kVar = (kotlin.reflect.jvm.internal.impl.storage.k) eVar.f801b;
                kotlin.reflect.jvm.internal.impl.name.h hVarF = bVar.f();
                Integer num = (Integer) kotlin.collections.s.E0(list);
                return new B(kVar, interfaceC1965fC, hVarF, z10, num != null ? num.intValue() : 0);
        }
    }
}

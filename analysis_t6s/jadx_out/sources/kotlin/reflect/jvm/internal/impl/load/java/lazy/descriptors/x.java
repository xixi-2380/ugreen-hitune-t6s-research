package kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import java.util.LinkedHashSet;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;

/* JADX INFO: loaded from: classes5.dex */
public final class x implements p051dc.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f34269a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final B f34270b;

    public /* synthetic */ x(B b10, int i3) {
        this.f34269a = i3;
        this.f34270b = b10;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // p051dc.a
    public final Object invoke() {
        switch (this.f34269a) {
            case 0:
                Lc.f kindFilter = Lc.f.f3243m;
                Lc.n.f3263a.getClass();
                Lc.k kVar = Lc.k.f3257b;
                kotlin.jvm.internal.h.g(kindFilter, "kindFilter");
                List list = kindFilter.f3250a;
                NoLookupLocation noLookupLocation = NoLookupLocation.WHEN_GET_ALL_DESCRIPTORS;
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                boolean zA = kindFilter.a(Lc.f.f3242l);
                B b10 = this.f34270b;
                if (zA) {
                    for (kotlin.reflect.jvm.internal.impl.name.h hVar : b10.h(kindFilter, kVar)) {
                        kVar.invoke(hVar);
                        Vc.k.b(linkedHashSet, b10.d(hVar, noLookupLocation));
                    }
                }
                if (kindFilter.a(Lc.f.f3241i) && !list.contains(Lc.b.f3231a)) {
                    for (kotlin.reflect.jvm.internal.impl.name.h hVar2 : b10.i(kindFilter, kVar)) {
                        kVar.invoke(hVar2);
                        linkedHashSet.addAll(b10.e(hVar2, noLookupLocation));
                    }
                }
                if (kindFilter.a(Lc.f.j) && !list.contains(Lc.b.f3231a)) {
                    for (kotlin.reflect.jvm.internal.impl.name.h hVar3 : b10.o(kindFilter)) {
                        kVar.invoke(hVar3);
                        linkedHashSet.addAll(b10.c(hVar3, noLookupLocation));
                    }
                }
                return kotlin.collections.s.e1(linkedHashSet);
            case 1:
                return this.f34270b.k();
            case 2:
                return this.f34270b.i(Lc.f.f3246p, null);
            case 3:
                return this.f34270b.o(Lc.f.f3247q);
            default:
                return this.f34270b.h(Lc.f.f3245o, null);
        }
    }
}

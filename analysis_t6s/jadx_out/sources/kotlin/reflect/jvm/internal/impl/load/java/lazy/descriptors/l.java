package kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.collections.J;

/* JADX INFO: loaded from: classes5.dex */
public final class l implements p051dc.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f34236a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final o f34237b;

    public /* synthetic */ l(o oVar, int i3) {
        this.f34236a = i3;
        this.f34237b = oVar;
    }

    @Override // p051dc.a
    public final Object invoke() {
        switch (this.f34236a) {
            case 0:
                Class<?>[] declaredClasses = this.f34237b.f34247o.f34110a.getDeclaredClasses();
                kotlin.jvm.internal.h.f(declaredClasses, "getDeclaredClasses(...)");
                return kotlin.collections.s.j1(kotlin.sequences.m.d0(kotlin.sequences.m.b0(kotlin.sequences.m.U(kotlin.collections.p.b0(declaredClasses), kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.c.f34098d), kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.c.f34099e)));
            case 1:
                List listC = this.f34237b.f34247o.c();
                ArrayList arrayList = new ArrayList();
                for (Object obj : listC) {
                    if (((kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.p) obj).f34116a.isEnumConstant()) {
                        arrayList.add(obj);
                    }
                }
                int iM = kotlin.collections.E.M(kotlin.collections.u.h0(arrayList));
                if (iM < 16) {
                    iM = 16;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap(iM);
                for (Object obj2 : arrayList) {
                    linkedHashMap.put(((kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.p) obj2).c(), obj2);
                }
                return linkedHashMap;
            default:
                o oVar = this.f34237b;
                return J.V(oVar.b(), oVar.g());
        }
    }
}

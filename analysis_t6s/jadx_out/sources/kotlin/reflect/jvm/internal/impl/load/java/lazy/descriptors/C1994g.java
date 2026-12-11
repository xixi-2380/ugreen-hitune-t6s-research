package kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import java.util.ArrayList;
import kotlin.reflect.jvm.internal.impl.descriptors.AbstractC1976q;
import kotlin.reflect.jvm.internal.impl.descriptors.Q;

/* JADX INFO: renamed from: kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final class C1994g implements p051dc.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f34216a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final j f34217b;

    public /* synthetic */ C1994g(j jVar, int i3) {
        this.f34216a = i3;
        this.f34217b = jVar;
    }

    @Override // p051dc.a
    public final Object invoke() {
        switch (this.f34216a) {
            case 0:
                j jVar = this.f34217b;
                if (kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.c.f(jVar) == null) {
                    return null;
                }
                ((p266vc.a) jVar.f34220g.f5075b).w.getClass();
                return null;
            case 1:
                j jVar2 = this.f34217b;
                kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.j jVar3 = jVar2.f34221h;
                ArrayList<kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.x> typeParameters = jVar3.getTypeParameters();
                ArrayList arrayList = new ArrayList(kotlin.collections.u.h0(typeParameters));
                for (kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.x xVar : typeParameters) {
                    Q qA = ((p266vc.e) jVar2.j.c).a(xVar);
                    if (qA == null) {
                        throw new AssertionError("Parameter " + xVar + " surely belongs to class " + jVar3 + ", so it must be resolved");
                    }
                    arrayList.add(qA);
                }
                return arrayList;
            default:
                return AbstractC1976q.c(this.f34217b);
        }
    }
}

package kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors;

import java.util.Collection;
import kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;
import kotlin.reflect.jvm.internal.impl.types.AbstractC2022g;

/* JADX INFO: loaded from: classes5.dex */
public final class f implements p051dc.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f34675a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final h f34676b;

    public /* synthetic */ f(h hVar, int i3) {
        this.f34675a = i3;
        this.f34676b = hVar;
    }

    @Override // p051dc.a
    public final Object invoke() {
        switch (this.f34675a) {
            case 0:
                Lc.f fVar = Lc.f.f3243m;
                Lc.n.f3263a.getClass();
                return this.f34676b.i(fVar, Lc.k.f3257b, NoLookupLocation.WHEN_GET_ALL_DESCRIPTORS);
            default:
                h hVar = this.f34676b;
                kotlin.reflect.jvm.internal.impl.types.checker.g gVar = hVar.f34678g;
                j classDescriptor = hVar.j;
                ((kotlin.reflect.jvm.internal.impl.types.checker.f) gVar).getClass();
                kotlin.jvm.internal.h.g(classDescriptor, "classDescriptor");
                Collection collectionR = ((AbstractC2022g) classDescriptor.x()).r();
                kotlin.jvm.internal.h.f(collectionR, "getSupertypes(...)");
                return collectionR;
        }
    }
}

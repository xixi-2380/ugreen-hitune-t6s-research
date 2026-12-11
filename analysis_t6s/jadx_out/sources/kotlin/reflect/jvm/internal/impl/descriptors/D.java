package kotlin.reflect.jvm.internal.impl.descriptors;

import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes5.dex */
public final class D implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f34055a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final kotlin.reflect.jvm.internal.impl.name.c f34056b;

    public /* synthetic */ D(kotlin.reflect.jvm.internal.impl.name.c cVar, int i3) {
        this.f34055a = i3;
        this.f34056b = cVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f34055a) {
            case 0:
                kotlin.reflect.jvm.internal.impl.name.c it = (kotlin.reflect.jvm.internal.impl.name.c) obj;
                kotlin.jvm.internal.h.g(it, "it");
                return Boolean.valueOf(!it.d() && it.e().equals(this.f34056b));
            default:
                p177nc.g it2 = (p177nc.g) obj;
                kotlin.jvm.internal.h.g(it2, "it");
                return it2.c(this.f34056b);
        }
    }
}

package kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes5.dex */
public final class n implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f34243a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final o f34244b;

    public /* synthetic */ n(o oVar, int i3) {
        this.f34243a = i3;
        this.f34244b = oVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        kotlin.reflect.jvm.internal.impl.name.h it = (kotlin.reflect.jvm.internal.impl.name.h) obj;
        switch (this.f34243a) {
            case 0:
                kotlin.jvm.internal.h.g(it, "it");
                return this.f34244b.N(it);
            default:
                kotlin.jvm.internal.h.g(it, "it");
                return this.f34244b.O(it);
        }
    }
}

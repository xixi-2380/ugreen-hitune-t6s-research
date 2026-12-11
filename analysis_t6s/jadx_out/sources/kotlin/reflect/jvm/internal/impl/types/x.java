package kotlin.reflect.jvm.internal.impl.types;

import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes5.dex */
public final class x implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f34900a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final K f34901b;
    public final List c;

    public x(Lc.n nVar, List list, H h10, K k, boolean z10) {
        this.f34901b = k;
        this.c = list;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        kotlin.reflect.jvm.internal.impl.types.checker.g refiner = (kotlin.reflect.jvm.internal.impl.types.checker.g) obj;
        switch (this.f34900a) {
            case 0:
                kotlin.jvm.internal.h.g(refiner, "refiner");
                this.f34901b.a();
                break;
            default:
                kotlin.jvm.internal.h.g(refiner, "kotlinTypeRefiner");
                this.f34901b.a();
                break;
        }
        return null;
    }

    public x(List list, H h10, K k, boolean z10) {
        this.f34901b = k;
        this.c = list;
    }
}

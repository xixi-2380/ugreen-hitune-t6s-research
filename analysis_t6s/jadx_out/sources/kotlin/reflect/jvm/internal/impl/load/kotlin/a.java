package kotlin.reflect.jvm.internal.impl.load.kotlin;

import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
public final class a implements Function2 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f34332b = new a(0);
    public static final a c = new a(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f34333a;

    public /* synthetic */ a(int i3) {
        this.f34333a = i3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        f loadConstantFromProperty = (f) obj;
        u it = (u) obj2;
        switch (this.f34333a) {
            case 0:
                kotlin.jvm.internal.h.g(loadConstantFromProperty, "$this$loadConstantFromProperty");
                kotlin.jvm.internal.h.g(it, "it");
                return loadConstantFromProperty.c.get(it);
            default:
                kotlin.jvm.internal.h.g(loadConstantFromProperty, "$this$loadConstantFromProperty");
                kotlin.jvm.internal.h.g(it, "it");
                return loadConstantFromProperty.f34337b.get(it);
        }
    }
}

package kotlin.reflect.jvm.internal.impl.types;

import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: kotlin.reflect.jvm.internal.impl.types.u, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final class C2035u implements Function1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final C2035u f34895b = new C2035u(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f34896a;

    public /* synthetic */ C2035u(int i3) {
        this.f34896a = i3;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f34896a) {
            case 0:
                AbstractC2037w it = (AbstractC2037w) obj;
                kotlin.jvm.internal.h.g(it, "it");
                return it.toString();
            default:
                kotlin.reflect.jvm.internal.impl.name.c cVar = (kotlin.reflect.jvm.internal.impl.name.c) obj;
                if (cVar != null) {
                    return Boolean.valueOf(!cVar.equals(p152lc.n.f35747y));
                }
                throw new IllegalArgumentException("Argument for @NotNull parameter 'name' of kotlin/reflect/jvm/internal/impl/types/TypeSubstitutor$1.invoke must not be null");
        }
    }
}

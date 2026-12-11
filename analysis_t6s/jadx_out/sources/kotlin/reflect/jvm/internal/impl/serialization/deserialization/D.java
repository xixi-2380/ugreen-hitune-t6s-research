package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.descriptors.M;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Type;

/* JADX INFO: loaded from: classes5.dex */
public final class D implements Function1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final D f34648b = new D();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f34649a = 0;

    public /* synthetic */ D() {
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f34649a) {
            case 0:
                ProtoBuf$Type it = (ProtoBuf$Type) obj;
                kotlin.jvm.internal.h.g(it, "it");
                return Integer.valueOf(it.getArgumentCount());
            default:
                kotlin.jvm.internal.h.g((kotlin.reflect.jvm.internal.impl.name.b) obj, "it");
                return M.f34062q1;
        }
    }

    public D(kotlin.reflect.jvm.internal.impl.serialization.deserialization.builtins.c cVar) {
    }
}

package kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes5.dex */
public final class c implements Function1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final c f34097b = new c(0);
    public static final c c = new c(1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final c f34098d = new c(2);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final c f34099e = new c(3);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f34100a;

    public /* synthetic */ c(int i3) {
        this.f34100a = i3;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f34100a) {
            case 0:
                ParameterizedType it = (ParameterizedType) obj;
                List list = d.f34101a;
                kotlin.jvm.internal.h.g(it, "it");
                Type ownerType = it.getOwnerType();
                if (ownerType instanceof ParameterizedType) {
                    return (ParameterizedType) ownerType;
                }
                return null;
            case 1:
                ParameterizedType it2 = (ParameterizedType) obj;
                List list2 = d.f34101a;
                kotlin.jvm.internal.h.g(it2, "it");
                Type[] actualTypeArguments = it2.getActualTypeArguments();
                kotlin.jvm.internal.h.f(actualTypeArguments, "getActualTypeArguments(...)");
                return kotlin.collections.p.b0(actualTypeArguments);
            case 2:
                return Boolean.valueOf(((Class) obj).getSimpleName().length() == 0);
            default:
                String simpleName = ((Class) obj).getSimpleName();
                if (!kotlin.reflect.jvm.internal.impl.name.h.f(simpleName)) {
                    simpleName = null;
                }
                if (simpleName != null) {
                    return kotlin.reflect.jvm.internal.impl.name.h.e(simpleName);
                }
                return null;
        }
    }
}

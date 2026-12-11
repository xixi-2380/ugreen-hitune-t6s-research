package Rc;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.h;
import kotlin.reflect.jvm.internal.impl.types.W;

/* JADX INFO: loaded from: classes5.dex */
public final class b implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f4594a = new b();

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        W w = (W) obj;
        h.d(w);
        return Boolean.valueOf(w.s() instanceof Hc.b);
    }
}

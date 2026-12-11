package kotlin.reflect.jvm.internal.impl.renderer;

import io.netty.handler.codec.http.websocketx.WebSocketServerHandshaker;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.types.AbstractC2037w;
import kotlin.reflect.jvm.internal.impl.types.N;
import kotlin.reflect.jvm.internal.impl.types.Variance;

/* JADX INFO: loaded from: classes5.dex */
public final class f implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f34568a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final i f34569b;

    public /* synthetic */ f(i iVar, int i3) {
        this.f34568a = i3;
        this.f34569b = iVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f34568a) {
            case 0:
                N it = (N) obj;
                kotlin.jvm.internal.h.g(it, "it");
                if (it.c()) {
                    return WebSocketServerHandshaker.SUB_PROTOCOL_WILDCARD;
                }
                AbstractC2037w abstractC2037wB = it.b();
                kotlin.jvm.internal.h.f(abstractC2037wB, "getType(...)");
                String strX = this.f34569b.X(abstractC2037wB);
                if (it.a() == Variance.INVARIANT) {
                    return strX;
                }
                return it.a() + ' ' + strX;
            default:
                AbstractC2037w abstractC2037w = (AbstractC2037w) obj;
                kotlin.jvm.internal.h.d(abstractC2037w);
                return this.f34569b.X(abstractC2037w);
        }
    }
}

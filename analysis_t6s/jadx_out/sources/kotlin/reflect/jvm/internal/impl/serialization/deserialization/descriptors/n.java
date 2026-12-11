package kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors;

import kotlin.collections.J;

/* JADX INFO: loaded from: classes5.dex */
public final class n implements p051dc.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f34702a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final o f34703b;
    public final p c;

    public /* synthetic */ n(o oVar, p pVar, int i3) {
        this.f34702a = i3;
        this.f34703b = oVar;
        this.c = pVar;
    }

    @Override // p051dc.a
    public final Object invoke() {
        switch (this.f34702a) {
            case 0:
                return J.V(this.f34703b.f34704a.keySet(), this.c.o());
            default:
                return J.V(this.f34703b.f34705b.keySet(), this.c.p());
        }
    }
}

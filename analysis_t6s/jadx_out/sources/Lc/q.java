package Lc;

import kotlin.collections.EmptyList;
import kotlin.collections.t;

/* JADX INFO: loaded from: classes5.dex */
public final class q implements p051dc.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3264a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final r f3265b;

    public /* synthetic */ q(r rVar, int i3) {
        this.f3264a = i3;
        this.f3265b = rVar;
    }

    @Override // p051dc.a
    public final Object invoke() {
        int i3 = this.f3264a;
        r rVar = this.f3265b;
        switch (i3) {
            case 0:
                kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.j jVar = rVar.f3267b;
                return t.b0(Gc.p.i(jVar), Gc.p.j(jVar));
            default:
                return rVar.c ? t.c0(Gc.p.h(rVar.f3267b)) : EmptyList.INSTANCE;
        }
    }
}

package kotlinx.coroutines.selects;

import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.N;
import kotlinx.coroutines.internal.r;
import p051dc.o;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f35372a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final o f35373b;
    public final o c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f35374d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final SuspendLambda f35375e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final o f35376f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Object f35377g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f35378h = -1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ e f35379i;

    public d(e eVar, Object obj, o oVar, o oVar2, Object obj2, SuspendLambda suspendLambda, o oVar3) {
        this.f35379i = eVar;
        this.f35372a = obj;
        this.f35373b = oVar;
        this.c = oVar2;
        this.f35374d = obj2;
        this.f35375e = suspendLambda;
        this.f35376f = oVar3;
    }

    public final void a() {
        Object obj = this.f35377g;
        if (obj instanceof r) {
            ((r) obj).h(this.f35378h, this.f35379i.f35381a);
            return;
        }
        N n6 = obj instanceof N ? (N) obj : null;
        if (n6 != null) {
            n6.dispose();
        }
    }
}

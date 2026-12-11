package p273wc;

import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1966g;
import kotlin.reflect.jvm.internal.impl.descriptors.Q;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.l;
import kotlin.reflect.jvm.internal.impl.load.java.z;
import kotlin.reflect.jvm.internal.impl.types.K;
import p051dc.a;
import p082g1.c;

/* JADX INFO: loaded from: classes5.dex */
public final class b implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f38259a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Q f38260b;
    public final a c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final K f38261d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final l f38262e;

    public b(c cVar, Q q3, a aVar, K k, l lVar) {
        this.f38259a = cVar;
        this.f38260b = q3;
        this.c = aVar;
        this.f38261d = k;
        this.f38262e = lVar;
    }

    @Override // p051dc.a
    public final Object invoke() {
        z zVar = (z) this.f38259a.c;
        InterfaceC1966g interfaceC1966gA = this.f38261d.a();
        return zVar.a0(this.f38260b, a.a(a.a(this.c, null, false, null, interfaceC1966gA != null ? interfaceC1966gA.l() : null, 31), null, this.f38262e.d(), null, null, 59));
    }
}

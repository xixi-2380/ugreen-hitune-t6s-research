package uc;

import java.util.Map;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.l;
import kotlin.reflect.y;
import p152lc.n;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class j extends b {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ y[] f37858g;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final kotlin.reflect.jvm.internal.impl.storage.i f37859f;

    static {
        l lVar = k.f33897a;
        f37858g = new y[]{lVar.h(new PropertyReference1Impl(lVar.b(j.class), "allValueArguments", "getAllValueArguments()Ljava/util/Map;"))};
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.e annotation, U2.a c) {
        super(c, annotation, n.f35744t);
        kotlin.jvm.internal.h.g(annotation, "annotation");
        kotlin.jvm.internal.h.g(c, "c");
        kotlin.reflect.jvm.internal.impl.storage.n nVar = ((p266vc.a) c.f5075b).f37968a;
        Hc.d dVar = new Hc.d(this, 28);
        kotlin.reflect.jvm.internal.impl.storage.k kVar = (kotlin.reflect.jvm.internal.impl.storage.k) nVar;
        kVar.getClass();
        this.f37859f = new kotlin.reflect.jvm.internal.impl.storage.i(kVar, dVar);
    }

    @Override // uc.b, p177nc.b
    public final Map a() {
        return (Map) ve.a.G(this.f37859f, f37858g[0]);
    }
}

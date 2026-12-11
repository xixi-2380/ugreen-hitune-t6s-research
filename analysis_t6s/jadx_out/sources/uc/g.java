package uc;

import java.util.Map;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.l;
import kotlin.reflect.y;
import p152lc.n;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class g extends b {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ y[] f37852g;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final kotlin.reflect.jvm.internal.impl.storage.i f37853f;

    static {
        l lVar = k.f33897a;
        f37852g = new y[]{lVar.h(new PropertyReference1Impl(lVar.b(g.class), "allValueArguments", "getAllValueArguments()Ljava/util/Map;"))};
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.e eVar, U2.a c) {
        super(c, eVar, n.f35737m);
        kotlin.jvm.internal.h.g(c, "c");
        kotlin.reflect.jvm.internal.impl.storage.k kVar = (kotlin.reflect.jvm.internal.impl.storage.k) ((p266vc.a) c.f5075b).f37968a;
        kVar.getClass();
        this.f37853f = new kotlin.reflect.jvm.internal.impl.storage.i(kVar, f.f37851a);
    }

    @Override // uc.b, p177nc.b
    public final Map a() {
        return (Map) ve.a.G(this.f37853f, f37852g[0]);
    }
}

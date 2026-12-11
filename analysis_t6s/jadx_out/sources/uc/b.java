package uc;

import java.util.Map;
import kotlin.collections.E;
import kotlin.collections.s;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.l;
import kotlin.reflect.jvm.internal.impl.descriptors.M;
import kotlin.reflect.jvm.internal.impl.storage.n;
import kotlin.reflect.jvm.internal.impl.types.A;
import kotlin.reflect.jvm.internal.impl.types.AbstractC2037w;
import kotlin.reflect.y;
import p129jc.C1905b;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public class b implements kotlin.reflect.jvm.internal.impl.load.java.descriptors.g {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ y[] f37841e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final kotlin.reflect.jvm.internal.impl.name.c f37842a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final M f37843b;
    public final kotlin.reflect.jvm.internal.impl.storage.i c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final yc.a f37844d;

    static {
        l lVar = k.f33897a;
        f37841e = new y[]{lVar.h(new PropertyReference1Impl(lVar.b(b.class), "type", "getType()Lorg/jetbrains/kotlin/types/SimpleType;"))};
    }

    public b(U2.a c, kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.e eVar, kotlin.reflect.jvm.internal.impl.name.c fqName) {
        kotlin.jvm.internal.h.g(c, "c");
        p266vc.a aVar = (p266vc.a) c.f5075b;
        kotlin.jvm.internal.h.g(fqName, "fqName");
        this.f37842a = fqName;
        this.f37843b = eVar != null ? aVar.j.c(eVar) : M.f34062q1;
        n nVar = aVar.f37968a;
        C1905b c1905b = new C1905b(15, c, this);
        kotlin.reflect.jvm.internal.impl.storage.k kVar = (kotlin.reflect.jvm.internal.impl.storage.k) nVar;
        kVar.getClass();
        this.c = new kotlin.reflect.jvm.internal.impl.storage.i(kVar, c1905b);
        this.f37844d = eVar != null ? (yc.a) s.D0(eVar.b()) : null;
    }

    @Override // p177nc.b
    public Map a() {
        return E.J();
    }

    @Override // p177nc.b
    public final M b() {
        return this.f37843b;
    }

    @Override // p177nc.b
    public final kotlin.reflect.jvm.internal.impl.name.c c() {
        return this.f37842a;
    }

    @Override // p177nc.b
    public final AbstractC2037w getType() {
        return (A) ve.a.G(this.c, f37841e[0]);
    }
}

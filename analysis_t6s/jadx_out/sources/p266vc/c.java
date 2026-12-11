package p266vc;

import Gc.o;
import U2.a;
import java.util.Iterator;
import kotlin.collections.p;
import kotlin.collections.s;
import kotlin.jvm.internal.h;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.e;
import kotlin.reflect.jvm.internal.impl.storage.j;
import kotlin.reflect.jvm.internal.impl.storage.k;
import kotlin.sequences.f;
import kotlin.sequences.m;
import kotlin.sequences.q;
import p152lc.n;
import p177nc.g;
import yc.b;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class c implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f37989a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b f37990b;
    public final boolean c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final j f37991d;

    public c(a c, b annotationOwner, boolean z10) {
        h.g(c, "c");
        h.g(annotationOwner, "annotationOwner");
        this.f37989a = c;
        this.f37990b = annotationOwner;
        this.c = z10;
        this.f37991d = ((k) ((a) c.f5075b).f37968a).d(new o(this, 22));
    }

    @Override // p177nc.g
    public final p177nc.b c(kotlin.reflect.jvm.internal.impl.name.c fqName) {
        p177nc.b bVar;
        h.g(fqName, "fqName");
        b bVar2 = this.f37990b;
        e eVarA = bVar2.a(fqName);
        if (eVarA != null && (bVar = (p177nc.b) this.f37991d.invoke(eVarA)) != null) {
            return bVar;
        }
        kotlin.reflect.jvm.internal.impl.name.h hVar = uc.c.f37845a;
        return uc.c.a(fqName, bVar2, this.f37989a);
    }

    @Override // p177nc.g
    public final boolean isEmpty() {
        return this.f37990b.getAnnotations().isEmpty();
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        b bVar = this.f37990b;
        q qVarA0 = m.a0(s.u0(bVar.getAnnotations()), this.f37991d);
        kotlin.reflect.jvm.internal.impl.name.h hVar = uc.c.f37845a;
        return new f(m.U(m.X(p.b0(new kotlin.sequences.j[]{qVarA0, p.b0(new Object[]{uc.c.a(n.f35737m, bVar, this.f37989a)})})), new com.ugreen.rnmodule.ear.controller.e(11)));
    }

    @Override // p177nc.g
    public final boolean m(kotlin.reflect.jvm.internal.impl.name.c cVar) {
        return com.facebook.imagepipeline.nativecode.b.G(this, cVar);
    }
}

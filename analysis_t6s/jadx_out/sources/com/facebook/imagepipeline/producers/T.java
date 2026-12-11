package com.facebook.imagepipeline.producers;

import com.facebook.common.internal.ImmutableMap;
import java.util.Map;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class T extends AbstractC1095t {
    public final W c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final V f20122d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.facebook.imagepipeline.request.d f20123e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f20124f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public p276x2.b f20125g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f20126h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f20127i;
    public boolean j;
    public final /* synthetic */ C1097v k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public T(C1097v c1097v, InterfaceC1088l interfaceC1088l, W w, com.facebook.imagepipeline.request.d dVar, V v3) {
        super(interfaceC1088l);
        this.k = c1097v;
        this.f20125g = null;
        this.f20126h = 0;
        this.f20127i = false;
        this.j = false;
        this.c = w;
        this.f20123e = dVar;
        this.f20122d = v3;
        ((C1081e) v3).a(new C1093q(this, 6));
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static void m(T t3, p276x2.b bVar, int i3) throws Throwable {
        com.facebook.imagepipeline.request.d dVar = t3.f20123e;
        V v3 = t3.f20122d;
        W w = t3.c;
        if (!p276x2.b.v(bVar)) {
            throw new IllegalArgumentException();
        }
        if (!(((Z2.b) bVar.n()) instanceof Z2.c)) {
            t3.o(bVar, i3);
            return;
        }
        w.c(v3, "PostprocessorProducer");
        p276x2.c cVar = null;
        Map mapOf = null;
        try {
            try {
                p276x2.c cVarP = t3.p((Z2.b) bVar.n());
                try {
                    if (w.e(v3, "PostprocessorProducer")) {
                        mapOf = ImmutableMap.of("Postprocessor", dVar.getName());
                    }
                    w.i(v3, "PostprocessorProducer", mapOf);
                    t3.o(cVarP, i3);
                    p276x2.b.m(cVarP);
                } catch (Throwable th) {
                    th = th;
                    cVar = cVarP;
                    p276x2.b.m(cVar);
                    throw th;
                }
            } catch (Exception e10) {
                w.k(v3, "PostprocessorProducer", e10, !w.e(v3, "PostprocessorProducer") ? null : ImmutableMap.of("Postprocessor", dVar.getName()));
                if (t3.n()) {
                    ((AbstractC1079c) t3.f20198b).e(e10);
                    return;
                }
                return;
                p276x2.b.m(cVar);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    @Override // com.facebook.imagepipeline.producers.AbstractC1095t, com.facebook.imagepipeline.producers.AbstractC1079c
    public final void d() {
        if (n()) {
            ((AbstractC1079c) this.f20198b).c();
        }
    }

    @Override // com.facebook.imagepipeline.producers.AbstractC1095t, com.facebook.imagepipeline.producers.AbstractC1079c
    public final void f(Throwable th) {
        if (n()) {
            ((AbstractC1079c) this.f20198b).e(th);
        }
    }

    @Override // com.facebook.imagepipeline.producers.AbstractC1079c
    public final void h(int i3, Object obj) {
        p276x2.b bVar = (p276x2.b) obj;
        if (!p276x2.b.v(bVar)) {
            if (AbstractC1079c.a(i3)) {
                o(null, i3);
                return;
            }
            return;
        }
        synchronized (this) {
            try {
                if (this.f20124f) {
                    return;
                }
                p276x2.b bVar2 = this.f20125g;
                this.f20125g = p276x2.b.l(bVar);
                this.f20126h = i3;
                this.f20127i = true;
                boolean zQ = q();
                p276x2.b.m(bVar2);
                if (zQ) {
                    ((Executor) this.k.f20204d).execute(new C(this, 2));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean n() {
        synchronized (this) {
            try {
                if (this.f20124f) {
                    return false;
                }
                p276x2.b bVar = this.f20125g;
                this.f20125g = null;
                this.f20124f = true;
                p276x2.b.m(bVar);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0010  */
    public final void o(p276x2.b bVar, int i3) {
        boolean z10;
        boolean zA = AbstractC1079c.a(i3);
        if (zA) {
            if (zA) {
                return;
            } else {
                return;
            }
        }
        synchronized (this) {
            z10 = this.f20124f;
        }
        if (z10) {
            if (zA || !n()) {
                return;
            }
        }
        ((AbstractC1079c) this.f20198b).g(i3, bVar);
    }

    public final p276x2.c p(Z2.b bVar) {
        Z2.b bVar2 = (Z2.c) bVar;
        Z2.e eVar = (Z2.e) bVar2;
        p276x2.b bVarProcess = this.f20123e.process(eVar.f6481e, (S2.b) this.k.c);
        int i3 = eVar.f6483g;
        int i10 = eVar.f6484h;
        try {
            Z2.k kVarU = bVar.U();
            int i11 = Z2.e.f6479i;
            Z2.e eVar2 = new Z2.e(bVarProcess, kVarU, i3, i10);
            eVar2.a(((Z2.a) bVar2).f6477a);
            p276x2.c cVarW = p276x2.b.w(eVar2);
            bVarProcess.close();
            return cVarW;
        } catch (Throwable th) {
            p276x2.b.m(bVarProcess);
            throw th;
        }
    }

    public final synchronized boolean q() {
        if (this.f20124f || !this.f20127i || this.j || !p276x2.b.v(this.f20125g)) {
            return false;
        }
        this.j = true;
        return true;
    }
}

package kotlin.reflect.jvm.internal;

import kotlin.reflect.jvm.internal.impl.load.kotlin.header.KotlinClassHeader$Kind;

/* JADX INFO: loaded from: classes5.dex */
public final class O implements p051dc.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f33940a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Q f33941b;
    public final P c;

    public O(P p3, Q q3) {
        this.c = p3;
        this.f33941b = q3;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x003f  */
    @Override // p051dc.a
    public final Object invoke() {
        String str;
        switch (this.f33940a) {
            case 0:
                t0 t0Var = this.c.c;
                kotlin.reflect.y yVar = P.f33942g[0];
                p224rc.b bVar = (p224rc.b) t0Var.invoke();
                if (bVar != null) {
                    Ac.b bVar2 = bVar.f37534b;
                    str = bVar2.f155f;
                    if (bVar2.f151a != KotlinClassHeader$Kind.MULTIFILE_CLASS_PART) {
                        str = null;
                    }
                } else {
                    str = null;
                }
                if (str == null || str.length() <= 0) {
                    return null;
                }
                return this.f33941b.f33946b.getClassLoader().loadClass(kotlin.text.x.r0('/', str, '.'));
            default:
                t0 t0Var2 = this.c.f33943d;
                kotlin.reflect.y yVar2 = P.f33942g[1];
                Object objInvoke = t0Var2.invoke();
                kotlin.jvm.internal.h.f(objInvoke, "getValue(...)");
                return this.f33941b.i((Lc.n) objInvoke, KDeclarationContainerImpl$MemberBelonginess.DECLARED);
        }
    }

    public O(Q q3, P p3) {
        this.f33941b = q3;
        this.c = p3;
    }
}

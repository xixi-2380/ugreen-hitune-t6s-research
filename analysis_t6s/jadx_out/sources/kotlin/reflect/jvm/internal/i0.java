package kotlin.reflect.jvm.internal;

/* JADX INFO: loaded from: classes5.dex */
public final class i0 implements p051dc.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f33993a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final j0 f33994b;

    public /* synthetic */ i0(j0 j0Var, int i3) {
        this.f33993a = i3;
        this.f33994b = j0Var;
    }

    @Override // p051dc.a
    public final Object invoke() {
        switch (this.f33993a) {
            case 0:
                j0 j0Var = this.f33994b;
                p201pc.I setter = j0Var.l().g().getSetter();
                return setter == null ? Gc.p.g(j0Var.l().g(), p177nc.f.f36174a) : setter;
            default:
                return com.th3rdwave.safeareacontext.g.b(this.f33994b, false);
        }
    }
}

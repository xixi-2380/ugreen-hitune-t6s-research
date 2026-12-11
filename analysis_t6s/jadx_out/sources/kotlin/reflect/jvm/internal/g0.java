package kotlin.reflect.jvm.internal;

/* JADX INFO: loaded from: classes5.dex */
public final class g0 implements p051dc.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f33985a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final h0 f33986b;

    public /* synthetic */ g0(h0 h0Var, int i3) {
        this.f33985a = i3;
        this.f33986b = h0Var;
    }

    @Override // p051dc.a
    public final Object invoke() {
        switch (this.f33985a) {
            case 0:
                h0 h0Var = this.f33986b;
                p201pc.H getter = h0Var.l().g().getGetter();
                return getter == null ? Gc.p.f(h0Var.l().g(), p177nc.f.f36174a) : getter;
            default:
                return com.th3rdwave.safeareacontext.g.b(this.f33986b, true);
        }
    }
}

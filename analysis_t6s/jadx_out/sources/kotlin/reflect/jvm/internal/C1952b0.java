package kotlin.reflect.jvm.internal;

/* JADX INFO: renamed from: kotlin.reflect.jvm.internal.b0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final class C1952b0 implements p051dc.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f33973a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d0 f33974b;

    public /* synthetic */ C1952b0(d0 d0Var, int i3) {
        this.f33973a = i3;
        this.f33974b = d0Var;
    }

    @Override // p051dc.a
    public final Object invoke() {
        switch (this.f33973a) {
            case 0:
                return new c0(this.f33974b);
            default:
                return this.f33974b.k();
        }
    }
}

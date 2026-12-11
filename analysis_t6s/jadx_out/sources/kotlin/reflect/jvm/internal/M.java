package kotlin.reflect.jvm.internal;

/* JADX INFO: loaded from: classes5.dex */
public final class M implements p051dc.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f33936a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Q f33937b;

    public /* synthetic */ M(Q q3, int i3) {
        this.f33936a = i3;
        this.f33937b = q3;
    }

    @Override // p051dc.a
    public final Object invoke() {
        switch (this.f33936a) {
            case 0:
                return new P(this.f33937b);
            default:
                return Q3.l.p(this.f33937b.f33946b);
        }
    }
}

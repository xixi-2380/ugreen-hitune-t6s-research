package kotlin.reflect.jvm.internal;

/* JADX INFO: loaded from: classes5.dex */
public final class V implements p051dc.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f33956a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final X f33957b;

    public /* synthetic */ V(X x, int i3) {
        this.f33956a = i3;
        this.f33957b = x;
    }

    @Override // p051dc.a
    public final Object invoke() {
        switch (this.f33956a) {
            case 0:
                return new W(this.f33957b);
            default:
                X x = this.f33957b;
                return x.l(x.k(), null, null);
        }
    }
}

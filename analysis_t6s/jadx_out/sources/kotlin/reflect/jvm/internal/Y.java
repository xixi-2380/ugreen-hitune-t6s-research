package kotlin.reflect.jvm.internal;

/* JADX INFO: loaded from: classes5.dex */
public final class Y implements p051dc.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f33960a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C1950a0 f33961b;

    public /* synthetic */ Y(C1950a0 c1950a0, int i3) {
        this.f33960a = i3;
        this.f33961b = c1950a0;
    }

    @Override // p051dc.a
    public final Object invoke() {
        switch (this.f33960a) {
            case 0:
                return new Z(this.f33961b);
            default:
                return this.f33961b.k();
        }
    }
}

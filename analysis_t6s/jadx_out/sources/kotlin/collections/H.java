package kotlin.collections;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class H extends AbstractC1932b {
    public int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f33833d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ I f33834e;

    public H(I i3) {
        this.f33834e = i3;
        this.c = i3.size();
        this.f33833d = i3.c;
    }

    @Override // kotlin.collections.AbstractC1932b
    public final void a() {
        int i3 = this.c;
        if (i3 == 0) {
            this.f33838a = 2;
            return;
        }
        I i10 = this.f33834e;
        Object[] objArr = i10.f33835a;
        int i11 = this.f33833d;
        this.f33839b = objArr[i11];
        this.f33838a = 1;
        this.f33833d = (i11 + 1) % i10.f33836b;
        this.c = i3 - 1;
    }
}

package A;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class q extends p {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f39d;

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f39d) {
            case 0:
                int i3 = this.c;
                this.c = i3 + 2;
                Object[] objArr = this.f37a;
                return new a(0, objArr[i3], objArr[i3 + 1]);
            case 1:
                int i10 = this.c;
                this.c = i10 + 2;
                return this.f37a[i10];
            default:
                int i11 = this.c;
                this.c = i11 + 2;
                return this.f37a[i11 + 1];
        }
    }
}

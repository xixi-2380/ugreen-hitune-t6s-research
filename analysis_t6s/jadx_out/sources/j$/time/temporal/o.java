package j$.time.temporal;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class o implements n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f33384a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f33385b;

    public /* synthetic */ o(int i3, int i10) {
        this.f33384a = i10;
        this.f33385b = i3;
    }

    @Override // j$.time.temporal.n
    public final m f(m mVar) {
        switch (this.f33384a) {
            case 0:
                int iH = mVar.h(a.DAY_OF_WEEK);
                int i3 = this.f33385b;
                if (iH == i3) {
                    return mVar;
                }
                int i10 = iH - i3;
                return mVar.b(i10 >= 0 ? 7 - i10 : -i10, b.DAYS);
            default:
                int iH2 = mVar.h(a.DAY_OF_WEEK);
                int i11 = this.f33385b;
                if (iH2 == i11) {
                    return mVar;
                }
                int i12 = i11 - iH2;
                return mVar.c(i12 >= 0 ? 7 - i12 : -i12, b.DAYS);
        }
    }
}

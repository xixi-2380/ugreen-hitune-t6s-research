package E5;

import com.jieli.jl_fatfs.FatFileSystem;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class e implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1310a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ FatFileSystem f1311b;

    public /* synthetic */ e(FatFileSystem fatFileSystem, int i3) {
        this.f1310a = i3;
        this.f1311b = fatFileSystem;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f1310a) {
            case 0:
                this.f1311b.g();
                break;
            case 1:
                this.f1311b.f();
                break;
            case 2:
                this.f1311b.h();
                break;
            default:
                this.f1311b.e();
                break;
        }
    }
}

package E5;

import com.jieli.jl_fatfs.FatFileSystem;
import com.jieli.jl_fatfs.interfaces.OnFatFsOpResultListener;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class g implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1314a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ FatFileSystem f1315b;
    public final /* synthetic */ String c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ OnFatFsOpResultListener f1316d;

    public /* synthetic */ g(FatFileSystem fatFileSystem, String str, OnFatFsOpResultListener onFatFsOpResultListener, int i3) {
        this.f1314a = i3;
        this.f1315b = fatFileSystem;
        this.c = str;
        this.f1316d = onFatFsOpResultListener;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f1314a) {
            case 0:
                this.f1315b.c(this.c, this.f1316d);
                break;
            case 1:
                this.f1315b.a(this.c, this.f1316d);
                break;
            default:
                this.f1315b.b(this.c, this.f1316d);
                break;
        }
    }
}

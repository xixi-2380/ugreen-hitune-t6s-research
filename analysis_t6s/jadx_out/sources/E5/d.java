package E5;

import com.jieli.jl_fatfs.FatFileSystem;
import com.jieli.jl_fatfs.interfaces.OnFatFsOpResultListener;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class d implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1308a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ FatFileSystem f1309b;
    public final /* synthetic */ OnFatFsOpResultListener c;

    public /* synthetic */ d(FatFileSystem fatFileSystem, OnFatFsOpResultListener onFatFsOpResultListener, int i3) {
        this.f1308a = i3;
        this.f1309b = fatFileSystem;
        this.c = onFatFsOpResultListener;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f1308a) {
            case 0:
                this.f1309b.b(this.c);
                break;
            default:
                this.f1309b.a(this.c);
                break;
        }
    }
}

package E5;

import com.jieli.jl_fatfs.FatFileSystem;
import com.jieli.jl_fatfs.interfaces.OnFatFsOpResultListener;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class i implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1319a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ OnFatFsOpResultListener f1320b;
    public final /* synthetic */ byte[] c;

    public /* synthetic */ i(OnFatFsOpResultListener onFatFsOpResultListener, byte[] bArr, int i3) {
        this.f1319a = i3;
        this.f1320b = onFatFsOpResultListener;
        this.c = bArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f1319a) {
            case 0:
                this.f1320b.onResult(this.c);
                break;
            default:
                FatFileSystem.b(this.f1320b, this.c);
                break;
        }
    }
}

package E5;

import com.jieli.jl_fatfs.FatFileSystem;
import com.jieli.jl_fatfs.interfaces.OnFatFileProgressListener;
import com.jieli.lib.gif.GifConverter;
import com.jieli.lib.gif.model.GifConvertResult;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1304a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f1305b;
    public final /* synthetic */ String c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f1306d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f1307e;

    public /* synthetic */ c(FatFileSystem fatFileSystem, boolean z10, String str, OnFatFileProgressListener onFatFileProgressListener) {
        this.f1306d = fatFileSystem;
        this.f1305b = z10;
        this.c = str;
        this.f1307e = onFatFileProgressListener;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f1304a) {
            case 0:
                ((FatFileSystem) this.f1306d).a(this.f1305b, this.c, (OnFatFileProgressListener) this.f1307e);
                break;
            default:
                GifConverter.a((GifConverter.ResultCallback) this.f1306d, this.f1305b, (GifConvertResult) this.f1307e, this.c);
                break;
        }
    }

    public /* synthetic */ c(GifConverter.ResultCallback resultCallback, boolean z10, GifConvertResult gifConvertResult, String str) {
        this.f1306d = resultCallback;
        this.f1305b = z10;
        this.f1307e = gifConvertResult;
        this.c = str;
    }
}

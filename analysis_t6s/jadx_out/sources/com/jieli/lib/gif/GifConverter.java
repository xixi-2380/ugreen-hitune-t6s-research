package com.jieli.lib.gif;

import B4.RunnableC0163c;
import E5.c;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import com.jieli.lib.gif.GifConverter;
import com.jieli.lib.gif.model.GifBin;
import com.jieli.lib.gif.model.GifConvertResult;
import java.io.FileOutputStream;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class GifConverter {
    public static final int CHIP_701N = 0;
    public static final int CHIP_707N = 1;
    public static final int MODE_HIGH_COMPRESSION_RATE = 2;
    public static final int MODE_LOW_COMPRESSION_RATE = 0;
    public static final int MODE_MEDIUM_COMPRESSION_RATE = 1;
    public static final int MODE_UNKNOWN = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String f23584d = "GifConverter";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final GifConverter f23585e = new GifConverter();
    public static boolean isLog = false;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ExecutorService f23586a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile boolean f23587b = false;
    public final Handler c = new Handler(Looper.getMainLooper());

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public interface ResultCallback<T> {
        void onError(int i3, String str);

        void onSuccess(T t3);
    }

    static {
        try {
            System.loadLibrary("jl_gif");
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    public GifConverter() {
        Locale locale = Locale.ENGLISH;
        a("[Init] >>> Library name = " + getLibVersionName() + "(" + getLibVersionCode() + ")");
        StringBuilder sb2 = new StringBuilder("[Init] >>> ");
        sb2.append(this);
        a(sb2.toString());
    }

    public static /* synthetic */ void b(ResultCallback resultCallback, GifConvertResult gifConvertResult) {
        if (resultCallback != null) {
            resultCallback.onError(gifConvertResult.getCode(), gifConvertResult.getMessage());
        }
    }

    public static GifConverter getInstance() {
        return f23585e;
    }

    public static int getLibVersionCode() {
        return 42;
    }

    public static String getLibVersionName() {
        return BuildConfig.VERSION_NAME;
    }

    public GifConvertResult gif2Bin(String str, int i3) {
        return gif2Bin(str, i3, 0);
    }

    public void gif2BinAsync(String str, int i3, ResultCallback<GifBin> resultCallback) {
        gif2BinAsync(str, null, i3, resultCallback);
    }

    public native GifConvertResult gifConvert(String str, int i3, int i10, boolean z10);

    public boolean isConverting() {
        return this.f23587b;
    }

    public final /* synthetic */ void a(String str, int i3, int i10, boolean z10, String str2, final ResultCallback resultCallback) {
        final GifConvertResult gifConvertResultGif2Bin = gif2Bin(str, i3, i10, z10);
        a("[gif2BinAsync] >>> result : " + gifConvertResultGif2Bin);
        if (str2 == null || str2.isEmpty()) {
            final int i11 = 1;
            this.c.post(new Runnable() { // from class: H5.a
                @Override // java.lang.Runnable
                public final void run() {
                    switch (i11) {
                        case 0:
                            GifConverter.b(resultCallback, gifConvertResultGif2Bin);
                            break;
                        default:
                            GifConverter.a(resultCallback, gifConvertResultGif2Bin);
                            break;
                    }
                }
            });
        } else if (gifConvertResultGif2Bin.isSuccess()) {
            this.c.post(new c(resultCallback, a(gifConvertResultGif2Bin.getGifBin().getData(), str2), gifConvertResultGif2Bin, str2));
        } else {
            final int i12 = 0;
            this.c.post(new Runnable() { // from class: H5.a
                @Override // java.lang.Runnable
                public final void run() {
                    switch (i12) {
                        case 0:
                            GifConverter.b(resultCallback, gifConvertResultGif2Bin);
                            break;
                        default:
                            GifConverter.a(resultCallback, gifConvertResultGif2Bin);
                            break;
                    }
                }
            });
        }
    }

    public GifConvertResult gif2Bin(String str, int i3, int i10) {
        return gif2Bin(str, i3, i10, true);
    }

    public void gif2BinAsync(String str, String str2, int i3, ResultCallback<GifBin> resultCallback) {
        gif2BinAsync(str, str2, i3, 0, resultCallback);
    }

    public GifConvertResult gif2Bin(String str, int i3, int i10, boolean z10) {
        if (this.f23587b) {
            return new GifConvertResult().setCode(302).setMessage(GifError.getErrDesc(302));
        }
        this.f23587b = true;
        if (i3 >= 0 && i3 <= 2) {
            GifConvertResult gifConvertResultGifConvert = gifConvert(str, i3, i10, z10);
            this.f23587b = false;
            a("[gif2Bin] >>> result : " + gifConvertResultGifConvert);
            return gifConvertResultGifConvert;
        }
        return new GifConvertResult().setCode(301).setMessage("Mode is invalid. mode = " + i3);
    }

    public void gif2BinAsync(String str, String str2, int i3, int i10, ResultCallback<GifBin> resultCallback) {
        gif2BinAsync(str, str2, i3, i10, true, resultCallback);
    }

    public void gif2BinAsync(final String str, final String str2, final int i3, final int i10, final boolean z10, final ResultCallback<GifBin> resultCallback) {
        if (this.f23587b) {
            if (resultCallback != null) {
                this.c.post(new RunnableC0163c(resultCallback, 8));
            }
        } else {
            ExecutorService executorService = this.f23586a;
            if (executorService == null || executorService.isShutdown()) {
                this.f23586a = Executors.newSingleThreadExecutor();
            }
            this.f23586a.submit(new Runnable() { // from class: H5.b
                @Override // java.lang.Runnable
                public final void run() {
                    this.f2451a.a(str, i3, i10, z10, str2, resultCallback);
                }
            });
        }
    }

    public static /* synthetic */ void a(ResultCallback resultCallback, GifConvertResult gifConvertResult) {
        if (resultCallback != null) {
            if (gifConvertResult.isSuccess()) {
                resultCallback.onSuccess(gifConvertResult.getGifBin());
            } else {
                resultCallback.onError(gifConvertResult.getCode(), gifConvertResult.getMessage());
            }
        }
    }

    public static /* synthetic */ void a(ResultCallback resultCallback, boolean z10, GifConvertResult gifConvertResult, String str) {
        if (resultCallback != null) {
            if (z10) {
                resultCallback.onSuccess(gifConvertResult.getGifBin().setPath(str));
                return;
            }
            resultCallback.onError(303, "Failed to save output file. path = " + str);
        }
    }

    public final void a(String str) {
        if (!isLog || str == null || str.isEmpty()) {
            return;
        }
        Log.i(f23584d, str);
    }

    public final boolean a(byte[] bArr, String str) {
        if (bArr != null && bArr.length != 0 && str != null) {
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(str);
                fileOutputStream.write(bArr);
                fileOutputStream.close();
                return true;
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        }
        return false;
    }
}

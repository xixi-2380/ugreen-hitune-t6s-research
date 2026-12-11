package coil.decode;

import android.content.Context;
import android.graphics.Bitmap;
import coil.p039size.Scale;
import java.io.File;
import kotlin.NoWhenBranchMatchedException;
import okio.BufferedSource;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class w {
    public static final double a(int i3, int i10, int i11, int i12, Scale scale) {
        double d10 = ((double) i11) / ((double) i3);
        double d11 = ((double) i12) / ((double) i10);
        int i13 = g.f14217a[scale.ordinal()];
        if (i13 == 1) {
            return Math.max(d10, d11);
        }
        if (i13 == 2) {
            return Math.min(d10, d11);
        }
        throw new NoWhenBranchMatchedException();
    }

    public static final y b(BufferedSource bufferedSource, final Context context) {
        return new y(bufferedSource, new p051dc.a() { // from class: coil.decode.ImageSources$ImageSource$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // p051dc.a
            public final File invoke() {
                Context context2 = context;
                Bitmap.Config[] configArr = coil.util.k.f14464a;
                File cacheDir = context2.getCacheDir();
                if (cacheDir == null) {
                    throw new IllegalStateException("cacheDir == null");
                }
                cacheDir.mkdirs();
                return cacheDir;
            }
        }, null);
    }

    public static final y c(BufferedSource bufferedSource, final Context context, w wVar) {
        return new y(bufferedSource, new p051dc.a() { // from class: coil.decode.ImageSources$ImageSource$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // p051dc.a
            public final File invoke() {
                Context context2 = context;
                Bitmap.Config[] configArr = coil.util.k.f14464a;
                File cacheDir = context2.getCacheDir();
                if (cacheDir == null) {
                    throw new IllegalStateException("cacheDir == null");
                }
                cacheDir.mkdirs();
                return cacheDir;
            }
        }, wVar);
    }
}

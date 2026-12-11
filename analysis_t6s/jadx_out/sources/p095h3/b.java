package p095h3;

import I1.k;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Build;
import androidx.compose.foundation.text.o;
import androidx.core.util.e;
import com.ugreen.iot.ui.fragment.datamanager.j;
import java.io.InputStream;
import java.nio.ByteBuffer;
import kotlin.Lazy;
import kotlin.d;
import kotlin.jvm.internal.h;
import p167n.B;
import w2.a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Lazy f30781a = d.b(new j(22));

    public static final c a(InputStream inputStream) {
        if (inputStream == null) {
            throw new IllegalStateException("Required value was null.");
        }
        Lazy lazy = f30781a;
        ByteBuffer byteBufferAllocate = (ByteBuffer) ((e) lazy.getValue()).acquire();
        if (byteBufferAllocate == null) {
            k kVar = a.f38072a;
            byteBufferAllocate = ByteBuffer.allocate(16384);
            h.f(byteBufferAllocate, "allocate(...)");
        }
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        try {
            options.inTempStorage = byteBufferAllocate.array();
            BitmapFactory.decodeStream(inputStream, null, options);
            return new c(options.outWidth, options.outHeight, Build.VERSION.SDK_INT >= 26 ? options.outColorSpace : null);
        } finally {
            ((e) lazy.getValue()).release(byteBufferAllocate);
        }
    }

    public static final int b(Bitmap.Config config) {
        switch (config == null ? -1 : a.f30780a[config.ordinal()]) {
            case 1:
                return 4;
            case 2:
                return 1;
            case 3:
            case 4:
                return 2;
            case 5:
                return 8;
            case 6:
            case 7:
                return 4;
            default:
                throw new UnsupportedOperationException("The provided Bitmap.Config is not supported");
        }
    }

    public static final int c(int i3, int i10, Bitmap.Config config) {
        if (i3 <= 0) {
            throw new IllegalArgumentException(B.b(i3, "width must be > 0, width is: ").toString());
        }
        if (i10 <= 0) {
            throw new IllegalArgumentException(B.b(i10, "height must be > 0, height is: ").toString());
        }
        int iB = b(config);
        int i11 = i3 * i10 * iB;
        if (i11 > 0) {
            return i11;
        }
        throw new IllegalStateException(o.h(i10, iB, ", pixelSize: ", androidx.media3.common.d.l(i11, i3, "size must be > 0: size: ", ", width: ", ", height: ")).toString());
    }

    public static final int d(Bitmap bitmap) {
        if (bitmap == null) {
            return 0;
        }
        try {
            return bitmap.getAllocationByteCount();
        } catch (NullPointerException unused) {
            return bitmap.getByteCount();
        }
    }
}

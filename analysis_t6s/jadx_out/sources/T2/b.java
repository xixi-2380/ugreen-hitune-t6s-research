package T2;

import android.graphics.Bitmap;
import androidx.appcompat.widget.d1;
import p107i.J;
import p242t2.g;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class b {
    public static final b c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Bitmap.Config f4812a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Bitmap.Config f4813b;

    static {
        A3.a aVar = new A3.a(27, false);
        Bitmap.Config config = Bitmap.Config.ARGB_8888;
        aVar.f49b = config;
        aVar.c = config;
        c = new b(aVar);
    }

    public b(A3.a aVar) {
        this.f4812a = (Bitmap.Config) aVar.f49b;
        this.f4813b = (Bitmap.Config) aVar.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || b.class != obj.getClass()) {
            return false;
        }
        b bVar = (b) obj;
        return this.f4812a == bVar.f4812a && this.f4813b == bVar.f4813b;
    }

    public final int hashCode() {
        int iOrdinal = (this.f4812a.ordinal() - 552645669) * 31;
        Bitmap.Config config = this.f4813b;
        return (iOrdinal + (config != null ? config.ordinal() : 0)) * 29791;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ImageDecodeOptions{");
        J j = g.j(this);
        j.f(String.valueOf(100), "minDecodeIntervalMs");
        j.f(String.valueOf(Integer.MAX_VALUE), "maxDimensionPx");
        j.e("decodePreviewFrame", false);
        j.e("useLastFrameForPreview", false);
        j.e("useEncodedImageForPreview", false);
        j.e("decodeAllFrames", false);
        j.e("forceStaticImage", false);
        j.f(this.f4812a.name(), "bitmapConfigName");
        j.f(this.f4813b.name(), "animatedBitmapConfigName");
        j.f(null, "customImageDecoder");
        j.f(null, "bitmapTransformation");
        j.f(null, "colorSpace");
        return d1.p(j.toString(), "}", sb2);
    }
}

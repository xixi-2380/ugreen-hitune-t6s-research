package V1;

import N1.g;
import N1.h;
import android.graphics.Bitmap;
import android.graphics.ImageDecoder;
import android.os.Build;
import android.util.Log;
import com.bumptech.glide.load.ImageHeaderParser$ImageType;
import com.bumptech.glide.load.engine.A;
import com.bumptech.glide.load.resource.bitmap.C1041c;
import com.bumptech.glide.load.resource.bitmap.C1042d;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class b implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5275a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f5276b;

    public /* synthetic */ b(c cVar, int i3) {
        this.f5275a = i3;
        this.f5276b = cVar;
    }

    @Override // N1.h
    public final A a(Object obj, int i3, int i10, g gVar) {
        switch (this.f5275a) {
            case 0:
                return c.a(ImageDecoder.createSource((ByteBuffer) obj), i3, i10, gVar);
            case 1:
                return c.a(ImageDecoder.createSource(p071f2.a.b((InputStream) obj)), i3, i10, gVar);
            default:
                return c(C1041c.d(obj), i3, i10, gVar);
        }
    }

    @Override // N1.h
    public final boolean b(Object obj, g gVar) throws IOException {
        switch (this.f5275a) {
            case 0:
                ImageHeaderParser$ImageType imageHeaderParser$ImageTypeY = G2.a.y(((c) this.f5276b).f5277a, (ByteBuffer) obj);
                return imageHeaderParser$ImageTypeY == ImageHeaderParser$ImageType.ANIMATED_WEBP || (Build.VERSION.SDK_INT >= 31 && imageHeaderParser$ImageTypeY == ImageHeaderParser$ImageType.ANIMATED_AVIF);
            case 1:
                c cVar = (c) this.f5276b;
                ImageHeaderParser$ImageType imageHeaderParser$ImageTypeX = G2.a.x(cVar.f5277a, (InputStream) obj, cVar.f5278b);
                return imageHeaderParser$ImageTypeX == ImageHeaderParser$ImageType.ANIMATED_WEBP || (Build.VERSION.SDK_INT >= 31 && imageHeaderParser$ImageTypeX == ImageHeaderParser$ImageType.ANIMATED_AVIF);
            default:
                C1041c.d(obj);
                return true;
        }
    }

    public C1042d c(ImageDecoder.Source source, int i3, int i10, g gVar) throws IOException {
        Bitmap bitmapDecodeBitmap = ImageDecoder.decodeBitmap(source, new T1.b(i3, i10, gVar));
        if (Log.isLoggable("BitmapImageDecoder", 2)) {
            Log.v("BitmapImageDecoder", "Decoded [" + bitmapDecodeBitmap.getWidth() + "x" + bitmapDecodeBitmap.getHeight() + "] for [" + i3 + "x" + i10 + "]");
        }
        return new C1042d(bitmapDecodeBitmap, (p206q2.a) this.f5276b);
    }

    public b() {
        this.f5275a = 2;
        this.f5276b = new p206q2.a(13);
    }
}

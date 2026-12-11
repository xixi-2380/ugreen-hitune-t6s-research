package X1;

import android.util.Log;
import com.bumptech.glide.load.ImageHeaderParser$ImageType;
import com.bumptech.glide.load.engine.A;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class j implements N1.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f5633a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f5634b;
    public final com.bumptech.glide.load.engine.bitmap_recycle.f c;

    public j(ArrayList arrayList, a aVar, com.bumptech.glide.load.engine.bitmap_recycle.f fVar) {
        this.f5633a = arrayList;
        this.f5634b = aVar;
        this.c = fVar;
    }

    @Override // N1.h
    public final A a(Object obj, int i3, int i10, N1.g gVar) {
        byte[] byteArray;
        InputStream inputStream = (InputStream) obj;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(16384);
        try {
            byte[] bArr = new byte[16384];
            while (true) {
                int i11 = inputStream.read(bArr);
                if (i11 == -1) {
                    break;
                }
                byteArrayOutputStream.write(bArr, 0, i11);
            }
            byteArrayOutputStream.flush();
            byteArray = byteArrayOutputStream.toByteArray();
        } catch (IOException e10) {
            if (Log.isLoggable("StreamGifDecoder", 5)) {
                Log.w("StreamGifDecoder", "Error reading data from stream", e10);
            }
            byteArray = null;
        }
        if (byteArray == null) {
            return null;
        }
        return this.f5634b.a(ByteBuffer.wrap(byteArray), i3, i10, gVar);
    }

    @Override // N1.h
    public final boolean b(Object obj, N1.g gVar) {
        return !((Boolean) gVar.c(i.f5632b)).booleanValue() && G2.a.x(this.f5633a, (InputStream) obj, this.c) == ImageHeaderParser$ImageType.GIF;
    }
}

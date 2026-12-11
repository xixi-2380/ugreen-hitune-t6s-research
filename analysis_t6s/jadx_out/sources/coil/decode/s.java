package coil.decode;

import android.graphics.Bitmap;
import android.graphics.Movie;
import coil.transform.PixelOpacity;
import java.io.IOException;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.D;
import okio.BufferedSource;
import okio.Okio;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class s implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final v f14234a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final coil.request.m f14235b;

    public s(v vVar, coil.request.m mVar) {
        this.f14234a = vVar;
        this.f14235b = mVar;
    }

    @Override // coil.decode.i
    public final Object a(Continuation continuation) {
        return D.H(new p051dc.a() { // from class: coil.decode.GifDecoder$decode$2
            {
                super(0);
            }

            @Override // p051dc.a
            public final f invoke() throws IOException {
                Bitmap.Config config;
                this.this$0.getClass();
                BufferedSource bufferedSourceBuffer = Okio.buffer(new p(this.this$0.f14234a.l()));
                try {
                    Movie movieDecodeStream = Movie.decodeStream(bufferedSourceBuffer.inputStream());
                    bufferedSourceBuffer.close();
                    if (movieDecodeStream == null || movieDecodeStream.width() <= 0 || movieDecodeStream.height() <= 0) {
                        throw new IllegalStateException("Failed to decode GIF.");
                    }
                    if (movieDecodeStream.isOpaque() && this.this$0.f14235b.f14419g) {
                        config = Bitmap.Config.RGB_565;
                    } else {
                        config = coil.util.a.c(this.this$0.f14235b.f14415b) ? Bitmap.Config.ARGB_8888 : this.this$0.f14235b.f14415b;
                    }
                    p156m1.b bVar = new p156m1.b(movieDecodeStream, config, this.this$0.f14235b.f14417e);
                    if (this.this$0.f14235b.f14422l.f14427a.get("coil#repeat_count") != null) {
                        throw new ClassCastException();
                    }
                    bVar.f35848q = -1;
                    if (this.this$0.f14235b.f14422l.f14427a.get("coil#animation_start_callback") != null) {
                        throw new ClassCastException();
                    }
                    if (this.this$0.f14235b.f14422l.f14427a.get("coil#animation_end_callback") != null) {
                        throw new ClassCastException();
                    }
                    if (this.this$0.f14235b.f14422l.f14427a.get("coil#animated_transformation") != null) {
                        throw new ClassCastException();
                    }
                    bVar.f35849r = null;
                    bVar.f35850s = PixelOpacity.UNCHANGED;
                    bVar.f35851t = false;
                    bVar.invalidateSelf();
                    return new f(bVar, false);
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        R5.a.k(bufferedSourceBuffer, th);
                        throw th2;
                    }
                }
            }
        }, (ContinuationImpl) continuation);
    }
}

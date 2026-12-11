package coil.fetch;

import Z0.p;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.VectorDrawable;
import coil.decode.DataSource;
import coil.decode.w;
import coil.request.m;
import java.nio.ByteBuffer;
import kotlin.coroutines.Continuation;
import okio.Buffer;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class c implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14293a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final m f14294b;
    public final Object c;

    public /* synthetic */ c(Object obj, m mVar, int i3) {
        this.f14293a = i3;
        this.c = obj;
        this.f14294b = mVar;
    }

    @Override // coil.fetch.h
    public final Object a(Continuation continuation) {
        int i3 = this.f14293a;
        int i10 = 0;
        Object obj = this.c;
        m mVar = this.f14294b;
        switch (i3) {
            case 0:
                return new e(new BitmapDrawable(mVar.f14414a.getResources(), (Bitmap) obj), false, DataSource.MEMORY);
            case 1:
                ByteBuffer byteBuffer = (ByteBuffer) obj;
                try {
                    Buffer buffer = new Buffer();
                    buffer.write(byteBuffer);
                    return new l(w.b(buffer, mVar.f14414a), null, DataSource.MEMORY);
                } finally {
                    byteBuffer.position(0);
                }
            default:
                Drawable bitmapDrawable = (Drawable) obj;
                Bitmap.Config[] configArr = coil.util.k.f14464a;
                boolean z10 = (bitmapDrawable instanceof VectorDrawable) || (bitmapDrawable instanceof p);
                if (z10) {
                    bitmapDrawable = new BitmapDrawable(mVar.f14414a.getResources(), coil.util.f.b(bitmapDrawable, mVar.f14415b, mVar.f14416d, mVar.f14417e, mVar.f14418f));
                }
                return new e(bitmapDrawable, z10, DataSource.MEMORY);
        }
    }
}

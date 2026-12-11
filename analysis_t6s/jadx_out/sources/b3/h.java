package b3;

import android.graphics.Bitmap;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class h extends b implements e {
    public h(w2.c cVar, u uVar, s sVar) {
        super(cVar, uVar, sVar);
        cVar.getClass();
        sVar.getClass();
    }

    @Override // b3.b
    public final Object a(int i3) {
        return Bitmap.createBitmap(1, (int) Math.ceil(((double) i3) / 2.0d), Bitmap.Config.RGB_565);
    }

    @Override // b3.b
    public final void c(Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        bitmap.getClass();
        bitmap.recycle();
    }

    @Override // b3.b
    public final int f(Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        bitmap.getClass();
        return bitmap.getAllocationByteCount();
    }

    @Override // b3.b
    public final Object h(f fVar) {
        Bitmap bitmap = (Bitmap) super.h(fVar);
        if (bitmap != null) {
            bitmap.eraseColor(0);
        }
        return bitmap;
    }

    @Override // b3.b
    public final boolean j(Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        bitmap.getClass();
        return !bitmap.isRecycled() && bitmap.isMutable();
    }

    @Override // b3.b
    public final int e(int i3) {
        return i3;
    }

    @Override // b3.b
    public final int g(int i3) {
        return i3;
    }
}

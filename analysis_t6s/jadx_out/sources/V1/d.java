package V1;

import X1.h;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import com.bumptech.glide.l;
import com.bumptech.glide.load.engine.A;
import com.bumptech.glide.load.engine.x;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class d implements A, x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Drawable f5279a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f5280b;

    public d(Drawable drawable, int i3) {
        this.f5280b = i3;
        p071f2.f.c(drawable, "Argument must not be null");
        this.f5279a = drawable;
    }

    @Override // com.bumptech.glide.load.engine.A
    public final int a() {
        switch (this.f5280b) {
            case 0:
                Drawable drawable = this.f5279a;
                return Math.max(1, drawable.getIntrinsicHeight() * drawable.getIntrinsicWidth() * 4);
            default:
                h hVar = (h) ((X1.d) this.f5279a).f5603a.f5602b;
                M1.d dVar = hVar.f5618a;
                return (dVar.j.length * 4) + dVar.f3300d.limit() + dVar.f3305i.length + hVar.f5628n;
        }
    }

    @Override // com.bumptech.glide.load.engine.A
    public final Class c() {
        switch (this.f5280b) {
            case 0:
                return this.f5279a.getClass();
            default:
                return X1.d.class;
        }
    }

    @Override // com.bumptech.glide.load.engine.A
    public final Object get() {
        Drawable drawable = this.f5279a;
        Drawable.ConstantState constantState = drawable.getConstantState();
        return constantState == null ? drawable : constantState.newDrawable();
    }

    @Override // com.bumptech.glide.load.engine.x
    public void initialize() {
        switch (this.f5280b) {
            case 1:
                ((h) ((X1.d) this.f5279a).f5603a.f5602b).f5626l.prepareToDraw();
                break;
            default:
                Drawable drawable = this.f5279a;
                if (drawable instanceof BitmapDrawable) {
                    ((BitmapDrawable) drawable).getBitmap().prepareToDraw();
                } else if (drawable instanceof X1.d) {
                    ((h) ((X1.d) drawable).f5603a.f5602b).f5626l.prepareToDraw();
                }
                break;
        }
    }

    @Override // com.bumptech.glide.load.engine.A
    public final void recycle() {
        com.bumptech.glide.load.engine.bitmap_recycle.f fVar;
        com.bumptech.glide.load.engine.bitmap_recycle.f fVar2;
        com.bumptech.glide.load.engine.bitmap_recycle.f fVar3;
        switch (this.f5280b) {
            case 0:
                break;
            default:
                X1.d dVar = (X1.d) this.f5279a;
                dVar.stop();
                dVar.f5605d = true;
                h hVar = (h) dVar.f5603a.f5602b;
                l lVar = hVar.f5620d;
                hVar.c.clear();
                Bitmap bitmap = hVar.f5626l;
                if (bitmap != null) {
                    hVar.f5621e.e(bitmap);
                    hVar.f5626l = null;
                }
                hVar.f5622f = false;
                X1.f fVar4 = hVar.f5625i;
                if (fVar4 != null) {
                    lVar.f(fVar4);
                    hVar.f5625i = null;
                }
                X1.f fVar5 = hVar.k;
                if (fVar5 != null) {
                    lVar.f(fVar5);
                    hVar.k = null;
                }
                X1.f fVar6 = hVar.f5627m;
                if (fVar6 != null) {
                    lVar.f(fVar6);
                    hVar.f5627m = null;
                }
                M1.d dVar2 = hVar.f5618a;
                X1.b bVar = dVar2.c;
                dVar2.f3306l = null;
                byte[] bArr = dVar2.f3305i;
                if (bArr != null && (fVar3 = (com.bumptech.glide.load.engine.bitmap_recycle.f) bVar.c) != null) {
                    fVar3.i(bArr);
                }
                int[] iArr = dVar2.j;
                if (iArr != null && (fVar2 = (com.bumptech.glide.load.engine.bitmap_recycle.f) bVar.c) != null) {
                    fVar2.i(iArr);
                }
                Bitmap bitmap2 = dVar2.f3307m;
                if (bitmap2 != null) {
                    ((com.bumptech.glide.load.engine.bitmap_recycle.a) bVar.f5600b).e(bitmap2);
                }
                dVar2.f3307m = null;
                dVar2.f3300d = null;
                dVar2.f3313s = null;
                byte[] bArr2 = dVar2.f3301e;
                if (bArr2 != null && (fVar = (com.bumptech.glide.load.engine.bitmap_recycle.f) bVar.c) != null) {
                    fVar.i(bArr2);
                }
                hVar.j = true;
                break;
        }
    }

    private final void b() {
    }
}

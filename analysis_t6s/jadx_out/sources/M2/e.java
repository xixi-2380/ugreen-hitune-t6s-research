package M2;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Paint;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.NinePatchDrawable;
import com.facebook.drawee.drawable.f;
import com.facebook.drawee.drawable.h;
import com.facebook.drawee.drawable.i;
import com.facebook.drawee.drawable.j;
import com.facebook.drawee.drawable.l;
import com.facebook.drawee.drawable.n;
import com.facebook.drawee.drawable.o;
import com.facebook.drawee.drawable.q;
import com.facebook.drawee.generic.RoundingParams$RoundingMethod;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ColorDrawable f3344a = new ColorDrawable(0);

    public static Drawable a(Drawable drawable, d dVar, Resources resources) {
        if (drawable instanceof BitmapDrawable) {
            BitmapDrawable bitmapDrawable = (BitmapDrawable) drawable;
            Bitmap bitmap = bitmapDrawable.getBitmap();
            Paint paint = bitmapDrawable.getPaint();
            dVar.getClass();
            i iVar = new i(resources, bitmap, paint);
            b(iVar, dVar);
            return iVar;
        }
        if (drawable instanceof NinePatchDrawable) {
            n nVar = new n((NinePatchDrawable) drawable);
            b(nVar, dVar);
            return nVar;
        }
        if (!(drawable instanceof ColorDrawable)) {
            p252u2.a.v("WrappingUtils", "Don't know how to round that drawable: %s", drawable);
            return drawable;
        }
        j jVar = new j(((ColorDrawable) drawable).getColor());
        b(jVar, dVar);
        return jVar;
    }

    public static void b(h hVar, d dVar) {
        hVar.a(dVar.f3338b);
        hVar.g(dVar.c);
        hVar.setBorder(dVar.f3341f, dVar.f3340e);
        hVar.b(dVar.f3342g);
        hVar.f();
        hVar.d(dVar.f3343h);
        hVar.e();
    }

    public static Drawable c(Drawable drawable, d dVar, Resources resources) {
        try {
            p058e3.a.s();
            if (drawable != null && dVar != null && dVar.f3337a == RoundingParams$RoundingMethod.BITMAP_ONLY) {
                if (!(drawable instanceof f)) {
                    return a(drawable, dVar, resources);
                }
                com.facebook.drawee.drawable.c cVar = (f) drawable;
                while (true) {
                    Object drawable2 = cVar.getDrawable();
                    if (drawable2 == cVar || !(drawable2 instanceof com.facebook.drawee.drawable.c)) {
                        break;
                        break;
                    }
                    cVar = (com.facebook.drawee.drawable.c) drawable2;
                }
                cVar.setDrawable(a(cVar.setDrawable(f3344a), dVar, resources));
                return drawable;
            }
            return drawable;
        } finally {
            p058e3.a.s();
        }
    }

    public static Drawable d(Drawable drawable, d dVar) {
        try {
            p058e3.a.s();
            if (drawable != null && dVar != null && dVar.f3337a == RoundingParams$RoundingMethod.OVERLAY_COLOR) {
                l lVar = new l(drawable);
                b(lVar, dVar);
                lVar.f19989i = dVar.f3339d;
                lVar.invalidateSelf();
                return lVar;
            }
            return drawable;
        } finally {
            p058e3.a.s();
        }
    }

    public static Drawable e(Drawable drawable, q qVar) {
        p058e3.a.s();
        if (drawable == null || qVar == null) {
            p058e3.a.s();
            return drawable;
        }
        o oVar = new o(drawable, qVar);
        p058e3.a.s();
        return oVar;
    }
}

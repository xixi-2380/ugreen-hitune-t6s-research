package coil.util;

import android.content.Context;
import android.graphics.drawable.Drawable;
import coil.p039size.Precision;
import kotlin.NoWhenBranchMatchedException;
import p167n.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final coil.request.b f14460a = new coil.request.b();

    public static final boolean a(coil.request.j jVar) {
        Precision precision = jVar.f14397h;
        p205q1.a aVar = jVar.c;
        coil.p039size.g gVar = jVar.f14411z;
        int i3 = g.f14459a[precision.ordinal()];
        if (i3 == 1) {
            return false;
        }
        if (i3 == 2) {
            return true;
        }
        if (i3 != 3) {
            throw new NoWhenBranchMatchedException();
        }
        if (jVar.f14389H.f14357a == null && (gVar instanceof coil.p039size.c)) {
            return true;
        }
        return (aVar instanceof p205q1.a) && (gVar instanceof coil.p039size.i) && aVar.f37355b != null && aVar.f37355b == ((coil.p039size.e) ((coil.p039size.i) gVar)).f14448a;
    }

    public static final Drawable b(coil.request.j jVar, Drawable drawable, Integer num) {
        if (drawable == null) {
            drawable = null;
            if (num != null) {
                if (num.intValue() == 0) {
                    return null;
                }
                Context context = jVar.f14391a;
                int iIntValue = num.intValue();
                Drawable drawableV = kotlin.reflect.full.a.v(iIntValue, context);
                if (drawableV != null) {
                    return drawableV;
                }
                throw new IllegalStateException(B.b(iIntValue, "Invalid resource ID: ").toString());
            }
        }
        return drawable;
    }
}

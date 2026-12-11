package M2;

import android.content.res.Resources;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import com.facebook.drawee.drawable.f;
import com.facebook.drawee.drawable.o;
import com.facebook.drawee.drawable.q;
import com.facebook.drawee.drawable.r;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import p242t2.g;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class a implements N2.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ColorDrawable f3315a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Resources f3316b;
    public d c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final c f3317d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.facebook.drawee.drawable.e f3318e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final f f3319f;

    public a(b bVar) {
        int i3;
        ColorDrawable colorDrawable = new ColorDrawable(0);
        this.f3315a = colorDrawable;
        p058e3.a.s();
        this.f3316b = bVar.f3322a;
        this.c = bVar.f3334p;
        f fVar = new f(colorDrawable);
        this.f3319f = fVar;
        List list = bVar.f3332n;
        int size = list != null ? list.size() : 1;
        int i10 = (size == 0 ? 1 : size) + (bVar.f3333o != null ? 1 : 0);
        Drawable[] drawableArr = new Drawable[i10 + 6];
        drawableArr[0] = a(bVar.f3331m, null);
        drawableArr[1] = a(bVar.f3324d, bVar.f3325e);
        q qVar = bVar.f3330l;
        fVar.setColorFilter(null);
        drawableArr[2] = e.e(fVar, qVar);
        drawableArr[3] = a(bVar.j, bVar.k);
        drawableArr[4] = a(bVar.f3326f, bVar.f3327g);
        drawableArr[5] = a(bVar.f3328h, bVar.f3329i);
        if (i10 > 0) {
            List list2 = bVar.f3332n;
            if (list2 != null) {
                Iterator it = list2.iterator();
                i3 = 0;
                while (it.hasNext()) {
                    drawableArr[i3 + 6] = a((Drawable) it.next(), null);
                    i3++;
                }
            } else {
                i3 = 1;
            }
            StateListDrawable stateListDrawable = bVar.f3333o;
            if (stateListDrawable != null) {
                drawableArr[i3 + 6] = a(stateListDrawable, null);
            }
        }
        com.facebook.drawee.drawable.e eVar = new com.facebook.drawee.drawable.e(drawableArr);
        this.f3318e = eVar;
        eVar.f19952l = bVar.f3323b;
        if (eVar.k == 1) {
            eVar.k = 0;
        }
        c cVar = new c(e.d(eVar, this.c));
        cVar.f3335a = null;
        this.f3317d = cVar;
        cVar.mutate();
        g();
        p058e3.a.s();
    }

    public final Drawable a(Drawable drawable, q qVar) {
        return e.e(e.c(drawable, this.c, this.f3316b), qVar);
    }

    public final void b(int i3) {
        if (i3 >= 0) {
            com.facebook.drawee.drawable.e eVar = this.f3318e;
            eVar.k = 0;
            eVar.f19957q[i3] = true;
            eVar.invalidateSelf();
        }
    }

    public final void c() {
        d(1);
        d(2);
        d(3);
        d(4);
        d(5);
    }

    public final void d(int i3) {
        if (i3 >= 0) {
            com.facebook.drawee.drawable.e eVar = this.f3318e;
            eVar.k = 0;
            eVar.f19957q[i3] = false;
            eVar.invalidateSelf();
        }
    }

    public final com.facebook.drawee.drawable.c e(int i3) {
        com.facebook.drawee.drawable.e eVar = this.f3318e;
        com.facebook.drawee.drawable.c[] cVarArr = eVar.f19946d;
        if (!(i3 >= 0)) {
            throw new IllegalArgumentException();
        }
        if (!(i3 < cVarArr.length)) {
            throw new IllegalArgumentException();
        }
        if (cVarArr[i3] == null) {
            cVarArr[i3] = new com.facebook.drawee.drawable.a(eVar, i3);
        }
        com.facebook.drawee.drawable.c cVar = cVarArr[i3];
        cVar.getDrawable();
        return cVar.getDrawable() instanceof o ? (o) cVar.getDrawable() : cVar;
    }

    public final o f(int i3) {
        com.facebook.drawee.drawable.c cVarE = e(i3);
        if (cVarE instanceof o) {
            return (o) cVarE;
        }
        Drawable drawableE = e.e(cVarE.setDrawable(e.f3344a), r.f20022i);
        cVarE.setDrawable(drawableE);
        g.d(drawableE, "Parent has no child drawable!");
        return (o) drawableE;
    }

    public final void g() {
        com.facebook.drawee.drawable.e eVar = this.f3318e;
        if (eVar != null) {
            eVar.f19958r++;
            eVar.k = 0;
            Arrays.fill(eVar.f19957q, true);
            eVar.invalidateSelf();
            c();
            b(1);
            eVar.b();
            eVar.a();
        }
    }

    public final void h(Drawable drawable, float f10, boolean z10) {
        Drawable drawableC = e.c(drawable, this.c, this.f3316b);
        drawableC.mutate();
        this.f3319f.setDrawable(drawableC);
        com.facebook.drawee.drawable.e eVar = this.f3318e;
        eVar.f19958r++;
        c();
        b(2);
        i(f10);
        if (z10) {
            eVar.b();
        }
        eVar.a();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void i(float f10) {
        Drawable drawableC = this.f3318e.c(3);
        if (drawableC == 0) {
            return;
        }
        if (f10 >= 0.999f) {
            if (drawableC instanceof Animatable) {
                ((Animatable) drawableC).stop();
            }
            d(3);
        } else {
            if (drawableC instanceof Animatable) {
                ((Animatable) drawableC).start();
            }
            b(3);
        }
        drawableC.setLevel(Math.round(f10 * 10000.0f));
    }
}

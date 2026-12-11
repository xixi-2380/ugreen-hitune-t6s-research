package X1;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.view.Gravity;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class d extends Drawable implements g, Animatable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f5603a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f5604b;
    public boolean c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f5605d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f5607f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f5609h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Paint f5610i;
    public Rect j;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f5606e = true;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f5608g = -1;

    public d(c cVar) {
        this.f5603a = cVar;
    }

    public final void a() {
        p071f2.f.a(!this.f5605d, "You cannot start a recycled Drawable. Ensure thatyou clear any references to the Drawable when clearing the corresponding request.");
        h hVar = (h) this.f5603a.f5602b;
        if (hVar.f5618a.f3306l.c == 1) {
            invalidateSelf();
            return;
        }
        if (this.f5604b) {
            return;
        }
        this.f5604b = true;
        ArrayList arrayList = hVar.c;
        if (hVar.j) {
            throw new IllegalStateException("Cannot subscribe to a cleared frame loader");
        }
        if (arrayList.contains(this)) {
            throw new IllegalStateException("Cannot subscribe twice in a row");
        }
        boolean zIsEmpty = arrayList.isEmpty();
        arrayList.add(this);
        if (zIsEmpty && !hVar.f5622f) {
            hVar.f5622f = true;
            hVar.j = false;
            hVar.a();
        }
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        if (this.f5605d) {
            return;
        }
        if (this.f5609h) {
            int intrinsicWidth = getIntrinsicWidth();
            int intrinsicHeight = getIntrinsicHeight();
            Rect bounds = getBounds();
            if (this.j == null) {
                this.j = new Rect();
            }
            Gravity.apply(119, intrinsicWidth, intrinsicHeight, bounds, this.j);
            this.f5609h = false;
        }
        h hVar = (h) this.f5603a.f5602b;
        f fVar = hVar.f5625i;
        Bitmap bitmap = fVar != null ? fVar.f5617g : hVar.f5626l;
        if (this.j == null) {
            this.j = new Rect();
        }
        Rect rect = this.j;
        if (this.f5610i == null) {
            this.f5610i = new Paint(2);
        }
        canvas.drawBitmap(bitmap, (Rect) null, rect, this.f5610i);
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        return this.f5603a;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return ((h) this.f5603a.f5602b).f5630p;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return ((h) this.f5603a.f5602b).f5629o;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -2;
    }

    @Override // android.graphics.drawable.Animatable
    public final boolean isRunning() {
        return this.f5604b;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.f5609h = true;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i3) {
        if (this.f5610i == null) {
            this.f5610i = new Paint(2);
        }
        this.f5610i.setAlpha(i3);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        if (this.f5610i == null) {
            this.f5610i = new Paint(2);
        }
        this.f5610i.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean setVisible(boolean z10, boolean z11) {
        p071f2.f.a(!this.f5605d, "Cannot change the visibility of a recycled resource. Ensure that you unset the Drawable from your View before changing the View's visibility.");
        this.f5606e = z10;
        if (!z10) {
            this.f5604b = false;
            h hVar = (h) this.f5603a.f5602b;
            ArrayList arrayList = hVar.c;
            arrayList.remove(this);
            if (arrayList.isEmpty()) {
                hVar.f5622f = false;
            }
        } else if (this.c) {
            a();
        }
        return super.setVisible(z10, z11);
    }

    @Override // android.graphics.drawable.Animatable
    public final void start() {
        this.c = true;
        this.f5607f = 0;
        if (this.f5606e) {
            a();
        }
    }

    @Override // android.graphics.drawable.Animatable
    public final void stop() {
        this.c = false;
        this.f5604b = false;
        h hVar = (h) this.f5603a.f5602b;
        ArrayList arrayList = hVar.c;
        arrayList.remove(this);
        if (arrayList.isEmpty()) {
            hVar.f5622f = false;
        }
    }
}

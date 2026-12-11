package androidx.compose.material.ripple;

import B4.RunnableC0163c;
import android.R;
import android.content.res.ColorStateList;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.View;
import android.view.animation.AnimationUtils;
import androidx.compose.ui.graphics.C;
import androidx.compose.ui.graphics.C0737u;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class k extends View {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int[] f9763f = {R.attr.state_pressed, R.attr.state_enabled};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int[] f9764g = new int[0];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public r f9765a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Boolean f9766b;
    public Long c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public RunnableC0163c f9767d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public p051dc.a f9768e;

    private final void setRippleState(boolean z10) {
        long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        Runnable runnable = this.f9767d;
        if (runnable != null) {
            removeCallbacks(runnable);
            runnable.run();
        }
        Long l3 = this.c;
        long jLongValue = jCurrentAnimationTimeMillis - (l3 != null ? l3.longValue() : 0L);
        if (z10 || jLongValue >= 5) {
            int[] iArr = z10 ? f9763f : f9764g;
            r rVar = this.f9765a;
            if (rVar != null) {
                rVar.setState(iArr);
            }
        } else {
            RunnableC0163c runnableC0163c = new RunnableC0163c(this, 21);
            this.f9767d = runnableC0163c;
            postDelayed(runnableC0163c, 50L);
        }
        this.c = Long.valueOf(jCurrentAnimationTimeMillis);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setRippleState$lambda$2(k kVar) {
        r rVar = kVar.f9765a;
        if (rVar != null) {
            rVar.setState(f9764g);
        }
        kVar.f9767d = null;
    }

    public final void b(androidx.compose.foundation.interaction.p pVar, boolean z10, long j, int i3, long j2, float f10, p051dc.a aVar) {
        if (this.f9765a == null || !Boolean.valueOf(z10).equals(this.f9766b)) {
            r rVar = new r(z10);
            setBackground(rVar);
            this.f9765a = rVar;
            this.f9766b = Boolean.valueOf(z10);
        }
        r rVar2 = this.f9765a;
        kotlin.jvm.internal.h.d(rVar2);
        this.f9768e = aVar;
        e(j, i3, j2, f10);
        if (z10) {
            rVar2.setHotspot(F.c.d(pVar.f8575a), F.c.e(pVar.f8575a));
        } else {
            rVar2.setHotspot(rVar2.getBounds().centerX(), rVar2.getBounds().centerY());
        }
        setRippleState(true);
    }

    public final void c() {
        this.f9768e = null;
        RunnableC0163c runnableC0163c = this.f9767d;
        if (runnableC0163c != null) {
            removeCallbacks(runnableC0163c);
            RunnableC0163c runnableC0163c2 = this.f9767d;
            kotlin.jvm.internal.h.d(runnableC0163c2);
            runnableC0163c2.run();
        } else {
            r rVar = this.f9765a;
            if (rVar != null) {
                rVar.setState(f9764g);
            }
        }
        r rVar2 = this.f9765a;
        if (rVar2 == null) {
            return;
        }
        rVar2.setVisible(false, false);
        unscheduleDrawable(rVar2);
    }

    public final void d() {
        setRippleState(false);
    }

    public final void e(long j, int i3, long j2, float f10) {
        r rVar = this.f9765a;
        if (rVar == null) {
            return;
        }
        Integer num = rVar.c;
        if (num == null || num.intValue() != i3) {
            rVar.c = Integer.valueOf(i3);
            q.f9777a.a(rVar, i3);
        }
        if (Build.VERSION.SDK_INT < 28) {
            f10 *= 2;
        }
        if (f10 > 1.0f) {
            f10 = 1.0f;
        }
        long jB = C0737u.b(f10, j2);
        C0737u c0737u = rVar.f9779b;
        if (!(c0737u == null ? false : C0737u.c(c0737u.f11265a, jB))) {
            rVar.f9779b = new C0737u(jB);
            rVar.setColor(ColorStateList.valueOf(C.s(jB)));
        }
        Rect rect = new Rect(0, 0, p078fc.b.X(F.f.d(j)), p078fc.b.X(F.f.b(j)));
        setLeft(rect.left);
        setTop(rect.top);
        setRight(rect.right);
        setBottom(rect.bottom);
        rVar.setBounds(rect);
    }

    @Override // android.view.View, android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        p051dc.a aVar = this.f9768e;
        if (aVar != null) {
            aVar.invoke();
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i3, int i10) {
        setMeasuredDimension(0, 0);
    }

    @Override // android.view.View
    public final void refreshDrawableState() {
    }

    @Override // android.view.View
    public final void onLayout(boolean z10, int i3, int i10, int i11, int i12) {
    }
}

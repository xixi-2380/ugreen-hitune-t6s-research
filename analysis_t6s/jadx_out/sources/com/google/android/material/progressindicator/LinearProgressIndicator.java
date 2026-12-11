package com.google.android.material.progressindicator;

import S1.c;
import Y4.d;
import Y4.f;
import Y4.k;
import Y4.l;
import Y4.m;
import Y4.o;
import Y4.p;
import android.content.Context;
import android.util.AttributeSet;
import androidx.core.view.AbstractC0872f0;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class LinearProgressIndicator extends d {
    public LinearProgressIndicator(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        p pVar = this.f6184a;
        l lVar = new l();
        lVar.f6211a = pVar;
        lVar.f6214b = 300.0f;
        Context context2 = getContext();
        c mVar = pVar.f6240h == 0 ? new m(pVar) : new o(context2, pVar);
        k kVar = new k(context2, pVar);
        kVar.f6212l = lVar;
        kVar.f6213m = mVar;
        mVar.f4633a = kVar;
        setIndeterminateDrawable(kVar);
        setProgressDrawable(new f(getContext(), pVar, lVar));
    }

    @Override // Y4.d
    public final void a(int i3) {
        p pVar = this.f6184a;
        if (pVar != null && pVar.f6240h == 0 && isIndeterminate()) {
            return;
        }
        super.a(i3);
    }

    public int getIndeterminateAnimationType() {
        return this.f6184a.f6240h;
    }

    public int getIndicatorDirection() {
        return this.f6184a.f6241i;
    }

    public int getTrackStopIndicatorSize() {
        return this.f6184a.k;
    }

    @Override // android.view.View
    public final void onLayout(boolean z10, int i3, int i10, int i11, int i12) {
        super.onLayout(z10, i3, i10, i11, i12);
        p pVar = this.f6184a;
        boolean z11 = true;
        if (pVar.f6241i != 1) {
            WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
            if ((getLayoutDirection() != 1 || pVar.f6241i != 2) && (getLayoutDirection() != 0 || pVar.f6241i != 3)) {
                z11 = false;
            }
        }
        pVar.j = z11;
    }

    @Override // android.widget.ProgressBar, android.view.View
    public final void onSizeChanged(int i3, int i10, int i11, int i12) {
        int paddingRight = i3 - (getPaddingRight() + getPaddingLeft());
        int paddingBottom = i10 - (getPaddingBottom() + getPaddingTop());
        k indeterminateDrawable = getIndeterminateDrawable();
        if (indeterminateDrawable != null) {
            indeterminateDrawable.setBounds(0, 0, paddingRight, paddingBottom);
        }
        f progressDrawable = getProgressDrawable();
        if (progressDrawable != null) {
            progressDrawable.setBounds(0, 0, paddingRight, paddingBottom);
        }
    }

    public void setIndeterminateAnimationType(int i3) {
        p pVar = this.f6184a;
        if (pVar.f6240h == i3) {
            return;
        }
        if (b() && isIndeterminate()) {
            throw new IllegalStateException("Cannot change indeterminate animation type while the progress indicator is show in indeterminate mode.");
        }
        pVar.f6240h = i3;
        pVar.a();
        if (i3 == 0) {
            k indeterminateDrawable = getIndeterminateDrawable();
            m mVar = new m(pVar);
            indeterminateDrawable.f6213m = mVar;
            mVar.f4633a = indeterminateDrawable;
        } else {
            k indeterminateDrawable2 = getIndeterminateDrawable();
            o oVar = new o(getContext(), pVar);
            indeterminateDrawable2.f6213m = oVar;
            oVar.f4633a = indeterminateDrawable2;
        }
        invalidate();
    }

    @Override // Y4.d
    public void setIndicatorColor(int... iArr) {
        super.setIndicatorColor(iArr);
        this.f6184a.a();
    }

    public void setIndicatorDirection(int i3) {
        p pVar = this.f6184a;
        pVar.f6241i = i3;
        boolean z10 = true;
        if (i3 != 1) {
            WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
            if ((getLayoutDirection() != 1 || pVar.f6241i != 2) && (getLayoutDirection() != 0 || i3 != 3)) {
                z10 = false;
            }
        }
        pVar.j = z10;
        invalidate();
    }

    @Override // Y4.d
    public void setTrackCornerRadius(int i3) {
        super.setTrackCornerRadius(i3);
        this.f6184a.a();
        invalidate();
    }

    public void setTrackStopIndicatorSize(int i3) {
        p pVar = this.f6184a;
        if (pVar.k != i3) {
            pVar.k = Math.min(i3, pVar.f6234a);
            pVar.a();
            invalidate();
        }
    }
}

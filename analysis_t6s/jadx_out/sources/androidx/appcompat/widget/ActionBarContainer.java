package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.ugreen.iot.R;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class ActionBarContainer extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f7541a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public View f7542b;
    public View c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Drawable f7543d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Drawable f7544e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Drawable f7545f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f7546g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f7547h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f7548i;

    public ActionBarContainer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setBackground(new C0314b(this));
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, p092h.a.f30691a);
        boolean z10 = false;
        this.f7543d = typedArrayObtainStyledAttributes.getDrawable(0);
        this.f7544e = typedArrayObtainStyledAttributes.getDrawable(2);
        this.f7548i = typedArrayObtainStyledAttributes.getDimensionPixelSize(13, -1);
        if (getId() == R.id.split_action_bar) {
            this.f7546g = true;
            this.f7545f = typedArrayObtainStyledAttributes.getDrawable(1);
        }
        typedArrayObtainStyledAttributes.recycle();
        if (!this.f7546g ? !(this.f7543d != null || this.f7544e != null) : this.f7545f == null) {
            z10 = true;
        }
        setWillNotDraw(z10);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.f7543d;
        if (drawable != null && drawable.isStateful()) {
            this.f7543d.setState(getDrawableState());
        }
        Drawable drawable2 = this.f7544e;
        if (drawable2 != null && drawable2.isStateful()) {
            this.f7544e.setState(getDrawableState());
        }
        Drawable drawable3 = this.f7545f;
        if (drawable3 == null || !drawable3.isStateful()) {
            return;
        }
        this.f7545f.setState(getDrawableState());
    }

    public View getTabContainer() {
        return null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.f7543d;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
        Drawable drawable2 = this.f7544e;
        if (drawable2 != null) {
            drawable2.jumpToCurrentState();
        }
        Drawable drawable3 = this.f7545f;
        if (drawable3 != null) {
            drawable3.jumpToCurrentState();
        }
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        this.f7542b = findViewById(R.id.action_bar);
        this.c = findViewById(R.id.action_context_bar);
    }

    @Override // android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        super.onHoverEvent(motionEvent);
        return true;
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return this.f7541a || super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i3, int i10, int i11, int i12) {
        super.onLayout(z10, i3, i10, i11, i12);
        boolean z11 = true;
        if (this.f7546g) {
            Drawable drawable = this.f7545f;
            if (drawable != null) {
                drawable.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            } else {
                z11 = false;
            }
        } else {
            if (this.f7543d == null) {
                z11 = false;
            } else if (this.f7542b.getVisibility() == 0) {
                this.f7543d.setBounds(this.f7542b.getLeft(), this.f7542b.getTop(), this.f7542b.getRight(), this.f7542b.getBottom());
            } else {
                View view = this.c;
                if (view == null || view.getVisibility() != 0) {
                    this.f7543d.setBounds(0, 0, 0, 0);
                } else {
                    this.f7543d.setBounds(this.c.getLeft(), this.c.getTop(), this.c.getRight(), this.c.getBottom());
                }
            }
            this.f7547h = false;
        }
        if (z11) {
            invalidate();
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i3, int i10) {
        int i11;
        if (this.f7542b == null && View.MeasureSpec.getMode(i10) == Integer.MIN_VALUE && (i11 = this.f7548i) >= 0) {
            i10 = View.MeasureSpec.makeMeasureSpec(Math.min(i11, View.MeasureSpec.getSize(i10)), Integer.MIN_VALUE);
        }
        super.onMeasure(i3, i10);
        if (this.f7542b == null) {
            return;
        }
        View.MeasureSpec.getMode(i10);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        super.onTouchEvent(motionEvent);
        return true;
    }

    public void setPrimaryBackground(Drawable drawable) {
        Drawable drawable2 = this.f7543d;
        if (drawable2 != null) {
            drawable2.setCallback(null);
            unscheduleDrawable(this.f7543d);
        }
        this.f7543d = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            View view = this.f7542b;
            if (view != null) {
                this.f7543d.setBounds(view.getLeft(), this.f7542b.getTop(), this.f7542b.getRight(), this.f7542b.getBottom());
            }
        }
        boolean z10 = false;
        if (!this.f7546g ? !(this.f7543d != null || this.f7544e != null) : this.f7545f == null) {
            z10 = true;
        }
        setWillNotDraw(z10);
        invalidate();
        invalidateOutline();
    }

    public void setSplitBackground(Drawable drawable) {
        Drawable drawable2;
        Drawable drawable3 = this.f7545f;
        if (drawable3 != null) {
            drawable3.setCallback(null);
            unscheduleDrawable(this.f7545f);
        }
        this.f7545f = drawable;
        boolean z10 = this.f7546g;
        boolean z11 = false;
        if (drawable != null) {
            drawable.setCallback(this);
            if (z10 && (drawable2 = this.f7545f) != null) {
                drawable2.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            }
        }
        if (!z10 ? !(this.f7543d != null || this.f7544e != null) : this.f7545f == null) {
            z11 = true;
        }
        setWillNotDraw(z11);
        invalidate();
        invalidateOutline();
    }

    public void setStackedBackground(Drawable drawable) {
        Drawable drawable2 = this.f7544e;
        if (drawable2 != null) {
            drawable2.setCallback(null);
            unscheduleDrawable(this.f7544e);
        }
        this.f7544e = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            if (this.f7547h && this.f7544e != null) {
                throw null;
            }
        }
        boolean z10 = false;
        if (!this.f7546g ? !(this.f7543d != null || this.f7544e != null) : this.f7545f == null) {
            z10 = true;
        }
        setWillNotDraw(z10);
        invalidate();
        invalidateOutline();
    }

    public void setTransitioning(boolean z10) {
        this.f7541a = z10;
        setDescendantFocusability(z10 ? 393216 : 262144);
    }

    @Override // android.view.View
    public void setVisibility(int i3) {
        super.setVisibility(i3);
        boolean z10 = i3 == 0;
        Drawable drawable = this.f7543d;
        if (drawable != null) {
            drawable.setVisible(z10, false);
        }
        Drawable drawable2 = this.f7544e;
        if (drawable2 != null) {
            drawable2.setVisible(z10, false);
        }
        Drawable drawable3 = this.f7545f;
        if (drawable3 != null) {
            drawable3.setVisible(z10, false);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final ActionMode startActionModeForChild(View view, ActionMode.Callback callback) {
        return null;
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        Drawable drawable2 = this.f7543d;
        boolean z10 = this.f7546g;
        if (drawable == drawable2 && !z10) {
            return true;
        }
        if (drawable == this.f7544e && this.f7547h) {
            return true;
        }
        return (drawable == this.f7545f && z10) || super.verifyDrawable(drawable);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final ActionMode startActionModeForChild(View view, ActionMode.Callback callback, int i3) {
        if (i3 != 0) {
            return super.startActionModeForChild(view, callback, i3);
        }
        return null;
    }

    public void setTabContainer(Q0 q3) {
    }
}

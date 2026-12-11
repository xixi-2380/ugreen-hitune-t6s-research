package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListAdapter;
import android.widget.ListView;
import com.ugreen.iot.R;
import io.netty.util.internal.shaded.org.jctools.util.Pow2;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: renamed from: androidx.appcompat.widget.u0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class C0354u0 extends ListView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Rect f7958a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f7959b;
    public int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f7960d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f7961e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f7962f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public C0350s0 f7963g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f7964h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f7965i;
    public boolean j;
    public p204q0.d k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public B4.z f7966l;

    public C0354u0(Context context, boolean z10) {
        super(context, null, R.attr.dropDownListViewStyle);
        this.f7958a = new Rect();
        this.f7959b = 0;
        this.c = 0;
        this.f7960d = 0;
        this.f7961e = 0;
        this.f7965i = z10;
        setCacheColorHint(0);
    }

    public final int a(int i3, int i10) {
        int listPaddingTop = getListPaddingTop();
        int listPaddingBottom = getListPaddingBottom();
        int dividerHeight = getDividerHeight();
        Drawable divider = getDivider();
        ListAdapter adapter = getAdapter();
        if (adapter == null) {
            return listPaddingTop + listPaddingBottom;
        }
        int measuredHeight = listPaddingTop + listPaddingBottom;
        if (dividerHeight <= 0 || divider == null) {
            dividerHeight = 0;
        }
        int count = adapter.getCount();
        int i11 = 0;
        View view = null;
        for (int i12 = 0; i12 < count; i12++) {
            int itemViewType = adapter.getItemViewType(i12);
            if (itemViewType != i11) {
                view = null;
                i11 = itemViewType;
            }
            view = adapter.getView(i12, view, this);
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams == null) {
                layoutParams = generateDefaultLayoutParams();
                view.setLayoutParams(layoutParams);
            }
            int i13 = layoutParams.height;
            view.measure(i3, i13 > 0 ? View.MeasureSpec.makeMeasureSpec(i13, Pow2.MAX_POW2) : View.MeasureSpec.makeMeasureSpec(0, 0));
            view.forceLayout();
            if (i12 > 0) {
                measuredHeight += dividerHeight;
            }
            measuredHeight += view.getMeasuredHeight();
            if (measuredHeight >= i10) {
                return i10;
            }
        }
        return measuredHeight;
    }

    /* JADX WARN: Code duplicated, block: B:82:0x014c  */
    /* JADX WARN: Code duplicated, block: B:84:0x0162  */
    /* JADX WARN: Code duplicated, block: B:86:0x0167  */
    /* JADX WARN: Code duplicated, block: B:88:0x016b  */
    /* JADX WARN: Code duplicated, block: B:90:0x017d  */
    /* JADX WARN: Code duplicated, block: B:92:0x0181  */
    /* JADX WARN: Code duplicated, block: B:94:0x0185  */
    /* JADX WARN: Code duplicated, block: B:9:0x0015  */
    public final boolean b(MotionEvent motionEvent, int i3) {
        boolean z10;
        boolean zA;
        View childAt;
        View childAt2;
        p204q0.d dVar;
        int actionMasked = motionEvent.getActionMasked();
        boolean z11 = false;
        if (actionMasked != 1) {
            if (actionMasked == 2) {
                z10 = true;
            } else if (actionMasked != 3) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10 || z11) {
                this.j = false;
                setPressed(false);
                drawableStateChanged();
                childAt2 = getChildAt(this.f7962f - getFirstVisiblePosition());
                if (childAt2 != null) {
                    childAt2.setPressed(false);
                }
            }
            if (z10) {
                if (this.k == null) {
                    this.k = new p204q0.d(this);
                }
                p204q0.d dVar2 = this.k;
                boolean z12 = dVar2.f37346p;
                dVar2.f37346p = true;
                dVar2.onTouch(this, motionEvent);
            } else {
                dVar = this.k;
                if (dVar != null) {
                    if (dVar.f37346p) {
                        dVar.d();
                    }
                    dVar.f37346p = false;
                }
            }
            return z10;
        }
        z10 = false;
        int iFindPointerIndex = motionEvent.findPointerIndex(i3);
        if (iFindPointerIndex < 0) {
            z10 = false;
        } else {
            int x = (int) motionEvent.getX(iFindPointerIndex);
            int y6 = (int) motionEvent.getY(iFindPointerIndex);
            int iPointToPosition = pointToPosition(x, y6);
            if (iPointToPosition == -1) {
                z11 = true;
            } else {
                View childAt3 = getChildAt(iPointToPosition - getFirstVisiblePosition());
                float f10 = x;
                float f11 = y6;
                this.j = true;
                int i10 = Build.VERSION.SDK_INT;
                AbstractC0345p0.a(this, f10, f11);
                if (!isPressed()) {
                    setPressed(true);
                }
                layoutChildren();
                int i11 = this.f7962f;
                if (i11 != -1 && (childAt = getChildAt(i11 - getFirstVisiblePosition())) != null && childAt != childAt3 && childAt.isPressed()) {
                    childAt.setPressed(false);
                }
                this.f7962f = iPointToPosition;
                AbstractC0345p0.a(childAt3, f10 - childAt3.getLeft(), f11 - childAt3.getTop());
                if (!childAt3.isPressed()) {
                    childAt3.setPressed(true);
                }
                Drawable selector = getSelector();
                boolean z13 = (selector == null || iPointToPosition == -1) ? false : true;
                if (z13) {
                    selector.setVisible(false, false);
                }
                int left = childAt3.getLeft();
                int top = childAt3.getTop();
                int right = childAt3.getRight();
                int bottom = childAt3.getBottom();
                Rect rect = this.f7958a;
                rect.set(left, top, right, bottom);
                rect.left -= this.f7959b;
                rect.top -= this.c;
                rect.right += this.f7960d;
                rect.bottom += this.f7961e;
                if (i10 >= 33) {
                    zA = AbstractC0348r0.a(this);
                } else {
                    Field field = AbstractC0352t0.f7951a;
                    if (field != null) {
                        try {
                            zA = field.getBoolean(this);
                        } catch (IllegalAccessException e10) {
                            e10.printStackTrace();
                            zA = false;
                        }
                    } else {
                        zA = false;
                    }
                }
                if (childAt3.isEnabled() != zA) {
                    boolean z14 = !zA;
                    if (Build.VERSION.SDK_INT >= 33) {
                        AbstractC0348r0.b(this, z14);
                    } else {
                        Field field2 = AbstractC0352t0.f7951a;
                        if (field2 != null) {
                            try {
                                field2.set(this, Boolean.valueOf(z14));
                            } catch (IllegalAccessException e11) {
                                e11.printStackTrace();
                            }
                        }
                    }
                    if (iPointToPosition != -1) {
                        refreshDrawableState();
                    }
                }
                if (z13) {
                    float fExactCenterX = rect.exactCenterX();
                    float fExactCenterY = rect.exactCenterY();
                    selector.setVisible(getVisibility() == 0, false);
                    selector.setHotspot(fExactCenterX, fExactCenterY);
                }
                Drawable selector2 = getSelector();
                if (selector2 != null && iPointToPosition != -1) {
                    selector2.setHotspot(f10, f11);
                }
                C0350s0 c0350s0 = this.f7963g;
                if (c0350s0 != null) {
                    c0350s0.f7943b = false;
                }
                refreshDrawableState();
                if (actionMasked == 1) {
                    performItemClick(childAt3, iPointToPosition, getItemIdAtPosition(iPointToPosition));
                }
                z10 = true;
                z11 = false;
            }
        }
        if (z10) {
            this.j = false;
            setPressed(false);
            drawableStateChanged();
            childAt2 = getChildAt(this.f7962f - getFirstVisiblePosition());
            if (childAt2 != null) {
                childAt2.setPressed(false);
            }
        } else {
            this.j = false;
            setPressed(false);
            drawableStateChanged();
            childAt2 = getChildAt(this.f7962f - getFirstVisiblePosition());
            if (childAt2 != null) {
                childAt2.setPressed(false);
            }
        }
        if (z10) {
            if (this.k == null) {
                this.k = new p204q0.d(this);
            }
            p204q0.d dVar3 = this.k;
            boolean z15 = dVar3.f37346p;
            dVar3.f37346p = true;
            dVar3.onTouch(this, motionEvent);
        } else {
            dVar = this.k;
            if (dVar != null) {
                if (dVar.f37346p) {
                    dVar.d();
                }
                dVar.f37346p = false;
            }
        }
        return z10;
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Drawable selector;
        Rect rect = this.f7958a;
        if (!rect.isEmpty() && (selector = getSelector()) != null) {
            selector.setBounds(rect);
            selector.draw(canvas);
        }
        super.dispatchDraw(canvas);
    }

    @Override // android.widget.AbsListView, android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        if (this.f7966l != null) {
            return;
        }
        super.drawableStateChanged();
        C0350s0 c0350s0 = this.f7963g;
        if (c0350s0 != null) {
            c0350s0.f7943b = true;
        }
        Drawable selector = getSelector();
        if (selector != null && this.j && isPressed()) {
            selector.setState(getDrawableState());
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean hasFocus() {
        return this.f7965i || super.hasFocus();
    }

    @Override // android.view.View
    public final boolean hasWindowFocus() {
        return this.f7965i || super.hasWindowFocus();
    }

    @Override // android.view.View
    public final boolean isFocused() {
        return this.f7965i || super.isFocused();
    }

    @Override // android.view.View
    public final boolean isInTouchMode() {
        return (this.f7965i && this.f7964h) || super.isInTouchMode();
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        this.f7966l = null;
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        int i3 = Build.VERSION.SDK_INT;
        if (i3 < 26) {
            return super.onHoverEvent(motionEvent);
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 10 && this.f7966l == null) {
            B4.z zVar = new B4.z(this, 11);
            this.f7966l = zVar;
            post(zVar);
        }
        boolean zOnHoverEvent = super.onHoverEvent(motionEvent);
        if (actionMasked != 9 && actionMasked != 7) {
            setSelection(-1);
            return zOnHoverEvent;
        }
        int iPointToPosition = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY());
        if (iPointToPosition != -1 && iPointToPosition != getSelectedItemPosition()) {
            View childAt = getChildAt(iPointToPosition - getFirstVisiblePosition());
            if (childAt.isEnabled()) {
                requestFocus();
                if (i3 < 30 || !AbstractC0347q0.f7932d) {
                    setSelectionFromTop(iPointToPosition, childAt.getTop() - getTop());
                } else {
                    try {
                        AbstractC0347q0.f7930a.invoke(this, Integer.valueOf(iPointToPosition), childAt, Boolean.FALSE, -1, -1);
                        AbstractC0347q0.f7931b.invoke(this, Integer.valueOf(iPointToPosition));
                        AbstractC0347q0.c.invoke(this, Integer.valueOf(iPointToPosition));
                    } catch (IllegalAccessException e10) {
                        e10.printStackTrace();
                    } catch (InvocationTargetException e11) {
                        e11.printStackTrace();
                    }
                }
            }
            Drawable selector = getSelector();
            if (selector != null && this.j && isPressed()) {
                selector.setState(getDrawableState());
            }
        }
        return zOnHoverEvent;
    }

    @Override // android.widget.AbsListView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            this.f7962f = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY());
        }
        B4.z zVar = this.f7966l;
        if (zVar != null) {
            C0354u0 c0354u0 = (C0354u0) zVar.f314b;
            c0354u0.f7966l = null;
            c0354u0.removeCallbacks(zVar);
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setListSelectionHidden(boolean z10) {
        this.f7964h = z10;
    }

    @Override // android.widget.AbsListView
    public void setSelector(Drawable drawable) {
        C0350s0 c0350s0 = null;
        if (drawable != null) {
            C0350s0 c0350s1 = new C0350s0();
            Drawable drawable2 = c0350s1.f7942a;
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            c0350s1.f7942a = drawable;
            drawable.setCallback(c0350s1);
            c0350s1.f7943b = true;
            c0350s0 = c0350s1;
        }
        this.f7963g = c0350s0;
        super.setSelector(c0350s0);
        Rect rect = new Rect();
        if (drawable != null) {
            drawable.getPadding(rect);
        }
        this.f7959b = rect.left;
        this.c = rect.top;
        this.f7960d = rect.right;
        this.f7961e = rect.bottom;
    }
}

package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.PopupWindow;
import io.netty.util.internal.shaded.org.jctools.util.Pow2;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class G0 implements p167n.z {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public static final Method f7638A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public static final Method f7639B;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f7640a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ListAdapter f7641b;
    public C0354u0 c;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f7644f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f7645g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f7647i;
    public boolean j;
    public boolean k;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public D0 f7650n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public View f7651o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public AdapterView.OnItemClickListener f7652p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public AdapterView.OnItemSelectedListener f7653q;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final Handler f7658v;
    public Rect x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f7659y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final B f7660z;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f7642d = -2;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f7643e = -2;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f7646h = 1002;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f7648l = 0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f7649m = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final C0 f7654r = new C0(this, 1);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final F0 f7655s = new F0(this);

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final E0 f7656t = new E0(this);

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final C0 f7657u = new C0(this, 0);
    public final Rect w = new Rect();

    static {
        if (Build.VERSION.SDK_INT <= 28) {
            try {
                f7638A = PopupWindow.class.getDeclaredMethod("setClipToScreenEnabled", Boolean.TYPE);
            } catch (NoSuchMethodException unused) {
                Log.i("ListPopupWindow", "Could not find method setClipToScreenEnabled() on PopupWindow. Oh well.");
            }
            try {
                f7639B = PopupWindow.class.getDeclaredMethod("setEpicenterBounds", Rect.class);
            } catch (NoSuchMethodException unused2) {
                Log.i("ListPopupWindow", "Could not find method setEpicenterBounds(Rect) on PopupWindow. Oh well.");
            }
        }
    }

    public G0(Context context, AttributeSet attributeSet, int i3, int i10) {
        int resourceId;
        this.f7640a = context;
        this.f7658v = new Handler(context.getMainLooper());
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, p092h.a.f30702o, i3, 0);
        this.f7644f = typedArrayObtainStyledAttributes.getDimensionPixelOffset(0, 0);
        int dimensionPixelOffset = typedArrayObtainStyledAttributes.getDimensionPixelOffset(1, 0);
        this.f7645g = dimensionPixelOffset;
        if (dimensionPixelOffset != 0) {
            this.f7647i = true;
        }
        typedArrayObtainStyledAttributes.recycle();
        B b10 = new B(context, attributeSet, i3, 0);
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, p092h.a.f30706s, i3, 0);
        if (typedArrayObtainStyledAttributes2.hasValue(2)) {
            b10.setOverlapAnchor(typedArrayObtainStyledAttributes2.getBoolean(2, false));
        }
        b10.setBackgroundDrawable((!typedArrayObtainStyledAttributes2.hasValue(0) || (resourceId = typedArrayObtainStyledAttributes2.getResourceId(0, 0)) == 0) ? typedArrayObtainStyledAttributes2.getDrawable(0) : kotlin.reflect.full.a.v(resourceId, context));
        typedArrayObtainStyledAttributes2.recycle();
        this.f7660z = b10;
        b10.setInputMethodMode(1);
    }

    public final int a() {
        return this.f7644f;
    }

    public final void b(int i3) {
        this.f7644f = i3;
    }

    public final Drawable d() {
        return this.f7660z.getBackground();
    }

    @Override // p167n.z
    public final void dismiss() {
        B b10 = this.f7660z;
        b10.dismiss();
        b10.setContentView(null);
        this.c = null;
        this.f7658v.removeCallbacks(this.f7654r);
    }

    public final void f(int i3) {
        this.f7645g = i3;
        this.f7647i = true;
    }

    public final int i() {
        if (this.f7647i) {
            return this.f7645g;
        }
        return 0;
    }

    @Override // p167n.z
    public final boolean isShowing() {
        return this.f7660z.isShowing();
    }

    public void j(ListAdapter listAdapter) {
        D0 d10 = this.f7650n;
        if (d10 == null) {
            this.f7650n = new D0(this, 0);
        } else {
            ListAdapter listAdapter2 = this.f7641b;
            if (listAdapter2 != null) {
                listAdapter2.unregisterDataSetObserver(d10);
            }
        }
        this.f7641b = listAdapter;
        if (listAdapter != null) {
            listAdapter.registerDataSetObserver(this.f7650n);
        }
        C0354u0 c0354u0 = this.c;
        if (c0354u0 != null) {
            c0354u0.setAdapter(this.f7641b);
        }
    }

    @Override // p167n.z
    public final C0354u0 l() {
        return this.c;
    }

    public final void m(Drawable drawable) {
        this.f7660z.setBackgroundDrawable(drawable);
    }

    public C0354u0 o(Context context, boolean z10) {
        return new C0354u0(context, z10);
    }

    public final void p(int i3) {
        Drawable background = this.f7660z.getBackground();
        if (background == null) {
            this.f7643e = i3;
            return;
        }
        Rect rect = this.w;
        background.getPadding(rect);
        this.f7643e = rect.left + rect.right + i3;
    }

    @Override // p167n.z
    public final void show() {
        int i3;
        int iMakeMeasureSpec;
        int paddingBottom;
        C0354u0 c0354u0;
        C0354u0 c0354u1 = this.c;
        Context context = this.f7640a;
        B b10 = this.f7660z;
        if (c0354u1 == null) {
            C0354u0 c0354u0O = o(context, !this.f7659y);
            this.c = c0354u0O;
            c0354u0O.setAdapter(this.f7641b);
            this.c.setOnItemClickListener(this.f7652p);
            this.c.setFocusable(true);
            this.c.setFocusableInTouchMode(true);
            this.c.setOnItemSelectedListener(new C0364z0(this, 0));
            this.c.setOnScrollListener(this.f7656t);
            AdapterView.OnItemSelectedListener onItemSelectedListener = this.f7653q;
            if (onItemSelectedListener != null) {
                this.c.setOnItemSelectedListener(onItemSelectedListener);
            }
            b10.setContentView(this.c);
        }
        Drawable background = b10.getBackground();
        Rect rect = this.w;
        if (background != null) {
            background.getPadding(rect);
            int i10 = rect.top;
            i3 = rect.bottom + i10;
            if (!this.f7647i) {
                this.f7645g = -i10;
            }
        } else {
            rect.setEmpty();
            i3 = 0;
        }
        int iA = A0.a(b10, this.f7651o, this.f7645g, b10.getInputMethodMode() == 2);
        int i11 = this.f7642d;
        if (i11 == -1) {
            paddingBottom = iA + i3;
        } else {
            int i12 = this.f7643e;
            if (i12 != -2) {
                iMakeMeasureSpec = i12 != -1 ? View.MeasureSpec.makeMeasureSpec(i12, Pow2.MAX_POW2) : View.MeasureSpec.makeMeasureSpec(context.getResources().getDisplayMetrics().widthPixels - (rect.left + rect.right), Pow2.MAX_POW2);
            } else {
                iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(context.getResources().getDisplayMetrics().widthPixels - (rect.left + rect.right), Integer.MIN_VALUE);
            }
            int iA2 = this.c.a(iMakeMeasureSpec, iA);
            paddingBottom = iA2 + (iA2 > 0 ? this.c.getPaddingBottom() + this.c.getPaddingTop() + i3 : 0);
        }
        boolean z10 = b10.getInputMethodMode() == 2;
        b10.setWindowLayoutType(this.f7646h);
        if (b10.isShowing()) {
            if (this.f7651o.isAttachedToWindow()) {
                int width = this.f7643e;
                if (width == -1) {
                    width = -1;
                } else if (width == -2) {
                    width = this.f7651o.getWidth();
                }
                if (i11 == -1) {
                    i11 = z10 ? paddingBottom : -1;
                    if (z10) {
                        b10.setWidth(this.f7643e == -1 ? -1 : 0);
                        b10.setHeight(0);
                    } else {
                        b10.setWidth(this.f7643e == -1 ? -1 : 0);
                        b10.setHeight(-1);
                    }
                } else if (i11 == -2) {
                    i11 = paddingBottom;
                }
                b10.setOutsideTouchable(true);
                int i13 = width;
                View view = this.f7651o;
                int i14 = this.f7644f;
                int i15 = this.f7645g;
                int i16 = i13 < 0 ? -1 : i13;
                if (i11 < 0) {
                    i11 = -1;
                }
                b10.update(view, i14, i15, i16, i11);
                return;
            }
            return;
        }
        int width2 = this.f7643e;
        if (width2 == -1) {
            width2 = -1;
        } else if (width2 == -2) {
            width2 = this.f7651o.getWidth();
        }
        if (i11 == -1) {
            i11 = -1;
        } else if (i11 == -2) {
            i11 = paddingBottom;
        }
        b10.setWidth(width2);
        b10.setHeight(i11);
        if (Build.VERSION.SDK_INT <= 28) {
            Method method = f7638A;
            if (method != null) {
                try {
                    method.invoke(b10, Boolean.TRUE);
                } catch (Exception unused) {
                    Log.i("ListPopupWindow", "Could not call setClipToScreenEnabled() on PopupWindow. Oh well.");
                }
            }
        } else {
            B0.b(b10, true);
        }
        b10.setOutsideTouchable(true);
        b10.setTouchInterceptor(this.f7655s);
        if (this.k) {
            b10.setOverlapAnchor(this.j);
        }
        if (Build.VERSION.SDK_INT <= 28) {
            Method method2 = f7639B;
            if (method2 != null) {
                try {
                    method2.invoke(b10, this.x);
                } catch (Exception e10) {
                    Log.e("ListPopupWindow", "Could not invoke setEpicenterBounds on PopupWindow", e10);
                }
            }
        } else {
            B0.a(b10, this.x);
        }
        b10.showAsDropDown(this.f7651o, this.f7644f, this.f7645g, this.f7648l);
        this.c.setSelection(-1);
        if ((!this.f7659y || this.c.isInTouchMode()) && (c0354u0 = this.c) != null) {
            c0354u0.setListSelectionHidden(true);
            c0354u0.requestLayout();
        }
        if (this.f7659y) {
            return;
        }
        this.f7658v.post(this.f7657u);
    }
}

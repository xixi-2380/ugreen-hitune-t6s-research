package p167n;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Parcelable;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.appcompat.widget.B;
import androidx.appcompat.widget.C0354u0;
import androidx.appcompat.widget.I;
import androidx.appcompat.widget.L0;
import androidx.compose.ui.platform.ViewOnAttachStateChangeListenerC0835v;
import com.ugreen.iot.R;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class A extends r implements PopupWindow.OnDismissListener, View.OnKeyListener {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f35962b;
    public final j c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final g f35963d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f35964e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f35965f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f35966g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final L0 f35967h;
    public PopupWindow.OnDismissListener k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public View f35969l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public View f35970m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public u f35971n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public ViewTreeObserver f35972o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f35973p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f35974q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f35975r;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f35977t;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final I f35968i = new I(this, 3);
    public final ViewOnAttachStateChangeListenerC0835v j = new ViewOnAttachStateChangeListenerC0835v(this, 4);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f35976s = 0;

    public A(Context context, j jVar, View view, int i3, boolean z10) {
        this.f35962b = context;
        this.c = jVar;
        this.f35964e = z10;
        this.f35963d = new g(jVar, LayoutInflater.from(context), z10, R.layout.abc_popup_menu_item_layout);
        this.f35966g = i3;
        Resources resources = context.getResources();
        this.f35965f = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(R.dimen.abc_config_prefDialogWidth));
        this.f35969l = view;
        this.f35967h = new L0(context, null, i3, 0);
        jVar.b(this, context);
    }

    @Override // p167n.v
    public final boolean a(C c) {
        boolean z10;
        if (c.hasVisibleItems()) {
            t tVar = new t(this.f35962b, c, this.f35970m, this.f35964e, this.f35966g, 0);
            u uVar = this.f35971n;
            tVar.f36089h = uVar;
            r rVar = tVar.f36090i;
            if (rVar != null) {
                rVar.j(uVar);
            }
            int size = c.f36032f.size();
            int i3 = 0;
            while (true) {
                if (i3 >= size) {
                    z10 = false;
                    break;
                }
                MenuItem item = c.getItem(i3);
                if (item.isVisible() && item.getIcon() != null) {
                    z10 = true;
                    break;
                }
                i3++;
            }
            tVar.f36088g = z10;
            r rVar2 = tVar.f36090i;
            if (rVar2 != null) {
                rVar2.o(z10);
            }
            tVar.j = this.k;
            this.k = null;
            this.c.c(false);
            L0 l3 = this.f35967h;
            int width = l3.f7644f;
            int i10 = l3.i();
            if ((Gravity.getAbsoluteGravity(this.f35976s, this.f35969l.getLayoutDirection()) & 7) == 5) {
                width += this.f35969l.getWidth();
            }
            if (!tVar.b()) {
                if (tVar.f36086e != null) {
                    tVar.d(width, i10, true, true);
                }
            }
            u uVar2 = this.f35971n;
            if (uVar2 != null) {
                uVar2.p(c);
            }
            return true;
        }
        return false;
    }

    @Override // p167n.v
    public final void b(j jVar, boolean z10) {
        if (jVar != this.c) {
            return;
        }
        dismiss();
        u uVar = this.f35971n;
        if (uVar != null) {
            uVar.b(jVar, z10);
        }
    }

    @Override // p167n.z
    public final void dismiss() {
        if (isShowing()) {
            this.f35967h.dismiss();
        }
    }

    @Override // p167n.v
    public final Parcelable e() {
        return null;
    }

    @Override // p167n.v
    public final void g(boolean z10) {
        this.f35974q = false;
        g gVar = this.f35963d;
        if (gVar != null) {
            gVar.notifyDataSetChanged();
        }
    }

    @Override // p167n.v
    public final boolean i() {
        return false;
    }

    @Override // p167n.z
    public final boolean isShowing() {
        return !this.f35973p && this.f35967h.f7660z.isShowing();
    }

    @Override // p167n.v
    public final void j(u uVar) {
        this.f35971n = uVar;
    }

    @Override // p167n.z
    public final C0354u0 l() {
        return this.f35967h.c;
    }

    @Override // p167n.r
    public final void n(View view) {
        this.f35969l = view;
    }

    @Override // p167n.r
    public final void o(boolean z10) {
        this.f35963d.c = z10;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        this.f35973p = true;
        this.c.c(true);
        ViewTreeObserver viewTreeObserver = this.f35972o;
        if (viewTreeObserver != null) {
            if (!viewTreeObserver.isAlive()) {
                this.f35972o = this.f35970m.getViewTreeObserver();
            }
            this.f35972o.removeGlobalOnLayoutListener(this.f35968i);
            this.f35972o = null;
        }
        this.f35970m.removeOnAttachStateChangeListener(this.j);
        PopupWindow.OnDismissListener onDismissListener = this.k;
        if (onDismissListener != null) {
            onDismissListener.onDismiss();
        }
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i3, KeyEvent keyEvent) {
        if (keyEvent.getAction() != 1 || i3 != 82) {
            return false;
        }
        dismiss();
        return true;
    }

    @Override // p167n.r
    public final void p(int i3) {
        this.f35976s = i3;
    }

    @Override // p167n.r
    public final void q(int i3) {
        this.f35967h.f7644f = i3;
    }

    @Override // p167n.r
    public final void r(PopupWindow.OnDismissListener onDismissListener) {
        this.k = onDismissListener;
    }

    @Override // p167n.r
    public final void s(boolean z10) {
        this.f35977t = z10;
    }

    @Override // p167n.z
    public final void show() {
        View view;
        if (isShowing()) {
            return;
        }
        if (this.f35973p || (view = this.f35969l) == null) {
            throw new IllegalStateException("StandardMenuPopup cannot be used without an anchor");
        }
        this.f35970m = view;
        L0 l3 = this.f35967h;
        B b10 = l3.f7660z;
        B b11 = l3.f7660z;
        b10.setOnDismissListener(this);
        l3.f7652p = this;
        l3.f7659y = true;
        b11.setFocusable(true);
        View view2 = this.f35970m;
        boolean z10 = this.f35972o == null;
        ViewTreeObserver viewTreeObserver = view2.getViewTreeObserver();
        this.f35972o = viewTreeObserver;
        if (z10) {
            viewTreeObserver.addOnGlobalLayoutListener(this.f35968i);
        }
        view2.addOnAttachStateChangeListener(this.j);
        l3.f7651o = view2;
        l3.f7648l = this.f35976s;
        boolean z11 = this.f35974q;
        Context context = this.f35962b;
        g gVar = this.f35963d;
        if (!z11) {
            this.f35975r = r.m(gVar, context, this.f35965f);
            this.f35974q = true;
        }
        l3.p(this.f35975r);
        b11.setInputMethodMode(2);
        Rect rect = this.f36081a;
        l3.x = rect != null ? new Rect(rect) : null;
        l3.show();
        C0354u0 c0354u0 = l3.c;
        c0354u0.setOnKeyListener(this);
        if (this.f35977t) {
            j jVar = this.c;
            if (jVar.f36037m != null) {
                FrameLayout frameLayout = (FrameLayout) LayoutInflater.from(context).inflate(R.layout.abc_popup_menu_header_item_layout, (ViewGroup) c0354u0, false);
                TextView textView = (TextView) frameLayout.findViewById(android.R.id.title);
                if (textView != null) {
                    textView.setText(jVar.f36037m);
                }
                frameLayout.setEnabled(false);
                c0354u0.addHeaderView(frameLayout, null, false);
            }
        }
        l3.j(gVar);
        l3.show();
    }

    @Override // p167n.r
    public final void t(int i3) {
        this.f35967h.f(i3);
    }

    @Override // p167n.v
    public final void c(Parcelable parcelable) {
    }

    @Override // p167n.r
    public final void k(j jVar) {
    }
}

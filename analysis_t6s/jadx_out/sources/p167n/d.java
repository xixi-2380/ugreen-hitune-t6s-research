package p167n;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Build;
import android.os.Handler;
import android.os.Parcelable;
import android.util.Log;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.appcompat.widget.B;
import androidx.appcompat.widget.C0354u0;
import androidx.appcompat.widget.I;
import androidx.appcompat.widget.I0;
import androidx.appcompat.widget.J0;
import androidx.appcompat.widget.L0;
import androidx.compose.ui.platform.ViewOnAttachStateChangeListenerC0835v;
import com.google.android.exoplayer2.AbstractC1141j;
import com.google.android.exoplayer2.P;
import com.ugreen.iot.R;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class d extends r implements View.OnKeyListener, PopupWindow.OnDismissListener {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f35995b;
    public final int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f35996d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f35997e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Handler f35998f;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public View f36004n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public View f36005o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f36006p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f36007q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f36008r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f36009s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f36010t;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f36012v;
    public u w;
    public ViewTreeObserver x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public PopupWindow.OnDismissListener f36013y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public boolean f36014z;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ArrayList f35999g = new ArrayList();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ArrayList f36000h = new ArrayList();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final I f36001i = new I(this, 2);
    public final ViewOnAttachStateChangeListenerC0835v j = new ViewOnAttachStateChangeListenerC0835v(this, 3);
    public final P k = new P(this, 23);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f36002l = 0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f36003m = 0;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f36011u = false;

    public d(Context context, View view, int i3, boolean z10) {
        this.f35995b = context;
        this.f36004n = view;
        this.f35996d = i3;
        this.f35997e = z10;
        this.f36006p = view.getLayoutDirection() != 1 ? 1 : 0;
        Resources resources = context.getResources();
        this.c = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(R.dimen.abc_config_prefDialogWidth));
        this.f35998f = new Handler();
    }

    @Override // p167n.v
    public final boolean a(C c) {
        for (C2151c c2151c : this.f36000h) {
            if (c == c2151c.f35994b) {
                c2151c.f35993a.c.requestFocus();
                return true;
            }
        }
        if (!c.hasVisibleItems()) {
            return false;
        }
        k(c);
        u uVar = this.w;
        if (uVar != null) {
            uVar.p(c);
        }
        return true;
    }

    @Override // p167n.v
    public final void b(j jVar, boolean z10) {
        ArrayList arrayList = this.f36000h;
        int size = arrayList.size();
        int i3 = 0;
        while (true) {
            if (i3 >= size) {
                i3 = -1;
                break;
            } else if (jVar == ((C2151c) arrayList.get(i3)).f35994b) {
                break;
            } else {
                i3++;
            }
        }
        if (i3 < 0) {
            return;
        }
        int i10 = i3 + 1;
        if (i10 < arrayList.size()) {
            ((C2151c) arrayList.get(i10)).f35994b.c(false);
        }
        C2151c c2151c = (C2151c) arrayList.remove(i3);
        j jVar2 = c2151c.f35994b;
        L0 l3 = c2151c.f35993a;
        B b10 = l3.f7660z;
        jVar2.r(this);
        if (this.f36014z) {
            I0.b(b10, null);
            b10.setAnimationStyle(0);
        }
        l3.dismiss();
        int size2 = arrayList.size();
        if (size2 > 0) {
            this.f36006p = ((C2151c) arrayList.get(size2 - 1)).c;
        } else {
            this.f36006p = this.f36004n.getLayoutDirection() == 1 ? 0 : 1;
        }
        if (size2 != 0) {
            if (z10) {
                ((C2151c) arrayList.get(0)).f35994b.c(false);
                return;
            }
            return;
        }
        dismiss();
        u uVar = this.w;
        if (uVar != null) {
            uVar.b(jVar, true);
        }
        ViewTreeObserver viewTreeObserver = this.x;
        if (viewTreeObserver != null) {
            if (viewTreeObserver.isAlive()) {
                this.x.removeGlobalOnLayoutListener(this.f36001i);
            }
            this.x = null;
        }
        this.f36005o.removeOnAttachStateChangeListener(this.j);
        this.f36013y.onDismiss();
    }

    @Override // p167n.z
    public final void dismiss() {
        ArrayList arrayList = this.f36000h;
        int size = arrayList.size();
        if (size > 0) {
            C2151c[] c2151cArr = (C2151c[]) arrayList.toArray(new C2151c[size]);
            for (int i3 = size - 1; i3 >= 0; i3--) {
                C2151c c2151c = c2151cArr[i3];
                if (c2151c.f35993a.f7660z.isShowing()) {
                    c2151c.f35993a.dismiss();
                }
            }
        }
    }

    @Override // p167n.v
    public final Parcelable e() {
        return null;
    }

    @Override // p167n.v
    public final void g(boolean z10) {
        Iterator it = this.f36000h.iterator();
        while (it.hasNext()) {
            ListAdapter adapter = ((C2151c) it.next()).f35993a.c.getAdapter();
            if (adapter instanceof HeaderViewListAdapter) {
                adapter = ((HeaderViewListAdapter) adapter).getWrappedAdapter();
            }
            ((g) adapter).notifyDataSetChanged();
        }
    }

    @Override // p167n.v
    public final boolean i() {
        return false;
    }

    @Override // p167n.z
    public final boolean isShowing() {
        ArrayList arrayList = this.f36000h;
        return arrayList.size() > 0 && ((C2151c) arrayList.get(0)).f35993a.f7660z.isShowing();
    }

    @Override // p167n.v
    public final void j(u uVar) {
        this.w = uVar;
    }

    @Override // p167n.r
    public final void k(j jVar) {
        jVar.b(this, this.f35995b);
        if (isShowing()) {
            u(jVar);
        } else {
            this.f35999g.add(jVar);
        }
    }

    @Override // p167n.z
    public final C0354u0 l() {
        ArrayList arrayList = this.f36000h;
        if (arrayList.isEmpty()) {
            return null;
        }
        return ((C2151c) AbstractC1141j.k(1, arrayList)).f35993a.c;
    }

    @Override // p167n.r
    public final void n(View view) {
        if (this.f36004n != view) {
            this.f36004n = view;
            this.f36003m = Gravity.getAbsoluteGravity(this.f36002l, view.getLayoutDirection());
        }
    }

    @Override // p167n.r
    public final void o(boolean z10) {
        this.f36011u = z10;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        C2151c c2151c;
        ArrayList arrayList = this.f36000h;
        int size = arrayList.size();
        int i3 = 0;
        while (true) {
            if (i3 >= size) {
                c2151c = null;
                break;
            }
            c2151c = (C2151c) arrayList.get(i3);
            if (!c2151c.f35993a.f7660z.isShowing()) {
                break;
            } else {
                i3++;
            }
        }
        if (c2151c != null) {
            c2151c.f35994b.c(false);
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
        if (this.f36002l != i3) {
            this.f36002l = i3;
            this.f36003m = Gravity.getAbsoluteGravity(i3, this.f36004n.getLayoutDirection());
        }
    }

    @Override // p167n.r
    public final void q(int i3) {
        this.f36007q = true;
        this.f36009s = i3;
    }

    @Override // p167n.r
    public final void r(PopupWindow.OnDismissListener onDismissListener) {
        this.f36013y = onDismissListener;
    }

    @Override // p167n.r
    public final void s(boolean z10) {
        this.f36012v = z10;
    }

    @Override // p167n.z
    public final void show() {
        if (isShowing()) {
            return;
        }
        ArrayList arrayList = this.f35999g;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            u((j) it.next());
        }
        arrayList.clear();
        View view = this.f36004n;
        this.f36005o = view;
        if (view != null) {
            boolean z10 = this.x == null;
            ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
            this.x = viewTreeObserver;
            if (z10) {
                viewTreeObserver.addOnGlobalLayoutListener(this.f36001i);
            }
            this.f36005o.addOnAttachStateChangeListener(this.j);
        }
    }

    @Override // p167n.r
    public final void t(int i3) {
        this.f36008r = true;
        this.f36010t = i3;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01e5  */
    /* JADX WARN: Code duplicated, block: B:101:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:111:0x0111 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:55:0x0105  */
    /* JADX WARN: Code duplicated, block: B:57:0x010d  */
    /* JADX WARN: Code duplicated, block: B:62:0x0123  */
    /* JADX WARN: Code duplicated, block: B:65:0x0152  */
    /* JADX WARN: Code duplicated, block: B:67:0x015e  */
    /* JADX WARN: Code duplicated, block: B:69:0x0161  */
    /* JADX WARN: Code duplicated, block: B:70:0x0163  */
    /* JADX WARN: Code duplicated, block: B:74:0x016b  */
    /* JADX WARN: Code duplicated, block: B:75:0x016d  */
    /* JADX WARN: Code duplicated, block: B:78:0x0177  */
    /* JADX WARN: Code duplicated, block: B:79:0x017c  */
    /* JADX WARN: Code duplicated, block: B:81:0x018f  */
    /* JADX WARN: Code duplicated, block: B:85:0x01b4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:86:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:87:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:88:0x01bc A[PHI: r5
  0x01bc: PHI (r5v17 int) = (r5v9 int), (r5v18 int) binds: [B:89:0x01be, B:87:0x01b8] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:89:0x01be A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:90:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:92:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:94:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:97:0x01dc  */
    public final void u(j jVar) {
        boolean z10;
        int i3;
        C2151c c2151c;
        View childAt;
        Rect rect;
        Rect rect2;
        int i10;
        B b10;
        C0354u0 c0354u0;
        int[] iArr;
        Rect rect3;
        int i11;
        boolean z11;
        int[] iArr2;
        int[] iArr3;
        int i12;
        int i13;
        int width;
        Method method;
        MenuItem item;
        g gVar;
        int headersCount;
        int firstVisiblePosition;
        Context context = this.f35995b;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        g gVar2 = new g(jVar, layoutInflaterFrom, this.f35997e, R.layout.abc_cascading_menu_item_layout);
        if (!isShowing() && this.f36011u) {
            gVar2.c = true;
        } else if (isShowing()) {
            int size = jVar.f36032f.size();
            int i14 = 0;
            while (true) {
                if (i14 >= size) {
                    z10 = false;
                    break;
                }
                MenuItem item2 = jVar.getItem(i14);
                if (item2.isVisible() && item2.getIcon() != null) {
                    z10 = true;
                    break;
                }
                i14++;
            }
            gVar2.c = z10;
        }
        int iM = r.m(gVar2, context, this.c);
        L0 l3 = new L0(context, null, this.f35996d, 0);
        l3.f7673C = this.k;
        l3.f7652p = this;
        l3.f7660z.setOnDismissListener(this);
        l3.f7651o = this.f36004n;
        l3.f7648l = this.f36003m;
        l3.f7659y = true;
        l3.f7660z.setFocusable(true);
        l3.f7660z.setInputMethodMode(2);
        l3.j(gVar2);
        l3.p(iM);
        l3.f7648l = this.f36003m;
        ArrayList arrayList = this.f36000h;
        if (arrayList.size() > 0) {
            c2151c = (C2151c) AbstractC1141j.k(1, arrayList);
            j jVar2 = c2151c.f35994b;
            int size2 = jVar2.f36032f.size();
            int i15 = 0;
            while (true) {
                if (i15 >= size2) {
                    item = null;
                    break;
                }
                item = jVar2.getItem(i15);
                if (item.hasSubMenu() && jVar == item.getSubMenu()) {
                    break;
                } else {
                    i15++;
                }
            }
            if (item == null) {
                i3 = 1;
                childAt = null;
            } else {
                C0354u0 c0354u1 = c2151c.f35993a.c;
                ListAdapter adapter = c0354u1.getAdapter();
                if (adapter instanceof HeaderViewListAdapter) {
                    HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
                    headersCount = headerViewListAdapter.getHeadersCount();
                    gVar = (g) headerViewListAdapter.getWrappedAdapter();
                } else {
                    gVar = (g) adapter;
                    headersCount = 0;
                }
                int count = gVar.getCount();
                i3 = 1;
                int i16 = 0;
                while (true) {
                    if (i16 >= count) {
                        i16 = -1;
                        break;
                    } else if (item == gVar.getItem(i16)) {
                        break;
                    } else {
                        i16++;
                    }
                }
                if (i16 != -1 && (firstVisiblePosition = (i16 + headersCount) - c0354u1.getFirstVisiblePosition()) >= 0 && firstVisiblePosition < c0354u1.getChildCount()) {
                    childAt = c0354u1.getChildAt(firstVisiblePosition);
                }
            }
            if (childAt != null) {
                i10 = Build.VERSION.SDK_INT;
                b10 = l3.f7660z;
                if (i10 <= 28) {
                    method = L0.f7672D;
                    if (method != null) {
                        try {
                            method.invoke(b10, Boolean.FALSE);
                        } catch (Exception unused) {
                            Log.i("MenuPopupWindow", "Could not invoke setTouchModal() on PopupWindow. Oh well.");
                        }
                    }
                } else {
                    J0.a(b10, false);
                }
                I0.a(l3.f7660z, null);
                c0354u0 = ((C2151c) arrayList.get(arrayList.size() - 1)).f35993a.c;
                iArr = new int[2];
                c0354u0.getLocationOnScreen(iArr);
                rect3 = new Rect();
                this.f36005o.getWindowVisibleDisplayFrame(rect3);
                if (this.f36006p == i3) {
                    if (c0354u0.getWidth() + iArr[0] + iM > rect3.right) {
                        i11 = 0;
                    } else {
                        i11 = 1;
                    }
                } else if (iArr[0] - iM < 0) {
                    i11 = 1;
                } else {
                    i11 = 0;
                }
                if (i11 == 1) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                this.f36006p = i11;
                if (Build.VERSION.SDK_INT >= 26) {
                    l3.f7651o = childAt;
                    i13 = 0;
                    i12 = 0;
                } else {
                    iArr2 = new int[2];
                    this.f36004n.getLocationOnScreen(iArr2);
                    iArr3 = new int[2];
                    childAt.getLocationOnScreen(iArr3);
                    if ((this.f36003m & 7) == 5) {
                        iArr2[0] = this.f36004n.getWidth() + iArr2[0];
                        iArr3[0] = childAt.getWidth() + iArr3[0];
                    }
                    i12 = iArr3[0] - iArr2[0];
                    i13 = iArr3[1] - iArr2[1];
                }
                if ((this.f36003m & 5) == 5) {
                    if (z11) {
                        width = i12 + iM;
                    } else {
                        iM = childAt.getWidth();
                        width = i12 - iM;
                    }
                } else if (z11) {
                    width = i12 + childAt.getWidth();
                } else {
                    width = i12 - iM;
                }
                l3.f7644f = width;
                l3.k = true;
                l3.j = true;
                l3.f(i13);
            } else {
                if (this.f36007q) {
                    l3.f7644f = this.f36009s;
                }
                if (this.f36008r) {
                    l3.f(this.f36010t);
                }
                rect = this.f36081a;
                if (rect != null) {
                    rect2 = new Rect(rect);
                } else {
                    rect2 = null;
                }
                l3.x = rect2;
            }
            arrayList.add(new C2151c(l3, jVar, this.f36006p));
            l3.show();
            C0354u0 c0354u2 = l3.c;
            c0354u2.setOnKeyListener(this);
            if (c2151c == null || !this.f36012v || jVar.f36037m == null) {
                return;
            }
            FrameLayout frameLayout = (FrameLayout) layoutInflaterFrom.inflate(R.layout.abc_popup_menu_header_item_layout, (ViewGroup) c0354u2, false);
            TextView textView = (TextView) frameLayout.findViewById(android.R.id.title);
            frameLayout.setEnabled(false);
            textView.setText(jVar.f36037m);
            c0354u2.addHeaderView(frameLayout, null, false);
            l3.show();
            return;
        }
        i3 = 1;
        c2151c = null;
        childAt = null;
        if (childAt != null) {
            i10 = Build.VERSION.SDK_INT;
            b10 = l3.f7660z;
            if (i10 <= 28) {
                method = L0.f7672D;
                if (method != null) {
                    method.invoke(b10, Boolean.FALSE);
                }
            } else {
                J0.a(b10, false);
            }
            I0.a(l3.f7660z, null);
            c0354u0 = ((C2151c) arrayList.get(arrayList.size() - 1)).f35993a.c;
            iArr = new int[2];
            c0354u0.getLocationOnScreen(iArr);
            rect3 = new Rect();
            this.f36005o.getWindowVisibleDisplayFrame(rect3);
            if (this.f36006p == i3) {
                if (c0354u0.getWidth() + iArr[0] + iM > rect3.right) {
                    i11 = 0;
                } else {
                    i11 = 1;
                }
            } else if (iArr[0] - iM < 0) {
                i11 = 1;
            } else {
                i11 = 0;
            }
            if (i11 == 1) {
                z11 = true;
            } else {
                z11 = false;
            }
            this.f36006p = i11;
            if (Build.VERSION.SDK_INT >= 26) {
                l3.f7651o = childAt;
                i13 = 0;
                i12 = 0;
            } else {
                iArr2 = new int[2];
                this.f36004n.getLocationOnScreen(iArr2);
                iArr3 = new int[2];
                childAt.getLocationOnScreen(iArr3);
                if ((this.f36003m & 7) == 5) {
                    iArr2[0] = this.f36004n.getWidth() + iArr2[0];
                    iArr3[0] = childAt.getWidth() + iArr3[0];
                }
                i12 = iArr3[0] - iArr2[0];
                i13 = iArr3[1] - iArr2[1];
            }
            if ((this.f36003m & 5) == 5) {
                if (z11) {
                    width = i12 + iM;
                } else {
                    iM = childAt.getWidth();
                    width = i12 - iM;
                }
            } else if (z11) {
                width = i12 + childAt.getWidth();
            } else {
                width = i12 - iM;
            }
            l3.f7644f = width;
            l3.k = true;
            l3.j = true;
            l3.f(i13);
        } else {
            if (this.f36007q) {
                l3.f7644f = this.f36009s;
            }
            if (this.f36008r) {
                l3.f(this.f36010t);
            }
            rect = this.f36081a;
            if (rect != null) {
                rect2 = new Rect(rect);
            } else {
                rect2 = null;
            }
            l3.x = rect2;
        }
        arrayList.add(new C2151c(l3, jVar, this.f36006p));
        l3.show();
        C0354u0 c0354u3 = l3.c;
        c0354u3.setOnKeyListener(this);
        if (c2151c == null) {
        }
    }

    @Override // p167n.v
    public final void c(Parcelable parcelable) {
    }
}

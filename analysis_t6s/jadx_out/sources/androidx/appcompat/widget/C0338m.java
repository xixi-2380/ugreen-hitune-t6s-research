package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.util.SparseBooleanArray;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.view.menu.ActionMenuItemView;
import com.ugreen.iot.R;
import java.util.ArrayList;

/* JADX INFO: renamed from: androidx.appcompat.widget.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0338m implements p167n.v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f7889a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Context f7890b;
    public p167n.j c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final LayoutInflater f7891d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public p167n.u f7892e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public p167n.x f7895h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f7896i;
    public C0334k j;
    public Drawable k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f7897l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f7898m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f7899n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f7900o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f7901p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f7902q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f7903r;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public C0326g f7905t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public C0326g f7906u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public RunnableC0330i f7907v;
    public C0328h w;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f7908y;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f7893f = R.layout.abc_action_menu_layout;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f7894g = R.layout.abc_action_menu_item_layout;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final SparseBooleanArray f7904s = new SparseBooleanArray();
    public final Ac.e x = new Ac.e(this, 19);

    public C0338m(Context context) {
        this.f7889a = context;
        this.f7891d = LayoutInflater.from(context);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p167n.v
    public final boolean a(p167n.C c) {
        boolean z10;
        if (c.hasVisibleItems()) {
            p167n.C c10 = c;
            while (true) {
                p167n.j jVar = c10.f35979z;
                if (jVar == this.c) {
                    break;
                }
                c10 = (p167n.C) jVar;
            }
            p167n.l lVar = c10.f35978A;
            ViewGroup viewGroup = (ViewGroup) this.f7895h;
            View view = null;
            view = null;
            if (viewGroup != null) {
                int childCount = viewGroup.getChildCount();
                for (int i3 = 0; i3 < childCount; i3++) {
                    View childAt = viewGroup.getChildAt(i3);
                    if ((childAt instanceof p167n.w) && ((p167n.w) childAt).getItemData() == lVar) {
                        view = childAt;
                        break;
                    }
                }
            }
            if (view != null) {
                this.f7908y = c.f35978A.f36052a;
                int size = c.f36032f.size();
                int i10 = 0;
                while (true) {
                    if (i10 >= size) {
                        z10 = false;
                        break;
                    }
                    MenuItem item = c.getItem(i10);
                    if (item.isVisible() && item.getIcon() != null) {
                        z10 = true;
                        break;
                    }
                    i10++;
                }
                C0326g c0326g = new C0326g(this, this.f7890b, c, view);
                this.f7906u = c0326g;
                c0326g.f36088g = z10;
                p167n.r rVar = c0326g.f36090i;
                if (rVar != null) {
                    rVar.o(z10);
                }
                C0326g c0326g2 = this.f7906u;
                if (!c0326g2.b()) {
                    if (c0326g2.f36086e == null) {
                        throw new IllegalStateException("MenuPopupHelper cannot be used without an anchor");
                    }
                    c0326g2.d(0, 0, false, false);
                }
                p167n.u uVar = this.f7892e;
                if (uVar != null) {
                    uVar.p(c);
                }
                return true;
            }
        }
        return false;
    }

    @Override // p167n.v
    public final void b(p167n.j jVar, boolean z10) {
        l();
        C0326g c0326g = this.f7906u;
        if (c0326g != null && c0326g.b()) {
            c0326g.f36090i.dismiss();
        }
        p167n.u uVar = this.f7892e;
        if (uVar != null) {
            uVar.b(jVar, z10);
        }
    }

    @Override // p167n.v
    public final void c(Parcelable parcelable) {
        int i3;
        MenuItem menuItemFindItem;
        if ((parcelable instanceof C0336l) && (i3 = ((C0336l) parcelable).f7888a) > 0 && (menuItemFindItem = this.c.findItem(i3)) != null) {
            a((p167n.C) menuItemFindItem.getSubMenu());
        }
    }

    @Override // p167n.v
    public final boolean d(p167n.l lVar) {
        return false;
    }

    @Override // p167n.v
    public final Parcelable e() {
        C0336l c0336l = new C0336l();
        c0336l.f7888a = this.f7908y;
        return c0336l;
    }

    @Override // p167n.v
    public final boolean f(p167n.l lVar) {
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p167n.v
    public final void g(boolean z10) {
        int i3;
        ViewGroup viewGroup = (ViewGroup) this.f7895h;
        ArrayList arrayList = null;
        boolean z11 = false;
        if (viewGroup != null) {
            p167n.j jVar = this.c;
            if (jVar != null) {
                jVar.i();
                ArrayList arrayListL = this.c.l();
                int size = arrayListL.size();
                i3 = 0;
                for (int i10 = 0; i10 < size; i10++) {
                    p167n.l lVar = (p167n.l) arrayListL.get(i10);
                    if ((lVar.x & 32) == 32) {
                        View childAt = viewGroup.getChildAt(i3);
                        p167n.l itemData = childAt instanceof p167n.w ? ((p167n.w) childAt).getItemData() : null;
                        View viewK = k(lVar, childAt, viewGroup);
                        if (lVar != itemData) {
                            viewK.setPressed(false);
                            viewK.jumpDrawablesToCurrentState();
                        }
                        if (viewK != childAt) {
                            ViewGroup viewGroup2 = (ViewGroup) viewK.getParent();
                            if (viewGroup2 != null) {
                                viewGroup2.removeView(viewK);
                            }
                            ((ViewGroup) this.f7895h).addView(viewK, i3);
                        }
                        i3++;
                    }
                }
            } else {
                i3 = 0;
            }
            while (i3 < viewGroup.getChildCount()) {
                if (viewGroup.getChildAt(i3) == this.j) {
                    i3++;
                } else {
                    viewGroup.removeViewAt(i3);
                }
            }
        }
        ((View) this.f7895h).requestLayout();
        p167n.j jVar2 = this.c;
        if (jVar2 != null) {
            jVar2.i();
            ArrayList arrayList2 = jVar2.f36035i;
            int size2 = arrayList2.size();
            for (int i11 = 0; i11 < size2; i11++) {
                p167n.m mVar = ((p167n.l) arrayList2.get(i11)).f36049A;
            }
        }
        p167n.j jVar3 = this.c;
        if (jVar3 != null) {
            jVar3.i();
            arrayList = jVar3.j;
        }
        if (this.f7898m && arrayList != null) {
            int size3 = arrayList.size();
            if (size3 == 1) {
                z11 = !((p167n.l) arrayList.get(0)).f36051C;
            } else if (size3 > 0) {
                z11 = true;
            }
        }
        if (z11) {
            if (this.j == null) {
                this.j = new C0334k(this, this.f7889a);
            }
            ViewGroup viewGroup3 = (ViewGroup) this.j.getParent();
            if (viewGroup3 != this.f7895h) {
                if (viewGroup3 != null) {
                    viewGroup3.removeView(this.j);
                }
                ActionMenuView actionMenuView = (ActionMenuView) this.f7895h;
                C0334k c0334k = this.j;
                actionMenuView.getClass();
                C0342o c0342oJ = ActionMenuView.j();
                c0342oJ.f7916a = true;
                actionMenuView.addView(c0334k, c0342oJ);
            }
        } else {
            C0334k c0334k2 = this.j;
            if (c0334k2 != null) {
                Object parent = c0334k2.getParent();
                Object obj = this.f7895h;
                if (parent == obj) {
                    ((ViewGroup) obj).removeView(this.j);
                }
            }
        }
        ((ActionMenuView) this.f7895h).setOverflowReserved(this.f7898m);
    }

    @Override // p167n.v
    public final int getId() {
        return this.f7896i;
    }

    @Override // p167n.v
    public final void h(Context context, p167n.j jVar) {
        this.f7890b = context;
        LayoutInflater.from(context);
        this.c = jVar;
        Resources resources = context.getResources();
        if (!this.f7899n) {
            this.f7898m = true;
        }
        int i3 = 2;
        this.f7900o = context.getResources().getDisplayMetrics().widthPixels / 2;
        Configuration configuration = context.getResources().getConfiguration();
        int i10 = configuration.screenWidthDp;
        int i11 = configuration.screenHeightDp;
        if (configuration.smallestScreenWidthDp > 600 || i10 > 600 || ((i10 > 960 && i11 > 720) || (i10 > 720 && i11 > 960))) {
            i3 = 5;
        } else if (i10 >= 500 || ((i10 > 640 && i11 > 480) || (i10 > 480 && i11 > 640))) {
            i3 = 4;
        } else if (i10 >= 360) {
            i3 = 3;
        }
        this.f7902q = i3;
        int measuredWidth = this.f7900o;
        if (this.f7898m) {
            if (this.j == null) {
                C0334k c0334k = new C0334k(this, this.f7889a);
                this.j = c0334k;
                if (this.f7897l) {
                    c0334k.setImageDrawable(this.k);
                    this.k = null;
                    this.f7897l = false;
                }
                int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
                this.j.measure(iMakeMeasureSpec, iMakeMeasureSpec);
            }
            measuredWidth -= this.j.getMeasuredWidth();
        } else {
            this.j = null;
        }
        this.f7901p = measuredWidth;
        float f10 = resources.getDisplayMetrics().density;
    }

    @Override // p167n.v
    public final boolean i() {
        int size;
        ArrayList arrayListL;
        int i3;
        boolean z10;
        C0338m c0338m = this;
        p167n.j jVar = c0338m.c;
        if (jVar != null) {
            arrayListL = jVar.l();
            size = arrayListL.size();
        } else {
            size = 0;
            arrayListL = null;
        }
        int i10 = c0338m.f7902q;
        int i11 = c0338m.f7901p;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        ViewGroup viewGroup = (ViewGroup) c0338m.f7895h;
        int i12 = 0;
        boolean z11 = false;
        int i13 = 0;
        int i14 = 0;
        while (true) {
            i3 = 2;
            z10 = true;
            if (i12 >= size) {
                break;
            }
            p167n.l lVar = (p167n.l) arrayListL.get(i12);
            int i15 = lVar.f36071y;
            if ((i15 & 2) == 2) {
                i13++;
            } else if ((i15 & 1) == 1) {
                i14++;
            } else {
                z11 = true;
            }
            if (c0338m.f7903r && lVar.f36051C) {
                i10 = 0;
            }
            i12++;
        }
        if (c0338m.f7898m && (z11 || i14 + i13 > i10)) {
            i10--;
        }
        int i16 = i10 - i13;
        SparseBooleanArray sparseBooleanArray = c0338m.f7904s;
        sparseBooleanArray.clear();
        int i17 = 0;
        int i18 = 0;
        while (i17 < size) {
            p167n.l lVar2 = (p167n.l) arrayListL.get(i17);
            int i19 = lVar2.f36071y;
            boolean z12 = (i19 & 2) == i3 ? z10 : false;
            int i20 = lVar2.f36053b;
            if (z12) {
                View viewK = c0338m.k(lVar2, null, viewGroup);
                viewK.measure(iMakeMeasureSpec, iMakeMeasureSpec);
                int measuredWidth = viewK.getMeasuredWidth();
                i11 -= measuredWidth;
                if (i18 == 0) {
                    i18 = measuredWidth;
                }
                if (i20 != 0) {
                    sparseBooleanArray.put(i20, z10);
                }
                lVar2.g(z10);
            } else {
                if ((i19 & 1) == z10) {
                    boolean z13 = sparseBooleanArray.get(i20);
                    boolean z14 = ((i16 > 0 || z13) && i11 > 0) ? z10 : false;
                    if (z14) {
                        View viewK2 = c0338m.k(lVar2, null, viewGroup);
                        viewK2.measure(iMakeMeasureSpec, iMakeMeasureSpec);
                        int measuredWidth2 = viewK2.getMeasuredWidth();
                        i11 -= measuredWidth2;
                        if (i18 == 0) {
                            i18 = measuredWidth2;
                        }
                        z14 &= i11 + i18 > 0;
                    }
                    if (z14 && i20 != 0) {
                        sparseBooleanArray.put(i20, true);
                    } else if (z13) {
                        sparseBooleanArray.put(i20, false);
                        for (int i21 = 0; i21 < i17; i21++) {
                            p167n.l lVar3 = (p167n.l) arrayListL.get(i21);
                            if (lVar3.f36053b == i20) {
                                if ((lVar3.x & 32) == 32) {
                                    i16++;
                                }
                                lVar3.g(false);
                            }
                        }
                    }
                    if (z14) {
                        i16--;
                    }
                    lVar2.g(z14);
                } else {
                    lVar2.g(false);
                }
                i17++;
                i3 = 2;
                c0338m = this;
                z10 = true;
            }
            i17++;
            i3 = 2;
            c0338m = this;
            z10 = true;
        }
        return z10;
    }

    @Override // p167n.v
    public final void j(p167n.u uVar) {
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final View k(p167n.l lVar, View view, ViewGroup viewGroup) {
        View actionView = lVar.getActionView();
        if (actionView == null || lVar.e()) {
            p167n.w wVar = view instanceof p167n.w ? (p167n.w) view : (p167n.w) this.f7891d.inflate(this.f7894g, viewGroup, false);
            wVar.c(lVar);
            ActionMenuItemView actionMenuItemView = (ActionMenuItemView) wVar;
            actionMenuItemView.setItemInvoker((ActionMenuView) this.f7895h);
            if (this.w == null) {
                this.w = new C0328h(this);
            }
            actionMenuItemView.setPopupCallback(this.w);
            actionView = (View) wVar;
        }
        actionView.setVisibility(lVar.f36051C ? 8 : 0);
        ViewGroup.LayoutParams layoutParams = actionView.getLayoutParams();
        ((ActionMenuView) viewGroup).getClass();
        if (!(layoutParams instanceof C0342o)) {
            actionView.setLayoutParams(ActionMenuView.k(layoutParams));
        }
        return actionView;
    }

    public final boolean l() {
        Object obj;
        RunnableC0330i runnableC0330i = this.f7907v;
        if (runnableC0330i != null && (obj = this.f7895h) != null) {
            ((View) obj).removeCallbacks(runnableC0330i);
            this.f7907v = null;
            return true;
        }
        C0326g c0326g = this.f7905t;
        if (c0326g == null) {
            return false;
        }
        if (c0326g.b()) {
            c0326g.f36090i.dismiss();
        }
        return true;
    }

    public final boolean m() {
        C0326g c0326g = this.f7905t;
        return c0326g != null && c0326g.b();
    }

    public final boolean n() {
        p167n.j jVar;
        if (!this.f7898m || m() || (jVar = this.c) == null || this.f7895h == null || this.f7907v != null) {
            return false;
        }
        jVar.i();
        if (jVar.j.isEmpty()) {
            return false;
        }
        RunnableC0330i runnableC0330i = new RunnableC0330i(this, new C0326g(this, this.f7890b, this.c, this.j));
        this.f7907v = runnableC0330i;
        ((View) this.f7895h).post(runnableC0330i);
        return true;
    }
}

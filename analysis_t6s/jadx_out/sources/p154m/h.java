package p154m;

import D0.c;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.os.Build;
import android.util.Log;
import android.view.InflateException;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import androidx.core.view.AbstractC0895s;
import java.lang.reflect.Constructor;
import p122j0.a;
import p167n.l;
import p167n.m;
import p167n.q;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public CharSequence f35790A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public CharSequence f35791B;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public final /* synthetic */ i f35794E;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Menu f35795a;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f35801h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f35802i;
    public int j;
    public CharSequence k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public CharSequence f35803l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f35804m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public char f35805n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f35806o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public char f35807p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f35808q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f35809r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f35810s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f35811t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f35812u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f35813v;
    public int w;
    public String x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public String f35814y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public m f35815z;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public ColorStateList f35792C = null;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public PorterDuff.Mode f35793D = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f35796b = 0;
    public int c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f35797d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f35798e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f35799f = true;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f35800g = true;

    public h(i iVar, Menu menu) {
        this.f35794E = iVar;
        this.f35795a = menu;
    }

    public final Object a(String str, Class[] clsArr, Object[] objArr) {
        try {
            Constructor<?> constructor = Class.forName(str, false, this.f35794E.c.getClassLoader()).getConstructor(clsArr);
            constructor.setAccessible(true);
            return constructor.newInstance(objArr);
        } catch (Exception e10) {
            Log.w("SupportMenuInflater", "Cannot instantiate class: " + str, e10);
            return null;
        }
    }

    public final void b(MenuItem menuItem) {
        i iVar = this.f35794E;
        Context context = iVar.c;
        boolean z10 = false;
        menuItem.setChecked(this.f35810s).setVisible(this.f35811t).setEnabled(this.f35812u).setCheckable(this.f35809r >= 1).setTitleCondensed(this.f35803l).setIcon(this.f35804m);
        int i3 = this.f35813v;
        if (i3 >= 0) {
            menuItem.setShowAsAction(i3);
        }
        if (this.f35814y != null) {
            if (context.isRestricted()) {
                throw new IllegalStateException("The android:onClick attribute cannot be used within a restricted context");
            }
            if (iVar.f35820d == null) {
                iVar.f35820d = i.a(context);
            }
            Object obj = iVar.f35820d;
            String str = this.f35814y;
            g gVar = new g();
            gVar.f35788a = obj;
            Class<?> cls = obj.getClass();
            try {
                gVar.f35789b = cls.getMethod(str, g.c);
                menuItem.setOnMenuItemClickListener(gVar);
            } catch (Exception e10) {
                StringBuilder sbS = c.s("Couldn't resolve menu item onClick handler ", str, " in class ");
                sbS.append(cls.getName());
                InflateException inflateException = new InflateException(sbS.toString());
                inflateException.initCause(e10);
                throw inflateException;
            }
        }
        if (this.f35809r >= 2) {
            if (menuItem instanceof l) {
                ((l) menuItem).f(true);
            } else if (menuItem instanceof q) {
                q qVar = (q) menuItem;
                a aVar = qVar.c;
                try {
                    if (qVar.f36080d == null) {
                        qVar.f36080d = aVar.getClass().getDeclaredMethod("setExclusiveCheckable", Boolean.TYPE);
                    }
                    qVar.f36080d.invoke(aVar, Boolean.TRUE);
                } catch (Exception e11) {
                    Log.w("MenuItemWrapper", "Error while calling setExclusiveCheckable", e11);
                }
            }
        }
        String str2 = this.x;
        if (str2 != null) {
            menuItem.setActionView((View) a(str2, i.f35816e, iVar.f35818a));
            z10 = true;
        }
        int i10 = this.w;
        if (i10 > 0) {
            if (z10) {
                Log.w("SupportMenuInflater", "Ignoring attribute 'itemActionViewLayout'. Action view already specified.");
            } else {
                menuItem.setActionView(i10);
            }
        }
        m mVar = this.f35815z;
        if (mVar != null) {
            if (menuItem instanceof a) {
                ((a) menuItem).b(mVar);
            } else {
                Log.w("MenuItemCompat", "setActionProvider: item does not implement SupportMenuItem; ignoring");
            }
        }
        CharSequence charSequence = this.f35790A;
        boolean z11 = menuItem instanceof a;
        if (z11) {
            ((a) menuItem).setContentDescription(charSequence);
        } else if (Build.VERSION.SDK_INT >= 26) {
            AbstractC0895s.d(menuItem, charSequence);
        }
        CharSequence charSequence2 = this.f35791B;
        if (z11) {
            ((a) menuItem).setTooltipText(charSequence2);
        } else if (Build.VERSION.SDK_INT >= 26) {
            AbstractC0895s.h(menuItem, charSequence2);
        }
        char c = this.f35805n;
        int i11 = this.f35806o;
        if (z11) {
            ((a) menuItem).setAlphabeticShortcut(c, i11);
        } else if (Build.VERSION.SDK_INT >= 26) {
            AbstractC0895s.c(menuItem, c, i11);
        }
        char c10 = this.f35807p;
        int i12 = this.f35808q;
        if (z11) {
            ((a) menuItem).setNumericShortcut(c10, i12);
        } else if (Build.VERSION.SDK_INT >= 26) {
            AbstractC0895s.g(menuItem, c10, i12);
        }
        PorterDuff.Mode mode = this.f35793D;
        if (mode != null) {
            if (z11) {
                ((a) menuItem).setIconTintMode(mode);
            } else if (Build.VERSION.SDK_INT >= 26) {
                AbstractC0895s.f(menuItem, mode);
            }
        }
        ColorStateList colorStateList = this.f35792C;
        if (colorStateList != null) {
            if (z11) {
                ((a) menuItem).setIconTintList(colorStateList);
            } else if (Build.VERSION.SDK_INT >= 26) {
                AbstractC0895s.e(menuItem, colorStateList);
            }
        }
    }
}

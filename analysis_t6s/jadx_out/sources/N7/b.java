package N7;

import android.graphics.drawable.Drawable;
import android.view.MenuItem;
import android.view.ViewGroup;
import androidx.fragment.app.H;
import com.facebook.react.uimanager.ThemedReactContext;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.reflect.y;
import kotlin.text.q;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b extends ViewGroup implements L7.b {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final /* synthetic */ y[] f3757l;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ThemedReactContext f3758a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public WeakReference f3759b;
    public d c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f3760d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final a f3761e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final a f3762f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final a f3763g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final a f3764h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final a f3765i;
    public final a j;
    public boolean k;

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(b.class, "tabTitle", "getTabTitle()Ljava/lang/String;", 0);
        kotlin.jvm.internal.l lVar = kotlin.jvm.internal.k.f33897a;
        f3757l = new y[]{lVar.e(mutablePropertyReference1Impl), androidx.compose.foundation.text.o.y(b.class, "badgeValue", "getBadgeValue()Ljava/lang/String;", 0, lVar), androidx.compose.foundation.text.o.y(b.class, "tabBarItemBadgeTextColor", "getTabBarItemBadgeTextColor()Ljava/lang/Integer;", 0, lVar), androidx.compose.foundation.text.o.y(b.class, "tabBarItemBadgeBackgroundColor", "getTabBarItemBadgeBackgroundColor()Ljava/lang/Integer;", 0, lVar), androidx.compose.foundation.text.o.y(b.class, "drawableIconResourceName", "getDrawableIconResourceName()Ljava/lang/String;", 0, lVar), androidx.compose.foundation.text.o.y(b.class, "icon", "getIcon()Landroid/graphics/drawable/Drawable;", 0, lVar)};
    }

    public b(ThemedReactContext themedReactContext) {
        super(themedReactContext);
        this.f3758a = themedReactContext;
        this.f3759b = new WeakReference(null);
        this.f3761e = new a(this, 0);
        this.f3762f = new a(this, 1);
        this.f3763g = new a(this, 2);
        this.f3764h = new a(this, 3);
        this.f3765i = new a(this, 4);
        this.j = new a(this, 5);
    }

    public static final void a(b bVar, Object obj, Object obj2) {
        c cVar;
        if (kotlin.jvm.internal.h.b(obj2, obj) || (cVar = (c) bVar.f3759b.get()) == null) {
            return;
        }
        m mVar = (m) cVar;
        Iterator it = mVar.f3786h.iterator();
        int i3 = 0;
        while (true) {
            if (!it.hasNext()) {
                i3 = -1;
                break;
            } else if (((e) it.next()).f3766b == bVar) {
                break;
            } else {
                i3++;
            }
        }
        Integer numValueOf = Integer.valueOf(i3);
        if (i3 == -1) {
            numValueOf = null;
        }
        MenuItem menuItemFindItem = numValueOf != null ? mVar.f3782d.getMenu().findItem(numValueOf.intValue()) : null;
        if (menuItemFindItem != null) {
            mVar.f3788l.K(menuItemFindItem, bVar);
        }
    }

    @Override // L7.b
    public H getAssociatedFragment() {
        c cVar = (c) this.f3759b.get();
        Object obj = null;
        if (cVar == null) {
            return null;
        }
        for (Object obj2 : ((m) cVar).f3786h) {
            if (((e) obj2).f3766b == this) {
                obj = obj2;
                break;
            }
        }
        return (e) obj;
    }

    public final String getBadgeValue() {
        return (String) this.f3762f.getValue(this, f3757l[1]);
    }

    public final String getDrawableIconResourceName() {
        return (String) this.f3765i.getValue(this, f3757l[4]);
    }

    public final d getEventEmitter$react_native_screens_release() {
        d dVar = this.c;
        if (dVar != null) {
            return dVar;
        }
        kotlin.jvm.internal.h.n("eventEmitter");
        throw null;
    }

    public final Drawable getIcon() {
        return (Drawable) this.j.getValue(this, f3757l[5]);
    }

    public final ThemedReactContext getReactContext() {
        return this.f3758a;
    }

    public final Integer getTabBarItemBadgeBackgroundColor() {
        return (Integer) this.f3764h.getValue(this, f3757l[3]);
    }

    public final Integer getTabBarItemBadgeTextColor() {
        return (Integer) this.f3763g.getValue(this, f3757l[2]);
    }

    public final String getTabKey() {
        return this.f3760d;
    }

    public final String getTabTitle() {
        return (String) this.f3761e.getValue(this, f3757l[0]);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        String message = "TabScreen [" + getId() + "] attached to window";
        kotlin.jvm.internal.h.g(message, "message");
        super.onAttachedToWindow();
    }

    public final void setBadgeValue(String str) {
        this.f3762f.setValue(this, f3757l[1], str);
    }

    public final void setDrawableIconResourceName(String str) {
        this.f3765i.setValue(this, f3757l[4], str);
    }

    public final void setEventEmitter$react_native_screens_release(d dVar) {
        kotlin.jvm.internal.h.g(dVar, "<set-?>");
        this.c = dVar;
    }

    public final void setFocusedTab(boolean z10) {
        if (this.k != z10) {
            this.k = z10;
            c cVar = (c) this.f3759b.get();
            if (cVar != null) {
                k kVar = ((m) cVar).f3781b;
                kVar.b();
                kVar.c();
            }
        }
    }

    public final void setIcon(Drawable drawable) {
        this.j.setValue(this, f3757l[5], drawable);
    }

    public final void setTabBarItemBadgeBackgroundColor(Integer num) {
        this.f3764h.setValue(this, f3757l[3], num);
    }

    public final void setTabBarItemBadgeTextColor(Integer num) {
        this.f3763g.setValue(this, f3757l[2], num);
    }

    public final void setTabKey(String str) {
        if (str != null && q.N0(str)) {
            str = null;
        }
        this.f3760d = str;
    }

    public final void setTabScreenDelegate$react_native_screens_release(c cVar) {
        this.f3759b = new WeakReference(cVar);
    }

    public final void setTabTitle(String str) {
        this.f3761e.setValue(this, f3757l[0], str);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i3, int i10, int i11, int i12) {
    }
}

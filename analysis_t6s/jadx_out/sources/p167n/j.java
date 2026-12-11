package p167n;

import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Log;
import android.util.SparseArray;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.core.view.AbstractC0874g0;
import androidx.core.view.AbstractC0881k;
import java.lang.ref.WeakReference;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class j implements Menu {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final int[] f36027y = {1, 4, 5, 3, 2, 0};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f36028a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Resources f36029b;
    public boolean c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f36030d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public h f36031e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ArrayList f36032f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ArrayList f36033g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f36034h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ArrayList f36035i;
    public final ArrayList j;
    public boolean k;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public CharSequence f36037m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Drawable f36038n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public View f36039o;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public l f36046v;
    public boolean x;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f36036l = 0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f36040p = false;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f36041q = false;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f36042r = false;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f36043s = false;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final ArrayList f36044t = new ArrayList();

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final CopyOnWriteArrayList f36045u = new CopyOnWriteArrayList();
    public boolean w = false;

    public j(Context context) {
        boolean zF;
        boolean z10 = false;
        this.f36028a = context;
        Resources resources = context.getResources();
        this.f36029b = resources;
        this.f36032f = new ArrayList();
        this.f36033g = new ArrayList();
        this.f36034h = true;
        this.f36035i = new ArrayList();
        this.j = new ArrayList();
        this.k = true;
        if (resources.getConfiguration().keyboard != 1) {
            ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
            Method method = AbstractC0874g0.f12750a;
            if (Build.VERSION.SDK_INT >= 28) {
                zF = AbstractC0881k.f(viewConfiguration);
            } else {
                Resources resources2 = context.getResources();
                int identifier = resources2.getIdentifier("config_showMenuShortcutsWhenKeyboardPresent", "bool", "android");
                zF = identifier != 0 && resources2.getBoolean(identifier);
            }
            if (zF) {
                z10 = true;
            }
        }
        this.f36030d = z10;
    }

    public l a(int i3, int i10, int i11, CharSequence charSequence) {
        int i12;
        int i13 = ((-65536) & i11) >> 16;
        if (i13 < 0 || i13 >= 6) {
            throw new IllegalArgumentException("order does not contain a valid category.");
        }
        int i14 = (f36027y[i13] << 16) | (65535 & i11);
        l lVar = new l(this, i3, i10, i11, i14, charSequence, this.f36036l);
        ArrayList arrayList = this.f36032f;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (((l) arrayList.get(size)).f36054d <= i14) {
                i12 = size + 1;
                arrayList.add(i12, lVar);
                p(true);
                return lVar;
            }
        }
        i12 = 0;
        arrayList.add(i12, lVar);
        p(true);
        return lVar;
    }

    @Override // android.view.Menu
    public final MenuItem add(CharSequence charSequence) {
        return a(0, 0, 0, charSequence);
    }

    @Override // android.view.Menu
    public final int addIntentOptions(int i3, int i10, int i11, ComponentName componentName, Intent[] intentArr, Intent intent, int i12, MenuItem[] menuItemArr) {
        int i13;
        PackageManager packageManager = this.f36028a.getPackageManager();
        List<ResolveInfo> listQueryIntentActivityOptions = packageManager.queryIntentActivityOptions(componentName, intentArr, intent, 0);
        int size = listQueryIntentActivityOptions != null ? listQueryIntentActivityOptions.size() : 0;
        if ((i12 & 1) == 0) {
            removeGroup(i3);
        }
        for (int i14 = 0; i14 < size; i14++) {
            ResolveInfo resolveInfo = listQueryIntentActivityOptions.get(i14);
            int i15 = resolveInfo.specificIndex;
            Intent intent2 = new Intent(i15 < 0 ? intent : intentArr[i15]);
            ActivityInfo activityInfo = resolveInfo.activityInfo;
            intent2.setComponent(new ComponentName(activityInfo.applicationInfo.packageName, activityInfo.name));
            l lVarA = a(i3, i10, i11, resolveInfo.loadLabel(packageManager));
            lVarA.setIcon(resolveInfo.loadIcon(packageManager));
            lVarA.f36057g = intent2;
            if (menuItemArr != null && (i13 = resolveInfo.specificIndex) >= 0) {
                menuItemArr[i13] = lVarA;
            }
        }
        return size;
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(CharSequence charSequence) {
        return addSubMenu(0, 0, 0, charSequence);
    }

    public final void b(v vVar, Context context) {
        this.f36045u.add(new WeakReference(vVar));
        vVar.h(context, this);
        this.k = true;
    }

    public final void c(boolean z10) {
        if (this.f36043s) {
            return;
        }
        this.f36043s = true;
        CopyOnWriteArrayList<WeakReference> copyOnWriteArrayList = this.f36045u;
        for (WeakReference weakReference : copyOnWriteArrayList) {
            v vVar = (v) weakReference.get();
            if (vVar == null) {
                copyOnWriteArrayList.remove(weakReference);
            } else {
                vVar.b(this, z10);
            }
        }
        this.f36043s = false;
    }

    @Override // android.view.Menu
    public final void clear() {
        l lVar = this.f36046v;
        if (lVar != null) {
            d(lVar);
        }
        this.f36032f.clear();
        p(true);
    }

    public final void clearHeader() {
        this.f36038n = null;
        this.f36037m = null;
        this.f36039o = null;
        p(false);
    }

    @Override // android.view.Menu
    public final void close() {
        c(true);
    }

    public boolean d(l lVar) {
        CopyOnWriteArrayList<WeakReference> copyOnWriteArrayList = this.f36045u;
        boolean zF = false;
        if (!copyOnWriteArrayList.isEmpty() && this.f36046v == lVar) {
            w();
            for (WeakReference weakReference : copyOnWriteArrayList) {
                v vVar = (v) weakReference.get();
                if (vVar != null) {
                    zF = vVar.f(lVar);
                    if (zF) {
                        break;
                    }
                } else {
                    copyOnWriteArrayList.remove(weakReference);
                }
            }
            v();
            if (zF) {
                this.f36046v = null;
            }
        }
        return zF;
    }

    public boolean e(j jVar, MenuItem menuItem) {
        h hVar = this.f36031e;
        return hVar != null && hVar.i(jVar, menuItem);
    }

    public boolean f(l lVar) {
        CopyOnWriteArrayList<WeakReference> copyOnWriteArrayList = this.f36045u;
        boolean zD = false;
        if (copyOnWriteArrayList.isEmpty()) {
            return false;
        }
        w();
        for (WeakReference weakReference : copyOnWriteArrayList) {
            v vVar = (v) weakReference.get();
            if (vVar != null) {
                zD = vVar.d(lVar);
                if (zD) {
                    break;
                }
            } else {
                copyOnWriteArrayList.remove(weakReference);
            }
        }
        v();
        if (zD) {
            this.f36046v = lVar;
        }
        return zD;
    }

    @Override // android.view.Menu
    public final MenuItem findItem(int i3) {
        MenuItem menuItemFindItem;
        ArrayList arrayList = this.f36032f;
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            l lVar = (l) arrayList.get(i10);
            if (lVar.f36052a == i3) {
                return lVar;
            }
            if (lVar.hasSubMenu() && (menuItemFindItem = lVar.f36063o.findItem(i3)) != null) {
                return menuItemFindItem;
            }
        }
        return null;
    }

    public final l g(int i3, KeyEvent keyEvent) {
        ArrayList arrayList = this.f36044t;
        arrayList.clear();
        h(arrayList, i3, keyEvent);
        if (arrayList.isEmpty()) {
            return null;
        }
        int metaState = keyEvent.getMetaState();
        KeyCharacterMap.KeyData keyData = new KeyCharacterMap.KeyData();
        keyEvent.getKeyData(keyData);
        int size = arrayList.size();
        if (size == 1) {
            return (l) arrayList.get(0);
        }
        boolean zN = n();
        for (int i10 = 0; i10 < size; i10++) {
            l lVar = (l) arrayList.get(i10);
            char c = zN ? lVar.j : lVar.f36058h;
            char[] cArr = keyData.meta;
            if ((c == cArr[0] && (metaState & 2) == 0) || ((c == cArr[2] && (metaState & 2) != 0) || (zN && c == '\b' && i3 == 67))) {
                return lVar;
            }
        }
        return null;
    }

    @Override // android.view.Menu
    public final MenuItem getItem(int i3) {
        return (MenuItem) this.f36032f.get(i3);
    }

    public final void h(List list, int i3, KeyEvent keyEvent) {
        boolean zN = n();
        int modifiers = keyEvent.getModifiers();
        KeyCharacterMap.KeyData keyData = new KeyCharacterMap.KeyData();
        if (keyEvent.getKeyData(keyData) || i3 == 67) {
            ArrayList arrayList = this.f36032f;
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                l lVar = (l) arrayList.get(i10);
                if (lVar.hasSubMenu()) {
                    lVar.f36063o.h(list, i3, keyEvent);
                }
                char c = zN ? lVar.j : lVar.f36058h;
                if ((modifiers & 69647) == ((zN ? lVar.k : lVar.f36059i) & 69647) && c != 0) {
                    char[] cArr = keyData.meta;
                    if ((c == cArr[0] || c == cArr[2] || (zN && c == '\b' && i3 == 67)) && lVar.isEnabled()) {
                        list.add(lVar);
                    }
                }
            }
        }
    }

    @Override // android.view.Menu
    public final boolean hasVisibleItems() {
        if (this.x) {
            return true;
        }
        ArrayList arrayList = this.f36032f;
        int size = arrayList.size();
        for (int i3 = 0; i3 < size; i3++) {
            if (((l) arrayList.get(i3)).isVisible()) {
                return true;
            }
        }
        return false;
    }

    public final void i() {
        ArrayList arrayListL = l();
        if (this.k) {
            CopyOnWriteArrayList<WeakReference> copyOnWriteArrayList = this.f36045u;
            boolean zI = false;
            for (WeakReference weakReference : copyOnWriteArrayList) {
                v vVar = (v) weakReference.get();
                if (vVar == null) {
                    copyOnWriteArrayList.remove(weakReference);
                } else {
                    zI |= vVar.i();
                }
            }
            ArrayList arrayList = this.f36035i;
            ArrayList arrayList2 = this.j;
            if (zI) {
                arrayList.clear();
                arrayList2.clear();
                int size = arrayListL.size();
                for (int i3 = 0; i3 < size; i3++) {
                    l lVar = (l) arrayListL.get(i3);
                    if ((lVar.x & 32) == 32) {
                        arrayList.add(lVar);
                    } else {
                        arrayList2.add(lVar);
                    }
                }
            } else {
                arrayList.clear();
                arrayList2.clear();
                arrayList2.addAll(l());
            }
            this.k = false;
        }
    }

    @Override // android.view.Menu
    public final boolean isShortcutKey(int i3, KeyEvent keyEvent) {
        return g(i3, keyEvent) != null;
    }

    public String j() {
        return "android:menu:actionviewstates";
    }

    public final ArrayList l() {
        boolean z10 = this.f36034h;
        ArrayList arrayList = this.f36033g;
        if (!z10) {
            return arrayList;
        }
        arrayList.clear();
        ArrayList arrayList2 = this.f36032f;
        int size = arrayList2.size();
        for (int i3 = 0; i3 < size; i3++) {
            l lVar = (l) arrayList2.get(i3);
            if (lVar.isVisible()) {
                arrayList.add(lVar);
            }
        }
        this.f36034h = false;
        this.k = true;
        return arrayList;
    }

    public boolean m() {
        return this.w;
    }

    public boolean n() {
        return this.c;
    }

    public boolean o() {
        return this.f36030d;
    }

    public final void p(boolean z10) {
        if (this.f36040p) {
            this.f36041q = true;
            if (z10) {
                this.f36042r = true;
                return;
            }
            return;
        }
        if (z10) {
            this.f36034h = true;
            this.k = true;
        }
        CopyOnWriteArrayList<WeakReference> copyOnWriteArrayList = this.f36045u;
        if (copyOnWriteArrayList.isEmpty()) {
            return;
        }
        w();
        for (WeakReference weakReference : copyOnWriteArrayList) {
            v vVar = (v) weakReference.get();
            if (vVar == null) {
                copyOnWriteArrayList.remove(weakReference);
            } else {
                vVar.g(z10);
            }
        }
        v();
    }

    @Override // android.view.Menu
    public final boolean performIdentifierAction(int i3, int i10) {
        return q(findItem(i3), null, i10);
    }

    @Override // android.view.Menu
    public final boolean performShortcut(int i3, KeyEvent keyEvent, int i10) {
        l lVarG = g(i3, keyEvent);
        boolean zQ = lVarG != null ? q(lVarG, null, i10) : false;
        if ((i10 & 2) != 0) {
            c(true);
        }
        return zQ;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x001a  */
    /* JADX WARN: Code duplicated, block: B:32:0x0051  */
    /* JADX WARN: Code duplicated, block: B:35:0x0058  */
    /* JADX WARN: Code duplicated, block: B:37:0x005f  */
    /* JADX WARN: Code duplicated, block: B:38:0x0064  */
    /* JADX WARN: Code duplicated, block: B:45:0x0075  */
    /* JADX WARN: Code duplicated, block: B:47:0x0079  */
    /* JADX WARN: Code duplicated, block: B:50:0x0082  */
    /* JADX WARN: Code duplicated, block: B:53:0x0094  */
    /* JADX WARN: Code duplicated, block: B:57:0x00a2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:58:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:62:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:69:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:75:0x00c4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:76:0x00c6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:77:0x00c0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:79:0x00ac A[SYNTHETIC] */
    public final boolean q(MenuItem menuItem, v vVar, int i3) {
        m mVar;
        boolean zExpandActionView;
        m mVar2;
        boolean z10;
        C c;
        CopyOnWriteArrayList<WeakReference> copyOnWriteArrayList;
        v vVar2;
        l lVar = (l) menuItem;
        boolean zA = false;
        if (lVar == null || !lVar.isEnabled()) {
            return false;
        }
        j jVar = lVar.f36062n;
        MenuItem.OnMenuItemClickListener onMenuItemClickListener = lVar.f36064p;
        if ((onMenuItemClickListener == null || !onMenuItemClickListener.onMenuItemClick(lVar)) && !jVar.e(jVar, lVar)) {
            Intent intent = lVar.f36057g;
            if (intent != null) {
                try {
                    jVar.f36028a.startActivity(intent);
                } catch (ActivityNotFoundException e10) {
                    Log.e("MenuItemImpl", "Can't find activity to handle intent; ignoring", e10);
                    mVar = lVar.f36049A;
                    if (mVar == null) {
                    }
                    zExpandActionView = false;
                    mVar2 = lVar.f36049A;
                    if (mVar2 == null) {
                        z10 = false;
                    } else {
                        z10 = false;
                    }
                    if (lVar.e()) {
                        zExpandActionView |= lVar.expandActionView();
                        if (zExpandActionView) {
                            c(true);
                        }
                    } else if (lVar.hasSubMenu()) {
                        if ((i3 & 4) == 0) {
                            c(false);
                        }
                        if (!lVar.hasSubMenu()) {
                            C c10 = new C(this.f36028a, this, lVar);
                            lVar.f36063o = c10;
                            c10.setHeaderTitle(lVar.f36055e);
                        }
                        c = lVar.f36063o;
                        if (z10) {
                            mVar2.f36074b.onPrepareSubMenu(c);
                        }
                        copyOnWriteArrayList = this.f36045u;
                        if (!copyOnWriteArrayList.isEmpty()) {
                            if (vVar != null) {
                            }
                            for (WeakReference weakReference : copyOnWriteArrayList) {
                                vVar2 = (v) weakReference.get();
                                if (vVar2 == null) {
                                    copyOnWriteArrayList.remove(weakReference);
                                } else if (!zA) {
                                    zA = vVar2.a(c);
                                }
                            }
                        }
                        zExpandActionView |= zA;
                        if (!zExpandActionView) {
                            c(true);
                        }
                    } else {
                        if ((i3 & 4) == 0) {
                            c(false);
                        }
                        if (!lVar.hasSubMenu()) {
                            C c11 = new C(this.f36028a, this, lVar);
                            lVar.f36063o = c11;
                            c11.setHeaderTitle(lVar.f36055e);
                        }
                        c = lVar.f36063o;
                        if (z10) {
                            mVar2.f36074b.onPrepareSubMenu(c);
                        }
                        copyOnWriteArrayList = this.f36045u;
                        if (!copyOnWriteArrayList.isEmpty()) {
                            zA = vVar != null ? vVar.a(c) : false;
                            while (r8.hasNext()) {
                                vVar2 = (v) weakReference.get();
                                if (vVar2 == null) {
                                    copyOnWriteArrayList.remove(weakReference);
                                } else if (!zA) {
                                    zA = vVar2.a(c);
                                }
                            }
                        }
                        zExpandActionView |= zA;
                        if (!zExpandActionView) {
                            c(true);
                        }
                    }
                    return zExpandActionView;
                }
                zExpandActionView = true;
            } else {
                mVar = lVar.f36049A;
                if (mVar == null && mVar.f36074b.onPerformDefaultAction()) {
                    zExpandActionView = true;
                } else {
                    zExpandActionView = false;
                }
            }
        } else {
            zExpandActionView = true;
        }
        mVar2 = lVar.f36049A;
        if (mVar2 == null && mVar2.f36074b.hasSubMenu()) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (lVar.e()) {
            zExpandActionView |= lVar.expandActionView();
            if (zExpandActionView) {
                c(true);
            }
        } else if (lVar.hasSubMenu() || z10) {
            if ((i3 & 4) == 0) {
                c(false);
            }
            if (!lVar.hasSubMenu()) {
                C c12 = new C(this.f36028a, this, lVar);
                lVar.f36063o = c12;
                c12.setHeaderTitle(lVar.f36055e);
            }
            c = lVar.f36063o;
            if (z10) {
                mVar2.f36074b.onPrepareSubMenu(c);
            }
            copyOnWriteArrayList = this.f36045u;
            if (!copyOnWriteArrayList.isEmpty()) {
                if (vVar != null) {
                }
                while (r8.hasNext()) {
                    vVar2 = (v) weakReference.get();
                    if (vVar2 == null) {
                        copyOnWriteArrayList.remove(weakReference);
                    } else if (!zA) {
                        zA = vVar2.a(c);
                    }
                }
            }
            zExpandActionView |= zA;
            if (!zExpandActionView) {
                c(true);
            }
        } else if ((i3 & 1) == 0) {
            c(true);
        }
        return zExpandActionView;
    }

    public final void r(v vVar) {
        CopyOnWriteArrayList<WeakReference> copyOnWriteArrayList = this.f36045u;
        for (WeakReference weakReference : copyOnWriteArrayList) {
            v vVar2 = (v) weakReference.get();
            if (vVar2 == null || vVar2 == vVar) {
                copyOnWriteArrayList.remove(weakReference);
            }
        }
    }

    @Override // android.view.Menu
    public final void removeGroup(int i3) {
        ArrayList arrayList = this.f36032f;
        int size = arrayList.size();
        int i10 = 0;
        int i11 = 0;
        while (true) {
            if (i11 >= size) {
                i11 = -1;
                break;
            } else if (((l) arrayList.get(i11)).f36053b == i3) {
                break;
            } else {
                i11++;
            }
        }
        if (i11 >= 0) {
            int size2 = arrayList.size() - i11;
            while (true) {
                int i12 = i10 + 1;
                if (i10 >= size2 || ((l) arrayList.get(i11)).f36053b != i3) {
                    break;
                }
                if (i11 >= 0 && i11 < arrayList.size()) {
                    arrayList.remove(i11);
                }
                i10 = i12;
            }
            p(true);
        }
    }

    @Override // android.view.Menu
    public final void removeItem(int i3) {
        ArrayList arrayList = this.f36032f;
        int size = arrayList.size();
        int i10 = 0;
        while (true) {
            if (i10 >= size) {
                i10 = -1;
                break;
            } else if (((l) arrayList.get(i10)).f36052a == i3) {
                break;
            } else {
                i10++;
            }
        }
        if (i10 < 0 || i10 >= arrayList.size()) {
            return;
        }
        arrayList.remove(i10);
        p(true);
    }

    public final void s(Bundle bundle) {
        MenuItem menuItemFindItem;
        if (bundle == null) {
            return;
        }
        SparseArray<Parcelable> sparseParcelableArray = bundle.getSparseParcelableArray(j());
        int size = this.f36032f.size();
        for (int i3 = 0; i3 < size; i3++) {
            MenuItem item = getItem(i3);
            View actionView = item.getActionView();
            if (actionView != null && actionView.getId() != -1) {
                actionView.restoreHierarchyState(sparseParcelableArray);
            }
            if (item.hasSubMenu()) {
                ((C) item.getSubMenu()).s(bundle);
            }
        }
        int i10 = bundle.getInt("android:menu:expandedactionview");
        if (i10 <= 0 || (menuItemFindItem = findItem(i10)) == null) {
            return;
        }
        menuItemFindItem.expandActionView();
    }

    @Override // android.view.Menu
    public final void setGroupCheckable(int i3, boolean z10, boolean z11) {
        ArrayList arrayList = this.f36032f;
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            l lVar = (l) arrayList.get(i10);
            if (lVar.f36053b == i3) {
                lVar.f(z11);
                lVar.setCheckable(z10);
            }
        }
    }

    @Override // android.view.Menu
    public void setGroupDividerEnabled(boolean z10) {
        this.w = z10;
    }

    @Override // android.view.Menu
    public final void setGroupEnabled(int i3, boolean z10) {
        ArrayList arrayList = this.f36032f;
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            l lVar = (l) arrayList.get(i10);
            if (lVar.f36053b == i3) {
                lVar.setEnabled(z10);
            }
        }
    }

    @Override // android.view.Menu
    public final void setGroupVisible(int i3, boolean z10) {
        ArrayList arrayList = this.f36032f;
        int size = arrayList.size();
        boolean z11 = false;
        for (int i10 = 0; i10 < size; i10++) {
            l lVar = (l) arrayList.get(i10);
            if (lVar.f36053b == i3) {
                int i11 = lVar.x;
                int i12 = (i11 & (-9)) | (z10 ? 0 : 8);
                lVar.x = i12;
                if (i11 != i12) {
                    z11 = true;
                }
            }
        }
        if (z11) {
            p(true);
        }
    }

    @Override // android.view.Menu
    public void setQwertyMode(boolean z10) {
        this.c = z10;
        p(false);
    }

    @Override // android.view.Menu
    public final int size() {
        return this.f36032f.size();
    }

    public final void t(Bundle bundle) {
        int size = this.f36032f.size();
        SparseArray<? extends Parcelable> sparseArray = null;
        for (int i3 = 0; i3 < size; i3++) {
            MenuItem item = getItem(i3);
            View actionView = item.getActionView();
            if (actionView != null && actionView.getId() != -1) {
                if (sparseArray == null) {
                    sparseArray = new SparseArray<>();
                }
                actionView.saveHierarchyState(sparseArray);
                if (item.isActionViewExpanded()) {
                    bundle.putInt("android:menu:expandedactionview", item.getItemId());
                }
            }
            if (item.hasSubMenu()) {
                ((C) item.getSubMenu()).t(bundle);
            }
        }
        if (sparseArray != null) {
            bundle.putSparseParcelableArray(j(), sparseArray);
        }
    }

    public final void u(int i3, CharSequence charSequence, int i10, Drawable drawable, View view) {
        if (view != null) {
            this.f36039o = view;
            this.f36037m = null;
            this.f36038n = null;
        } else {
            if (i3 > 0) {
                this.f36037m = this.f36029b.getText(i3);
            } else if (charSequence != null) {
                this.f36037m = charSequence;
            }
            if (i10 > 0) {
                this.f36038n = this.f36028a.getDrawable(i10);
            } else if (drawable != null) {
                this.f36038n = drawable;
            }
            this.f36039o = null;
        }
        p(false);
    }

    public final void v() {
        this.f36040p = false;
        if (this.f36041q) {
            this.f36041q = false;
            p(this.f36042r);
        }
    }

    public final void w() {
        if (this.f36040p) {
            return;
        }
        this.f36040p = true;
        this.f36041q = false;
        this.f36042r = false;
    }

    @Override // android.view.Menu
    public final MenuItem add(int i3) {
        return a(0, 0, 0, this.f36029b.getString(i3));
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(int i3) {
        return addSubMenu(0, 0, 0, this.f36029b.getString(i3));
    }

    @Override // android.view.Menu
    public final MenuItem add(int i3, int i10, int i11, CharSequence charSequence) {
        return a(i3, i10, i11, charSequence);
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i3, int i10, int i11, CharSequence charSequence) {
        l lVarA = a(i3, i10, i11, charSequence);
        C c = new C(this.f36028a, this, lVarA);
        lVarA.f36063o = c;
        c.setHeaderTitle(lVarA.f36055e);
        return c;
    }

    @Override // android.view.Menu
    public final MenuItem add(int i3, int i10, int i11, int i12) {
        return a(i3, i10, i11, this.f36029b.getString(i12));
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(int i3, int i10, int i11, int i12) {
        return addSubMenu(i3, i10, i11, this.f36029b.getString(i12));
    }

    public j k() {
        return this;
    }
}

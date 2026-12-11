package M;

import He.d;
import android.graphics.Rect;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import androidx.compose.ui.platform.actionmodecallback.MenuItemOption;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class a extends ActionMode.Callback2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f3277a;

    public a(d dVar) {
        this.f3277a = dVar;
    }

    @Override // android.view.ActionMode.Callback
    public final boolean onActionItemClicked(ActionMode actionMode, MenuItem menuItem) {
        d dVar = this.f3277a;
        dVar.getClass();
        h.d(menuItem);
        int itemId = menuItem.getItemId();
        if (itemId == MenuItemOption.Copy.getId()) {
            p051dc.a aVar = (p051dc.a) dVar.c;
            if (aVar != null) {
                aVar.invoke();
            }
        } else if (itemId == MenuItemOption.Paste.getId()) {
            p051dc.a aVar2 = (p051dc.a) dVar.f2554d;
            if (aVar2 != null) {
                aVar2.invoke();
            }
        } else if (itemId == MenuItemOption.Cut.getId()) {
            p051dc.a aVar3 = (p051dc.a) dVar.f2555e;
            if (aVar3 != null) {
                aVar3.invoke();
            }
        } else {
            if (itemId != MenuItemOption.SelectAll.getId()) {
                return false;
            }
            p051dc.a aVar4 = (p051dc.a) dVar.f2556f;
            if (aVar4 != null) {
                aVar4.invoke();
            }
        }
        if (actionMode == null) {
            return true;
        }
        actionMode.finish();
        return true;
    }

    @Override // android.view.ActionMode.Callback
    public final boolean onCreateActionMode(ActionMode actionMode, Menu menu) {
        d dVar = this.f3277a;
        dVar.getClass();
        if (menu == null) {
            throw new IllegalArgumentException("onCreateActionMode requires a non-null menu");
        }
        if (actionMode == null) {
            throw new IllegalArgumentException("onCreateActionMode requires a non-null mode");
        }
        if (((p051dc.a) dVar.c) != null) {
            d.j(menu, MenuItemOption.Copy);
        }
        if (((p051dc.a) dVar.f2554d) != null) {
            d.j(menu, MenuItemOption.Paste);
        }
        if (((p051dc.a) dVar.f2555e) != null) {
            d.j(menu, MenuItemOption.Cut);
        }
        if (((p051dc.a) dVar.f2556f) == null) {
            return true;
        }
        d.j(menu, MenuItemOption.SelectAll);
        return true;
    }

    @Override // android.view.ActionMode.Callback
    public final void onDestroyActionMode(ActionMode actionMode) {
        ((p051dc.a) this.f3277a.f2552a).invoke();
    }

    @Override // android.view.ActionMode.Callback2
    public final void onGetContentRect(ActionMode actionMode, View view, Rect rect) {
        F.d dVar = (F.d) this.f3277a.f2553b;
        if (rect != null) {
            rect.set((int) dVar.f1555a, (int) dVar.f1556b, (int) dVar.c, (int) dVar.f1557d);
        }
    }

    @Override // android.view.ActionMode.Callback
    public final boolean onPrepareActionMode(ActionMode actionMode, Menu menu) {
        d dVar = this.f3277a;
        dVar.getClass();
        if (actionMode == null || menu == null) {
            return false;
        }
        d.k(menu, MenuItemOption.Copy, (p051dc.a) dVar.c);
        d.k(menu, MenuItemOption.Paste, (p051dc.a) dVar.f2554d);
        d.k(menu, MenuItemOption.Cut, (p051dc.a) dVar.f2555e);
        d.k(menu, MenuItemOption.SelectAll, (p051dc.a) dVar.f2556f);
        return true;
    }
}

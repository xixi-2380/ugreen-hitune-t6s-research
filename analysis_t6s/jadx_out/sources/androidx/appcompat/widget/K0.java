package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import androidx.appcompat.view.menu.ListMenuItemView;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class K0 extends C0354u0 {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f7666m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final int f7667n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public H0 f7668o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public p167n.l f7669p;

    public K0(Context context, boolean z10) {
        super(context, z10);
        if (1 == context.getResources().getConfiguration().getLayoutDirection()) {
            this.f7666m = 21;
            this.f7667n = 22;
        } else {
            this.f7666m = 22;
            this.f7667n = 21;
        }
    }

    @Override // androidx.appcompat.widget.C0354u0, android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        p167n.g gVar;
        int headersCount;
        int iPointToPosition;
        int i3;
        if (this.f7668o != null) {
            ListAdapter adapter = getAdapter();
            if (adapter instanceof HeaderViewListAdapter) {
                HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
                headersCount = headerViewListAdapter.getHeadersCount();
                gVar = (p167n.g) headerViewListAdapter.getWrappedAdapter();
            } else {
                gVar = (p167n.g) adapter;
                headersCount = 0;
            }
            p167n.l lVarB = (motionEvent.getAction() == 10 || (iPointToPosition = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY())) == -1 || (i3 = iPointToPosition - headersCount) < 0 || i3 >= gVar.getCount()) ? null : gVar.getItem(i3);
            p167n.l lVar = this.f7669p;
            if (lVar != lVarB) {
                p167n.j jVar = gVar.f36022a;
                if (lVar != null) {
                    this.f7668o.k(jVar, lVar);
                }
                this.f7669p = lVarB;
                if (lVarB != null) {
                    this.f7668o.n(jVar, lVarB);
                }
            }
        }
        return super.onHoverEvent(motionEvent);
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i3, KeyEvent keyEvent) {
        ListMenuItemView listMenuItemView = (ListMenuItemView) getSelectedView();
        if (listMenuItemView != null && i3 == this.f7666m) {
            if (listMenuItemView.isEnabled() && listMenuItemView.getItemData().hasSubMenu()) {
                performItemClick(listMenuItemView, getSelectedItemPosition(), getSelectedItemId());
            }
            return true;
        }
        if (listMenuItemView == null || i3 != this.f7667n) {
            return super.onKeyDown(i3, keyEvent);
        }
        setSelection(-1);
        ListAdapter adapter = getAdapter();
        (adapter instanceof HeaderViewListAdapter ? (p167n.g) ((HeaderViewListAdapter) adapter).getWrappedAdapter() : (p167n.g) adapter).f36022a.c(false);
        return true;
    }

    public void setHoverListener(H0 h10) {
        this.f7668o = h10;
    }

    @Override // androidx.appcompat.widget.C0354u0, android.widget.AbsListView
    public /* bridge */ /* synthetic */ void setSelector(Drawable drawable) {
        super.setSelector(drawable);
    }
}

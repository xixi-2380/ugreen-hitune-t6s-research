package p167n;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import androidx.appcompat.view.menu.ListMenuItemView;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class g extends BaseAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j f36022a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f36023b = -1;
    public boolean c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f36024d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final LayoutInflater f36025e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f36026f;

    public g(j jVar, LayoutInflater layoutInflater, boolean z10, int i3) {
        this.f36024d = z10;
        this.f36025e = layoutInflater;
        this.f36022a = jVar;
        this.f36026f = i3;
        a();
    }

    public final void a() {
        j jVar = this.f36022a;
        l lVar = jVar.f36046v;
        if (lVar != null) {
            jVar.i();
            ArrayList arrayList = jVar.j;
            int size = arrayList.size();
            for (int i3 = 0; i3 < size; i3++) {
                if (((l) arrayList.get(i3)) == lVar) {
                    this.f36023b = i3;
                    return;
                }
            }
        }
        this.f36023b = -1;
    }

    @Override // android.widget.Adapter
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final l getItem(int i3) {
        ArrayList arrayListL;
        boolean z10 = this.f36024d;
        j jVar = this.f36022a;
        if (z10) {
            jVar.i();
            arrayListL = jVar.j;
        } else {
            arrayListL = jVar.l();
        }
        int i10 = this.f36023b;
        if (i10 >= 0 && i3 >= i10) {
            i3++;
        }
        return (l) arrayListL.get(i3);
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        ArrayList arrayListL;
        boolean z10 = this.f36024d;
        j jVar = this.f36022a;
        if (z10) {
            jVar.i();
            arrayListL = jVar.j;
        } else {
            arrayListL = jVar.l();
        }
        return this.f36023b < 0 ? arrayListL.size() : arrayListL.size() - 1;
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i3) {
        return i3;
    }

    @Override // android.widget.Adapter
    public final View getView(int i3, View view, ViewGroup viewGroup) {
        boolean z10 = false;
        if (view == null) {
            view = this.f36025e.inflate(this.f36026f, viewGroup, false);
        }
        int i10 = getItem(i3).f36053b;
        int i11 = i3 - 1;
        int i12 = i11 >= 0 ? getItem(i11).f36053b : i10;
        ListMenuItemView listMenuItemView = (ListMenuItemView) view;
        if (this.f36022a.m() && i10 != i12) {
            z10 = true;
        }
        listMenuItemView.setGroupDividerEnabled(z10);
        w wVar = (w) view;
        if (this.c) {
            listMenuItemView.setForceShowIcon(true);
        }
        wVar.c(getItem(i3));
        return view;
    }

    @Override // android.widget.BaseAdapter
    public final void notifyDataSetChanged() {
        a();
        super.notifyDataSetChanged();
    }
}

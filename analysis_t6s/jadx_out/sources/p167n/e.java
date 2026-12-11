package p167n;

import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import com.ugreen.iot.R;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class e extends BaseAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f36015a = -1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ f f36016b;

    public e(f fVar) {
        this.f36016b = fVar;
        a();
    }

    public final void a() {
        j jVar = this.f36016b.c;
        l lVar = jVar.f36046v;
        if (lVar != null) {
            jVar.i();
            ArrayList arrayList = jVar.j;
            int size = arrayList.size();
            for (int i3 = 0; i3 < size; i3++) {
                if (((l) arrayList.get(i3)) == lVar) {
                    this.f36015a = i3;
                    return;
                }
            }
        }
        this.f36015a = -1;
    }

    @Override // android.widget.Adapter
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final l getItem(int i3) {
        f fVar = this.f36016b;
        j jVar = fVar.c;
        jVar.i();
        ArrayList arrayList = jVar.j;
        fVar.getClass();
        int i10 = this.f36015a;
        if (i10 >= 0 && i3 >= i10) {
            i3++;
        }
        return (l) arrayList.get(i3);
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        f fVar = this.f36016b;
        j jVar = fVar.c;
        jVar.i();
        int size = jVar.j.size();
        fVar.getClass();
        return this.f36015a < 0 ? size : size - 1;
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i3) {
        return i3;
    }

    @Override // android.widget.Adapter
    public final View getView(int i3, View view, ViewGroup viewGroup) {
        if (view == null) {
            view = this.f36016b.f36018b.inflate(R.layout.abc_list_menu_item_layout, viewGroup, false);
        }
        ((w) view).c(getItem(i3));
        return view;
    }

    @Override // android.widget.BaseAdapter
    public final void notifyDataSetChanged() {
        a();
        super.notifyDataSetChanged();
    }
}

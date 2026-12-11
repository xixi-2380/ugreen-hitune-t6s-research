package X4;

import Y0.B;
import Y0.C0275a;
import android.content.Context;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.MenuItem;
import p167n.C;
import p167n.l;
import p167n.v;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class g implements v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public L4.b f5733a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f5734b;
    public int c;

    @Override // p167n.v
    public final boolean a(C c) {
        return false;
    }

    @Override // p167n.v
    public final void c(Parcelable parcelable) {
        if (parcelable instanceof f) {
            L4.b bVar = this.f5733a;
            f fVar = (f) parcelable;
            int i3 = fVar.f5731a;
            int size = bVar.f5709E.f36032f.size();
            for (int i10 = 0; i10 < size; i10++) {
                MenuItem item = bVar.f5709E.getItem(i10);
                if (i3 == item.getItemId()) {
                    bVar.f5715g = i3;
                    bVar.f5716h = i10;
                    item.setChecked(true);
                    break;
                }
            }
            Context context = this.f5733a.getContext();
            com.google.android.material.internal.f fVar2 = fVar.f5732b;
            SparseArray sparseArray = new SparseArray(fVar2.size());
            for (int i11 = 0; i11 < fVar2.size(); i11++) {
                int iKeyAt = fVar2.keyAt(i11);
                I4.b bVar2 = (I4.b) fVar2.valueAt(i11);
                sparseArray.put(iKeyAt, bVar2 != null ? new I4.a(context, bVar2) : null);
            }
            L4.b bVar3 = this.f5733a;
            SparseArray sparseArray2 = bVar3.f5725s;
            for (int i12 = 0; i12 < sparseArray.size(); i12++) {
                int iKeyAt2 = sparseArray.keyAt(i12);
                if (sparseArray2.indexOfKey(iKeyAt2) < 0) {
                    sparseArray2.append(iKeyAt2, (I4.a) sparseArray.get(iKeyAt2));
                }
            }
            c[] cVarArr = bVar3.f5714f;
            if (cVarArr != null) {
                for (c cVar : cVarArr) {
                    I4.a aVar = (I4.a) sparseArray2.get(cVar.getId());
                    if (aVar != null) {
                        cVar.setBadge(aVar);
                    }
                }
            }
        }
    }

    @Override // p167n.v
    public final boolean d(l lVar) {
        return false;
    }

    @Override // p167n.v
    public final Parcelable e() {
        f fVar = new f();
        fVar.f5731a = this.f5733a.getSelectedItemId();
        SparseArray<I4.a> badgeDrawables = this.f5733a.getBadgeDrawables();
        com.google.android.material.internal.f fVar2 = new com.google.android.material.internal.f();
        for (int i3 = 0; i3 < badgeDrawables.size(); i3++) {
            int iKeyAt = badgeDrawables.keyAt(i3);
            I4.a aVarValueAt = badgeDrawables.valueAt(i3);
            fVar2.put(iKeyAt, aVarValueAt != null ? aVarValueAt.f2622e.f2654a : null);
        }
        fVar.f5732b = fVar2;
        return fVar;
    }

    @Override // p167n.v
    public final boolean f(l lVar) {
        return false;
    }

    @Override // p167n.v
    public final void g(boolean z10) {
        C0275a c0275a;
        if (this.f5734b) {
            return;
        }
        if (z10) {
            this.f5733a.b();
            return;
        }
        L4.b bVar = this.f5733a;
        p167n.j jVar = bVar.f5709E;
        if (jVar == null || bVar.f5714f == null) {
            return;
        }
        int size = jVar.f36032f.size();
        if (size != bVar.f5714f.length) {
            bVar.b();
            return;
        }
        int i3 = bVar.f5715g;
        for (int i10 = 0; i10 < size; i10++) {
            MenuItem item = bVar.f5709E.getItem(i10);
            if (item.isChecked()) {
                bVar.f5715g = item.getItemId();
                bVar.f5716h = i10;
            }
        }
        if (i3 != bVar.f5715g && (c0275a = bVar.f5710a) != null) {
            B.a(bVar, c0275a);
        }
        int i11 = bVar.f5713e;
        boolean z11 = i11 != -1 ? i11 == 0 : bVar.f5709E.l().size() > 3;
        for (int i12 = 0; i12 < size; i12++) {
            bVar.f5708D.f5734b = true;
            bVar.f5714f[i12].setLabelVisibilityMode(bVar.f5713e);
            bVar.f5714f[i12].setShifting(z11);
            bVar.f5714f[i12].c((l) bVar.f5709E.getItem(i12));
            bVar.f5708D.f5734b = false;
        }
    }

    @Override // p167n.v
    public final int getId() {
        return this.c;
    }

    @Override // p167n.v
    public final void h(Context context, p167n.j jVar) {
        this.f5733a.f5709E = jVar;
    }

    @Override // p167n.v
    public final boolean i() {
        return false;
    }

    @Override // p167n.v
    public final void b(p167n.j jVar, boolean z10) {
    }
}

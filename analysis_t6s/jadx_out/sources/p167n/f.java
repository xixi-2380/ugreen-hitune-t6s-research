package p167n;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.WindowManager;
import android.widget.AdapterView;
import androidx.appcompat.view.menu.ExpandedMenuView;
import p107i.C1751d;
import p107i.C1754g;
import p107i.DialogInterfaceC1755h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class f implements v, AdapterView.OnItemClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f36017a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public LayoutInflater f36018b;
    public j c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ExpandedMenuView f36019d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public u f36020e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public e f36021f;

    public f(Context context) {
        this.f36017a = context;
        this.f36018b = LayoutInflater.from(context);
    }

    @Override // p167n.v
    public final boolean a(C c) {
        boolean zHasVisibleItems = c.hasVisibleItems();
        Context context = c.f36028a;
        if (!zHasVisibleItems) {
            return false;
        }
        k kVar = new k();
        kVar.f36047a = c;
        C1754g c1754g = new C1754g(context);
        f fVar = new f(c1754g.getContext());
        kVar.c = fVar;
        fVar.f36020e = kVar;
        c.b(fVar, context);
        f fVar2 = kVar.c;
        if (fVar2.f36021f == null) {
            fVar2.f36021f = new e(fVar2);
        }
        e eVar = fVar2.f36021f;
        C1751d c1751d = c1754g.f30957a;
        c1751d.f30925r = eVar;
        c1751d.f30926s = kVar;
        View view = c.f36039o;
        if (view != null) {
            c1751d.f30914e = view;
        } else {
            c1751d.c = c.f36038n;
            c1754g.setTitle(c.f36037m);
        }
        c1751d.f30923p = kVar;
        DialogInterfaceC1755h dialogInterfaceC1755hCreate = c1754g.create();
        kVar.f36048b = dialogInterfaceC1755hCreate;
        dialogInterfaceC1755hCreate.setOnDismissListener(kVar);
        WindowManager.LayoutParams attributes = kVar.f36048b.getWindow().getAttributes();
        attributes.type = 1003;
        attributes.flags |= 131072;
        kVar.f36048b.show();
        u uVar = this.f36020e;
        if (uVar == null) {
            return true;
        }
        uVar.p(c);
        return true;
    }

    @Override // p167n.v
    public final void b(j jVar, boolean z10) {
        u uVar = this.f36020e;
        if (uVar != null) {
            uVar.b(jVar, z10);
        }
    }

    @Override // p167n.v
    public final void c(Parcelable parcelable) {
        SparseArray<Parcelable> sparseParcelableArray = ((Bundle) parcelable).getSparseParcelableArray("android:menu:list");
        if (sparseParcelableArray != null) {
            this.f36019d.restoreHierarchyState(sparseParcelableArray);
        }
    }

    @Override // p167n.v
    public final boolean d(l lVar) {
        return false;
    }

    @Override // p167n.v
    public final Parcelable e() {
        if (this.f36019d == null) {
            return null;
        }
        Bundle bundle = new Bundle();
        SparseArray<Parcelable> sparseArray = new SparseArray<>();
        ExpandedMenuView expandedMenuView = this.f36019d;
        if (expandedMenuView != null) {
            expandedMenuView.saveHierarchyState(sparseArray);
        }
        bundle.putSparseParcelableArray("android:menu:list", sparseArray);
        return bundle;
    }

    @Override // p167n.v
    public final boolean f(l lVar) {
        return false;
    }

    @Override // p167n.v
    public final void g(boolean z10) {
        e eVar = this.f36021f;
        if (eVar != null) {
            eVar.notifyDataSetChanged();
        }
    }

    @Override // p167n.v
    public final int getId() {
        return 0;
    }

    @Override // p167n.v
    public final void h(Context context, j jVar) {
        if (this.f36017a != null) {
            this.f36017a = context;
            if (this.f36018b == null) {
                this.f36018b = LayoutInflater.from(context);
            }
        }
        this.c = jVar;
        e eVar = this.f36021f;
        if (eVar != null) {
            eVar.notifyDataSetChanged();
        }
    }

    @Override // p167n.v
    public final boolean i() {
        return false;
    }

    @Override // p167n.v
    public final void j(u uVar) {
        throw null;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i3, long j) {
        this.c.q(this.f36021f.getItem(i3), this, 0);
    }
}

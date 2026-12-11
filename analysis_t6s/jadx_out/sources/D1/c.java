package D1;

import java.util.ArrayList;
import java.util.List;
import p298z1.h;
import p298z1.k;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class c implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f796a;

    public c() {
        this.f796a = new ArrayList();
    }

    @Override // D1.g
    public p298z1.d L0() {
        ArrayList arrayList = this.f796a;
        return ((J1.a) arrayList.get(0)).c() ? new h(arrayList, 1) : new k(arrayList);
    }

    @Override // D1.g
    public List P0() {
        return this.f796a;
    }

    @Override // D1.g
    public boolean R0() {
        ArrayList arrayList = this.f796a;
        return arrayList.size() == 1 && ((J1.a) arrayList.get(0)).c();
    }

    public c(ArrayList arrayList) {
        this.f796a = arrayList;
    }
}

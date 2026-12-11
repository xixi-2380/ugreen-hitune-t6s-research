package p268w0;

import android.util.SparseArray;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SparseArray f38031a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public t f38032b;

    public q(int i3) {
        this.f38031a = new SparseArray(i3);
    }

    public final void a(t tVar, int i3, int i10) {
        int iA = tVar.a(i3);
        SparseArray sparseArray = this.f38031a;
        q qVar = sparseArray == null ? null : (q) sparseArray.get(iA);
        if (qVar == null) {
            qVar = new q(1);
            sparseArray.put(tVar.a(i3), qVar);
        }
        if (i10 > i3) {
            qVar.a(tVar, i3 + 1, i10);
        } else {
            qVar.f38032b = tVar;
        }
    }
}

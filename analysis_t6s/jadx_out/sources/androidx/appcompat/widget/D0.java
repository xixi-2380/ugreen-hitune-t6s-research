package androidx.appcompat.widget;

import android.database.DataSetObserver;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class D0 extends DataSetObserver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7627a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f7628b;

    public /* synthetic */ D0(Object obj, int i3) {
        this.f7627a = i3;
        this.f7628b = obj;
    }

    @Override // android.database.DataSetObserver
    public final void onChanged() {
        switch (this.f7627a) {
            case 0:
                G0 g3 = (G0) this.f7628b;
                if (g3.f7660z.isShowing()) {
                    g3.show();
                }
                break;
            default:
                f1 f1Var = (f1) this.f7628b;
                f1Var.f37494a = true;
                f1Var.notifyDataSetChanged();
                break;
        }
    }

    @Override // android.database.DataSetObserver
    public final void onInvalidated() {
        switch (this.f7627a) {
            case 0:
                ((G0) this.f7628b).dismiss();
                break;
            default:
                f1 f1Var = (f1) this.f7628b;
                f1Var.f37494a = false;
                f1Var.notifyDataSetInvalidated();
                break;
        }
    }
}

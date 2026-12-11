package androidx.appcompat.widget;

import android.view.View;
import android.widget.AdapterView;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class M implements AdapterView.OnItemClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7686a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f7687b;

    public /* synthetic */ M(Object obj, int i3) {
        this.f7686a = i3;
        this.f7687b = obj;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i3, long j) {
        Object item;
        switch (this.f7686a) {
            case 0:
                O o3 = (O) this.f7687b;
                S s10 = o3.f7701G;
                s10.setSelection(i3);
                if (s10.getOnItemClickListener() != null) {
                    s10.performItemClick(view, i3, o3.f7698D.getItemId(i3));
                }
                o3.dismiss();
                break;
            case 1:
                ((AbstractC0319c1) this.f7687b).n(i3);
                break;
            default:
                p085g5.t tVar = (p085g5.t) this.f7687b;
                G0 g3 = tVar.f30573e;
                if (i3 < 0) {
                    item = !g3.f7660z.isShowing() ? null : g3.c.getSelectedItem();
                } else {
                    item = tVar.getAdapter().getItem(i3);
                }
                p085g5.t.a(tVar, item);
                AdapterView.OnItemClickListener onItemClickListener = tVar.getOnItemClickListener();
                if (onItemClickListener != null) {
                    if (view == null || i3 < 0) {
                        view = !g3.f7660z.isShowing() ? null : g3.c.getSelectedView();
                        i3 = !g3.f7660z.isShowing() ? -1 : g3.c.getSelectedItemPosition();
                        j = !g3.f7660z.isShowing() ? Long.MIN_VALUE : g3.c.getSelectedItemId();
                    }
                    onItemClickListener.onItemClick(g3.c, view, i3, j);
                }
                g3.dismiss();
                break;
        }
    }
}

package androidx.recyclerview.widget;

import android.view.View;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class Q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f13377a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f13378b;
    public int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f13379d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f13380e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f13381f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f13382g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f13383h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f13384i;
    public int j;
    public List k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f13385l;

    public final void a(View view) {
        int layoutPosition;
        int size = this.k.size();
        View view2 = null;
        int i3 = Integer.MAX_VALUE;
        for (int i10 = 0; i10 < size; i10++) {
            View view3 = ((M0) this.k.get(i10)).itemView;
            C1006t0 c1006t0 = (C1006t0) view3.getLayoutParams();
            if (view3 != view && !c1006t0.f13536a.isRemoved() && (layoutPosition = (c1006t0.f13536a.getLayoutPosition() - this.f13379d) * this.f13380e) >= 0 && layoutPosition < i3) {
                view2 = view3;
                if (layoutPosition == 0) {
                    break;
                } else {
                    i3 = layoutPosition;
                }
            }
        }
        if (view2 == null) {
            this.f13379d = -1;
        } else {
            this.f13379d = ((C1006t0) view2.getLayoutParams()).f13536a.getLayoutPosition();
        }
    }

    public final View b(A0 a2) {
        List list = this.k;
        if (list == null) {
            View view = a2.l(this.f13379d, Long.MAX_VALUE).itemView;
            this.f13379d += this.f13380e;
            return view;
        }
        int size = list.size();
        for (int i3 = 0; i3 < size; i3++) {
            View view2 = ((M0) this.k.get(i3)).itemView;
            C1006t0 c1006t0 = (C1006t0) view2.getLayoutParams();
            if (!c1006t0.f13536a.isRemoved() && this.f13379d == c1006t0.f13536a.getLayoutPosition()) {
                a(view2);
                return view2;
            }
        }
        return null;
    }
}

package com.ugreen.common.utils;

import android.graphics.Canvas;
import android.os.Handler;
import android.view.View;
import androidx.recyclerview.widget.AbstractC0979f0;
import androidx.recyclerview.widget.AbstractC1004s0;
import androidx.recyclerview.widget.I;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.M0;
import androidx.recyclerview.widget.RecyclerView;
import com.quick.qt.analytics.pro.az;
import com.ugreen.iot.adapter.G;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class c extends I {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.foundation.lazy.staggeredgrid.n f27681a;

    public c(androidx.compose.foundation.lazy.staggeredgrid.n nVar) {
        this.f27681a = nVar;
    }

    @Override // androidx.recyclerview.widget.I
    public final boolean canDropOver(RecyclerView recyclerView, M0 current, M0 target) {
        kotlin.jvm.internal.h.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.h.g(current, "current");
        kotlin.jvm.internal.h.g(target, "target");
        return true;
    }

    @Override // androidx.recyclerview.widget.I
    public final void clearView(RecyclerView recyclerView, M0 viewHolder) {
        kotlin.jvm.internal.h.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.h.g(viewHolder, "viewHolder");
        super.clearView(recyclerView, viewHolder);
        this.f27681a.g();
    }

    @Override // androidx.recyclerview.widget.I
    public final float getMoveThreshold(M0 viewHolder) {
        kotlin.jvm.internal.h.g(viewHolder, "viewHolder");
        return 0.01f;
    }

    @Override // androidx.recyclerview.widget.I
    public final int getMovementFlags(RecyclerView recyclerView, M0 m2) {
        return I.makeMovementFlags(3, 0);
    }

    @Override // androidx.recyclerview.widget.I
    public final boolean isLongPressDragEnabled() {
        return this.f27681a.f9044a;
    }

    @Override // androidx.recyclerview.widget.I
    public final void onChildDraw(Canvas canvas, RecyclerView recyclerView, M0 viewHolder, float f10, float f11, int i3, boolean z10) {
        androidx.compose.foundation.lazy.staggeredgrid.n nVar = this.f27681a;
        Handler handler = (Handler) nVar.f9048f;
        kotlin.jvm.internal.h.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.h.g(viewHolder, "viewHolder");
        super.onChildDraw(canvas, recyclerView, viewHolder, f10, f11, i3, z10);
        if (i3 != 2 || !z10) {
            nVar.g();
            return;
        }
        AbstractC1004s0 layoutManager = recyclerView.getLayoutManager();
        LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
        if (linearLayoutManager == null) {
            return;
        }
        View itemView = viewHolder.itemView;
        kotlin.jvm.internal.h.f(itemView, "itemView");
        float translationY = itemView.getTranslationY() + itemView.getTop();
        float translationY2 = itemView.getTranslationY() + itemView.getBottom();
        int height = recyclerView.getHeight();
        int iD = nVar.d(150);
        float f12 = height - translationY2;
        int iFindFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
        int iFindLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();
        AbstractC0979f0 adapter = recyclerView.getAdapter();
        int itemCount = adapter != null ? adapter.getItemCount() : 0;
        float f13 = iD;
        if (translationY < f13 && iFindFirstVisibleItemPosition > 0) {
            int i10 = -(translationY >= ((float) nVar.d(50)) ? 25 : 50);
            Ba.l lVar = (Ba.l) nVar.f9049g;
            if (lVar != null) {
                handler.removeCallbacks(lVar);
            }
            Ba.l lVar2 = new Ba.l(recyclerView, i10, nVar);
            nVar.f9049g = lVar2;
            handler.post(lVar2);
            return;
        }
        if (f12 >= f13 || iFindLastVisibleItemPosition >= itemCount - 1) {
            nVar.g();
            return;
        }
        int i11 = f12 >= ((float) nVar.d(50)) ? 25 : 50;
        Ba.l lVar3 = (Ba.l) nVar.f9049g;
        if (lVar3 != null) {
            handler.removeCallbacks(lVar3);
        }
        Ba.l lVar4 = new Ba.l(recyclerView, i11, nVar);
        nVar.f9049g = lVar4;
        handler.post(lVar4);
    }

    @Override // androidx.recyclerview.widget.I
    public final boolean onMove(RecyclerView recyclerView, M0 viewHolder, M0 m2) {
        androidx.compose.foundation.lazy.staggeredgrid.n nVar = this.f27681a;
        G g3 = (G) nVar.c;
        kotlin.jvm.internal.h.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.h.g(viewHolder, "viewHolder");
        int adapterPosition = viewHolder.getAdapterPosition();
        int adapterPosition2 = m2.getAdapterPosition();
        if (adapterPosition == -1 || adapterPosition2 == -1) {
            return false;
        }
        CopyOnWriteArrayList copyOnWriteArrayList = g3.f27552a;
        if (copyOnWriteArrayList != null) {
            ArrayList arrayListG1 = kotlin.collections.s.g1(copyOnWriteArrayList);
            try {
                if (adapterPosition < adapterPosition2) {
                    int i3 = adapterPosition;
                    while (i3 < adapterPosition2) {
                        int i10 = i3 + 1;
                        Object obj = arrayListG1.get(i10);
                        arrayListG1.set(i10, arrayListG1.get(i3));
                        arrayListG1.set(i3, obj);
                        i3 = i10;
                    }
                } else {
                    int i11 = adapterPosition2 + 1;
                    if (i11 <= adapterPosition) {
                        int i12 = adapterPosition;
                        while (true) {
                            int i13 = i12 - 1;
                            Object obj2 = arrayListG1.get(i13);
                            arrayListG1.set(i13, arrayListG1.get(i12));
                            arrayListG1.set(i12, obj2);
                            if (i12 == i11) {
                                break;
                            }
                            i12--;
                        }
                        Field declaredField = com.ugreen.common.base.b.class.getDeclaredField(az.av);
                        declaredField.setAccessible(true);
                        Object obj3 = declaredField.get(g3);
                        kotlin.jvm.internal.h.e(obj3, "null cannot be cast to non-null type kotlin.collections.MutableList<kotlin.Any>");
                        List listB = kotlin.jvm.internal.n.b(obj3);
                        listB.clear();
                        listB.addAll(arrayListG1);
                        g3.notifyItemMoved(adapterPosition, adapterPosition2);
                    }
                }
                Field declaredField2 = com.ugreen.common.base.b.class.getDeclaredField(az.av);
                declaredField2.setAccessible(true);
                Object obj4 = declaredField2.get(g3);
                kotlin.jvm.internal.h.e(obj4, "null cannot be cast to non-null type kotlin.collections.MutableList<kotlin.Any>");
                List listB2 = kotlin.jvm.internal.n.b(obj4);
                listB2.clear();
                listB2.addAll(arrayListG1);
            } catch (Exception unused) {
                g3.a(arrayListG1, null);
            }
            g3.notifyItemMoved(adapterPosition, adapterPosition2);
        }
        CopyOnWriteArrayList copyOnWriteArrayList2 = g3.f27552a;
        nVar.f9050h = copyOnWriteArrayList2 != null ? kotlin.collections.s.g1(copyOnWriteArrayList2) : null;
        return true;
    }

    @Override // androidx.recyclerview.widget.I
    public final void onSelectedChanged(M0 m2, int i3) {
        if (i3 == 0) {
            androidx.compose.foundation.lazy.staggeredgrid.n nVar = this.f27681a;
            Object obj = (ArrayList) nVar.f9050h;
            if (obj == null) {
                obj = ((G) nVar.c).f27552a;
            }
            if (obj != null) {
                ((com.ugreen.iot.ui.fragment.home.i) nVar.f9046d).invoke(obj);
                nVar.f9050h = null;
            }
        }
    }

    @Override // androidx.recyclerview.widget.I
    public final void onSwiped(M0 viewHolder, int i3) {
        kotlin.jvm.internal.h.g(viewHolder, "viewHolder");
    }
}

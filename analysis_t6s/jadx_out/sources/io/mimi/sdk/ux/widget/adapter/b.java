package io.mimi.sdk.ux.widget.adapter;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.AbstractC1004s0;
import androidx.recyclerview.widget.C1006t0;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.V;
import io.mimi.sdk.ux.util.f;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.h;
import kotlin.m;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b {
    public static void a(View vhView, int i3, int i10) {
        h.g(vhView, "vhView");
        int i11 = vhView.getLayoutParams().width;
        if (i11 < 0) {
            throw new IllegalArgumentException("Card width must be specified as a dimension.");
        }
        Context context = vhView.getContext();
        h.f(context, "vhView.context");
        int iB = f.b((((int) (context.getResources().getDisplayMetrics().widthPixels / context.getResources().getDisplayMetrics().density)) - ((int) (i11 / Resources.getSystem().getDisplayMetrics().density))) / 2);
        int i12 = i3 == 0 ? iB : 0;
        if (i3 != i10 - 1) {
            iB = 0;
        }
        ViewGroup.LayoutParams layoutParams = vhView.getLayoutParams();
        h.e(layoutParams, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.LayoutParams");
        ((C1006t0) layoutParams).setMargins(i12, 0, iB, 0);
    }

    public static void b(final RecyclerView recyclerView) {
        final SnappingCardLayoutManager$Companion$attachSnap$1 onSnapPositionChange = new Function1() { // from class: io.mimi.sdk.ux.widget.adapter.SnappingCardLayoutManager$Companion$attachSnap$1
            public final void invoke(int i3) {
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke(((Number) obj).intValue());
                return m.f33901a;
            }
        };
        h.g(onSnapPositionChange, "onSnapPositionChange");
        V v3 = new V();
        v3.attachToRecyclerView(recyclerView);
        recyclerView.addOnScrollListener(new a(v3, new Function1() { // from class: io.mimi.sdk.ux.widget.adapter.SnappingCardLayoutManager$Companion$attachSnap$snapScrollListener$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke(((Number) obj).intValue());
                return m.f33901a;
            }

            public final void invoke(int i3) {
                AbstractC1004s0 layoutManager = recyclerView.getLayoutManager();
                h.e(layoutManager, "null cannot be cast to non-null type io.mimi.sdk.ux.widget.adapter.SnappingCardLayoutManager");
                SnappingCardLayoutManager snappingCardLayoutManager = (SnappingCardLayoutManager) layoutManager;
                int childCount = snappingCardLayoutManager.getChildCount();
                for (int i10 = 0; i10 < childCount; i10++) {
                    View childAt = snappingCardLayoutManager.getChildAt(i10);
                    if (childAt != null) {
                        childAt.animate().setDuration(400L).alpha(snappingCardLayoutManager.getPosition(childAt) == i3 ? snappingCardLayoutManager.f32619a : snappingCardLayoutManager.f32620b);
                    }
                }
                onSnapPositionChange.invoke(Integer.valueOf(i3));
            }
        }));
    }
}

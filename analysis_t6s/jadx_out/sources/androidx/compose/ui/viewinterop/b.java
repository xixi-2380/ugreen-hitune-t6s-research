package androidx.compose.ui.viewinterop;

import android.view.View;
import android.view.ViewGroup;
import androidx.compose.ui.layout.H;
import androidx.compose.ui.layout.I;
import androidx.compose.ui.layout.InterfaceC0756m;
import androidx.compose.ui.layout.J;
import androidx.compose.ui.layout.U;
import androidx.compose.ui.node.B;
import java.util.List;
import kotlin.collections.E;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.h;
import kotlin.m;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class b implements H {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c f12481a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ B f12482b;

    public b(c cVar, B b10) {
        this.f12481a = cVar;
        this.f12482b = b10;
    }

    @Override // androidx.compose.ui.layout.H
    public final I a(J j, List list, long j2) {
        final c cVar = this.f12481a;
        if (cVar.getChildCount() == 0) {
            return j.S(T.a.k(j2), T.a.j(j2), E.J(), new Function1() { // from class: androidx.compose.ui.viewinterop.AndroidViewHolder$layoutNode$1$5$measure$1
                public final void invoke(U u3) {
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((U) obj);
                    return m.f33901a;
                }
            });
        }
        if (T.a.k(j2) != 0) {
            cVar.getChildAt(0).setMinimumWidth(T.a.k(j2));
        }
        if (T.a.j(j2) != 0) {
            cVar.getChildAt(0).setMinimumHeight(T.a.j(j2));
        }
        int iK = T.a.k(j2);
        int i3 = T.a.i(j2);
        ViewGroup.LayoutParams layoutParams = cVar.getLayoutParams();
        h.d(layoutParams);
        int iD = c.d(cVar, iK, i3, layoutParams.width);
        int iJ = T.a.j(j2);
        int iH = T.a.h(j2);
        ViewGroup.LayoutParams layoutParams2 = cVar.getLayoutParams();
        h.d(layoutParams2);
        cVar.measure(iD, c.d(cVar, iJ, iH, layoutParams2.height));
        int measuredWidth = cVar.getMeasuredWidth();
        int measuredHeight = cVar.getMeasuredHeight();
        final B b10 = this.f12482b;
        return j.S(measuredWidth, measuredHeight, E.J(), new Function1() { // from class: androidx.compose.ui.viewinterop.AndroidViewHolder$layoutNode$1$5$measure$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((U) obj);
                return m.f33901a;
            }

            public final void invoke(U u3) {
                e.a(cVar, b10);
            }
        });
    }

    @Override // androidx.compose.ui.layout.H
    public final int b(InterfaceC0756m interfaceC0756m, List list, int i3) {
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        c cVar = this.f12481a;
        ViewGroup.LayoutParams layoutParams = cVar.getLayoutParams();
        h.d(layoutParams);
        cVar.measure(iMakeMeasureSpec, c.d(cVar, 0, i3, layoutParams.height));
        return cVar.getMeasuredWidth();
    }

    @Override // androidx.compose.ui.layout.H
    public final int c(InterfaceC0756m interfaceC0756m, List list, int i3) {
        c cVar = this.f12481a;
        ViewGroup.LayoutParams layoutParams = cVar.getLayoutParams();
        h.d(layoutParams);
        cVar.measure(c.d(cVar, 0, i3, layoutParams.width), View.MeasureSpec.makeMeasureSpec(0, 0));
        return cVar.getMeasuredHeight();
    }

    @Override // androidx.compose.ui.layout.H
    public final int d(InterfaceC0756m interfaceC0756m, List list, int i3) {
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        c cVar = this.f12481a;
        ViewGroup.LayoutParams layoutParams = cVar.getLayoutParams();
        h.d(layoutParams);
        cVar.measure(iMakeMeasureSpec, c.d(cVar, 0, i3, layoutParams.height));
        return cVar.getMeasuredWidth();
    }

    @Override // androidx.compose.ui.layout.H
    public final int e(InterfaceC0756m interfaceC0756m, List list, int i3) {
        c cVar = this.f12481a;
        ViewGroup.LayoutParams layoutParams = cVar.getLayoutParams();
        h.d(layoutParams);
        cVar.measure(c.d(cVar, 0, i3, layoutParams.width), View.MeasureSpec.makeMeasureSpec(0, 0));
        return cVar.getMeasuredHeight();
    }
}

package G7;

import android.view.MotionEvent;
import android.view.View;
import android.widget.ScrollView;
import com.facebook.react.views.swiperefresh.ReactSwipeRefreshLayout;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class n implements m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final o f2221a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ReactSwipeRefreshLayout f2222b;

    public n(o oVar, ReactSwipeRefreshLayout swipeRefreshLayout) {
        kotlin.jvm.internal.h.g(swipeRefreshLayout, "swipeRefreshLayout");
        this.f2221a = oVar;
        this.f2222b = swipeRefreshLayout;
    }

    @Override // G7.m
    public final boolean a() {
        return false;
    }

    @Override // G7.m
    public final boolean b(MotionEvent motionEvent) {
        return true;
    }

    @Override // G7.m
    public final boolean c() {
        return true;
    }

    @Override // G7.m
    public final boolean d(View view) {
        return p195p6.a.g(view);
    }

    @Override // G7.m
    public final Boolean e(View view, MotionEvent motionEvent) {
        if (view != null) {
            return Boolean.valueOf(view.onTouchEvent(motionEvent));
        }
        return null;
    }

    @Override // G7.m
    public final Boolean f(e handler) {
        kotlin.jvm.internal.h.g(handler, "handler");
        return null;
    }

    @Override // G7.m
    public final void g(MotionEvent motionEvent) {
        ArrayList arrayListE;
        e eVar;
        View childAt = this.f2222b.getChildAt(0);
        e eVar2 = null;
        ScrollView scrollView = childAt instanceof ScrollView ? (ScrollView) childAt : null;
        if (scrollView == null) {
            return;
        }
        o oVar = this.f2221a;
        g gVar = oVar.f2160A;
        if (gVar != null && (arrayListE = gVar.f2197b.e(scrollView)) != null) {
            Iterator it = arrayListE.iterator();
            do {
                if (!it.hasNext()) {
                    throw new NoSuchElementException("Collection contains no element matching the predicate.");
                }
                eVar = (e) it.next();
            } while (!(eVar instanceof o));
            eVar2 = eVar;
        }
        if (eVar2 == null || eVar2.f2173f != 4 || scrollView.getScrollY() <= 0) {
            return;
        }
        oVar.m();
    }

    @Override // G7.m
    public final void h(MotionEvent motionEvent) {
    }
}

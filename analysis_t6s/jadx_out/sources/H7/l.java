package H7;

import android.content.Context;
import android.util.Log;
import android.view.MotionEvent;
import android.view.ViewParent;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.common.ReactConstants;
import com.facebook.react.uimanager.RootView;
import com.facebook.react.views.view.ReactViewGroup;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class l extends ReactViewGroup {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f2499a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public k f2500b;

    public final void b(b bVar) {
        G7.g gVar;
        ArrayList<G7.e> arrayListE;
        k kVar = this.f2500b;
        if (kVar == null || (gVar = kVar.f2495b) == null || (arrayListE = gVar.f2197b.e(bVar)) == null) {
            return;
        }
        for (G7.e eVar : arrayListE) {
            if (eVar instanceof G7.o) {
                gVar.d(eVar, bVar);
                G7.o oVar = (G7.o) eVar;
                eVar.f2176i = true;
                oVar.d();
                oVar.a(false);
                oVar.k();
                eVar.f2176i = false;
            }
        }
    }

    @Override // com.facebook.react.views.view.ReactViewGroup, android.view.View
    public final boolean dispatchGenericMotionEvent(MotionEvent event) {
        kotlin.jvm.internal.h.g(event, "event");
        if (this.f2499a) {
            k kVar = this.f2500b;
            kotlin.jvm.internal.h.d(kVar);
            if (kVar.a(event)) {
                return true;
            }
        }
        return super.dispatchGenericMotionEvent(event);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent event) {
        kotlin.jvm.internal.h.g(event, "event");
        if (this.f2499a) {
            k kVar = this.f2500b;
            kotlin.jvm.internal.h.d(kVar);
            if (kVar.a(event)) {
                return true;
            }
        }
        return super.dispatchTouchEvent(event);
    }

    @Override // com.facebook.react.views.view.ReactViewGroup, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        boolean z10;
        super.onAttachedToWindow();
        UiThreadUtil.assertOnUiThread();
        ViewParent parent = getParent();
        while (true) {
            if (parent != null) {
                if (parent instanceof l) {
                    z10 = true;
                    break;
                } else if (!(parent instanceof RootView)) {
                    parent = parent.getParent();
                }
            }
            z10 = false;
            break;
        }
        this.f2499a = !z10;
        if (z10) {
            Log.i(ReactConstants.TAG, "[GESTURE HANDLER] Gesture handler is already enabled for a parent view");
        }
        if (this.f2499a && this.f2500b == null) {
            Context context = getContext();
            kotlin.jvm.internal.h.e(context, "null cannot be cast to non-null type com.facebook.react.bridge.ReactContext");
            this.f2500b = new k((ReactContext) context, this);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z10) {
        j jVar;
        if (this.f2499a) {
            k kVar = this.f2500b;
            kotlin.jvm.internal.h.d(kVar);
            if (kVar.f2495b != null && !kVar.f2498f && (jVar = kVar.c) != null && jVar.f2173f == 2) {
                jVar.a(false);
                jVar.k();
            }
        }
        super.requestDisallowInterceptTouchEvent(z10);
    }
}

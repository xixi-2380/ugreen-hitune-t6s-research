package G7;

import android.view.MotionEvent;
import android.view.View;
import com.facebook.react.views.text.ReactTextView;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class k implements m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2216a;

    public /* synthetic */ k(int i3) {
        this.f2216a = i3;
    }

    @Override // G7.m
    public final boolean a() {
        switch (this.f2216a) {
            case 0:
                return false;
            case 1:
                return false;
            case 2:
                return true;
            default:
                return false;
        }
    }

    @Override // G7.m
    public final boolean b(MotionEvent motionEvent) {
        switch (this.f2216a) {
        }
        return true;
    }

    @Override // G7.m
    public final boolean c() {
        switch (this.f2216a) {
        }
        return false;
    }

    @Override // G7.m
    public final boolean d(View view) {
        switch (this.f2216a) {
            case 0:
                return p195p6.a.g(view);
            case 1:
                return p195p6.a.g(view);
            case 2:
                return p195p6.a.g(view);
            default:
                kotlin.jvm.internal.h.g(view, "view");
                return view instanceof ReactTextView;
        }
    }

    @Override // G7.m
    public final Boolean e(View view, MotionEvent motionEvent) {
        switch (this.f2216a) {
            case 0:
                if (view != null) {
                    return Boolean.valueOf(view.onTouchEvent(motionEvent));
                }
                return null;
            case 1:
                if (view != null) {
                    return Boolean.valueOf(view.dispatchTouchEvent(motionEvent));
                }
                return null;
            case 2:
                if (view != null) {
                    return Boolean.valueOf(view.onTouchEvent(motionEvent));
                }
                return null;
            default:
                if (view != null) {
                    return Boolean.valueOf(view.onTouchEvent(motionEvent));
                }
                return null;
        }
    }

    @Override // G7.m
    public final Boolean f(e handler) {
        switch (this.f2216a) {
            case 0:
                kotlin.jvm.internal.h.g(handler, "handler");
                return null;
            case 1:
                kotlin.jvm.internal.h.g(handler, "handler");
                return null;
            case 2:
                kotlin.jvm.internal.h.g(handler, "handler");
                return null;
            default:
                kotlin.jvm.internal.h.g(handler, "handler");
                return Boolean.FALSE;
        }
    }

    @Override // G7.m
    public final void g(MotionEvent motionEvent) {
        int i3 = this.f2216a;
    }

    @Override // G7.m
    public final void h(MotionEvent motionEvent) {
        int i3 = this.f2216a;
    }

    private final void i(MotionEvent motionEvent) {
    }

    private final void j(MotionEvent motionEvent) {
    }

    private final void k(MotionEvent motionEvent) {
    }

    private final void l(MotionEvent motionEvent) {
    }

    private final void m(MotionEvent motionEvent) {
    }

    private final void n(MotionEvent motionEvent) {
    }

    private final void o(MotionEvent motionEvent) {
    }

    private final void p(MotionEvent motionEvent) {
    }
}

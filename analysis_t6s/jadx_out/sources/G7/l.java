package G7;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.appcompat.widget.d1;
import com.facebook.react.views.textinput.ReactEditText;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class l implements m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final o f2217a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ReactEditText f2218b;
    public float c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f2219d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f2220e;

    public l(o oVar, ReactEditText editText) {
        kotlin.jvm.internal.h.g(editText, "editText");
        this.f2217a = oVar;
        this.f2218b = editText;
        ViewConfiguration viewConfiguration = ViewConfiguration.get(editText.getContext());
        this.f2220e = viewConfiguration.getScaledTouchSlop() * viewConfiguration.getScaledTouchSlop();
    }

    @Override // G7.m
    public final boolean a() {
        return true;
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
        return Boolean.valueOf(handler.f2171d > 0 && !(handler instanceof o));
    }

    @Override // G7.m
    public final void g(MotionEvent motionEvent) {
        this.f2217a.a(false);
        this.f2218b.onTouchEvent(motionEvent);
        this.c = motionEvent.getX();
        this.f2219d = motionEvent.getY();
    }

    @Override // G7.m
    public final void h(MotionEvent motionEvent) {
        if (d1.a(motionEvent.getY(), this.f2219d, motionEvent.getY() - this.f2219d, (motionEvent.getX() - this.c) * (motionEvent.getX() - this.c)) < this.f2220e) {
            this.f2218b.requestFocusFromJS();
        }
    }
}

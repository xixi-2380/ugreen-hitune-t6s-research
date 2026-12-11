package p085g5;

import android.view.MotionEvent;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class h implements View.OnTouchListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f30502a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f30503b;

    public /* synthetic */ h(Object obj, int i3) {
        this.f30502a = i3;
        this.f30503b = obj;
    }

    /* JADX WARN: Type inference failed for: r7v3, types: [java.lang.Object, kotlin.jvm.functions.Function1] */
    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        Boolean bool;
        switch (this.f30502a) {
            case 0:
                k kVar = (k) this.f30503b;
                if (motionEvent.getAction() == 1) {
                    long jCurrentTimeMillis = System.currentTimeMillis() - kVar.f30515o;
                    if (jCurrentTimeMillis < 0 || jCurrentTimeMillis > 300) {
                        kVar.f30513m = false;
                    }
                    kVar.t();
                    kVar.f30513m = true;
                    kVar.f30515o = System.currentTimeMillis();
                }
                return false;
            default:
                int action = motionEvent.getAction();
                if (action != 0) {
                    bool = action != 1 ? null : Boolean.FALSE;
                } else {
                    bool = Boolean.TRUE;
                }
                if (bool != null) {
                    view.setPressed(bool.booleanValue());
                    this.f30503b.invoke(bool);
                }
                return true;
        }
    }
}

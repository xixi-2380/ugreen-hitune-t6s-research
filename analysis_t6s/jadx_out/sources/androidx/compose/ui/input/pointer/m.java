package androidx.compose.ui.input.pointer;

import android.view.MotionEvent;
import com.yalantis.ucrop.view.CropImageView;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C0743a f11409a = new C0743a(1000);

    static {
        new C0743a(1007);
        new C0743a(1008);
        new C0743a(1002);
    }

    public static final boolean a(o oVar) {
        return !oVar.f11417h && oVar.f11413d;
    }

    public static final boolean b(o oVar) {
        return (oVar.b() || !oVar.f11417h || oVar.f11413d) ? false : true;
    }

    public static final boolean c(o oVar) {
        return oVar.f11417h && !oVar.f11413d;
    }

    public static final boolean d(o oVar, long j) {
        long j2 = oVar.c;
        float fD = F.c.d(j2);
        float fE = F.c.e(j2);
        return fD < CropImageView.DEFAULT_ASPECT_RATIO || fD > ((float) ((int) (j >> 32))) || fE < CropImageView.DEFAULT_ASPECT_RATIO || fE > ((float) ((int) (j & 4294967295L)));
    }

    public static final boolean e(o oVar, long j, long j2) {
        if (oVar.f11418i != 1) {
            return d(oVar, j);
        }
        long j3 = oVar.c;
        float fD = F.c.d(j3);
        float fE = F.c.e(j3);
        return fD < (-F.f.d(j2)) || fD > F.f.d(j2) + ((float) ((int) (j >> 32))) || fE < (-F.f.b(j2)) || fE > F.f.b(j2) + ((float) ((int) (j & 4294967295L)));
    }

    public static final androidx.compose.ui.p f(androidx.compose.ui.p pVar, final androidx.compose.ui.viewinterop.c cVar) {
        u uVar = new u();
        uVar.f11437a = new Function1() { // from class: androidx.compose.ui.input.pointer.PointerInteropFilter_androidKt$pointerInteropFilter$3
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Boolean invoke(MotionEvent motionEvent) {
                boolean zDispatchTouchEvent;
                switch (motionEvent.getActionMasked()) {
                    case 0:
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                        zDispatchTouchEvent = cVar.dispatchTouchEvent(motionEvent);
                        break;
                    default:
                        zDispatchTouchEvent = cVar.dispatchGenericMotionEvent(motionEvent);
                        break;
                }
                return Boolean.valueOf(zDispatchTouchEvent);
            }
        };
        w wVar = new w();
        w wVar2 = uVar.f11438b;
        if (wVar2 != null) {
            wVar2.f11441a = null;
        }
        uVar.f11438b = wVar;
        wVar.f11441a = uVar;
        cVar.setOnRequestDisallowInterceptTouchEvent$ui_release(wVar);
        return pVar.f0(uVar);
    }

    public static final long g(o oVar, boolean z10) {
        return (z10 || !oVar.b()) ? F.c.f(oVar.c, oVar.f11416g) : F.c.f1550b;
    }

    public static final void h(h hVar, long j, Function1 function1, boolean z10) {
        Z1.p pVar = hVar.f11404b;
        MotionEvent motionEvent = pVar != null ? (MotionEvent) ((X1.b) pVar.f6473d).c : null;
        if (motionEvent == null) {
            throw new IllegalArgumentException("The PointerEvent receiver cannot have a null MotionEvent.");
        }
        int action = motionEvent.getAction();
        if (z10) {
            motionEvent.setAction(3);
        }
        motionEvent.offsetLocation(-F.c.d(j), -F.c.e(j));
        function1.invoke(motionEvent);
        motionEvent.offsetLocation(F.c.d(j), F.c.e(j));
        motionEvent.setAction(action);
    }
}

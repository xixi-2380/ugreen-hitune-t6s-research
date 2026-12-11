package androidx.compose.foundation.layout;

import android.graphics.Insets;
import android.os.CancellationSignal;
import android.view.View;
import android.view.WindowInsetsAnimationControlListener;
import android.view.WindowInsetsAnimationController;
import android.view.WindowInsetsController;
import com.yalantis.ucrop.view.CropImageView;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.C2122k;
import kotlinx.coroutines.x0;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class t0 implements androidx.compose.ui.input.nestedscroll.a, WindowInsetsAnimationControlListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0454e f8776a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final View f8777b;
    public final i0 c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final T.b f8778d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public WindowInsetsAnimationController f8779e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f8780f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final CancellationSignal f8781g = new CancellationSignal();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f8782h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public x0 f8783i;
    public C2122k j;

    public t0(C0454e c0454e, View view, i0 i0Var, T.b bVar) {
        this.f8776a = c0454e;
        this.f8777b = view;
        this.c = i0Var;
        this.f8778d = bVar;
    }

    public static final void a(t0 t0Var, float f10) {
        WindowInsetsAnimationController windowInsetsAnimationController = t0Var.f8779e;
        if (windowInsetsAnimationController != null) {
            windowInsetsAnimationController.setInsetsAndAlpha(t0Var.c.b(windowInsetsAnimationController.getCurrentInsets(), p078fc.b.X(f10)), 1.0f, CropImageView.DEFAULT_ASPECT_RATIO);
        }
    }

    @Override // androidx.compose.ui.input.nestedscroll.a
    public final long A(int i3, long j) {
        float fA = this.c.a(F.c.d(j), F.c.e(j));
        if (fA > CropImageView.DEFAULT_ASPECT_RATIO) {
            fA = 0.0f;
        }
        return e(fA, j);
    }

    @Override // androidx.compose.ui.input.nestedscroll.a
    public final long K(int i3, long j, long j2) {
        float fA = this.c.a(F.c.d(j2), F.c.e(j2));
        if (fA < CropImageView.DEFAULT_ASPECT_RATIO) {
            fA = 0.0f;
        }
        return e(fA, j2);
    }

    public final void b() {
        WindowInsetsAnimationController windowInsetsAnimationController;
        WindowInsetsAnimationController windowInsetsAnimationController2 = this.f8779e;
        if (windowInsetsAnimationController2 != null && windowInsetsAnimationController2.isReady() && (windowInsetsAnimationController = this.f8779e) != null) {
            windowInsetsAnimationController.finish(((Boolean) this.f8776a.f8704d.getValue()).booleanValue());
        }
        this.f8779e = null;
        C2122k c2122k = this.j;
        if (c2122k != null) {
            c2122k.p(new Function1() { // from class: androidx.compose.foundation.layout.WindowInsetsNestedScrollConnection$animationEnded$1
                public final void invoke(Throwable th) {
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((Throwable) obj);
                    return kotlin.m.f33901a;
                }
            }, null);
        }
        this.j = null;
        x0 x0Var = this.f8783i;
        if (x0Var != null) {
            x0Var.E(new WindowInsetsAnimationCancelledException());
        }
        this.f8783i = null;
        this.f8782h = CropImageView.DEFAULT_ASPECT_RATIO;
        this.f8780f = false;
    }

    public final void c() {
        C2122k c2122k = this.j;
        if (c2122k != null) {
            c2122k.p(new Function1() { // from class: androidx.compose.foundation.layout.WindowInsetsNestedScrollConnection$dispose$1
                public final void invoke(Throwable th) {
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((Throwable) obj);
                    return kotlin.m.f33901a;
                }
            }, null);
        }
        x0 x0Var = this.f8783i;
        if (x0Var != null) {
            x0Var.a(null);
        }
        WindowInsetsAnimationController windowInsetsAnimationController = this.f8779e;
        if (windowInsetsAnimationController != null) {
            windowInsetsAnimationController.finish(!kotlin.jvm.internal.h.b(windowInsetsAnimationController.getCurrentInsets(), windowInsetsAnimationController.getHiddenStateInsets()));
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x0180, code lost:
    
        if (kotlinx.coroutines.D.l(r15, r8) == r9) goto L77;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x01b7, code lost:
    
        if (kotlinx.coroutines.D.l(r15, r8) == r9) goto L77;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object d(long r27, float r29, boolean r30, kotlin.coroutines.jvm.internal.ContinuationImpl r31) {
        /*
            Method dump skipped, instruction units count: 456
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.layout.t0.d(long, float, boolean, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0054  */
    public final long e(float f10, long j) {
        t0 t0Var;
        x0 x0Var = this.f8783i;
        if (x0Var != null) {
            x0Var.E(new WindowInsetsAnimationCancelledException());
            this.f8783i = null;
        }
        WindowInsetsAnimationController windowInsetsAnimationController = this.f8779e;
        if (f10 != CropImageView.DEFAULT_ASPECT_RATIO) {
            if (((Boolean) this.f8776a.f8704d.getValue()).booleanValue() != (f10 > CropImageView.DEFAULT_ASPECT_RATIO) || windowInsetsAnimationController != null) {
                if (windowInsetsAnimationController == null) {
                    this.f8782h = CropImageView.DEFAULT_ASPECT_RATIO;
                    if (this.f8780f) {
                        t0Var = this;
                    } else {
                        this.f8780f = true;
                        WindowInsetsController windowInsetsController = this.f8777b.getWindowInsetsController();
                        if (windowInsetsController != null) {
                            t0Var = this;
                            windowInsetsController.controlWindowInsetsAnimation(this.f8776a.f8702a, -1L, null, this.f8781g, t0Var);
                        } else {
                            t0Var = this;
                        }
                    }
                    return t0Var.c.e(j);
                }
                int iC = this.c.c(windowInsetsAnimationController.getHiddenStateInsets());
                int iC2 = this.c.c(windowInsetsAnimationController.getShownStateInsets());
                Insets currentInsets = windowInsetsAnimationController.getCurrentInsets();
                int iC3 = this.c.c(currentInsets);
                if (iC3 == (f10 > CropImageView.DEFAULT_ASPECT_RATIO ? iC2 : iC)) {
                    this.f8782h = CropImageView.DEFAULT_ASPECT_RATIO;
                    return F.c.f1550b;
                }
                float f11 = iC3 + f10 + this.f8782h;
                int iP = p000a.a.p(p078fc.b.X(f11), iC, iC2);
                this.f8782h = f11 - p078fc.b.X(f11);
                if (iP != iC3) {
                    windowInsetsAnimationController.setInsetsAndAlpha(this.c.b(currentInsets, iP), 1.0f, CropImageView.DEFAULT_ASPECT_RATIO);
                }
                return this.c.e(j);
            }
        }
        return F.c.f1550b;
    }

    @Override // androidx.compose.ui.input.nestedscroll.a
    public final Object i(long j, long j2, Continuation continuation) {
        float fA = this.c.a(T.o.b(j2), T.o.c(j2));
        return d(j2, fA < CropImageView.DEFAULT_ASPECT_RATIO ? 0.0f : fA, true, (ContinuationImpl) continuation);
    }

    @Override // androidx.compose.ui.input.nestedscroll.a
    public final Object o0(long j, Continuation continuation) {
        float fA = this.c.a(T.o.b(j), T.o.c(j));
        return d(j, fA > CropImageView.DEFAULT_ASPECT_RATIO ? 0.0f : fA, false, (ContinuationImpl) continuation);
    }

    public final void onCancelled(WindowInsetsAnimationController windowInsetsAnimationController) {
        b();
    }

    public final void onFinished(WindowInsetsAnimationController windowInsetsAnimationController) {
        b();
    }

    public final void onReady(WindowInsetsAnimationController windowInsetsAnimationController, int i3) {
        this.f8779e = windowInsetsAnimationController;
        this.f8780f = false;
        C2122k c2122k = this.j;
        if (c2122k != null) {
            c2122k.p(new Function1() { // from class: androidx.compose.foundation.layout.WindowInsetsNestedScrollConnection$onReady$1
                public final void invoke(Throwable th) {
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((Throwable) obj);
                    return kotlin.m.f33901a;
                }
            }, windowInsetsAnimationController);
        }
        this.j = null;
    }
}

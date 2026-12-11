package androidx.compose.foundation.layout;

import android.os.Build;
import android.view.View;
import androidx.core.view.AbstractC0888n0;
import androidx.core.view.C0886m0;
import androidx.core.view.I0;
import androidx.core.view.L0;
import androidx.core.view.w0;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class G extends AbstractC0888n0 implements Runnable, androidx.core.view.B, View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final s0 f8607a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f8608b;
    public boolean c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public L0 f8609d;

    public G(s0 s0Var) {
        super(!s0Var.f8773u ? 1 : 0);
        this.f8607a = s0Var;
    }

    @Override // androidx.core.view.B
    public final L0 onApplyWindowInsets(View view, L0 l3) {
        this.f8609d = l3;
        s0 s0Var = this.f8607a;
        p0 p0Var = s0Var.f8771s;
        I0 i3 = l3.f12715a;
        p0Var.f(AbstractC0451b.t(i3.g(8)));
        if (this.f8608b) {
            if (Build.VERSION.SDK_INT == 30) {
                view.post(this);
            }
        } else if (!this.c) {
            s0Var.f8772t.f(AbstractC0451b.t(i3.g(8)));
            s0.a(s0Var, l3);
        }
        return s0Var.f8773u ? L0.f12714b : l3;
    }

    @Override // androidx.core.view.AbstractC0888n0
    public final void onEnd(w0 w0Var) {
        this.f8608b = false;
        this.c = false;
        L0 l3 = this.f8609d;
        if (w0Var.f12802a.a() != 0 && l3 != null) {
            I0 i3 = l3.f12715a;
            s0 s0Var = this.f8607a;
            s0Var.f8772t.f(AbstractC0451b.t(i3.g(8)));
            s0Var.f8771s.f(AbstractC0451b.t(i3.g(8)));
            s0.a(s0Var, l3);
        }
        this.f8609d = null;
    }

    @Override // androidx.core.view.AbstractC0888n0
    public final void onPrepare(w0 w0Var) {
        this.f8608b = true;
        this.c = true;
        super.onPrepare(w0Var);
    }

    @Override // androidx.core.view.AbstractC0888n0
    public final L0 onProgress(L0 l3, List list) {
        s0 s0Var = this.f8607a;
        s0.a(s0Var, l3);
        return s0Var.f8773u ? L0.f12714b : l3;
    }

    @Override // androidx.core.view.AbstractC0888n0
    public final C0886m0 onStart(w0 w0Var, C0886m0 c0886m0) {
        this.f8608b = false;
        return c0886m0;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        view.requestApplyInsets();
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f8608b) {
            this.f8608b = false;
            this.c = false;
            L0 l3 = this.f8609d;
            if (l3 != null) {
                s0 s0Var = this.f8607a;
                s0Var.f8772t.f(AbstractC0451b.t(l3.f12715a.g(8)));
                s0.a(s0Var, l3);
                this.f8609d = null;
            }
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
    }
}

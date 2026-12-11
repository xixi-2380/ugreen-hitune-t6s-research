package androidx.compose.ui;

import androidx.compose.ui.node.E;
import androidx.compose.ui.node.InterfaceC0778j;
import androidx.compose.ui.node.Y;
import androidx.compose.ui.node.b0;
import kotlinx.coroutines.B;
import kotlinx.coroutines.C2134x;
import kotlinx.coroutines.D;
import kotlinx.coroutines.InterfaceC2117g0;
import kotlinx.coroutines.i0;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class o implements InterfaceC0778j {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public kotlinx.coroutines.internal.e f11758b;
    public int c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public o f11760e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public o f11761f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public b0 f11762g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Y f11763h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f11764i;
    public boolean j;
    public boolean k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f11765l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f11766m;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public o f11757a = this;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f11759d = -1;

    public final B B0() {
        kotlinx.coroutines.internal.e eVar = this.f11758b;
        if (eVar != null) {
            return eVar;
        }
        kotlinx.coroutines.internal.e eVarC = D.c(((androidx.compose.ui.platform.r) E.A(this)).getCoroutineContext().plus(new i0((InterfaceC2117g0) ((androidx.compose.ui.platform.r) E.A(this)).getCoroutineContext().get(C2134x.f35418b))));
        this.f11758b = eVarC;
        return eVarC;
    }

    public boolean C0() {
        return !(this instanceof androidx.compose.foundation.text2.input.internal.m);
    }

    public void D0() {
        if (this.f11766m) {
            throw new IllegalStateException("node attached multiple times");
        }
        if (this.f11763h == null) {
            throw new IllegalStateException("attach invoked on a node without a coordinator");
        }
        this.f11766m = true;
        this.k = true;
    }

    public void E0() {
        if (!this.f11766m) {
            throw new IllegalStateException("Cannot detach a node that is not attached");
        }
        if (this.k) {
            throw new IllegalStateException("Must run runAttachLifecycle() before markAsDetached()");
        }
        if (this.f11765l) {
            throw new IllegalStateException("Must run runDetachLifecycle() before markAsDetached()");
        }
        this.f11766m = false;
        kotlinx.coroutines.internal.e eVar = this.f11758b;
        if (eVar != null) {
            D.i(eVar, new ModifierNodeDetachedCancellationException());
            this.f11758b = null;
        }
    }

    public void I0() {
        if (!this.f11766m) {
            throw new IllegalStateException("reset() called on an unattached node");
        }
        H0();
    }

    public void J0() {
        if (!this.f11766m) {
            throw new IllegalStateException("Must run markAsAttached() prior to runAttachLifecycle");
        }
        if (!this.k) {
            throw new IllegalStateException("Must run runAttachLifecycle() only once after markAsAttached()");
        }
        this.k = false;
        F0();
        this.f11765l = true;
    }

    public void K0() {
        if (!this.f11766m) {
            throw new IllegalStateException("node detached multiple times");
        }
        if (this.f11763h == null) {
            throw new IllegalStateException("detach invoked on a node without a coordinator");
        }
        if (!this.f11765l) {
            throw new IllegalStateException("Must run runDetachLifecycle() once after runAttachLifecycle() and before markAsDetached()");
        }
        this.f11765l = false;
        G0();
    }

    public void L0(Y y6) {
        this.f11763h = y6;
    }

    public void F0() {
    }

    public void G0() {
    }

    public void H0() {
    }
}

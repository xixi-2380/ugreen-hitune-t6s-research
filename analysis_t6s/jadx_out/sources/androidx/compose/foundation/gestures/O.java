package androidx.compose.foundation.gestures;

import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class O implements N, T.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ T.b f8451a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f8452b;
    public boolean c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final kotlinx.coroutines.sync.d f8453d = new kotlinx.coroutines.sync.d();

    public O(T.b bVar) {
        this.f8451a = bVar;
    }

    @Override // T.b
    public final int L(float f10) {
        return this.f8451a.L(f10);
    }

    @Override // T.b
    public final float O(long j) {
        return this.f8451a.O(j);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(ContinuationImpl continuationImpl) {
        PressGestureScopeImpl$reset$1 pressGestureScopeImpl$reset$1;
        O o3;
        if (continuationImpl instanceof PressGestureScopeImpl$reset$1) {
            pressGestureScopeImpl$reset$1 = (PressGestureScopeImpl$reset$1) continuationImpl;
            int i3 = pressGestureScopeImpl$reset$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                pressGestureScopeImpl$reset$1.label = i3 - Integer.MIN_VALUE;
            } else {
                pressGestureScopeImpl$reset$1 = new PressGestureScopeImpl$reset$1(this, continuationImpl);
            }
        } else {
            pressGestureScopeImpl$reset$1 = new PressGestureScopeImpl$reset$1(this, continuationImpl);
        }
        Object obj = pressGestureScopeImpl$reset$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = pressGestureScopeImpl$reset$1.label;
        if (i10 == 0) {
            kotlin.f.b(obj);
            pressGestureScopeImpl$reset$1.L$0 = this;
            pressGestureScopeImpl$reset$1.label = 1;
            if (this.f8453d.c(pressGestureScopeImpl$reset$1) == coroutineSingletons) {
                return coroutineSingletons;
            }
            o3 = this;
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            o3 = (O) pressGestureScopeImpl$reset$1.L$0;
            kotlin.f.b(obj);
        }
        o3.f8452b = false;
        o3.c = false;
        return kotlin.m.f33901a;
    }

    @Override // T.b
    public final float b() {
        return this.f8451a.b();
    }

    @Override // T.b
    public final float b0(int i3) {
        return this.f8451a.b0(i3);
    }

    @Override // T.b
    public final float c0(float f10) {
        return this.f8451a.c0(f10);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object d(ContinuationImpl continuationImpl) {
        PressGestureScopeImpl$tryAwaitRelease$1 pressGestureScopeImpl$tryAwaitRelease$1;
        O o3;
        if (continuationImpl instanceof PressGestureScopeImpl$tryAwaitRelease$1) {
            pressGestureScopeImpl$tryAwaitRelease$1 = (PressGestureScopeImpl$tryAwaitRelease$1) continuationImpl;
            int i3 = pressGestureScopeImpl$tryAwaitRelease$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                pressGestureScopeImpl$tryAwaitRelease$1.label = i3 - Integer.MIN_VALUE;
            } else {
                pressGestureScopeImpl$tryAwaitRelease$1 = new PressGestureScopeImpl$tryAwaitRelease$1(this, continuationImpl);
            }
        } else {
            pressGestureScopeImpl$tryAwaitRelease$1 = new PressGestureScopeImpl$tryAwaitRelease$1(this, continuationImpl);
        }
        Object obj = pressGestureScopeImpl$tryAwaitRelease$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = pressGestureScopeImpl$tryAwaitRelease$1.label;
        if (i10 == 0) {
            kotlin.f.b(obj);
            if (this.f8452b || this.c) {
                o3 = this;
            } else {
                pressGestureScopeImpl$tryAwaitRelease$1.L$0 = this;
                pressGestureScopeImpl$tryAwaitRelease$1.label = 1;
                if (this.f8453d.c(pressGestureScopeImpl$tryAwaitRelease$1) == coroutineSingletons) {
                    return coroutineSingletons;
                }
                o3 = this;
            }
            return Boolean.valueOf(o3.f8452b);
        }
        if (i10 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        o3 = (O) pressGestureScopeImpl$tryAwaitRelease$1.L$0;
        kotlin.f.b(obj);
        o3.f8453d.e(null);
        return Boolean.valueOf(o3.f8452b);
    }

    @Override // T.b
    public final float i0() {
        return this.f8451a.i0();
    }

    @Override // T.b
    public final float k0(float f10) {
        return this.f8451a.k0(f10);
    }

    @Override // T.b
    public final long l(float f10) {
        return this.f8451a.l(f10);
    }

    @Override // T.b
    public final long n(long j) {
        return this.f8451a.n(j);
    }

    @Override // T.b
    public final int q0(long j) {
        return this.f8451a.q0(j);
    }

    @Override // T.b
    public final float v(long j) {
        return this.f8451a.v(j);
    }

    @Override // T.b
    public final long v0(long j) {
        return this.f8451a.v0(j);
    }

    @Override // T.b
    public final long z(float f10) {
        return this.f8451a.z(f10);
    }
}

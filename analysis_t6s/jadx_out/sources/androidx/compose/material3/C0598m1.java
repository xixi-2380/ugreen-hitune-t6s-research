package androidx.compose.material3;

import androidx.compose.animation.core.C0373a;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: renamed from: androidx.compose.material3.m1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0598m1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f10332a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f10333b;
    public float c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f10334d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C0373a f10335e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public androidx.compose.foundation.interaction.k f10336f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public androidx.compose.foundation.interaction.k f10337g;

    public C0598m1(float f10, float f11, float f12, float f13) {
        this.f10332a = f10;
        this.f10333b = f11;
        this.c = f12;
        this.f10334d = f13;
        this.f10335e = new C0373a(new T.e(f10), androidx.compose.animation.core.b0.c, null, 12);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public final Object a(androidx.compose.foundation.interaction.k kVar, ContinuationImpl continuationImpl) throws Throwable {
        FloatingActionButtonElevationAnimatable$animateElevation$1 floatingActionButtonElevationAnimatable$animateElevation$1;
        float f10;
        C0598m1 c0598m1;
        C0373a c0373a = this.f10335e;
        if (continuationImpl instanceof FloatingActionButtonElevationAnimatable$animateElevation$1) {
            floatingActionButtonElevationAnimatable$animateElevation$1 = (FloatingActionButtonElevationAnimatable$animateElevation$1) continuationImpl;
            int i3 = floatingActionButtonElevationAnimatable$animateElevation$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                floatingActionButtonElevationAnimatable$animateElevation$1.label = i3 - Integer.MIN_VALUE;
            } else {
                floatingActionButtonElevationAnimatable$animateElevation$1 = new FloatingActionButtonElevationAnimatable$animateElevation$1(this, continuationImpl);
            }
        } else {
            floatingActionButtonElevationAnimatable$animateElevation$1 = new FloatingActionButtonElevationAnimatable$animateElevation$1(this, continuationImpl);
        }
        Object obj = floatingActionButtonElevationAnimatable$animateElevation$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = floatingActionButtonElevationAnimatable$animateElevation$1.label;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kVar = (androidx.compose.foundation.interaction.k) floatingActionButtonElevationAnimatable$animateElevation$1.L$1;
            c0598m1 = (C0598m1) floatingActionButtonElevationAnimatable$animateElevation$1.L$0;
            try {
                kotlin.f.b(obj);
                c0598m1.f10336f = kVar;
                return kotlin.m.f33901a;
            } catch (Throwable th) {
                th = th;
                c0598m1.f10336f = kVar;
                throw th;
            }
        }
        kotlin.f.b(obj);
        if (kVar instanceof androidx.compose.foundation.interaction.p) {
            f10 = this.f10333b;
        } else if (kVar instanceof androidx.compose.foundation.interaction.i) {
            f10 = this.c;
        } else {
            f10 = kVar instanceof androidx.compose.foundation.interaction.f ? this.f10334d : this.f10332a;
        }
        this.f10337g = kVar;
        try {
            if (!T.e.a(((T.e) c0373a.f8204e.getValue()).f4783a, f10)) {
                androidx.compose.foundation.interaction.k kVar2 = this.f10336f;
                floatingActionButtonElevationAnimatable$animateElevation$1.L$0 = this;
                floatingActionButtonElevationAnimatable$animateElevation$1.L$1 = kVar;
                floatingActionButtonElevationAnimatable$animateElevation$1.label = 1;
                if (X0.a(c0373a, f10, kVar2, kVar, floatingActionButtonElevationAnimatable$animateElevation$1) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            }
            c0598m1 = this;
            c0598m1.f10336f = kVar;
            return kotlin.m.f33901a;
        } catch (Throwable th2) {
            th = th2;
            c0598m1 = this;
            c0598m1.f10336f = kVar;
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(ContinuationImpl continuationImpl) throws Throwable {
        FloatingActionButtonElevationAnimatable$snapElevation$1 floatingActionButtonElevationAnimatable$snapElevation$1;
        float f10;
        C0598m1 c0598m1;
        if (continuationImpl instanceof FloatingActionButtonElevationAnimatable$snapElevation$1) {
            floatingActionButtonElevationAnimatable$snapElevation$1 = (FloatingActionButtonElevationAnimatable$snapElevation$1) continuationImpl;
            int i3 = floatingActionButtonElevationAnimatable$snapElevation$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                floatingActionButtonElevationAnimatable$snapElevation$1.label = i3 - Integer.MIN_VALUE;
            } else {
                floatingActionButtonElevationAnimatable$snapElevation$1 = new FloatingActionButtonElevationAnimatable$snapElevation$1(this, continuationImpl);
            }
        } else {
            floatingActionButtonElevationAnimatable$snapElevation$1 = new FloatingActionButtonElevationAnimatable$snapElevation$1(this, continuationImpl);
        }
        Object obj = floatingActionButtonElevationAnimatable$snapElevation$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = floatingActionButtonElevationAnimatable$snapElevation$1.label;
        if (i10 == 0) {
            kotlin.f.b(obj);
            androidx.compose.foundation.interaction.k kVar = this.f10337g;
            if (kVar instanceof androidx.compose.foundation.interaction.p) {
                f10 = this.f10333b;
            } else if (kVar instanceof androidx.compose.foundation.interaction.i) {
                f10 = this.c;
            } else {
                f10 = kVar instanceof androidx.compose.foundation.interaction.f ? this.f10334d : this.f10332a;
            }
            C0373a c0373a = this.f10335e;
            if (!T.e.a(((T.e) c0373a.f8204e.getValue()).f4783a, f10)) {
                try {
                    T.e eVar = new T.e(f10);
                    floatingActionButtonElevationAnimatable$snapElevation$1.L$0 = this;
                    floatingActionButtonElevationAnimatable$snapElevation$1.label = 1;
                    if (c0373a.e(eVar, floatingActionButtonElevationAnimatable$snapElevation$1) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    c0598m1 = this;
                    c0598m1.f10336f = c0598m1.f10337g;
                } catch (Throwable th) {
                    th = th;
                    c0598m1 = this;
                    c0598m1.f10336f = c0598m1.f10337g;
                    throw th;
                }
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c0598m1 = (C0598m1) floatingActionButtonElevationAnimatable$snapElevation$1.L$0;
            try {
                kotlin.f.b(obj);
                c0598m1.f10336f = c0598m1.f10337g;
            } catch (Throwable th2) {
                th = th2;
                c0598m1.f10336f = c0598m1.f10337g;
                throw th;
            }
        }
        return kotlin.m.f33901a;
    }
}

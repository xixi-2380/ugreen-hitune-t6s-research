package androidx.compose.foundation;

import androidx.compose.foundation.gestures.C0438t;
import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.C0676f0;
import com.yalantis.ucrop.view.CropImageView;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class k0 implements androidx.compose.foundation.gestures.Z {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final X1.b f8584i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0676f0 f8585a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f8588e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C0676f0 f8586b = C0663c.I(0);
    public final androidx.compose.foundation.interaction.n c = new androidx.compose.foundation.interaction.n();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C0676f0 f8587d = C0663c.I(Integer.MAX_VALUE);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final C0438t f8589f = new C0438t(new Function1() { // from class: androidx.compose.foundation.ScrollState$scrollableState$1
        {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return invoke(((Number) obj).floatValue());
        }

        public final Float invoke(float f10) {
            float fK = this.this$0.f8585a.k() + f10;
            k0 k0Var = this.this$0;
            float f11 = fK + k0Var.f8588e;
            float fO = p000a.a.o(f11, CropImageView.DEFAULT_ASPECT_RATIO, k0Var.f8587d.k());
            boolean z10 = f11 == fO;
            float fK2 = fO - this.this$0.f8585a.k();
            int iX = p078fc.b.X(fK2);
            k0 k0Var2 = this.this$0;
            k0Var2.f8585a.l(k0Var2.f8585a.k() + iX);
            this.this$0.f8588e = fK2 - iX;
            if (!z10) {
                f10 = fK2;
            }
            return Float.valueOf(f10);
        }
    });

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final androidx.compose.runtime.D f8590g = C0663c.A(new p051dc.a() { // from class: androidx.compose.foundation.ScrollState$canScrollForward$2
        {
            super(0);
        }

        @Override // p051dc.a
        public final Boolean invoke() {
            return Boolean.valueOf(this.this$0.f8585a.k() < this.this$0.f8587d.k());
        }
    });

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final androidx.compose.runtime.D f8591h = C0663c.A(new p051dc.a() { // from class: androidx.compose.foundation.ScrollState$canScrollBackward$2
        {
            super(0);
        }

        @Override // p051dc.a
        public final Boolean invoke() {
            return Boolean.valueOf(this.this$0.f8585a.k() > 0);
        }
    });

    static {
        ScrollState$Companion$Saver$1 scrollState$Companion$Saver$1 = new Function2() { // from class: androidx.compose.foundation.ScrollState$Companion$Saver$1
            @Override // kotlin.jvm.functions.Function2
            public final Integer invoke(androidx.compose.runtime.saveable.l lVar, k0 k0Var) {
                return Integer.valueOf(k0Var.f8585a.k());
            }
        };
        ScrollState$Companion$Saver$2 scrollState$Companion$Saver$2 = new Function1() { // from class: androidx.compose.foundation.ScrollState$Companion$Saver$2
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return invoke(((Number) obj).intValue());
            }

            public final k0 invoke(int i3) {
                return new k0(i3);
            }
        };
        X1.b bVar = androidx.compose.runtime.saveable.k.f10893a;
        f8584i = new X1.b(15, scrollState$Companion$Saver$1, scrollState$Companion$Saver$2);
    }

    public k0(int i3) {
        this.f8585a = C0663c.I(i3);
    }

    @Override // androidx.compose.foundation.gestures.Z
    public final boolean a() {
        return ((Boolean) this.f8590g.getValue()).booleanValue();
    }

    @Override // androidx.compose.foundation.gestures.Z
    public final boolean b() {
        return this.f8589f.b();
    }

    @Override // androidx.compose.foundation.gestures.Z
    public final boolean c() {
        return ((Boolean) this.f8591h.getValue()).booleanValue();
    }

    @Override // androidx.compose.foundation.gestures.Z
    public final Object d(MutatePriority mutatePriority, Function2 function2, Continuation continuation) {
        Object objD = this.f8589f.d(mutatePriority, function2, continuation);
        return objD == CoroutineSingletons.COROUTINE_SUSPENDED ? objD : kotlin.m.f33901a;
    }

    @Override // androidx.compose.foundation.gestures.Z
    public final float e(float f10) {
        return this.f8589f.e(f10);
    }

    public final void f(int i3) {
        C0676f0 c0676f0 = this.f8585a;
        this.f8587d.l(i3);
        androidx.compose.runtime.snapshots.g gVarH = androidx.compose.runtime.snapshots.l.h((androidx.compose.runtime.snapshots.g) androidx.compose.runtime.snapshots.l.f10937b.get(), null, false);
        try {
            androidx.compose.runtime.snapshots.g gVarJ = gVarH.j();
            try {
                if (c0676f0.k() > i3) {
                    c0676f0.l(i3);
                }
                androidx.compose.runtime.snapshots.g.p(gVarJ);
                gVarH.c();
            } catch (Throwable th) {
                androidx.compose.runtime.snapshots.g.p(gVarJ);
                throw th;
            }
        } catch (Throwable th2) {
            gVarH.c();
            throw th2;
        }
    }
}

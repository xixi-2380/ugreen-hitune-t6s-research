package androidx.compose.material3;

import androidx.compose.animation.core.AbstractC0374b;
import androidx.compose.animation.core.C0373a;
import androidx.compose.foundation.MutatePriority;
import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.C0674e0;
import androidx.compose.runtime.C0682i0;
import com.yalantis.ucrop.view.CropImageView;
import kotlin.Pair;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class D3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f9841a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final androidx.compose.runtime.D f9842b;
    public final C0682i0 c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C0682i0 f9843d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C0682i0 f9844e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final C0682i0 f9845f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final C0674e0 f9846g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final C0674e0 f9847h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final androidx.compose.foundation.Y f9848i;
    public final androidx.compose.runtime.D j;
    public final C0373a k;

    public D3(int i3, int i10, final boolean z10) {
        if (i3 < 0 || i3 >= 24) {
            throw new IllegalArgumentException("initialHour should in [0..23] range");
        }
        if (i10 < 0 || i10 >= 60) {
            throw new IllegalArgumentException("initialMinute should be in [0..59] range");
        }
        this.f9841a = z10;
        androidx.compose.runtime.T t3 = androidx.compose.runtime.T.f10671f;
        this.f9842b = C0663c.z(t3, new p051dc.a() { // from class: androidx.compose.material3.TimePickerState$selectorPos$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // p051dc.a
            public /* synthetic */ Object invoke() {
                return new T.f(m270invokeRKDOV3M());
            }

            /* JADX INFO: renamed from: invoke-RKDOV3M, reason: not valid java name */
            public final long m270invokeRKDOV3M() {
                boolean zBooleanValue = ((Boolean) this.this$0.f9845f.getValue()).booleanValue();
                float f10 = 2;
                float f11 = p285y.d0.f38775g / f10;
                float f12 = (((z10 && zBooleanValue && this.this$0.e() == 0) ? C3.f9825b : C3.f9824a) - f11) + f11;
                float fCos = ((float) Math.cos(((Number) this.this$0.k.d()).floatValue())) * f12;
                float f13 = p285y.d0.f38771b / f10;
                return p195p6.a.b(fCos + f13, (f12 * ((float) Math.sin(((Number) this.this$0.k.d()).floatValue()))) + f13);
            }
        });
        this.c = C0663c.J(new T.i(T.i.f4791b), t3);
        this.f9843d = C0663c.J(new F2(0), t3);
        this.f9844e = C0663c.J(Boolean.valueOf(i3 >= 12 && !z10), t3);
        this.f9845f = C0663c.J(Boolean.valueOf(i3 >= 12), t3);
        C0674e0 c0674e0H = C0663c.H(((i3 % 12) * 0.5235988f) - 1.5707964f);
        this.f9846g = c0674e0H;
        this.f9847h = C0663c.H((i10 * 0.10471976f) - 1.5707964f);
        this.f9848i = new androidx.compose.foundation.Y();
        this.j = C0663c.A(new p051dc.a() { // from class: androidx.compose.material3.TimePickerState$isAfternoon$2
            {
                super(0);
            }

            @Override // p051dc.a
            public final Boolean invoke() {
                D3 d10 = this.this$0;
                return Boolean.valueOf((d10.f9841a && ((Boolean) d10.f9845f.getValue()).booleanValue()) || ((Boolean) this.this$0.f9844e.getValue()).booleanValue());
            }
        });
        this.k = AbstractC0374b.a(c0674e0H.k());
    }

    public static int j(float f10) {
        return ((int) ((((double) f10) + (((double) 0.05235988f) + 1.5707963267948966d)) / ((double) 0.10471976f))) % 60;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x00ae, code lost:
    
        if (androidx.compose.animation.core.C0373a.b(r9, r2, r1, null, null, r6, 12) == r0) goto L27;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(kotlin.coroutines.jvm.internal.ContinuationImpl r9) {
        /*
            r8 = this;
            boolean r0 = r9 instanceof androidx.compose.material3.TimePickerState$animateToCurrent$1
            if (r0 == 0) goto L14
            r0 = r9
            androidx.compose.material3.TimePickerState$animateToCurrent$1 r0 = (androidx.compose.material3.TimePickerState$animateToCurrent$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.label = r1
        L12:
            r6 = r0
            goto L1a
        L14:
            androidx.compose.material3.TimePickerState$animateToCurrent$1 r0 = new androidx.compose.material3.TimePickerState$animateToCurrent$1
            r0.<init>(r8, r9)
            goto L12
        L1a:
            java.lang.Object r9 = r6.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r6.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L3f
            if (r1 == r3) goto L35
            if (r1 != r2) goto L2d
            kotlin.f.b(r9)
            goto Lb1
        L2d:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r0)
            throw r9
        L35:
            float r1 = r6.F$0
            java.lang.Object r3 = r6.L$0
            androidx.compose.material3.D3 r3 = (androidx.compose.material3.D3) r3
            kotlin.f.b(r9)
            goto L8f
        L3f:
            kotlin.f.b(r9)
            int r9 = r8.e()
            androidx.compose.runtime.e0 r1 = r8.f9846g
            androidx.compose.runtime.e0 r4 = r8.f9847h
            if (r9 != 0) goto L59
            float r9 = r4.k()
            float r1 = r1.k()
            kotlin.Pair r9 = androidx.compose.material3.C3.r(r9, r1)
            goto L65
        L59:
            float r9 = r1.k()
            float r1 = r4.k()
            kotlin.Pair r9 = androidx.compose.material3.C3.r(r9, r1)
        L65:
            java.lang.Object r1 = r9.component1()
            java.lang.Number r1 = (java.lang.Number) r1
            float r1 = r1.floatValue()
            java.lang.Object r9 = r9.component2()
            java.lang.Number r9 = (java.lang.Number) r9
            float r9 = r9.floatValue()
            java.lang.Float r4 = new java.lang.Float
            r4.<init>(r1)
            r6.L$0 = r8
            r6.F$0 = r9
            r6.label = r3
            androidx.compose.animation.core.a r1 = r8.k
            java.lang.Object r1 = r1.e(r4, r6)
            if (r1 != r0) goto L8d
            goto Lb0
        L8d:
            r3 = r8
            r1 = r9
        L8f:
            androidx.compose.animation.core.a r9 = r3.k
            r3 = r2
            java.lang.Float r2 = new java.lang.Float
            r2.<init>(r1)
            r1 = 0
            r4 = 6
            r5 = 200(0xc8, float:2.8E-43)
            r7 = 0
            androidx.compose.animation.core.Y r1 = androidx.compose.animation.core.AbstractC0374b.x(r5, r1, r7, r4)
            r6.L$0 = r7
            r6.label = r3
            r4 = 0
            r5 = 0
            r7 = 12
            r3 = r1
            r1 = r9
            java.lang.Object r9 = androidx.compose.animation.core.C0373a.b(r1, r2, r3, r4, r5, r6, r7)
            if (r9 != r0) goto Lb1
        Lb0:
            return r0
        Lb1:
            kotlin.m r9 = kotlin.m.f33901a
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.D3.a(kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public final long b() {
        return ((T.i) this.c.getValue()).f4792a;
    }

    public final int c() {
        return (((int) ((((double) this.f9846g.k()) + (((double) 0.2617994f) + 1.5707963267948966d)) / ((double) 0.5235988f))) % 12) + (((Boolean) this.j.getValue()).booleanValue() ? 12 : 0);
    }

    public final int d() {
        int iC = c();
        if (this.f9841a) {
            return iC % 24;
        }
        if (iC % 12 == 0) {
            return 12;
        }
        return ((Boolean) this.j.getValue()).booleanValue() ? iC - 12 : iC;
    }

    public final int e() {
        return ((F2) this.f9843d.getValue()).f9868a;
    }

    public final void f(float f10, float f11, float f12) {
        if (e() == 0 && this.f9841a) {
            int iB = (int) (b() >> 32);
            int iB2 = (int) (b() & 4294967295L);
            float f13 = C3.f9824a;
            this.f9845f.setValue(Boolean.valueOf(((float) Math.hypot((double) (((float) iB) - f10), (double) (((float) iB2) - f11))) < f12));
        }
    }

    /* JADX WARN: Code duplicated, block: B:48:0x0124 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    public final Object g(float f10, float f11, float f12, boolean z10, ContinuationImpl continuationImpl) {
        TimePickerState$onTap$1 timePickerState$onTap$1;
        float f13;
        D3 d10;
        float f14;
        boolean z11;
        Pair pairR;
        D3 d11;
        C0373a c0373a;
        Object second;
        androidx.compose.animation.core.Y yX;
        float f15 = f11;
        if (continuationImpl instanceof TimePickerState$onTap$1) {
            timePickerState$onTap$1 = (TimePickerState$onTap$1) continuationImpl;
            int i3 = timePickerState$onTap$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                timePickerState$onTap$1.label = i3 - Integer.MIN_VALUE;
            } else {
                timePickerState$onTap$1 = new TimePickerState$onTap$1(this, continuationImpl);
            }
        } else {
            timePickerState$onTap$1 = new TimePickerState$onTap$1(this, continuationImpl);
        }
        TimePickerState$onTap$1 timePickerState$onTap$2 = timePickerState$onTap$1;
        Object obj = timePickerState$onTap$2.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = timePickerState$onTap$2.label;
        kotlin.m mVar = kotlin.m.f33901a;
        if (i10 == 0) {
            kotlin.f.b(obj);
            float fB = f15 - ((int) (b() & 4294967295L));
            float fB2 = f10 - ((int) (b() >> 32));
            float f16 = C3.f9824a;
            float fAtan2 = ((float) Math.atan2(fB, fB2)) - 1.5707964f;
            if (fAtan2 < CropImageView.DEFAULT_ASPECT_RATIO) {
                fAtan2 += 6.2831855f;
            }
            timePickerState$onTap$2.L$0 = this;
            timePickerState$onTap$2.F$0 = f10;
            timePickerState$onTap$2.F$1 = f15;
            f13 = f12;
            timePickerState$onTap$2.F$2 = f13;
            timePickerState$onTap$2.Z$0 = z10;
            timePickerState$onTap$2.label = 1;
            Object objB = this.f9848i.b(MutatePriority.UserInput, new TimePickerState$update$2(this, fAtan2, true, null), timePickerState$onTap$2);
            if (objB != coroutineSingletons) {
                objB = mVar;
            }
            if (objB != coroutineSingletons) {
                d10 = this;
                f14 = f10;
                z11 = z10;
            }
            return coroutineSingletons;
        }
        if (i10 == 1) {
            z11 = timePickerState$onTap$2.Z$0;
            float f17 = timePickerState$onTap$2.F$2;
            float f18 = timePickerState$onTap$2.F$1;
            f14 = timePickerState$onTap$2.F$0;
            d10 = (D3) timePickerState$onTap$2.L$0;
            kotlin.f.b(obj);
            f13 = f17;
            f15 = f18;
        } else {
            if (i10 != 2) {
                if (i10 == 3) {
                    kotlin.f.b(obj);
                    return mVar;
                }
                if (i10 != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.f.b(obj);
                return mVar;
            }
            pairR = (Pair) timePickerState$onTap$2.L$1;
            d11 = (D3) timePickerState$onTap$2.L$0;
            kotlin.f.b(obj);
        }
        c0373a = d11.k;
        second = pairR.getSecond();
        yX = AbstractC0374b.x(200, 0, null, 6);
        timePickerState$onTap$2.L$0 = null;
        timePickerState$onTap$2.L$1 = null;
        timePickerState$onTap$2.label = 3;
        if (C0373a.b(c0373a, second, yX, null, null, timePickerState$onTap$2, 12) != coroutineSingletons) {
            return coroutineSingletons;
        }
        return mVar;
        d10.f(f14, f15, f13);
        C0373a c0373a2 = d10.k;
        if (d10.e() != 0) {
            timePickerState$onTap$2.L$0 = null;
            timePickerState$onTap$2.label = 4;
            if (d10.i(timePickerState$onTap$2) != coroutineSingletons) {
                return mVar;
            }
        } else {
            if (z11) {
                d10.h(1);
                return mVar;
            }
            pairR = C3.r(((Number) c0373a2.d()).floatValue(), d10.f9846g.k());
            Object first = pairR.getFirst();
            timePickerState$onTap$2.L$0 = d10;
            timePickerState$onTap$2.L$1 = pairR;
            timePickerState$onTap$2.label = 2;
            if (c0373a2.e(first, timePickerState$onTap$2) != coroutineSingletons) {
                d11 = d10;
                c0373a = d11.k;
                second = pairR.getSecond();
                yX = AbstractC0374b.x(200, 0, null, 6);
                timePickerState$onTap$2.L$0 = null;
                timePickerState$onTap$2.L$1 = null;
                timePickerState$onTap$2.label = 3;
                if (C0373a.b(c0373a, second, yX, null, null, timePickerState$onTap$2, 12) != coroutineSingletons) {
                    return mVar;
                }
            }
        }
        return coroutineSingletons;
    }

    public final void h(int i3) {
        this.f9843d.setValue(new F2(i3));
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x008a, code lost:
    
        if (androidx.compose.animation.core.C0373a.b(r9, r1, r3, null, null, r6, 12) == r0) goto L23;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object i(kotlin.coroutines.jvm.internal.ContinuationImpl r9) {
        /*
            r8 = this;
            boolean r0 = r9 instanceof androidx.compose.material3.TimePickerState$settle$1
            if (r0 == 0) goto L14
            r0 = r9
            androidx.compose.material3.TimePickerState$settle$1 r0 = (androidx.compose.material3.TimePickerState$settle$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.label = r1
        L12:
            r6 = r0
            goto L1a
        L14:
            androidx.compose.material3.TimePickerState$settle$1 r0 = new androidx.compose.material3.TimePickerState$settle$1
            r0.<init>(r8, r9)
            goto L12
        L1a:
            java.lang.Object r9 = r6.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r6.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L40
            if (r1 == r3) goto L34
            if (r1 != r2) goto L2c
            kotlin.f.b(r9)
            goto L8d
        L2c:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r0)
            throw r9
        L34:
            java.lang.Object r1 = r6.L$1
            kotlin.Pair r1 = (kotlin.Pair) r1
            java.lang.Object r3 = r6.L$0
            androidx.compose.material3.D3 r3 = (androidx.compose.material3.D3) r3
            kotlin.f.b(r9)
            goto L6b
        L40:
            kotlin.f.b(r9)
            androidx.compose.animation.core.a r9 = r8.k
            java.lang.Object r1 = r9.d()
            java.lang.Number r1 = (java.lang.Number) r1
            float r1 = r1.floatValue()
            androidx.compose.runtime.e0 r4 = r8.f9847h
            float r4 = r4.k()
            kotlin.Pair r1 = androidx.compose.material3.C3.r(r1, r4)
            java.lang.Object r4 = r1.getFirst()
            r6.L$0 = r8
            r6.L$1 = r1
            r6.label = r3
            java.lang.Object r9 = r9.e(r4, r6)
            if (r9 != r0) goto L6a
            goto L8c
        L6a:
            r3 = r8
        L6b:
            androidx.compose.animation.core.a r9 = r3.k
            java.lang.Object r1 = r1.getSecond()
            r3 = 0
            r4 = 6
            r5 = 200(0xc8, float:2.8E-43)
            r7 = 0
            androidx.compose.animation.core.Y r3 = androidx.compose.animation.core.AbstractC0374b.x(r5, r3, r7, r4)
            r6.L$0 = r7
            r6.L$1 = r7
            r6.label = r2
            r4 = 0
            r5 = 0
            r7 = 12
            r2 = r1
            r1 = r9
            java.lang.Object r9 = androidx.compose.animation.core.C0373a.b(r1, r2, r3, r4, r5, r6, r7)
            if (r9 != r0) goto L8d
        L8c:
            return r0
        L8d:
            kotlin.m r9 = kotlin.m.f33901a
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.D3.i(kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }
}

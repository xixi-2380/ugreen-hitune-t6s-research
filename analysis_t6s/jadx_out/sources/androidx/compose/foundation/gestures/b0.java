package androidx.compose.foundation.gestures;

import androidx.compose.foundation.MutatePriority;
import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.C0682i0;
import com.yalantis.ucrop.view.CropImageView;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$LongRef;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Z f8502a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Orientation f8503b;
    public androidx.compose.foundation.d0 c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f8504d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public J f8505e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public androidx.compose.ui.input.nestedscroll.b f8506f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final C0682i0 f8507g = C0663c.J(Boolean.FALSE, androidx.compose.runtime.T.f10671f);

    public b0(Z z10, Orientation orientation, androidx.compose.foundation.d0 d0Var, boolean z11, J j, androidx.compose.ui.input.nestedscroll.b bVar) {
        this.f8502a = z10;
        this.f8503b = orientation;
        this.c = d0Var;
        this.f8504d = z11;
        this.f8505e = j;
        this.f8506f = bVar;
    }

    public final long a(final Q q3, long j, final int i3) {
        Function1 function1 = new Function1() { // from class: androidx.compose.foundation.gestures.ScrollingLogic$dispatchScroll$performScroll$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* synthetic */ Object invoke(Object obj) {
                return new F.c(m87invokeMKHz9U(((F.c) obj).f1553a));
            }

            /* JADX INFO: renamed from: invoke-MK-Hz9U, reason: not valid java name */
            public final long m87invokeMKHz9U(long j2) {
                androidx.compose.ui.input.nestedscroll.b bVar = this.this$0.f8506f;
                int i10 = i3;
                androidx.compose.ui.input.nestedscroll.d dVarD = bVar.d();
                long jA = dVarD != null ? dVarD.A(i10, j2) : F.c.f1550b;
                long jF = F.c.f(j2, jA);
                b0 b0Var = this.this$0;
                Orientation orientation = b0Var.f8503b;
                Orientation orientation2 = Orientation.Horizontal;
                long jA2 = F.c.a(orientation == orientation2 ? 1 : 2, jF);
                if (b0Var.f8504d) {
                    jA2 = F.c.h(-1.0f, jA2);
                }
                float fD = b0Var.f8503b == orientation2 ? F.c.d(jA2) : F.c.e(jA2);
                b0 b0Var2 = this.this$0;
                long jD = b0Var2.d(q3.a(fD));
                if (b0Var2.f8504d) {
                    jD = F.c.h(-1.0f, jD);
                }
                long j3 = jD;
                long jF2 = F.c.f(jF, j3);
                androidx.compose.ui.input.nestedscroll.b bVar2 = this.this$0.f8506f;
                int i11 = i3;
                androidx.compose.ui.input.nestedscroll.d dVarD2 = bVar2.d();
                return F.c.g(F.c.g(jA, j3), dVarD2 != null ? dVarD2.K(i11, j3, jF2) : F.c.f1550b);
            }
        };
        androidx.compose.foundation.d0 d0Var = this.c;
        if (i3 == 4) {
            return ((F.c) function1.invoke(new F.c(j))).f1553a;
        }
        return (d0Var == null || !(this.f8502a.a() || this.f8502a.c())) ? ((F.c) function1.invoke(new F.c(j))).f1553a : d0Var.c(j, i3, function1);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(long j, ContinuationImpl continuationImpl) {
        ScrollingLogic$doFlingAnimation$1 scrollingLogic$doFlingAnimation$1;
        Ref$LongRef ref$LongRef;
        if (continuationImpl instanceof ScrollingLogic$doFlingAnimation$1) {
            scrollingLogic$doFlingAnimation$1 = (ScrollingLogic$doFlingAnimation$1) continuationImpl;
            int i3 = scrollingLogic$doFlingAnimation$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                scrollingLogic$doFlingAnimation$1.label = i3 - Integer.MIN_VALUE;
            } else {
                scrollingLogic$doFlingAnimation$1 = new ScrollingLogic$doFlingAnimation$1(this, continuationImpl);
            }
        } else {
            scrollingLogic$doFlingAnimation$1 = new ScrollingLogic$doFlingAnimation$1(this, continuationImpl);
        }
        Object obj = scrollingLogic$doFlingAnimation$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = scrollingLogic$doFlingAnimation$1.label;
        if (i10 == 0) {
            kotlin.f.b(obj);
            Ref$LongRef ref$LongRef2 = new Ref$LongRef();
            ref$LongRef2.element = j;
            Z z10 = this.f8502a;
            ScrollingLogic$doFlingAnimation$2 scrollingLogic$doFlingAnimation$2 = new ScrollingLogic$doFlingAnimation$2(this, ref$LongRef2, j, null);
            scrollingLogic$doFlingAnimation$1.L$0 = ref$LongRef2;
            scrollingLogic$doFlingAnimation$1.label = 1;
            if (z10.d(MutatePriority.Default, scrollingLogic$doFlingAnimation$2, scrollingLogic$doFlingAnimation$1) == coroutineSingletons) {
                return coroutineSingletons;
            }
            ref$LongRef = ref$LongRef2;
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ref$LongRef = (Ref$LongRef) scrollingLogic$doFlingAnimation$1.L$0;
            kotlin.f.b(obj);
        }
        return new T.o(ref$LongRef.element);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0073, code lost:
    
        if (r2.d(r7, r9, r0) == r1) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0076, code lost:
    
        r7 = r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0085, code lost:
    
        if (r9.invoke(r2, r0) == r1) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0087, code lost:
    
        return r1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object c(long r7, kotlin.coroutines.jvm.internal.ContinuationImpl r9) {
        /*
            r6 = this;
            boolean r0 = r9 instanceof androidx.compose.foundation.gestures.ScrollingLogic$onDragStopped$1
            if (r0 == 0) goto L13
            r0 = r9
            androidx.compose.foundation.gestures.ScrollingLogic$onDragStopped$1 r0 = (androidx.compose.foundation.gestures.ScrollingLogic$onDragStopped$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            androidx.compose.foundation.gestures.ScrollingLogic$onDragStopped$1 r0 = new androidx.compose.foundation.gestures.ScrollingLogic$onDragStopped$1
            r0.<init>(r6, r9)
        L18:
            java.lang.Object r9 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L37
            if (r2 == r4) goto L2f
            if (r2 != r3) goto L27
            goto L2f
        L27:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L2f:
            java.lang.Object r7 = r0.L$0
            androidx.compose.foundation.gestures.b0 r7 = (androidx.compose.foundation.gestures.b0) r7
            kotlin.f.b(r9)
            goto L88
        L37:
            kotlin.f.b(r9)
            androidx.compose.runtime.i0 r9 = r6.f8507g
            java.lang.Boolean r2 = java.lang.Boolean.TRUE
            r9.setValue(r2)
            androidx.compose.foundation.gestures.Orientation r9 = r6.f8503b
            androidx.compose.foundation.gestures.Orientation r2 = androidx.compose.foundation.gestures.Orientation.Horizontal
            r5 = 0
            if (r9 != r2) goto L4d
            long r7 = T.o.a(r7, r4, r5, r5)
            goto L51
        L4d:
            long r7 = T.o.a(r7, r3, r5, r5)
        L51:
            androidx.compose.foundation.gestures.ScrollingLogic$onDragStopped$performFling$1 r9 = new androidx.compose.foundation.gestures.ScrollingLogic$onDragStopped$performFling$1
            r2 = 0
            r9.<init>(r6, r2)
            androidx.compose.foundation.d0 r2 = r6.c
            if (r2 == 0) goto L78
            androidx.compose.foundation.gestures.Z r5 = r6.f8502a
            boolean r5 = r5.a()
            if (r5 != 0) goto L6b
            androidx.compose.foundation.gestures.Z r5 = r6.f8502a
            boolean r5 = r5.c()
            if (r5 == 0) goto L78
        L6b:
            r0.L$0 = r6
            r0.label = r4
            java.lang.Object r7 = r2.d(r7, r9, r0)
            if (r7 != r1) goto L76
            goto L87
        L76:
            r7 = r6
            goto L88
        L78:
            T.o r2 = new T.o
            r2.<init>(r7)
            r0.L$0 = r6
            r0.label = r3
            java.lang.Object r7 = r9.invoke(r2, r0)
            if (r7 != r1) goto L76
        L87:
            return r1
        L88:
            androidx.compose.runtime.i0 r7 = r7.f8507g
            java.lang.Boolean r8 = java.lang.Boolean.FALSE
            r7.setValue(r8)
            kotlin.m r7 = kotlin.m.f33901a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.b0.c(long, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public final long d(float f10) {
        if (f10 != CropImageView.DEFAULT_ASPECT_RATIO) {
            return this.f8503b == Orientation.Horizontal ? p000a.a.b(f10, CropImageView.DEFAULT_ASPECT_RATIO) : p000a.a.b(CropImageView.DEFAULT_ASPECT_RATIO, f10);
        }
        int i3 = F.c.f1552e;
        return F.c.f1550b;
    }
}

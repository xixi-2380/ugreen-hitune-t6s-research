package androidx.compose.foundation.gestures;

import androidx.compose.ui.input.pointer.PointerEventPass;
import androidx.compose.ui.node.AbstractC0779k;
import androidx.compose.ui.node.InterfaceC0777i;
import androidx.compose.ui.node.j0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: androidx.compose.foundation.gestures.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0421b extends AbstractC0779k implements j0, InterfaceC0777i {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final androidx.compose.ui.input.pointer.A f8490A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final kotlinx.coroutines.channels.c f8491B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public androidx.compose.foundation.interaction.b f8492C;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Function1 f8493p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f8494q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public androidx.compose.foundation.interaction.m f8495r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public p051dc.a f8496s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public p051dc.o f8497t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public p051dc.o f8498u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f8499v;
    public final Function1 w = new Function1() { // from class: androidx.compose.foundation.gestures.AbstractDraggableNode$_canDrag$1
        {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Boolean invoke(androidx.compose.ui.input.pointer.o oVar) {
            return (Boolean) this.this$0.f8493p.invoke(oVar);
        }
    };
    public final p051dc.a x = new p051dc.a() { // from class: androidx.compose.foundation.gestures.AbstractDraggableNode$_startDragImmediately$1
        {
            super(0);
        }

        @Override // p051dc.a
        public final Boolean invoke() {
            return (Boolean) this.this$0.f8496s.invoke();
        }
    };

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final K.d f8500y = new K.d();

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public boolean f8501z;

    public AbstractC0421b(Function1 function1, boolean z10, androidx.compose.foundation.interaction.m mVar, p051dc.a aVar, p051dc.o oVar, p051dc.o oVar2, boolean z11) {
        this.f8493p = function1;
        this.f8494q = z10;
        this.f8495r = mVar;
        this.f8496s = aVar;
        this.f8497t = oVar;
        this.f8498u = oVar2;
        this.f8499v = z11;
        AbstractDraggableNode$pointerInputNode$1 abstractDraggableNode$pointerInputNode$1 = new AbstractDraggableNode$pointerInputNode$1(this, null);
        androidx.compose.ui.input.pointer.h hVar = androidx.compose.ui.input.pointer.x.f11442a;
        androidx.compose.ui.input.pointer.A a2 = new androidx.compose.ui.input.pointer.A(abstractDraggableNode$pointerInputNode$1);
        M0(a2);
        this.f8490A = a2;
        this.f8491B = kotlinx.coroutines.channels.l.a(Integer.MAX_VALUE, 6, null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x005f, code lost:
    
        if (((androidx.compose.foundation.interaction.n) r2).b(r6, r0) == r1) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0077, code lost:
    
        if (r8.invoke(r9, r10, r0) == r1) goto L26;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object O0(androidx.compose.foundation.gestures.AbstractC0421b r8, kotlinx.coroutines.B r9, kotlin.coroutines.jvm.internal.ContinuationImpl r10) {
        /*
            r8.getClass()
            boolean r0 = r10 instanceof androidx.compose.foundation.gestures.AbstractDraggableNode$processDragCancel$1
            if (r0 == 0) goto L16
            r0 = r10
            androidx.compose.foundation.gestures.AbstractDraggableNode$processDragCancel$1 r0 = (androidx.compose.foundation.gestures.AbstractDraggableNode$processDragCancel$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.label = r1
            goto L1b
        L16:
            androidx.compose.foundation.gestures.AbstractDraggableNode$processDragCancel$1 r0 = new androidx.compose.foundation.gestures.AbstractDraggableNode$processDragCancel$1
            r0.<init>(r8, r10)
        L1b:
            java.lang.Object r10 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L43
            if (r2 == r4) goto L36
            if (r2 != r3) goto L2e
            kotlin.f.b(r10)
            goto L7a
        L2e:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L36:
            java.lang.Object r8 = r0.L$1
            r9 = r8
            kotlinx.coroutines.B r9 = (kotlinx.coroutines.B) r9
            java.lang.Object r8 = r0.L$0
            androidx.compose.foundation.gestures.b r8 = (androidx.compose.foundation.gestures.AbstractC0421b) r8
            kotlin.f.b(r10)
            goto L62
        L43:
            kotlin.f.b(r10)
            androidx.compose.foundation.interaction.b r10 = r8.f8492C
            if (r10 == 0) goto L64
            androidx.compose.foundation.interaction.m r2 = r8.f8495r
            if (r2 == 0) goto L62
            androidx.compose.foundation.interaction.a r6 = new androidx.compose.foundation.interaction.a
            r6.<init>(r10)
            r0.L$0 = r8
            r0.L$1 = r9
            r0.label = r4
            androidx.compose.foundation.interaction.n r2 = (androidx.compose.foundation.interaction.n) r2
            java.lang.Object r10 = r2.b(r6, r0)
            if (r10 != r1) goto L62
            goto L79
        L62:
            r8.f8492C = r5
        L64:
            dc.o r8 = r8.f8498u
            long r6 = T.o.f4801b
            T.o r10 = new T.o
            r10.<init>(r6)
            r0.L$0 = r5
            r0.L$1 = r5
            r0.label = r3
            java.lang.Object r8 = r8.invoke(r9, r10, r0)
            if (r8 != r1) goto L7a
        L79:
            return r1
        L7a:
            kotlin.m r8 = kotlin.m.f33901a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.AbstractC0421b.O0(androidx.compose.foundation.gestures.b, kotlinx.coroutines.B, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00c0, code lost:
    
        if (r7.invoke(r8, r2, r0) == r1) goto L34;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object P0(androidx.compose.foundation.gestures.AbstractC0421b r7, kotlinx.coroutines.B r8, androidx.compose.foundation.gestures.C0443y r9, kotlin.coroutines.jvm.internal.ContinuationImpl r10) {
        /*
            r7.getClass()
            boolean r0 = r10 instanceof androidx.compose.foundation.gestures.AbstractDraggableNode$processDragStart$1
            if (r0 == 0) goto L16
            r0 = r10
            androidx.compose.foundation.gestures.AbstractDraggableNode$processDragStart$1 r0 = (androidx.compose.foundation.gestures.AbstractDraggableNode$processDragStart$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.label = r1
            goto L1b
        L16:
            androidx.compose.foundation.gestures.AbstractDraggableNode$processDragStart$1 r0 = new androidx.compose.foundation.gestures.AbstractDraggableNode$processDragStart$1
            r0.<init>(r7, r10)
        L1b:
            java.lang.Object r10 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 3
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L5f
            if (r2 == r5) goto L4d
            if (r2 == r4) goto L39
            if (r2 != r3) goto L31
            kotlin.f.b(r10)
            goto Lc3
        L31:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L39:
            java.lang.Object r7 = r0.L$3
            androidx.compose.foundation.interaction.b r7 = (androidx.compose.foundation.interaction.b) r7
            java.lang.Object r8 = r0.L$2
            androidx.compose.foundation.gestures.y r8 = (androidx.compose.foundation.gestures.C0443y) r8
            java.lang.Object r9 = r0.L$1
            kotlinx.coroutines.B r9 = (kotlinx.coroutines.B) r9
            java.lang.Object r2 = r0.L$0
            androidx.compose.foundation.gestures.b r2 = (androidx.compose.foundation.gestures.AbstractC0421b) r2
            kotlin.f.b(r10)
            goto La1
        L4d:
            java.lang.Object r7 = r0.L$2
            r9 = r7
            androidx.compose.foundation.gestures.y r9 = (androidx.compose.foundation.gestures.C0443y) r9
            java.lang.Object r7 = r0.L$1
            r8 = r7
            kotlinx.coroutines.B r8 = (kotlinx.coroutines.B) r8
            java.lang.Object r7 = r0.L$0
            androidx.compose.foundation.gestures.b r7 = (androidx.compose.foundation.gestures.AbstractC0421b) r7
            kotlin.f.b(r10)
            goto L80
        L5f:
            kotlin.f.b(r10)
            androidx.compose.foundation.interaction.b r10 = r7.f8492C
            if (r10 == 0) goto L80
            androidx.compose.foundation.interaction.m r2 = r7.f8495r
            if (r2 == 0) goto L80
            androidx.compose.foundation.interaction.a r6 = new androidx.compose.foundation.interaction.a
            r6.<init>(r10)
            r0.L$0 = r7
            r0.L$1 = r8
            r0.L$2 = r9
            r0.label = r5
            androidx.compose.foundation.interaction.n r2 = (androidx.compose.foundation.interaction.n) r2
            java.lang.Object r10 = r2.b(r6, r0)
            if (r10 != r1) goto L80
            goto Lc2
        L80:
            androidx.compose.foundation.interaction.b r10 = new androidx.compose.foundation.interaction.b
            r10.<init>()
            androidx.compose.foundation.interaction.m r2 = r7.f8495r
            if (r2 == 0) goto La6
            r0.L$0 = r7
            r0.L$1 = r8
            r0.L$2 = r9
            r0.L$3 = r10
            r0.label = r4
            androidx.compose.foundation.interaction.n r2 = (androidx.compose.foundation.interaction.n) r2
            java.lang.Object r2 = r2.b(r10, r0)
            if (r2 != r1) goto L9c
            goto Lc2
        L9c:
            r2 = r9
            r9 = r8
            r8 = r2
            r2 = r7
            r7 = r10
        La1:
            r10 = r9
            r9 = r8
            r8 = r10
            r10 = r7
            r7 = r2
        La6:
            r7.f8492C = r10
            dc.o r7 = r7.f8497t
            long r9 = r9.f8563b
            F.c r2 = new F.c
            r2.<init>(r9)
            r9 = 0
            r0.L$0 = r9
            r0.L$1 = r9
            r0.L$2 = r9
            r0.L$3 = r9
            r0.label = r3
            java.lang.Object r7 = r7.invoke(r8, r2, r0)
            if (r7 != r1) goto Lc3
        Lc2:
            return r1
        Lc3:
            kotlin.m r7 = kotlin.m.f33901a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.AbstractC0421b.P0(androidx.compose.foundation.gestures.b, kotlinx.coroutines.B, androidx.compose.foundation.gestures.y, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0066, code lost:
    
        if (((androidx.compose.foundation.interaction.n) r2).b(r6, r0) == r1) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0080, code lost:
    
        if (r7.invoke(r8, r2, r0) == r1) goto L26;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object Q0(androidx.compose.foundation.gestures.AbstractC0421b r7, kotlinx.coroutines.B r8, androidx.compose.foundation.gestures.C0444z r9, kotlin.coroutines.jvm.internal.ContinuationImpl r10) {
        /*
            r7.getClass()
            boolean r0 = r10 instanceof androidx.compose.foundation.gestures.AbstractDraggableNode$processDragStop$1
            if (r0 == 0) goto L16
            r0 = r10
            androidx.compose.foundation.gestures.AbstractDraggableNode$processDragStop$1 r0 = (androidx.compose.foundation.gestures.AbstractDraggableNode$processDragStop$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.label = r1
            goto L1b
        L16:
            androidx.compose.foundation.gestures.AbstractDraggableNode$processDragStop$1 r0 = new androidx.compose.foundation.gestures.AbstractDraggableNode$processDragStop$1
            r0.<init>(r7, r10)
        L1b:
            java.lang.Object r10 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L48
            if (r2 == r4) goto L36
            if (r2 != r3) goto L2e
            kotlin.f.b(r10)
            goto L83
        L2e:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L36:
            java.lang.Object r7 = r0.L$2
            r9 = r7
            androidx.compose.foundation.gestures.z r9 = (androidx.compose.foundation.gestures.C0444z) r9
            java.lang.Object r7 = r0.L$1
            r8 = r7
            kotlinx.coroutines.B r8 = (kotlinx.coroutines.B) r8
            java.lang.Object r7 = r0.L$0
            androidx.compose.foundation.gestures.b r7 = (androidx.compose.foundation.gestures.AbstractC0421b) r7
            kotlin.f.b(r10)
            goto L69
        L48:
            kotlin.f.b(r10)
            androidx.compose.foundation.interaction.b r10 = r7.f8492C
            if (r10 == 0) goto L6b
            androidx.compose.foundation.interaction.m r2 = r7.f8495r
            if (r2 == 0) goto L69
            androidx.compose.foundation.interaction.c r6 = new androidx.compose.foundation.interaction.c
            r6.<init>(r10)
            r0.L$0 = r7
            r0.L$1 = r8
            r0.L$2 = r9
            r0.label = r4
            androidx.compose.foundation.interaction.n r2 = (androidx.compose.foundation.interaction.n) r2
            java.lang.Object r10 = r2.b(r6, r0)
            if (r10 != r1) goto L69
            goto L82
        L69:
            r7.f8492C = r5
        L6b:
            dc.o r7 = r7.f8498u
            long r9 = r9.f8564b
            T.o r2 = new T.o
            r2.<init>(r9)
            r0.L$0 = r5
            r0.L$1 = r5
            r0.L$2 = r5
            r0.label = r3
            java.lang.Object r7 = r7.invoke(r8, r2, r0)
            if (r7 != r1) goto L83
        L82:
            return r1
        L83:
            kotlin.m r7 = kotlin.m.f33901a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.AbstractC0421b.Q0(androidx.compose.foundation.gestures.b, kotlinx.coroutines.B, androidx.compose.foundation.gestures.z, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    @Override // androidx.compose.ui.o
    public final void G0() {
        this.f8501z = false;
        R0();
    }

    public final void R0() {
        androidx.compose.foundation.interaction.b bVar = this.f8492C;
        if (bVar != null) {
            androidx.compose.foundation.interaction.m mVar = this.f8495r;
            if (mVar != null) {
                ((androidx.compose.foundation.interaction.n) mVar).c(new androidx.compose.foundation.interaction.a(bVar));
            }
            this.f8492C = null;
        }
    }

    @Override // androidx.compose.ui.node.j0
    public final void Z() {
        this.f8490A.Z();
    }

    @Override // androidx.compose.ui.node.j0
    public final void x(androidx.compose.ui.input.pointer.h hVar, PointerEventPass pointerEventPass, long j) {
        this.f8490A.x(hVar, pointerEventPass, j);
    }
}

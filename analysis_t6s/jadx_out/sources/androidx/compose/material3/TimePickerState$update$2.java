package androidx.compose.material3;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\u008a@¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/m;", "<anonymous>", "()V"}, k = 3, mv = {1, 8, 0})
@Wb.c(c = "androidx.compose.material3.TimePickerState$update$2", f = "TimePicker.kt", l = {689, 691}, m = "invokeSuspend")
final class TimePickerState$update$2 extends SuspendLambda implements Function1 {
    final /* synthetic */ boolean $fromTap;
    final /* synthetic */ float $value;
    int label;
    final /* synthetic */ D3 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TimePickerState$update$2(D3 d10, float f10, boolean z10, Continuation<? super TimePickerState$update$2> continuation) {
        super(1, continuation);
        this.this$0 = d10;
        this.$value = f10;
        this.$fromTap = z10;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Continuation<?> continuation) {
        return new TimePickerState$update$2(this.this$0, this.$value, this.$fromTap, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x009d, code lost:
    
        if (r1.e(r2, r8) == r0) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x00be, code lost:
    
        if (r9.e(r3, r8) == r0) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x00c0, code lost:
    
        return r0;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r8.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L1a
            if (r1 == r3) goto L15
            if (r1 != r2) goto Ld
            goto L15
        Ld:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r0)
            throw r9
        L15:
            kotlin.f.b(r9)
            goto Lc1
        L1a:
            kotlin.f.b(r9)
            androidx.compose.material3.D3 r9 = r8.this$0
            int r9 = r9.e()
            if (r9 != 0) goto L4a
            androidx.compose.material3.D3 r9 = r8.this$0
            float r1 = r8.$value
            r9.getClass()
            r4 = 1048971922(0x3e860a92, float:0.2617994)
            double r4 = (double) r4
            r6 = 4609753056924675352(0x3ff921fb54442d18, double:1.5707963267948966)
            double r4 = r4 + r6
            double r6 = (double) r1
            double r6 = r6 + r4
            r1 = 1057360530(0x3f060a92, float:0.5235988)
            double r4 = (double) r1
            double r6 = r6 / r4
            int r4 = (int) r6
            int r4 = r4 % 12
            int r4 = r4 % 12
            float r4 = (float) r4
            float r4 = r4 * r1
            androidx.compose.runtime.e0 r9 = r9.f9846g
            r9.l(r4)
            goto L84
        L4a:
            boolean r9 = r8.$fromTap
            r1 = 1037465424(0x3dd67750, float:0.10471976)
            if (r9 == 0) goto L72
            androidx.compose.material3.D3 r9 = r8.this$0
            float r4 = r8.$value
            r9.getClass()
            int r4 = androidx.compose.material3.D3.j(r4)
            androidx.compose.material3.D3 r5 = r8.this$0
            float r6 = r8.$value
            r5.getClass()
            int r5 = androidx.compose.material3.D3.j(r6)
            int r5 = r5 % 5
            int r4 = r4 - r5
            float r4 = (float) r4
            float r4 = r4 * r1
            androidx.compose.runtime.e0 r9 = r9.f9847h
            r9.l(r4)
            goto L84
        L72:
            androidx.compose.material3.D3 r9 = r8.this$0
            float r4 = r8.$value
            r9.getClass()
            int r4 = androidx.compose.material3.D3.j(r4)
            float r4 = (float) r4
            float r4 = r4 * r1
            androidx.compose.runtime.e0 r9 = r9.f9847h
            r9.l(r4)
        L84:
            boolean r9 = r8.$fromTap
            if (r9 == 0) goto La0
            androidx.compose.material3.D3 r9 = r8.this$0
            androidx.compose.animation.core.a r1 = r9.k
            androidx.compose.runtime.e0 r9 = r9.f9847h
            float r9 = r9.k()
            java.lang.Float r2 = new java.lang.Float
            r2.<init>(r9)
            r8.label = r3
            java.lang.Object r9 = r1.e(r2, r8)
            if (r9 != r0) goto Lc1
            goto Lc0
        La0:
            androidx.compose.material3.D3 r9 = r8.this$0
            androidx.compose.animation.core.a r9 = r9.k
            float r1 = r8.$value
            r3 = 1070141403(0x3fc90fdb, float:1.5707964)
            float r1 = r1 + r3
            r3 = 0
            int r3 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r3 >= 0) goto Lb3
            r3 = 1086918619(0x40c90fdb, float:6.2831855)
            float r1 = r1 + r3
        Lb3:
            java.lang.Float r3 = new java.lang.Float
            r3.<init>(r1)
            r8.label = r2
            java.lang.Object r9 = r9.e(r3, r8)
            if (r9 != r0) goto Lc1
        Lc0:
            return r0
        Lc1:
            kotlin.m r9 = kotlin.m.f33901a
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.TimePickerState$update$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super kotlin.m> continuation) {
        return ((TimePickerState$update$2) create(continuation)).invokeSuspend(kotlin.m.f33901a);
    }
}

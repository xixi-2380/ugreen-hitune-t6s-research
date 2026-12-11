package androidx.compose.runtime;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.InterfaceC2084j;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"T", "Lkotlinx/coroutines/flow/j;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/flow/j;)V"}, k = 3, mv = {1, 8, 0})
@Wb.c(c = "androidx.compose.runtime.SnapshotStateKt__SnapshotFlowKt$snapshotFlow$1", f = "SnapshotFlow.kt", l = {146, 150, 172}, m = "invokeSuspend")
final class SnapshotStateKt__SnapshotFlowKt$snapshotFlow$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ p051dc.a $block;
    int I$0;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SnapshotStateKt__SnapshotFlowKt$snapshotFlow$1(p051dc.a aVar, Continuation<? super SnapshotStateKt__SnapshotFlowKt$snapshotFlow$1> continuation) {
        super(2, continuation);
        this.$block = aVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        SnapshotStateKt__SnapshotFlowKt$snapshotFlow$1 snapshotStateKt__SnapshotFlowKt$snapshotFlow$1 = new SnapshotStateKt__SnapshotFlowKt$snapshotFlow$1(this.$block, continuation);
        snapshotStateKt__SnapshotFlowKt$snapshotFlow$1.L$0 = obj;
        return snapshotStateKt__SnapshotFlowKt$snapshotFlow$1;
    }

    /* JADX WARN: Code duplicated, block: B:113:0x0143 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:114:0x0161 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:116:0x014d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:118:0x0146 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:48:0x012b A[Catch: all -> 0x0059, TryCatch #4 {all -> 0x0059, blocks: (B:39:0x00fb, B:41:0x00ff, B:44:0x0108, B:46:0x011d, B:48:0x012b, B:50:0x0135, B:54:0x0146, B:60:0x015b, B:63:0x0164, B:66:0x0173, B:70:0x018b, B:72:0x0194, B:84:0x01bf, B:85:0x01c2, B:15:0x0051, B:67:0x0180, B:69:0x0188, B:82:0x01bb, B:83:0x01be, B:68:0x0184), top: B:107:0x0051, inners: #3 }] */
    /* JADX WARN: Code duplicated, block: B:50:0x0135 A[Catch: all -> 0x0059, TryCatch #4 {all -> 0x0059, blocks: (B:39:0x00fb, B:41:0x00ff, B:44:0x0108, B:46:0x011d, B:48:0x012b, B:50:0x0135, B:54:0x0146, B:60:0x015b, B:63:0x0164, B:66:0x0173, B:70:0x018b, B:72:0x0194, B:84:0x01bf, B:85:0x01c2, B:15:0x0051, B:67:0x0180, B:69:0x0188, B:82:0x01bb, B:83:0x01be, B:68:0x0184), top: B:107:0x0051, inners: #3 }] */
    /* JADX WARN: Code duplicated, block: B:53:0x0144  */
    /* JADX WARN: Type inference failed for: r12v0, types: [java.lang.Object, java.util.Collection] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:75:0x01aa -> B:76:0x01b0). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:86:0x01c3 -> B:77:0x01b1). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:53:0x0144
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r22) {
        /*
            Method dump skipped, instruction units count: 483
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.SnapshotStateKt__SnapshotFlowKt$snapshotFlow$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC2084j interfaceC2084j, Continuation<? super kotlin.m> continuation) {
        return ((SnapshotStateKt__SnapshotFlowKt$snapshotFlow$1) create(interfaceC2084j, continuation)).invokeSuspend(kotlin.m.f33901a);
    }
}

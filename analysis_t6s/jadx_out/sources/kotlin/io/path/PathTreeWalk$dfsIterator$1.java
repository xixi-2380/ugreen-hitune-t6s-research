package kotlin.io.path;

import com.aliyun.alink.linksdk.alcs.coap.AlcsCoAPConstant;
import com.jieli.jl_rcsp.constant.Command;
import com.reactnativecommunity.webview.i;
import kotlin.Metadata;
import kotlin.collections.o;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.h;
import kotlin.m;
import kotlin.sequences.l;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlin/sequences/l;", "Ljava/nio/file/Path;", "Lkotlin/m;", "<anonymous>", "(Lkotlin/sequences/l;)V"}, k = 3, mv = {2, 1, 0})
@Wb.c(c = "kotlin.io.path.PathTreeWalk$dfsIterator$1", f = "PathTreeWalk.kt", l = {AlcsCoAPConstant.MessageFormat.RESPONSE_CODE_UPPER_BOUND, 197, Command.CMD_RECEIVE_SPEECH_CANCEL, Command.CMD_SET_DEVICE_STORAGE}, m = "invokeSuspend")
final class PathTreeWalk$dfsIterator$1 extends RestrictedSuspendLambda implements Function2 {
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    int label;
    final /* synthetic */ e this$0;

    public PathTreeWalk$dfsIterator$1(e eVar, Continuation<? super PathTreeWalk$dfsIterator$1> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<m> create(Object obj, Continuation<?> continuation) {
        PathTreeWalk$dfsIterator$1 pathTreeWalk$dfsIterator$1 = new PathTreeWalk$dfsIterator$1(null, continuation);
        pathTreeWalk$dfsIterator$1.L$0 = obj;
        return pathTreeWalk$dfsIterator$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.label;
        if (i3 == 0) {
            kotlin.f.b(obj);
            new o();
            throw null;
        }
        if (i3 == 1) {
            i.f(this.L$5);
            if (this.L$4 != null) {
                throw new ClassCastException();
            }
            kotlin.f.b(obj);
            throw null;
        }
        if (i3 != 2) {
            if (i3 == 3) {
                i.f(this.L$5);
                if (this.L$4 != null) {
                    throw new ClassCastException();
                }
                kotlin.f.b(obj);
                throw null;
            }
            if (i3 != 4) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
        o oVar = (o) this.L$1;
        kotlin.f.b(obj);
        if (oVar.isEmpty()) {
            return m.f33901a;
        }
        ((c) oVar.last()).getClass();
        h.d(null);
        throw null;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(l lVar, Continuation<? super m> continuation) {
        return ((PathTreeWalk$dfsIterator$1) create(lVar, continuation)).invokeSuspend(m.f33901a);
    }
}

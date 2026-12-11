package androidx.compose.foundation.gestures;

import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/input/pointer/b;", "Lkotlin/m;", "<anonymous>", "(Landroidx/compose/ui/input/pointer/b;)V"}, k = 3, mv = {1, 8, 0})
@Wb.c(c = "androidx.compose.foundation.gestures.DragGestureDetectorKt$detectDragGesturesAfterLongPress$5", f = "DragGestureDetector.kt", l = {234, 235, 240}, m = "invokeSuspend")
final class DragGestureDetectorKt$detectDragGesturesAfterLongPress$5 extends RestrictedSuspendLambda implements Function2 {
    final /* synthetic */ Function2 $onDrag;
    final /* synthetic */ p051dc.a $onDragCancel;
    final /* synthetic */ p051dc.a $onDragEnd;
    final /* synthetic */ Function1 $onDragStart;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DragGestureDetectorKt$detectDragGesturesAfterLongPress$5(Function1 function1, p051dc.a aVar, p051dc.a aVar2, Function2 function2, Continuation<? super DragGestureDetectorKt$detectDragGesturesAfterLongPress$5> continuation) {
        super(2, continuation);
        this.$onDragStart = function1;
        this.$onDragEnd = aVar;
        this.$onDragCancel = aVar2;
        this.$onDrag = function2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        DragGestureDetectorKt$detectDragGesturesAfterLongPress$5 dragGestureDetectorKt$detectDragGesturesAfterLongPress$5 = new DragGestureDetectorKt$detectDragGesturesAfterLongPress$5(this.$onDragStart, this.$onDragEnd, this.$onDragCancel, this.$onDrag, continuation);
        dragGestureDetectorKt$detectDragGesturesAfterLongPress$5.L$0 = obj;
        return dragGestureDetectorKt$detectDragGesturesAfterLongPress$5;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(androidx.compose.ui.input.pointer.b bVar, Continuation<? super kotlin.m> continuation) {
        return ((DragGestureDetectorKt$detectDragGesturesAfterLongPress$5) create(bVar, continuation)).invokeSuspend(kotlin.m.f33901a);
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0059 A[Catch: CancellationException -> 0x0017, TryCatch #0 {CancellationException -> 0x0017, blocks: (B:8:0x0013, B:33:0x007a, B:35:0x0082, B:37:0x0091, B:39:0x009d, B:40:0x00a0, B:41:0x00a3, B:42:0x00a9, B:15:0x0026, B:27:0x0055, B:29:0x0059, B:18:0x002e, B:24:0x0046, B:21:0x003a), top: B:47:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:32:0x0079  */
    /* JADX WARN: Code duplicated, block: B:35:0x0082 A[Catch: CancellationException -> 0x0017, TryCatch #0 {CancellationException -> 0x0017, blocks: (B:8:0x0013, B:33:0x007a, B:35:0x0082, B:37:0x0091, B:39:0x009d, B:40:0x00a0, B:41:0x00a3, B:42:0x00a9, B:15:0x0026, B:27:0x0055, B:29:0x0059, B:18:0x002e, B:24:0x0046, B:21:0x003a), top: B:47:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:37:0x0091 A[Catch: CancellationException -> 0x0017, TryCatch #0 {CancellationException -> 0x0017, blocks: (B:8:0x0013, B:33:0x007a, B:35:0x0082, B:37:0x0091, B:39:0x009d, B:40:0x00a0, B:41:0x00a3, B:42:0x00a9, B:15:0x0026, B:27:0x0055, B:29:0x0059, B:18:0x002e, B:24:0x0046, B:21:0x003a), top: B:47:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:39:0x009d A[Catch: CancellationException -> 0x0017, TryCatch #0 {CancellationException -> 0x0017, blocks: (B:8:0x0013, B:33:0x007a, B:35:0x0082, B:37:0x0091, B:39:0x009d, B:40:0x00a0, B:41:0x00a3, B:42:0x00a9, B:15:0x0026, B:27:0x0055, B:29:0x0059, B:18:0x002e, B:24:0x0046, B:21:0x003a), top: B:47:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:42:0x00a9 A[Catch: CancellationException -> 0x0017, TRY_LEAVE, TryCatch #0 {CancellationException -> 0x0017, blocks: (B:8:0x0013, B:33:0x007a, B:35:0x0082, B:37:0x0091, B:39:0x009d, B:40:0x00a0, B:41:0x00a3, B:42:0x00a9, B:15:0x0026, B:27:0x0055, B:29:0x0059, B:18:0x002e, B:24:0x0046, B:21:0x003a), top: B:47:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:50:0x00a0 A[SYNTHETIC] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        androidx.compose.ui.input.pointer.b bVar;
        androidx.compose.ui.input.pointer.o oVar;
        androidx.compose.ui.input.pointer.b bVar2;
        List list;
        int size;
        int i3;
        androidx.compose.ui.input.pointer.o oVar2;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = this.label;
        try {
            if (i10 == 0) {
                kotlin.f.b(obj);
                bVar = (androidx.compose.ui.input.pointer.b) this.L$0;
                this.L$0 = bVar;
                this.label = 1;
                obj = c0.c(bVar, null, this, 2);
                if (obj == coroutineSingletons) {
                }
                return coroutineSingletons;
            }
            if (i10 == 1) {
                bVar = (androidx.compose.ui.input.pointer.b) this.L$0;
                kotlin.f.b(obj);
            } else {
                if (i10 == 2) {
                    bVar = (androidx.compose.ui.input.pointer.b) this.L$0;
                    kotlin.f.b(obj);
                    oVar = (androidx.compose.ui.input.pointer.o) obj;
                    if (oVar != null) {
                        this.$onDragStart.invoke(new F.c(oVar.c));
                        long j = oVar.f11411a;
                        final Function2 function2 = this.$onDrag;
                        Function1 function1 = new Function1() { // from class: androidx.compose.foundation.gestures.DragGestureDetectorKt$detectDragGesturesAfterLongPress$5.1
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                invoke((androidx.compose.ui.input.pointer.o) obj2);
                                return kotlin.m.f33901a;
                            }

                            public final void invoke(androidx.compose.ui.input.pointer.o oVar3) {
                                function2.invoke(oVar3, new F.c(androidx.compose.ui.input.pointer.m.g(oVar3, false)));
                                oVar3.a();
                            }
                        };
                        this.L$0 = bVar;
                        this.label = 3;
                        obj = B.h(bVar, j, function1, this);
                        if (obj != coroutineSingletons) {
                            bVar2 = bVar;
                        }
                        return coroutineSingletons;
                    }
                    return kotlin.m.f33901a;
                }
                if (i10 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                bVar2 = (androidx.compose.ui.input.pointer.b) this.L$0;
                kotlin.f.b(obj);
            }
            if (((Boolean) obj).booleanValue()) {
                list = ((androidx.compose.ui.input.pointer.y) bVar2).f11447f.f11377p.f11403a;
                size = list.size();
                for (i3 = 0; i3 < size; i3++) {
                    oVar2 = (androidx.compose.ui.input.pointer.o) list.get(i3);
                    if (androidx.compose.ui.input.pointer.m.b(oVar2)) {
                        oVar2.a();
                    }
                }
                this.$onDragEnd.invoke();
            } else {
                this.$onDragCancel.invoke();
            }
            return kotlin.m.f33901a;
            long j2 = ((androidx.compose.ui.input.pointer.o) obj).f11411a;
            this.L$0 = bVar;
            this.label = 2;
            obj = B.c(bVar, j2, this);
            if (obj != coroutineSingletons) {
                oVar = (androidx.compose.ui.input.pointer.o) obj;
                if (oVar != null) {
                    this.$onDragStart.invoke(new F.c(oVar.c));
                    long j3 = oVar.f11411a;
                    final Function2 function3 = this.$onDrag;
                    Function1 function4 = new Function1() { // from class: androidx.compose.foundation.gestures.DragGestureDetectorKt$detectDragGesturesAfterLongPress$5.1
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                            invoke((androidx.compose.ui.input.pointer.o) obj2);
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(androidx.compose.ui.input.pointer.o oVar3) {
                            function3.invoke(oVar3, new F.c(androidx.compose.ui.input.pointer.m.g(oVar3, false)));
                            oVar3.a();
                        }
                    };
                    this.L$0 = bVar;
                    this.label = 3;
                    obj = B.h(bVar, j3, function4, this);
                    if (obj != coroutineSingletons) {
                        bVar2 = bVar;
                        if (((Boolean) obj).booleanValue()) {
                            list = ((androidx.compose.ui.input.pointer.y) bVar2).f11447f.f11377p.f11403a;
                            size = list.size();
                            while (i3 < size) {
                                oVar2 = (androidx.compose.ui.input.pointer.o) list.get(i3);
                                if (androidx.compose.ui.input.pointer.m.b(oVar2)) {
                                    oVar2.a();
                                }
                            }
                            this.$onDragEnd.invoke();
                        } else {
                            this.$onDragCancel.invoke();
                        }
                    }
                }
                return kotlin.m.f33901a;
            }
            return coroutineSingletons;
        } catch (CancellationException e10) {
            this.$onDragCancel.invoke();
            throw e10;
        }
    }
}

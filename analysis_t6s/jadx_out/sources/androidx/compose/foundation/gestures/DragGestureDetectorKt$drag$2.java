package androidx.compose.foundation.gestures;

import androidx.compose.ui.input.pointer.PointerEventPass;
import com.alibaba.fastjson.asm.Opcodes;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$LongRef;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = Opcodes.ARETURN)
@Wb.c(c = "androidx.compose.foundation.gestures.DragGestureDetectorKt", f = "DragGestureDetector.kt", l = {878}, m = "drag-VnAYq1g")
final class DragGestureDetectorKt$drag$2 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    int label;
    /* synthetic */ Object result;

    public DragGestureDetectorKt$drag$2(Continuation<? super DragGestureDetectorKt$drag$2> continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        androidx.compose.ui.input.pointer.b bVar;
        androidx.compose.ui.input.pointer.o oVar;
        Object obj2;
        Object obj3;
        Object objA = obj;
        this.result = objA;
        int i3 = this.label | Integer.MIN_VALUE;
        this.label = i3;
        A a2 = B.f8429a;
        int i10 = i3 - Integer.MIN_VALUE;
        this.label = i10;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (i10 == 0) {
            kotlin.f.b(objA);
            throw null;
        }
        if (i10 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        Ref$LongRef ref$LongRef = (Ref$LongRef) this.L$5;
        androidx.compose.ui.input.pointer.b bVar2 = (androidx.compose.ui.input.pointer.b) this.L$4;
        Function1 function1 = (Function1) this.L$3;
        Function1 function2 = (Function1) this.L$2;
        Function1 function3 = (Function1) this.L$1;
        androidx.compose.ui.input.pointer.b bVar3 = (androidx.compose.ui.input.pointer.b) this.L$0;
        kotlin.f.b(objA);
        do {
            androidx.compose.ui.input.pointer.h hVar = (androidx.compose.ui.input.pointer.h) objA;
            List list = hVar.f11403a;
            int size = list.size();
            int i11 = 0;
            while (true) {
                if (i11 >= size) {
                    bVar = bVar2;
                    oVar = null;
                    obj2 = null;
                    break;
                }
                obj2 = list.get(i11);
                oVar = null;
                int i12 = i11;
                bVar = bVar2;
                if (androidx.compose.ui.input.pointer.n.a(((androidx.compose.ui.input.pointer.o) obj2).f11411a, ref$LongRef.element)) {
                    break;
                }
                i11 = i12 + 1;
                bVar2 = bVar;
            }
            androidx.compose.ui.input.pointer.o oVar2 = (androidx.compose.ui.input.pointer.o) obj2;
            if (oVar2 == null) {
                oVar2 = oVar;
            } else {
                if (androidx.compose.ui.input.pointer.m.c(oVar2)) {
                    List list2 = hVar.f11403a;
                    int size2 = list2.size();
                    int i13 = 0;
                    while (true) {
                        if (i13 >= size2) {
                            obj3 = oVar;
                            break;
                        }
                        obj3 = list2.get(i13);
                        if (((androidx.compose.ui.input.pointer.o) obj3).f11413d) {
                            break;
                        }
                        i13++;
                    }
                    androidx.compose.ui.input.pointer.o oVar3 = (androidx.compose.ui.input.pointer.o) obj3;
                    if (oVar3 != null) {
                        ref$LongRef.element = oVar3.f11411a;
                        bVar2 = bVar;
                    }
                } else if (!((Boolean) function2.invoke(oVar2)).booleanValue()) {
                    bVar2 = bVar;
                }
                this.L$0 = bVar3;
                this.L$1 = function3;
                this.L$2 = function2;
                this.L$3 = function1;
                this.L$4 = bVar2;
                this.L$5 = ref$LongRef;
                this.label = 1;
                objA = ((androidx.compose.ui.input.pointer.y) bVar2).a(PointerEventPass.Main, this);
            }
            if (oVar2 == null || ((Boolean) function1.invoke(oVar2)).booleanValue()) {
                return oVar;
            }
            if (androidx.compose.ui.input.pointer.m.c(oVar2)) {
                return oVar2;
            }
            function3.invoke(oVar2);
            long j = oVar2.f11411a;
            Ref$LongRef ref$LongRef2 = new Ref$LongRef();
            ref$LongRef2.element = j;
            ref$LongRef = ref$LongRef2;
            bVar2 = bVar3;
            this.L$0 = bVar3;
            this.L$1 = function3;
            this.L$2 = function2;
            this.L$3 = function1;
            this.L$4 = bVar2;
            this.L$5 = ref$LongRef;
            this.label = 1;
            objA = ((androidx.compose.ui.input.pointer.y) bVar2).a(PointerEventPass.Main, this);
        } while (objA != coroutineSingletons);
        return coroutineSingletons;
    }
}

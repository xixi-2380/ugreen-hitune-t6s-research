package androidx.compose.foundation.gestures;

import androidx.compose.ui.input.pointer.PointerEventPass;
import com.yalantis.ucrop.view.CropImageView;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Ref$LongRef;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@Wb.c(c = "androidx.compose.foundation.gestures.DragGestureDetectorKt", f = "DragGestureDetector.kt", l = {878}, m = "awaitHorizontalDragOrCancellation-rnUCldI")
final class DragGestureDetectorKt$awaitHorizontalDragOrCancellation$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;

    public DragGestureDetectorKt$awaitHorizontalDragOrCancellation$1(Continuation<? super DragGestureDetectorKt$awaitHorizontalDragOrCancellation$1> continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object obj2;
        Object obj3;
        this.result = obj;
        int i3 = this.label | Integer.MIN_VALUE;
        this.label = i3;
        A a2 = B.f8429a;
        int i10 = i3 - Integer.MIN_VALUE;
        this.label = i10;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (i10 == 0) {
            kotlin.f.b(obj);
            throw null;
        }
        if (i10 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        Ref$LongRef ref$LongRef = (Ref$LongRef) this.L$1;
        androidx.compose.ui.input.pointer.b bVar = (androidx.compose.ui.input.pointer.b) this.L$0;
        kotlin.f.b(obj);
        do {
            androidx.compose.ui.input.pointer.h hVar = (androidx.compose.ui.input.pointer.h) obj;
            List list = hVar.f11403a;
            int size = list.size();
            int i11 = 0;
            int i12 = 0;
            while (true) {
                if (i12 >= size) {
                    obj2 = null;
                    break;
                }
                obj2 = list.get(i12);
                if (androidx.compose.ui.input.pointer.n.a(((androidx.compose.ui.input.pointer.o) obj2).f11411a, ref$LongRef.element)) {
                    break;
                }
                i12++;
            }
            androidx.compose.ui.input.pointer.o oVar = (androidx.compose.ui.input.pointer.o) obj2;
            if (oVar == null) {
                oVar = null;
            } else if (androidx.compose.ui.input.pointer.m.c(oVar)) {
                List list2 = hVar.f11403a;
                int size2 = list2.size();
                while (true) {
                    if (i11 >= size2) {
                        obj3 = null;
                        break;
                    }
                    obj3 = list2.get(i11);
                    if (((androidx.compose.ui.input.pointer.o) obj3).f11413d) {
                        break;
                    }
                    i11++;
                }
                androidx.compose.ui.input.pointer.o oVar2 = (androidx.compose.ui.input.pointer.o) obj3;
                if (oVar2 != null) {
                    ref$LongRef.element = oVar2.f11411a;
                    this.L$0 = bVar;
                    this.L$1 = ref$LongRef;
                    this.label = 1;
                    obj = ((androidx.compose.ui.input.pointer.y) bVar).a(PointerEventPass.Main, this);
                }
            } else {
                if (F.c.d(androidx.compose.ui.input.pointer.m.g(oVar, true)) != CropImageView.DEFAULT_ASPECT_RATIO) {
                }
                this.L$0 = bVar;
                this.L$1 = ref$LongRef;
                this.label = 1;
                obj = ((androidx.compose.ui.input.pointer.y) bVar).a(PointerEventPass.Main, this);
            }
            if (oVar == null || oVar.b()) {
                return null;
            }
            return oVar;
        } while (obj != coroutineSingletons);
        return coroutineSingletons;
    }
}

package androidx.compose.foundation.text2.input.internal.selection;

import androidx.compose.foundation.text.Handle;
import androidx.compose.foundation.text.selection.C0522o;
import androidx.compose.foundation.text.selection.C0523p;
import androidx.compose.foundation.text2.input.internal.C;
import androidx.compose.ui.input.pointer.o;
import androidx.compose.ui.input.pointer.s;
import androidx.compose.ui.text.A;
import androidx.compose.ui.text.x;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.jvm.internal.Ref$LongRef;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.m;
import kotlinx.coroutines.B;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.D;
import kotlinx.coroutines.InterfaceC2117g0;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlinx/coroutines/g0;", "<anonymous>", "(Lkotlinx/coroutines/B;)Lkotlinx/coroutines/g0;"}, k = 3, mv = {1, 8, 0})
@Wb.c(c = "androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState$textFieldGestures$2", f = "TextFieldSelectionState.kt", l = {}, m = "invokeSuspend")
final class TextFieldSelectionState$textFieldGestures$2 extends SuspendLambda implements Function2 {
    final /* synthetic */ p051dc.a $requestFocus;
    final /* synthetic */ p051dc.a $showKeyboard;
    final /* synthetic */ s $this_textFieldGestures;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ l this$0;

    /* JADX INFO: renamed from: androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState$textFieldGestures$2$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {1, 8, 0})
    @Wb.c(c = "androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState$textFieldGestures$2$1", f = "TextFieldSelectionState.kt", l = {344}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ s $this_textFieldGestures;
        int label;
        final /* synthetic */ l this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(l lVar, s sVar, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = lVar;
            this.$this_textFieldGestures = sVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<m> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$this_textFieldGestures, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i3 = this.label;
            if (i3 == 0) {
                kotlin.f.b(obj);
                l lVar = this.this$0;
                s sVar = this.$this_textFieldGestures;
                this.label = 1;
                if (l.c(lVar, sVar, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.f.b(obj);
            }
            return m.f33901a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(B b10, Continuation<? super m> continuation) {
            return ((AnonymousClass1) create(b10, continuation)).invokeSuspend(m.f33901a);
        }
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState$textFieldGestures$2$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {1, 8, 0})
    @Wb.c(c = "androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState$textFieldGestures$2$2", f = "TextFieldSelectionState.kt", l = {347}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ p051dc.a $requestFocus;
        final /* synthetic */ p051dc.a $showKeyboard;
        final /* synthetic */ s $this_textFieldGestures;
        int label;
        final /* synthetic */ l this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(l lVar, s sVar, p051dc.a aVar, p051dc.a aVar2, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.this$0 = lVar;
            this.$this_textFieldGestures = sVar;
            this.$requestFocus = aVar;
            this.$showKeyboard = aVar2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<m> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.this$0, this.$this_textFieldGestures, this.$requestFocus, this.$showKeyboard, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i3 = this.label;
            m mVar = m.f33901a;
            if (i3 != 0) {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.f.b(obj);
                return mVar;
            }
            kotlin.f.b(obj);
            l lVar = this.this$0;
            s sVar = this.$this_textFieldGestures;
            p051dc.a aVar = this.$requestFocus;
            p051dc.a aVar2 = this.$showKeyboard;
            this.label = 1;
            lVar.getClass();
            Object objL = D.l(new TapAndDoubleTapGestureKt$detectTapAndDoubleTap$2(sVar, new i(aVar, lVar, aVar2), new j(lVar), null), this);
            if (objL != coroutineSingletons) {
                objL = mVar;
            }
            if (objL != coroutineSingletons) {
                objL = mVar;
            }
            return objL == coroutineSingletons ? coroutineSingletons : mVar;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(B b10, Continuation<? super m> continuation) {
            return ((AnonymousClass2) create(b10, continuation)).invokeSuspend(m.f33901a);
        }
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState$textFieldGestures$2$3, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {1, 8, 0})
    @Wb.c(c = "androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState$textFieldGestures$2$3", f = "TextFieldSelectionState.kt", l = {350}, m = "invokeSuspend")
    public static final class AnonymousClass3 extends SuspendLambda implements Function2 {
        final /* synthetic */ p051dc.a $requestFocus;
        final /* synthetic */ s $this_textFieldGestures;
        int label;
        final /* synthetic */ l this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(l lVar, s sVar, p051dc.a aVar, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.this$0 = lVar;
            this.$this_textFieldGestures = sVar;
            this.$requestFocus = aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<m> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass3(this.this$0, this.$this_textFieldGestures, this.$requestFocus, continuation);
        }

        /* JADX WARN: Type inference failed for: r1v2, types: [T, androidx.compose.foundation.text.Handle] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i3 = this.label;
            m mVar = m.f33901a;
            if (i3 != 0) {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.f.b(obj);
                return mVar;
            }
            kotlin.f.b(obj);
            final l lVar = this.this$0;
            s sVar = this.$this_textFieldGestures;
            final p051dc.a aVar = this.$requestFocus;
            this.label = 1;
            lVar.getClass();
            final Ref$IntRef ref$IntRef = new Ref$IntRef();
            ref$IntRef.element = -1;
            final Ref$LongRef ref$LongRef = new Ref$LongRef();
            ref$LongRef.element = F.c.f1551d;
            final Ref$LongRef ref$LongRef2 = new Ref$LongRef();
            ref$LongRef2.element = F.c.f1550b;
            final Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
            ref$ObjectRef.element = Handle.SelectionEnd;
            Object objG = androidx.compose.foundation.gestures.B.g(sVar, new Function1() { // from class: androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState$detectTextFieldLongPressAndAfterDrag$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* synthetic */ Object invoke(Object obj2) {
                    m183invokek4lQ0M(((F.c) obj2).f1553a);
                    return m.f33901a;
                }

                /* JADX INFO: renamed from: invoke-k-4lQ0M, reason: not valid java name */
                public final void m183invokek4lQ0M(final long j) {
                    new p051dc.a() { // from class: androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState$detectTextFieldLongPressAndAfterDrag$2.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // p051dc.a
                        public final String invoke() {
                            return "onDragStart after longPress " + ((Object) F.c.i(j));
                        }
                    };
                    aVar.invoke();
                    l.e(lVar, ref$ObjectRef.element, j);
                    ref$LongRef.element = j;
                    ref$LongRef2.element = F.c.f1550b;
                    l lVar2 = lVar;
                    lVar2.f9675q = -1;
                    if (lVar2.f9663b.e(j)) {
                        if (((androidx.compose.foundation.text2.input.j) lVar.f9662a.c()).f9708a.length() == 0) {
                            return;
                        }
                        int iC = lVar.f9663b.c(j, true);
                        l lVar3 = lVar;
                        long jY = lVar3.y(new androidx.compose.foundation.text2.input.j(lVar3.f9662a.c(), A.f12167b, null), iC, iC, false, C0523p.f9469h);
                        lVar.f9662a.g(jY);
                        lVar.w(TextToolbarState.Selection);
                        ref$IntRef.element = (int) (jY >> 32);
                        return;
                    }
                    int iC2 = lVar.f9663b.c(j, true);
                    H.a aVar2 = lVar.f9667g;
                    if (aVar2 != null) {
                        ((H.b) aVar2).a();
                    }
                    C c = lVar.f9662a;
                    c.getClass();
                    c.g(x.b(iC2, iC2));
                    lVar.v(true);
                    lVar.w(TextToolbarState.Cursor);
                }
            }, new p051dc.a() { // from class: androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState$detectTextFieldLongPressAndAfterDrag$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // p051dc.a
                public /* bridge */ /* synthetic */ Object invoke() {
                    m184invoke();
                    return m.f33901a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m184invoke() {
                    Ref$LongRef ref$LongRef3 = ref$LongRef;
                    l lVar2 = lVar;
                    Ref$IntRef ref$IntRef2 = ref$IntRef;
                    Ref$LongRef ref$LongRef4 = ref$LongRef2;
                    if (p000a.a.Y(ref$LongRef3.element)) {
                        lVar2.f();
                        ref$IntRef2.element = -1;
                        ref$LongRef3.element = F.c.f1551d;
                        ref$LongRef4.element = F.c.f1550b;
                        lVar2.f9675q = -1;
                    }
                }
            }, new p051dc.a() { // from class: androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState$detectTextFieldLongPressAndAfterDrag$4
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // p051dc.a
                public /* bridge */ /* synthetic */ Object invoke() {
                    m185invoke();
                    return m.f33901a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m185invoke() {
                    Ref$LongRef ref$LongRef3 = ref$LongRef;
                    l lVar2 = lVar;
                    Ref$IntRef ref$IntRef2 = ref$IntRef;
                    Ref$LongRef ref$LongRef4 = ref$LongRef2;
                    if (p000a.a.Y(ref$LongRef3.element)) {
                        lVar2.f();
                        ref$IntRef2.element = -1;
                        ref$LongRef3.element = F.c.f1551d;
                        ref$LongRef4.element = F.c.f1550b;
                        lVar2.f9675q = -1;
                    }
                }
            }, new Function2() { // from class: androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState$detectTextFieldLongPressAndAfterDrag$5
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* synthetic */ Object invoke(Object obj2, Object obj3) {
                    m186invokeUv8p0NA((o) obj2, ((F.c) obj3).f1553a);
                    return m.f33901a;
                }

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX INFO: renamed from: invoke-Uv8p0NA, reason: not valid java name */
                public final void m186invokeUv8p0NA(o oVar, long j) {
                    int i10;
                    int i11;
                    T t3;
                    C0522o c0522o = C0523p.f9467f;
                    if (((androidx.compose.foundation.text2.input.j) lVar.f9662a.c()).f9708a.length() == 0) {
                        return;
                    }
                    Ref$LongRef ref$LongRef3 = ref$LongRef2;
                    ref$LongRef3.element = F.c.g(ref$LongRef3.element, j);
                    final long jG = F.c.g(ref$LongRef.element, ref$LongRef2.element);
                    new p051dc.a() { // from class: androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState$detectTextFieldLongPressAndAfterDrag$5.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // p051dc.a
                        public final String invoke() {
                            return "onDrag after longPress " + ((Object) F.c.i(jG));
                        }
                    };
                    if (ref$IntRef.element >= 0 || lVar.f9663b.e(jG)) {
                        int i12 = ref$IntRef.element;
                        Integer numValueOf = Integer.valueOf(i12);
                        if (i12 < 0) {
                            numValueOf = null;
                        }
                        int iIntValue = numValueOf != null ? numValueOf.intValue() : lVar.f9663b.c(ref$LongRef.element, false);
                        int iC = lVar.f9663b.c(jG, false);
                        if (ref$IntRef.element < 0 && iIntValue == iC) {
                            return;
                        }
                        i10 = iC;
                        i11 = iIntValue;
                    } else {
                        int iC2 = lVar.f9663b.c(ref$LongRef.element, true);
                        int iC3 = lVar.f9663b.c(jG, true);
                        if (iC2 == iC3) {
                            c0522o = C0523p.f9465d;
                        }
                        i11 = iC2;
                        i10 = iC3;
                    }
                    C0522o c0522o2 = c0522o;
                    long j2 = ((androidx.compose.foundation.text2.input.j) lVar.f9662a.c()).f9709b;
                    l lVar2 = lVar;
                    long jY = lVar2.y(lVar2.f9662a.c(), i11, i10, false, c0522o2);
                    if (A.g(jY)) {
                        jY = x.b((int) (jY & 4294967295L), (int) (jY >> 32));
                    }
                    if (ref$IntRef.element == -1 && !A.c(jY)) {
                        ref$IntRef.element = (int) (jY >> 32);
                    }
                    if (!A.b(jY, j2)) {
                        Ref$ObjectRef<Handle> ref$ObjectRef2 = ref$ObjectRef;
                        int i13 = (int) (jY >> 32);
                        int i14 = (int) (j2 >> 32);
                        if (i13 == i14 || ((int) (jY & 4294967295L)) != ((int) (j2 & 4294967295L))) {
                            t3 = ((i13 != i14 || ((int) (jY & 4294967295L)) == ((int) (j2 & 4294967295L))) && ((float) (i13 + ((int) (jY & 4294967295L)))) / 2.0f <= ((float) (i14 + ((int) (4294967295L & j2)))) / 2.0f) ? Handle.SelectionStart : Handle.SelectionEnd;
                        } else {
                            t3 = Handle.SelectionStart;
                        }
                        ref$ObjectRef2.element = t3;
                    }
                    if (A.c(j2) || !A.c(jY)) {
                        lVar.f9662a.g(jY);
                    }
                    l.e(lVar, ref$ObjectRef.element, jG);
                }
            }, this);
            if (objG != coroutineSingletons) {
                objG = mVar;
            }
            return objG == coroutineSingletons ? coroutineSingletons : mVar;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(B b10, Continuation<? super m> continuation) {
            return ((AnonymousClass3) create(b10, continuation)).invokeSuspend(m.f33901a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TextFieldSelectionState$textFieldGestures$2(l lVar, s sVar, p051dc.a aVar, p051dc.a aVar2, Continuation<? super TextFieldSelectionState$textFieldGestures$2> continuation) {
        super(2, continuation);
        this.this$0 = lVar;
        this.$this_textFieldGestures = sVar;
        this.$requestFocus = aVar;
        this.$showKeyboard = aVar2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<m> create(Object obj, Continuation<?> continuation) {
        TextFieldSelectionState$textFieldGestures$2 textFieldSelectionState$textFieldGestures$2 = new TextFieldSelectionState$textFieldGestures$2(this.this$0, this.$this_textFieldGestures, this.$requestFocus, this.$showKeyboard, continuation);
        textFieldSelectionState$textFieldGestures$2.L$0 = obj;
        return textFieldSelectionState$textFieldGestures$2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        kotlin.f.b(obj);
        B b10 = (B) this.L$0;
        CoroutineStart coroutineStart = CoroutineStart.UNDISPATCHED;
        D.A(b10, null, coroutineStart, new AnonymousClass1(this.this$0, this.$this_textFieldGestures, null), 1);
        D.A(b10, null, coroutineStart, new AnonymousClass2(this.this$0, this.$this_textFieldGestures, this.$requestFocus, this.$showKeyboard, null), 1);
        return D.A(b10, null, coroutineStart, new AnonymousClass3(this.this$0, this.$this_textFieldGestures, this.$requestFocus, null), 1);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(B b10, Continuation<? super InterfaceC2117g0> continuation) {
        return ((TextFieldSelectionState$textFieldGestures$2) create(b10, continuation)).invokeSuspend(m.f33901a);
    }
}

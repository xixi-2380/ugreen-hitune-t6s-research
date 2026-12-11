package androidx.compose.foundation.text2.input.internal.selection;

import androidx.compose.foundation.text.selection.AbstractC0508a;
import androidx.compose.runtime.C0663c;
import androidx.compose.ui.layout.InterfaceC0759p;
import androidx.compose.ui.text.A;
import androidx.compose.ui.text.z;
import com.yalantis.ucrop.view.CropImageView;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.m;
import kotlinx.coroutines.B;
import kotlinx.coroutines.D;
import kotlinx.coroutines.InterfaceC2117g0;
import kotlinx.coroutines.flow.AbstractC2086k;
import kotlinx.coroutines.flow.M;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlinx/coroutines/g0;", "<anonymous>", "(Lkotlinx/coroutines/B;)Lkotlinx/coroutines/g0;"}, k = 3, mv = {1, 8, 0})
@Wb.c(c = "androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState$observeChanges$2", f = "TextFieldSelectionState.kt", l = {}, m = "invokeSuspend")
final class TextFieldSelectionState$observeChanges$2 extends SuspendLambda implements Function2 {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ l this$0;

    /* JADX INFO: renamed from: androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState$observeChanges$2$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {1, 8, 0})
    @Wb.c(c = "androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState$observeChanges$2$1", f = "TextFieldSelectionState.kt", l = {394}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;
        final /* synthetic */ l this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(l lVar, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = lVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<m> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, continuation);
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
            final l lVar = this.this$0;
            this.label = 1;
            lVar.getClass();
            Object objC = AbstractC2086k.i(C0663c.S(new p051dc.a() { // from class: androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState$observeTextChanges$2
                {
                    super(0);
                }

                @Override // p051dc.a
                public final androidx.compose.foundation.text2.input.i invoke() {
                    return lVar.f9662a.c();
                }
            }), TextFieldSelectionState$observeTextChanges$3.INSTANCE).c(new M(new Ref$IntRef(), new k(lVar, 1)), this);
            if (objC != coroutineSingletons) {
                objC = mVar;
            }
            if (objC != coroutineSingletons) {
                objC = mVar;
            }
            return objC == coroutineSingletons ? coroutineSingletons : mVar;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(B b10, Continuation<? super m> continuation) {
            return ((AnonymousClass1) create(b10, continuation)).invokeSuspend(m.f33901a);
        }
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState$observeChanges$2$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {1, 8, 0})
    @Wb.c(c = "androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState$observeChanges$2$2", f = "TextFieldSelectionState.kt", l = {395}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends SuspendLambda implements Function2 {
        int label;
        final /* synthetic */ l this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(l lVar, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.this$0 = lVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<m> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.this$0, continuation);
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
            final l lVar = this.this$0;
            this.label = 1;
            lVar.getClass();
            Object objC = C0663c.S(new p051dc.a() { // from class: androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState$observeTextToolbarVisibility$2
                {
                    super(0);
                }

                @Override // p051dc.a
                public final F.d invoke() {
                    float fE;
                    F.d dVar;
                    boolean zC = A.c(((androidx.compose.foundation.text2.input.j) lVar.f9662a.c()).f9709b);
                    if (((zC && lVar.q() == TextToolbarState.Cursor) || (!zC && lVar.q() == TextToolbarState.Selection)) && lVar.m() == null && ((Boolean) lVar.j.getValue()).booleanValue()) {
                        InterfaceC0759p interfaceC0759pP = lVar.p();
                        F.d dVarC = interfaceC0759pP != null ? AbstractC0508a.C(interfaceC0759pP) : null;
                        if (dVarC != null) {
                            InterfaceC0759p interfaceC0759pP2 = lVar.p();
                            F.c cVar = interfaceC0759pP2 != null ? new F.c(interfaceC0759pP2.K(dVarC.f())) : null;
                            kotlin.jvm.internal.h.d(cVar);
                            F.d dVarC2 = p000a.b.c(cVar.f1553a, dVarC.e());
                            l lVar2 = lVar;
                            androidx.compose.foundation.text2.input.internal.A a2 = lVar2.f9663b;
                            long j = ((androidx.compose.foundation.text2.input.j) lVar2.f9662a.c()).f9709b;
                            if (A.c(j)) {
                                InterfaceC0759p interfaceC0759pP3 = lVar2.p();
                                dVar = p000a.b.c(interfaceC0759pP3 != null ? interfaceC0759pP3.K(lVar2.l().f()) : F.c.f1550b, lVar2.l().e());
                            } else {
                                InterfaceC0759p interfaceC0759pP4 = lVar2.p();
                                long jK = interfaceC0759pP4 != null ? interfaceC0759pP4.K(lVar2.o(true)) : F.c.f1550b;
                                InterfaceC0759p interfaceC0759pP5 = lVar2.p();
                                long jK2 = interfaceC0759pP5 != null ? interfaceC0759pP5.K(lVar2.o(false)) : F.c.f1550b;
                                InterfaceC0759p interfaceC0759pP6 = lVar2.p();
                                float fE2 = CropImageView.DEFAULT_ASPECT_RATIO;
                                if (interfaceC0759pP6 != null) {
                                    z zVarB = a2.b();
                                    fE = F.c.e(interfaceC0759pP6.K(p000a.a.b(CropImageView.DEFAULT_ASPECT_RATIO, zVarB != null ? zVarB.c((int) (j >> 32)).f1556b : 0.0f)));
                                } else {
                                    fE = 0.0f;
                                }
                                InterfaceC0759p interfaceC0759pP7 = lVar2.p();
                                if (interfaceC0759pP7 != null) {
                                    z zVarB2 = a2.b();
                                    fE2 = F.c.e(interfaceC0759pP7.K(p000a.a.b(CropImageView.DEFAULT_ASPECT_RATIO, zVarB2 != null ? zVarB2.c((int) (j & 4294967295L)).f1556b : 0.0f)));
                                }
                                dVar = new F.d(Math.min(F.c.d(jK), F.c.d(jK2)), Math.min(fE, fE2), Math.max(F.c.d(jK), F.c.d(jK2)), Math.max(F.c.e(jK), F.c.e(jK2)));
                            }
                            F.d dVar2 = dVarC2.i(dVar) ? dVar : null;
                            if (dVar2 != null) {
                                return dVar2.h(dVarC2);
                            }
                        }
                    }
                    return F.d.f1554e;
                }
            }).c(new k(lVar, 0), this);
            if (objC != coroutineSingletons) {
                objC = mVar;
            }
            return objC == coroutineSingletons ? coroutineSingletons : mVar;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(B b10, Continuation<? super m> continuation) {
            return ((AnonymousClass2) create(b10, continuation)).invokeSuspend(m.f33901a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TextFieldSelectionState$observeChanges$2(l lVar, Continuation<? super TextFieldSelectionState$observeChanges$2> continuation) {
        super(2, continuation);
        this.this$0 = lVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<m> create(Object obj, Continuation<?> continuation) {
        TextFieldSelectionState$observeChanges$2 textFieldSelectionState$observeChanges$2 = new TextFieldSelectionState$observeChanges$2(this.this$0, continuation);
        textFieldSelectionState$observeChanges$2.L$0 = obj;
        return textFieldSelectionState$observeChanges$2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        kotlin.f.b(obj);
        B b10 = (B) this.L$0;
        D.A(b10, null, null, new AnonymousClass1(this.this$0, null), 3);
        return D.A(b10, null, null, new AnonymousClass2(this.this$0, null), 3);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(B b10, Continuation<? super InterfaceC2117g0> continuation) {
        return ((TextFieldSelectionState$observeChanges$2) create(b10, continuation)).invokeSuspend(m.f33901a);
    }
}

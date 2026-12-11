package androidx.compose.foundation.gestures;

import androidx.compose.foundation.MutatePriority;
import java.util.NoSuchElementException;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.InterfaceC2117g0;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {1, 8, 0})
@Wb.c(c = "androidx.compose.foundation.gestures.ContentInViewNode$launchAnimation$2", f = "ContentInViewNode.kt", l = {190}, m = "invokeSuspend")
final class ContentInViewNode$launchAnimation$2 extends SuspendLambda implements Function2 {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ C0434o this$0;

    /* JADX INFO: renamed from: androidx.compose.foundation.gestures.ContentInViewNode$launchAnimation$2$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/foundation/gestures/Q;", "Lkotlin/m;", "<anonymous>", "(Landroidx/compose/foundation/gestures/Q;)V"}, k = 3, mv = {1, 8, 0})
    @Wb.c(c = "androidx.compose.foundation.gestures.ContentInViewNode$launchAnimation$2$1", f = "ContentInViewNode.kt", l = {195}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ InterfaceC2117g0 $animationJob;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ C0434o this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(C0434o c0434o, InterfaceC2117g0 interfaceC2117g0, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = c0434o;
            this.$animationJob = interfaceC2117g0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, this.$animationJob, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Q q3, Continuation<? super kotlin.m> continuation) {
            return ((AnonymousClass1) create(q3, continuation)).invokeSuspend(kotlin.m.f33901a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i3 = this.label;
            if (i3 == 0) {
                kotlin.f.b(obj);
                final Q q3 = (Q) this.L$0;
                C0434o c0434o = this.this$0;
                c0434o.f8547y.f8530e = C0434o.M0(c0434o);
                final C0434o c0434o2 = this.this$0;
                i0 i0Var = c0434o2.f8547y;
                final InterfaceC2117g0 interfaceC2117g0 = this.$animationJob;
                Function1 function1 = new Function1() { // from class: androidx.compose.foundation.gestures.ContentInViewNode.launchAnimation.2.1.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                        invoke(((Number) obj2).floatValue());
                        return kotlin.m.f33901a;
                    }

                    public final void invoke(float f10) {
                        float f11 = c0434o2.f8540p ? 1.0f : -1.0f;
                        float fA = q3.a(f11 * f10) * f11;
                        if (Math.abs(fA) < Math.abs(f10)) {
                            interfaceC2117g0.a(kotlinx.coroutines.D.a("Scroll animation cancelled because scroll was not consumed (" + fA + " < " + f10 + ')', null));
                        }
                    }
                };
                final C0434o c0434o3 = this.this$0;
                p051dc.a aVar = new p051dc.a() { // from class: androidx.compose.foundation.gestures.ContentInViewNode.launchAnimation.2.1.2
                    {
                        super(0);
                    }

                    @Override // p051dc.a
                    public /* bridge */ /* synthetic */ Object invoke() {
                        m65invoke();
                        return kotlin.m.f33901a;
                    }

                    /* JADX WARN: Code duplicated, block: B:22:0x0065  */
                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m65invoke() {
                        boolean z10;
                        C0434o c0434o4 = c0434o3;
                        C0429j c0429j = c0434o4.f8542r;
                        while (true) {
                            androidx.compose.runtime.collection.d dVar = c0429j.f8531a;
                            if (!dVar.k()) {
                                break;
                            }
                            if (!dVar.j()) {
                                F.d dVar2 = (F.d) ((C0432m) dVar.f10719a[dVar.c - 1]).f8535a.invoke();
                                if (!(dVar2 == null ? true : c0434o4.Q0(c0434o4.w, dVar2))) {
                                    break;
                                } else {
                                    ((C0432m) dVar.m(dVar.c - 1)).f8536b.resumeWith(Result.m708constructorimpl(kotlin.m.f33901a));
                                }
                            } else {
                                throw new NoSuchElementException("MutableVector is empty.");
                            }
                        }
                        C0434o c0434o5 = c0434o3;
                        if (c0434o5.f8546v) {
                            F.d dVarP0 = c0434o5.P0();
                            if (dVarP0 != null) {
                                C0434o c0434o6 = c0434o3;
                                z10 = c0434o6.Q0(c0434o6.w, dVarP0);
                            }
                            if (z10) {
                                c0434o3.f8546v = false;
                            }
                        }
                        C0434o c0434o7 = c0434o3;
                        c0434o7.f8547y.f8530e = C0434o.M0(c0434o7);
                    }
                };
                this.label = 1;
                if (i0Var.a(function1, aVar, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.f.b(obj);
            }
            return kotlin.m.f33901a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ContentInViewNode$launchAnimation$2(C0434o c0434o, Continuation<? super ContentInViewNode$launchAnimation$2> continuation) {
        super(2, continuation);
        this.this$0 = c0434o;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        ContentInViewNode$launchAnimation$2 contentInViewNode$launchAnimation$2 = new ContentInViewNode$launchAnimation$2(this.this$0, continuation);
        contentInViewNode$launchAnimation$2.L$0 = obj;
        return contentInViewNode$launchAnimation$2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.label;
        CancellationException cancellationException = null;
        try {
            try {
                if (i3 == 0) {
                    kotlin.f.b(obj);
                    InterfaceC2117g0 interfaceC2117g0S = kotlinx.coroutines.D.s(((kotlinx.coroutines.B) this.L$0).J());
                    C0434o c0434o = this.this$0;
                    c0434o.x = true;
                    Z z10 = c0434o.f8539o;
                    AnonymousClass1 anonymousClass1 = new AnonymousClass1(c0434o, interfaceC2117g0S, null);
                    this.label = 1;
                    if (z10.d(MutatePriority.Default, anonymousClass1, this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i3 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    kotlin.f.b(obj);
                }
                this.this$0.f8542r.b();
                C0434o c0434o2 = this.this$0;
                c0434o2.x = false;
                c0434o2.f8542r.a(null);
                this.this$0.f8546v = false;
                return kotlin.m.f33901a;
            } catch (CancellationException e10) {
                cancellationException = e10;
                throw cancellationException;
            }
        } catch (Throwable th) {
            C0434o c0434o3 = this.this$0;
            c0434o3.x = false;
            c0434o3.f8542r.a(cancellationException);
            this.this$0.f8546v = false;
            throw th;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(kotlinx.coroutines.B b10, Continuation<? super kotlin.m> continuation) {
        return ((ContentInViewNode$launchAnimation$2) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
    }
}

package androidx.compose.ui.platform;

import android.view.View;
import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.C0691n;
import androidx.compose.runtime.C0698q0;
import androidx.compose.runtime.C0700s;
import androidx.compose.runtime.InterfaceC0683j;
import androidx.compose.runtime.InterfaceC0693o;
import androidx.p011lifecycle.AbstractC0960s;
import androidx.p011lifecycle.InterfaceC0966y;
import androidx.p011lifecycle.Lifecycle$Event;
import androidx.p011lifecycle.Lifecycle$State;
import com.aliyun.alink.linksdk.alcs.coap.option.OptionNumberRegistry;
import com.ugreen.iot.R;
import java.util.Set;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class h1 implements InterfaceC0693o, InterfaceC0966y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final r f11956a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C0700s f11957b;
    public boolean c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public AbstractC0960s f11958d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Function2 f11959e = AbstractC0797b0.f11918a;

    public h1(r rVar, C0700s c0700s) {
        this.f11956a = rVar;
        this.f11957b = c0700s;
    }

    public final void b() {
        if (!this.c) {
            this.c = true;
            this.f11956a.getView().setTag(R.id.wrapped_composition_tag, null);
            AbstractC0960s abstractC0960s = this.f11958d;
            if (abstractC0960s != null) {
                abstractC0960s.c(this);
            }
        }
        this.f11957b.l();
    }

    public final void e(final Function2 function2) {
        this.f11956a.setOnViewTreeOwnersAvailable(new Function1() { // from class: androidx.compose.ui.platform.WrappedComposition$setContent$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((C0820n) obj);
                return kotlin.m.f33901a;
            }

            public final void invoke(C0820n c0820n) {
                if (this.this$0.c) {
                    return;
                }
                AbstractC0960s lifecycle = c0820n.f11977a.getLifecycle();
                h1 h1Var = this.this$0;
                h1Var.f11959e = function2;
                if (h1Var.f11958d == null) {
                    h1Var.f11958d = lifecycle;
                    lifecycle.a(h1Var);
                } else if (lifecycle.b().isAtLeast(Lifecycle$State.CREATED)) {
                    final h1 h1Var2 = this.this$0;
                    C0700s c0700s = h1Var2.f11957b;
                    final Function2 function3 = function2;
                    c0700s.j(new androidx.compose.runtime.internal.a(-2000640158, new Function2() { // from class: androidx.compose.ui.platform.WrappedComposition$setContent$1.1

                        /* JADX INFO: renamed from: androidx.compose.ui.platform.WrappedComposition$setContent$1$1$1, reason: invalid class name and collision with other inner class name */
                        /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
                        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {1, 8, 0})
                        @Wb.c(c = "androidx.compose.ui.platform.WrappedComposition$setContent$1$1$1", f = "Wrapper.android.kt", l = {OptionNumberRegistry.RESERVED_3}, m = "invokeSuspend")
                        public static final class C00481 extends SuspendLambda implements Function2 {
                            int label;
                            final /* synthetic */ h1 this$0;

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            public C00481(h1 h1Var, Continuation<? super C00481> continuation) {
                                super(2, continuation);
                                this.this$0 = h1Var;
                            }

                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
                                return new C00481(this.this$0, continuation);
                            }

                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object obj) throws Throwable {
                                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                                int i3 = this.label;
                                kotlin.m mVar = kotlin.m.f33901a;
                                if (i3 != 0) {
                                    if (i3 != 1) {
                                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                    }
                                    kotlin.f.b(obj);
                                    return mVar;
                                }
                                kotlin.f.b(obj);
                                r rVar = this.this$0.f11956a;
                                this.label = 1;
                                Object objF = rVar.f12029m.f(this);
                                if (objF != coroutineSingletons) {
                                    objF = mVar;
                                }
                                return objF == coroutineSingletons ? coroutineSingletons : mVar;
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(kotlinx.coroutines.B b10, Continuation<? super kotlin.m> continuation) {
                                return ((C00481) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
                            }
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                            return kotlin.m.f33901a;
                        }

                        /* JADX WARN: Type inference failed for: r0v4, types: [androidx.compose.ui.platform.WrappedComposition$setContent$1$1$2, kotlin.jvm.internal.Lambda] */
                        public final void invoke(InterfaceC0683j interfaceC0683j, int i3) {
                            if ((i3 & 11) == 2) {
                                C0691n c0691n = (C0691n) interfaceC0683j;
                                if (c0691n.z()) {
                                    c0691n.N();
                                    return;
                                }
                            }
                            Object tag = h1Var2.f11956a.getTag(R.id.inspection_slot_table_set);
                            Set set = (!(tag instanceof Set) || ((tag instanceof p065ec.a) && !(tag instanceof p065ec.f))) ? null : (Set) tag;
                            if (set == null) {
                                Object parent = h1Var2.f11956a.getParent();
                                View view = parent instanceof View ? (View) parent : null;
                                Object tag2 = view != null ? view.getTag(R.id.inspection_slot_table_set) : null;
                                set = (!(tag2 instanceof Set) || ((tag2 instanceof p065ec.a) && !(tag2 instanceof p065ec.f))) ? null : (Set) tag2;
                            }
                            if (set != null) {
                                C0691n c0691n2 = (C0691n) interfaceC0683j;
                                set.add(c0691n2.c);
                                c0691n2.f10811p = true;
                                c0691n2.f10784B = true;
                                c0691n2.c.b();
                                c0691n2.f10789G.b();
                                androidx.compose.runtime.B0 b10 = c0691n2.f10790H;
                                androidx.compose.runtime.z0 z0Var = b10.f10605a;
                                b10.f10608e = z0Var.f11012i;
                                b10.f10609f = z0Var.j;
                            }
                            h1 h1Var3 = h1Var2;
                            C0663c.e(interfaceC0683j, h1Var3.f11956a, new C00481(h1Var3, null));
                            C0698q0 c0698q0B = androidx.compose.runtime.tooling.a.f10985a.b(set);
                            final h1 h1Var4 = h1Var2;
                            final Function2 function4 = function3;
                            C0663c.a(c0698q0B, androidx.compose.runtime.internal.b.b(interfaceC0683j, -1193460702, new Function2() { // from class: androidx.compose.ui.platform.WrappedComposition.setContent.1.1.2
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                                    return kotlin.m.f33901a;
                                }

                                public final void invoke(InterfaceC0683j interfaceC0683j2, int i10) {
                                    if ((i10 & 11) == 2) {
                                        C0691n c0691n3 = (C0691n) interfaceC0683j2;
                                        if (c0691n3.z()) {
                                            c0691n3.N();
                                            return;
                                        }
                                    }
                                    N.a(h1Var4.f11956a, function4, interfaceC0683j2, 8);
                                }
                            }), interfaceC0683j, 56);
                        }
                    }, true));
                }
            }
        });
    }

    @Override // androidx.p011lifecycle.InterfaceC0966y
    public final void onStateChanged(androidx.p011lifecycle.C c, Lifecycle$Event lifecycle$Event) {
        if (lifecycle$Event == Lifecycle$Event.ON_DESTROY) {
            b();
        } else {
            if (lifecycle$Event != Lifecycle$Event.ON_CREATE || this.c) {
                return;
            }
            e(this.f11959e);
        }
    }
}

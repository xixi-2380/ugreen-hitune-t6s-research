package androidx.p011lifecycle;

import Wb.c;
import Zc.e;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.f;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.m;
import kotlinx.coroutines.B;
import kotlinx.coroutines.C2122k;
import kotlinx.coroutines.D;
import kotlinx.coroutines.InterfaceC2117g0;
import kotlinx.coroutines.L;
import kotlinx.coroutines.sync.d;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {1, 8, 0})
@c(c = "androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3", f = "RepeatOnLifecycle.kt", l = {84}, m = "invokeSuspend")
final class RepeatOnLifecycleKt$repeatOnLifecycle$3 extends SuspendLambda implements Function2 {
    final /* synthetic */ Function2 $block;
    final /* synthetic */ Lifecycle$State $state;
    final /* synthetic */ AbstractC0960s $this_repeatOnLifecycle;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX INFO: renamed from: androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {1, 8, 0})
    @c(c = "androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3$1", f = "RepeatOnLifecycle.kt", l = {166}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ B $$this$coroutineScope;
        final /* synthetic */ Function2 $block;
        final /* synthetic */ Lifecycle$State $state;
        final /* synthetic */ AbstractC0960s $this_repeatOnLifecycle;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(AbstractC0960s abstractC0960s, Lifecycle$State lifecycle$State, B b10, Function2 function2, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$this_repeatOnLifecycle = abstractC0960s;
            this.$state = lifecycle$State;
            this.$$this$coroutineScope = b10;
            this.$block = function2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<m> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$this_repeatOnLifecycle, this.$state, this.$$this$coroutineScope, this.$block, continuation);
        }

        /* JADX WARN: Code duplicated, block: B:22:0x009a  */
        /* JADX WARN: Code duplicated, block: B:25:0x00a3  */
        /* JADX WARN: Code duplicated, block: B:31:0x00b2  */
        /* JADX WARN: Code duplicated, block: B:34:0x00bb  */
        /* JADX WARN: Code duplicated, block: B:40:? A[SYNTHETIC] */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r5v1, types: [T, androidx.lifecycle.B, androidx.lifecycle.W] */
        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Ref$ObjectRef ref$ObjectRef;
            Throwable th;
            Ref$ObjectRef ref$ObjectRef2;
            InterfaceC2117g0 interfaceC2117g0;
            InterfaceC0966y interfaceC0966y;
            InterfaceC2117g0 interfaceC2117g1;
            InterfaceC0966y interfaceC0966y2;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i3 = this.label;
            m mVar = m.f33901a;
            if (i3 == 0) {
                f.b(obj);
                if (this.$this_repeatOnLifecycle.b() != Lifecycle$State.DESTROYED) {
                    Ref$ObjectRef ref$ObjectRef3 = new Ref$ObjectRef();
                    ref$ObjectRef = new Ref$ObjectRef();
                    try {
                        Lifecycle$State lifecycle$State = this.$state;
                        AbstractC0960s abstractC0960s = this.$this_repeatOnLifecycle;
                        B b10 = this.$$this$coroutineScope;
                        Function2 function2 = this.$block;
                        this.L$0 = ref$ObjectRef3;
                        this.L$1 = ref$ObjectRef;
                        this.L$2 = lifecycle$State;
                        this.L$3 = abstractC0960s;
                        this.L$4 = b10;
                        this.L$5 = function2;
                        this.label = 1;
                        C2122k c2122k = new C2122k(1, J.c.J(this));
                        c2122k.r();
                        Lifecycle$Event.Companion.getClass();
                        ?? w = new W(C0959q.c(lifecycle$State), ref$ObjectRef3, b10, C0959q.a(lifecycle$State), c2122k, new d(), function2);
                        ref$ObjectRef.element = w;
                        abstractC0960s.a(w);
                        if (c2122k.q() == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                        ref$ObjectRef2 = ref$ObjectRef3;
                        interfaceC2117g1 = (InterfaceC2117g0) ref$ObjectRef2.element;
                        if (interfaceC2117g1 != null) {
                            interfaceC2117g1.a(null);
                        }
                        interfaceC0966y2 = (InterfaceC0966y) ref$ObjectRef.element;
                        if (interfaceC0966y2 != null) {
                            this.$this_repeatOnLifecycle.c(interfaceC0966y2);
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        ref$ObjectRef2 = ref$ObjectRef3;
                        interfaceC2117g0 = (InterfaceC2117g0) ref$ObjectRef2.element;
                        if (interfaceC2117g0 != null) {
                            interfaceC2117g0.a(null);
                        }
                        interfaceC0966y = (InterfaceC0966y) ref$ObjectRef.element;
                        if (interfaceC0966y != null) {
                            throw th;
                        }
                        this.$this_repeatOnLifecycle.c(interfaceC0966y);
                        throw th;
                    }
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ref$ObjectRef = (Ref$ObjectRef) this.L$1;
                ref$ObjectRef2 = (Ref$ObjectRef) this.L$0;
                try {
                    f.b(obj);
                    interfaceC2117g1 = (InterfaceC2117g0) ref$ObjectRef2.element;
                    if (interfaceC2117g1 != null) {
                        interfaceC2117g1.a(null);
                    }
                    interfaceC0966y2 = (InterfaceC0966y) ref$ObjectRef.element;
                    if (interfaceC0966y2 != null) {
                        this.$this_repeatOnLifecycle.c(interfaceC0966y2);
                    }
                } catch (Throwable th3) {
                    th = th3;
                    interfaceC2117g0 = (InterfaceC2117g0) ref$ObjectRef2.element;
                    if (interfaceC2117g0 != null) {
                        interfaceC2117g0.a(null);
                    }
                    interfaceC0966y = (InterfaceC0966y) ref$ObjectRef.element;
                    if (interfaceC0966y != null) {
                        throw th;
                    }
                    this.$this_repeatOnLifecycle.c(interfaceC0966y);
                    throw th;
                }
            }
            return mVar;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(B b10, Continuation<? super m> continuation) {
            return ((AnonymousClass1) create(b10, continuation)).invokeSuspend(m.f33901a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RepeatOnLifecycleKt$repeatOnLifecycle$3(AbstractC0960s abstractC0960s, Lifecycle$State lifecycle$State, Function2 function2, Continuation<? super RepeatOnLifecycleKt$repeatOnLifecycle$3> continuation) {
        super(2, continuation);
        this.$this_repeatOnLifecycle = abstractC0960s;
        this.$state = lifecycle$State;
        this.$block = function2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<m> create(Object obj, Continuation<?> continuation) {
        RepeatOnLifecycleKt$repeatOnLifecycle$3 repeatOnLifecycleKt$repeatOnLifecycle$3 = new RepeatOnLifecycleKt$repeatOnLifecycle$3(this.$this_repeatOnLifecycle, this.$state, this.$block, continuation);
        repeatOnLifecycleKt$repeatOnLifecycle$3.L$0 = obj;
        return repeatOnLifecycleKt$repeatOnLifecycle$3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.label;
        if (i3 == 0) {
            f.b(obj);
            B b10 = (B) this.L$0;
            e eVar = L.f35054a;
            kotlinx.coroutines.android.d dVar = kotlinx.coroutines.internal.m.f35302a.f35075f;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$this_repeatOnLifecycle, this.$state, b10, this.$block, null);
            this.label = 1;
            if (D.N(dVar, anonymousClass1, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            f.b(obj);
        }
        return m.f33901a;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(B b10, Continuation<? super m> continuation) {
        return ((RepeatOnLifecycleKt$repeatOnLifecycle$3) create(b10, continuation)).invokeSuspend(m.f33901a);
    }
}

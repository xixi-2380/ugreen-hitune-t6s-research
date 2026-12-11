package androidx.compose.foundation.text2.input.internal;

import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import androidx.compose.ui.platform.InterfaceC0840x0;
import androidx.compose.ui.platform.O;
import io.netty.util.internal.shaded.org.jctools.util.Pow2;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.D;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "", "<anonymous>", "(Lkotlinx/coroutines/B;)Ljava/lang/Void;"}, k = 3, mv = {1, 8, 0})
@Wb.c(c = "androidx.compose.foundation.text2.input.internal.AndroidTextInputSession_androidKt$platformSpecificTextInputSession$2", f = "AndroidTextInputSession.android.kt", l = {73}, m = "invokeSuspend")
final class AndroidTextInputSession_androidKt$platformSpecificTextInputSession$2 extends SuspendLambda implements Function2 {
    final /* synthetic */ e $composeImm;
    final /* synthetic */ androidx.compose.ui.text.input.l $imeOptions;
    final /* synthetic */ Function1 $onImeAction;
    final /* synthetic */ C $state;
    final /* synthetic */ InterfaceC0840x0 $this_platformSpecificTextInputSession;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX INFO: renamed from: androidx.compose.foundation.text2.input.internal.AndroidTextInputSession_androidKt$platformSpecificTextInputSession$2$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {1, 8, 0})
    @Wb.c(c = "androidx.compose.foundation.text2.input.internal.AndroidTextInputSession_androidKt$platformSpecificTextInputSession$2$1", f = "AndroidTextInputSession.android.kt", l = {52}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ e $composeImm;
        final /* synthetic */ androidx.compose.ui.text.input.l $imeOptions;
        final /* synthetic */ C $state;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(C c, e eVar, androidx.compose.ui.text.input.l lVar, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$state = c;
            this.$composeImm = eVar;
            this.$imeOptions = lVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invokeSuspend$lambda$0(e eVar, androidx.compose.ui.text.input.l lVar, androidx.compose.foundation.text2.input.i iVar, androidx.compose.foundation.text2.input.i iVar2) {
            if (!androidx.compose.ui.text.A.b(((androidx.compose.foundation.text2.input.j) iVar).f9709b, ((androidx.compose.foundation.text2.input.j) iVar2).f9709b) || !kotlin.jvm.internal.h.b(((androidx.compose.foundation.text2.input.j) iVar).c, ((androidx.compose.foundation.text2.input.j) iVar2).c)) {
                androidx.compose.foundation.text2.input.j jVar = (androidx.compose.foundation.text2.input.j) iVar2;
                androidx.compose.ui.text.A a2 = jVar.c;
                long j = jVar.f9709b;
                int iF = androidx.compose.ui.text.A.f(j);
                int iE = androidx.compose.ui.text.A.e(j);
                int iF2 = a2 != null ? androidx.compose.ui.text.A.f(a2.f12168a) : -1;
                f fVar = (f) eVar;
                fVar.a().updateSelection(fVar.f9590a, iF, iE, iF2, a2 != null ? androidx.compose.ui.text.A.e(a2.f12168a) : -1);
            }
            if (kotlin.text.x.l0(((androidx.compose.foundation.text2.input.j) iVar).f9708a, iVar2) || lVar.f12323d == 7) {
                return;
            }
            f fVar2 = (f) eVar;
            fVar2.a().restartInput(fVar2.f9590a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$state, this.$composeImm, this.$imeOptions, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i3 = this.label;
            if (i3 == 0) {
                kotlin.f.b(obj);
                C c = this.$state;
                C0528b c0528b = new C0528b(this.$composeImm, this.$imeOptions);
                this.label = 1;
                if (c.b(c0528b, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.f.b(obj);
            }
            throw new KotlinNothingValueException();
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.B b10, Continuation<? super kotlin.m> continuation) {
            return ((AnonymousClass1) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AndroidTextInputSession_androidKt$platformSpecificTextInputSession$2(InterfaceC0840x0 interfaceC0840x0, C c, e eVar, androidx.compose.ui.text.input.l lVar, Function1 function1, Continuation<? super AndroidTextInputSession_androidKt$platformSpecificTextInputSession$2> continuation) {
        super(2, continuation);
        this.$this_platformSpecificTextInputSession = interfaceC0840x0;
        this.$state = c;
        this.$composeImm = eVar;
        this.$imeOptions = lVar;
        this.$onImeAction = function1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InputConnection invokeSuspend$lambda$0(final C c, androidx.compose.ui.text.input.l lVar, e eVar, Function1 function1, EditorInfo editorInfo) {
        int i3;
        int i10;
        new p051dc.a() { // from class: androidx.compose.foundation.text2.input.internal.AndroidTextInputSession_androidKt$platformSpecificTextInputSession$2$2$1
            {
                super(0);
            }

            @Override // p051dc.a
            public final String invoke() {
                return "createInputConnection(value=\"" + ((Object) c.c()) + "\")";
            }
        };
        com.google.common.reflect.x xVar = new com.google.common.reflect.x(10, c, eVar, function1);
        androidx.compose.foundation.text2.input.i iVarC = c.c();
        int i11 = lVar.f12324e;
        boolean z10 = lVar.f12321a;
        if (i11 == 1) {
            i3 = z10 ? 6 : 0;
        } else if (i11 == 0) {
            i3 = 1;
        } else if (i11 == 2) {
            i3 = 2;
        } else if (i11 == 6) {
            i3 = 5;
        } else if (i11 == 5) {
            i3 = 7;
        } else if (i11 == 3) {
            i3 = 3;
        } else if (i11 == 4) {
            i3 = 4;
        } else {
            if (i11 != 7) {
                throw new IllegalStateException("invalid ImeAction");
            }
        }
        editorInfo.imeOptions = i3;
        int i12 = lVar.f12323d;
        if (i12 == 1) {
            i10 = 1;
        } else if (i12 == 2) {
            editorInfo.imeOptions = Integer.MIN_VALUE | i3;
            i10 = 1;
        } else if (i12 == 3) {
            i10 = 2;
        } else if (i12 == 4) {
            i10 = 3;
        } else if (i12 == 5) {
            i10 = 17;
        } else if (i12 == 6) {
            i10 = 33;
        } else if (i12 == 7) {
            i10 = 129;
        } else if (i12 == 8) {
            i10 = 18;
        } else {
            if (i12 != 9) {
                throw new IllegalStateException("Invalid Keyboard Type");
            }
            i10 = 8194;
        }
        editorInfo.inputType = i10;
        if (!z10 && (i10 & 1) == 1) {
            editorInfo.inputType = 131072 | i10;
            if (i11 == 1) {
                editorInfo.imeOptions |= Pow2.MAX_POW2;
            }
        }
        int i13 = editorInfo.inputType;
        if ((i13 & 1) == 1) {
            int i14 = lVar.f12322b;
            if (i14 == 1) {
                editorInfo.inputType = i13 | 4096;
            } else if (i14 == 2) {
                editorInfo.inputType = i13 | 8192;
            } else if (i14 == 3) {
                editorInfo.inputType = i13 | 16384;
            }
            if (lVar.c) {
                editorInfo.inputType |= 32768;
            }
        }
        long j = ((androidx.compose.foundation.text2.input.j) iVarC).f9709b;
        int i15 = androidx.compose.ui.text.A.c;
        editorInfo.initialSelStart = (int) (j >> 32);
        editorInfo.initialSelEnd = (int) (j & 4294967295L);
        p190p0.b.c(editorInfo, iVarC);
        editorInfo.imeOptions |= 33554432;
        return new n(xVar);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        AndroidTextInputSession_androidKt$platformSpecificTextInputSession$2 androidTextInputSession_androidKt$platformSpecificTextInputSession$2 = new AndroidTextInputSession_androidKt$platformSpecificTextInputSession$2(this.$this_platformSpecificTextInputSession, this.$state, this.$composeImm, this.$imeOptions, this.$onImeAction, continuation);
        androidTextInputSession_androidKt$platformSpecificTextInputSession$2.L$0 = obj;
        return androidTextInputSession_androidKt$platformSpecificTextInputSession$2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.label;
        if (i3 == 0) {
            kotlin.f.b(obj);
            D.A((kotlinx.coroutines.B) this.L$0, null, CoroutineStart.UNDISPATCHED, new AnonymousClass1(this.$state, this.$composeImm, this.$imeOptions, null), 1);
            InterfaceC0840x0 interfaceC0840x0 = this.$this_platformSpecificTextInputSession;
            C0527a c0527a = new C0527a(this.$state, this.$imeOptions, this.$composeImm, this.$onImeAction);
            this.label = 1;
            if (((O) interfaceC0840x0).a(c0527a, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj);
        }
        throw new KotlinNothingValueException();
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(kotlinx.coroutines.B b10, Continuation<?> continuation) {
        return ((AndroidTextInputSession_androidKt$platformSpecificTextInputSession$2) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
    }
}

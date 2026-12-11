package androidx.compose.foundation;

import android.view.KeyEvent;
import androidx.compose.runtime.Q0;
import java.util.Map;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"LJ/b;", "keyEvent", "", "invoke-ZmokQxo", "(Landroid/view/KeyEvent;)Ljava/lang/Boolean;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class ClickableKt$genericClickableWithoutGesture$detectPressAndClickFromKey$1 extends Lambda implements Function1 {
    final /* synthetic */ Map<J.a, androidx.compose.foundation.interaction.p> $currentKeyPressInteractions;
    final /* synthetic */ boolean $enabled;
    final /* synthetic */ kotlinx.coroutines.B $indicationScope;
    final /* synthetic */ androidx.compose.foundation.interaction.m $interactionSource;
    final /* synthetic */ Q0 $keyClickOffset;
    final /* synthetic */ p051dc.a $onClick;

    /* JADX INFO: renamed from: androidx.compose.foundation.ClickableKt$genericClickableWithoutGesture$detectPressAndClickFromKey$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {1, 8, 0})
    @Wb.c(c = "androidx.compose.foundation.ClickableKt$genericClickableWithoutGesture$detectPressAndClickFromKey$1$1", f = "Clickable.kt", l = {384}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ androidx.compose.foundation.interaction.m $interactionSource;
        final /* synthetic */ androidx.compose.foundation.interaction.p $press;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(androidx.compose.foundation.interaction.m mVar, androidx.compose.foundation.interaction.p pVar, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$interactionSource = mVar;
            this.$press = pVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$interactionSource, this.$press, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i3 = this.label;
            if (i3 == 0) {
                kotlin.f.b(obj);
                androidx.compose.foundation.interaction.m mVar = this.$interactionSource;
                androidx.compose.foundation.interaction.p pVar = this.$press;
                this.label = 1;
                if (((androidx.compose.foundation.interaction.n) mVar).b(pVar, this) == coroutineSingletons) {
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

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.B b10, Continuation<? super kotlin.m> continuation) {
            return ((AnonymousClass1) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ClickableKt$genericClickableWithoutGesture$detectPressAndClickFromKey$1(boolean z10, Map<J.a, androidx.compose.foundation.interaction.p> map, Q0 q3, kotlinx.coroutines.B b10, p051dc.a aVar, androidx.compose.foundation.interaction.m mVar) {
        super(1);
        this.$enabled = z10;
        this.$currentKeyPressInteractions = map;
        this.$keyClickOffset = q3;
        this.$indicationScope = b10;
        this.$onClick = aVar;
        this.$interactionSource = mVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* synthetic */ Object invoke(Object obj) {
        return m55invokeZmokQxo(((J.b) obj).f2837a);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x006a  */
    /* JADX WARN: Code duplicated, block: B:17:0x006e  */
    /* JADX WARN: Code duplicated, block: B:26:0x009a  */
    /* JADX INFO: renamed from: invoke-ZmokQxo, reason: not valid java name */
    public final Boolean m55invokeZmokQxo(KeyEvent keyEvent) {
        int iD;
        androidx.compose.foundation.interaction.p pVarRemove;
        int iD2;
        boolean z10 = false;
        if (this.$enabled) {
            int i3 = AbstractC0530u.f9717b;
            if (J.c.G(keyEvent) == 2 && ((iD2 = (int) (J.c.D(keyEvent) >> 32)) == 23 || iD2 == 66 || iD2 == 160)) {
                if (!this.$currentKeyPressInteractions.containsKey(new J.a(p095h3.d.j(keyEvent.getKeyCode())))) {
                    androidx.compose.foundation.interaction.p pVar = new androidx.compose.foundation.interaction.p(((F.c) this.$keyClickOffset.getValue()).f1553a);
                    this.$currentKeyPressInteractions.put(new J.a(p095h3.d.j(keyEvent.getKeyCode())), pVar);
                    kotlinx.coroutines.D.A(this.$indicationScope, null, null, new AnonymousClass1(this.$interactionSource, pVar, null), 3);
                    z10 = true;
                }
            } else if (this.$enabled) {
                int i10 = AbstractC0530u.f9717b;
                if (J.c.G(keyEvent) == 1 && ((iD = (int) (J.c.D(keyEvent) >> 32)) == 23 || iD == 66 || iD == 160)) {
                    pVarRemove = this.$currentKeyPressInteractions.remove(new J.a(p095h3.d.j(keyEvent.getKeyCode())));
                    if (pVarRemove != null) {
                        kotlinx.coroutines.D.A(this.$indicationScope, null, null, new ClickableKt$genericClickableWithoutGesture$detectPressAndClickFromKey$1$2$1(this.$interactionSource, pVarRemove, null), 3);
                    }
                    this.$onClick.invoke();
                    z10 = true;
                }
            }
        } else if (this.$enabled) {
            int i11 = AbstractC0530u.f9717b;
            if (J.c.G(keyEvent) == 1) {
                pVarRemove = this.$currentKeyPressInteractions.remove(new J.a(p095h3.d.j(keyEvent.getKeyCode())));
                if (pVarRemove != null) {
                    kotlinx.coroutines.D.A(this.$indicationScope, null, null, new ClickableKt$genericClickableWithoutGesture$detectPressAndClickFromKey$1$2$1(this.$interactionSource, pVarRemove, null), 3);
                }
                this.$onClick.invoke();
                z10 = true;
            }
        }
        return Boolean.valueOf(z10);
    }
}

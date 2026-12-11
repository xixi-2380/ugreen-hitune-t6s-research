package androidx.compose.foundation.gestures;

import androidx.compose.animation.core.InterfaceC0379g;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\n\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u0003\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\u0004\b\u0001\u0010\u00012\u0006\u0010\u0002\u001a\u00028\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "T", "it", "Landroidx/compose/foundation/gestures/h;", "invoke", "(Ljava/lang/Object;)Landroidx/compose/foundation/gestures/h;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class AnchoredDraggableState$Companion$Saver$3 extends Lambda implements Function1 {
    final /* synthetic */ InterfaceC0379g $animationSpec;
    final /* synthetic */ Function1 $confirmValueChange;
    final /* synthetic */ Function1 $positionalThreshold;
    final /* synthetic */ p051dc.a $velocityThreshold;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnchoredDraggableState$Companion$Saver$3(Function1 function1, p051dc.a aVar, InterfaceC0379g interfaceC0379g, Function1 function2) {
        super(1);
        this.$positionalThreshold = function1;
        this.$velocityThreshold = aVar;
        this.$animationSpec = interfaceC0379g;
        this.$confirmValueChange = function2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final C0427h invoke(Object obj) {
        return new C0427h(obj, this.$positionalThreshold, this.$velocityThreshold, this.$animationSpec, this.$confirmValueChange);
    }
}

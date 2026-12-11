package androidx.compose.material3;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/material3/SwipeToDismissBoxValue;", "it", "Landroidx/compose/material3/f3;", "invoke", "(Landroidx/compose/material3/SwipeToDismissBoxValue;)Landroidx/compose/material3/f3;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class SwipeToDismissBoxState$Companion$Saver$2 extends Lambda implements Function1 {
    final /* synthetic */ Function1 $confirmValueChange;
    final /* synthetic */ T.b $density;
    final /* synthetic */ Function1 $positionalThreshold;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SwipeToDismissBoxState$Companion$Saver$2(T.b bVar, Function1 function1, Function1 function2) {
        super(1);
        this.$density = bVar;
        this.$confirmValueChange = function1;
        this.$positionalThreshold = function2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final C0565f3 invoke(SwipeToDismissBoxValue swipeToDismissBoxValue) {
        return new C0565f3(swipeToDismissBoxValue, this.$density, this.$confirmValueChange, this.$positionalThreshold);
    }
}

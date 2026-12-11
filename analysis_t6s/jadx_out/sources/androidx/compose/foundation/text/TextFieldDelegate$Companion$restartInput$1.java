package androidx.compose.foundation.text;

import java.io.IOException;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "Landroidx/compose/ui/text/input/h;", "it", "Lkotlin/m;", "invoke", "(Ljava/util/List;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class TextFieldDelegate$Companion$restartInput$1 extends Lambda implements Function1 {
    final /* synthetic */ androidx.compose.ui.text.input.i $editProcessor;
    final /* synthetic */ Function1 $onValueChange;
    final /* synthetic */ Ref$ObjectRef<androidx.compose.ui.text.input.D> $session;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TextFieldDelegate$Companion$restartInput$1(androidx.compose.ui.text.input.i iVar, Function1 function1, Ref$ObjectRef<androidx.compose.ui.text.input.D> ref$ObjectRef) {
        super(1);
        this.$editProcessor = iVar;
        this.$onValueChange = function1;
        this.$session = ref$ObjectRef;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) throws IOException {
        invoke((List<? extends androidx.compose.ui.text.input.h>) obj);
        return kotlin.m.f33901a;
    }

    public final void invoke(List<? extends androidx.compose.ui.text.input.h> list) throws IOException {
        androidx.compose.ui.text.input.i iVar = this.$editProcessor;
        Function1 function1 = this.$onValueChange;
        androidx.compose.ui.text.input.D d10 = this.$session.element;
        androidx.compose.ui.text.input.w wVarA = iVar.a(list);
        if (d10 != null) {
            d10.a(null, wVarA);
        }
        function1.invoke(wVarA);
    }
}

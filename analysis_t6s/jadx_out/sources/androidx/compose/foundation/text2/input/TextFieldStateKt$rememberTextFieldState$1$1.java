package androidx.compose.foundation.text2.input;

import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroidx/compose/foundation/text2/input/o;", "invoke", "()Landroidx/compose/foundation/text2/input/o;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class TextFieldStateKt$rememberTextFieldState$1$1 extends Lambda implements p051dc.a {
    final /* synthetic */ long $initialSelectionInChars;
    final /* synthetic */ String $initialText;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TextFieldStateKt$rememberTextFieldState$1$1(String str, long j) {
        super(0);
        this.$initialText = str;
        this.$initialSelectionInChars = j;
    }

    @Override // p051dc.a
    public final o invoke() {
        return new o(this.$initialText, this.$initialSelectionInChars);
    }
}

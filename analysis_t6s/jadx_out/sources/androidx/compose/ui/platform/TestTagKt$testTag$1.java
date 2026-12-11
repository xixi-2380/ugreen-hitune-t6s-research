package androidx.compose.ui.platform;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/semantics/v;", "Lkotlin/m;", "invoke", "(Landroidx/compose/ui/semantics/v;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class TestTagKt$testTag$1 extends Lambda implements Function1 {
    final /* synthetic */ String $tag;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TestTagKt$testTag$1(String str) {
        super(1);
        this.$tag = str;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((androidx.compose.ui.semantics.v) obj);
        return kotlin.m.f33901a;
    }

    public final void invoke(androidx.compose.ui.semantics.v vVar) {
        String str = this.$tag;
        kotlin.reflect.y[] yVarArr = androidx.compose.ui.semantics.t.f12164a;
        androidx.compose.ui.semantics.u uVar = androidx.compose.ui.semantics.r.f12158t;
        kotlin.reflect.y yVar = androidx.compose.ui.semantics.t.f12164a[11];
        uVar.a(vVar, str);
    }
}

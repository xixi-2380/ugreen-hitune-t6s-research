package androidx.compose.material3;

import androidx.p011lifecycle.AbstractC0960s;
import androidx.p011lifecycle.InterfaceC0966y;
import androidx.p011lifecycle.Lifecycle$Event;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/runtime/G;", "Landroidx/compose/runtime/F;", "invoke", "(Landroidx/compose/runtime/G;)Landroidx/compose/runtime/F;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class TouchExplorationStateProvider_androidKt$ObserveState$3$1 extends Lambda implements Function1 {
    final /* synthetic */ Function1 $handleEvent;
    final /* synthetic */ p051dc.a $onDispose;
    final /* synthetic */ AbstractC0960s $this_ObserveState;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TouchExplorationStateProvider_androidKt$ObserveState$3$1(AbstractC0960s abstractC0960s, Function1 function1, p051dc.a aVar) {
        super(1);
        this.$this_ObserveState = abstractC0960s;
        this.$handleEvent = function1;
        this.$onDispose = aVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [androidx.compose.material3.M3, androidx.lifecycle.B] */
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
    @Override // kotlin.jvm.functions.Function1
    public final androidx.compose.runtime.F invoke(androidx.compose.runtime.G g3) {
        final Function1 function1 = this.$handleEvent;
        ?? r3 = new InterfaceC0966y() { // from class: androidx.compose.material3.M3
            @Override // androidx.p011lifecycle.InterfaceC0966y
            public final void onStateChanged(androidx.p011lifecycle.C c, Lifecycle$Event lifecycle$Event) {
                function1.invoke(lifecycle$Event);
            }
        };
        this.$this_ObserveState.a(r3);
        return new N3(this.$onDispose, this.$this_ObserveState, r3);
    }
}

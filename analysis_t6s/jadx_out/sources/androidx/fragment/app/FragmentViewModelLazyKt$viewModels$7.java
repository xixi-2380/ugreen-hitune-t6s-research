package androidx.fragment.app;

import androidx.p011lifecycle.InterfaceC0956n;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/i0;", "VM", "LC0/c;", "invoke", "()LC0/c;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
public final class FragmentViewModelLazyKt$viewModels$7 extends Lambda implements p051dc.a {
    final /* synthetic */ p051dc.a $extrasProducer;
    final /* synthetic */ Lazy $owner$delegate;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FragmentViewModelLazyKt$viewModels$7(p051dc.a aVar, Lazy lazy) {
        super(0);
        this.$extrasProducer = aVar;
        this.$owner$delegate = lazy;
    }

    @Override // p051dc.a
    public final C0.c invoke() {
        C0.c cVar;
        p051dc.a aVar = this.$extrasProducer;
        if (aVar != null && (cVar = (C0.c) aVar.invoke()) != null) {
            return cVar;
        }
        androidx.p011lifecycle.o0 o0Var = (androidx.p011lifecycle.o0) this.$owner$delegate.getValue();
        InterfaceC0956n interfaceC0956n = o0Var instanceof InterfaceC0956n ? (InterfaceC0956n) o0Var : null;
        return interfaceC0956n != null ? interfaceC0956n.getDefaultViewModelCreationExtras() : C0.a.f521b;
    }
}

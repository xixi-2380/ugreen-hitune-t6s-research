package androidx.compose.ui.platform;

import androidx.p011lifecycle.AbstractC0960s;
import androidx.p011lifecycle.InterfaceC0966y;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/m;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class ViewCompositionStrategy_androidKt$installForLifecycle$2 extends Lambda implements p051dc.a {
    final /* synthetic */ AbstractC0960s $lifecycle;
    final /* synthetic */ InterfaceC0966y $observer;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ViewCompositionStrategy_androidKt$installForLifecycle$2(AbstractC0960s abstractC0960s, InterfaceC0966y interfaceC0966y) {
        super(0);
        this.$lifecycle = abstractC0960s;
        this.$observer = interfaceC0966y;
    }

    @Override // p051dc.a
    public /* bridge */ /* synthetic */ Object invoke() {
        m342invoke();
        return kotlin.m.f33901a;
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m342invoke() {
        this.$lifecycle.c(this.$observer);
    }
}

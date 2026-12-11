package androidx.p011lifecycle;

import B4.z;
import kotlin.Metadata;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.m;
import kotlinx.coroutines.AbstractC2133w;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"R", "", "it", "Lkotlin/m;", "invoke", "(Ljava/lang/Throwable;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class WithLifecycleStateKt$suspendWithStateAtLeastUnchecked$2$2 extends Lambda implements Function1 {
    final /* synthetic */ AbstractC2133w $lifecycleDispatcher;
    final /* synthetic */ p0 $observer;
    final /* synthetic */ AbstractC0960s $this_suspendWithStateAtLeastUnchecked;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WithLifecycleStateKt$suspendWithStateAtLeastUnchecked$2$2(AbstractC2133w abstractC2133w, AbstractC0960s abstractC0960s, p0 p0Var) {
        super(1);
        this.$lifecycleDispatcher = abstractC2133w;
        this.$this_suspendWithStateAtLeastUnchecked = abstractC0960s;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((Throwable) obj);
        return m.f33901a;
    }

    public final void invoke(Throwable th) {
        AbstractC2133w abstractC2133w = this.$lifecycleDispatcher;
        EmptyCoroutineContext emptyCoroutineContext = EmptyCoroutineContext.INSTANCE;
        if (abstractC2133w.e0(emptyCoroutineContext)) {
            this.$lifecycleDispatcher.c0(emptyCoroutineContext, new z(this.$this_suspendWithStateAtLeastUnchecked, 18));
        } else {
            this.$this_suspendWithStateAtLeastUnchecked.c(null);
        }
    }
}

package io.mimi.sdk.ux.flow;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u00002\u001a\u0010\u0003\u001a\u0016\u0012\u0004\u0012\u00028\u0000 \u0002*\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00010\u0001H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"T", "Lio/mimi/sdk/ux/flow/a;", "kotlin.jvm.PlatformType", "event", "Lkotlin/m;", "invoke", "(Lio/mimi/sdk/ux/flow/a;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class LivedataKt$observeEventNotHandled$1 extends Lambda implements Function1 {
    final /* synthetic */ Function1 $observer;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LivedataKt$observeEventNotHandled$1(Function1 function1) {
        super(1);
        this.$observer = function1;
    }

    public final void invoke(a aVar) {
        Object obj;
        if (aVar != null) {
            if (aVar.f32563b) {
                obj = null;
            } else {
                aVar.f32563b = true;
                obj = aVar.f32562a;
            }
            if (obj != null) {
                this.$observer.invoke(obj);
            }
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((a) obj);
        return kotlin.m.f33901a;
    }
}

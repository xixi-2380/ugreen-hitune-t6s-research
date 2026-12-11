package io.mimi.sdk.common.observable;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.h;
import kotlin.m;
import kotlin.reflect.y;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
final /* synthetic */ class MimiObservable$update$2$1 extends FunctionReferenceImpl implements Function1 {
    final /* synthetic */ String $updateTag;
    final /* synthetic */ c this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MimiObservable$update$2$1(c cVar, String str) {
        super(1, g.class, "doUpdate", "update$lambda$1$doUpdate(Lio/mimi/sdk/common/observable/MimiObservable;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", 0);
        this.this$0 = cVar;
        this.$updateTag = str;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((Function1) obj);
        return m.f33901a;
    }

    /* JADX WARN: Type inference failed for: r1v3, types: [kotlin.jvm.functions.Function1, kotlin.jvm.internal.Lambda] */
    public final void invoke(Function1 p3) {
        h.g(p3, "p0");
        c cVar = this.this$0;
        String str = this.$updateTag;
        y[] yVarArr = c.f31321e;
        if (str == null) {
            str = "unspecified";
        }
        Object value = cVar.f31322a.getValue();
        Object objInvoke = p3.invoke(value);
        cVar.b(D0.c.h(')', "UPDATE(reason=", str), "Previous: " + value + " -> Updated: " + objInvoke);
        ?? r3 = cVar.f31324d;
        if (r3 != 0) {
            r3.invoke(objInvoke);
        }
        cVar.f31322a.k(objInvoke);
    }
}

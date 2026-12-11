package com.ugreen.iot.ui;

import android.content.Intent;
import android.net.Uri;
import com.ugreen.iot.viewModel.K;
import com.ugreen.iot.viewModel.T;
import com.ugreen.uikit.dialog.AbstractC1726z;
import com.ugreen.uikit.dialog.C1721u;
import com.ugreen.uikit.dialog.C1722v;
import com.ugreen.uikit.dialog.C1723w;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lcom/ugreen/uikit/dialog/z;", "", "result", "Lkotlin/m;", "<anonymous>", "(Lcom/ugreen/uikit/dialog/z;)V"}, k = 3, mv = {2, 1, 0})
@Wb.c(c = "com.ugreen.iot.ui.MainActivity$showAppUpgradeDialog$1", f = "MainActivity.kt", l = {}, m = "invokeSuspend")
final class MainActivity$showAppUpgradeDialog$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ String $url;
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ MainActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MainActivity$showAppUpgradeDialog$1(MainActivity mainActivity, String str, Continuation<? super MainActivity$showAppUpgradeDialog$1> continuation) {
        super(2, continuation);
        this.this$0 = mainActivity;
        this.$url = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        MainActivity$showAppUpgradeDialog$1 mainActivity$showAppUpgradeDialog$1 = new MainActivity$showAppUpgradeDialog$1(this.this$0, this.$url, continuation);
        mainActivity$showAppUpgradeDialog$1.L$0 = obj;
        return mainActivity$showAppUpgradeDialog$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(AbstractC1726z abstractC1726z, Continuation<? super kotlin.m> continuation) {
        return ((MainActivity$showAppUpgradeDialog$1) create(abstractC1726z, continuation)).invokeSuspend(kotlin.m.f33901a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        kotlin.f.b(obj);
        AbstractC1726z abstractC1726z = (AbstractC1726z) this.L$0;
        abstractC1726z.getClass();
        if ((abstractC1726z instanceof C1721u) || (abstractC1726z instanceof C1722v)) {
            this.this$0.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(this.$url)));
        }
        if (abstractC1726z instanceof C1723w) {
            T tF = this.this$0.F();
            if (tF.f29174r.getValue() instanceof K) {
                tF.n();
            }
        }
        return kotlin.m.f33901a;
    }
}

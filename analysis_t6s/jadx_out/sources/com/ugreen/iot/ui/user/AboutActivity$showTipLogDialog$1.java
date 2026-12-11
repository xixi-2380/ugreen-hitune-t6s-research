package com.ugreen.iot.ui.user;

import androidx.fragment.app.AbstractC0924k0;
import com.ugreen.uikit.dialog.C1713l;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {2, 1, 0})
@Wb.c(c = "com.ugreen.iot.ui.user.AboutActivity$showTipLogDialog$1", f = "AboutActivity.kt", l = {}, m = "invokeSuspend")
final class AboutActivity$showTipLogDialog$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ String $accent;
    final /* synthetic */ String $content;
    final /* synthetic */ String $title;
    int label;
    final /* synthetic */ AboutActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AboutActivity$showTipLogDialog$1(String str, String str2, String str3, AboutActivity aboutActivity, Continuation<? super AboutActivity$showTipLogDialog$1> continuation) {
        super(2, continuation);
        this.$title = str;
        this.$content = str2;
        this.$accent = str3;
        this.this$0 = aboutActivity;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.m invokeSuspend$lambda$1(AboutActivity aboutActivity, C1713l c1713l) {
        C1585e c1585e = new C1585e(aboutActivity, 0);
        c1713l.getClass();
        c1713l.f29763a = c1585e;
        return kotlin.m.f33901a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.m invokeSuspend$lambda$1$lambda$0(AboutActivity aboutActivity) {
        int i3 = AboutActivity.f28843v;
        aboutActivity.H().f29191b.d(Boolean.TRUE, "key_is_share_log");
        kotlinx.coroutines.D.A(aboutActivity.f28851u, null, null, new AboutActivity$startShareLog$1(aboutActivity, null), 3);
        return kotlin.m.f33901a;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        return new AboutActivity$showTipLogDialog$1(this.$title, this.$content, this.$accent, this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        kotlin.f.b(obj);
        com.ugreen.uikit.dialog.P pA = com.ugreen.uikit.dialog.e0.a(this.$title, 0, true, 0, 0, this.$content, 0, this.$accent, 0, null, null, 4185530);
        AbstractC0924k0 supportFragmentManager = this.this$0.getSupportFragmentManager();
        kotlin.jvm.internal.h.f(supportFragmentManager, "getSupportFragmentManager(...)");
        com.ugreen.uikit.dialog.P.H(pA, supportFragmentManager, null, null, new C1582b(this.this$0, 1), 14);
        return kotlin.m.f33901a;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(kotlinx.coroutines.B b10, Continuation<? super kotlin.m> continuation) {
        return ((AboutActivity$showTipLogDialog$1) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
    }
}

package com.ugreen.iot.ui.fragment.home;

import androidx.fragment.app.AbstractC0924k0;
import androidx.fragment.app.M;
import com.ugreen.iot.R;
import com.ugreen.rnmodule.ear.C1701p;
import com.ugreen.uikit.dialog.C1713l;
import com.ugreen.uikit.dialog.P;
import com.ugreen.uikit.dialog.e0;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {2, 1, 0})
@Wb.c(c = "com.ugreen.iot.ui.fragment.home.DevicesFragment$showMobileNetworkDownloadDialog$1", f = "DevicesFragment.kt", l = {}, m = "invokeSuspend")
final class DevicesFragment$showMobileNetworkDownloadDialog$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ String $content;
    final /* synthetic */ String $softwarePackageSerialNo;
    final /* synthetic */ M $topActivity;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DevicesFragment$showMobileNetworkDownloadDialog$1(M m2, String str, String str2, Continuation<? super DevicesFragment$showMobileNetworkDownloadDialog$1> continuation) {
        super(2, continuation);
        this.$topActivity = m2;
        this.$content = str;
        this.$softwarePackageSerialNo = str2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.m invokeSuspend$lambda$1(String str, C1713l c1713l) {
        e eVar = new e(str, 4);
        c1713l.getClass();
        c1713l.f29763a = eVar;
        return kotlin.m.f33901a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.m invokeSuspend$lambda$1$lambda$0(String softwarePackageSerialNo) {
        C1701p c1701p;
        kotlin.jvm.internal.h.g(softwarePackageSerialNo, "softwarePackageSerialNo");
        if (com.th3rdwave.safeareacontext.g.f26797d == null) {
            com.th3rdwave.safeareacontext.g.f26797d = new S9.b();
        }
        S9.b bVar = com.th3rdwave.safeareacontext.g.f26797d;
        if (bVar != null && (c1701p = bVar.j) != null) {
            c1701p.invoke(softwarePackageSerialNo);
        }
        return kotlin.m.f33901a;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        return new DevicesFragment$showMobileNetworkDownloadDialog$1(this.$topActivity, this.$content, this.$softwarePackageSerialNo, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        kotlin.f.b(obj);
        P pA = e0.a(this.$topActivity.getString(R.string.tip), 0, false, 0, 0, this.$content, 0, this.$topActivity.getString(R.string.continue_download), 0, this.$topActivity.getString(R.string.cancel_download), null, 4183486);
        AbstractC0924k0 supportFragmentManager = this.$topActivity.getSupportFragmentManager();
        kotlin.jvm.internal.h.f(supportFragmentManager, "getSupportFragmentManager(...)");
        P.H(pA, supportFragmentManager, null, null, new i(this.$softwarePackageSerialNo, 12), 14);
        return kotlin.m.f33901a;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(B b10, Continuation<? super kotlin.m> continuation) {
        return ((DevicesFragment$showMobileNetworkDownloadDialog$1) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
    }
}

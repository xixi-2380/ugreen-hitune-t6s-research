package com.ugreen.iot.ui.user;

import android.os.Build;
import com.realsil.sdk.dfu.DfuException;
import com.tencent.mars.xlog.Log;
import j$.time.LocalDateTime;
import j$.time.format.DateTimeFormatter;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {2, 1, 0})
@Wb.c(c = "com.ugreen.iot.ui.user.AboutActivity$startShareLog$1", f = "AboutActivity.kt", l = {DfuException.ERROR_DFU_B2B_DISCONNECTED}, m = "invokeSuspend")
final class AboutActivity$startShareLog$1 extends SuspendLambda implements Function2 {
    int label;
    final /* synthetic */ AboutActivity this$0;

    /* JADX INFO: renamed from: com.ugreen.iot.ui.user.AboutActivity$startShareLog$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {2, 1, 0})
    @Wb.c(c = "com.ugreen.iot.ui.user.AboutActivity$startShareLog$1$1", f = "AboutActivity.kt", l = {}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ String $outFilePath;
        final /* synthetic */ String $time;
        int label;
        final /* synthetic */ AboutActivity this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(String str, String str2, AboutActivity aboutActivity, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$outFilePath = str;
            this.$time = str2;
            this.this$0 = aboutActivity;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final kotlin.m invokeSuspend$lambda$1(AboutActivity aboutActivity, String str, String str2) {
            aboutActivity.runOnUiThread(new RunnableC1586f(aboutActivity, str, str2, 0));
            return kotlin.m.f33901a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invokeSuspend$lambda$1$lambda$0(AboutActivity aboutActivity, String str, String str2) {
            kotlin.jvm.internal.h.d(str2);
            p058e3.a.E(aboutActivity, com.ugreen.common.h.f27662b.q().a(), "*/*", null, "UGLogs_" + str, str2, 120);
            int i3 = AboutActivity.f28843v;
            aboutActivity.H().f29191b.d(Boolean.FALSE, "key_is_share_log");
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$outFilePath, this.$time, this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj);
            com.ugreen.common.utils.g.f(com.ugreen.common.h.f27662b.q().a(), this.$outFilePath, D0.c.k("UGLogs_", this.$time), new C1584d(this.this$0, this.$time));
            return kotlin.m.f33901a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.B b10, Continuation<? super kotlin.m> continuation) {
            return ((AnonymousClass1) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AboutActivity$startShareLog$1(AboutActivity aboutActivity, Continuation<? super AboutActivity$startShareLog$1> continuation) {
        super(2, continuation);
        this.this$0 = aboutActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        return new AboutActivity$startShareLog$1(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.label;
        if (i3 == 0) {
            kotlin.f.b(obj);
            String str = Build.VERSION.SDK_INT >= 26 ? LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd_HH-mm-ss")) : new SimpleDateFormat("yyyy-MM-dd_HH-mm-ss", Locale.getDefault()).format(new Date());
            boolean z10 = com.ugreen.common.l.f27667a;
            Log.d("ClickCounter", "6666666666666666 导出日志...............");
            String path = new File(com.ugreen.common.h.f27662b.q().a().getExternalFilesDir("UGLogs"), "/UGLogs/zip_files/").getPath();
            kotlin.jvm.internal.h.f(path, "getPath(...)");
            Zc.d dVar = kotlinx.coroutines.L.f35055b;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(path, str, this.this$0, null);
            this.label = 1;
            if (kotlinx.coroutines.D.N(dVar, anonymousClass1, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj);
        }
        return kotlin.m.f33901a;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(kotlinx.coroutines.B b10, Continuation<? super kotlin.m> continuation) {
        return ((AboutActivity$startShareLog$1) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
    }
}

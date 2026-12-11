package com.ugreen.rnmodule.ear.controller;

import android.content.Context;
import com.google.android.exoplayer2.P;
import com.ugreen.rnmodule.ear.model.DownloadBusinessType;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.D;
import kotlinx.coroutines.L;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "", "<anonymous>", "(Lkotlinx/coroutines/B;)I"}, k = 3, mv = {2, 1, 0})
@Wb.c(c = "com.ugreen.rnmodule.ear.controller.UGRNDownloadController$downloadFile$2", f = "UGRNDownloadController.kt", l = {}, m = "invokeSuspend")
final class UGRNDownloadController$downloadFile$2 extends SuspendLambda implements Function2 {
    final /* synthetic */ DownloadBusinessType $businessType;
    final /* synthetic */ Context $context;
    final /* synthetic */ String $fileDir;
    final /* synthetic */ String $fileName;
    final /* synthetic */ String $requestId;
    final /* synthetic */ kotlinx.coroutines.B $scope;
    final /* synthetic */ String $url;
    int label;
    final /* synthetic */ z this$0;

    /* JADX INFO: renamed from: com.ugreen.rnmodule.ear.controller.UGRNDownloadController$downloadFile$2$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {2, 1, 0})
    @Wb.c(c = "com.ugreen.rnmodule.ear.controller.UGRNDownloadController$downloadFile$2$1", f = "UGRNDownloadController.kt", l = {93}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ Context $context;
        final /* synthetic */ String $fileDir;
        final /* synthetic */ String $fileName;
        final /* synthetic */ String $requestId;
        final /* synthetic */ String $url;
        int label;
        final /* synthetic */ z this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(z zVar, String str, String str2, String str3, String str4, Context context, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = zVar;
            this.$requestId = str;
            this.$url = str2;
            this.$fileDir = str3;
            this.$fileName = str4;
            this.$context = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$requestId, this.$url, this.$fileDir, this.$fileName, this.$context, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i3 = this.label;
            kotlin.m mVar = kotlin.m.f33901a;
            if (i3 != 0) {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.f.b(obj);
                return mVar;
            }
            kotlin.f.b(obj);
            z zVar = this.this$0;
            com.ugreen.care.repo.download.c cVar = zVar.f29585a;
            String str = this.$requestId;
            String str2 = this.$url;
            String str3 = this.$fileDir;
            String str4 = this.$fileName;
            P p3 = new P(zVar, 4);
            this.label = 1;
            cVar.a(str, str2, str3, str4, p3);
            return mVar == coroutineSingletons ? coroutineSingletons : mVar;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.B b10, Continuation<? super kotlin.m> continuation) {
            return ((AnonymousClass1) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UGRNDownloadController$downloadFile$2(z zVar, Context context, DownloadBusinessType downloadBusinessType, String str, String str2, String str3, String str4, kotlinx.coroutines.B b10, Continuation<? super UGRNDownloadController$downloadFile$2> continuation) {
        super(2, continuation);
        this.this$0 = zVar;
        this.$context = context;
        this.$businessType = downloadBusinessType;
        this.$requestId = str;
        this.$url = str2;
        this.$fileDir = str3;
        this.$fileName = str4;
        this.$scope = b10;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        return new UGRNDownloadController$downloadFile$2(this.this$0, this.$context, this.$businessType, this.$requestId, this.$url, this.$fileDir, this.$fileName, this.$scope, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int i3;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        kotlin.f.b(obj);
        try {
            if (!z.a(this.this$0, this.$context, this.$businessType)) {
                return new Integer(1401);
            }
            this.this$0.c.remove(this.$requestId);
            this.this$0.f29587d.remove(this.$requestId);
            this.this$0.f29588e.put(this.$requestId, this.$url);
            z zVar = this.this$0;
            String str = "Start download package: " + this.$requestId + ", fileDir: " + this.$fileDir + ", fileName: " + this.$fileName;
            zVar.getClass();
            z.f(str);
            D.A(this.$scope, L.f35055b, null, new AnonymousClass1(this.this$0, this.$requestId, this.$url, this.$fileDir, this.$fileName, this.$context, null), 2);
            i3 = 0;
            return new Integer(i3);
        } catch (Exception e10) {
            z zVar2 = this.this$0;
            String str2 = "startDownload error: " + e10.getMessage();
            zVar2.getClass();
            z.f(str2);
            i3 = 1;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(kotlinx.coroutines.B b10, Continuation<? super Integer> continuation) {
        return ((UGRNDownloadController$downloadFile$2) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
    }
}

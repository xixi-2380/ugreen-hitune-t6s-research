package com.ugreen.download;

import java.io.File;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.m;
import kotlinx.coroutines.B;
import okhttp3.ResponseBody;
import retrofit2.Response;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {2, 1, 0})
@Wb.c(c = "com.ugreen.download.DownLoadManager$doDownLoad$5", f = "DownLoadManager.kt", l = {}, m = "invokeSuspend")
final class DownLoadManager$doDownLoad$5 extends SuspendLambda implements Function2 {
    final /* synthetic */ File $file;
    final /* synthetic */ f $loadListener;
    final /* synthetic */ Response<ResponseBody> $response;
    final /* synthetic */ String $tag;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DownLoadManager$doDownLoad$5(Response<ResponseBody> response, File file, f fVar, String str, Continuation<? super DownLoadManager$doDownLoad$5> continuation) {
        super(2, continuation);
        this.$response = response;
        this.$file = file;
        this.$loadListener = fVar;
        this.$tag = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<m> create(Object obj, Continuation<?> continuation) {
        return new DownLoadManager$doDownLoad$5(this.$response, this.$file, this.$loadListener, this.$tag, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        kotlin.f.b(obj);
        if (this.$response.code() == 416 && this.$file.exists()) {
            f fVar = this.$loadListener;
            String str = this.$tag;
            String path = this.$file.getPath();
            kotlin.jvm.internal.h.f(path, "getPath(...)");
            fVar.f(this.$file.length(), str, path);
        } else {
            int iCode = this.$response.code();
            String strMessage = this.$response.message();
            Response<ResponseBody> response = this.$response;
            StringBuilder sbN = androidx.media3.common.d.n("Download failed: ", iCode, " ", strMessage, " ");
            sbN.append(response);
            String string = sbN.toString();
            h.e(string, "DownLoadManager");
            this.$loadListener.b(this.$tag, new Throwable(string));
        }
        return m.f33901a;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(B b10, Continuation<? super m> continuation) {
        return ((DownLoadManager$doDownLoad$5) create(b10, continuation)).invokeSuspend(m.f33901a);
    }
}

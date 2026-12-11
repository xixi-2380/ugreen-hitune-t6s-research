package com.ugreen.net;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.m;
import kotlinx.coroutines.B;
import okhttp3.ResponseBody;
import retrofit2.Response;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/Result;", "Ljava/io/File;", "<anonymous>", "(Lkotlinx/coroutines/B;)Lkotlin/Result;"}, k = 3, mv = {2, 1, 0})
@Wb.c(c = "com.ugreen.net.FileDownloader$download$2", f = "FileDownloader.kt", l = {33}, m = "invokeSuspend")
final class FileDownloader$download$2 extends SuspendLambda implements Function2 {
    final /* synthetic */ Function1 $onProgress;
    final /* synthetic */ File $outputFile;
    final /* synthetic */ String $url;
    int label;
    final /* synthetic */ f this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FileDownloader$download$2(f fVar, String str, File file, Function1 function1, Continuation<? super FileDownloader$download$2> continuation) {
        super(2, continuation);
        this.this$0 = fVar;
        this.$url = str;
        this.$outputFile = file;
        this.$onProgress = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<m> create(Object obj, Continuation<?> continuation) {
        return new FileDownloader$download$2(this.this$0, this.$url, this.$outputFile, this.$onProgress, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objM708constructorimpl;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.label;
        try {
            if (i3 == 0) {
                kotlin.f.b(obj);
                c cVar = (c) this.this$0.f29385a.create(c.class);
                String str = this.$url;
                this.label = 1;
                obj = cVar.O(str, this);
                if (obj == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.f.b(obj);
            }
            Response response = (Response) obj;
            if (!response.isSuccessful()) {
                throw new IOException("Server error: " + response.code());
            }
            ResponseBody responseBody = (ResponseBody) response.body();
            if (responseBody == null) {
                throw new IOException("Empty response body");
            }
            File file = this.$outputFile;
            Function1 function1 = this.$onProgress;
            long jContentLength = responseBody.getContentLength();
            InputStream inputStreamByteStream = responseBody.byteStream();
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            try {
                byte[] bArr = new byte[8192];
                long j = 0;
                while (true) {
                    int i10 = inputStreamByteStream.read(bArr);
                    if (i10 == -1) {
                        break;
                    }
                    fileOutputStream.write(bArr, 0, i10);
                    j += (long) i10;
                    if (jContentLength > 0) {
                        function1.invoke(new Integer((int) ((((long) 100) * j) / jContentLength)));
                    }
                    objM708constructorimpl = Result.m708constructorimpl(kotlin.f.a(e));
                }
                fileOutputStream.close();
                objM708constructorimpl = Result.m708constructorimpl(file);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    R5.a.k(fileOutputStream, th);
                    throw th2;
                }
            }
        } catch (Exception e10) {
            objM708constructorimpl = Result.m708constructorimpl(kotlin.f.a(e10));
        }
        return Result.m707boximpl(objM708constructorimpl);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(B b10, Continuation<? super Result<? extends File>> continuation) {
        return ((FileDownloader$download$2) create(b10, continuation)).invokeSuspend(m.f33901a);
    }
}

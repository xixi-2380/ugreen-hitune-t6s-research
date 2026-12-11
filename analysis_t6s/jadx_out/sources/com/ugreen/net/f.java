package com.ugreen.net;

import android.content.Context;
import java.io.File;
import kotlin.Result;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.h;
import kotlinx.coroutines.D;
import kotlinx.coroutines.L;
import okhttp3.OkHttpClient;
import retrofit2.Retrofit;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Retrofit f29385a;

    public f(Context context) {
        h.g(context, "context");
        this.f29385a = new Retrofit.Builder().baseUrl("https://your-base-url.com/").client(new OkHttpClient.Builder().addInterceptor(new e()).build()).build();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(String str, File file, Function1 function1, ContinuationImpl continuationImpl) {
        FileDownloader$download$1 fileDownloader$download$1;
        if (continuationImpl instanceof FileDownloader$download$1) {
            fileDownloader$download$1 = (FileDownloader$download$1) continuationImpl;
            int i3 = fileDownloader$download$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                fileDownloader$download$1.label = i3 - Integer.MIN_VALUE;
            } else {
                fileDownloader$download$1 = new FileDownloader$download$1(this, continuationImpl);
            }
        } else {
            fileDownloader$download$1 = new FileDownloader$download$1(this, continuationImpl);
        }
        Object objN = fileDownloader$download$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = fileDownloader$download$1.label;
        if (i10 == 0) {
            kotlin.f.b(objN);
            Zc.d dVar = L.f35055b;
            FileDownloader$download$2 fileDownloader$download$2 = new FileDownloader$download$2(this, str, file, function1, null);
            fileDownloader$download$1.label = 1;
            objN = D.N(dVar, fileDownloader$download$2, fileDownloader$download$1);
            if (objN == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(objN);
        }
        return ((Result) objN).getValue();
    }
}

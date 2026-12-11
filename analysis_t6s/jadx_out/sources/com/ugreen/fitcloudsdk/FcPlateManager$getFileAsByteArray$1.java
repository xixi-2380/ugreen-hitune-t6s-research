package com.ugreen.fitcloudsdk;

import android.util.Log;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.FileInputStream;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.m;
import kotlinx.coroutines.B;
import kotlinx.coroutines.D;
import kotlinx.coroutines.L;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {1, 7, 1})
@Wb.c(c = "com.ugreen.fitcloudsdk.FcPlateManager$getFileAsByteArray$1", f = "FcPlateManager.kt", l = {125}, m = "invokeSuspend")
final class FcPlateManager$getFileAsByteArray$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ Function1 $exception;
    final /* synthetic */ String $filePath;
    final /* synthetic */ Function1 $success;
    Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FcPlateManager$getFileAsByteArray$1(String str, Function1 function1, Function1 function2, Continuation<? super FcPlateManager$getFileAsByteArray$1> continuation) {
        super(2, continuation);
        this.$filePath = str;
        this.$exception = function1;
        this.$success = function2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<m> create(Object obj, Continuation<?> continuation) {
        return new FcPlateManager$getFileAsByteArray$1(this.$filePath, this.$exception, this.$success, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Closeable closeable;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.label;
        try {
            if (i3 == 0) {
                kotlin.f.b(obj);
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                FileInputStream fileInputStream = new FileInputStream(this.$filePath);
                Function1 function1 = this.$success;
                try {
                    byte[] bArr = new byte[1024];
                    while (true) {
                        int i10 = fileInputStream.read(bArr);
                        if (i10 == -1) {
                            break;
                        }
                        byteArrayOutputStream.write(bArr, 0, i10);
                    }
                    Zc.e eVar = L.f35054a;
                    kotlinx.coroutines.android.d dVar = kotlinx.coroutines.internal.m.f35302a;
                    FcPlateManager$getFileAsByteArray$1$1$2 fcPlateManager$getFileAsByteArray$1$1$2 = new FcPlateManager$getFileAsByteArray$1$1$2(function1, byteArrayOutputStream, null);
                    this.L$0 = fileInputStream;
                    this.label = 1;
                    if (D.N(dVar, fcPlateManager$getFileAsByteArray$1$1$2, this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    closeable = fileInputStream;
                    R5.a.k(closeable, null);
                } catch (Throwable th) {
                    th = th;
                    closeable = fileInputStream;
                    throw th;
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                closeable = (Closeable) this.L$0;
                try {
                    kotlin.f.b(obj);
                    R5.a.k(closeable, null);
                } catch (Throwable th2) {
                    th = th2;
                    try {
                        throw th;
                    } catch (Throwable th3) {
                        R5.a.k(closeable, th);
                        throw th3;
                    }
                }
            }
        } catch (IOException e10) {
            Log.i("FcPlateManager", "读取资源文件错误：" + e10.getMessage());
            this.$exception.invoke(e10);
            e10.printStackTrace();
        }
        return m.f33901a;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(B b10, Continuation<? super m> continuation) {
        return ((FcPlateManager$getFileAsByteArray$1) create(b10, continuation)).invokeSuspend(m.f33901a);
    }
}

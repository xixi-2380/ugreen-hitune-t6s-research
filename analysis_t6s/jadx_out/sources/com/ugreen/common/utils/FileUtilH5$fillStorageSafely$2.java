package com.ugreen.common.utils;

import android.content.Context;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {2, 1, 0})
@Wb.c(c = "com.ugreen.common.utils.FileUtilH5$fillStorageSafely$2", f = "FileUtilH5.kt", l = {}, m = "invokeSuspend")
final class FileUtilH5$fillStorageSafely$2 extends SuspendLambda implements Function2 {
    final /* synthetic */ Context $context;
    final /* synthetic */ long $remainingSpace;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FileUtilH5$fillStorageSafely$2(Context context, long j, Continuation<? super FileUtilH5$fillStorageSafely$2> continuation) {
        super(2, continuation);
        this.$context = context;
        this.$remainingSpace = j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        return new FileUtilH5$fillStorageSafely$2(this.$context, this.$remainingSpace, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws IOException {
        int iMin;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        kotlin.f.b(obj);
        File filesDir = this.$context.getFilesDir();
        long usableSpace = filesDir.getUsableSpace() - this.$remainingSpace;
        long j = 0;
        kotlin.m mVar = kotlin.m.f33901a;
        if (usableSpace <= 0) {
            System.out.println((Object) "可用空间不足100MB，跳过填充");
            return mVar;
        }
        File file = new File(filesDir, androidx.compose.foundation.text.o.j(System.currentTimeMillis(), "storage_filler_", ".dat"));
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            try {
                byte[] bArr = new byte[8192];
                while (j < usableSpace && (iMin = Math.min(8192, (int) (usableSpace - j))) != 0) {
                    fileOutputStream.write(bArr, 0, iMin);
                    j += (long) iMin;
                }
                fileOutputStream.getFD().sync();
                fileOutputStream.close();
                System.out.println((Object) ("成功填充 " + (usableSpace / ((long) 1048576)) + "MB 存储空间"));
                return mVar;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    R5.a.k(fileOutputStream, th);
                    throw th2;
                }
            }
        } catch (IOException e10) {
            e10.printStackTrace();
            file.delete();
            throw e10;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(B b10, Continuation<? super kotlin.m> continuation) {
        return ((FileUtilH5$fillStorageSafely$2) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
    }
}

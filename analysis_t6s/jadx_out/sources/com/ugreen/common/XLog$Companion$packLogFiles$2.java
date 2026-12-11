package com.ugreen.common;

import android.content.Context;
import com.google.android.exoplayer2.AbstractC1141j;
import com.tencent.mars.xlog.Log;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.u;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.m;
import kotlinx.coroutines.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "", "<anonymous>", "(Lkotlinx/coroutines/B;)Ljava/lang/String;"}, k = 3, mv = {2, 1, 0})
@Wb.c(c = "com.ugreen.common.XLog$Companion$packLogFiles$2", f = "XLog.kt", l = {}, m = "invokeSuspend")
final class XLog$Companion$packLogFiles$2 extends SuspendLambda implements Function2 {
    final /* synthetic */ Context $context;
    final /* synthetic */ List<File> $logFiles;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public XLog$Companion$packLogFiles$2(List<? extends File> list, Context context, Continuation<? super XLog$Companion$packLogFiles$2> continuation) {
        super(2, continuation);
        this.$logFiles = list;
        this.$context = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<m> create(Object obj, Continuation<?> continuation) {
        return new XLog$Companion$packLogFiles$2(this.$logFiles, this.$context, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        kotlin.f.b(obj);
        try {
            boolean z10 = l.f27667a;
            Log.appenderFlushSync(true);
            Log.LogInstance logInstance = l.f27668b;
            if (logInstance != null) {
                logInstance.appenderFlushSync();
            }
            if (this.$logFiles.isEmpty()) {
                Log.w("XLogManager", "没有找到符合条件的日志文件");
                return null;
            }
            File file = new File(this.$context.getCacheDir(), "log_upload_" + new SimpleDateFormat("yyyyMMdd_HHmmss", Locale.getDefault()).format(new Date()) + ".zip");
            File file2 = new File(this.$context.getCacheDir(), "log_temp_" + System.currentTimeMillis());
            file2.mkdirs();
            List<File> list = this.$logFiles;
            ArrayList arrayList = new ArrayList(u.h0(list));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((File) it.next()).getAbsolutePath());
            }
            String absolutePath = file2.getAbsolutePath();
            kotlin.jvm.internal.h.f(absolutePath, "getAbsolutePath(...)");
            String absolutePath2 = file.getAbsolutePath();
            kotlin.jvm.internal.h.f(absolutePath2, "getAbsolutePath(...)");
            com.ugreen.common.utils.g.n(arrayList, absolutePath, absolutePath2);
            kotlin.io.j.G0(file2);
            boolean z11 = l.f27667a;
            Log.i("XLogManager", "日志打包成功: " + file.getAbsolutePath());
            return file.getAbsolutePath();
        } catch (Exception e10) {
            boolean z12 = l.f27667a;
            AbstractC1141j.z("日志打包失败: ", e10.getMessage(), "XLogManager");
            return null;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(B b10, Continuation<? super String> continuation) {
        return ((XLog$Companion$packLogFiles$2) create(b10, continuation)).invokeSuspend(m.f33901a);
    }
}

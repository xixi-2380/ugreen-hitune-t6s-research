package com.ugreen.webview.refactor;

import android.content.Context;
import androidx.p011lifecycle.A;
import androidx.p011lifecycle.C;
import com.aliyun.alink.linksdk.alcs.coap.resources.LinkFormat;
import com.aliyun.alink.linksdk.tools.ut.AUserTrack;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.facebook.react.views.textinput.ReactEditTextInputConnectionWrapper;
import com.google.gson.Gson;
import com.tencent.mars.xlog.Log;
import com.ugreen.webview.ArgBean;
import java.io.File;
import java.io.FileWriter;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.collections.EmptyList;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.x;
import kotlinx.coroutines.B;
import kotlinx.coroutines.D;
import org.apache.commons.codec.binary.BaseNCodec;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\r\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ%\u0010\u000e\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00010\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u001a\u001a\u00020\u00112\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u001d\u001a\u00020\u00112\u0006\u0010\u001c\u001a\u00020\n¢\u0006\u0004\b\u001d\u0010\u001eJ!\u0010\"\u001a\u00020\u00112\b\u0010 \u001a\u0004\u0018\u00010\u001f2\b\u0010!\u001a\u0004\u0018\u00010\u001f¢\u0006\u0004\b\"\u0010#J.\u0010'\u001a\u00020\u00112\u0006\u0010$\u001a\u00020\u00142\u0006\u0010%\u001a\u00020\n2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00140\fH\u0086@¢\u0006\u0004\b'\u0010(R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010)R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010*R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010+¨\u0006,"}, d2 = {"Lcom/ugreen/webview/refactor/WebLogService;", "", "Landroid/content/Context;", com.quick.qt.analytics.pro.j.al, "Landroidx/lifecycle/C;", "lifecycleOwner", "Lcom/ugreen/care/domain/repo/h;", "repository", "<init>", "(Landroid/content/Context;Landroidx/lifecycle/C;Lcom/ugreen/care/domain/repo/h;)V", "", "type", "", "args", "format", "(Ljava/lang/String;Ljava/util/List;)Ljava/lang/String;", "msg", "Lkotlin/m;", "writeToFile", "(Ljava/lang/String;Ljava/lang/String;)V", "Ljava/io/File;", MapBundleKey.MapObjKey.OBJ_DIR, "cleanExpired", "(Ljava/io/File;)V", "Lcom/ugreen/webview/ArgBean;", "event", "handleWebViewLog", "(Lcom/ugreen/webview/ArgBean;)V", "message", LinkFormat.DOMAIN, "(Ljava/lang/String;)V", "", AUserTrack.UTKEY_START_TIME, AUserTrack.UTKEY_END_TIME, "logUpload", "(Ljava/lang/Long;Ljava/lang/Long;)V", "file", "fileMD5", "logFiles", "upLog", "(Ljava/io/File;Ljava/lang/String;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroid/content/Context;", "Landroidx/lifecycle/C;", "Lcom/ugreen/care/domain/repo/h;", "webView_domesticRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class WebLogService {
    private final Context context;
    private final C lifecycleOwner;
    private final com.ugreen.care.domain.repo.h repository;

    /* JADX INFO: renamed from: com.ugreen.webview.refactor.WebLogService$logUpload$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {2, 1, 0})
    @Wb.c(c = "com.ugreen.webview.refactor.WebLogService$logUpload$1", f = "WebLogService.kt", l = {62}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ Long $endTime;
        final /* synthetic */ Long $startTime;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Long l3, Long l10, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$startTime = l3;
            this.$endTime = l10;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final kotlin.m invokeSuspend$lambda$0(WebLogService webLogService, List list, File file) {
            kotlin.m mVar = kotlin.m.f33901a;
            if (file == null) {
                return mVar;
            }
            D.A(A.h(webLogService.lifecycleOwner), null, null, new WebLogService$logUpload$1$1$1(webLogService, file, list, null), 3);
            return mVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final kotlin.m invokeSuspend$lambda$1(int i3) {
            return kotlin.m.f33901a;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
            return WebLogService.this.new AnonymousClass1(this.$startTime, this.$endTime, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i3 = this.label;
            if (i3 == 0) {
                kotlin.f.b(obj);
                boolean z10 = com.ugreen.common.l.f27667a;
                ArrayList arrayListC = com.ugreen.common.k.c(WebLogService.this.context, this.$startTime, this.$endTime);
                Context context = WebLogService.this.context;
                int i10 = 0;
                q qVar = new q(i10, WebLogService.this, arrayListC);
                r rVar = new r(i10);
                this.label = 1;
                if (com.ugreen.common.k.e(context, arrayListC, qVar, rVar, this) == coroutineSingletons) {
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
        public final Object invoke(B b10, Continuation<? super kotlin.m> continuation) {
            return ((AnonymousClass1) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
        }
    }

    /* JADX INFO: renamed from: com.ugreen.webview.refactor.WebLogService$upLog$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @Wb.c(c = "com.ugreen.webview.refactor.WebLogService", f = "WebLogService.kt", l = {75, BaseNCodec.MIME_CHUNK_SIZE}, m = "upLog")
    public static final class C17441 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C17441(Continuation<? super C17441> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WebLogService.this.upLog(null, null, null, this);
        }
    }

    public WebLogService(Context context, C lifecycleOwner, com.ugreen.care.domain.repo.h repository) {
        kotlin.jvm.internal.h.g(context, "context");
        kotlin.jvm.internal.h.g(lifecycleOwner, "lifecycleOwner");
        kotlin.jvm.internal.h.g(repository, "repository");
        this.context = context;
        this.lifecycleOwner = lifecycleOwner;
        this.repository = repository;
    }

    private final void cleanExpired(File dir) {
        long jCurrentTimeMillis = System.currentTimeMillis() - 604800000;
        File[] fileArrListFiles = dir.listFiles();
        if (fileArrListFiles != null) {
            for (File file : fileArrListFiles) {
                String name = file.getName();
                kotlin.jvm.internal.h.f(name, "getName(...)");
                if (x.v0(name, "webview_log_", false)) {
                    String name2 = file.getName();
                    kotlin.jvm.internal.h.f(name2, "getName(...)");
                    if (x.m0(name2, ".txt", false) && file.lastModified() < jCurrentTimeMillis) {
                        file.delete();
                    }
                }
            }
        }
    }

    private final String format(String type, List<? extends Object> args) {
        String str = new SimpleDateFormat(com.quick.qt.analytics.autotrack.r.f23799b, Locale.getDefault()).format(new Date());
        String strI0 = kotlin.collections.s.I0(args, " ", null, null, new l(this, 2), 30);
        StringBuilder sbO = androidx.media3.common.d.o("[", str, "] [", type, "] ");
        sbO.append(strI0);
        return sbO.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence format$lambda$3(WebLogService webLogService, Object it) {
        Object objM708constructorimpl;
        kotlin.jvm.internal.h.g(it, "it");
        if ((it instanceof String) || (it instanceof Number) || (it instanceof Boolean)) {
            return it.toString();
        }
        try {
            objM708constructorimpl = Result.m708constructorimpl(new Gson().toJson(it));
        } catch (Throwable th) {
            objM708constructorimpl = Result.m708constructorimpl(kotlin.f.a(th));
        }
        Throwable thM711exceptionOrNullimpl = Result.m711exceptionOrNullimpl(objM708constructorimpl);
        if (thM711exceptionOrNullimpl != null) {
            objM708constructorimpl = thM711exceptionOrNullimpl.toString();
        }
        kotlin.jvm.internal.h.f(objM708constructorimpl, "getOrElse(...)");
        return (CharSequence) objM708constructorimpl;
    }

    private final void writeToFile(String type, String msg) {
        boolean z10 = com.ugreen.common.l.f27667a;
        File fileA = com.ugreen.common.k.a(this.context);
        if (!fileA.exists()) {
            fileA.mkdirs();
        }
        cleanExpired(fileA);
        File file = new File(fileA, androidx.compose.foundation.text.o.C("webview_log_", new SimpleDateFormat(com.quick.qt.analytics.autotrack.r.f23798a, Locale.getDefault()).format(new Date()), ".txt"));
        synchronized (this) {
            FileWriter fileWriter = new FileWriter(file, true);
            try {
                fileWriter.append((CharSequence) msg).append((CharSequence) ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE);
                fileWriter.close();
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    R5.a.k(fileWriter, th);
                    throw th2;
                }
            }
        }
    }

    public final void d(String message) {
        kotlin.jvm.internal.h.g(message, "message");
        boolean z10 = com.ugreen.common.l.f27667a;
        Log.i("WebViewRefactor", message);
    }

    public final void handleWebViewLog(ArgBean event) {
        kotlin.jvm.internal.h.g(event, "event");
        try {
            String type = event.getPayload().getType();
            if (type == null) {
                type = "unknown";
            }
            List<Object> args = event.getPayload().getArgs();
            if (args == null) {
                args = EmptyList.INSTANCE;
            }
            String str = format(type, args);
            writeToFile(type, str);
            d("handleWebViewLog logMessage: " + str);
            Result.m708constructorimpl(kotlin.m.f33901a);
        } catch (Throwable th) {
            Result.m708constructorimpl(kotlin.f.a(th));
        }
    }

    public final void logUpload(Long startTime, Long endTime) {
        D.A(A.h(this.lifecycleOwner), null, null, new AnonymousClass1(startTime, endTime, null), 3);
    }

    /* JADX WARN: Code duplicated, block: B:28:0x009f  */
    /* JADX WARN: Code duplicated, block: B:31:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:34:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:36:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:39:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:41:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:45:0x0104  */
    /* JADX WARN: Code duplicated, block: B:49:0x00f6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX WARN: Instruction removed from duplicated block: B:41:0x00d5, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:45:0x0104, please report this as an issue */
    public final Object upLog(File file, String str, List<? extends File> list, Continuation<? super kotlin.m> continuation) {
        C17441 c17441;
        Object objA;
        Object objB;
        File file2;
        List<? extends File> list2;
        Throwable thM711exceptionOrNullimpl;
        if (continuation instanceof C17441) {
            c17441 = (C17441) continuation;
            int i3 = c17441.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c17441.label = i3 - Integer.MIN_VALUE;
            } else {
                c17441 = new C17441(continuation);
            }
        } else {
            c17441 = new C17441(continuation);
        }
        C17441 c17442 = c17441;
        Object obj = c17442.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = c17442.label;
        kotlin.m mVar = kotlin.m.f33901a;
        if (i10 == 0) {
            kotlin.f.b(obj);
            com.ugreen.care.domain.repo.h hVar = this.repository;
            c17442.L$0 = file;
            c17442.L$1 = list;
            c17442.label = 1;
            objA = hVar.a(file, c17442);
            if (objA != coroutineSingletons) {
            }
            return coroutineSingletons;
        }
        if (i10 == 1) {
            list = (List) c17442.L$1;
            file = (File) c17442.L$0;
            kotlin.f.b(obj);
            objA = ((Result) obj).getValue();
        } else {
            if (i10 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            list2 = (List) c17442.L$1;
            file2 = (File) c17442.L$0;
            kotlin.f.b(obj);
            objB = ((Result) obj).getValue();
        }
        thM711exceptionOrNullimpl = Result.m711exceptionOrNullimpl(objB);
        if (thM711exceptionOrNullimpl != null) {
            boolean z10 = com.ugreen.common.l.f27667a;
            D0.c.B("saveLogInfo failed: ", thM711exceptionOrNullimpl.getMessage(), "WebLogService");
        }
        if (Result.m714isFailureimpl(objB)) {
            objB = null;
        }
        if (((String) objB) == null) {
            boolean z11 = com.ugreen.common.l.f27667a;
            Log.i("WebLogService", "saveLogInfo failed");
            return mVar;
        }
        for (File file3 : list2) {
            if (file3.exists()) {
                boolean zDelete = file3.delete();
                boolean z12 = com.ugreen.common.l.f27667a;
                Log.d("WebLogService", "Log file deleted: " + zDelete + ", path: " + file3.getAbsolutePath());
            }
            boolean z13 = com.ugreen.common.l.f27667a;
            com.ugreen.common.k.f(this.context);
        }
        if (file2.exists()) {
            boolean zDelete2 = file2.delete();
            boolean z14 = com.ugreen.common.l.f27667a;
            Log.d("WebLogService", "Zip file deleted: " + zDelete2 + ", path: " + file2.getAbsolutePath());
        }
        return mVar;
        if (Result.m715isSuccessimpl(objA)) {
            com.ugreen.care.domain.repo.h hVar2 = this.repository;
            String name = file.getName();
            kotlin.jvm.internal.h.f(name, "getName(...)");
            long length = file.length();
            c17442.L$0 = file;
            c17442.L$1 = list;
            c17442.L$2 = objA;
            c17442.label = 2;
            objB = hVar2.b((String) objA, name, length, c17442);
            if (objB != coroutineSingletons) {
                List<? extends File> list3 = list;
                file2 = file;
                list2 = list3;
                thM711exceptionOrNullimpl = Result.m711exceptionOrNullimpl(objB);
                if (thM711exceptionOrNullimpl != null) {
                    boolean z15 = com.ugreen.common.l.f27667a;
                    D0.c.B("saveLogInfo failed: ", thM711exceptionOrNullimpl.getMessage(), "WebLogService");
                }
                if (Result.m714isFailureimpl(objB)) {
                    objB = null;
                }
                if (((String) objB) == null) {
                    boolean z16 = com.ugreen.common.l.f27667a;
                    Log.i("WebLogService", "saveLogInfo failed");
                    return mVar;
                }
                while (r10.hasNext()) {
                    if (file3.exists()) {
                        boolean zDelete3 = file3.delete();
                        boolean z17 = com.ugreen.common.l.f27667a;
                        Log.d("WebLogService", "Log file deleted: " + zDelete3 + ", path: " + file3.getAbsolutePath());
                    }
                    boolean z18 = com.ugreen.common.l.f27667a;
                    com.ugreen.common.k.f(this.context);
                }
                if (file2.exists()) {
                    boolean zDelete4 = file2.delete();
                    boolean z19 = com.ugreen.common.l.f27667a;
                    Log.d("WebLogService", "Zip file deleted: " + zDelete4 + ", path: " + file2.getAbsolutePath());
                }
            }
            return coroutineSingletons;
        }
        return mVar;
    }
}

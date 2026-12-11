package com.ugreen.rnmodule.ear.controller;

import com.tencent.mars.xlog.Log;
import com.ugreen.iot.base.MyApplication;
import java.io.File;
import java.util.List;
import kotlin.Result;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class A {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.ugreen.care.repo.c f29513a;

    public A(com.ugreen.care.repo.c cVar) {
        this.f29513a = cVar;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x009a  */
    /* JADX WARN: Code duplicated, block: B:31:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:34:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:36:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:39:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:41:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:44:0x00fe A[LOOP:0: B:37:0x00c1->B:44:0x00fe, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:49:0x010e  */
    /* JADX WARN: Code duplicated, block: B:52:0x0102 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX WARN: Instruction removed from duplicated block: B:41:0x00d7, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:49:0x010e, please report this as an issue */
    public final Object a(File file, String str, List list, ContinuationImpl continuationImpl) {
        UGRNLogController$upLog$1 uGRNLogController$upLog$1;
        Object objA;
        Object objB;
        File file2;
        List<File> list2;
        Throwable thM711exceptionOrNullimpl;
        MyApplication myApplication;
        if (continuationImpl instanceof UGRNLogController$upLog$1) {
            uGRNLogController$upLog$1 = (UGRNLogController$upLog$1) continuationImpl;
            int i3 = uGRNLogController$upLog$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                uGRNLogController$upLog$1.label = i3 - Integer.MIN_VALUE;
            } else {
                uGRNLogController$upLog$1 = new UGRNLogController$upLog$1(this, continuationImpl);
            }
        } else {
            uGRNLogController$upLog$1 = new UGRNLogController$upLog$1(this, continuationImpl);
        }
        UGRNLogController$upLog$1 uGRNLogController$upLog$2 = uGRNLogController$upLog$1;
        Object obj = uGRNLogController$upLog$2.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = uGRNLogController$upLog$2.label;
        com.ugreen.care.repo.c cVar = this.f29513a;
        kotlin.m mVar = kotlin.m.f33901a;
        if (i10 == 0) {
            kotlin.f.b(obj);
            uGRNLogController$upLog$2.L$0 = file;
            uGRNLogController$upLog$2.L$1 = list;
            uGRNLogController$upLog$2.label = 1;
            objA = cVar.a(file, uGRNLogController$upLog$2);
            if (objA != coroutineSingletons) {
            }
            return coroutineSingletons;
        }
        if (i10 == 1) {
            list = (List) uGRNLogController$upLog$2.L$1;
            file = (File) uGRNLogController$upLog$2.L$0;
            kotlin.f.b(obj);
            objA = ((Result) obj).getValue();
        } else {
            if (i10 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            list2 = (List) uGRNLogController$upLog$2.L$1;
            file2 = (File) uGRNLogController$upLog$2.L$0;
            kotlin.f.b(obj);
            objB = ((Result) obj).getValue();
        }
        thM711exceptionOrNullimpl = Result.m711exceptionOrNullimpl(objB);
        if (thM711exceptionOrNullimpl != null) {
            boolean z10 = com.ugreen.common.l.f27667a;
            D0.c.B("saveLogInfo failed: ", thM711exceptionOrNullimpl.getMessage(), "UGRNLogController");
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
                Log.d("LogViewModel", "Log file deleted: " + zDelete + ", path: " + file3.getAbsolutePath());
            }
            boolean z13 = com.ugreen.common.l.f27667a;
            myApplication = F0.a.f1568a;
            if (myApplication != null) {
                kotlin.jvm.internal.h.n("app");
                throw null;
            }
            com.ugreen.common.k.f(myApplication);
        }
        if (file2.exists()) {
            boolean zDelete2 = file2.delete();
            boolean z14 = com.ugreen.common.l.f27667a;
            Log.d("LogViewModel", "Zip file deleted: " + zDelete2 + ", path: " + file2.getAbsolutePath());
        }
        return mVar;
        if (Result.m715isSuccessimpl(objA)) {
            String name = file.getName();
            kotlin.jvm.internal.h.f(name, "getName(...)");
            long length = file.length();
            uGRNLogController$upLog$2.L$0 = file;
            uGRNLogController$upLog$2.L$1 = list;
            uGRNLogController$upLog$2.L$2 = objA;
            uGRNLogController$upLog$2.label = 2;
            objB = cVar.b((String) objA, name, length, uGRNLogController$upLog$2);
            if (objB != coroutineSingletons) {
                List list3 = list;
                file2 = file;
                list2 = list3;
                thM711exceptionOrNullimpl = Result.m711exceptionOrNullimpl(objB);
                if (thM711exceptionOrNullimpl != null) {
                    boolean z15 = com.ugreen.common.l.f27667a;
                    D0.c.B("saveLogInfo failed: ", thM711exceptionOrNullimpl.getMessage(), "UGRNLogController");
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
                        Log.d("LogViewModel", "Log file deleted: " + zDelete3 + ", path: " + file3.getAbsolutePath());
                    }
                    boolean z18 = com.ugreen.common.l.f27667a;
                    myApplication = F0.a.f1568a;
                    if (myApplication != null) {
                        kotlin.jvm.internal.h.n("app");
                        throw null;
                    }
                    com.ugreen.common.k.f(myApplication);
                }
                if (file2.exists()) {
                    boolean zDelete4 = file2.delete();
                    boolean z19 = com.ugreen.common.l.f27667a;
                    Log.d("LogViewModel", "Zip file deleted: " + zDelete4 + ", path: " + file2.getAbsolutePath());
                }
            }
            return coroutineSingletons;
        }
        return mVar;
    }
}

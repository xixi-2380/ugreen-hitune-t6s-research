package com.ugreen.care.repo;

import com.ugreen.care.domain.model.file.FileUploadBiz;
import com.ugreen.care.domain.repo.h;
import java.io.File;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.E;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.f;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class c implements h {
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.ugreen.care.domain.repo.h
    public final Object a(File file, ContinuationImpl continuationImpl) {
        LogRepositoryImpI$uploadLogFileToOSS$1 logRepositoryImpI$uploadLogFileToOSS$1;
        Object objE;
        String str;
        if (continuationImpl instanceof LogRepositoryImpI$uploadLogFileToOSS$1) {
            logRepositoryImpI$uploadLogFileToOSS$1 = (LogRepositoryImpI$uploadLogFileToOSS$1) continuationImpl;
            int i3 = logRepositoryImpI$uploadLogFileToOSS$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                logRepositoryImpI$uploadLogFileToOSS$1.label = i3 - Integer.MIN_VALUE;
            } else {
                logRepositoryImpI$uploadLogFileToOSS$1 = new LogRepositoryImpI$uploadLogFileToOSS$1(this, continuationImpl);
            }
        } else {
            logRepositoryImpI$uploadLogFileToOSS$1 = new LogRepositoryImpI$uploadLogFileToOSS$1(this, continuationImpl);
        }
        Object obj = logRepositoryImpI$uploadLogFileToOSS$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = logRepositoryImpI$uploadLogFileToOSS$1.label;
        if (i10 == 0) {
            f.b(obj);
            com.ugreen.care.repo.file.a aVar = new com.ugreen.care.repo.file.a();
            String absolutePath = file.getAbsolutePath();
            kotlin.jvm.internal.h.f(absolutePath, "getAbsolutePath(...)");
            FileUploadBiz fileUploadBiz = FileUploadBiz.AppLog;
            logRepositoryImpI$uploadLogFileToOSS$1.label = 1;
            objE = aVar.e(absolutePath, fileUploadBiz, logRepositoryImpI$uploadLogFileToOSS$1);
            if (objE == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            f.b(obj);
            objE = ((Result) obj).getValue();
        }
        if (Result.m714isFailureimpl(objE)) {
            objE = null;
        }
        c9.a aVar2 = (c9.a) objE;
        if (aVar2 == null || (str = aVar2.f14186a) == null) {
            str = "";
        }
        return Result.m708constructorimpl(str);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.ugreen.care.domain.repo.h
    public final Object b(String str, String str2, long j, ContinuationImpl continuationImpl) {
        LogRepositoryImpI$saveLogInfo$1 logRepositoryImpI$saveLogInfo$1;
        if (continuationImpl instanceof LogRepositoryImpI$saveLogInfo$1) {
            logRepositoryImpI$saveLogInfo$1 = (LogRepositoryImpI$saveLogInfo$1) continuationImpl;
            int i3 = logRepositoryImpI$saveLogInfo$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                logRepositoryImpI$saveLogInfo$1.label = i3 - Integer.MIN_VALUE;
            } else {
                logRepositoryImpI$saveLogInfo$1 = new LogRepositoryImpI$saveLogInfo$1(this, continuationImpl);
            }
        } else {
            logRepositoryImpI$saveLogInfo$1 = new LogRepositoryImpI$saveLogInfo$1(this, continuationImpl);
        }
        Object obj = logRepositoryImpI$saveLogInfo$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = logRepositoryImpI$saveLogInfo$1.label;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            f.b(obj);
            return ((Result) obj).getValue();
        }
        f.b(obj);
        Map mapO = E.O(new Pair("objectKey", str), new Pair("fileName", str2), new Pair("fileSize", new Long(j)));
        logRepositoryImpI$saveLogInfo$1.label = 1;
        Object objA0 = com.ugreen.net.b.f29384a.a0(mapO, logRepositoryImpI$saveLogInfo$1);
        return objA0 == coroutineSingletons ? coroutineSingletons : objA0;
    }
}

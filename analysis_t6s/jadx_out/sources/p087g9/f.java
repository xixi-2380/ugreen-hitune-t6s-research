package p087g9;

import com.ugreen.care.domain.repo.h;
import java.io.File;
import kotlin.Result;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class f implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f f30629a = new f();

    @Override // com.ugreen.care.domain.repo.h
    public final Object a(File file, ContinuationImpl continuationImpl) {
        return Result.m708constructorimpl(kotlin.f.a(h.d("LogRepository", "uploadLogFileToOSS")));
    }

    @Override // com.ugreen.care.domain.repo.h
    public final Object b(String str, String str2, long j, ContinuationImpl continuationImpl) {
        return Result.m708constructorimpl(kotlin.f.a(h.d("LogRepository", "saveLogInfo")));
    }
}

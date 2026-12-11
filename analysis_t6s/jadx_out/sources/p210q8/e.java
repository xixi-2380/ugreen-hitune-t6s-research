package p210q8;

import Ob.h;
import android.net.Uri;
import com.topstep.fitcloud.sdk.exception.FcDfuException;
import com.topstep.wearkit.base.download.FileDownloadException;
import java.io.File;
import p021b8.c;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class e implements h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final e f37436b = new e(0);
    public static final e c = new e(1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final e f37437d = new e(2);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f37438a;

    public /* synthetic */ e(int i3) {
        this.f37438a = i3;
    }

    @Override // Ob.h
    public final Object apply(Object obj) {
        FcDfuException fcDfuException;
        switch (this.f37438a) {
            case 0:
                Throwable it = (Throwable) obj;
                kotlin.jvm.internal.h.g(it, "it");
                if (!(it instanceof FileDownloadException)) {
                    return c.b(FcDfuException.Companion, 2, it, 2);
                }
                FileDownloadException fileDownloadException = (FileDownloadException) it;
                int errorCode = fileDownloadException.getErrorCode();
                if (errorCode == 0) {
                    c cVar = FcDfuException.Companion;
                    String errorMessage = fileDownloadException.getErrorMessage();
                    Throwable cause = it.getCause();
                    cVar.getClass();
                    fcDfuException = new FcDfuException(1, 3, errorMessage, cause, null);
                } else if (errorCode == 1) {
                    c cVar2 = FcDfuException.Companion;
                    String errorMessage2 = fileDownloadException.getErrorMessage();
                    Throwable cause2 = it.getCause();
                    cVar2.getClass();
                    fcDfuException = new FcDfuException(1, 4, errorMessage2, cause2, null);
                } else {
                    if (errorCode != 2) {
                        c cVar3 = FcDfuException.Companion;
                        String errorMessage3 = fileDownloadException.getErrorMessage();
                        Throwable cause3 = it.getCause();
                        cVar3.getClass();
                        return new FcDfuException(2, 2, errorMessage3, cause3, null);
                    }
                    c cVar4 = FcDfuException.Companion;
                    String errorMessage4 = fileDownloadException.getErrorMessage();
                    Throwable cause4 = it.getCause();
                    cVar4.getClass();
                    fcDfuException = new FcDfuException(2, 1, errorMessage4, cause4, null);
                }
                return fcDfuException;
            case 1:
                com.topstep.wearkit.base.download.e it2 = (com.topstep.wearkit.base.download.e) obj;
                kotlin.jvm.internal.h.g(it2, "it");
                return Uri.fromFile((File) it2.f26960b);
            default:
                int iIntValue = ((Number) obj).intValue();
                if (iIntValue == 0) {
                    return 0;
                }
                if (iIntValue == 1) {
                    throw c.c(FcDfuException.Companion, 2, null, 6);
                }
                if (iIntValue != 2) {
                    throw c.c(FcDfuException.Companion, Integer.MAX_VALUE, null, 6);
                }
                throw c.c(FcDfuException.Companion, 5, null, 6);
        }
    }
}

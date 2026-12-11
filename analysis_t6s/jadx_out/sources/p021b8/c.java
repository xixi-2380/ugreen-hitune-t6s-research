package p021b8;

import com.topstep.fitcloud.sdk.exception.FcDfuException;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class c {
    public static FcDfuException a(c cVar, int i3) {
        cVar.getClass();
        return new FcDfuException(1, i3, null, null, null);
    }

    public static FcDfuException b(c cVar, int i3, Throwable th, int i10) {
        if ((i10 & 1) != 0) {
            i3 = Integer.MAX_VALUE;
        }
        int i11 = i3;
        if ((i10 & 4) != 0) {
            th = null;
        }
        cVar.getClass();
        return new FcDfuException(2, i11, null, th, null);
    }

    public static FcDfuException c(c cVar, int i3, Throwable th, int i10) {
        if ((i10 & 4) != 0) {
            th = null;
        }
        cVar.getClass();
        return new FcDfuException(3, i3, null, th, null);
    }

    public static FcDfuException d(c cVar, int i3, String str) {
        cVar.getClass();
        return new FcDfuException(i3, i3, str, null, null);
    }

    public static FcDfuException e(c cVar, int i3, int i10) {
        if ((i10 & 1) != 0) {
            i3 = Integer.MAX_VALUE;
        }
        cVar.getClass();
        return new FcDfuException(5, i3, null, null, null);
    }
}

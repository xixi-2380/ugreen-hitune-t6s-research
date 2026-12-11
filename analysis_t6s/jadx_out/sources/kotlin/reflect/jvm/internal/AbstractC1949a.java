package kotlin.reflect.jvm.internal;

import kotlin.Result;

/* JADX INFO: renamed from: kotlin.reflect.jvm.internal.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC1949a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f33962a = 0;

    static {
        Object objM708constructorimpl;
        try {
            objM708constructorimpl = Result.m708constructorimpl(Class.forName("java.lang.ClassValue"));
        } catch (Throwable th) {
            objM708constructorimpl = Result.m708constructorimpl(kotlin.f.a(th));
        }
        if (Result.m715isSuccessimpl(objM708constructorimpl)) {
            objM708constructorimpl = Boolean.TRUE;
        }
        Object objM708constructorimpl2 = Result.m708constructorimpl(objM708constructorimpl);
        Boolean bool = Boolean.FALSE;
        if (Result.m714isFailureimpl(objM708constructorimpl2)) {
            objM708constructorimpl2 = bool;
        }
        ((Boolean) objM708constructorimpl2).getClass();
    }
}

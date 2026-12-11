package kotlinx.coroutines.internal;

import kotlin.Result;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f35306a = 0;

    static {
        Object objM708constructorimpl;
        Object objM708constructorimpl2;
        p095h3.d.k(p000a.a.class.getSimpleName(), new Exception());
        try {
            objM708constructorimpl = Result.m708constructorimpl(BaseContinuationImpl.class.getCanonicalName());
        } catch (Throwable th) {
            objM708constructorimpl = Result.m708constructorimpl(kotlin.f.a(th));
        }
        if (Result.m711exceptionOrNullimpl(objM708constructorimpl) != null) {
            objM708constructorimpl = "kotlin.coroutines.jvm.internal.BaseContinuationImpl";
        }
        try {
            objM708constructorimpl2 = Result.m708constructorimpl(s.class.getCanonicalName());
        } catch (Throwable th2) {
            objM708constructorimpl2 = Result.m708constructorimpl(kotlin.f.a(th2));
        }
        if (Result.m711exceptionOrNullimpl(objM708constructorimpl2) != null) {
            objM708constructorimpl2 = "kotlinx.coroutines.internal.StackTraceRecoveryKt";
        }
    }
}

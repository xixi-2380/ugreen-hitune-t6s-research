package kotlinx.coroutines.debug.internal;

import java.text.SimpleDateFormat;
import kotlin.Result;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.n;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Function1 f35144a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final e f35145b;

    static {
        Object objM708constructorimpl;
        p095h3.d.k(p000a.b.class.getSimpleName(), new Exception());
        new SimpleDateFormat("yyyy/MM/dd HH:mm:ss");
        new e(false);
        try {
            Object objNewInstance = Class.forName("kotlinx.coroutines.debug.internal.ByteBuddyDynamicAttach").getConstructors()[0].newInstance(null);
            kotlin.jvm.internal.h.e(objNewInstance, "null cannot be cast to non-null type kotlin.Function1<kotlin.Boolean, kotlin.Unit>");
            n.e(1, objNewInstance);
            objM708constructorimpl = Result.m708constructorimpl((Function1) objNewInstance);
        } catch (Throwable th) {
            objM708constructorimpl = Result.m708constructorimpl(kotlin.f.a(th));
        }
        f35144a = (Function1) (Result.m714isFailureimpl(objM708constructorimpl) ? null : objM708constructorimpl);
        f35145b = new e(true);
    }
}

package Z9;

import Y9.d;
import android.content.Context;
import android.util.Log;
import java.util.LinkedHashMap;
import kotlin.Result;
import kotlin.f;
import kotlin.jvm.internal.h;
import kotlin.m;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a implements Y9.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Y9.a f6799a;

    public a(Y9.a aVar) {
        this.f6799a = aVar;
    }

    @Override // Y9.a
    public final void d(String str) {
        Object objM708constructorimpl;
        try {
            this.f6799a.d(str);
            objM708constructorimpl = Result.m708constructorimpl(m.f33901a);
        } catch (Throwable th) {
            objM708constructorimpl = Result.m708constructorimpl(f.a(th));
        }
        Throwable thM711exceptionOrNullimpl = Result.m711exceptionOrNullimpl(objM708constructorimpl);
        if (thM711exceptionOrNullimpl != null) {
            Log.w("SafeTrackAdapter", "track signIn failed: " + thM711exceptionOrNullimpl.getMessage());
        }
    }

    @Override // Y9.a
    public final void i(Context context, d dVar) {
        Object objM708constructorimpl;
        try {
            this.f6799a.i(context, dVar);
            objM708constructorimpl = Result.m708constructorimpl(m.f33901a);
        } catch (Throwable th) {
            objM708constructorimpl = Result.m708constructorimpl(f.a(th));
        }
        Throwable thM711exceptionOrNullimpl = Result.m711exceptionOrNullimpl(objM708constructorimpl);
        if (thM711exceptionOrNullimpl != null) {
            Log.w("SafeTrackAdapter", "track preInit failed: " + thM711exceptionOrNullimpl.getMessage());
        }
    }

    @Override // Y9.a
    public final void j(Context context, String eventName, LinkedHashMap linkedHashMap) {
        Object objM708constructorimpl;
        h.g(context, "context");
        h.g(eventName, "eventName");
        String strConcat = "trackEvent:".concat(eventName);
        try {
            this.f6799a.j(context, eventName, linkedHashMap);
            objM708constructorimpl = Result.m708constructorimpl(m.f33901a);
        } catch (Throwable th) {
            objM708constructorimpl = Result.m708constructorimpl(f.a(th));
        }
        Throwable thM711exceptionOrNullimpl = Result.m711exceptionOrNullimpl(objM708constructorimpl);
        if (thM711exceptionOrNullimpl != null) {
            Log.w("SafeTrackAdapter", "track " + strConcat + " failed: " + thM711exceptionOrNullimpl.getMessage());
        }
    }

    @Override // Y9.a
    public final void r(Context context, d dVar) {
        Object objM708constructorimpl;
        try {
            this.f6799a.r(context, dVar);
            objM708constructorimpl = Result.m708constructorimpl(m.f33901a);
        } catch (Throwable th) {
            objM708constructorimpl = Result.m708constructorimpl(f.a(th));
        }
        Throwable thM711exceptionOrNullimpl = Result.m711exceptionOrNullimpl(objM708constructorimpl);
        if (thM711exceptionOrNullimpl != null) {
            Log.w("SafeTrackAdapter", "track init failed: " + thM711exceptionOrNullimpl.getMessage());
        }
    }
}

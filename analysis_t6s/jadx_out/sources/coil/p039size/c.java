package coil.p039size;

import android.content.Context;
import android.util.DisplayMetrics;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class c implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f14446a;

    public c(Context context) {
        this.f14446a = context;
    }

    @Override // coil.p039size.g
    public final Object b(Continuation continuation) {
        DisplayMetrics displayMetrics = this.f14446a.getResources().getDisplayMetrics();
        a aVar = new a(Math.max(displayMetrics.widthPixels, displayMetrics.heightPixels));
        return new f(aVar, aVar);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof c) {
            return h.b(this.f14446a, ((c) obj).f14446a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f14446a.hashCode();
    }
}

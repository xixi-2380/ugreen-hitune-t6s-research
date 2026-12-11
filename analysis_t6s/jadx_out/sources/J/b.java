package J;

import android.view.KeyEvent;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final KeyEvent f2837a;

    public final boolean equals(Object obj) {
        if (obj instanceof b) {
            return h.b(this.f2837a, ((b) obj).f2837a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f2837a.hashCode();
    }

    public final String toString() {
        return "KeyEvent(nativeKeyEvent=" + this.f2837a + ')';
    }
}

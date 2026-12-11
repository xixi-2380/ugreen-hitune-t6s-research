package N1;

import android.text.TextUtils;
import androidx.appcompat.widget.d1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final p206q2.a f3512e = new p206q2.a(3);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f3513a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final e f3514b;
    public final String c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile byte[] f3515d;

    public f(String str, Object obj, e eVar) {
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("Must not be null or empty");
        }
        this.c = str;
        this.f3513a = obj;
        this.f3514b = eVar;
    }

    public static f a(Object obj, String str) {
        return new f(str, obj, f3512e);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof f) {
            return this.c.equals(((f) obj).c);
        }
        return false;
    }

    public final int hashCode() {
        return this.c.hashCode();
    }

    public final String toString() {
        return d1.p(this.c, "'}", new StringBuilder("Option{key='"));
    }
}

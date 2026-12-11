package Qa;

import android.os.Build;
import java.io.Serializable;
import kotlin.jvm.internal.h;
import p031c5.e;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final e f4319b = new e();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f4320a;

    static {
        String str = Build.DEVICE;
    }

    public b(String tag) {
        h.g(tag, "tag");
        this.f4320a = tag;
    }

    public static a a(b bVar, Serializable serializable) {
        return e.t(bVar.f4320a, 3, serializable, null);
    }

    public static void c(b bVar, Object obj) {
        e.t(bVar.f4320a, 4, obj, null);
    }

    public static void d(String str, b bVar) {
        e.t(bVar.f4320a, 2, str, null);
    }

    public static void e(String str, b bVar) {
        e.t(bVar.f4320a, 5, str, null);
    }

    public final a b(Serializable serializable, Throwable th) {
        return e.t(this.f4320a, 6, serializable, th);
    }
}

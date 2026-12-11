package androidx.compose.ui.platform;

import java.lang.reflect.Method;

/* JADX INFO: renamed from: androidx.compose.ui.platform.l0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0817l0 implements kotlin.coroutines.g, androidx.compose.ui.text.font.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ C0817l0 f11971a = new C0817l0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a1 f11972b = new a1();

    public static final boolean a() {
        Class cls = r.f11986v0;
        try {
            if (r.f11986v0 == null) {
                Class<?> cls2 = Class.forName("android.os.SystemProperties");
                r.f11986v0 = cls2;
                r.f11985b1 = cls2.getDeclaredMethod("getBoolean", String.class, Boolean.TYPE);
            }
            Method method = r.f11985b1;
            Object objInvoke = method != null ? method.invoke(null, "debug.layout", Boolean.FALSE) : null;
            Boolean bool = objInvoke instanceof Boolean ? (Boolean) objInvoke : null;
            if (bool != null) {
                return bool.booleanValue();
            }
            return false;
        } catch (Exception unused) {
            return false;
        }
    }
}

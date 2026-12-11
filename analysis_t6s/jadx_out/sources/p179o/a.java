package p179o;

import androidx.profileinstaller.b;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class a extends com.ugreen.unisdk.h6magic.custom.ota.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static volatile a f36199e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final b f36200f = new b(2);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final c f36201d = new c();

    public static a h0() {
        if (f36199e != null) {
            return f36199e;
        }
        synchronized (a.class) {
            try {
                if (f36199e == null) {
                    f36199e = new a();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return f36199e;
    }
}

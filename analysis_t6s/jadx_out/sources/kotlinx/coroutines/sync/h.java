package kotlinx.coroutines.sync;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final com.ugreen.unisdk.h6magic.custom.ota.e f35405b;
    public static final com.ugreen.unisdk.h6magic.custom.ota.e c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final com.ugreen.unisdk.h6magic.custom.ota.e f35406d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final com.ugreen.unisdk.h6magic.custom.ota.e f35407e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f35404a = kotlinx.coroutines.internal.a.k(100, 12, "kotlinx.coroutines.semaphore.maxSpinCycles");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f35408f = kotlinx.coroutines.internal.a.k(16, 12, "kotlinx.coroutines.semaphore.segmentSize");

    static {
        int i3 = 17;
        f35405b = new com.ugreen.unisdk.h6magic.custom.ota.e("PERMIT", i3);
        c = new com.ugreen.unisdk.h6magic.custom.ota.e("TAKEN", i3);
        f35406d = new com.ugreen.unisdk.h6magic.custom.ota.e("BROKEN", i3);
        f35407e = new com.ugreen.unisdk.h6magic.custom.ota.e("CANCELLED", i3);
    }
}

package kotlinx.coroutines.channels;

import com.baidu.location.LocationClientOption;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.InterfaceC2121j;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final k f35094a = new k(-1, null, null, 0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f35095b = kotlinx.coroutines.internal.a.k(32, 12, "kotlinx.coroutines.bufferedChannel.segmentSize");
    public static final int c = kotlinx.coroutines.internal.a.k(LocationClientOption.MIN_AUTO_NOTIFY_INTERVAL, 12, "kotlinx.coroutines.bufferedChannel.expandBufferCompletionWaitIterations");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final com.ugreen.unisdk.h6magic.custom.ota.e f35096d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final com.ugreen.unisdk.h6magic.custom.ota.e f35097e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final com.ugreen.unisdk.h6magic.custom.ota.e f35098f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final com.ugreen.unisdk.h6magic.custom.ota.e f35099g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final com.ugreen.unisdk.h6magic.custom.ota.e f35100h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final com.ugreen.unisdk.h6magic.custom.ota.e f35101i;
    public static final com.ugreen.unisdk.h6magic.custom.ota.e j;
    public static final com.ugreen.unisdk.h6magic.custom.ota.e k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final com.ugreen.unisdk.h6magic.custom.ota.e f35102l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final com.ugreen.unisdk.h6magic.custom.ota.e f35103m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final com.ugreen.unisdk.h6magic.custom.ota.e f35104n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final com.ugreen.unisdk.h6magic.custom.ota.e f35105o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final com.ugreen.unisdk.h6magic.custom.ota.e f35106p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final com.ugreen.unisdk.h6magic.custom.ota.e f35107q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final com.ugreen.unisdk.h6magic.custom.ota.e f35108r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final com.ugreen.unisdk.h6magic.custom.ota.e f35109s;

    static {
        int i3 = 17;
        f35096d = new com.ugreen.unisdk.h6magic.custom.ota.e("BUFFERED", i3);
        f35097e = new com.ugreen.unisdk.h6magic.custom.ota.e("SHOULD_BUFFER", i3);
        f35098f = new com.ugreen.unisdk.h6magic.custom.ota.e("S_RESUMING_BY_RCV", i3);
        f35099g = new com.ugreen.unisdk.h6magic.custom.ota.e("RESUMING_BY_EB", i3);
        f35100h = new com.ugreen.unisdk.h6magic.custom.ota.e("POISONED", i3);
        f35101i = new com.ugreen.unisdk.h6magic.custom.ota.e("DONE_RCV", i3);
        j = new com.ugreen.unisdk.h6magic.custom.ota.e("INTERRUPTED_SEND", i3);
        k = new com.ugreen.unisdk.h6magic.custom.ota.e("INTERRUPTED_RCV", i3);
        f35102l = new com.ugreen.unisdk.h6magic.custom.ota.e("CHANNEL_CLOSED", i3);
        f35103m = new com.ugreen.unisdk.h6magic.custom.ota.e("SUSPEND", i3);
        f35104n = new com.ugreen.unisdk.h6magic.custom.ota.e("SUSPEND_NO_WAITER", i3);
        f35105o = new com.ugreen.unisdk.h6magic.custom.ota.e("FAILED", i3);
        f35106p = new com.ugreen.unisdk.h6magic.custom.ota.e("NO_RECEIVE_RESULT", i3);
        f35107q = new com.ugreen.unisdk.h6magic.custom.ota.e("CLOSE_HANDLER_CLOSED", i3);
        f35108r = new com.ugreen.unisdk.h6magic.custom.ota.e("CLOSE_HANDLER_INVOKED", i3);
        f35109s = new com.ugreen.unisdk.h6magic.custom.ota.e("NO_CLOSE_CAUSE", i3);
    }

    public static final boolean a(InterfaceC2121j interfaceC2121j, Object obj, Function1 function1) {
        com.ugreen.unisdk.h6magic.custom.ota.e eVarE = interfaceC2121j.e(function1, obj);
        if (eVarE == null) {
            return false;
        }
        interfaceC2121j.u(eVarE);
        return true;
    }
}

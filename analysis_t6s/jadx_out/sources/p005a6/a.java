package p005a6;

import androidx.appcompat.widget.d1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f7353b = new a("CONNECTION_STATE");
    public static final a c = new a("SERVICE_DISCOVERY");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f7354d = new a("CHARACTERISTIC_READ");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f7355e = new a("CHARACTERISTIC_WRITE");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final a f7356f = new a("CHARACTERISTIC_LONG_WRITE");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final a f7357g = new a("DESCRIPTOR_READ");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final a f7358h = new a("DESCRIPTOR_WRITE");

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final a f7359i = new a("READ_RSSI");
    public static final a j = new a("ON_MTU_CHANGED");
    public static final a k = new a("CONNECTION_PRIORITY_CHANGE");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f7360a;

    public a(String str) {
        this.f7360a = str;
    }

    public final String toString() {
        return d1.p(this.f7360a, "'}", new StringBuilder("BleGattOperation{description='"));
    }
}

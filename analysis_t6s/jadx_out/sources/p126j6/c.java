package p126j6;

import com.polidea.rxandroidble3.scan.IsConnectable;
import com.polidea.rxandroidble3.scan.ScanCallbackType;
import e6.b;
import p019b6.d;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f33455a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f33456b;
    public final long c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ScanCallbackType f33457d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final b f33458e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final IsConnectable f33459f;

    public c(d dVar, int i3, long j, ScanCallbackType scanCallbackType, b bVar, IsConnectable isConnectable) {
        this.f33455a = dVar;
        this.f33456b = i3;
        this.c = j;
        this.f33457d = scanCallbackType;
        this.f33458e = bVar;
        this.f33459f = isConnectable;
    }

    public final String toString() {
        return "ScanResult{bleDevice=" + this.f33455a + ", rssi=" + this.f33456b + ", timestampNanos=" + this.c + ", callbackType=" + this.f33457d + ", scanRecord=" + b.a(this.f33458e.getBytes()) + ", isConnectable=" + this.f33459f + '}';
    }
}

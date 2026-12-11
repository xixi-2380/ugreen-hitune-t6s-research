package p128ja;

import android.bluetooth.BluetoothProfile;
import p051dc.a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class f implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f33516a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BluetoothProfile f33517b;
    public final /* synthetic */ String c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f33518d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ a f33519e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f33520f;

    public /* synthetic */ f(BluetoothProfile bluetoothProfile, String str, int i3, a aVar, long j, int i10) {
        this.f33516a = i10;
        this.f33517b = bluetoothProfile;
        this.c = str;
        this.f33518d = i3;
        this.f33519e = aVar;
        this.f33520f = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f33516a) {
            case 0:
                k.f(this.f33517b, this.c, this.f33518d, this.f33519e, this.f33520f);
                break;
            default:
                k.f(this.f33517b, this.c, this.f33518d, this.f33519e, this.f33520f);
                break;
        }
    }
}

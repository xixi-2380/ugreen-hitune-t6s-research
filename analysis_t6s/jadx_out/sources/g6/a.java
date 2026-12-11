package g6;

import android.bluetooth.le.ScanSettings;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f30594a;

    public a(int i3) {
        this.f30594a = i3;
    }

    public final ScanSettings a(p126j6.d dVar) {
        ScanSettings.Builder builder = new ScanSettings.Builder();
        int i3 = this.f30594a;
        if (i3 >= 23) {
            builder.setCallbackType(dVar.f33461b).setMatchMode(dVar.f33462d).setNumOfMatches(dVar.f33463e);
            if (i3 >= 26) {
                builder.setLegacy(dVar.f33464f);
            }
        }
        return builder.setReportDelay(dVar.c).setScanMode(dVar.f33460a).build();
    }
}

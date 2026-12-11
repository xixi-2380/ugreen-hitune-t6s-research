package N3;

import C4.G;
import android.media.AudioAttributes;

/* JADX INFO: renamed from: N3.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class C0237b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final C0237b f3579b = new C0237b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public AudioAttributes f3580a;

    public final AudioAttributes a() {
        if (this.f3580a == null) {
            AudioAttributes.Builder usage = new AudioAttributes.Builder().setContentType(0).setFlags(0).setUsage(1);
            if (G.f575a >= 29) {
                usage.setAllowedCapturePolicy(1);
            }
            this.f3580a = usage.build();
        }
        return this.f3580a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C0237b.class != obj.getClass()) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return 15699889;
    }
}

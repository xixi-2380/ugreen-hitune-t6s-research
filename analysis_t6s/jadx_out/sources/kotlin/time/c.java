package kotlin.time;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class c {
    public static Instant a(int i3, long j) {
        long j2 = i3;
        long j3 = j2 / 1000000000;
        if ((j2 ^ 1000000000) < 0 && j3 * 1000000000 != j2) {
            j3--;
        }
        long j9 = j + j3;
        if ((j ^ j9) < 0 && (j3 ^ j) >= 0) {
            if (j > 0) {
                Instant.Companion.getClass();
                return Instant.MAX;
            }
            Instant.Companion.getClass();
            return Instant.MIN;
        }
        if (j9 < -31557014167219200L) {
            return Instant.MIN;
        }
        if (j9 > 31556889864403199L) {
            return Instant.MAX;
        }
        long j10 = j2 % 1000000000;
        return new Instant(j9, (int) (j10 + ((((j10 ^ 1000000000) & ((-j10) | j10)) >> 63) & 1000000000)));
    }
}

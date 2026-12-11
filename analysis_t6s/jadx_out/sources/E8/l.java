package E8;

import java.util.Calendar;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class l extends p100h8.a {
    @Override // p100h8.a
    public final p149l8.a d() {
        return null;
    }

    @Override // p100h8.a
    public final p149l8.a f() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        Calendar calendar = Calendar.getInstance();
        if (jCurrentTimeMillis == 0) {
            jCurrentTimeMillis = System.currentTimeMillis();
        }
        calendar.setTimeInMillis(jCurrentTimeMillis);
        int i3 = calendar.get(1) - 2000;
        int i10 = calendar.get(2) + 1;
        int i11 = calendar.get(5);
        int i12 = calendar.get(11);
        int i13 = calendar.get(12);
        return new p149l8.a((byte) 2, (byte) 1, new byte[]{(byte) ((i3 << 2) | (i10 >> 2)), (byte) ((i10 << 6) | (i11 << 1) | (i12 >> 4)), (byte) ((i12 << 4) | (i13 >> 2)), (byte) (calendar.get(13) | (i13 << 6))});
    }
}

package B4;

import android.os.SystemClock;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p f259a;

    public final void a(int i3) {
        p pVar = this.f259a;
        synchronized (pVar) {
            int i10 = pVar.f275i;
            if (i10 == 0 || pVar.f271e) {
                if (i10 == i3) {
                    return;
                }
                pVar.f275i = i3;
                if (i3 != 1 && i3 != 0 && i3 != 8) {
                    pVar.f276l = pVar.a(i3);
                    pVar.f270d.getClass();
                    long jElapsedRealtime = SystemClock.elapsedRealtime();
                    pVar.b(pVar.f272f > 0 ? (int) (jElapsedRealtime - pVar.f273g) : 0, pVar.f274h, pVar.f276l);
                    pVar.f273g = jElapsedRealtime;
                    pVar.f274h = 0L;
                    pVar.k = 0L;
                    pVar.j = 0L;
                    C4.y yVar = pVar.c;
                    yVar.f653b.clear();
                    yVar.f654d = -1;
                    yVar.f655e = 0;
                    yVar.f656f = 0;
                }
            }
        }
    }
}

package B4;

import C4.AbstractC0166a;
import C4.G;
import android.os.SystemClock;
import com.google.common.collect.ImmutableListMultimap;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class g implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f235a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f236b = new ArrayList(1);
    public int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public m f237d;

    public g(boolean z10) {
        this.f235a = z10;
    }

    @Override // B4.l
    public final void b(D d10) {
        d10.getClass();
        ArrayList arrayList = this.f236b;
        if (arrayList.contains(d10)) {
            return;
        }
        arrayList.add(d10);
        this.c++;
    }

    public final void k(int i3) {
        boolean z10;
        m mVar = this.f237d;
        int i10 = G.f575a;
        for (int i11 = 0; i11 < this.c; i11++) {
            D d10 = (D) this.f236b.get(i11);
            boolean z11 = this.f235a;
            p pVar = (p) d10;
            synchronized (pVar) {
                ImmutableListMultimap immutableListMultimap = p.f260n;
                if (z11) {
                    int i12 = mVar.f252g;
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (z10) {
                    pVar.f274h += (long) i3;
                }
            }
        }
    }

    public final void l() {
        boolean z10;
        m mVar = this.f237d;
        int i3 = G.f575a;
        for (int i10 = 0; i10 < this.c; i10++) {
            D d10 = (D) this.f236b.get(i10);
            boolean z11 = this.f235a;
            p pVar = (p) d10;
            synchronized (pVar) {
                try {
                    ImmutableListMultimap immutableListMultimap = p.f260n;
                    if (z11) {
                        int i11 = mVar.f252g;
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (z10) {
                        AbstractC0166a.i(pVar.f272f > 0);
                        pVar.f270d.getClass();
                        long jElapsedRealtime = SystemClock.elapsedRealtime();
                        int i12 = (int) (jElapsedRealtime - pVar.f273g);
                        pVar.j += (long) i12;
                        long j = pVar.k;
                        long j2 = pVar.f274h;
                        pVar.k = j + j2;
                        if (i12 > 0) {
                            pVar.c.a((j2 * 8000.0f) / i12, (int) Math.sqrt(j2));
                            if (pVar.j >= 2000 || pVar.k >= 524288) {
                                pVar.f276l = (long) pVar.c.b();
                            }
                            pVar.b(i12, pVar.f274h, pVar.f276l);
                            pVar.f273g = jElapsedRealtime;
                            pVar.f274h = 0L;
                        }
                        pVar.f272f--;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        this.f237d = null;
    }

    public final void n() {
        for (int i3 = 0; i3 < this.c; i3++) {
            ((D) this.f236b.get(i3)).getClass();
        }
    }

    public final void p(m mVar) {
        boolean z10;
        this.f237d = mVar;
        for (int i3 = 0; i3 < this.c; i3++) {
            D d10 = (D) this.f236b.get(i3);
            boolean z11 = this.f235a;
            p pVar = (p) d10;
            synchronized (pVar) {
                try {
                    ImmutableListMultimap immutableListMultimap = p.f260n;
                    if (z11) {
                        int i10 = mVar.f252g;
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (z10) {
                        if (pVar.f272f == 0) {
                            pVar.f270d.getClass();
                            pVar.f273g = SystemClock.elapsedRealtime();
                        }
                        pVar.f272f++;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }
}

package androidx.compose.foundation.text;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class L {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public X1.b f9220a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public X1.b f9221b;
    public int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Long f9222d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f9223e;

    /* JADX WARN: Code duplicated, block: B:34:0x0071  */
    public final void a(androidx.compose.ui.text.input.w wVar) {
        X1.b bVar;
        androidx.compose.ui.text.input.w wVar2;
        this.f9223e = false;
        X1.b bVar2 = this.f9220a;
        if (kotlin.jvm.internal.h.b(wVar, bVar2 != null ? (androidx.compose.ui.text.input.w) bVar2.c : null)) {
            return;
        }
        String str = wVar.f12344a.f12237a;
        X1.b bVar3 = this.f9220a;
        if (kotlin.jvm.internal.h.b(str, (bVar3 == null || (wVar2 = (androidx.compose.ui.text.input.w) bVar3.c) == null) ? null : wVar2.f12344a.f12237a)) {
            X1.b bVar4 = this.f9220a;
            if (bVar4 == null) {
                return;
            }
            bVar4.c = wVar;
            return;
        }
        this.f9220a = new X1.b(10, this.f9220a, wVar);
        this.f9221b = null;
        int length = wVar.f12344a.f12237a.length() + this.c;
        this.c = length;
        if (length > 100000) {
            X1.b bVar5 = this.f9220a;
            if ((bVar5 != null ? (X1.b) bVar5.f5600b : null) == null) {
                return;
            }
            while (true) {
                if (bVar5 == null) {
                    bVar = null;
                } else {
                    X1.b bVar6 = (X1.b) bVar5.f5600b;
                    if (bVar6 != null) {
                        bVar = (X1.b) bVar6.f5600b;
                    } else {
                        bVar = null;
                    }
                }
                if (bVar == null) {
                    break;
                } else {
                    bVar5 = (X1.b) bVar5.f5600b;
                }
            }
            if (bVar5 == null) {
                return;
            }
            bVar5.f5600b = null;
        }
    }
}

package androidx.p011lifecycle;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class I {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final O f13157a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f13158b;
    public int c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ J f13159d;

    public I(J j, O o3) {
        this.f13159d = j;
        this.f13157a = o3;
    }

    public final void b(boolean z10) {
        if (z10 == this.f13158b) {
            return;
        }
        this.f13158b = z10;
        int i3 = z10 ? 1 : -1;
        J j = this.f13159d;
        int i10 = j.c;
        j.c = i3 + i10;
        if (!j.f13162d) {
            j.f13162d = true;
            while (true) {
                try {
                    int i11 = j.c;
                    if (i10 == i11) {
                        break;
                    } else {
                        i10 = i11;
                    }
                } catch (Throwable th) {
                    j.f13162d = false;
                    throw th;
                }
            }
            j.f13162d = false;
        }
        if (this.f13158b) {
            j.c(this);
        }
    }

    public boolean f(C c) {
        return false;
    }

    public abstract boolean g();

    public void e() {
    }
}

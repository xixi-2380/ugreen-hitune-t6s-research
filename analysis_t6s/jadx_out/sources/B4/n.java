package B4;

import C4.G;
import com.iflytek.sparkchain.utils.DataUtil;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class n {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f255d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f256e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f253a = true;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f254b = DataUtil.SIZE_64K;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f257f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public C0161a[] f258g = new C0161a[100];
    public final C0161a[] c = new C0161a[1];

    public final synchronized void a(C0161a[] c0161aArr) {
        try {
            int i3 = this.f257f;
            int length = c0161aArr.length + i3;
            C0161a[] c0161aArr2 = this.f258g;
            if (length >= c0161aArr2.length) {
                this.f258g = (C0161a[]) Arrays.copyOf(c0161aArr2, Math.max(c0161aArr2.length * 2, i3 + c0161aArr.length));
            }
            for (C0161a c0161a : c0161aArr) {
                C0161a[] c0161aArr3 = this.f258g;
                int i10 = this.f257f;
                this.f257f = i10 + 1;
                c0161aArr3[i10] = c0161a;
            }
            this.f256e -= c0161aArr.length;
            notifyAll();
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void b(int i3) {
        boolean z10 = i3 < this.f255d;
        this.f255d = i3;
        if (z10) {
            c();
        }
    }

    public final synchronized void c() {
        int iMax = Math.max(0, G.e(this.f255d, this.f254b) - this.f256e);
        int i3 = this.f257f;
        if (iMax >= i3) {
            return;
        }
        Arrays.fill(this.f258g, iMax, i3, (Object) null);
        this.f257f = iMax;
    }
}

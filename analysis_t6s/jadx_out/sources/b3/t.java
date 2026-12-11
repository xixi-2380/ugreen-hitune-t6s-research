package b3;

import android.util.SparseIntArray;
import com.iflytek.sparkchain.utils.DataUtil;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final u f13830a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final s f13831b;
    public final u c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final w2.c f13832d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final u f13833e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final s f13834f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final u f13835g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final s f13836h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f13837i;
    public final int j;

    public t(com.facebook.imagepipeline.cache.g gVar) {
        p058e3.a.s();
        this.f13830a = j.a();
        this.f13831b = s.o();
        int i3 = k.f13823a;
        int i10 = i3 * 4194304;
        SparseIntArray sparseIntArray = new SparseIntArray();
        for (int i11 = 131072; i11 <= 4194304; i11 *= 2) {
            sparseIntArray.put(i11, i3);
        }
        this.c = new u(4194304, i10, sparseIntArray, k.f13823a);
        this.f13832d = w2.c.r();
        SparseIntArray sparseIntArray2 = new SparseIntArray();
        sparseIntArray2.put(1024, 5);
        sparseIntArray2.put(2048, 5);
        sparseIntArray2.put(4096, 5);
        sparseIntArray2.put(8192, 5);
        sparseIntArray2.put(16384, 5);
        sparseIntArray2.put(32768, 5);
        sparseIntArray2.put(DataUtil.SIZE_64K, 5);
        sparseIntArray2.put(131072, 5);
        sparseIntArray2.put(262144, 2);
        sparseIntArray2.put(524288, 2);
        sparseIntArray2.put(1048576, 2);
        int iMin = (int) Math.min(Runtime.getRuntime().maxMemory(), 2147483647L);
        int i12 = iMin < 16777216 ? 3145728 : iMin < 33554432 ? 6291456 : 12582912;
        int iMin2 = (int) Math.min(Runtime.getRuntime().maxMemory(), 2147483647L);
        this.f13833e = new u(i12, iMin2 < 16777216 ? iMin2 / 2 : (iMin2 / 4) * 3, sparseIntArray2, -1);
        this.f13834f = s.o();
        SparseIntArray sparseIntArray3 = new SparseIntArray();
        sparseIntArray3.put(16384, 5);
        this.f13835g = new u(81920, 1048576, sparseIntArray3, -1);
        this.f13836h = s.o();
        this.f13837i = "legacy";
        this.j = 4194304;
        p058e3.a.s();
    }
}

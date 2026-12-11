package b3;

import android.util.SparseIntArray;
import com.facebook.imagepipeline.memory.BasePool$InvalidSizeException;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class n extends b {
    public final int[] j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(w2.b memoryTrimmableRegistry, u poolParams, s poolStatsTracker) {
        super(memoryTrimmableRegistry, poolParams, poolStatsTracker);
        kotlin.jvm.internal.h.g(memoryTrimmableRegistry, "memoryTrimmableRegistry");
        kotlin.jvm.internal.h.g(poolParams, "poolParams");
        kotlin.jvm.internal.h.g(poolStatsTracker, "poolStatsTracker");
        SparseIntArray sparseIntArray = poolParams.c;
        if (sparseIntArray != null) {
            this.j = new int[sparseIntArray.size()];
            int size = sparseIntArray.size();
            for (int i3 = 0; i3 < size; i3++) {
                this.j[i3] = sparseIntArray.keyAt(i3);
            }
        } else {
            this.j = new int[0];
        }
        this.f13801b.getClass();
        this.f13807i.getClass();
    }

    @Override // b3.b
    public final Object a(int i3) {
        return new byte[i3];
    }

    @Override // b3.b
    public final void c(Object obj) {
        byte[] value = (byte[]) obj;
        kotlin.jvm.internal.h.g(value, "value");
    }

    @Override // b3.b
    public final int e(int i3) {
        if (i3 <= 0) {
            throw new BasePool$InvalidSizeException(Integer.valueOf(i3));
        }
        for (int i10 : this.j) {
            if (i10 >= i3) {
                return i10;
            }
        }
        return i3;
    }

    @Override // b3.b
    public final int f(Object obj) {
        byte[] value = (byte[]) obj;
        kotlin.jvm.internal.h.g(value, "value");
        return value.length;
    }

    @Override // b3.b
    public final int g(int i3) {
        return i3;
    }
}

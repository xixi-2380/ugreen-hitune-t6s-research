package b3;

import android.util.SparseIntArray;
import com.facebook.imagepipeline.memory.BasePool$InvalidSizeException;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class p extends b {
    public final int[] j;

    public p(w2.b bVar, u uVar, v vVar) {
        super(bVar, uVar, vVar);
        SparseIntArray sparseIntArray = uVar.c;
        sparseIntArray.getClass();
        this.j = new int[sparseIntArray.size()];
        int i3 = 0;
        while (true) {
            int[] iArr = this.j;
            if (i3 >= iArr.length) {
                this.f13801b.getClass();
                this.f13807i.getClass();
                return;
            } else {
                iArr[i3] = sparseIntArray.keyAt(i3);
                i3++;
            }
        }
    }

    @Override // b3.b
    public final void c(Object obj) {
        o oVar = (o) obj;
        oVar.getClass();
        oVar.close();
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
        o oVar = (o) obj;
        oVar.getClass();
        return oVar.a();
    }

    @Override // b3.b
    public final boolean j(Object obj) {
        o oVar = (o) obj;
        oVar.getClass();
        return !oVar.isClosed();
    }

    @Override // b3.b
    public final int g(int i3) {
        return i3;
    }
}

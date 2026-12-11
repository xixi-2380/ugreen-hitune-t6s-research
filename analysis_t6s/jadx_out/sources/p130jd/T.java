package p130jd;

import com.realsil.sdk.bbpro.params.Mmi;
import java.io.IOException;
import org.bouncycastle.util.h;
import p082g1.a;

/* JADX INFO: loaded from: classes5.dex */
public final class T extends C1915j {
    public final byte[] A() {
        byte[] bArr = this.f33674a;
        if (bArr[bArr.length - 1] == 90) {
            if (!w()) {
                byte[] bArr2 = new byte[bArr.length + 4];
                System.arraycopy(bArr, 0, bArr2, 0, bArr.length - 1);
                System.arraycopy(h.b("0000Z"), 0, bArr2, bArr.length - 1, 5);
                return bArr2;
            }
            if (!x()) {
                byte[] bArr3 = new byte[bArr.length + 2];
                System.arraycopy(bArr, 0, bArr3, 0, bArr.length - 1);
                System.arraycopy(h.b("00Z"), 0, bArr3, bArr.length - 1, 3);
                return bArr3;
            }
            if (v()) {
                int length = bArr.length - 2;
                while (length > 0 && bArr[length] == 48) {
                    length--;
                }
                if (bArr[length] == 46) {
                    byte[] bArr4 = new byte[length + 1];
                    System.arraycopy(bArr, 0, bArr4, 0, length);
                    bArr4[length] = Mmi.AU_MMI_DEV_FACTORY_RESET_BY_SPP;
                    return bArr4;
                }
                byte[] bArr5 = new byte[length + 2];
                int i3 = length + 1;
                System.arraycopy(bArr, 0, bArr5, 0, i3);
                bArr5[i3] = Mmi.AU_MMI_DEV_FACTORY_RESET_BY_SPP;
                return bArr5;
            }
        }
        return bArr;
    }

    @Override // p130jd.C1915j, p130jd.AbstractC1924t
    public final void i(a aVar, boolean z10) throws IOException {
        aVar.p(24, A(), z10);
    }

    @Override // p130jd.C1915j, p130jd.AbstractC1924t
    public final int n(boolean z10) {
        return a.i(A().length, z10);
    }

    @Override // p130jd.C1915j, p130jd.AbstractC1924t
    public final AbstractC1924t q() {
        return this;
    }

    @Override // p130jd.C1915j, p130jd.AbstractC1924t
    public final AbstractC1924t r() {
        return this;
    }
}

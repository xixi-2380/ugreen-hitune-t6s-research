package Fd;

import org.bouncycastle.util.d;
import org.bouncycastle.util.h;

/* JADX INFO: loaded from: classes5.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f2086a = 0;

    static {
        byte[] bArrB = h.b("expand 16-byte kexpand 32-byte k");
        int[] iArr = new int[8];
        int i3 = 0;
        for (int i10 = 0; i10 < 8; i10++) {
            iArr[i10] = d.p(i3, bArrB);
            i3 += 4;
        }
        h.b("expand 32-byte k");
        h.b("expand 16-byte k");
    }
}

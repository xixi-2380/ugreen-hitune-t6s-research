package p094h1;

import androidx.media3.common.d;
import com.doubaosdk.doubaoagentsdk.callback.IBtDataUploadCallback;
import java.util.HashMap;
import p144l1.b;
import p169n2.a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class c {
    public static c j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public IBtDataUploadCallback f30752a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public b f30753b;
    public b c;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Ba.c f30757g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public b f30759i;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f30754d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f30755e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final HashMap f30756f = new HashMap();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final HashMap f30758h = new HashMap();

    public static c a() {
        if (j == null) {
            synchronized (c.class) {
                try {
                    if (j == null) {
                        j = new c();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return j;
    }

    public static void b(c cVar, byte[] bArr) {
        byte[] bArr2 = new byte[2];
        byte[] bArr3 = new byte[1];
        byte[] bArr4 = new byte[4];
        byte[] bArr5 = new byte[4];
        System.arraycopy(bArr, 2, bArr2, 0, 2);
        System.arraycopy(bArr, 4, new byte[1], 0, 1);
        System.arraycopy(bArr, 5, bArr3, 0, 1);
        System.arraycopy(bArr, 6, bArr4, 0, 4);
        System.arraycopy(bArr, 10, new byte[1], 0, 1);
        System.arraycopy(bArr, 11, bArr5, 0, 4);
        int iV = p078fc.b.v(bArr4);
        int iV2 = p078fc.b.v(bArr3);
        int iV3 = p078fc.b.v(bArr2);
        cVar.f30755e = p078fc.b.v(bArr5);
        int i3 = iV2 / 4;
        f.a().f30773l = i3;
        a.a().f30747o = i3;
        StringBuilder sbL = d.l(iV3, iV, "222--mtu=", "--cacheSize=", "--interval=");
        sbL.append(iV2);
        sbL.append("--deviceCache=");
        sbL.append(cVar.f30755e);
        a.b("BtMsgReceiverHandler", sbL.toString());
        a aVarA = a.a();
        aVarA.getClass();
        F0.a.c(iV3, "BleMsgManager setMsgMtu---", "BleMsgManager");
        if (iV3 > 515) {
            iV3 = 515;
        }
        aVarA.j = iV3;
        f.a().j = aVarA.j;
    }
}

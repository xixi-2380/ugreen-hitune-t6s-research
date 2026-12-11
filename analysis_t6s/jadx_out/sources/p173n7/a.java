package p173n7;

import F6.b;
import Z6.k;
import android.hardware.usb.UsbManager;
import android.text.TextUtils;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class a extends V6.a {

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public UsbManager f36114Z;

    public final void O() {
        int i3 = u().f6724d;
        int iC = u().c();
        P6.a aVar = (P6.a) this.w.get(iC);
        this.x = aVar;
        if (aVar != null) {
            u().i(this.x, t().f6708i);
        }
        int i10 = iC + 1;
        if (i10 < i3) {
            this.f5347y = (P6.a) this.w.get(i10);
            this.f5348z = i10;
        } else {
            this.f5347y = null;
            this.f5348z = -1;
        }
    }

    @Override // V6.a
    public void y() {
        super.y();
        this.f5316M = new k(this.f5330d);
        if (this.f36114Z == null) {
            UsbManager usbManager = (UsbManager) this.c.getSystemService("usb");
            this.f36114Z = usbManager;
            if (usbManager == null) {
                b.k("Unable to initialize mUsbManager.");
            }
        }
    }

    @Override // V6.a
    public final int z() {
        int iZ = super.z();
        if (iZ != 0) {
            return iZ;
        }
        if (!TextUtils.isEmpty(this.f5310G)) {
            return 0;
        }
        if (!this.f5328a) {
            b.k("invalid address: ");
            return 4112;
        }
        b.k("invalid address: " + this.f5310G);
        return 4112;
    }
}

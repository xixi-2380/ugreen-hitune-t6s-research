package Z3;

import C4.w;
import N3.AbstractC0236a;
import com.aliyun.alink.linksdk.alcs.api.utils.AlcsConstUtils;
import com.baidu.location.LocationClientOption;
import com.google.android.exoplayer2.C1154x;
import com.google.android.exoplayer2.C1155y;
import com.realsil.sdk.bbpro.params.Mmi;
import java.util.ArrayList;
import java.util.Arrays;
import okio.Utf8;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class i extends j {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final byte[] f6527o = {79, 112, Mmi.AU_MMI_RWS_BUNDLE_PAIRING, Mmi.AU_MMI_RWS_DISCONNECT, 72, Mmi.AU_MMI_AUDIO_PASS_THROUGH, Mmi.AU_MMI_AUDIO_EQ_PREVIOUS, Mmi.AU_MMI_AUDIO_EFFECT_PREVIOUS};

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f6528n;

    @Override // Z3.j
    public final long b(w wVar) {
        int i3;
        int i10;
        byte[] bArr = wVar.f646b;
        byte b10 = bArr[0];
        int i11 = b10 & 255;
        int i12 = b10 & 3;
        if (i12 != 0) {
            i3 = 2;
            if (i12 != 1 && i12 != 2) {
                i3 = bArr[1] & Utf8.REPLACEMENT_BYTE;
            }
        } else {
            i3 = 1;
        }
        int i13 = i11 >> 3;
        int i14 = i13 & 3;
        if (i13 >= 16) {
            i10 = 2500 << i14;
        } else if (i13 >= 12) {
            i10 = LocationClientOption.MIN_AUTO_NOTIFY_INTERVAL << (i13 & 1);
        } else {
            i10 = i14 == 3 ? AlcsConstUtils.HEARTBEAT_DEFAULT_TIME : LocationClientOption.MIN_AUTO_NOTIFY_INTERVAL << i14;
        }
        return (((long) this.f6536i) * (((long) i3) * ((long) i10))) / 1000000;
    }

    @Override // Z3.j
    public final boolean c(w wVar, long j, X1.b bVar) {
        if (this.f6528n) {
            ((C1155y) bVar.f5600b).getClass();
            boolean z10 = wVar.f() == 1332770163;
            wVar.A(0);
            return z10;
        }
        byte[] bArrCopyOf = Arrays.copyOf(wVar.f646b, wVar.f647d);
        int i3 = bArrCopyOf[9] & 255;
        ArrayList arrayListA = AbstractC0236a.a(bArrCopyOf);
        C1154x c1154x = new C1154x();
        c1154x.k = "audio/opus";
        c1154x.x = i3;
        c1154x.f20953y = com.realsil.sdk.bbpro.equalizer.e.FS_48K;
        c1154x.f20943m = arrayListA;
        bVar.f5600b = new C1155y(c1154x);
        this.f6528n = true;
        return true;
    }

    @Override // Z3.j
    public final void d(boolean z10) {
        super.d(z10);
        if (z10) {
            this.f6528n = false;
        }
    }
}

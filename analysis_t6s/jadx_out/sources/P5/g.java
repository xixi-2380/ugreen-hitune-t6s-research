package P5;

import android.hardware.Camera;
import android.os.Handler;
import android.util.Log;
import com.aliyun.alink.linksdk.alcs.coap.resources.LinkFormat;
import com.journeyapps.barcodescanner.r;
import com.journeyapps.barcodescanner.s;
import com.ugreen.iot.R;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class g implements Camera.PreviewCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public org.bouncycastle.jcajce.util.a f4053a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public r f4054b;
    public final /* synthetic */ h c;

    public g(h hVar) {
        this.c = hVar;
    }

    @Override // android.hardware.Camera.PreviewCallback
    public final void onPreviewFrame(byte[] bArr, Camera camera) {
        r rVar = this.f4054b;
        org.bouncycastle.jcajce.util.a aVar = this.f4053a;
        if (rVar == null || aVar == null) {
            Log.d(LinkFormat.HOST, "Got preview callback, but no handler or resolution available");
            if (aVar != null) {
                new Exception("No resolution available");
                aVar.K();
                return;
            }
            return;
        }
        try {
            if (bArr == null) {
                throw new NullPointerException("No preview data received");
            }
            s sVar = new s(rVar.f23670a, rVar.f23671b, camera.getParameters().getPreviewFormat(), this.c.k, bArr);
            if (this.c.f4057b.facing == 1) {
                sVar.f23675e = true;
            }
            synchronized (((L8.a) aVar.f36565b).f3210h) {
                try {
                    L8.a aVar2 = (L8.a) aVar.f36565b;
                    if (aVar2.f3204a) {
                        ((Handler) aVar2.f3206d).obtainMessage(R.id.zxing_decode, sVar).sendToTarget();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (RuntimeException e10) {
            Log.e(LinkFormat.HOST, "Camera preview failed", e10);
            aVar.K();
        }
    }
}

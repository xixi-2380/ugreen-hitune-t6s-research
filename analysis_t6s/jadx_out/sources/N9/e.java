package N9;

import android.graphics.Point;
import android.hardware.Camera;
import android.os.Handler;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class e implements Camera.PreviewCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final K.c f3820a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Handler f3821b;
    public int c;

    public e(K.c cVar) {
        this.f3820a = cVar;
    }

    @Override // android.hardware.Camera.PreviewCallback
    public final void onPreviewFrame(byte[] bArr, Camera camera) {
        Point point = (Point) this.f3820a.f3027e;
        Handler handler = this.f3821b;
        if (point == null || handler == null) {
            return;
        }
        handler.obtainMessage(this.c, point.x, point.y, bArr).sendToTarget();
        this.f3821b = null;
    }
}

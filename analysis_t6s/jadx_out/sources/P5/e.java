package P5;

import C4.u;
import android.graphics.SurfaceTexture;
import android.hardware.Camera;
import android.os.Handler;
import android.os.HandlerThread;
import android.util.Log;
import android.view.SurfaceHolder;
import com.alibaba.fastjson.asm.Opcodes;
import com.journeyapps.barcodescanner.r;
import com.ugreen.iot.R;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class e implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4041a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ f f4042b;

    public /* synthetic */ e(f fVar, int i3) {
        this.f4041a = i3;
        this.f4042b = fVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        r rVar = null;
        switch (this.f4041a) {
            case 0:
                f fVar = this.f4042b;
                try {
                    Log.d("f", "Opening camera");
                    fVar.c.c();
                    return;
                } catch (Exception e10) {
                    Handler handler = fVar.f4046d;
                    if (handler != null) {
                        handler.obtainMessage(R.id.zxing_camera_error, e10).sendToTarget();
                    }
                    Log.e("f", "Failed to open camera", e10);
                    return;
                }
            case 1:
                f fVar2 = this.f4042b;
                h hVar = fVar2.c;
                try {
                    Log.d("f", "Configuring camera");
                    hVar.b();
                    Handler handler2 = fVar2.f4046d;
                    if (handler2 != null) {
                        r rVar2 = hVar.j;
                        if (rVar2 != null) {
                            int i3 = hVar.k;
                            if (i3 == -1) {
                                throw new IllegalStateException("Rotation not calculated yet. Call configure() first.");
                            }
                            rVar = i3 % Opcodes.GETFIELD != 0 ? new r(rVar2.f23671b, rVar2.f23670a) : rVar2;
                        }
                        handler2.obtainMessage(R.id.zxing_prewiew_size_ready, rVar).sendToTarget();
                        return;
                    }
                    return;
                } catch (Exception e11) {
                    Handler handler3 = fVar2.f4046d;
                    if (handler3 != null) {
                        handler3.obtainMessage(R.id.zxing_camera_error, e11).sendToTarget();
                    }
                    Log.e("f", "Failed to configure camera", e11);
                    return;
                }
            case 2:
                f fVar3 = this.f4042b;
                h hVar2 = fVar3.c;
                try {
                    Log.d("f", "Starting preview");
                    A3.a aVar = fVar3.f4045b;
                    Camera camera = hVar2.f4056a;
                    SurfaceHolder surfaceHolder = (SurfaceHolder) aVar.f49b;
                    if (surfaceHolder != null) {
                        camera.setPreviewDisplay(surfaceHolder);
                    } else {
                        camera.setPreviewTexture((SurfaceTexture) aVar.c);
                    }
                    hVar2.f();
                    return;
                } catch (Exception e12) {
                    Handler handler4 = fVar3.f4046d;
                    if (handler4 != null) {
                        handler4.obtainMessage(R.id.zxing_camera_error, e12).sendToTarget();
                    }
                    Log.e("f", "Failed to start preview", e12);
                    return;
                }
            default:
                try {
                    Log.d("f", "Closing camera");
                    h hVar3 = this.f4042b.c;
                    c cVar = hVar3.c;
                    if (cVar != null) {
                        cVar.c();
                        hVar3.c = null;
                    }
                    if (hVar3.f4058d != null) {
                        hVar3.f4058d = null;
                    }
                    Camera camera2 = hVar3.f4056a;
                    if (camera2 != null && hVar3.f4059e) {
                        camera2.stopPreview();
                        hVar3.f4064l.f4053a = null;
                        hVar3.f4059e = false;
                    }
                    h hVar4 = this.f4042b.c;
                    Camera camera3 = hVar4.f4056a;
                    if (camera3 != null) {
                        camera3.release();
                        hVar4.f4056a = null;
                    }
                    break;
                } catch (Exception e13) {
                    Log.e("f", "Failed to close camera", e13);
                }
                f fVar4 = this.f4042b;
                fVar4.f4049g = true;
                fVar4.f4046d.sendEmptyMessage(R.id.zxing_camera_closed);
                u uVar = this.f4042b.f4044a;
                synchronized (uVar.f639d) {
                    int i10 = uVar.c - 1;
                    uVar.c = i10;
                    if (i10 == 0) {
                        synchronized (uVar.f639d) {
                            ((HandlerThread) uVar.f640e).quit();
                            uVar.f640e = null;
                            uVar.f638b = null;
                        }
                    }
                    break;
                }
                return;
        }
    }
}

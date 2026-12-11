package N9;

import C4.D;
import android.app.Application;
import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.hardware.Camera;
import android.util.Log;
import android.view.SurfaceHolder;
import com.aliyun.alink.linksdk.alcs.coap.resources.LinkFormat;
import com.facebook.react.uimanager.ViewProps;
import com.ugreen.iot.R;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f3811a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final K.c f3812b;
    public D c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public b f3813d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Rect f3814e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Rect f3815f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f3816g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f3817h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f3818i = -1;
    public int j;
    public int k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final e f3819l;

    public d(Application application) {
        this.f3811a = application;
        K.c cVar = new K.c(application);
        this.f3812b = cVar;
        this.f3819l = new e(cVar);
    }

    public final synchronized Rect a() {
        try {
            if (this.f3814e == null) {
                if (this.c == null) {
                    return null;
                }
                Point point = (Point) this.f3812b.f3026d;
                if (point == null) {
                    return null;
                }
                int i3 = (point.x * 5) / 8;
                int iMin = 1080;
                int iMin2 = i3 < 1080 ? 1080 : Math.min(i3, 3840);
                int i10 = (point.y * 5) / 8;
                if (i10 >= 1080) {
                    iMin = Math.min(i10, 2160);
                }
                int i11 = (point.x - iMin2) / 2;
                int i12 = ((point.y - iMin) / 5) * 2;
                this.f3814e = new Rect(i11, i12, iMin2 + i11, iMin + i12);
            }
            return this.f3814e;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized Rect b() {
        if (this.f3815f == null) {
            Rect rectA = a();
            if (rectA == null) {
                return null;
            }
            Rect rect = new Rect(rectA);
            K.c cVar = this.f3812b;
            Point point = (Point) cVar.f3027e;
            Point point2 = (Point) cVar.f3026d;
            if (point != null && point2 != null) {
                int i3 = rect.left;
                int i10 = point.y;
                int i11 = point2.x;
                rect.left = (i3 * i10) / i11;
                rect.right = (rect.right * i10) / i11;
                int i12 = rect.top;
                int i13 = point.x;
                int i14 = point2.y;
                rect.top = (i12 * i13) / i14;
                rect.bottom = (rect.bottom * i13) / i14;
                this.f3815f = rect;
            }
            return null;
        }
        return this.f3815f;
    }

    public final synchronized void c(SurfaceHolder surfaceHolder) {
        int i3;
        try {
            D dI = this.c;
            if (dI == null) {
                dI = com.bumptech.glide.c.I(this.f3818i);
                if (dI == null) {
                    throw new IOException("Camera.open() failed to return object from driver");
                }
                this.c = dI;
            }
            if (!this.f3816g) {
                this.f3816g = true;
                this.f3812b.d(dI);
                int i10 = this.j;
                if (i10 > 0 && (i3 = this.k) > 0) {
                    e(i10, i3);
                    this.j = 0;
                    this.k = 0;
                }
            }
            Camera camera = (Camera) dI.f568d;
            Camera.Parameters parameters = camera.getParameters();
            String strFlatten = parameters == null ? null : parameters.flatten();
            try {
                this.f3812b.e(dI, false);
            } catch (RuntimeException unused) {
                Log.w(LinkFormat.DOMAIN, "Camera rejected parameters. Setting only minimal safe-mode parameters");
                Log.i(LinkFormat.DOMAIN, "Resetting to saved camera params: " + strFlatten);
                if (strFlatten != null) {
                    Camera.Parameters parameters2 = camera.getParameters();
                    parameters2.unflatten(strFlatten);
                    try {
                        camera.setParameters(parameters2);
                        this.f3812b.e(dI, true);
                    } catch (RuntimeException unused2) {
                        Log.w(LinkFormat.DOMAIN, "Camera rejected even safe-mode parameters! No configuration");
                    }
                }
            }
            camera.setPreviewDisplay(surfaceHolder);
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void d(com.ugreen.qrcode.decoding.e eVar) {
        D d10 = this.c;
        if (d10 != null && this.f3817h) {
            e eVar2 = this.f3819l;
            eVar2.f3821b = eVar;
            eVar2.c = R.id.decode;
            ((Camera) d10.f568d).setOneShotPreviewCallback(eVar2);
        }
    }

    public final synchronized void e(int i3, int i10) {
        try {
            if (this.f3816g) {
                Point point = (Point) this.f3812b.f3026d;
                int i11 = point.x;
                if (i3 > i11) {
                    i3 = i11;
                }
                int i12 = point.y;
                if (i10 > i12) {
                    i10 = i12;
                }
                int i13 = (i11 - i3) / 2;
                int i14 = (i12 - i10) / 2;
                this.f3814e = new Rect(i13, i14, i3 + i13, i10 + i14);
                Log.d(LinkFormat.DOMAIN, "Calculated manual framing rect: " + this.f3814e);
                this.f3815f = null;
            } else {
                this.j = i3;
                this.k = i10;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0026  */
    public final synchronized void f(boolean z10) {
        boolean z11;
        try {
            D d10 = this.c;
            if (d10 != null) {
                Camera.Parameters parameters = ((Camera) d10.f568d).getParameters();
                boolean z12 = true;
                if (parameters != null) {
                    String flashMode = parameters.getFlashMode();
                    if (ViewProps.ON.equals(flashMode) || "torch".equals(flashMode)) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                } else {
                    z11 = false;
                }
                if (z10 != z11) {
                    b bVar = this.f3813d;
                    if (bVar == null) {
                        z12 = false;
                    }
                    if (z12) {
                        bVar.c();
                        this.f3813d = null;
                    }
                    K.c cVar = this.f3812b;
                    Camera camera = (Camera) d10.f568d;
                    Camera.Parameters parameters2 = camera.getParameters();
                    cVar.c(parameters2, z10, false);
                    camera.setParameters(parameters2);
                    if (z12) {
                        b bVar2 = new b(this.f3811a, (Camera) d10.f568d);
                        this.f3813d = bVar2;
                        bVar2.b();
                    }
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}

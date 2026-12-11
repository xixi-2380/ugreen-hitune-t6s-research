package P5;

import android.content.Context;
import android.hardware.Camera;
import android.os.Build;
import android.os.Handler;
import android.util.Log;
import com.alibaba.fastjson.asm.Opcodes;
import com.aliyun.alink.linksdk.alcs.coap.resources.LinkFormat;
import com.facebook.react.uimanager.ViewProps;
import com.journeyapps.barcodescanner.camera.CameraSettings$FocusMode;
import com.journeyapps.barcodescanner.r;
import com.realsil.sdk.dfu.DfuException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import okhttp3.internal.CommonHttpUrl;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class h {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ int f4055m = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Camera f4056a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Camera.CameraInfo f4057b;
    public c c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public p158m5.a f4058d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f4059e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f4060f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public B5.b f4062h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public r f4063i;
    public r j;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public i f4061g = new i();
    public int k = -1;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final g f4064l = new g(this);

    public h(Context context) {
    }

    public final int a() {
        int i3 = this.f4062h.f319a;
        int i10 = 0;
        if (i3 != 0) {
            if (i3 == 1) {
                i10 = 90;
            } else if (i3 == 2) {
                i10 = Opcodes.GETFIELD;
            } else if (i3 == 3) {
                i10 = DfuException.ERROR_READ_DEVICE_INFO_ERROR;
            }
        }
        Camera.CameraInfo cameraInfo = this.f4057b;
        int i11 = cameraInfo.facing == 1 ? (360 - ((cameraInfo.orientation + i10) % 360)) % 360 : ((cameraInfo.orientation - i10) + 360) % 360;
        Log.i(LinkFormat.HOST, "Camera Display Orientation: " + i11);
        return i11;
    }

    public final void b() {
        if (this.f4056a == null) {
            throw new RuntimeException("Camera not open");
        }
        try {
            int iA = a();
            this.k = iA;
            this.f4056a.setDisplayOrientation(iA);
        } catch (Exception unused) {
            Log.w(LinkFormat.HOST, "Failed to set rotation.");
        }
        try {
            d(false);
        } catch (Exception unused2) {
            try {
                d(true);
            } catch (Exception unused3) {
                Log.w(LinkFormat.HOST, "Camera rejected even safe-mode parameters! No configuration");
            }
        }
        Camera.Size previewSize = this.f4056a.getParameters().getPreviewSize();
        if (previewSize == null) {
            this.j = this.f4063i;
        } else {
            this.j = new r(previewSize.width, previewSize.height);
        }
        this.f4064l.f4054b = this.j;
    }

    public final void c() {
        int iL = p058e3.a.l(this.f4061g.f4065a);
        Camera cameraOpen = iL == -1 ? null : Camera.open(iL);
        this.f4056a = cameraOpen;
        if (cameraOpen == null) {
            throw new RuntimeException("Failed to open camera");
        }
        int iL2 = p058e3.a.l(this.f4061g.f4065a);
        Camera.CameraInfo cameraInfo = new Camera.CameraInfo();
        this.f4057b = cameraInfo;
        Camera.getCameraInfo(iL2, cameraInfo);
    }

    public final void d(boolean z10) {
        String strA;
        String string;
        Camera.Parameters parameters = this.f4056a.getParameters();
        String str = this.f4060f;
        if (str == null) {
            this.f4060f = parameters.flatten();
        } else {
            parameters.unflatten(str);
        }
        if (parameters == null) {
            Log.w(LinkFormat.HOST, "Device error: no camera parameters are available. Proceeding without configuration.");
            return;
        }
        Log.i(LinkFormat.HOST, "Initial camera parameters: " + parameters.flatten());
        if (z10) {
            Log.w(LinkFormat.HOST, "In camera config safe mode -- most settings will not be honored");
        }
        CameraSettings$FocusMode cameraSettings$FocusMode = this.f4061g.f4066b;
        int i3 = p172n5.a.f36113a;
        List<String> supportedFocusModes = parameters.getSupportedFocusModes();
        int[] iArr = null;
        if (z10 || cameraSettings$FocusMode == CameraSettings$FocusMode.AUTO) {
            strA = p172n5.a.a("focus mode", supportedFocusModes, "auto");
        } else if (cameraSettings$FocusMode == CameraSettings$FocusMode.CONTINUOUS) {
            strA = p172n5.a.a("focus mode", supportedFocusModes, "continuous-picture", "continuous-video", "auto");
        } else if (cameraSettings$FocusMode == CameraSettings$FocusMode.INFINITY) {
            strA = p172n5.a.a("focus mode", supportedFocusModes, "infinity");
        } else {
            strA = cameraSettings$FocusMode == CameraSettings$FocusMode.MACRO ? p172n5.a.a("focus mode", supportedFocusModes, "macro") : null;
        }
        if (!z10 && strA == null) {
            strA = p172n5.a.a("focus mode", supportedFocusModes, "macro", "edof");
        }
        if (strA != null) {
            if (strA.equals(parameters.getFocusMode())) {
                Log.i("CameraConfiguration", "Focus mode already set to ".concat(strA));
            } else {
                parameters.setFocusMode(strA);
            }
        }
        if (!z10) {
            p172n5.a.b(parameters, false);
            this.f4061g.getClass();
            this.f4061g.getClass();
            this.f4061g.getClass();
        }
        List<Camera.Size> supportedPreviewSizes = parameters.getSupportedPreviewSizes();
        ArrayList arrayList = new ArrayList();
        if (supportedPreviewSizes == null) {
            Camera.Size previewSize = parameters.getPreviewSize();
            if (previewSize != null) {
                arrayList.add(new r(previewSize.width, previewSize.height));
            }
        } else {
            for (Camera.Size size : supportedPreviewSizes) {
                arrayList.add(new r(size.width, size.height));
            }
        }
        if (arrayList.size() == 0) {
            this.f4063i = null;
        } else {
            B5.b bVar = this.f4062h;
            int i10 = this.k;
            if (i10 == -1) {
                throw new IllegalStateException("Rotation not calculated yet. Call configure() first.");
            }
            boolean z11 = i10 % Opcodes.GETFIELD != 0;
            r rVar = (r) bVar.f320b;
            if (rVar == null) {
                rVar = null;
            } else if (z11) {
                rVar = new r(rVar.f23671b, rVar.f23670a);
            }
            l lVar = (l) bVar.c;
            lVar.getClass();
            if (rVar != null) {
                Collections.sort(arrayList, new k(lVar, rVar));
            }
            Log.i("l", "Viewfinder size: " + rVar);
            Log.i("l", "Preview in order of preference: " + arrayList);
            r rVar2 = (r) arrayList.get(0);
            this.f4063i = rVar2;
            parameters.setPreviewSize(rVar2.f23670a, rVar2.f23671b);
        }
        if (Build.DEVICE.equals("glass-1")) {
            List<int[]> supportedPreviewFpsRange = parameters.getSupportedPreviewFpsRange();
            StringBuilder sb2 = new StringBuilder("Supported FPS ranges: ");
            if (supportedPreviewFpsRange == null || supportedPreviewFpsRange.isEmpty()) {
                string = CommonHttpUrl.PATH_SEGMENT_ENCODE_SET_URI;
            } else {
                StringBuilder sb3 = new StringBuilder("[");
                Iterator<int[]> it = supportedPreviewFpsRange.iterator();
                while (it.hasNext()) {
                    sb3.append(Arrays.toString(it.next()));
                    if (it.hasNext()) {
                        sb3.append(", ");
                    }
                }
                sb3.append(']');
                string = sb3.toString();
            }
            sb2.append(string);
            Log.i("CameraConfiguration", sb2.toString());
            if (supportedPreviewFpsRange != null && !supportedPreviewFpsRange.isEmpty()) {
                for (int[] iArr2 : supportedPreviewFpsRange) {
                    int i11 = iArr2[0];
                    int i12 = iArr2[1];
                    if (i11 >= 10000 && i12 <= 20000) {
                        iArr = iArr2;
                        break;
                    }
                }
                if (iArr == null) {
                    Log.i("CameraConfiguration", "No suitable FPS range?");
                } else {
                    int[] iArr3 = new int[2];
                    parameters.getPreviewFpsRange(iArr3);
                    if (Arrays.equals(iArr3, iArr)) {
                        Log.i("CameraConfiguration", "FPS range already set to " + Arrays.toString(iArr));
                    } else {
                        Log.i("CameraConfiguration", "Setting FPS range to " + Arrays.toString(iArr));
                        parameters.setPreviewFpsRange(iArr[0], iArr[1]);
                    }
                }
            }
        }
        Log.i(LinkFormat.HOST, "Final camera parameters: " + parameters.flatten());
        this.f4056a.setParameters(parameters);
    }

    public final void e(boolean z10) {
        String flashMode;
        Camera camera = this.f4056a;
        if (camera != null) {
            try {
                Camera.Parameters parameters = camera.getParameters();
                if (z10 != ((parameters == null || (flashMode = parameters.getFlashMode()) == null || (!ViewProps.ON.equals(flashMode) && !"torch".equals(flashMode))) ? false : true)) {
                    c cVar = this.c;
                    if (cVar != null) {
                        cVar.c();
                    }
                    Camera.Parameters parameters2 = this.f4056a.getParameters();
                    p172n5.a.b(parameters2, z10);
                    this.f4061g.getClass();
                    this.f4056a.setParameters(parameters2);
                    c cVar2 = this.c;
                    if (cVar2 != null) {
                        cVar2.f4034a = false;
                        cVar2.b();
                    }
                }
            } catch (RuntimeException e10) {
                Log.e(LinkFormat.HOST, "Failed to set torch", e10);
            }
        }
    }

    public final void f() {
        Camera camera = this.f4056a;
        if (camera == null || this.f4059e) {
            return;
        }
        camera.startPreview();
        this.f4059e = true;
        this.c = new c(this.f4056a, this.f4061g);
        i iVar = this.f4061g;
        p158m5.a aVar = new p158m5.a();
        aVar.f35862a = this;
        aVar.f35863b = new Handler();
        this.f4058d = aVar;
        iVar.getClass();
    }
}

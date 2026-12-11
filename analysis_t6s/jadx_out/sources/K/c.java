package K;

import C4.D;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Point;
import android.graphics.Rect;
import android.hardware.Camera;
import android.preference.PreferenceManager;
import android.util.Log;
import android.view.Display;
import android.view.WindowManager;
import androidx.compose.runtime.C0682i0;
import androidx.compose.ui.input.pointer.util.VelocityTracker1D$Strategy;
import com.alibaba.fastjson.asm.Opcodes;
import com.facebook.react.uimanager.ViewProps;
import com.realsil.sdk.dfu.DfuException;
import com.ugreen.qrcode.camera.FrontLightMode;
import com.ugreen.qrcode.camera.open.CameraFacing;
import com.yalantis.ucrop.view.CropImageView;
import java.util.Collections;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import p167n.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f3024a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f3025b;
    public final Object c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f3026d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f3027e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f3028f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Object f3029g;

    public c(Context context) {
        this.c = context;
    }

    public void a(float f10, long j) {
        int i3 = (this.f3025b + 1) % 20;
        this.f3025b = i3;
        a[] aVarArr = (a[]) this.f3026d;
        C0682i0 c0682i0 = e.f3033a;
        a aVar = aVarArr[i3];
        if (aVar != null) {
            aVar.f3021a = j;
            aVar.f3022b = f10;
        } else {
            a aVar2 = new a();
            aVar2.f3021a = j;
            aVar2.f3022b = f10;
            aVarArr[i3] = aVar2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0082  */
    public float b(float f10) {
        float f11;
        float[] fArr;
        char c;
        float fSignum;
        float f12 = f10;
        float f13 = CropImageView.DEFAULT_ASPECT_RATIO;
        if (f12 <= CropImageView.DEFAULT_ASPECT_RATIO) {
            throw new IllegalStateException(("maximumVelocity should be a positive value. You specified=" + f12).toString());
        }
        float[] fArr2 = (float[]) this.f3027e;
        float[] fArr3 = (float[]) this.f3028f;
        int i3 = this.f3025b;
        a[] aVarArr = (a[]) this.f3026d;
        a aVar = aVarArr[i3];
        if (aVar == null) {
            f11 = 0.0f;
        } else {
            a aVar2 = aVar;
            int i10 = 0;
            while (true) {
                a aVar3 = aVarArr[i3];
                if (aVar3 == null) {
                    f11 = f13;
                    fArr = fArr2;
                    c = 0;
                    break;
                }
                long j = aVar.f3021a;
                f11 = f13;
                fArr = fArr2;
                long j2 = aVar3.f3021a;
                float f14 = j - j2;
                c = 0;
                float fAbs = Math.abs(j2 - aVar2.f3021a);
                if (f14 > 100.0f || fAbs > 40.0f) {
                    break;
                }
                fArr[i10] = aVar3.f3022b;
                fArr3[i10] = -f14;
                if (i3 == 0) {
                    i3 = 20;
                }
                i3--;
                i10++;
                if (i10 >= 20) {
                    break;
                }
                aVar2 = aVar3;
                f13 = f11;
                fArr2 = fArr;
            }
            if (i10 >= this.f3024a) {
                int i11 = b.f3023a[((VelocityTracker1D$Strategy) this.c).ordinal()];
                if (i11 == 1) {
                    float[] fArr4 = fArr;
                    C0682i0 c0682i0 = e.f3033a;
                    if (i10 < 2) {
                        fSignum = f11;
                    } else if (i10 == 2) {
                        float f15 = fArr3[c];
                        float f16 = fArr3[1];
                        if (f15 == f16) {
                            fSignum = f11;
                        } else {
                            fSignum = (fArr4[c] - fArr4[1]) / (f15 - f16);
                        }
                    } else {
                        int i12 = i10 - 1;
                        float fAbs2 = f11;
                        for (int i13 = i12; i13 > 0; i13--) {
                            int i14 = i13 - 1;
                            if (fArr3[i13] != fArr3[i14]) {
                                float fSignum2 = Math.signum(fAbs2) * ((float) Math.sqrt(Math.abs(fAbs2) * 2));
                                float f17 = (fArr4[i13] - fArr4[i14]) / (fArr3[i13] - fArr3[i14]);
                                fAbs2 += Math.abs(f17) * (f17 - fSignum2);
                                if (i13 == i12) {
                                    fAbs2 *= 0.5f;
                                }
                            }
                        }
                        fSignum = Math.signum(fAbs2) * ((float) Math.sqrt(Math.abs(fAbs2) * 2));
                    }
                } else {
                    if (i11 != 2) {
                        throw new NoWhenBranchMatchedException();
                    }
                    try {
                        float[] fArr5 = (float[]) this.f3029g;
                        e.c(fArr3, fArr, i10, fArr5);
                        fSignum = fArr5[1];
                    } catch (IllegalArgumentException unused) {
                        fSignum = f11;
                    }
                }
                f13 = fSignum * 1000;
            } else {
                f13 = f11;
            }
        }
        if (f13 == f11) {
            return f11;
        }
        if (f13 <= f11) {
            f12 = -f12;
            if (f13 >= f12) {
                return f13;
            }
        } else if (f13 <= f12) {
            f12 = f13;
        }
        return f12;
    }

    public void c(Camera.Parameters parameters, boolean z10, boolean z11) {
        int i3 = N9.c.f3810a;
        List<String> supportedFlashModes = parameters.getSupportedFlashModes();
        String strB = z10 ? N9.c.b("flash mode", supportedFlashModes, "torch", ViewProps.ON) : N9.c.b("flash mode", supportedFlashModes, "off");
        if (strB != null) {
            if (strB.equals(parameters.getFlashMode())) {
                Log.i("CameraConfiguration", "Flash mode already set to ".concat(strB));
            } else {
                Log.i("CameraConfiguration", "Setting flash mode to ".concat(strB));
                parameters.setFlashMode(strB);
            }
        }
        SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences((Context) this.c);
        if (z11 || defaultSharedPreferences.getBoolean("preferences_disable_exposure", true)) {
            return;
        }
        int minExposureCompensation = parameters.getMinExposureCompensation();
        int maxExposureCompensation = parameters.getMaxExposureCompensation();
        float exposureCompensationStep = parameters.getExposureCompensationStep();
        if (minExposureCompensation != 0 || maxExposureCompensation != 0) {
            float f10 = CropImageView.DEFAULT_ASPECT_RATIO;
            if (exposureCompensationStep > CropImageView.DEFAULT_ASPECT_RATIO) {
                if (!z10) {
                    f10 = 1.5f;
                }
                int iRound = Math.round(f10 / exposureCompensationStep);
                float f11 = exposureCompensationStep * iRound;
                int iMax = Math.max(Math.min(iRound, maxExposureCompensation), minExposureCompensation);
                if (parameters.getExposureCompensation() == iMax) {
                    Log.i("CameraConfiguration", "Exposure compensation already set to " + iMax + " / " + f11);
                    return;
                }
                Log.i("CameraConfiguration", "Setting exposure compensation to " + iMax + " / " + f11);
                parameters.setExposureCompensation(iMax);
                return;
            }
        }
        Log.i("CameraConfiguration", "Camera does not support exposure compensation");
    }

    public void d(D d10) {
        int i3;
        Camera camera = (Camera) d10.f568d;
        CameraFacing cameraFacing = (CameraFacing) d10.f569e;
        Camera.Parameters parameters = camera.getParameters();
        Display defaultDisplay = ((WindowManager) ((Context) this.c).getSystemService("window")).getDefaultDisplay();
        int rotation = defaultDisplay.getRotation();
        if (rotation == 0) {
            i3 = 0;
        } else if (rotation == 1) {
            i3 = 90;
        } else if (rotation == 2) {
            i3 = Opcodes.GETFIELD;
        } else if (rotation == 3) {
            i3 = DfuException.ERROR_READ_DEVICE_INFO_ERROR;
        } else {
            if (rotation % 90 != 0) {
                throw new IllegalArgumentException(B.b(rotation, "Bad rotation: "));
            }
            i3 = (rotation + 360) % 360;
        }
        Log.i("CameraConfiguration", "Display at: " + i3);
        int i10 = d10.c;
        Log.i("CameraConfiguration", "Camera at: " + i10);
        CameraFacing cameraFacing2 = CameraFacing.FRONT;
        if (cameraFacing == cameraFacing2) {
            i10 = (360 - i10) % 360;
            Log.i("CameraConfiguration", "Front camera overriden to: " + i10);
        }
        this.f3025b = ((i10 + 360) - i3) % 360;
        Log.i("CameraConfiguration", "Final display orientation: " + this.f3025b);
        if (cameraFacing == cameraFacing2) {
            Log.i("CameraConfiguration", "Compensating rotation for front camera");
            this.f3024a = (360 - this.f3025b) % 360;
        } else {
            this.f3024a = this.f3025b;
        }
        Log.i("CameraConfiguration", "Clockwise rotation from display to camera: " + this.f3024a);
        Point point = new Point();
        defaultDisplay.getSize(point);
        this.f3026d = point;
        Log.i("CameraConfiguration", "Screen resolution in current orientation: " + ((Point) this.f3026d));
        this.f3027e = N9.c.a(parameters, (Point) this.f3026d);
        Log.i("CameraConfiguration", "Camera resolution: " + ((Point) this.f3027e));
        this.f3028f = N9.c.a(parameters, (Point) this.f3026d);
        Log.i("CameraConfiguration", "Best available preview size: " + ((Point) this.f3028f));
        Point point2 = (Point) this.f3026d;
        boolean z10 = point2.x < point2.y;
        Point point3 = (Point) this.f3028f;
        if (z10 == (point3.x < point3.y)) {
            this.f3029g = point3;
        } else {
            Point point4 = (Point) this.f3028f;
            this.f3029g = new Point(point4.y, point4.x);
        }
        Log.i("CameraConfiguration", "Preview size on screen: " + ((Point) this.f3029g));
    }

    public void e(D d10, boolean z10) {
        String strB;
        Camera camera = (Camera) d10.f568d;
        Camera.Parameters parameters = camera.getParameters();
        if (parameters == null) {
            Log.w("CameraConfiguration", "Device error: no camera parameters are available. Proceeding without configuration.");
            return;
        }
        Log.i("CameraConfiguration", "Initial camera parameters: " + parameters.flatten());
        if (z10) {
            Log.w("CameraConfiguration", "In camera config safe mode -- most settings will not be honored");
        }
        SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences((Context) this.c);
        c(parameters, FrontLightMode.readPref(defaultSharedPreferences) == FrontLightMode.ON, z10);
        boolean z11 = defaultSharedPreferences.getBoolean("preferences_auto_focus", true);
        boolean z12 = defaultSharedPreferences.getBoolean("preferences_disable_continuous_focus", false);
        int i3 = N9.c.f3810a;
        List<String> supportedFocusModes = parameters.getSupportedFocusModes();
        if (z11) {
            strB = (z10 || z12) ? N9.c.b("focus mode", supportedFocusModes, "auto") : N9.c.b("focus mode", supportedFocusModes, "continuous-picture", "continuous-video", "auto");
        } else {
            strB = null;
        }
        if (!z10 && strB == null) {
            strB = N9.c.b("focus mode", supportedFocusModes, "macro", "edof");
        }
        if (strB != null) {
            if (strB.equals(parameters.getFocusMode())) {
                Log.i("CameraConfiguration", "Focus mode already set to ".concat(strB));
            } else {
                parameters.setFocusMode(strB);
            }
        }
        if (!z10) {
            if (defaultSharedPreferences.getBoolean("preferences_invert_scan", false)) {
                if ("negative".equals(parameters.getColorEffect())) {
                    Log.i("CameraConfiguration", "Negative effect already set");
                } else {
                    String strB2 = N9.c.b("color effect", parameters.getSupportedColorEffects(), "negative");
                    if (strB2 != null) {
                        parameters.setColorEffect(strB2);
                    }
                }
            }
            if (!defaultSharedPreferences.getBoolean("preferences_disable_barcode_scene_mode", true)) {
                if ("barcode".equals(parameters.getSceneMode())) {
                    Log.i("CameraConfiguration", "Barcode scene mode already set");
                } else {
                    String strB3 = N9.c.b("scene mode", parameters.getSupportedSceneModes(), "barcode");
                    if (strB3 != null) {
                        parameters.setSceneMode(strB3);
                    }
                }
            }
            if (!defaultSharedPreferences.getBoolean("preferences_disable_metering", true)) {
                if (!parameters.isVideoStabilizationSupported()) {
                    Log.i("CameraConfiguration", "This device does not support video stabilization");
                } else if (parameters.getVideoStabilization()) {
                    Log.i("CameraConfiguration", "Video stabilization already enabled");
                } else {
                    Log.i("CameraConfiguration", "Enabling video stabilization...");
                    parameters.setVideoStabilization(true);
                }
                if (parameters.getMaxNumFocusAreas() > 0) {
                    Log.i("CameraConfiguration", "Old focus areas: " + N9.c.c(parameters.getFocusAreas()));
                    List<Camera.Area> listSingletonList = Collections.singletonList(new Camera.Area(new Rect(-400, -400, 400, 400), 1));
                    Log.i("CameraConfiguration", "Setting focus area to : " + N9.c.c(listSingletonList));
                    parameters.setFocusAreas(listSingletonList);
                } else {
                    Log.i("CameraConfiguration", "Device does not support focus areas");
                }
                if (parameters.getMaxNumMeteringAreas() > 0) {
                    Log.i("CameraConfiguration", "Old metering areas: " + parameters.getMeteringAreas());
                    List<Camera.Area> listSingletonList2 = Collections.singletonList(new Camera.Area(new Rect(-400, -400, 400, 400), 1));
                    Log.i("CameraConfiguration", "Setting metering area to : " + N9.c.c(listSingletonList2));
                    parameters.setMeteringAreas(listSingletonList2);
                } else {
                    Log.i("CameraConfiguration", "Device does not support metering areas");
                }
            }
            parameters.setRecordingHint(true);
        }
        Point point = (Point) this.f3028f;
        parameters.setPreviewSize(point.x, point.y);
        camera.setParameters(parameters);
        camera.setDisplayOrientation(90);
        Camera.Size previewSize = camera.getParameters().getPreviewSize();
        if (previewSize != null) {
            Point point2 = (Point) this.f3028f;
            if (point2.x == previewSize.width && point2.y == previewSize.height) {
                return;
            }
            Log.w("CameraConfiguration", "Camera said it supported preview size " + ((Point) this.f3028f).x + 'x' + ((Point) this.f3028f).y + ", but after setting it, preview size is " + previewSize.width + 'x' + previewSize.height);
            Point point3 = (Point) this.f3028f;
            point3.x = previewSize.width;
            point3.y = previewSize.height;
        }
    }

    public c() {
        VelocityTracker1D$Strategy velocityTracker1D$Strategy = VelocityTracker1D$Strategy.Lsq2;
        this.c = velocityTracker1D$Strategy;
        int i3 = b.f3023a[velocityTracker1D$Strategy.ordinal()];
        int i10 = 2;
        if (i3 != 1) {
            if (i3 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            i10 = 3;
        }
        this.f3024a = i10;
        this.f3026d = new a[20];
        this.f3027e = new float[20];
        this.f3028f = new float[20];
        this.f3029g = new float[3];
    }
}

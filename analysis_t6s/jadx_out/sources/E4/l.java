package E4;

import B4.RunnableC0163c;
import C4.G;
import android.content.Context;
import android.graphics.SurfaceTexture;
import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.opengl.GLSurfaceView;
import android.os.Handler;
import android.os.Looper;
import android.view.Surface;
import android.view.View;
import android.view.WindowManager;
import com.quick.qt.analytics.pro.az;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class l extends GLSurfaceView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CopyOnWriteArrayList f1287a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final SensorManager f1288b;
    public final Sensor c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final e f1289d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Handler f1290e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final j f1291f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public SurfaceTexture f1292g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Surface f1293h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f1294i;
    public boolean j;
    public boolean k;

    public l(Context context) {
        super(context, null);
        this.f1287a = new CopyOnWriteArrayList();
        this.f1290e = new Handler(Looper.getMainLooper());
        Object systemService = context.getSystemService(az.ac);
        systemService.getClass();
        SensorManager sensorManager = (SensorManager) systemService;
        this.f1288b = sensorManager;
        Sensor defaultSensor = G.f575a >= 18 ? sensorManager.getDefaultSensor(15) : null;
        this.c = defaultSensor == null ? sensorManager.getDefaultSensor(11) : defaultSensor;
        j jVar = new j();
        this.f1291f = jVar;
        k kVar = new k(this, jVar);
        View.OnTouchListener mVar = new m(context, kVar);
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        windowManager.getClass();
        this.f1289d = new e(windowManager.getDefaultDisplay(), mVar, kVar);
        this.f1294i = true;
        setEGLContextClientVersion(2);
        setRenderer(kVar);
        setOnTouchListener(mVar);
    }

    public final void a() {
        boolean z10 = this.f1294i && this.j;
        Sensor sensor = this.c;
        if (sensor == null || z10 == this.k) {
            return;
        }
        e eVar = this.f1289d;
        SensorManager sensorManager = this.f1288b;
        if (z10) {
            sensorManager.registerListener(eVar, sensor, 0);
        } else {
            sensorManager.unregisterListener(eVar);
        }
        this.k = z10;
    }

    public a getCameraMotionListener() {
        return this.f1291f;
    }

    public D4.j getVideoFrameMetadataListener() {
        return this.f1291f;
    }

    public Surface getVideoSurface() {
        return this.f1293h;
    }

    @Override // android.opengl.GLSurfaceView, android.view.SurfaceView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f1290e.post(new RunnableC0163c(this, 1));
    }

    @Override // android.opengl.GLSurfaceView
    public final void onPause() {
        this.j = false;
        a();
        super.onPause();
    }

    @Override // android.opengl.GLSurfaceView
    public final void onResume() {
        super.onResume();
        this.j = true;
        a();
    }

    public void setDefaultStereoMode(int i3) {
        this.f1291f.k = i3;
    }

    public void setUseSensorRotation(boolean z10) {
        this.f1294i = z10;
        a();
    }
}

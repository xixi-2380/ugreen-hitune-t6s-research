package E4;

import C4.AbstractC0166a;
import C4.D;
import android.graphics.SurfaceTexture;
import android.opengl.GLES20;
import android.opengl.GLSurfaceView;
import android.opengl.Matrix;
import com.yalantis.ucrop.view.CropImageView;
import java.nio.Buffer;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class k implements GLSurfaceView.Renderer, d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j f1279a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float[] f1281d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float[] f1282e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float[] f1283f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f1284g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f1285h;
    public final /* synthetic */ l k;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float[] f1280b = new float[16];
    public final float[] c = new float[16];

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final float[] f1286i = new float[16];
    public final float[] j = new float[16];

    public k(l lVar, j jVar) {
        this.k = lVar;
        float[] fArr = new float[16];
        this.f1281d = fArr;
        float[] fArr2 = new float[16];
        this.f1282e = fArr2;
        float[] fArr3 = new float[16];
        this.f1283f = fArr3;
        this.f1279a = jVar;
        Matrix.setIdentityM(fArr, 0);
        Matrix.setIdentityM(fArr2, 0);
        Matrix.setIdentityM(fArr3, 0);
        this.f1285h = 3.1415927f;
    }

    @Override // E4.d
    public final synchronized void a(float f10, float[] fArr) {
        float[] fArr2 = this.f1281d;
        System.arraycopy(fArr, 0, fArr2, 0, fArr2.length);
        float f11 = -f10;
        this.f1285h = f11;
        Matrix.setRotateM(this.f1282e, 0, -this.f1284g, (float) Math.cos(f11), (float) Math.sin(this.f1285h), CropImageView.DEFAULT_ASPECT_RATIO);
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public final void onDrawFrame(GL10 gl10) {
        float[] fArr;
        Object objK;
        Object objK2;
        Object objK3;
        synchronized (this) {
            Matrix.multiplyMM(this.j, 0, this.f1281d, 0, this.f1283f, 0);
            Matrix.multiplyMM(this.f1286i, 0, this.f1282e, 0, this.j, 0);
        }
        Matrix.multiplyMM(this.c, 0, this.f1280b, 0, this.f1286i, 0);
        j jVar = this.f1279a;
        float[] fArr2 = this.c;
        GLES20.glClear(16384);
        AbstractC0166a.g();
        if (jVar.f1269a.compareAndSet(true, false)) {
            SurfaceTexture surfaceTexture = jVar.j;
            surfaceTexture.getClass();
            surfaceTexture.updateTexImage();
            AbstractC0166a.g();
            if (jVar.f1270b.compareAndSet(true, false)) {
                Matrix.setIdentityM(jVar.f1274g, 0);
            }
            long timestamp = jVar.j.getTimestamp();
            D d10 = jVar.f1272e;
            synchronized (d10) {
                objK = d10.k(timestamp, false);
            }
            Long l3 = (Long) objK;
            if (l3 != null) {
                c cVar = jVar.f1271d;
                float[] fArr3 = jVar.f1274g;
                long jLongValue = l3.longValue();
                D d11 = (D) cVar.f1247d;
                synchronized (d11) {
                    objK3 = d11.k(jLongValue, true);
                }
                float[] fArr4 = (float[]) objK3;
                if (fArr4 != null) {
                    float[] fArr5 = (float[]) cVar.c;
                    float f10 = fArr4[0];
                    float f11 = -fArr4[1];
                    float f12 = -fArr4[2];
                    float length = Matrix.length(f10, f11, f12);
                    if (length != CropImageView.DEFAULT_ASPECT_RATIO) {
                        Matrix.setRotateM(fArr5, 0, (float) Math.toDegrees(length), f10 / length, f11 / length, f12 / length);
                    } else {
                        Matrix.setIdentityM(fArr5, 0);
                    }
                    if (!cVar.f1245a) {
                        c.d((float[]) cVar.f1246b, (float[]) cVar.c);
                        cVar.f1245a = true;
                    }
                    Matrix.multiplyMM(fArr3, 0, (float[]) cVar.f1246b, 0, (float[]) cVar.c, 0);
                }
            }
            D d12 = jVar.f1273f;
            synchronized (d12) {
                objK2 = d12.k(timestamp, true);
            }
            g gVar = (g) objK2;
            if (gVar != null) {
                h hVar = jVar.c;
                hVar.getClass();
                if (h.a(gVar)) {
                    hVar.f1261a = gVar.c;
                    hVar.f1262b = new D(gVar.f1255a.f1254a[0]);
                    if (!gVar.f1257d) {
                        D d13 = gVar.f1256b.f1254a[0];
                        float[] fArr6 = (float[]) d13.f568d;
                        int length2 = fArr6.length;
                        float[] fArr7 = (float[]) d13.f569e;
                    }
                }
            }
        }
        Matrix.multiplyMM(jVar.f1275h, 0, fArr2, 0, jVar.f1274g, 0);
        h hVar2 = jVar.c;
        int i3 = jVar.f1276i;
        float[] fArr8 = jVar.f1275h;
        D d14 = hVar2.f1262b;
        if (d14 == null) {
            return;
        }
        GLES20.glUseProgram(hVar2.c);
        AbstractC0166a.g();
        GLES20.glEnableVertexAttribArray(hVar2.f1265f);
        GLES20.glEnableVertexAttribArray(hVar2.f1266g);
        AbstractC0166a.g();
        int i10 = hVar2.f1261a;
        if (i10 == 1) {
            fArr = h.f1259l;
        } else {
            fArr = i10 == 2 ? h.f1260m : h.k;
        }
        GLES20.glUniformMatrix3fv(hVar2.f1264e, 1, false, fArr, 0);
        GLES20.glUniformMatrix4fv(hVar2.f1263d, 1, false, fArr8, 0);
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(36197, i3);
        GLES20.glUniform1i(hVar2.f1267h, 0);
        AbstractC0166a.g();
        GLES20.glVertexAttribPointer(hVar2.f1265f, 3, 5126, false, 12, (Buffer) d14.f568d);
        AbstractC0166a.g();
        GLES20.glVertexAttribPointer(hVar2.f1266g, 2, 5126, false, 8, (Buffer) d14.f569e);
        AbstractC0166a.g();
        GLES20.glDrawArrays(d14.c, 0, d14.f567b);
        AbstractC0166a.g();
        GLES20.glDisableVertexAttribArray(hVar2.f1265f);
        GLES20.glDisableVertexAttribArray(hVar2.f1266g);
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public final void onSurfaceChanged(GL10 gl10, int i3, int i10) {
        GLES20.glViewport(0, 0, i3, i10);
        float f10 = i3 / i10;
        Matrix.perspectiveM(this.f1280b, 0, f10 > 1.0f ? (float) (Math.toDegrees(Math.atan(Math.tan(Math.toRadians(45.0d)) / ((double) f10))) * 2.0d) : 90.0f, f10, 0.1f, 100.0f);
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public final synchronized void onSurfaceCreated(GL10 gl10, EGLConfig eGLConfig) {
        l lVar = this.k;
        lVar.f1290e.post(new A0.a(7, lVar, this.f1279a.a()));
    }
}

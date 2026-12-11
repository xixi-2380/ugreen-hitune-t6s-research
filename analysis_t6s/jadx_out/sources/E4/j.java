package E4;

import C4.AbstractC0166a;
import C4.D;
import C4.w;
import android.graphics.SurfaceTexture;
import android.media.MediaFormat;
import android.opengl.GLES20;
import android.text.TextUtils;
import android.util.Log;
import com.facebook.react.views.textinput.ReactEditTextInputConnectionWrapper;
import com.google.android.exoplayer2.C1155y;
import java.nio.IntBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class j implements D4.j, a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f1276i;
    public SurfaceTexture j;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public byte[] f1278m;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicBoolean f1269a = new AtomicBoolean();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AtomicBoolean f1270b = new AtomicBoolean(true);
    public final h c = new h();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final c f1271d = new c();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final D f1272e = new D(0);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final D f1273f = new D(0);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float[] f1274g = new float[16];

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float[] f1275h = new float[16];
    public volatile int k = 0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f1277l = -1;

    public final SurfaceTexture a() {
        GLES20.glClearColor(0.5f, 0.5f, 0.5f, 1.0f);
        AbstractC0166a.g();
        h hVar = this.c;
        hVar.getClass();
        String strJoin = TextUtils.join(ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE, h.f1258i);
        String strJoin2 = TextUtils.join(ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE, h.j);
        int iGlCreateProgram = GLES20.glCreateProgram();
        AbstractC0166a.g();
        AbstractC0166a.a(35633, iGlCreateProgram, strJoin);
        AbstractC0166a.a(35632, iGlCreateProgram, strJoin2);
        GLES20.glLinkProgram(iGlCreateProgram);
        int[] iArr = {0};
        GLES20.glGetProgramiv(iGlCreateProgram, 35714, iArr, 0);
        if (iArr[0] != 1) {
            String strValueOf = String.valueOf(GLES20.glGetProgramInfoLog(iGlCreateProgram));
            Log.e("GlUtil", strValueOf.length() != 0 ? "Unable to link shader program: \n".concat(strValueOf) : new String("Unable to link shader program: \n"));
        }
        AbstractC0166a.g();
        hVar.c = iGlCreateProgram;
        hVar.f1263d = GLES20.glGetUniformLocation(iGlCreateProgram, "uMvpMatrix");
        hVar.f1264e = GLES20.glGetUniformLocation(hVar.c, "uTexMatrix");
        hVar.f1265f = GLES20.glGetAttribLocation(hVar.c, "aPosition");
        hVar.f1266g = GLES20.glGetAttribLocation(hVar.c, "aTexCoords");
        hVar.f1267h = GLES20.glGetUniformLocation(hVar.c, "uTexture");
        AbstractC0166a.g();
        int[] iArr2 = new int[1];
        GLES20.glGenTextures(1, IntBuffer.wrap(iArr2));
        GLES20.glBindTexture(36197, iArr2[0]);
        GLES20.glTexParameteri(36197, 10241, 9729);
        GLES20.glTexParameteri(36197, 10240, 9729);
        GLES20.glTexParameteri(36197, 10242, 33071);
        GLES20.glTexParameteri(36197, 10243, 33071);
        AbstractC0166a.g();
        this.f1276i = iArr2[0];
        SurfaceTexture surfaceTexture = new SurfaceTexture(this.f1276i);
        this.j = surfaceTexture;
        surfaceTexture.setOnFrameAvailableListener(new SurfaceTexture.OnFrameAvailableListener() { // from class: E4.i
            @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
            public final void onFrameAvailable(SurfaceTexture surfaceTexture2) {
                this.f1268a.f1269a.set(true);
            }
        });
        return this.j;
    }

    @Override // D4.j
    public final void b(long j, long j2, C1155y c1155y, MediaFormat mediaFormat) {
        int i3;
        ArrayList arrayListG;
        this.f1272e.a(j2, Long.valueOf(j));
        byte[] bArr = c1155y.f20979v;
        int i10 = c1155y.w;
        byte[] bArr2 = this.f1278m;
        int i11 = this.f1277l;
        this.f1278m = bArr;
        if (i10 == -1) {
            i10 = this.k;
        }
        this.f1277l = i10;
        if (i11 == i10 && Arrays.equals(bArr2, this.f1278m)) {
            return;
        }
        byte[] bArr3 = this.f1278m;
        g gVar = null;
        if (bArr3 != null) {
            int i12 = this.f1277l;
            w wVar = new w(bArr3, 0, (byte) 0);
            try {
                wVar.B(4);
                int iF = wVar.f();
                wVar.A(0);
                if (iF == 1886547818) {
                    wVar.B(8);
                    int i13 = wVar.c;
                    int i14 = wVar.f647d;
                    while (true) {
                        if (i13 < i14) {
                            int iF2 = wVar.f() + i13;
                            if (iF2 > i13 && iF2 <= i14) {
                                int iF3 = wVar.f();
                                if (iF3 != 2037673328 && iF3 != 1836279920) {
                                    wVar.A(iF2);
                                    i13 = iF2;
                                }
                                wVar.z(iF2);
                                arrayListG = G2.a.G(wVar);
                            }
                        }
                        arrayListG = null;
                    }
                } else {
                    arrayListG = G2.a.G(wVar);
                }
            } catch (ArrayIndexOutOfBoundsException unused) {
            }
            if (arrayListG != null) {
                int size = arrayListG.size();
                if (size == 1) {
                    f fVar = (f) arrayListG.get(0);
                    gVar = new g(fVar, fVar, i12);
                } else if (size == 2) {
                    gVar = new g((f) arrayListG.get(0), (f) arrayListG.get(1), i12);
                }
            }
        }
        if (gVar == null || !h.a(gVar)) {
            int i15 = this.f1277l;
            float radians = (float) Math.toRadians(180.0f);
            float radians2 = (float) Math.toRadians(360.0f);
            float f10 = radians / 36;
            float f11 = radians2 / 72;
            float[] fArr = new float[15984];
            float[] fArr2 = new float[10656];
            int i16 = 0;
            int i17 = 0;
            int i18 = 0;
            for (int i19 = 36; i16 < i19; i19 = 36) {
                float f12 = radians / 2.0f;
                float f13 = (i16 * f10) - f12;
                int i20 = i16 + 1;
                float f14 = (i20 * f10) - f12;
                int i21 = 0;
                while (i21 < 73) {
                    int i22 = i20;
                    float f15 = f14;
                    float f16 = radians;
                    int i23 = i17;
                    int i24 = i18;
                    int i25 = 0;
                    int i26 = 2;
                    while (i25 < i26) {
                        float f17 = i25 == 0 ? f13 : f15;
                        float f18 = radians2;
                        float f19 = i21 * f11;
                        float f20 = f13;
                        float f21 = f10;
                        double d10 = 50.0f;
                        double d11 = (f19 + 3.1415927f) - (f18 / 2.0f);
                        double d12 = f17;
                        fArr[i23] = -((float) (Math.cos(d12) * Math.sin(d11) * d10));
                        fArr[i23 + 1] = (float) (Math.sin(d12) * d10);
                        int i27 = i23 + 3;
                        fArr[i23 + 2] = (float) (Math.cos(d12) * Math.cos(d11) * d10);
                        fArr2[i24] = f19 / f18;
                        int i28 = i24 + 2;
                        fArr2[i24 + 1] = ((i16 + i25) * f21) / f16;
                        if ((i21 == 0 && i25 == 0) || (i21 == 72 && i25 == 1)) {
                            System.arraycopy(fArr, i23, fArr, i27, 3);
                            i23 += 6;
                            i3 = 2;
                            System.arraycopy(fArr2, i24, fArr2, i28, 2);
                            i24 += 4;
                        } else {
                            i3 = 2;
                            i23 = i27;
                            i24 = i28;
                        }
                        i25++;
                        i26 = i3;
                        radians2 = f18;
                        f13 = f20;
                        f10 = f21;
                    }
                    i21++;
                    i17 = i23;
                    i18 = i24;
                    i20 = i22;
                    f14 = f15;
                    radians = f16;
                    radians2 = radians2;
                    f10 = f10;
                }
                i16 = i20;
            }
            f fVar2 = new f(new D(0, 1, fArr, fArr2));
            gVar = new g(fVar2, fVar2, i15);
        }
        this.f1273f.a(j2, gVar);
    }

    @Override // E4.a
    public final void c(long j, float[] fArr) {
        ((D) this.f1271d.f1247d).a(j, fArr);
    }

    @Override // E4.a
    public final void d() {
        this.f1272e.c();
        c cVar = this.f1271d;
        ((D) cVar.f1247d).c();
        cVar.f1245a = false;
        this.f1270b.set(true);
    }
}

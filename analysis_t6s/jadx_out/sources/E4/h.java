package E4;

import C4.D;
import com.yalantis.ucrop.view.CropImageView;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class h {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final String[] f1258i = {"uniform mat4 uMvpMatrix;", "uniform mat3 uTexMatrix;", "attribute vec4 aPosition;", "attribute vec2 aTexCoords;", "varying vec2 vTexCoords;", "void main() {", "  gl_Position = uMvpMatrix * aPosition;", "  vTexCoords = (uTexMatrix * vec3(aTexCoords, 1)).xy;", "}"};
    public static final String[] j = {"#extension GL_OES_EGL_image_external : require", "precision mediump float;", "uniform samplerExternalOES uTexture;", "varying vec2 vTexCoords;", "void main() {", "  gl_FragColor = texture2D(uTexture, vTexCoords);", "}"};
    public static final float[] k = {1.0f, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, -1.0f, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, 1.0f, 1.0f};

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final float[] f1259l = {1.0f, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, -0.5f, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, 0.5f, 1.0f};

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final float[] f1260m = {0.5f, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, -1.0f, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, 1.0f, 1.0f};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f1261a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public D f1262b;
    public int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f1263d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f1264e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f1265f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f1266g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f1267h;

    public static boolean a(g gVar) {
        f fVar = gVar.f1255a;
        f fVar2 = gVar.f1256b;
        D[] dArr = fVar.f1254a;
        if (dArr.length == 1 && dArr[0].f567b == 0) {
            D[] dArr2 = fVar2.f1254a;
            if (dArr2.length == 1 && dArr2[0].f567b == 0) {
                return true;
            }
        }
        return false;
    }
}

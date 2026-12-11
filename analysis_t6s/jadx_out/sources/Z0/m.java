package Z0;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PorterDuff;
import android.graphics.Shader;
import com.yalantis.ucrop.view.CropImageView;
import io.netty.handler.codec.http2.Http2CodecUtil;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class m {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final Matrix f6419p = new Matrix();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Path f6420a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Path f6421b;
    public final Matrix c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Paint f6422d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Paint f6423e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public PathMeasure f6424f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final j f6425g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f6426h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f6427i;
    public float j;
    public float k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f6428l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public String f6429m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Boolean f6430n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final androidx.collection.f f6431o;

    public m() {
        this.c = new Matrix();
        this.f6426h = CropImageView.DEFAULT_ASPECT_RATIO;
        this.f6427i = CropImageView.DEFAULT_ASPECT_RATIO;
        this.j = CropImageView.DEFAULT_ASPECT_RATIO;
        this.k = CropImageView.DEFAULT_ASPECT_RATIO;
        this.f6428l = 255;
        this.f6429m = null;
        this.f6430n = null;
        this.f6431o = new androidx.collection.f(0);
        this.f6425g = new j();
        this.f6420a = new Path();
        this.f6421b = new Path();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(j jVar, Matrix matrix, Canvas canvas, int i3, int i10) {
        int i11;
        float f10;
        int i12;
        Matrix matrix2 = jVar.f6409a;
        ArrayList arrayList = jVar.f6410b;
        matrix2.set(matrix);
        Matrix matrix3 = jVar.f6409a;
        matrix3.preConcat(jVar.j);
        canvas.save();
        char c = 0;
        int i13 = 0;
        while (i13 < arrayList.size()) {
            k kVar = (k) arrayList.get(i13);
            if (kVar instanceof j) {
                a((j) kVar, matrix3, canvas, i3, i10);
            } else {
                if (kVar instanceof l) {
                    l lVar = (l) kVar;
                    float f11 = i3 / this.j;
                    float f12 = i10 / this.k;
                    float fMin = Math.min(f11, f12);
                    Matrix matrix4 = this.c;
                    matrix4.set(matrix3);
                    matrix4.postScale(f11, f12);
                    float[] fArr = {CropImageView.DEFAULT_ASPECT_RATIO, 1.0f, 1.0f, CropImageView.DEFAULT_ASPECT_RATIO};
                    matrix3.mapVectors(fArr);
                    float fHypot = (float) Math.hypot(fArr[c], fArr[1]);
                    boolean z10 = c;
                    i11 = i13;
                    float fHypot2 = (float) Math.hypot(fArr[2], fArr[3]);
                    float f13 = (fArr[z10 ? 1 : 0] * fArr[3]) - (fArr[1] * fArr[2]);
                    float fMax = Math.max(fHypot, fHypot2);
                    float fAbs = fMax > CropImageView.DEFAULT_ASPECT_RATIO ? Math.abs(f13) / fMax : 0.0f;
                    if (fAbs != CropImageView.DEFAULT_ASPECT_RATIO) {
                        Path path = this.f6420a;
                        path.reset();
                        p093h0.e[] eVarArr = lVar.f6417a;
                        if (eVarArr != null) {
                            com.bumptech.glide.e.D(eVarArr, path);
                        }
                        Path path2 = this.f6421b;
                        path2.reset();
                        if (lVar instanceof h) {
                            path2.setFillType(lVar.c == 0 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD);
                            path2.addPath(path, matrix4);
                            canvas.clipPath(path2);
                        } else {
                            i iVar = (i) lVar;
                            float f14 = iVar.f6405i;
                            if (f14 != CropImageView.DEFAULT_ASPECT_RATIO || iVar.j != 1.0f) {
                                float f15 = iVar.k;
                                float f16 = (f14 + f15) % 1.0f;
                                float f17 = (iVar.j + f15) % 1.0f;
                                if (this.f6424f == null) {
                                    this.f6424f = new PathMeasure();
                                }
                                this.f6424f.setPath(path, z10);
                                float length = this.f6424f.getLength();
                                float f18 = f16 * length;
                                float f19 = f17 * length;
                                path.reset();
                                if (f18 > f19) {
                                    this.f6424f.getSegment(f18, length, path, true);
                                    PathMeasure pathMeasure = this.f6424f;
                                    f10 = CropImageView.DEFAULT_ASPECT_RATIO;
                                    pathMeasure.getSegment(CropImageView.DEFAULT_ASPECT_RATIO, f19, path, true);
                                } else {
                                    f10 = 0.0f;
                                    this.f6424f.getSegment(f18, f19, path, true);
                                }
                                path.rLineTo(f10, f10);
                            }
                            path2.addPath(path, matrix4);
                            B5.b bVar = iVar.f6402f;
                            float f20 = 255.0f;
                            if (((Shader) bVar.f320b) == null && bVar.f319a == 0) {
                                f20 = 255.0f;
                                i12 = Http2CodecUtil.MAX_FRAME_SIZE_UPPER_BOUND;
                            } else {
                                if (this.f6423e == null) {
                                    i12 = Http2CodecUtil.MAX_FRAME_SIZE_UPPER_BOUND;
                                    Paint paint = new Paint(1);
                                    this.f6423e = paint;
                                    paint.setStyle(Paint.Style.FILL);
                                } else {
                                    i12 = Http2CodecUtil.MAX_FRAME_SIZE_UPPER_BOUND;
                                }
                                Paint paint2 = this.f6423e;
                                Shader shader = (Shader) bVar.f320b;
                                if (shader != null) {
                                    shader.setLocalMatrix(matrix4);
                                    paint2.setShader(shader);
                                    paint2.setAlpha(Math.round(iVar.f6404h * 255.0f));
                                } else {
                                    paint2.setShader(null);
                                    paint2.setAlpha(255);
                                    int i14 = bVar.f319a;
                                    float f21 = iVar.f6404h;
                                    PorterDuff.Mode mode = p.k;
                                    paint2.setColor((i14 & i12) | (((int) (Color.alpha(i14) * f21)) << 24));
                                }
                                paint2.setColorFilter(null);
                                path2.setFillType(iVar.c == 0 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD);
                                canvas.drawPath(path2, paint2);
                            }
                            B5.b bVar2 = iVar.f6400d;
                            if (((Shader) bVar2.f320b) != null || bVar2.f319a != 0) {
                                if (this.f6422d == null) {
                                    Paint paint3 = new Paint(1);
                                    this.f6422d = paint3;
                                    paint3.setStyle(Paint.Style.STROKE);
                                }
                                Paint paint4 = this.f6422d;
                                Paint.Join join = iVar.f6407m;
                                if (join != null) {
                                    paint4.setStrokeJoin(join);
                                }
                                Paint.Cap cap = iVar.f6406l;
                                if (cap != null) {
                                    paint4.setStrokeCap(cap);
                                }
                                paint4.setStrokeMiter(iVar.f6408n);
                                Shader shader2 = (Shader) bVar2.f320b;
                                if (shader2 != null) {
                                    shader2.setLocalMatrix(matrix4);
                                    paint4.setShader(shader2);
                                    paint4.setAlpha(Math.round(iVar.f6403g * f20));
                                } else {
                                    paint4.setShader(null);
                                    paint4.setAlpha(255);
                                    int i15 = bVar2.f319a;
                                    float f22 = iVar.f6403g;
                                    PorterDuff.Mode mode2 = p.k;
                                    paint4.setColor((i15 & i12) | (((int) (Color.alpha(i15) * f22)) << 24));
                                }
                                paint4.setColorFilter(null);
                                paint4.setStrokeWidth(iVar.f6401e * fMin * fAbs);
                                canvas.drawPath(path2, paint4);
                            }
                        }
                    }
                }
                i13 = i11 + 1;
                c = 0;
            }
            i11 = i13;
            i13 = i11 + 1;
            c = 0;
        }
        canvas.restore();
    }

    public float getAlpha() {
        return getRootAlpha() / 255.0f;
    }

    public int getRootAlpha() {
        return this.f6428l;
    }

    public void setAlpha(float f10) {
        setRootAlpha((int) (f10 * 255.0f));
    }

    public void setRootAlpha(int i3) {
        this.f6428l = i3;
    }

    public m(m mVar) {
        this.c = new Matrix();
        this.f6426h = CropImageView.DEFAULT_ASPECT_RATIO;
        this.f6427i = CropImageView.DEFAULT_ASPECT_RATIO;
        this.j = CropImageView.DEFAULT_ASPECT_RATIO;
        this.k = CropImageView.DEFAULT_ASPECT_RATIO;
        this.f6428l = 255;
        this.f6429m = null;
        this.f6430n = null;
        androidx.collection.f fVar = new androidx.collection.f(0);
        this.f6431o = fVar;
        this.f6425g = new j(mVar.f6425g, fVar);
        this.f6420a = new Path(mVar.f6420a);
        this.f6421b = new Path(mVar.f6421b);
        this.f6426h = mVar.f6426h;
        this.f6427i = mVar.f6427i;
        this.j = mVar.j;
        this.k = mVar.k;
        this.f6428l = mVar.f6428l;
        this.f6429m = mVar.f6429m;
        String str = mVar.f6429m;
        if (str != null) {
            fVar.put(str, this);
        }
        this.f6430n = mVar.f6430n;
    }
}

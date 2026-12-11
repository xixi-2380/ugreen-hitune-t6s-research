package p241t1;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Shader;
import android.view.View;
import com.facebook.react.bridge.ColorPropConverter;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableType;
import com.facebook.react.uimanager.PixelUtil;
import com.facebook.react.uimanager.ThemedReactContext;
import com.yalantis.ucrop.view.CropImageView;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class a extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Paint f37715a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Path f37716b;
    public RectF c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float[] f37717d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float[] f37718e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float[] f37719f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int[] f37720g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f37721h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float[] f37722i;
    public float j;
    public int[] k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float[] f37723l;

    public a(ThemedReactContext themedReactContext) {
        super(themedReactContext);
        this.f37715a = new Paint(1);
        this.f37718e = new float[]{CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO};
        this.f37719f = new float[]{CropImageView.DEFAULT_ASPECT_RATIO, 1.0f};
        this.f37721h = false;
        this.f37722i = new float[]{0.5f, 0.5f};
        this.j = 45.0f;
        this.k = new int[]{0, 0};
        this.f37723l = new float[]{CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO};
    }

    public final void a() {
        float[] fArr;
        float[] fArr2;
        float[] fArr3;
        float[] fArr4;
        int[] iArr = this.f37720g;
        if (iArr != null) {
            float[] fArr5 = this.f37717d;
            if (fArr5 == null || iArr.length == fArr5.length) {
                if (!this.f37721h || this.f37722i == null) {
                    float[] fArr6 = this.f37718e;
                    float f10 = fArr6[0];
                    int[] iArr2 = this.k;
                    float f11 = iArr2[0];
                    float f12 = fArr6[1];
                    float f13 = iArr2[1];
                    fArr = new float[]{f10 * f11, f12 * f13};
                    float[] fArr7 = this.f37719f;
                    fArr2 = new float[]{fArr7[0] * f11, fArr7[1] * f13};
                } else {
                    float f14 = 90.0f - this.j;
                    int[] iArr3 = this.k;
                    float f15 = f14 % 360.0f;
                    if (f15 < CropImageView.DEFAULT_ASPECT_RATIO) {
                        f15 += 360.0f;
                    }
                    if (f15 % 90.0f == CropImageView.DEFAULT_ASPECT_RATIO) {
                        float f16 = iArr3[0] / 2.0f;
                        float f17 = iArr3[1] / 2.0f;
                        if (f15 == CropImageView.DEFAULT_ASPECT_RATIO) {
                            fArr4 = new float[]{-f16, CropImageView.DEFAULT_ASPECT_RATIO};
                        } else if (f15 == 90.0f) {
                            fArr4 = new float[]{CropImageView.DEFAULT_ASPECT_RATIO, -f17};
                        } else {
                            fArr4 = f15 == 180.0f ? new float[]{f16, CropImageView.DEFAULT_ASPECT_RATIO} : new float[]{CropImageView.DEFAULT_ASPECT_RATIO, f17};
                        }
                    } else {
                        float fTan = (float) Math.tan((((double) f15) * 3.141592653589793d) / 180.0d);
                        float f18 = (-1.0f) / fTan;
                        float f19 = iArr3[0] / 2.0f;
                        float f20 = iArr3[1] / 2.0f;
                        if (f15 < 90.0f) {
                            fArr3 = new float[]{-f19, -f20};
                        } else if (f15 < 180.0f) {
                            fArr3 = new float[]{f19, -f20};
                        } else {
                            fArr3 = f15 < 270.0f ? new float[]{f19, f20} : new float[]{-f19, f20};
                        }
                        float f21 = (fArr3[1] - (fArr3[0] * f18)) / (fTan - f18);
                        fArr4 = new float[]{f21, fTan * f21};
                    }
                    float[] fArr8 = this.f37722i;
                    float f22 = fArr8[0];
                    int[] iArr4 = this.k;
                    float[] fArr9 = {f22 * iArr4[0], fArr8[1] * iArr4[1]};
                    fArr = new float[]{fArr9[0] + fArr4[0], fArr9[1] - fArr4[1]};
                    fArr2 = new float[]{fArr9[0] - fArr4[0], fArr9[1] + fArr4[1]};
                }
                this.f37715a.setShader(new LinearGradient(fArr[0], fArr[1], fArr2[0], fArr2[1], this.f37720g, this.f37717d, Shader.TileMode.CLAMP));
                invalidate();
            }
        }
    }

    public final void b() {
        if (this.f37716b == null) {
            this.f37716b = new Path();
            this.c = new RectF();
        }
        this.f37716b.reset();
        RectF rectF = this.c;
        int[] iArr = this.k;
        rectF.set(CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, iArr[0], iArr[1]);
        this.f37716b.addRoundRect(this.c, this.f37723l, Path.Direction.CW);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        Path path = this.f37716b;
        Paint paint = this.f37715a;
        if (path == null) {
            canvas.drawPaint(paint);
        } else {
            canvas.drawPath(path, paint);
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i3, int i10, int i11, int i12) {
        this.k = new int[]{i3, i10};
        b();
        a();
    }

    public void setAngle(float f10) {
        this.j = f10;
        a();
    }

    public void setAngleCenter(ReadableArray readableArray) {
        this.f37722i = new float[]{(float) readableArray.getDouble(0), (float) readableArray.getDouble(1)};
        a();
    }

    public void setBorderRadii(ReadableArray readableArray) {
        int size = readableArray.size();
        float[] fArr = new float[size];
        for (int i3 = 0; i3 < size; i3++) {
            fArr[i3] = PixelUtil.toPixelFromDIP((float) readableArray.getDouble(i3));
        }
        this.f37723l = fArr;
        b();
        a();
    }

    public void setColors(ReadableArray readableArray) {
        int size = readableArray.size();
        int[] iArr = new int[size];
        for (int i3 = 0; i3 < size; i3++) {
            iArr[i3] = readableArray.getType(i3) == ReadableType.Map ? ColorPropConverter.getColor(readableArray.getMap(i3), getContext()).intValue() : readableArray.getInt(i3);
        }
        this.f37720g = iArr;
        a();
    }

    public void setEndPoint(ReadableArray readableArray) {
        this.f37719f = new float[]{(float) readableArray.getDouble(0), (float) readableArray.getDouble(1)};
        a();
    }

    public void setLocations(ReadableArray readableArray) {
        int size = readableArray.size();
        float[] fArr = new float[size];
        for (int i3 = 0; i3 < size; i3++) {
            fArr[i3] = (float) readableArray.getDouble(i3);
        }
        this.f37717d = fArr;
        a();
    }

    public void setStartPoint(ReadableArray readableArray) {
        this.f37718e = new float[]{(float) readableArray.getDouble(0), (float) readableArray.getDouble(1)};
        a();
    }

    public void setUseAngle(boolean z10) {
        this.f37721h = z10;
        a();
    }
}

package vi.com.gdi.bgl.android.java;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.os.Build;
import android.text.Layout;
import android.text.TextPaint;
import android.util.SparseArray;
import com.yalantis.ucrop.view.CropImageView;
import io.netty.handler.codec.http2.Http2CodecUtil;
import java.nio.IntBuffer;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public class EnvDrawText {
    private static final String DEVICE_VIVOX3L = "vivo X3L";
    private static final int FONT_STYLE_BOLD = 1;
    private static final int FONT_STYLE_ITALIC = 2;
    private static final int FONT_STYLE_NORMAL = 0;
    public static int[] buffer;
    private static Bitmap defaultFontBmp;
    public static SparseArray<a> fontCache;
    private static Context mContext;

    private static synchronized int[] drawText(String str, int i3, int i10, int[] iArr, int i11, int i12, int i13, int i14, int i15) {
        int iPow;
        int desiredWidth;
        int i16;
        int i17;
        Paint.FontMetrics fontMetrics;
        int desiredWidth2;
        try {
            Canvas canvas = new Canvas();
            TextPaint textPaint = new TextPaint();
            String str2 = Build.MODEL;
            int i18 = (str2 == null || !str2.equals(DEVICE_VIVOX3L)) ? i10 : 0;
            textPaint.reset();
            textPaint.setSubpixelText(true);
            textPaint.setAntiAlias(true);
            textPaint.setTextSize(i3);
            textPaint.setShadowLayer(CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, 0);
            textPaint.setTypeface(getTypeface(i18));
            if (i14 != 0) {
                textPaint.setStrokeWidth(i14);
                textPaint.setStrokeCap(Paint.Cap.ROUND);
                textPaint.setStrokeJoin(Paint.Join.ROUND);
                textPaint.setStyle(Paint.Style.STROKE);
            }
            int iIndexOf = str.indexOf(92, 0);
            Bitmap bitmap = null;
            if (iIndexOf == -1) {
                Paint.FontMetrics fontMetrics2 = textPaint.getFontMetrics();
                desiredWidth = (int) (((double) Layout.getDesiredWidth(str, 0, str.length(), textPaint)) + 0.5d);
                int iCeil = (int) Math.ceil(fontMetrics2.descent - fontMetrics2.ascent);
                iArr[0] = desiredWidth;
                iArr[1] = iCeil;
                if (iArr.length == 4) {
                    int iPow2 = (int) Math.pow(2.0d, (int) Math.ceil(Math.log(desiredWidth) / Math.log(2.0d)));
                    iPow = (int) Math.pow(2.0d, (int) Math.ceil(Math.log(iCeil) / Math.log(2.0d)));
                    desiredWidth = iPow2;
                } else {
                    iPow = iCeil;
                }
                if (desiredWidth == 0 && iPow == 0) {
                    iPow = 0;
                    desiredWidth = 0;
                }
                if (iArr.length == 4) {
                    iArr[2] = desiredWidth;
                    iArr[3] = iPow;
                }
                if (desiredWidth > 0 && iPow > 0) {
                    Bitmap bitmapCreateBitmap = Bitmap.createBitmap(desiredWidth, iPow, Bitmap.Config.ARGB_8888);
                    if (bitmapCreateBitmap == null) {
                        return new int[0];
                    }
                    canvas.setBitmap(bitmapCreateBitmap);
                    bitmap = bitmapCreateBitmap;
                }
                if ((i13 & (-16777216)) == 0) {
                    canvas.drawColor(Http2CodecUtil.MAX_FRAME_SIZE_UPPER_BOUND);
                } else {
                    canvas.drawColor(i13);
                }
                if (i14 != 0) {
                    textPaint.setStrokeWidth(i14);
                    textPaint.setStrokeCap(Paint.Cap.ROUND);
                    textPaint.setStrokeJoin(Paint.Join.ROUND);
                    textPaint.setStyle(Paint.Style.STROKE);
                    textPaint.setColor(i12);
                    canvas.drawText(str, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO - fontMetrics2.ascent, textPaint);
                }
                textPaint.setStyle(Paint.Style.FILL);
                textPaint.setColor(i11);
                canvas.drawText(str, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO - fontMetrics2.ascent, textPaint);
            } else {
                int i19 = iIndexOf + 1;
                int desiredWidth3 = (int) (((double) Layout.getDesiredWidth(str.substring(0, iIndexOf), textPaint)) + 0.5d);
                int i20 = 2;
                while (true) {
                    int iIndexOf2 = str.indexOf(92, i19);
                    if (iIndexOf2 <= 0) {
                        break;
                    }
                    int desiredWidth4 = (int) (((double) Layout.getDesiredWidth(str.substring(i19, iIndexOf2), textPaint)) + 0.5d);
                    if (desiredWidth4 > desiredWidth3) {
                        desiredWidth3 = desiredWidth4;
                    }
                    i19 = iIndexOf2 + 1;
                    i20++;
                }
                if (i19 != str.length() && (desiredWidth2 = (int) (((double) Layout.getDesiredWidth(str.substring(i19, str.length()), textPaint)) + 0.5d)) > desiredWidth3) {
                    desiredWidth3 = desiredWidth2;
                }
                Paint.FontMetrics fontMetrics3 = textPaint.getFontMetrics();
                int iCeil2 = (int) Math.ceil(fontMetrics3.descent - fontMetrics3.ascent);
                int i21 = i20 * iCeil2;
                iArr[0] = desiredWidth3;
                iArr[1] = i21;
                if (iArr.length == 4) {
                    int iPow3 = (int) Math.pow(2.0d, (int) Math.ceil(Math.log(desiredWidth3) / Math.log(2.0d)));
                    iPow = (int) Math.pow(2.0d, (int) Math.ceil(Math.log(i21) / Math.log(2.0d)));
                    desiredWidth3 = iPow3;
                } else {
                    iPow = i21;
                }
                if (desiredWidth3 == 0 && iPow == 0) {
                    iPow = 0;
                    desiredWidth = 0;
                } else {
                    desiredWidth = desiredWidth3;
                }
                if (iArr.length == 4) {
                    iArr[2] = desiredWidth;
                    iArr[3] = iPow;
                }
                if (desiredWidth > 0 && iPow > 0) {
                    Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(desiredWidth, iPow, Bitmap.Config.ARGB_8888);
                    if (bitmapCreateBitmap2 == null) {
                        return new int[0];
                    }
                    canvas.setBitmap(bitmapCreateBitmap2);
                    bitmap = bitmapCreateBitmap2;
                }
                if ((i13 & (-16777216)) == 0) {
                    canvas.drawColor(Http2CodecUtil.MAX_FRAME_SIZE_UPPER_BOUND);
                } else {
                    canvas.drawColor(i13);
                }
                textPaint.setTextAlign(getTextAlignedType(i15));
                if (i15 == 1) {
                    i17 = 0;
                    i16 = 0;
                } else if (i15 == 2) {
                    i16 = 0;
                    i17 = iArr[0];
                } else {
                    i16 = 0;
                    i17 = iArr[0] / 2;
                }
                int i22 = i16;
                while (true) {
                    int iIndexOf3 = str.indexOf(92, i22);
                    if (iIndexOf3 <= 0) {
                        break;
                    }
                    String strSubstring = str.substring(i22, iIndexOf3);
                    Layout.getDesiredWidth(strSubstring, textPaint);
                    int i23 = iIndexOf3 + 1;
                    if (i14 != 0) {
                        textPaint.setStrokeWidth(i14);
                        textPaint.setStrokeCap(Paint.Cap.ROUND);
                        textPaint.setStrokeJoin(Paint.Join.ROUND);
                        textPaint.setStyle(Paint.Style.STROKE);
                        textPaint.setColor(i12);
                        fontMetrics = fontMetrics3;
                        canvas.drawText(strSubstring, i17, (i16 * iCeil2) - fontMetrics.ascent, textPaint);
                    } else {
                        fontMetrics = fontMetrics3;
                    }
                    textPaint.setStyle(Paint.Style.FILL);
                    textPaint.setColor(i11);
                    canvas.drawText(strSubstring, i17, (i16 * iCeil2) - fontMetrics.ascent, textPaint);
                    i16++;
                    i22 = i23;
                    fontMetrics3 = fontMetrics;
                }
                Paint.FontMetrics fontMetrics4 = fontMetrics3;
                if (i22 != str.length()) {
                    String strSubstring2 = str.substring(i22, str.length());
                    Layout.getDesiredWidth(strSubstring2, textPaint);
                    if (i14 != 0) {
                        textPaint.setStrokeWidth(i14);
                        textPaint.setStrokeCap(Paint.Cap.ROUND);
                        textPaint.setStrokeJoin(Paint.Join.ROUND);
                        textPaint.setStyle(Paint.Style.STROKE);
                        textPaint.setColor(i12);
                        canvas.drawText(strSubstring2, i17, (i16 * iCeil2) - fontMetrics4.ascent, textPaint);
                    }
                    textPaint.setStyle(Paint.Style.FILL);
                    textPaint.setColor(i11);
                    canvas.drawText(strSubstring2, i17, (i16 * iCeil2) - fontMetrics4.ascent, textPaint);
                }
            }
            Bitmap bitmap2 = bitmap;
            int[] iArr2 = new int[desiredWidth * iPow];
            if (bitmap2 != null) {
                bitmap2.copyPixelsToBuffer(IntBuffer.wrap(iArr2));
            }
            if (bitmap2 != null && !bitmap2.isRecycled()) {
                bitmap2.recycle();
            }
            return iArr2;
        } catch (Throwable th) {
            throw th;
        }
    }

    private static Bitmap drawTextAlpha(String str, int i3, int i10, int i11) {
        Bitmap bitmapCreateBitmap;
        int desiredWidth;
        Bitmap bitmapCreateBitmap2;
        Canvas canvas = new Canvas();
        TextPaint textPaint = new TextPaint();
        String str2 = Build.MODEL;
        int i12 = 0;
        int i13 = (str2 == null || !str2.equals(DEVICE_VIVOX3L)) ? i10 : 0;
        textPaint.reset();
        textPaint.setSubpixelText(false);
        textPaint.setAntiAlias(false);
        textPaint.setTextSize(i3);
        textPaint.setTypeface(getTypeface(i13));
        float f10 = (i11 * 1.3f) + 0.5f;
        int iIndexOf = str.indexOf(92, 0);
        if (iIndexOf == -1) {
            Paint.FontMetrics fontMetrics = textPaint.getFontMetrics();
            int desiredWidth2 = (int) (Layout.getDesiredWidth(str, 0, str.length(), textPaint) + f10);
            int iCeil = (int) Math.ceil(fontMetrics.descent - fontMetrics.ascent);
            if (desiredWidth2 <= 0 || iCeil <= 0) {
                bitmapCreateBitmap2 = null;
            } else {
                bitmapCreateBitmap2 = Bitmap.createBitmap(desiredWidth2, iCeil, Bitmap.Config.ALPHA_8);
                if (bitmapCreateBitmap2 == null) {
                    return bitmapCreateBitmap2;
                }
                bitmapCreateBitmap2.eraseColor(0);
                canvas.setBitmap(bitmapCreateBitmap2);
            }
            textPaint.setStyle(Paint.Style.FILL);
            canvas.drawText(str, f10 * 0.5f, CropImageView.DEFAULT_ASPECT_RATIO - fontMetrics.ascent, textPaint);
            return bitmapCreateBitmap2;
        }
        int i14 = iIndexOf + 1;
        int desiredWidth3 = (int) (((double) Layout.getDesiredWidth(str.substring(0, iIndexOf), textPaint)) + 0.5d);
        int i15 = 2;
        while (true) {
            int iIndexOf2 = str.indexOf(92, i14);
            if (iIndexOf2 <= 0) {
                break;
            }
            int i16 = i15;
            int desiredWidth4 = (int) (((double) Layout.getDesiredWidth(str.substring(i14, iIndexOf2), textPaint)) + 0.5d);
            if (desiredWidth4 > desiredWidth3) {
                desiredWidth3 = desiredWidth4;
            }
            i14 = iIndexOf2 + 1;
            i15 = i16 + 1;
        }
        int i17 = i15;
        if (i14 != str.length() && (desiredWidth = (int) (((double) Layout.getDesiredWidth(str.substring(i14, str.length()), textPaint)) + 0.5d)) > desiredWidth3) {
            desiredWidth3 = desiredWidth;
        }
        Paint.FontMetrics fontMetrics2 = textPaint.getFontMetrics();
        int iCeil2 = (int) Math.ceil(fontMetrics2.descent - fontMetrics2.ascent);
        int i18 = desiredWidth3 + i11;
        int i19 = iCeil2 * i17;
        if (i18 <= 0 || i19 <= 0) {
            bitmapCreateBitmap = null;
        } else {
            bitmapCreateBitmap = Bitmap.createBitmap(i18, i19, Bitmap.Config.ALPHA_8);
            if (bitmapCreateBitmap == null) {
                return bitmapCreateBitmap;
            }
            bitmapCreateBitmap.eraseColor(0);
            canvas.setBitmap(bitmapCreateBitmap);
        }
        textPaint.setTextAlign(getTextAlignedType(3));
        float f11 = i18 - (f10 * 0.5f);
        int i20 = 0;
        while (true) {
            int iIndexOf3 = str.indexOf(92, i12);
            if (iIndexOf3 <= 0) {
                break;
            }
            String strSubstring = str.substring(i12, iIndexOf3);
            Layout.getDesiredWidth(strSubstring, textPaint);
            textPaint.setStyle(Paint.Style.FILL);
            canvas.drawText(strSubstring, f11, (i20 * iCeil2) - fontMetrics2.ascent, textPaint);
            i20++;
            i12 = iIndexOf3 + 1;
        }
        if (i12 != str.length()) {
            String strSubstring2 = str.substring(i12, str.length());
            Layout.getDesiredWidth(strSubstring2, textPaint);
            textPaint.setStyle(Paint.Style.FILL);
            canvas.drawText(strSubstring2, f11, (i20 * iCeil2) - fontMetrics2.ascent, textPaint);
        }
        return bitmapCreateBitmap;
    }

    private static synchronized Bitmap drawTextExt(String str, int i3, int i10, int[] iArr, int i11, int i12, int i13, int i14, int i15) {
        int iPow;
        int i16;
        int i17;
        Paint.FontMetrics fontMetrics;
        int desiredWidth;
        int i18;
        int i19;
        try {
            Canvas canvas = new Canvas();
            TextPaint textPaint = new TextPaint();
            String str2 = Build.MODEL;
            int i20 = (str2 == null || !str2.equals(DEVICE_VIVOX3L)) ? i10 : 0;
            textPaint.reset();
            textPaint.setSubpixelText(true);
            textPaint.setAntiAlias(true);
            textPaint.setTextSize(i3);
            textPaint.setShadowLayer(CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, 0);
            textPaint.setTypeface(getTypeface(i20));
            if (i14 != 0) {
                textPaint.setStrokeWidth(i14);
                textPaint.setStrokeCap(Paint.Cap.ROUND);
                textPaint.setStrokeJoin(Paint.Join.ROUND);
                textPaint.setStyle(Paint.Style.STROKE);
            }
            int iIndexOf = str.indexOf(92, 0);
            Bitmap bitmap = null;
            if (iIndexOf == -1) {
                Paint.FontMetrics fontMetrics2 = textPaint.getFontMetrics();
                int desiredWidth2 = (int) (((double) Layout.getDesiredWidth(str, 0, str.length(), textPaint)) + 0.5d);
                int iCeil = (int) Math.ceil(fontMetrics2.descent - fontMetrics2.ascent);
                iArr[0] = desiredWidth2;
                iArr[1] = iCeil;
                if (iArr.length == 4) {
                    int iPow2 = (int) Math.pow(2.0d, (int) Math.ceil(Math.log(desiredWidth2) / Math.log(2.0d)));
                    iCeil = (int) Math.pow(2.0d, (int) Math.ceil(Math.log(iCeil) / Math.log(2.0d)));
                    desiredWidth2 = iPow2;
                }
                if (desiredWidth2 == 0 && iCeil == 0) {
                    i18 = 0;
                    i19 = 0;
                } else {
                    i18 = iCeil;
                    i19 = desiredWidth2;
                }
                if (iArr.length == 4) {
                    iArr[2] = i19;
                    iArr[3] = i18;
                }
                if (i19 > 0 && i18 > 0) {
                    Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i19, i18, Bitmap.Config.ARGB_8888);
                    if (bitmapCreateBitmap == null) {
                        return bitmapCreateBitmap;
                    }
                    canvas.setBitmap(bitmapCreateBitmap);
                    bitmap = bitmapCreateBitmap;
                }
                if ((i13 & (-16777216)) == 0) {
                    canvas.drawColor(Http2CodecUtil.MAX_FRAME_SIZE_UPPER_BOUND);
                } else {
                    canvas.drawColor(i13);
                }
                if (i14 != 0) {
                    textPaint.setStrokeWidth(i14);
                    textPaint.setStrokeCap(Paint.Cap.ROUND);
                    textPaint.setStrokeJoin(Paint.Join.ROUND);
                    textPaint.setStyle(Paint.Style.STROKE);
                    textPaint.setColor(i12);
                    canvas.drawText(str, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO - fontMetrics2.ascent, textPaint);
                }
                textPaint.setStyle(Paint.Style.FILL);
                textPaint.setColor(i11);
                canvas.drawText(str, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO - fontMetrics2.ascent, textPaint);
            } else {
                int i21 = iIndexOf + 1;
                int desiredWidth3 = (int) (((double) Layout.getDesiredWidth(str.substring(0, iIndexOf), textPaint)) + 0.5d);
                int i22 = 2;
                while (true) {
                    int iIndexOf2 = str.indexOf(92, i21);
                    if (iIndexOf2 <= 0) {
                        break;
                    }
                    int desiredWidth4 = (int) (((double) Layout.getDesiredWidth(str.substring(i21, iIndexOf2), textPaint)) + 0.5d);
                    if (desiredWidth4 > desiredWidth3) {
                        desiredWidth3 = desiredWidth4;
                    }
                    i21 = iIndexOf2 + 1;
                    i22++;
                }
                if (i21 != str.length() && (desiredWidth = (int) (((double) Layout.getDesiredWidth(str.substring(i21, str.length()), textPaint)) + 0.5d)) > desiredWidth3) {
                    desiredWidth3 = desiredWidth;
                }
                Paint.FontMetrics fontMetrics3 = textPaint.getFontMetrics();
                int iCeil2 = (int) Math.ceil(fontMetrics3.descent - fontMetrics3.ascent);
                int i23 = i22 * iCeil2;
                iArr[0] = desiredWidth3;
                iArr[1] = i23;
                if (iArr.length == 4) {
                    int iPow3 = (int) Math.pow(2.0d, (int) Math.ceil(Math.log(desiredWidth3) / Math.log(2.0d)));
                    iPow = (int) Math.pow(2.0d, (int) Math.ceil(Math.log(i23) / Math.log(2.0d)));
                    desiredWidth3 = iPow3;
                } else {
                    iPow = i23;
                }
                if (desiredWidth3 == 0 && iPow == 0) {
                    iPow = 0;
                    desiredWidth3 = 0;
                }
                if (iArr.length == 4) {
                    iArr[2] = desiredWidth3;
                    iArr[3] = iPow;
                }
                if (desiredWidth3 > 0 && iPow > 0) {
                    Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(desiredWidth3, iPow, Bitmap.Config.ARGB_8888);
                    if (bitmapCreateBitmap2 == null) {
                        return bitmapCreateBitmap2;
                    }
                    canvas.setBitmap(bitmapCreateBitmap2);
                    bitmap = bitmapCreateBitmap2;
                }
                if ((i13 & (-16777216)) == 0) {
                    canvas.drawColor(Http2CodecUtil.MAX_FRAME_SIZE_UPPER_BOUND);
                } else {
                    canvas.drawColor(i13);
                }
                textPaint.setTextAlign(getTextAlignedType(i15));
                if (i15 == 1) {
                    i17 = 0;
                    i16 = 0;
                } else if (i15 == 2) {
                    i16 = 0;
                    i17 = iArr[0];
                } else {
                    i16 = 0;
                    i17 = iArr[0] / 2;
                }
                int i24 = i16;
                while (true) {
                    int iIndexOf3 = str.indexOf(92, i24);
                    if (iIndexOf3 <= 0) {
                        break;
                    }
                    String strSubstring = str.substring(i24, iIndexOf3);
                    Layout.getDesiredWidth(strSubstring, textPaint);
                    int i25 = iIndexOf3 + 1;
                    if (i14 != 0) {
                        textPaint.setStrokeWidth(i14);
                        textPaint.setStrokeCap(Paint.Cap.ROUND);
                        textPaint.setStrokeJoin(Paint.Join.ROUND);
                        textPaint.setStyle(Paint.Style.STROKE);
                        textPaint.setColor(i12);
                        fontMetrics = fontMetrics3;
                        canvas.drawText(strSubstring, i17, (i16 * iCeil2) - fontMetrics.ascent, textPaint);
                    } else {
                        fontMetrics = fontMetrics3;
                    }
                    textPaint.setStyle(Paint.Style.FILL);
                    textPaint.setColor(i11);
                    canvas.drawText(strSubstring, i17, (i16 * iCeil2) - fontMetrics.ascent, textPaint);
                    i16++;
                    i24 = i25;
                    fontMetrics3 = fontMetrics;
                }
                Paint.FontMetrics fontMetrics4 = fontMetrics3;
                if (i24 != str.length()) {
                    String strSubstring2 = str.substring(i24, str.length());
                    Layout.getDesiredWidth(strSubstring2, textPaint);
                    if (i14 != 0) {
                        textPaint.setStrokeWidth(i14);
                        textPaint.setStrokeCap(Paint.Cap.ROUND);
                        textPaint.setStrokeJoin(Paint.Join.ROUND);
                        textPaint.setStyle(Paint.Style.STROKE);
                        textPaint.setColor(i12);
                        canvas.drawText(strSubstring2, i17, (i16 * iCeil2) - fontMetrics4.ascent, textPaint);
                    }
                    textPaint.setStyle(Paint.Style.FILL);
                    textPaint.setColor(i11);
                    canvas.drawText(strSubstring2, i17, (i16 * iCeil2) - fontMetrics4.ascent, textPaint);
                }
            }
            return bitmap;
        } catch (Throwable th) {
            throw th;
        }
    }

    private static Paint.Align getTextAlignedType(int i3) {
        if (1 == i3) {
            return Paint.Align.LEFT;
        }
        return 2 == i3 ? Paint.Align.RIGHT : Paint.Align.CENTER;
    }

    private static Bitmap getTextBitmap() {
        Paint paint = new Paint();
        paint.setSubpixelText(true);
        paint.setAntiAlias(false);
        paint.setTextSize(12.0f);
        paint.setTypeface(Typeface.DEFAULT);
        float fMeasureText = paint.measureText("!");
        float fDescent = paint.descent() - paint.ascent();
        if (fMeasureText <= CropImageView.DEFAULT_ASPECT_RATIO) {
            fMeasureText = 3.0f;
        }
        if (fDescent <= CropImageView.DEFAULT_ASPECT_RATIO) {
            fDescent = 15.0f;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap((int) Math.ceil(fMeasureText), (int) Math.ceil(fDescent), Bitmap.Config.ALPHA_8);
        bitmapCreateBitmap.eraseColor(0);
        Canvas canvas = new Canvas();
        canvas.setBitmap(bitmapCreateBitmap);
        canvas.drawText("!", CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO - paint.ascent(), paint);
        return bitmapCreateBitmap;
    }

    private static short[] getTextSize(String str, int i3, int i10) {
        int length = str.length();
        if (length == 0) {
            return null;
        }
        TextPaint textPaint = new TextPaint();
        textPaint.setSubpixelText(true);
        textPaint.setAntiAlias(true);
        textPaint.setTextSize(i3);
        textPaint.setTypeface(getTypeface(i10));
        short[] sArr = new short[length];
        int i11 = 0;
        while (i11 < length) {
            int i12 = i11 + 1;
            sArr[i11] = (short) (((double) Layout.getDesiredWidth(str, 0, i12, textPaint)) + 0.5d);
            i11 = i12;
        }
        return sArr;
    }

    private static float[] getTextSizeExt(String str, int i3, int i10) {
        if (str.length() == 0) {
            return null;
        }
        Paint paint = new Paint();
        paint.setSubpixelText(true);
        paint.setAntiAlias(true);
        paint.setTextSize(i3);
        paint.setTypeface(getTypeface(i10));
        return new float[]{paint.measureText(str), paint.descent() - paint.ascent()};
    }

    private static Typeface getTypeface(int i3) {
        Typeface typeface = Typeface.DEFAULT;
        if (i3 != 1) {
            return i3 != 2 ? typeface : Typeface.create(typeface, 2);
        }
        return Typeface.DEFAULT_BOLD;
    }

    private static synchronized boolean isSystemFontChanged() {
        if (defaultFontBmp == null) {
            defaultFontBmp = getTextBitmap();
            return false;
        }
        Bitmap textBitmap = getTextBitmap();
        if (nativeIsBitmapSame(textBitmap, defaultFontBmp)) {
            textBitmap.recycle();
            return false;
        }
        defaultFontBmp.recycle();
        defaultFontBmp = Bitmap.createBitmap(textBitmap);
        textBitmap.recycle();
        return true;
    }

    private static native boolean nativeIsBitmapSame(Bitmap bitmap, Bitmap bitmap2);

    public static synchronized void registFontCache(int i3, Typeface typeface) {
        if (i3 == 0 || typeface == null) {
            return;
        }
        try {
            if (fontCache == null) {
                fontCache = new SparseArray<>();
            }
            a aVar = fontCache.get(i3);
            if (aVar == null) {
                a aVar2 = new a();
                aVar2.f38003a = typeface;
                aVar2.f38004b++;
                fontCache.put(i3, aVar2);
            } else {
                aVar.f38004b++;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public static synchronized void removeFontCache(int i3) {
        a aVar = fontCache.get(i3);
        if (aVar == null) {
            return;
        }
        int i10 = aVar.f38004b - 1;
        aVar.f38004b = i10;
        if (i10 == 0) {
            fontCache.remove(i3);
        }
    }

    public static void setContext(Context context) {
        mContext = context;
    }
}

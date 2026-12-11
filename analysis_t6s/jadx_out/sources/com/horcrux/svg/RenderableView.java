package com.horcrux.svg;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.DashPathEffect;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.Shader;
import android.util.Log;
import android.view.View;
import android.view.ViewParent;
import androidx.appcompat.widget.d1;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ColorPropConverter;
import com.facebook.react.bridge.Dynamic;
import com.facebook.react.bridge.JSApplicationIllegalArgumentException;
import com.facebook.react.bridge.JavaOnlyArray;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableType;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.common.ReactConstants;
import com.facebook.react.touch.ReactHitSlopView;
import com.facebook.react.uimanager.PointerEvents;
import com.facebook.react.uimanager.events.RCTEventEmitter;
import com.horcrux.svg.events.SvgOnLayoutEvent;
import com.yalantis.ucrop.view.CropImageView;
import io.netty.handler.codec.http2.Http2CodecUtil;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class RenderableView extends VirtualView implements ReactHitSlopView {
    private static final int CAP_BUTT = 0;
    static final int CAP_ROUND = 1;
    private static final int CAP_SQUARE = 2;
    private static final int FILL_RULE_EVENODD = 0;
    static final int FILL_RULE_NONZERO = 1;
    private static final int JOIN_BEVEL = 2;
    private static final int JOIN_MITER = 0;
    static final int JOIN_ROUND = 1;
    private static final int VECTOR_EFFECT_DEFAULT = 0;
    private static final int VECTOR_EFFECT_NON_SCALING_STROKE = 1;
    static RenderableView contextElement;
    private static final Pattern regex = Pattern.compile("[0-9.-]+");
    public ReadableArray fill;
    public float fillOpacity;
    public Path.FillType fillRule;
    private ArrayList<String> mAttributeList;
    private RenderableView mCaller;
    private int mCurrentColor;
    String mFilter;
    private ArrayList<String> mLastMergedList;
    private ArrayList<Object> mOriginProperties;
    private ArrayList<String> mPropList;
    public ReadableArray stroke;
    public S[] strokeDasharray;
    public float strokeDashoffset;
    public Paint.Cap strokeLinecap;
    public Paint.Join strokeLinejoin;
    public float strokeMiterlimit;
    public float strokeOpacity;
    public S strokeWidth;
    public int vectorEffect;

    public RenderableView(ReactContext reactContext) {
        super(reactContext);
        this.vectorEffect = 0;
        this.strokeWidth = new S(1.0d);
        this.strokeOpacity = 1.0f;
        this.strokeMiterlimit = 4.0f;
        this.strokeDashoffset = CropImageView.DEFAULT_ASPECT_RATIO;
        this.strokeLinecap = Paint.Cap.BUTT;
        this.strokeLinejoin = Paint.Join.MITER;
        this.mCurrentColor = 0;
        this.fillOpacity = 1.0f;
        this.fillRule = Path.FillType.WINDING;
        setPivotX(CropImageView.DEFAULT_ASPECT_RATIO);
        setPivotY(CropImageView.DEFAULT_ASPECT_RATIO);
    }

    private ArrayList<String> getAttributeList() {
        return this.mAttributeList;
    }

    private boolean hasOwnProperty(String str) {
        ArrayList<String> arrayList = this.mAttributeList;
        return arrayList != null && arrayList.contains(str);
    }

    private void setupPaint(Paint paint, float f10, ReadableArray readableArray) {
        float f11;
        float f12;
        int[] iArr;
        float[] fArr;
        int[] iArr2;
        float[] fArr2;
        double d10;
        ReadableArray readableArray2;
        RenderableView renderableView;
        ReadableArray readableArray3;
        int i3 = readableArray.getInt(0);
        char c = 4;
        int i10 = 1;
        if (i3 == 0) {
            if (readableArray.size() != 2) {
                paint.setARGB((int) (readableArray.size() > 4 ? readableArray.getDouble(4) * ((double) f10) * 255.0d : 255.0f * f10), (int) (readableArray.getDouble(1) * 255.0d), (int) (readableArray.getDouble(2) * 255.0d), (int) (readableArray.getDouble(3) * 255.0d));
                return;
            } else {
                int iIntValue = readableArray.getType(1) == ReadableType.Map ? ColorPropConverter.getColor(readableArray.getMap(1), getContext()).intValue() : readableArray.getInt(1);
                paint.setColor((iIntValue & Http2CodecUtil.MAX_FRAME_SIZE_UPPER_BOUND) | (Math.round((iIntValue >>> 24) * f10) << 24));
                return;
            }
        }
        if (i3 != 1) {
            if (i3 == 2) {
                int currentColor = getCurrentColor();
                paint.setColor((Math.round((currentColor >>> 24) * f10) << 24) | (currentColor & Http2CodecUtil.MAX_FRAME_SIZE_UPPER_BOUND));
                return;
            }
            if (i3 != 3) {
                if (i3 != 4 || (renderableView = contextElement) == null || (readableArray3 = renderableView.stroke) == null) {
                    return;
                }
                setupPaint(paint, f10, readableArray3);
                return;
            }
            RenderableView renderableView2 = contextElement;
            if (renderableView2 == null || (readableArray2 = renderableView2.fill) == null) {
                return;
            }
            setupPaint(paint, f10, readableArray2);
            return;
        }
        C1334a definedBrush = getSvgView().getDefinedBrush(readableArray.getString(1));
        if (definedBrush != null) {
            RectF rectF = this.mBox;
            float f13 = this.mScale;
            Brush$BrushType brush$BrushType = definedBrush.f22410a;
            S[] sArr = definedBrush.f22411b;
            boolean z10 = definedBrush.f22412d;
            if (!z10) {
                rectF = new RectF(definedBrush.f22415g);
            }
            float fWidth = rectF.width();
            float fHeight = rectF.height();
            if (z10) {
                f12 = rectF.left;
                f11 = rectF.top;
            } else {
                f11 = 0.0f;
                f12 = 0.0f;
            }
            RectF rectF2 = new RectF(f12, f11, fWidth + f12, f11 + fHeight);
            float fWidth2 = rectF2.width();
            float fHeight2 = rectF2.height();
            float f14 = rectF2.left;
            float f15 = rectF2.top;
            float textSize = paint.getTextSize();
            if (brush$BrushType == Brush$BrushType.PATTERN) {
                double d11 = fWidth2;
                double dA = definedBrush.a(sArr[0], d11, f13, textSize);
                double d12 = fHeight2;
                double dA2 = definedBrush.a(sArr[1], d12, f13, textSize);
                double dA3 = definedBrush.a(sArr[2], d11, f13, textSize);
                double dA4 = definedBrush.a(sArr[3], d12, f13, textSize);
                if (dA3 <= 1.0d || dA4 <= 1.0d) {
                    return;
                }
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap((int) dA3, (int) dA4, Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(bitmapCreateBitmap);
                H h10 = definedBrush.f22416h;
                h10.getClass();
                float f16 = h10.f22371l;
                float f17 = h10.mScale;
                float f18 = h10.f22372m;
                RectF rectF3 = new RectF(f16 * f17, f18 * f17, (f16 + h10.f22373n) * f17, (f18 + h10.f22374o) * f17);
                if (rectF3.width() > CropImageView.DEFAULT_ASPECT_RATIO && rectF3.height() > CropImageView.DEFAULT_ASPECT_RATIO) {
                    RectF rectF4 = new RectF((float) dA, (float) dA2, (float) dA3, (float) dA4);
                    H h11 = definedBrush.f22416h;
                    canvas.concat(F.e(rectF3, rectF4, h11.f22375p, h11.f22376q));
                }
                if (definedBrush.f22413e) {
                    canvas.scale(fWidth2 / f13, fHeight2 / f13);
                }
                definedBrush.f22416h.draw(canvas, new Paint(), f10);
                Matrix matrix = new Matrix();
                Matrix matrix2 = definedBrush.f22414f;
                if (matrix2 != null) {
                    matrix.preConcat(matrix2);
                }
                Shader.TileMode tileMode = Shader.TileMode.REPEAT;
                BitmapShader bitmapShader = new BitmapShader(bitmapCreateBitmap, tileMode, tileMode);
                bitmapShader.setLocalMatrix(matrix);
                paint.setShader(bitmapShader);
                return;
            }
            int size = definedBrush.c.size();
            if (size == 0) {
                p252u2.a.t(ReactConstants.TAG, "Gradient contains no stops");
                return;
            }
            int i11 = size / 2;
            int[] iArr3 = new int[i11];
            float[] fArr3 = new float[i11];
            ReadableArray readableArray4 = definedBrush.c;
            int i12 = 0;
            while (i12 < i11) {
                char c10 = c;
                int i13 = i12 * 2;
                fArr3[i12] = (float) readableArray4.getDouble(i13);
                int i14 = readableArray4.getInt(i13 + 1);
                iArr3[i12] = (i14 & Http2CodecUtil.MAX_FRAME_SIZE_UPPER_BOUND) | (Math.round((i14 >>> 24) * f10) << 24);
                i12++;
                c = c10;
                i10 = i10;
            }
            char c11 = c;
            int i15 = i10;
            if (i11 == i15) {
                int[] iArr4 = new int[2];
                iArr4[0] = iArr3[0];
                iArr4[i15] = iArr3[0];
                float[] fArr4 = new float[2];
                fArr4[0] = fArr3[0];
                fArr4[i15] = fArr3[0];
                p252u2.a.t(ReactConstants.TAG, "Gradient contains only one stop");
                iArr = iArr4;
                fArr = fArr4;
            } else {
                iArr = iArr3;
                fArr = fArr3;
            }
            if (brush$BrushType == Brush$BrushType.LINEAR_GRADIENT) {
                double d13 = fWidth2;
                double d14 = f14;
                double dA5 = definedBrush.a(sArr[0], d13, f13, textSize) + d14;
                double d15 = fHeight2;
                double d16 = f15;
                LinearGradient linearGradient = new LinearGradient((float) dA5, (float) (definedBrush.a(sArr[1], d15, f13, textSize) + d16), (float) (definedBrush.a(sArr[2], d13, f13, textSize) + d14), (float) (definedBrush.a(sArr[3], d15, f13, textSize) + d16), iArr, fArr, Shader.TileMode.CLAMP);
                if (definedBrush.f22414f != null) {
                    Matrix matrix3 = new Matrix();
                    matrix3.preConcat(definedBrush.f22414f);
                    linearGradient.setLocalMatrix(matrix3);
                }
                paint.setShader(linearGradient);
                return;
            }
            int[] iArr5 = iArr;
            float[] fArr5 = fArr;
            if (brush$BrushType == Brush$BrushType.RADIAL_GRADIENT) {
                double d17 = fWidth2;
                double dA6 = definedBrush.a(sArr[2], d17, f13, textSize);
                double d18 = fHeight2;
                double dA7 = definedBrush.a(sArr[3], d18, f13, textSize);
                if (dA6 <= 0.0d || dA7 <= 0.0d) {
                    float[] fArr6 = {fArr5[0], fArr5[fArr5.length - 1]};
                    iArr2 = new int[]{iArr5[iArr5.length - 1], iArr5[iArr5.length - 1]};
                    fArr2 = fArr6;
                    dA6 = d17;
                    d10 = d18;
                } else {
                    fArr2 = fArr5;
                    iArr2 = iArr5;
                    d10 = dA7;
                }
                double d19 = d10 / dA6;
                RadialGradient radialGradient = new RadialGradient((float) (((double) f14) + definedBrush.a(sArr[c11], d17, f13, textSize)), (float) ((((double) f15) / d19) + definedBrush.a(sArr[5], d18 / d19, f13, textSize)), (float) dA6, iArr2, fArr2, Shader.TileMode.CLAMP);
                Matrix matrix4 = new Matrix();
                matrix4.preScale(1.0f, (float) d19);
                Matrix matrix5 = definedBrush.f22414f;
                if (matrix5 != null) {
                    matrix4.preConcat(matrix5);
                }
                radialGradient.setLocalMatrix(matrix4);
                paint.setShader(radialGradient);
            }
        }
    }

    @Override // com.horcrux.svg.VirtualView
    public void draw(Canvas canvas, Paint paint, float f10) {
        float f11 = f10 * this.mOpacity;
        boolean z10 = this.mPath == null;
        if (z10) {
            Path path = getPath(canvas, paint);
            this.mPath = path;
            path.setFillType(this.fillRule);
        }
        boolean z11 = this.vectorEffect == 1;
        Path path2 = this.mPath;
        if (z11) {
            path2 = new Path();
            this.mPath.transform(this.mCTM, path2);
            canvas.setMatrix(null);
        }
        if (z10 || path2 != this.mPath) {
            RectF rectF = new RectF();
            this.mBox = rectF;
            path2.computeBounds(rectF, true);
        }
        RectF rectF2 = new RectF(this.mBox);
        this.mCTM.mapRect(rectF2);
        setClientRect(rectF2);
        clip(canvas, paint);
        if (setupFillPaint(paint, this.fillOpacity * f11)) {
            if (z10) {
                Path path3 = new Path();
                this.mFillPath = path3;
                paint.getFillPath(path2, path3);
            }
            canvas.drawPath(path2, paint);
        }
        if (setupStrokePaint(paint, this.strokeOpacity * f11)) {
            if (z10) {
                Path path4 = new Path();
                this.mStrokePath = path4;
                paint.getFillPath(path2, path4);
            }
            canvas.drawPath(path2, paint);
        }
        renderMarkers(canvas, paint, f11);
    }

    public int getCurrentColor() {
        int i3 = this.mCurrentColor;
        if (i3 != 0) {
            return i3;
        }
        RenderableView renderableView = this.mCaller;
        if (renderableView != null) {
            return renderableView.getCurrentColor();
        }
        ViewParent parent = getParent();
        if (parent instanceof VirtualView) {
            return ((RenderableView) parent).getCurrentColor();
        }
        if (parent instanceof SvgView) {
            return ((SvgView) parent).mCurrentColor;
        }
        return 0;
    }

    @Override // com.facebook.react.views.view.ReactViewGroup, com.facebook.react.touch.ReactHitSlopView
    public Rect getHitSlopRect() {
        if (this.mPointerEvents == PointerEvents.BOX_NONE) {
            return new Rect(Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE);
        }
        return null;
    }

    @Override // com.horcrux.svg.VirtualView
    public abstract Path getPath(Canvas canvas, Paint paint);

    public Region getRegion(Path path, RectF rectF) {
        Region region = new Region();
        region.setPath(path, new Region((int) Math.floor(rectF.left), (int) Math.floor(rectF.top), (int) Math.ceil(rectF.right), (int) Math.ceil(rectF.bottom)));
        return region;
    }

    @Override // com.horcrux.svg.VirtualView
    public int hitTest(float[] fArr) {
        Region region;
        Region region2;
        if (this.mPath == null || !this.mInvertible || this.mPointerEvents == PointerEvents.NONE) {
            return -1;
        }
        float[] fArr2 = new float[2];
        this.mInvMatrix.mapPoints(fArr2, fArr);
        int iRound = Math.round(fArr2[0]);
        int iRound2 = Math.round(fArr2[1]);
        initBounds();
        Region region3 = this.mRegion;
        if ((region3 != null && region3.contains(iRound, iRound2)) || ((region = this.mStrokeRegion) != null && (region.contains(iRound, iRound2) || ((region2 = this.mMarkerRegion) != null && region2.contains(iRound, iRound2))))) {
            if (getClipPath() == null || this.mClipRegion.contains(iRound, iRound2)) {
                return getId();
            }
            return -1;
        }
        return -1;
    }

    public void initBounds() {
        if (this.mRegion == null && this.mFillPath != null) {
            RectF rectF = new RectF();
            this.mFillBounds = rectF;
            this.mFillPath.computeBounds(rectF, true);
            this.mRegion = getRegion(this.mFillPath, this.mFillBounds);
        }
        if (this.mRegion == null && this.mPath != null) {
            RectF rectF2 = new RectF();
            this.mFillBounds = rectF2;
            this.mPath.computeBounds(rectF2, true);
            this.mRegion = getRegion(this.mPath, this.mFillBounds);
        }
        if (this.mStrokeRegion == null && this.mStrokePath != null) {
            RectF rectF3 = new RectF();
            this.mStrokeBounds = rectF3;
            this.mStrokePath.computeBounds(rectF3, true);
            this.mStrokeRegion = getRegion(this.mStrokePath, this.mStrokeBounds);
        }
        if (this.mMarkerRegion == null && this.mMarkerPath != null) {
            RectF rectF4 = new RectF();
            this.mMarkerBounds = rectF4;
            this.mMarkerPath.computeBounds(rectF4, true);
            this.mMarkerRegion = getRegion(this.mMarkerPath, this.mMarkerBounds);
        }
        Path clipPath = getClipPath();
        if (clipPath == null || this.mClipRegionPath == clipPath) {
            return;
        }
        this.mClipRegionPath = clipPath;
        RectF rectF5 = new RectF();
        this.mClipBounds = rectF5;
        clipPath.computeBounds(rectF5, true);
        this.mClipRegion = getRegion(clipPath, this.mClipBounds);
    }

    public void mergeProperties(RenderableView renderableView) {
        this.mCaller = renderableView;
        ArrayList<String> attributeList = renderableView.getAttributeList();
        if (attributeList == null || attributeList.size() == 0) {
            return;
        }
        this.mOriginProperties = new ArrayList<>();
        this.mAttributeList = this.mPropList == null ? new ArrayList<>() : new ArrayList<>(this.mPropList);
        int size = attributeList.size();
        for (int i3 = 0; i3 < size; i3++) {
            try {
                String str = attributeList.get(i3);
                Field field = getClass().getField(str);
                Object obj = field.get(renderableView);
                this.mOriginProperties.add(field.get(this));
                if (!hasOwnProperty(str)) {
                    this.mAttributeList.add(str);
                    field.set(this, obj);
                }
            } catch (Exception e10) {
                throw new IllegalStateException(e10);
            }
        }
        this.mLastMergedList = attributeList;
    }

    public void onReceiveNativeEvent() {
        ((RCTEventEmitter) ((ReactContext) getContext()).getJSModule(RCTEventEmitter.class)).receiveEvent(getId(), SvgOnLayoutEvent.EVENT_NAME, Arguments.createMap());
    }

    @Override // com.horcrux.svg.VirtualView
    public void render(Canvas canvas, Paint paint, float f10) {
        RectF rectF;
        RectF rectF2 = null;
        D d10 = this.mMask != null ? (D) getSvgView().getDefinedMask(this.mMask) : null;
        C1361s c1361s = this.mFilter != null ? (C1361s) getSvgView().getDefinedFilter(this.mFilter) : null;
        if (d10 == null && c1361s == null) {
            draw(canvas, paint, f10);
        } else {
            if (c1361s != null) {
                Paint paint2 = new Paint(2);
                canvas.saveLayer(null, paint2);
                Bitmap currentBitmap = getSvgView().getCurrentBitmap();
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(canvas.getWidth(), canvas.getHeight(), Bitmap.Config.ARGB_8888);
                Canvas canvas2 = new Canvas(bitmapCreateBitmap);
                canvas2.setMatrix(canvas.getMatrix());
                draw(canvas2, paint, f10);
                initBounds();
                RectF clientRect = getClientRect();
                if ((this instanceof C1368z) && clientRect == null) {
                    return;
                }
                HashMap map = c1361s.f22444a;
                map.clear();
                map.put("SourceGraphic", bitmapCreateBitmap);
                map.put("SourceAlpha", FilterUtils.applySourceAlphaFilter(bitmapCreateBitmap));
                map.put("BackgroundImage", currentBitmap);
                map.put("BackgroundAlpha", FilterUtils.applySourceAlphaFilter(currentBitmap));
                Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(bitmapCreateBitmap.getWidth(), bitmapCreateBitmap.getHeight(), bitmapCreateBitmap.getConfig());
                Canvas canvas3 = new Canvas(bitmapCreateBitmap2);
                Rect cropRect = c1361s.f22446d.getCropRect(c1361s, c1361s.f22445b, clientRect);
                int i3 = 0;
                int i10 = 0;
                while (i10 < c1361s.getChildCount()) {
                    View childAt = c1361s.getChildAt(i10);
                    if (childAt instanceof AbstractC1360r) {
                        AbstractC1360r abstractC1360r = (AbstractC1360r) childAt;
                        bitmapCreateBitmap2.eraseColor(i3);
                        FilterRegion filterRegion = abstractC1360r.f22443b;
                        FilterProperties$Units filterProperties$Units = c1361s.c;
                        Rect cropRect2 = filterRegion.getCropRect(abstractC1360r, filterProperties$Units, filterProperties$Units == FilterProperties$Units.USER_SPACE_ON_USE ? new RectF(cropRect) : clientRect);
                        canvas3.drawBitmap(abstractC1360r.b(map, bitmapCreateBitmap), cropRect2, cropRect2, (Paint) null);
                        Bitmap bitmapCopy = bitmapCreateBitmap2.copy(Bitmap.Config.ARGB_8888, true);
                        String str = abstractC1360r.f22442a;
                        if (str != null) {
                            map.put(str, bitmapCopy);
                        }
                        bitmapCreateBitmap = bitmapCopy;
                    } else {
                        Log.e("RNSVG", "Invalid `Filter` child: Filter children can only be `Fe...` components");
                    }
                    i10++;
                    c1361s = c1361s;
                    i3 = 0;
                }
                bitmapCreateBitmap2.eraseColor(i3);
                rectF2 = null;
                canvas3.drawBitmap(bitmapCreateBitmap, cropRect, cropRect, (Paint) null);
                int iSave = canvas.save();
                canvas.setMatrix(null);
                canvas.drawBitmap(bitmapCreateBitmap2, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, paint2);
                canvas.restoreToCount(iSave);
            } else {
                canvas.saveLayer(null, new Paint());
                draw(canvas, paint, f10);
            }
            if (d10 != null) {
                Paint paint3 = new Paint();
                paint3.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
                canvas.saveLayer(rectF2, paint3);
                if (d10.k == MaskView$MaskType.LUMINANCE) {
                    Paint paint4 = new Paint();
                    paint4.setColorFilter(new ColorMatrixColorFilter(new ColorMatrix(new float[]{CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, 0.2125f, 0.7154f, 0.0721f, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO})));
                    canvas.saveLayer(null, paint4);
                } else {
                    canvas.saveLayer(null, paint);
                }
                if (d10.j == Brush$BrushUnits.USER_SPACE_ON_USE) {
                    float fRelativeOnWidth = (float) relativeOnWidth(d10.f22331f);
                    float fRelativeOnHeight = (float) relativeOnHeight(d10.f22332g);
                    rectF = new RectF(fRelativeOnWidth, fRelativeOnHeight, ((float) relativeOnWidth(d10.f22333h)) + fRelativeOnWidth, ((float) relativeOnHeight(d10.f22334i)) + fRelativeOnHeight);
                } else {
                    RectF clientRect2 = getClientRect();
                    if ((this instanceof C1368z) && clientRect2 == null) {
                        return;
                    }
                    this.mInvCTM.mapRect(clientRect2);
                    float fRelativeOnFraction = (float) relativeOnFraction(d10.f22331f, clientRect2.width());
                    float fRelativeOnFraction2 = (float) relativeOnFraction(d10.f22332g, clientRect2.height());
                    float fRelativeOnFraction3 = (float) relativeOnFraction(d10.f22333h, clientRect2.width());
                    float fRelativeOnFraction4 = (float) relativeOnFraction(d10.f22334i, clientRect2.height());
                    float f11 = clientRect2.left + fRelativeOnFraction;
                    float f12 = clientRect2.top + fRelativeOnFraction2;
                    rectF = new RectF(f11, f12, fRelativeOnFraction3 + f11, fRelativeOnFraction4 + f12);
                }
                canvas.clipRect(rectF);
                d10.draw(canvas, paint, 1.0f);
                canvas.restore();
                canvas.saveLayer(null, paint3);
                canvas.clipRect(rectF);
                d10.draw(canvas, paint, 1.0f);
                canvas.restore();
                canvas.restore();
            }
            canvas.restore();
        }
        updateShadowNodeMetrics();
    }

    /* JADX WARN: Code duplicated, block: B:22:0x00b8 A[PHI: r7 r9
  0x00b8: PHI (r7v26 com.horcrux.svg.I) = (r7v20 com.horcrux.svg.I), (r7v22 com.horcrux.svg.I), (r7v34 com.horcrux.svg.I) binds: [B:38:0x0114, B:30:0x00f2, B:21:0x00b6] A[DONT_GENERATE, DONT_INLINE]
  0x00b8: PHI (r9v12 com.horcrux.svg.I) = (r9v8 com.horcrux.svg.I), (r9v8 com.horcrux.svg.I), (r9v21 com.horcrux.svg.I) binds: [B:38:0x0114, B:30:0x00f2, B:21:0x00b6] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:25:0x00c0 A[PHI: r9 r10
  0x00c0: PHI (r9v9 com.horcrux.svg.I) = (r9v8 com.horcrux.svg.I), (r9v8 com.horcrux.svg.I), (r9v21 com.horcrux.svg.I) binds: [B:41:0x011b, B:33:0x00f9, B:24:0x00be] A[DONT_GENERATE, DONT_INLINE]
  0x00c0: PHI (r10v8 com.horcrux.svg.I) = (r10v5 com.horcrux.svg.I), (r10v7 com.horcrux.svg.I), (r10v15 com.horcrux.svg.I) binds: [B:41:0x011b, B:33:0x00f9, B:24:0x00be] A[DONT_GENERATE, DONT_INLINE]] */
    public void renderMarkers(Canvas canvas, Paint paint, float f10) {
        char c;
        int i3;
        int i10;
        C c10;
        I i11;
        I iC;
        I iC2;
        I iC3;
        I iC4;
        I i12;
        I iC5;
        long j;
        C c11 = (C) getSvgView().getDefinedMarker(this.mMarkerStart);
        C c12 = (C) getSvgView().getDefinedMarker(this.mMarkerMid);
        C c13 = (C) getSvgView().getDefinedMarker(this.mMarkerEnd);
        ArrayList<E> arrayList = this.elements;
        if (arrayList != null) {
            if (c11 == null && c12 == null && c13 == null) {
                return;
            }
            contextElement = this;
            L.f22384d = new ArrayList();
            char c14 = 0;
            L.f22385e = 0;
            L.f22386f = new I(0.0d, 0.0d);
            L.f22387g = new I(0.0d, 0.0d);
            Iterator<E> it = arrayList.iterator();
            while (true) {
                c = 4;
                i3 = 3;
                i10 = 2;
                if (!it.hasNext()) {
                    break;
                }
                E next = it.next();
                char c15 = c14;
                I[] iArr = next.f22340b;
                int[] iArr2 = K.f22383b;
                I i13 = null;
                ElementType elementType = next.f22339a;
                int i14 = iArr2[elementType.ordinal()];
                if (i14 == 1) {
                    i11 = iArr[2];
                    I iC6 = L.c(iArr[c15], L.f22386f);
                    iC = L.c(iArr[2], iArr[1]);
                    if (L.b(iC6)) {
                        I i15 = iArr[c15];
                        I i16 = iArr[1];
                        I i17 = iArr[2];
                        iC2 = L.c(i16, i15);
                        iC3 = L.c(i17, i16);
                        if (L.b(iC2)) {
                            iC2 = iC3;
                        } else if (L.b(iC3)) {
                            iC3 = iC2;
                        }
                    } else if (L.b(iC)) {
                        I i18 = L.f22386f;
                        I i19 = iArr[c15];
                        I i20 = iArr[1];
                        iC2 = L.c(i19, i18);
                        iC3 = L.c(i20, i19);
                        if (L.b(iC2)) {
                            iC2 = iC3;
                        } else if (L.b(iC3)) {
                            iC3 = iC2;
                        }
                    } else {
                        i13 = iC6;
                        i12 = i11;
                        iC4 = iC;
                        iC5 = i13;
                    }
                    I i21 = iC2;
                    iC4 = iC3;
                    i12 = i11;
                    iC5 = i21;
                } else if (i14 == 2) {
                    i11 = iArr[1];
                    I i22 = L.f22386f;
                    I i23 = iArr[c15];
                    iC2 = L.c(i23, i22);
                    iC3 = L.c(i11, i23);
                    if (L.b(iC2)) {
                        iC2 = iC3;
                    } else if (L.b(iC3)) {
                        iC3 = iC2;
                    }
                    I i24 = iC2;
                    iC4 = iC3;
                    i12 = i11;
                    iC5 = i24;
                } else if (i14 == 3 || i14 == 4) {
                    i12 = iArr[c15];
                    iC5 = L.c(i12, L.f22386f);
                    iC4 = L.c(i12, L.f22386f);
                } else if (i14 != 5) {
                    i11 = null;
                    iC = null;
                    i12 = i11;
                    iC4 = iC;
                    iC5 = i13;
                } else {
                    i12 = L.f22387g;
                    iC5 = L.c(i12, L.f22386f);
                    iC4 = L.c(i12, L.f22386f);
                }
                L.f22389i = iC5;
                int i25 = L.f22385e;
                if (i25 > 0) {
                    RNSVGMarkerType rNSVGMarkerType = i25 == 1 ? RNSVGMarkerType.kStartMarker : RNSVGMarkerType.kMidMarker;
                    L.f22384d.add(new L(rNSVGMarkerType, L.f22386f, L.a(rNSVGMarkerType)));
                }
                L.f22388h = iC4;
                L.f22386f = i12;
                if (elementType == ElementType.kCGPathElementMoveToPoint) {
                    L.f22387g = next.f22340b[c15];
                } else {
                    if (elementType == ElementType.kCGPathElementCloseSubpath) {
                        j = 0;
                        L.f22387g = new I(0.0d, 0.0d);
                    }
                    L.f22385e++;
                    c14 = c15;
                    c11 = c11;
                }
                j = 0;
                L.f22385e++;
                c14 = c15;
                c11 = c11;
            }
            C c16 = c11;
            char c17 = c14;
            int i26 = 1;
            RNSVGMarkerType rNSVGMarkerType2 = RNSVGMarkerType.kEndMarker;
            L.f22384d.add(new L(rNSVGMarkerType2, L.f22386f, L.a(rNSVGMarkerType2)));
            ArrayList arrayList2 = L.f22384d;
            S s10 = this.strokeWidth;
            float fRelativeOnOther = (float) (s10 != null ? relativeOnOther(s10) : 1.0d);
            this.mMarkerPath = new Path();
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                L l3 = (L) it2.next();
                int i27 = O.f22405a[l3.f22390a.ordinal()];
                int i28 = i26;
                if (i27 == i28) {
                    c10 = c16;
                } else if (i27 != i10) {
                    c10 = i27 != i3 ? null : c13;
                } else {
                    c10 = c12;
                }
                if (c10 == null) {
                    i26 = i28;
                } else {
                    Matrix matrix = c10.f22324r;
                    int iSaveAndSetupCanvas = c10.saveAndSetupCanvas(canvas, c10.mCTM);
                    matrix.reset();
                    I i29 = l3.f22391b;
                    char c18 = c;
                    matrix.setTranslate((float) i29.f22379a, (float) i29.f22380b);
                    double d10 = "auto".equals(c10.k) ? -1.0d : Double.parseDouble(c10.k);
                    matrix.preRotate(((float) (d10 == -1.0d ? l3.c : d10)) + 180.0f);
                    if ("strokeWidth".equals(c10.j)) {
                        float f11 = fRelativeOnOther / c10.mScale;
                        matrix.preScale(f11, f11);
                    }
                    RectF rectF = new RectF(CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, (float) c10.relativeOnWidth(c10.f22316h), (float) c10.relativeOnHeight(c10.f22317i));
                    if (c10.f22322p != null) {
                        float f12 = c10.f22318l;
                        float f13 = c10.mScale;
                        float f14 = c10.f22319m;
                        float[] fArr = new float[9];
                        F.e(new RectF(f12 * f13, f14 * f13, (f12 + c10.f22320n) * f13, (f14 + c10.f22321o) * f13), rectF, c10.f22322p, c10.f22323q).getValues(fArr);
                        matrix.preScale(fArr[c17], fArr[c18]);
                    }
                    matrix.preTranslate((float) (-c10.relativeOnWidth(c10.f22314f)), (float) (-c10.relativeOnHeight(c10.f22315g)));
                    canvas.concat(matrix);
                    c10.b(canvas, paint, f10);
                    c10.restoreCanvas(canvas, iSaveAndSetupCanvas);
                    this.mMarkerPath.addPath(c10.getPath(canvas, paint), matrix);
                    c = c18;
                    it2 = it2;
                    c12 = c12;
                    i3 = 3;
                    i10 = 2;
                    i26 = 1;
                }
            }
            contextElement = null;
        }
    }

    public void resetProperties() {
        ArrayList<String> arrayList = this.mLastMergedList;
        if (arrayList == null || this.mOriginProperties == null) {
            return;
        }
        try {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                getClass().getField(this.mLastMergedList.get(size)).set(this, this.mOriginProperties.get(size));
            }
            this.mLastMergedList = null;
            this.mOriginProperties = null;
            this.mAttributeList = this.mPropList;
            this.mCaller = null;
        } catch (Exception e10) {
            throw new IllegalStateException(e10);
        }
    }

    public void setCurrentColor(Integer num) {
        this.mCurrentColor = num != null ? num.intValue() : 0;
        invalidate();
        clearChildCache();
    }

    public void setFill(Dynamic dynamic) {
        if (dynamic == null || dynamic.isNull()) {
            this.fill = null;
            invalidate();
            return;
        }
        ReadableType type = dynamic.getType();
        if (type.equals(ReadableType.Map)) {
            setFill(dynamic.asMap());
            return;
        }
        int i3 = 0;
        if (type.equals(ReadableType.Number)) {
            this.fill = JavaOnlyArray.of(0, Integer.valueOf(dynamic.asInt()));
        } else if (type.equals(ReadableType.Array)) {
            this.fill = dynamic.asArray();
        } else {
            JavaOnlyArray javaOnlyArray = new JavaOnlyArray();
            javaOnlyArray.pushInt(0);
            Matcher matcher = regex.matcher(dynamic.asString());
            while (matcher.find()) {
                double d10 = Double.parseDouble(matcher.group());
                int i10 = i3 + 1;
                if (i3 < 3) {
                    d10 /= 255.0d;
                }
                javaOnlyArray.pushDouble(d10);
                i3 = i10;
            }
            this.fill = javaOnlyArray;
        }
        invalidate();
    }

    public void setFillOpacity(float f10) {
        this.fillOpacity = f10;
        invalidate();
    }

    public void setFillRule(int i3) {
        if (i3 == 0) {
            this.fillRule = Path.FillType.EVEN_ODD;
        } else if (i3 != 1) {
            throw new JSApplicationIllegalArgumentException(d1.m(i3, "fillRule ", " unrecognized"));
        }
        invalidate();
    }

    public void setFilter(String str) {
        this.mFilter = str;
        invalidate();
    }

    @Override // android.view.View
    public void setId(int i3) {
        super.setId(i3);
        VirtualViewManager.setRenderableView(i3, this);
    }

    public void setPropList(ReadableArray readableArray) {
        if (readableArray != null) {
            ArrayList<String> arrayList = new ArrayList<>();
            this.mAttributeList = arrayList;
            this.mPropList = arrayList;
            for (int i3 = 0; i3 < readableArray.size(); i3++) {
                this.mPropList.add(readableArray.getString(i3));
            }
        }
        invalidate();
    }

    public void setStroke(Dynamic dynamic) {
        if (dynamic == null || dynamic.isNull()) {
            this.stroke = null;
            invalidate();
            return;
        }
        if (dynamic.getType().equals(ReadableType.Map)) {
            setStroke(dynamic.asMap());
            return;
        }
        ReadableType type = dynamic.getType();
        int i3 = 0;
        if (type.equals(ReadableType.Number)) {
            this.stroke = JavaOnlyArray.of(0, Integer.valueOf(dynamic.asInt()));
        } else if (type.equals(ReadableType.Array)) {
            this.stroke = dynamic.asArray();
        } else {
            JavaOnlyArray javaOnlyArray = new JavaOnlyArray();
            javaOnlyArray.pushInt(0);
            Matcher matcher = regex.matcher(dynamic.asString());
            while (matcher.find()) {
                double d10 = Double.parseDouble(matcher.group());
                int i10 = i3 + 1;
                if (i3 < 3) {
                    d10 /= 255.0d;
                }
                javaOnlyArray.pushDouble(d10);
                i3 = i10;
            }
            this.stroke = javaOnlyArray;
        }
        invalidate();
    }

    public void setStrokeDasharray(Dynamic dynamic) {
        ArrayList arrayListA = S.a(dynamic);
        if (arrayListA != null) {
            if (arrayListA.size() % 2 == 1) {
                arrayListA.addAll(arrayListA);
            }
            this.strokeDasharray = (S[]) arrayListA.toArray(new S[0]);
        } else {
            this.strokeDasharray = null;
        }
        invalidate();
    }

    public void setStrokeDashoffset(float f10) {
        this.strokeDashoffset = f10 * this.mScale;
        invalidate();
    }

    public void setStrokeLinecap(int i3) {
        if (i3 == 0) {
            this.strokeLinecap = Paint.Cap.BUTT;
        } else if (i3 == 1) {
            this.strokeLinecap = Paint.Cap.ROUND;
        } else {
            if (i3 != 2) {
                throw new JSApplicationIllegalArgumentException(d1.m(i3, "strokeLinecap ", " unrecognized"));
            }
            this.strokeLinecap = Paint.Cap.SQUARE;
        }
        invalidate();
    }

    public void setStrokeLinejoin(int i3) {
        if (i3 == 0) {
            this.strokeLinejoin = Paint.Join.MITER;
        } else if (i3 == 1) {
            this.strokeLinejoin = Paint.Join.ROUND;
        } else {
            if (i3 != 2) {
                throw new JSApplicationIllegalArgumentException(d1.m(i3, "strokeLinejoin ", " unrecognized"));
            }
            this.strokeLinejoin = Paint.Join.BEVEL;
        }
        invalidate();
    }

    public void setStrokeMiterlimit(float f10) {
        this.strokeMiterlimit = f10;
        invalidate();
    }

    public void setStrokeOpacity(float f10) {
        this.strokeOpacity = f10;
        invalidate();
    }

    public void setStrokeWidth(Dynamic dynamic) {
        this.strokeWidth = dynamic.isNull() ? new S(1.0d) : S.b(dynamic);
        invalidate();
    }

    public void setVectorEffect(int i3) {
        this.vectorEffect = i3;
        invalidate();
    }

    public boolean setupFillPaint(Paint paint, float f10) {
        ReadableArray readableArray = this.fill;
        if (readableArray == null || readableArray.size() <= 0) {
            return false;
        }
        paint.reset();
        paint.setFlags(385);
        paint.setStyle(Paint.Style.FILL);
        setupPaint(paint, f10, this.fill);
        return true;
    }

    public boolean setupStrokePaint(Paint paint, float f10) {
        ReadableArray readableArray;
        paint.reset();
        double dRelativeOnOther = relativeOnOther(this.strokeWidth);
        if (dRelativeOnOther == 0.0d || (readableArray = this.stroke) == null || readableArray.size() == 0) {
            return false;
        }
        paint.setFlags(385);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(this.strokeLinecap);
        paint.setStrokeJoin(this.strokeLinejoin);
        paint.setStrokeMiter(this.strokeMiterlimit * this.mScale);
        paint.setStrokeWidth((float) dRelativeOnOther);
        setupPaint(paint, f10, this.stroke);
        S[] sArr = this.strokeDasharray;
        if (sArr == null) {
            return true;
        }
        int length = sArr.length;
        float[] fArr = new float[length];
        for (int i3 = 0; i3 < length; i3++) {
            fArr[i3] = (float) relativeOnOther(this.strokeDasharray[i3]);
        }
        paint.setPathEffect(new DashPathEffect(fArr, this.strokeDashoffset));
        return true;
    }

    public void updateShadowNodeMetrics() {
        RectF clientRect = getClientRect();
        if (this.stateWrapper == null || clientRect == null) {
            return;
        }
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putDouble("x", clientRect.left / this.mScale);
        writableMapCreateMap.putDouble("y", clientRect.top / this.mScale);
        writableMapCreateMap.putDouble("width", clientRect.width() / this.mScale);
        writableMapCreateMap.putDouble("height", clientRect.height() / this.mScale);
        this.stateWrapper.updateState(writableMapCreateMap);
    }

    public void setFill(ReadableMap readableMap) {
        if (readableMap == null) {
            this.fill = null;
            invalidate();
            return;
        }
        int i3 = readableMap.getInt("type");
        if (i3 == 0) {
            ReadableType type = readableMap.getType("payload");
            if (type.equals(ReadableType.Number)) {
                this.fill = JavaOnlyArray.of(0, Integer.valueOf(readableMap.getInt("payload")));
            } else if (type.equals(ReadableType.Map)) {
                this.fill = JavaOnlyArray.of(0, readableMap.getMap("payload"));
            }
        } else if (i3 == 1) {
            this.fill = JavaOnlyArray.of(1, readableMap.getString("brushRef"));
        } else {
            this.fill = JavaOnlyArray.of(Integer.valueOf(i3));
        }
        invalidate();
    }

    public void setStroke(ReadableMap readableMap) {
        if (readableMap == null) {
            this.stroke = null;
            invalidate();
            return;
        }
        int i3 = readableMap.getInt("type");
        if (i3 == 0) {
            ReadableType type = readableMap.getType("payload");
            if (type.equals(ReadableType.Number)) {
                this.stroke = JavaOnlyArray.of(0, Integer.valueOf(readableMap.getInt("payload")));
            } else if (type.equals(ReadableType.Map)) {
                this.stroke = JavaOnlyArray.of(0, readableMap.getMap("payload"));
            }
        } else if (i3 == 1) {
            this.stroke = JavaOnlyArray.of(1, readableMap.getString("brushRef"));
        } else {
            this.stroke = JavaOnlyArray.of(Integer.valueOf(i3));
        }
        invalidate();
    }
}

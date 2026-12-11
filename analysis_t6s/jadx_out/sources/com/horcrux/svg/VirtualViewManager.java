package com.horcrux.svg;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Path;
import android.util.SparseArray;
import android.view.ViewParent;
import com.facebook.react.bridge.Dynamic;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableType;
import com.facebook.react.uimanager.DisplayMetricsHolder;
import com.facebook.react.uimanager.LayoutShadowNode;
import com.facebook.react.uimanager.MatrixMathHelper;
import com.facebook.react.uimanager.PixelUtil;
import com.facebook.react.uimanager.PointerEvents;
import com.facebook.react.uimanager.ReactStylesDiffMap;
import com.facebook.react.uimanager.StateWrapper;
import com.facebook.react.uimanager.ThemedReactContext;
import com.facebook.react.uimanager.TransformHelper;
import com.facebook.react.uimanager.ViewGroupManager;
import com.facebook.react.uimanager.ViewManagerDelegate;
import com.facebook.react.uimanager.ViewProps;
import com.facebook.react.uimanager.annotations.ReactProp;
import com.horcrux.svg.VirtualView;
import com.yalantis.ucrop.view.CropImageView;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
class VirtualViewManager<V extends VirtualView> extends ViewGroupManager<VirtualView> {
    private static final float CAMERA_DISTANCE_NORMALIZATION_MULTIPLIER = 5.0f;
    private static final int PERSPECTIVE_ARRAY_INVERTED_CAMERA_DISTANCE_INDEX = 2;
    protected final String mClassName;
    protected ViewManagerDelegate<V> mDelegate;
    protected final SVGClass svgClass;
    private static final MatrixMathHelper.MatrixDecompositionContext sMatrixDecompositionContext = new MatrixMathHelper.MatrixDecompositionContext();
    private static final double[] sTransformDecompositionArray = new double[16];
    private static final SparseArray<RenderableView> mTagToRenderableView = new SparseArray<>();
    private static final SparseArray<Runnable> mTagToRunnable = new SparseArray<>();

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public enum SVGClass {
        RNSVGGroup,
        RNSVGPath,
        RNSVGText,
        RNSVGTSpan,
        RNSVGTextPath,
        RNSVGImage,
        RNSVGCircle,
        RNSVGEllipse,
        RNSVGLine,
        RNSVGRect,
        RNSVGClipPath,
        RNSVGDefs,
        RNSVGUse,
        RNSVGSymbol,
        RNSVGLinearGradient,
        RNSVGRadialGradient,
        RNSVGPattern,
        RNSVGMask,
        RNSVGFilter,
        RNSVGFeBlend,
        RNSVGFeColorMatrix,
        RNSVGFeComposite,
        RNSVGFeFlood,
        RNSVGFeGaussianBlur,
        RNSVGFeMerge,
        RNSVGFeOffset,
        RNSVGMarker,
        RNSVGForeignObject
    }

    public VirtualViewManager(SVGClass sVGClass) {
        this.svgClass = sVGClass;
        this.mClassName = sVGClass.toString();
    }

    public static RenderableView getRenderableViewByTag(int i3) {
        return mTagToRenderableView.get(i3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void invalidateSvgView(V v3) {
        SvgView svgView = v3.getSvgView();
        if (svgView != null) {
            svgView.invalidate();
        }
        if (v3 instanceof E0) {
            E0 e10 = (E0) v3;
            ViewParent parent = e10.getParent();
            while (parent instanceof E0) {
                e10 = (E0) parent;
                parent = e10.getParent();
            }
            e10.clearChildCache();
        }
    }

    public static void runWhenViewIsAvailable(int i3, Runnable runnable) {
        mTagToRunnable.put(i3, runnable);
    }

    private static float sanitizeFloatPropertyValue(float f10) {
        if (f10 >= -3.4028235E38f && f10 <= Float.MAX_VALUE) {
            return f10;
        }
        if (f10 < -3.4028235E38f || f10 == Float.NEGATIVE_INFINITY) {
            return -3.4028235E38f;
        }
        if (f10 > Float.MAX_VALUE || f10 == Float.POSITIVE_INFINITY) {
            return Float.MAX_VALUE;
        }
        if (Float.isNaN(f10)) {
            return CropImageView.DEFAULT_ASPECT_RATIO;
        }
        throw new IllegalStateException("Invalid float property value: " + f10);
    }

    public static void setRenderableView(int i3, RenderableView renderableView) {
        mTagToRenderableView.put(i3, renderableView);
        SparseArray<Runnable> sparseArray = mTagToRunnable;
        Runnable runnable = sparseArray.get(i3);
        if (runnable != null) {
            runnable.run();
            sparseArray.delete(i3);
        }
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public ViewManagerDelegate getDelegate() {
        return this.mDelegate;
    }

    @Override // com.facebook.react.uimanager.ViewManager, com.facebook.react.bridge.NativeModule
    public String getName() {
        return this.mClassName;
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager, com.facebook.react.uimanager.ViewManager
    public Class<? extends LayoutShadowNode> getShadowNodeClass() {
        return I0.class;
    }

    @ReactProp(name = "clipPath")
    public void setClipPath(V v3, String str) {
        v3.setClipPath(str);
    }

    @ReactProp(name = "clipRule")
    public void setClipRule(V v3, int i3) {
        v3.setClipRule(i3);
    }

    @ReactProp(name = ViewProps.DISPLAY)
    public void setDisplay(V v3, String str) {
        v3.setDisplay(str);
    }

    @ReactProp(name = "markerEnd")
    public void setMarkerEnd(V v3, String str) {
        v3.setMarkerEnd(str);
    }

    @ReactProp(name = "markerMid")
    public void setMarkerMid(V v3, String str) {
        v3.setMarkerMid(str);
    }

    @ReactProp(name = "markerStart")
    public void setMarkerStart(V v3, String str) {
        v3.setMarkerStart(str);
    }

    @ReactProp(name = "mask")
    public void setMask(V v3, String str) {
        v3.setMask(str);
    }

    @ReactProp(name = "matrix")
    public void setMatrix(V v3, Dynamic dynamic) {
        v3.setMatrix(dynamic);
    }

    @ReactProp(name = "name")
    public void setName(V v3, String str) {
        v3.setName(str);
    }

    @ReactProp(defaultFloat = 1.0f, name = ViewProps.OPACITY)
    public void setOpacity(V v3, float f10) {
        v3.setOpacity(f10);
    }

    @ReactProp(name = ViewProps.POINTER_EVENTS)
    public void setPointerEvents(V v3, String str) {
        if (str == null) {
            v3.setPointerEvents(PointerEvents.AUTO);
        } else {
            v3.setPointerEvents(PointerEvents.valueOf(str.toUpperCase(Locale.US).replace("-", "_")));
        }
    }

    @ReactProp(name = "responsible")
    public void setResponsible(V v3, boolean z10) {
        v3.setResponsible(z10);
    }

    public void setTransformProperty(VirtualView virtualView, ReadableArray readableArray) {
        if (readableArray == null) {
            virtualView.setTranslationX(PixelUtil.toPixelFromDIP(CropImageView.DEFAULT_ASPECT_RATIO));
            virtualView.setTranslationY(PixelUtil.toPixelFromDIP(CropImageView.DEFAULT_ASPECT_RATIO));
            virtualView.setRotation(CropImageView.DEFAULT_ASPECT_RATIO);
            virtualView.setRotationX(CropImageView.DEFAULT_ASPECT_RATIO);
            virtualView.setRotationY(CropImageView.DEFAULT_ASPECT_RATIO);
            virtualView.setScaleX(1.0f);
            virtualView.setScaleY(1.0f);
            virtualView.setCameraDistance(CropImageView.DEFAULT_ASPECT_RATIO);
            return;
        }
        MatrixMathHelper.MatrixDecompositionContext matrixDecompositionContext = sMatrixDecompositionContext;
        matrixDecompositionContext.reset();
        double[] dArr = sTransformDecompositionArray;
        TransformHelper.processTransform(readableArray, dArr, virtualView.getWidth(), virtualView.getHeight(), null, false);
        MatrixMathHelper.decomposeMatrix(dArr, matrixDecompositionContext);
        virtualView.setTranslationX(PixelUtil.toPixelFromDIP(sanitizeFloatPropertyValue((float) matrixDecompositionContext.translation[0])));
        virtualView.setTranslationY(PixelUtil.toPixelFromDIP(sanitizeFloatPropertyValue((float) matrixDecompositionContext.translation[1])));
        virtualView.setRotation(sanitizeFloatPropertyValue((float) matrixDecompositionContext.rotationDegrees[2]));
        virtualView.setRotationX(sanitizeFloatPropertyValue((float) matrixDecompositionContext.rotationDegrees[0]));
        virtualView.setRotationY(sanitizeFloatPropertyValue((float) matrixDecompositionContext.rotationDegrees[1]));
        virtualView.setScaleX(sanitizeFloatPropertyValue((float) matrixDecompositionContext.scale[0]));
        virtualView.setScaleY(sanitizeFloatPropertyValue((float) matrixDecompositionContext.scale[1]));
        double[] dArr2 = matrixDecompositionContext.perspective;
        if (dArr2.length > 2) {
            float f10 = (float) dArr2[2];
            if (f10 == CropImageView.DEFAULT_ASPECT_RATIO) {
                f10 = 7.8125E-4f;
            }
            float f11 = (-1.0f) / f10;
            float f12 = DisplayMetricsHolder.getScreenDisplayMetrics().density;
            virtualView.setCameraDistance(f12 * f12 * f11 * CAMERA_DISTANCE_NORMALIZATION_MULTIPLIER);
        }
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public void addEventEmitters(ThemedReactContext themedReactContext, VirtualView virtualView) {
        super.addEventEmitters(themedReactContext, virtualView);
        virtualView.setOnHierarchyChangeListener(new H0(this));
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager, com.facebook.react.uimanager.ViewManager
    public LayoutShadowNode createShadowNodeInstance() {
        return new I0();
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public VirtualView createViewInstance(ThemedReactContext themedReactContext) {
        switch (this.svgClass) {
            case RNSVGGroup:
                return new C1366x(themedReactContext);
            case RNSVGPath:
                G g3 = new G(themedReactContext);
                F.f22350a = g3.mScale;
                g3.f22364a = new Path();
                return g3;
            case RNSVGText:
                return new E0(themedReactContext);
            case RNSVGTSpan:
                return new C0(themedReactContext);
            case RNSVGTextPath:
                D0 d10 = new D0(themedReactContext);
                TextProperties$TextPathMethod textProperties$TextPathMethod = TextProperties$TextPathMethod.align;
                TextProperties$TextPathSpacing textProperties$TextPathSpacing = TextProperties$TextPathSpacing.auto;
                return d10;
            case RNSVGImage:
                return new C1368z(themedReactContext);
            case RNSVGCircle:
                return new C1336b(themedReactContext);
            case RNSVGEllipse:
                return new C1346g(themedReactContext);
            case RNSVGLine:
                return new A(themedReactContext);
            case RNSVGRect:
                return new N(themedReactContext);
            case RNSVGClipPath:
                return new C1338c(themedReactContext);
            case RNSVGDefs:
                return new C1344f(themedReactContext);
            case RNSVGUse:
                return new F0(themedReactContext);
            case RNSVGSymbol:
                return new A0(themedReactContext);
            case RNSVGLinearGradient:
                B b10 = new B(themedReactContext);
                b10.f22311g = null;
                return b10;
            case RNSVGRadialGradient:
                M m2 = new M(themedReactContext);
                m2.f22399i = null;
                return m2;
            case RNSVGPattern:
                H h10 = new H(themedReactContext);
                h10.f22377r = null;
                return h10;
            case RNSVGMask:
                return new D(themedReactContext);
            case RNSVGFilter:
                return new C1361s(themedReactContext);
            case RNSVGFeBlend:
                C1350i c1350i = new C1350i(themedReactContext);
                S s10 = new S(0.0d);
                FilterRegion filterRegion = c1350i.f22443b;
                filterRegion.mX = s10;
                filterRegion.mY = new S(0.0d);
                filterRegion.mW = new S("100%");
                filterRegion.mH = new S("100%");
                return c1350i;
            case RNSVGFeColorMatrix:
                return new C1353k(themedReactContext);
            case RNSVGFeComposite:
                return new C1355m(themedReactContext);
            case RNSVGFeFlood:
                C1356n c1356n = new C1356n(themedReactContext);
                c1356n.f22437d = 1.0f;
                return c1356n;
            case RNSVGFeGaussianBlur:
                return new C1357o(themedReactContext);
            case RNSVGFeMerge:
                return new C1358p(themedReactContext);
            case RNSVGFeOffset:
                return new C1359q(themedReactContext);
            case RNSVGMarker:
                C c = new C(themedReactContext);
                c.f22324r = new Matrix();
                return c;
            case RNSVGForeignObject:
                C1364v c1364v = new C1364v(themedReactContext);
                c1364v.j = new Canvas(Bitmap.createBitmap(1, 1, Bitmap.Config.ARGB_8888));
                return c1364v;
            default:
                throw new IllegalStateException("Unexpected type " + this.svgClass.toString());
        }
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public void onAfterUpdateTransaction(VirtualView virtualView) {
        super.onAfterUpdateTransaction(virtualView);
        invalidateSvgView(virtualView);
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public void onDropViewInstance(VirtualView virtualView) {
        super.onDropViewInstance(virtualView);
        mTagToRenderableView.remove(virtualView.getId());
    }

    public void setMatrix(V v3, ReadableArray readableArray) {
        v3.setMatrix(readableArray);
    }

    @Override // com.facebook.react.uimanager.BaseViewManager
    public void setTransform(VirtualView virtualView, ReadableArray readableArray) {
        setTransformProperty(virtualView, readableArray);
        Matrix matrix = virtualView.getMatrix();
        virtualView.mMatrix = matrix;
        virtualView.mInvertible = matrix.invert(virtualView.mInvMatrix);
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public Object updateState(VirtualView virtualView, ReactStylesDiffMap reactStylesDiffMap, StateWrapper stateWrapper) {
        virtualView.setStateWrapper(stateWrapper);
        return super.updateState(virtualView, reactStylesDiffMap, stateWrapper);
    }

    @ReactProp(name = ViewProps.TRANSFORM)
    public void setTransform(V v3, Dynamic dynamic) {
        if (dynamic.getType() != ReadableType.Array) {
            return;
        }
        setTransform((VirtualView) v3, dynamic.asArray());
    }
}

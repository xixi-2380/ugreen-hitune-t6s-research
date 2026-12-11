package com.facebook.react.uimanager;

import com.facebook.react.bridge.NativeArray;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableType;
import com.facebook.react.common.ReactConstants;
import com.facebook.react.internal.featureflags.ReactNativeFeatureFlags;
import com.yalantis.ucrop.view.CropImageView;
import kotlin.Metadata;
import kotlin.jvm.internal.h;
import kotlin.text.q;
import kotlin.text.x;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0013\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0007¢\u0006\u0004\b\u0010\u0010\u0011J9\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u000bH\u0007¢\u0006\u0004\b\u0010\u0010\u0016JA\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0018\u001a\u00020\u0017H\u0007¢\u0006\u0004\b\u0010\u0010\u0019J\u001f\u0010\u001c\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ3\u0010\u001e\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ:\u0010!\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020 2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010 H\u0083 ¢\u0006\u0004\b!\u0010\"R\u001a\u0010$\u001a\b\u0012\u0004\u0012\u00020\r0#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%¨\u0006&"}, d2 = {"Lcom/facebook/react/uimanager/TransformHelper;", "", "<init>", "()V", "Lcom/facebook/react/bridge/ReadableMap;", "transformMap", "", "key", "", "convertToRadians", "(Lcom/facebook/react/bridge/ReadableMap;Ljava/lang/String;)D", "Lcom/facebook/react/bridge/ReadableArray;", "transforms", "", "result", "Lkotlin/m;", "processTransform", "(Lcom/facebook/react/bridge/ReadableArray;[D)V", "", "viewWidth", "viewHeight", ViewProps.TRANSFORM_ORIGIN, "(Lcom/facebook/react/bridge/ReadableArray;[DFFLcom/facebook/react/bridge/ReadableArray;)V", "", "allowPercentageResolution", "(Lcom/facebook/react/bridge/ReadableArray;[DFFLcom/facebook/react/bridge/ReadableArray;Z)V", "stringValue", "dimension", "parseTranslateValue", "(Ljava/lang/String;D)D", "getTranslateForTransformOrigin", "(FFLcom/facebook/react/bridge/ReadableArray;Z)[D", "Lcom/facebook/react/bridge/NativeArray;", "nativeProcessTransform", "(Lcom/facebook/react/bridge/NativeArray;[DFFLcom/facebook/react/bridge/NativeArray;)V", "Ljava/lang/ThreadLocal;", "helperMatrix", "Ljava/lang/ThreadLocal;", "ReactAndroid_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class TransformHelper {
    public static final TransformHelper INSTANCE = new TransformHelper();
    private static final ThreadLocal<double[]> helperMatrix = new ThreadLocal<double[]>() { // from class: com.facebook.react.uimanager.TransformHelper$helperMatrix$1
        @Override // java.lang.ThreadLocal
        public double[] initialValue() {
            return new double[16];
        }
    };

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ReadableType.values().length];
            try {
                iArr[ReadableType.Number.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ReadableType.String.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private TransformHelper() {
    }

    private final double convertToRadians(ReadableMap transformMap, String key) {
        double d10;
        boolean z10 = true;
        if (transformMap.getType(key) == ReadableType.String) {
            String string = transformMap.getString(key);
            h.d(string);
            if (x.m0(string, "rad", false)) {
                string = q.C0(3, string);
            } else if (x.m0(string, "deg", false)) {
                string = q.C0(3, string);
                z10 = false;
            }
            d10 = Double.parseDouble(string);
        } else {
            d10 = transformMap.getDouble(key);
        }
        return z10 ? d10 : MatrixMathHelper.degreesToRadians(d10);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0042  */
    private final double[] getTranslateForTransformOrigin(float viewWidth, float viewHeight, ReadableArray transformOrigin, boolean allowPercentageResolution) {
        if (transformOrigin == null) {
            return null;
        }
        if (viewHeight == CropImageView.DEFAULT_ASPECT_RATIO && viewWidth == CropImageView.DEFAULT_ASPECT_RATIO) {
            return null;
        }
        double d10 = ((double) viewWidth) / 2.0d;
        double d11 = ((double) viewHeight) / 2.0d;
        double[] dArr = new double[3];
        boolean z10 = false;
        dArr[0] = d10;
        int i3 = 1;
        dArr[1] = d11;
        dArr[2] = 0.0d;
        int i10 = 0;
        for (int iMin = Math.min(transformOrigin.size(), 3); i10 < iMin; iMin = iMin) {
            int i11 = WhenMappings.$EnumSwitchMapping$0[transformOrigin.getType(i10).ordinal()];
            if (i11 == i3) {
                dArr[i10] = transformOrigin.getDouble(i10);
            } else if (i11 == 2 && allowPercentageResolution) {
                String string = transformOrigin.getString(i10);
                h.d(string);
                if (x.m0(string, "%", z10)) {
                    dArr[i10] = (((double) (i10 == 0 ? viewWidth : viewHeight)) * Double.parseDouble(q.C0(i3, string))) / 100.0d;
                }
            }
            i10++;
            z10 = z10;
            i3 = i3;
        }
        boolean z11 = z10;
        int i12 = i3;
        double d12 = (-d10) + dArr[z11 ? 1 : 0];
        double d13 = (-d11) + dArr[i12];
        double d14 = dArr[2];
        double[] dArr2 = new double[3];
        dArr2[z11 ? 1 : 0] = d12;
        dArr2[i12] = d13;
        dArr2[2] = d14;
        return dArr2;
    }

    private static final native void nativeProcessTransform(NativeArray transforms, double[] result, float viewWidth, float viewHeight, NativeArray transformOrigin);

    private final double parseTranslateValue(String stringValue, double dimension) {
        try {
            return x.m0(stringValue, "%", false) ? (Double.parseDouble(q.C0(1, stringValue)) * dimension) / 100.0d : Double.parseDouble(stringValue);
        } catch (NumberFormatException unused) {
            p252u2.a.t(ReactConstants.TAG, "Invalid translate value: " + stringValue);
            return 0.0d;
        }
    }

    public static final void processTransform(ReadableArray transforms, double[] result) {
        h.g(transforms, "transforms");
        h.g(result, "result");
        processTransform(transforms, result, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, null, false);
    }

    public static final void processTransform(ReadableArray transforms, double[] result, float viewWidth, float viewHeight, ReadableArray transformOrigin) {
        h.g(transforms, "transforms");
        h.g(result, "result");
        processTransform(transforms, result, viewWidth, viewHeight, transformOrigin, false);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:108:0x024a A[PHI: r6 r7
  0x024a: PHI (r6v24 int) = 
  (r6v4 int)
  (r6v5 int)
  (r6v6 int)
  (r6v7 int)
  (r6v8 int)
  (r6v9 int)
  (r6v10 int)
  (r6v11 int)
  (r6v12 int)
  (r6v13 int)
  (r6v25 int)
 binds: [B:107:0x0248, B:97:0x0218, B:91:0x01f9, B:87:0x01e1, B:83:0x01cb, B:79:0x01b5, B:75:0x019c, B:71:0x0184, B:67:0x016c, B:63:0x0156, B:29:0x00a5] A[DONT_GENERATE, DONT_INLINE]
  0x024a: PHI (r7v25 char) = 
  (r7v4 char)
  (r7v5 char)
  (r7v6 char)
  (r7v7 char)
  (r7v8 char)
  (r7v9 char)
  (r7v10 char)
  (r7v11 char)
  (r7v12 char)
  (r7v13 char)
  (r7v26 char)
 binds: [B:107:0x0248, B:97:0x0218, B:91:0x01f9, B:87:0x01e1, B:83:0x01cb, B:79:0x01b5, B:75:0x019c, B:71:0x0184, B:67:0x016c, B:63:0x0156, B:29:0x00a5] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:29:0x00a5  */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void processTransform(ReadableArray transforms, double[] result, float viewWidth, float viewHeight, ReadableArray transformOrigin, boolean allowPercentageResolution) {
        int i3;
        char c;
        double translateValue;
        double translateValue2;
        double translateValue3;
        double translateValue4;
        h.g(transforms, "transforms");
        h.g(result, "result");
        int i10 = 1;
        if (allowPercentageResolution && ReactNativeFeatureFlags.useNativeTransformHelperAndroid() && (transforms instanceof NativeArray)) {
            if (transformOrigin == 0 ? true : transformOrigin instanceof NativeArray) {
                nativeProcessTransform((NativeArray) transforms, result, viewWidth, viewHeight, (NativeArray) transformOrigin);
                return;
            }
        }
        double[] dArr = helperMatrix.get();
        h.d(dArr);
        double[] dArr2 = dArr;
        MatrixMathHelper.resetIdentityMatrix(result);
        double[] translateForTransformOrigin = INSTANCE.getTranslateForTransformOrigin(viewWidth, viewHeight, transformOrigin, allowPercentageResolution);
        if (translateForTransformOrigin != null) {
            MatrixMathHelper.resetIdentityMatrix(dArr2);
            MatrixMathHelper.applyTranslate3D(dArr2, translateForTransformOrigin[0], translateForTransformOrigin[1], translateForTransformOrigin[2]);
            MatrixMathHelper.multiplyInto(result, result, dArr2);
        }
        if (transforms.size() == 16 && transforms.getType(0) == ReadableType.Number) {
            MatrixMathHelper.resetIdentityMatrix(dArr2);
            int size = transforms.size();
            for (int i11 = 0; i11 < size; i11++) {
                dArr2[i11] = transforms.getDouble(i11);
            }
            MatrixMathHelper.multiplyInto(result, result, dArr2);
        } else {
            int size2 = transforms.size();
            int i12 = 0;
            while (i12 < size2) {
                ReadableMap map = transforms.getMap(i12);
                h.d(map);
                String strNextKey = map.keySetIterator().nextKey();
                MatrixMathHelper.resetIdentityMatrix(dArr2);
                int i13 = i12;
                switch (strNextKey.hashCode()) {
                    case -1721943862:
                        i3 = size2;
                        c = 16;
                        if (!strNextKey.equals(ViewProps.TRANSLATE_X)) {
                            p252u2.a.t(ReactConstants.TAG, "Unsupported transform type: ".concat(strNextKey));
                        } else {
                            if (map.getType(strNextKey) == ReadableType.String && allowPercentageResolution) {
                                TransformHelper transformHelper = INSTANCE;
                                String string = map.getString(strNextKey);
                                h.d(string);
                                translateValue = transformHelper.parseTranslateValue(string, viewWidth);
                            } else {
                                translateValue = map.getDouble(strNextKey);
                            }
                            MatrixMathHelper.applyTranslate2D(dArr2, translateValue, 0.0d);
                        }
                        break;
                    case -1721943861:
                        i3 = size2;
                        c = 16;
                        if (strNextKey.equals(ViewProps.TRANSLATE_Y)) {
                            if (map.getType(strNextKey) == ReadableType.String && allowPercentageResolution) {
                                TransformHelper transformHelper2 = INSTANCE;
                                String string2 = map.getString(strNextKey);
                                h.d(string2);
                                translateValue2 = transformHelper2.parseTranslateValue(string2, viewHeight);
                            } else {
                                translateValue2 = map.getDouble(strNextKey);
                            }
                            MatrixMathHelper.applyTranslate2D(dArr2, 0.0d, translateValue2);
                        } else {
                            p252u2.a.t(ReactConstants.TAG, "Unsupported transform type: ".concat(strNextKey));
                        }
                        break;
                    case -1081239615:
                        i3 = size2;
                        c = 16;
                        if (strNextKey.equals("matrix")) {
                            ReadableArray array = map.getArray(strNextKey);
                            h.d(array);
                            for (int i14 = 0; i14 < 16; i14++) {
                                dArr2[i14] = array.getDouble(i14);
                            }
                        } else {
                            p252u2.a.t(ReactConstants.TAG, "Unsupported transform type: ".concat(strNextKey));
                        }
                        break;
                    case -925180581:
                        i3 = size2;
                        c = 16;
                        if (strNextKey.equals("rotate")) {
                            MatrixMathHelper.applyRotateZ(dArr2, INSTANCE.convertToRadians(map, strNextKey));
                        } else {
                            p252u2.a.t(ReactConstants.TAG, "Unsupported transform type: ".concat(strNextKey));
                        }
                        break;
                    case -908189618:
                        i3 = size2;
                        c = 16;
                        if (strNextKey.equals(ViewProps.SCALE_X)) {
                            MatrixMathHelper.applyScaleX(dArr2, map.getDouble(strNextKey));
                        } else {
                            p252u2.a.t(ReactConstants.TAG, "Unsupported transform type: ".concat(strNextKey));
                        }
                        break;
                    case -908189617:
                        i3 = size2;
                        c = 16;
                        if (strNextKey.equals(ViewProps.SCALE_Y)) {
                            MatrixMathHelper.applyScaleY(dArr2, map.getDouble(strNextKey));
                        } else {
                            p252u2.a.t(ReactConstants.TAG, "Unsupported transform type: ".concat(strNextKey));
                        }
                        break;
                    case 109250890:
                        i3 = size2;
                        c = 16;
                        if (strNextKey.equals("scale")) {
                            double d10 = map.getDouble(strNextKey);
                            MatrixMathHelper.applyScaleX(dArr2, d10);
                            MatrixMathHelper.applyScaleY(dArr2, d10);
                        } else {
                            p252u2.a.t(ReactConstants.TAG, "Unsupported transform type: ".concat(strNextKey));
                        }
                        break;
                    case 109493390:
                        i3 = size2;
                        c = 16;
                        if (strNextKey.equals("skewX")) {
                            MatrixMathHelper.applySkewX(dArr2, INSTANCE.convertToRadians(map, strNextKey));
                        } else {
                            p252u2.a.t(ReactConstants.TAG, "Unsupported transform type: ".concat(strNextKey));
                        }
                        break;
                    case 109493391:
                        i3 = size2;
                        c = 16;
                        if (strNextKey.equals("skewY")) {
                            MatrixMathHelper.applySkewY(dArr2, INSTANCE.convertToRadians(map, strNextKey));
                        } else {
                            p252u2.a.t(ReactConstants.TAG, "Unsupported transform type: ".concat(strNextKey));
                        }
                        break;
                    case 207960636:
                        i3 = size2;
                        c = 16;
                        if (strNextKey.equals("perspective")) {
                            MatrixMathHelper.applyPerspective(dArr2, map.getDouble(strNextKey));
                        } else {
                            p252u2.a.t(ReactConstants.TAG, "Unsupported transform type: ".concat(strNextKey));
                        }
                        break;
                    case 1052832078:
                        if (strNextKey.equals("translate")) {
                            ReadableArray array2 = map.getArray(strNextKey);
                            h.d(array2);
                            ReadableType type = array2.getType(0);
                            ReadableType readableType = ReadableType.String;
                            if (type == readableType && allowPercentageResolution) {
                                TransformHelper transformHelper3 = INSTANCE;
                                String string3 = array2.getString(0);
                                h.d(string3);
                                translateValue3 = transformHelper3.parseTranslateValue(string3, viewWidth);
                            } else {
                                translateValue3 = array2.getDouble(0);
                            }
                            if (array2.getType(i10) == readableType && allowPercentageResolution) {
                                TransformHelper transformHelper4 = INSTANCE;
                                String string4 = array2.getString(i10);
                                h.d(string4);
                                translateValue4 = transformHelper4.parseTranslateValue(string4, viewHeight);
                            } else {
                                translateValue4 = array2.getDouble(i10);
                            }
                            dArr2 = dArr2;
                            double d11 = translateValue4;
                            i3 = size2;
                            double d12 = translateValue3;
                            c = 16;
                            MatrixMathHelper.applyTranslate3D(dArr2, d12, d11, array2.size() > 2 ? array2.getDouble(2) : 0.0d);
                        } else {
                            i3 = size2;
                            c = 16;
                            p252u2.a.t(ReactConstants.TAG, "Unsupported transform type: ".concat(strNextKey));
                        }
                        break;
                    case 1384173149:
                        if (strNextKey.equals("rotateX")) {
                            MatrixMathHelper.applyRotateX(dArr2, INSTANCE.convertToRadians(map, strNextKey));
                            i3 = size2;
                            c = 16;
                        }
                        i3 = size2;
                        c = 16;
                        p252u2.a.t(ReactConstants.TAG, "Unsupported transform type: ".concat(strNextKey));
                        break;
                    case 1384173150:
                        if (strNextKey.equals("rotateY")) {
                            MatrixMathHelper.applyRotateY(dArr2, INSTANCE.convertToRadians(map, strNextKey));
                            i3 = size2;
                            c = 16;
                        }
                        i3 = size2;
                        c = 16;
                        p252u2.a.t(ReactConstants.TAG, "Unsupported transform type: ".concat(strNextKey));
                        break;
                    case 1384173151:
                        if (strNextKey.equals("rotateZ")) {
                            i3 = size2;
                            c = 16;
                            MatrixMathHelper.applyRotateZ(dArr2, INSTANCE.convertToRadians(map, strNextKey));
                        }
                        i3 = size2;
                        c = 16;
                        p252u2.a.t(ReactConstants.TAG, "Unsupported transform type: ".concat(strNextKey));
                        break;
                    default:
                        i3 = size2;
                        c = 16;
                        p252u2.a.t(ReactConstants.TAG, "Unsupported transform type: ".concat(strNextKey));
                        break;
                }
                MatrixMathHelper.multiplyInto(result, result, dArr2);
                i12 = i13 + 1;
                size2 = i3;
                i10 = 1;
            }
        }
        if (translateForTransformOrigin != null) {
            MatrixMathHelper.resetIdentityMatrix(dArr2);
            MatrixMathHelper.applyTranslate3D(dArr2, -translateForTransformOrigin[0], -translateForTransformOrigin[1], -translateForTransformOrigin[2]);
            MatrixMathHelper.multiplyInto(result, result, dArr2);
        }
    }
}

package com.facebook.react.uimanager.style;

import com.facebook.react.uimanager.FloatUtil;
import com.facebook.react.uimanager.LengthPercentage;
import com.facebook.react.uimanager.LengthPercentageType;
import com.facebook.react.uimanager.PixelUtil;
import com.yalantis.ucrop.view.CropImageView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.p;
import kotlin.jvm.internal.h;
import p093h0.b;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\"\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u00052\u0006\u0010\t\u001a\u00020\nJ!\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00060\rH\u0002¢\u0006\u0002\u0010\u000eJ!\u0010\u000f\u001a\u0004\u0018\u00010\n2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00112\u0006\u0010\t\u001a\u00020\nH\u0002¢\u0006\u0002\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/facebook/react/uimanager/style/ColorStopUtils;", "", "<init>", "()V", "getFixedColorStops", "", "Lcom/facebook/react/uimanager/style/ProcessedColorStop;", "colorStops", "Lcom/facebook/react/uimanager/style/ColorStop;", "gradientLineLength", "", "processColorTransitionHints", "originalStops", "", "([Lcom/facebook/react/uimanager/style/ProcessedColorStop;)Ljava/util/List;", "resolveColorStopPosition", "position", "Lcom/facebook/react/uimanager/LengthPercentage;", "(Lcom/facebook/react/uimanager/LengthPercentage;F)Ljava/lang/Float;", "ReactAndroid_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ColorStopUtils {
    public static final ColorStopUtils INSTANCE = new ColorStopUtils();

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[LengthPercentageType.values().length];
            try {
                iArr[LengthPercentageType.POINT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[LengthPercentageType.PERCENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private ColorStopUtils() {
    }

    /* JADX WARN: Code duplicated, block: B:18:0x007e A[PHI: r6
  0x007e: PHI (r6v2 int) = (r6v1 int), (r6v1 int), (r6v1 int), (r6v1 int), (r6v1 int), (r6v1 int), (r6v1 int), (r6v5 int) binds: [B:5:0x0013, B:8:0x0018, B:11:0x003d, B:12:0x003f, B:13:0x0041, B:24:0x0099, B:21:0x0089, B:17:0x0079] A[DONT_GENERATE, DONT_INLINE]] */
    private final List<ProcessedColorStop> processColorTransitionHints(ProcessedColorStop[] originalStops) {
        int i3;
        int i10;
        ProcessedColorStop[] processedColorStopArr = originalStops;
        ArrayList arrayListT0 = p.T0(processedColorStopArr);
        int i11 = 1;
        int length = processedColorStopArr.length - 1;
        int i12 = 1;
        int i13 = 0;
        while (i12 < length) {
            if (processedColorStopArr[i12].getColor() == null && (i10 = i12 + i13) >= i11) {
                int i14 = i10 - 1;
                Float position = ((ProcessedColorStop) arrayListT0.get(i14)).getPosition();
                int i15 = i10 + 1;
                Float position2 = ((ProcessedColorStop) arrayListT0.get(i15)).getPosition();
                Float position3 = ((ProcessedColorStop) arrayListT0.get(i10)).getPosition();
                if (position == null || position2 == null || position3 == null) {
                    i3 = length;
                } else {
                    float fFloatValue = position3.floatValue() - position.floatValue();
                    float fFloatValue2 = position2.floatValue() - position3.floatValue();
                    float fFloatValue3 = position2.floatValue() - position.floatValue();
                    Integer color = ((ProcessedColorStop) arrayListT0.get(i14)).getColor();
                    Integer color2 = ((ProcessedColorStop) arrayListT0.get(i15)).getColor();
                    if (FloatUtil.floatsEqual(fFloatValue, fFloatValue2)) {
                        arrayListT0.remove(i10);
                        i13--;
                    } else if (FloatUtil.floatsEqual(fFloatValue, CropImageView.DEFAULT_ASPECT_RATIO)) {
                        ((ProcessedColorStop) arrayListT0.get(i10)).setColor(color2);
                    } else if (FloatUtil.floatsEqual(fFloatValue2, CropImageView.DEFAULT_ASPECT_RATIO)) {
                        ((ProcessedColorStop) arrayListT0.get(i10)).setColor(color);
                    } else {
                        ArrayList arrayList = new ArrayList(9);
                        if (fFloatValue > fFloatValue2) {
                            int i16 = 0;
                            while (i16 < 7) {
                                arrayList.add(new ProcessedColorStop(null, Float.valueOf((((i16 + 7.0f) / 13.0f) * fFloatValue) + position.floatValue())));
                                i16++;
                                length = length;
                            }
                            i3 = length;
                            arrayList.add(new ProcessedColorStop(null, Float.valueOf((0.33333334f * fFloatValue2) + position3.floatValue())));
                            arrayList.add(new ProcessedColorStop(null, Float.valueOf((fFloatValue2 * 0.6666667f) + position3.floatValue())));
                        } else {
                            i3 = length;
                            arrayList.add(new ProcessedColorStop(null, Float.valueOf((0.33333334f * fFloatValue) + position.floatValue())));
                            arrayList.add(new ProcessedColorStop(null, Float.valueOf((0.6666667f * fFloatValue) + position.floatValue())));
                            for (int i17 = 0; i17 < 7; i17++) {
                                arrayList.add(new ProcessedColorStop(null, Float.valueOf(((i17 / 13.0f) * fFloatValue2) + position3.floatValue())));
                            }
                        }
                        double dLog = Math.log(0.5d) / ((double) ((float) Math.log(fFloatValue / fFloatValue3)));
                        Iterator it = arrayList.iterator();
                        h.f(it, "iterator(...)");
                        while (it.hasNext()) {
                            Object next = it.next();
                            h.f(next, "next(...)");
                            ProcessedColorStop processedColorStop = (ProcessedColorStop) next;
                            if (processedColorStop.getPosition() != null) {
                                float fPow = (float) Math.pow((processedColorStop.getPosition().floatValue() - position.floatValue()) / fFloatValue3, dLog);
                                if (Math.abs(fPow) <= Float.MAX_VALUE && !Float.isNaN(fPow) && color != null) {
                                    int iIntValue = color.intValue();
                                    if (color2 != null) {
                                        processedColorStop.setColor(Integer.valueOf(b.c(iIntValue, fPow, color2.intValue())));
                                    }
                                }
                            }
                        }
                        arrayListT0.remove(i10);
                        arrayListT0.addAll(i10, arrayList);
                        i13 += 8;
                    }
                    i3 = length;
                }
            } else {
                i3 = length;
            }
            i12++;
            processedColorStopArr = originalStops;
            length = i3;
            i11 = 1;
        }
        return arrayListT0;
    }

    private final Float resolveColorStopPosition(LengthPercentage position, float gradientLineLength) {
        if (position == null) {
            return null;
        }
        int i3 = WhenMappings.$EnumSwitchMapping$0[position.getType().ordinal()];
        if (i3 == 1) {
            return Float.valueOf(PixelUtil.toPixelFromDIP(position.resolve(CropImageView.DEFAULT_ASPECT_RATIO)) / gradientLineLength);
        }
        if (i3 == 2) {
            return Float.valueOf(position.resolve(1.0f));
        }
        throw new NoWhenBranchMatchedException();
    }

    public final List<ProcessedColorStop> getFixedColorStops(List<ColorStop> colorStops, float gradientLineLength) {
        h.g(colorStops, "colorStops");
        int size = colorStops.size();
        ProcessedColorStop[] processedColorStopArr = new ProcessedColorStop[size];
        int i3 = 0;
        for (int i10 = 0; i10 < size; i10++) {
            processedColorStopArr[i10] = new ProcessedColorStop(null, null, 3, null);
        }
        Float fResolveColorStopPosition = resolveColorStopPosition(colorStops.get(0).getPosition(), gradientLineLength);
        float fFloatValue = fResolveColorStopPosition != null ? fResolveColorStopPosition.floatValue() : 0.0f;
        int size2 = colorStops.size();
        int i11 = 0;
        boolean z10 = false;
        while (i11 < size2) {
            ColorStop colorStop = colorStops.get(i11);
            Float fResolveColorStopPosition2 = resolveColorStopPosition(colorStop.getPosition(), gradientLineLength);
            if (fResolveColorStopPosition2 == null) {
                fResolveColorStopPosition2 = i11 == 0 ? Float.valueOf(CropImageView.DEFAULT_ASPECT_RATIO) : i11 == colorStops.size() - 1 ? Float.valueOf(1.0f) : null;
            }
            if (fResolveColorStopPosition2 != null) {
                fFloatValue = Math.max(fResolveColorStopPosition2.floatValue(), fFloatValue);
                processedColorStopArr[i11] = new ProcessedColorStop(colorStop.getColor(), Float.valueOf(fFloatValue));
            } else {
                z10 = true;
            }
            i11++;
        }
        if (z10) {
            for (int i12 = 1; i12 < size; i12++) {
                Float position = processedColorStopArr[i12].getPosition();
                Float position2 = processedColorStopArr[i3].getPosition();
                int i13 = i12 - i3;
                int i14 = i13 - 1;
                if (position != null && position2 != null && i14 > 0) {
                    float fFloatValue2 = (position.floatValue() - position2.floatValue()) / i13;
                    if (1 <= i14) {
                        int i15 = 1;
                        while (true) {
                            int i16 = i3 + i15;
                            processedColorStopArr[i16] = new ProcessedColorStop(colorStops.get(i16).getColor(), Float.valueOf((i15 * fFloatValue2) + position2.floatValue()));
                            if (i15 == i14) {
                                break;
                            }
                            i15++;
                        }
                    }
                    i3 = i12;
                }
            }
        }
        return processColorTransitionHints(processedColorStopArr);
    }
}

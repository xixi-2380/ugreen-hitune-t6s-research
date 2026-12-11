package com.facebook.react.viewmanagers;

import android.view.View;
import com.facebook.react.bridge.Dynamic;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.uimanager.ViewManagerWithGeneratedInterface;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public interface RNSVGPatternManagerInterface<T extends View> extends ViewManagerWithGeneratedInterface {
    void setAlign(T t3, String str);

    void setClipPath(T t3, String str);

    void setClipRule(T t3, int i3);

    void setColor(T t3, Integer num);

    void setDisplay(T t3, String str);

    void setFill(T t3, Dynamic dynamic);

    void setFillOpacity(T t3, float f10);

    void setFillRule(T t3, int i3);

    void setFilter(T t3, String str);

    void setFont(T t3, Dynamic dynamic);

    void setFontSize(T t3, Dynamic dynamic);

    void setFontWeight(T t3, Dynamic dynamic);

    void setHeight(T t3, Dynamic dynamic);

    void setMarkerEnd(T t3, String str);

    void setMarkerMid(T t3, String str);

    void setMarkerStart(T t3, String str);

    void setMask(T t3, String str);

    void setMatrix(T t3, ReadableArray readableArray);

    void setMeetOrSlice(T t3, int i3);

    void setMinX(T t3, float f10);

    void setMinY(T t3, float f10);

    void setName(T t3, String str);

    void setOpacity(T t3, float f10);

    void setPatternContentUnits(T t3, int i3);

    void setPatternTransform(T t3, ReadableArray readableArray);

    void setPatternUnits(T t3, int i3);

    void setPointerEvents(T t3, String str);

    void setPropList(T t3, ReadableArray readableArray);

    void setResponsible(T t3, boolean z10);

    void setStroke(T t3, Dynamic dynamic);

    void setStrokeDasharray(T t3, Dynamic dynamic);

    void setStrokeDashoffset(T t3, float f10);

    void setStrokeLinecap(T t3, int i3);

    void setStrokeLinejoin(T t3, int i3);

    void setStrokeMiterlimit(T t3, float f10);

    void setStrokeOpacity(T t3, float f10);

    void setStrokeWidth(T t3, Dynamic dynamic);

    void setVbHeight(T t3, float f10);

    void setVbWidth(T t3, float f10);

    void setVectorEffect(T t3, int i3);

    void setWidth(T t3, Dynamic dynamic);

    void setX(T t3, Dynamic dynamic);

    void setY(T t3, Dynamic dynamic);
}

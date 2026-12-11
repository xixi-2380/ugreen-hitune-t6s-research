package com.facebook.react.viewmanagers;

import android.view.View;
import com.facebook.react.bridge.Dynamic;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.uimanager.ViewManagerWithGeneratedInterface;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public interface RNSVGRadialGradientManagerInterface<T extends View> extends ViewManagerWithGeneratedInterface {
    void setClipPath(T t3, String str);

    void setClipRule(T t3, int i3);

    void setCx(T t3, Dynamic dynamic);

    void setCy(T t3, Dynamic dynamic);

    void setDisplay(T t3, String str);

    void setFx(T t3, Dynamic dynamic);

    void setFy(T t3, Dynamic dynamic);

    void setGradient(T t3, ReadableArray readableArray);

    void setGradientTransform(T t3, ReadableArray readableArray);

    void setGradientUnits(T t3, int i3);

    void setMarkerEnd(T t3, String str);

    void setMarkerMid(T t3, String str);

    void setMarkerStart(T t3, String str);

    void setMask(T t3, String str);

    void setMatrix(T t3, ReadableArray readableArray);

    void setName(T t3, String str);

    void setOpacity(T t3, float f10);

    void setPointerEvents(T t3, String str);

    void setResponsible(T t3, boolean z10);

    void setRx(T t3, Dynamic dynamic);

    void setRy(T t3, Dynamic dynamic);
}

package com.facebook.react.viewmanagers;

import android.view.View;
import com.facebook.react.bridge.Dynamic;
import com.facebook.react.uimanager.ViewManagerWithGeneratedInterface;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public interface RNSVGFilterManagerInterface<T extends View> extends ViewManagerWithGeneratedInterface {
    void setFilterUnits(T t3, String str);

    void setHeight(T t3, Dynamic dynamic);

    void setName(T t3, String str);

    void setPrimitiveUnits(T t3, String str);

    void setWidth(T t3, Dynamic dynamic);

    void setX(T t3, Dynamic dynamic);

    void setY(T t3, Dynamic dynamic);
}

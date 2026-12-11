package com.BV.LinearGradient;

import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.uimanager.SimpleViewManager;
import com.facebook.react.uimanager.ThemedReactContext;
import com.facebook.react.uimanager.annotations.ReactProp;
import p241t1.a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class LinearGradientManager extends SimpleViewManager<a> {
    public static final String PROP_ANGLE = "angle";
    public static final String PROP_ANGLE_CENTER = "angleCenter";
    public static final String PROP_BORDER_RADII = "borderRadii";
    public static final String PROP_COLORS = "colors";
    public static final String PROP_END_POINT = "endPoint";
    public static final String PROP_LOCATIONS = "locations";
    public static final String PROP_START_POINT = "startPoint";
    public static final String PROP_USE_ANGLE = "useAngle";
    public static final String REACT_CLASS = "BVLinearGradient";

    @Override // com.facebook.react.uimanager.ViewManager, com.facebook.react.bridge.NativeModule
    public String getName() {
        return REACT_CLASS;
    }

    @ReactProp(defaultFloat = 45.0f, name = PROP_ANGLE)
    public void setAngle(a aVar, float f10) {
        aVar.setAngle(f10);
    }

    @ReactProp(name = PROP_ANGLE_CENTER)
    public void setAngleCenter(a aVar, ReadableArray readableArray) {
        aVar.setAngleCenter(readableArray);
    }

    @ReactProp(name = PROP_BORDER_RADII)
    public void setBorderRadii(a aVar, ReadableArray readableArray) {
        aVar.setBorderRadii(readableArray);
    }

    @ReactProp(name = PROP_COLORS)
    public void setColors(a aVar, ReadableArray readableArray) {
        aVar.setColors(readableArray);
    }

    @ReactProp(name = PROP_END_POINT)
    public void setEndPoint(a aVar, ReadableArray readableArray) {
        aVar.setEndPoint(readableArray);
    }

    @ReactProp(name = "locations")
    public void setLocations(a aVar, ReadableArray readableArray) {
        if (readableArray != null) {
            aVar.setLocations(readableArray);
        }
    }

    @ReactProp(name = PROP_START_POINT)
    public void setStartPoint(a aVar, ReadableArray readableArray) {
        aVar.setStartPoint(readableArray);
    }

    @ReactProp(defaultBoolean = false, name = PROP_USE_ANGLE)
    public void setUseAngle(a aVar, boolean z10) {
        aVar.setUseAngle(z10);
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public a createViewInstance(ThemedReactContext themedReactContext) {
        return new a(themedReactContext);
    }
}

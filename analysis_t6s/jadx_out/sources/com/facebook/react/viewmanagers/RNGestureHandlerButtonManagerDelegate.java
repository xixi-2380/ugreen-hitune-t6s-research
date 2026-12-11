package com.facebook.react.viewmanagers;

import android.view.View;
import com.facebook.react.bridge.ColorPropConverter;
import com.facebook.react.uimanager.BaseViewManager;
import com.facebook.react.uimanager.BaseViewManagerDelegate;
import com.facebook.react.uimanager.LayoutShadowNode;
import com.facebook.react.viewmanagers.RNGestureHandlerButtonManagerInterface;
import com.yalantis.ucrop.view.CropImageView;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class RNGestureHandlerButtonManagerDelegate<T extends View, U extends BaseViewManager<T, ? extends LayoutShadowNode> & RNGestureHandlerButtonManagerInterface<T>> extends BaseViewManagerDelegate<T, U> {
    /* JADX WARN: Incorrect types in method signature: (TU;)V */
    public RNGestureHandlerButtonManagerDelegate(BaseViewManager baseViewManager) {
        super(baseViewManager);
    }

    @Override // com.facebook.react.uimanager.BaseViewManagerDelegate, com.facebook.react.uimanager.ViewManagerDelegate
    /* JADX INFO: renamed from: setProperty */
    public void kotlinCompat$setProperty(T t3, String str, Object obj) {
        str.getClass();
        switch (str) {
            case "rippleRadius":
                ((RNGestureHandlerButtonManagerInterface) this.mViewManager).setRippleRadius(t3, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case "enabled":
                ((RNGestureHandlerButtonManagerInterface) this.mViewManager).setEnabled(t3, obj != null ? ((Boolean) obj).booleanValue() : true);
                break;
            case "rippleColor":
                ((RNGestureHandlerButtonManagerInterface) this.mViewManager).setRippleColor(t3, ColorPropConverter.getColor(obj, t3.getContext()));
                break;
            case "borderColor":
                ((RNGestureHandlerButtonManagerInterface) this.mViewManager).setBorderColor(t3, ColorPropConverter.getColor(obj, t3.getContext()));
                break;
            case "borderStyle":
                ((RNGestureHandlerButtonManagerInterface) this.mViewManager).setBorderStyle(t3, obj == null ? "solid" : (String) obj);
                break;
            case "borderWidth":
                ((RNGestureHandlerButtonManagerInterface) this.mViewManager).setBorderWidth(t3, obj == null ? CropImageView.DEFAULT_ASPECT_RATIO : ((Double) obj).floatValue());
                break;
            case "touchSoundDisabled":
                ((RNGestureHandlerButtonManagerInterface) this.mViewManager).setTouchSoundDisabled(t3, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case "exclusive":
                ((RNGestureHandlerButtonManagerInterface) this.mViewManager).setExclusive(t3, obj != null ? ((Boolean) obj).booleanValue() : true);
                break;
            case "borderless":
                ((RNGestureHandlerButtonManagerInterface) this.mViewManager).setBorderless(t3, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case "foreground":
                ((RNGestureHandlerButtonManagerInterface) this.mViewManager).setForeground(t3, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            default:
                super.kotlinCompat$setProperty(t3, str, obj);
                break;
        }
    }
}

package com.facebook.react.viewmanagers;

import android.view.View;
import com.facebook.react.bridge.ColorPropConverter;
import com.facebook.react.uimanager.BaseViewManager;
import com.facebook.react.uimanager.BaseViewManagerDelegate;
import com.facebook.react.uimanager.LayoutShadowNode;
import com.facebook.react.viewmanagers.RNSBottomTabsManagerInterface;
import com.yalantis.ucrop.view.CropImageView;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class RNSBottomTabsManagerDelegate<T extends View, U extends BaseViewManager<T, ? extends LayoutShadowNode> & RNSBottomTabsManagerInterface<T>> extends BaseViewManagerDelegate<T, U> {
    /* JADX WARN: Incorrect types in method signature: (TU;)V */
    public RNSBottomTabsManagerDelegate(BaseViewManager baseViewManager) {
        super(baseViewManager);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.facebook.react.uimanager.BaseViewManagerDelegate, com.facebook.react.uimanager.ViewManagerDelegate
    /* JADX INFO: renamed from: setProperty */
    public void kotlinCompat$setProperty(T t3, String str, Object obj) {
        str.getClass();
        byte b10 = -1;
        switch (str.hashCode()) {
            case -1873119606:
                if (str.equals("tabBarTintColor")) {
                    b10 = 0;
                }
                break;
            case -1716883528:
                if (str.equals("tabBarItemLabelVisibilityMode")) {
                    b10 = 1;
                }
                break;
            case -1583805635:
                if (str.equals("tabBarControllerMode")) {
                    b10 = 2;
                }
                break;
            case -1167805191:
                if (str.equals("tabBarItemIconColor")) {
                    b10 = 3;
                }
                break;
            case -1140765365:
                if (str.equals("tabBarItemActiveIndicatorColor")) {
                    b10 = 4;
                }
                break;
            case -727132909:
                if (str.equals("tabBarItemTitleFontColorActive")) {
                    b10 = 5;
                }
                break;
            case -149697865:
                if (str.equals("tabBarBackgroundColor")) {
                    b10 = 6;
                }
                break;
            case -141083017:
                if (str.equals("tabBarItemTitleFontSize")) {
                    b10 = 7;
                }
                break;
            case -93216851:
                if (str.equals("tabBarItemTitleFontColor")) {
                    b10 = 8;
                }
                break;
            case -78279173:
                if (str.equals("tabBarItemTitleFontStyle")) {
                    b10 = 9;
                }
                break;
            case 144476014:
                if (str.equals("tabBarMinimizeBehavior")) {
                    b10 = 10;
                }
                break;
            case 676974377:
                if (str.equals("tabBarItemActiveIndicatorEnabled")) {
                    b10 = 11;
                }
                break;
            case 697418079:
                if (str.equals("tabBarItemIconColorActive")) {
                    b10 = 12;
                }
                break;
            case 1458977038:
                if (str.equals("controlNavigationStateInJS")) {
                    b10 = 13;
                }
                break;
            case 1478227034:
                if (str.equals("tabBarItemTitleFontFamily")) {
                    b10 = 14;
                }
                break;
            case 1935822306:
                if (str.equals("tabBarItemRippleColor")) {
                    b10 = 15;
                }
                break;
            case 1968495470:
                if (str.equals("tabBarItemTitleFontWeight")) {
                    b10 = 16;
                }
                break;
            case 2018161757:
                if (str.equals("tabBarItemTitleFontSizeActive")) {
                    b10 = 17;
                }
                break;
        }
        float fFloatValue = CropImageView.DEFAULT_ASPECT_RATIO;
        switch (b10) {
            case 0:
                ((RNSBottomTabsManagerInterface) this.mViewManager).setTabBarTintColor(t3, ColorPropConverter.getColor(obj, t3.getContext()));
                break;
            case 1:
                ((RNSBottomTabsManagerInterface) this.mViewManager).setTabBarItemLabelVisibilityMode(t3, (String) obj);
                break;
            case 2:
                ((RNSBottomTabsManagerInterface) this.mViewManager).setTabBarControllerMode(t3, (String) obj);
                break;
            case 3:
                ((RNSBottomTabsManagerInterface) this.mViewManager).setTabBarItemIconColor(t3, ColorPropConverter.getColor(obj, t3.getContext()));
                break;
            case 4:
                ((RNSBottomTabsManagerInterface) this.mViewManager).setTabBarItemActiveIndicatorColor(t3, ColorPropConverter.getColor(obj, t3.getContext()));
                break;
            case 5:
                ((RNSBottomTabsManagerInterface) this.mViewManager).setTabBarItemTitleFontColorActive(t3, ColorPropConverter.getColor(obj, t3.getContext()));
                break;
            case 6:
                ((RNSBottomTabsManagerInterface) this.mViewManager).setTabBarBackgroundColor(t3, ColorPropConverter.getColor(obj, t3.getContext()));
                break;
            case 7:
                RNSBottomTabsManagerInterface rNSBottomTabsManagerInterface = (RNSBottomTabsManagerInterface) this.mViewManager;
                if (obj != null) {
                    fFloatValue = ((Double) obj).floatValue();
                }
                rNSBottomTabsManagerInterface.setTabBarItemTitleFontSize(t3, fFloatValue);
                break;
            case 8:
                ((RNSBottomTabsManagerInterface) this.mViewManager).setTabBarItemTitleFontColor(t3, ColorPropConverter.getColor(obj, t3.getContext()));
                break;
            case 9:
                ((RNSBottomTabsManagerInterface) this.mViewManager).setTabBarItemTitleFontStyle(t3, obj != null ? (String) obj : null);
                break;
            case 10:
                ((RNSBottomTabsManagerInterface) this.mViewManager).setTabBarMinimizeBehavior(t3, (String) obj);
                break;
            case 11:
                ((RNSBottomTabsManagerInterface) this.mViewManager).setTabBarItemActiveIndicatorEnabled(t3, obj != null ? ((Boolean) obj).booleanValue() : true);
                break;
            case 12:
                ((RNSBottomTabsManagerInterface) this.mViewManager).setTabBarItemIconColorActive(t3, ColorPropConverter.getColor(obj, t3.getContext()));
                break;
            case 13:
                ((RNSBottomTabsManagerInterface) this.mViewManager).setControlNavigationStateInJS(t3, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case 14:
                ((RNSBottomTabsManagerInterface) this.mViewManager).setTabBarItemTitleFontFamily(t3, obj != null ? (String) obj : null);
                break;
            case 15:
                ((RNSBottomTabsManagerInterface) this.mViewManager).setTabBarItemRippleColor(t3, ColorPropConverter.getColor(obj, t3.getContext()));
                break;
            case 16:
                ((RNSBottomTabsManagerInterface) this.mViewManager).setTabBarItemTitleFontWeight(t3, obj != null ? (String) obj : null);
                break;
            case 17:
                RNSBottomTabsManagerInterface rNSBottomTabsManagerInterface2 = (RNSBottomTabsManagerInterface) this.mViewManager;
                if (obj != null) {
                    fFloatValue = ((Double) obj).floatValue();
                }
                rNSBottomTabsManagerInterface2.setTabBarItemTitleFontSizeActive(t3, fFloatValue);
                break;
            default:
                super.kotlinCompat$setProperty(t3, str, obj);
                break;
        }
    }
}

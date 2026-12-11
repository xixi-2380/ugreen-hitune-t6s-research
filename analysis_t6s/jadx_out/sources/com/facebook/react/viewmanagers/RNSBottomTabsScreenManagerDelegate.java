package com.facebook.react.viewmanagers;

import android.view.View;
import com.facebook.react.bridge.ColorPropConverter;
import com.facebook.react.bridge.DynamicFromObject;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.uimanager.BaseViewManager;
import com.facebook.react.uimanager.BaseViewManagerDelegate;
import com.facebook.react.uimanager.LayoutShadowNode;
import com.facebook.react.viewmanagers.RNSBottomTabsScreenManagerInterface;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class RNSBottomTabsScreenManagerDelegate<T extends View, U extends BaseViewManager<T, ? extends LayoutShadowNode> & RNSBottomTabsScreenManagerInterface<T>> extends BaseViewManagerDelegate<T, U> {
    /* JADX WARN: Incorrect types in method signature: (TU;)V */
    public RNSBottomTabsScreenManagerDelegate(BaseViewManager baseViewManager) {
        super(baseViewManager);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.facebook.react.uimanager.BaseViewManagerDelegate, com.facebook.react.uimanager.ViewManagerDelegate
    /* JADX INFO: renamed from: setProperty */
    public void kotlinCompat$setProperty(T t3, String str, Object obj) {
        str.getClass();
        byte b10 = -1;
        switch (str.hashCode()) {
            case -1991728986:
                if (str.equals("bottomScrollEdgeEffect")) {
                    b10 = 0;
                }
                break;
            case -1871891504:
                if (str.equals("topScrollEdgeEffect")) {
                    b10 = 1;
                }
                break;
            case -1791070590:
                if (str.equals("leftScrollEdgeEffect")) {
                    b10 = 2;
                }
                break;
            case -1770963447:
                if (str.equals("specialEffects")) {
                    b10 = 3;
                }
                break;
            case -1628518761:
                if (str.equals("rightScrollEdgeEffect")) {
                    b10 = 4;
                }
                break;
            case -1439500848:
                if (str.equals("orientation")) {
                    b10 = 5;
                }
                break;
            case -1270820115:
                if (str.equals("isFocused")) {
                    b10 = 6;
                }
                break;
            case -1186468415:
                if (str.equals("overrideScrollViewContentInsetAdjustmentBehavior")) {
                    b10 = 7;
                }
                break;
            case -881409398:
                if (str.equals("tabKey")) {
                    b10 = 8;
                }
                break;
            case -776576227:
                if (str.equals("iconImageSource")) {
                    b10 = 9;
                }
                break;
            case -737911981:
                if (str.equals("iconType")) {
                    b10 = 10;
                }
                break;
            case -569869622:
                if (str.equals("selectedIconSfSymbolName")) {
                    b10 = 11;
                }
                break;
            case -270334418:
                if (str.equals("scrollEdgeAppearance")) {
                    b10 = 12;
                }
                break;
            case -10721392:
                if (str.equals("drawableIconResourceName")) {
                    b10 = 13;
                }
                break;
            case 28389121:
                if (str.equals("standardAppearance")) {
                    b10 = 14;
                }
                break;
            case 110371416:
                if (str.equals("title")) {
                    b10 = 15;
                }
                break;
            case 143186447:
                if (str.equals("iconSfSymbolName")) {
                    b10 = 16;
                }
                break;
            case 642560482:
                if (str.equals("systemItem")) {
                    b10 = 17;
                }
                break;
            case 1001537282:
                if (str.equals("selectedIconImageSource")) {
                    b10 = 18;
                }
                break;
            case 1072026510:
                if (str.equals("badgeValue")) {
                    b10 = 19;
                }
                break;
            case 1519110851:
                if (str.equals("tabBarItemBadgeBackgroundColor")) {
                    b10 = 20;
                }
                break;
            case 1595935908:
                if (str.equals("tabBarItemBadgeTextColor")) {
                    b10 = 21;
                }
                break;
            case 2109188258:
                if (str.equals("imageIconResource")) {
                    b10 = 22;
                }
                break;
        }
        switch (b10) {
            case 0:
                ((RNSBottomTabsScreenManagerInterface) this.mViewManager).setBottomScrollEdgeEffect(t3, (String) obj);
                break;
            case 1:
                ((RNSBottomTabsScreenManagerInterface) this.mViewManager).setTopScrollEdgeEffect(t3, (String) obj);
                break;
            case 2:
                ((RNSBottomTabsScreenManagerInterface) this.mViewManager).setLeftScrollEdgeEffect(t3, (String) obj);
                break;
            case 3:
                ((RNSBottomTabsScreenManagerInterface) this.mViewManager).setSpecialEffects(t3, (ReadableMap) obj);
                break;
            case 4:
                ((RNSBottomTabsScreenManagerInterface) this.mViewManager).setRightScrollEdgeEffect(t3, (String) obj);
                break;
            case 5:
                ((RNSBottomTabsScreenManagerInterface) this.mViewManager).setOrientation(t3, (String) obj);
                break;
            case 6:
                ((RNSBottomTabsScreenManagerInterface) this.mViewManager).setIsFocused(t3, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case 7:
                ((RNSBottomTabsScreenManagerInterface) this.mViewManager).setOverrideScrollViewContentInsetAdjustmentBehavior(t3, obj != null ? ((Boolean) obj).booleanValue() : true);
                break;
            case 8:
                ((RNSBottomTabsScreenManagerInterface) this.mViewManager).setTabKey(t3, obj != null ? (String) obj : null);
                break;
            case 9:
                ((RNSBottomTabsScreenManagerInterface) this.mViewManager).setIconImageSource(t3, (ReadableMap) obj);
                break;
            case 10:
                ((RNSBottomTabsScreenManagerInterface) this.mViewManager).setIconType(t3, (String) obj);
                break;
            case 11:
                ((RNSBottomTabsScreenManagerInterface) this.mViewManager).setSelectedIconSfSymbolName(t3, obj != null ? (String) obj : null);
                break;
            case 12:
                ((RNSBottomTabsScreenManagerInterface) this.mViewManager).setScrollEdgeAppearance(t3, new DynamicFromObject(obj));
                break;
            case 13:
                ((RNSBottomTabsScreenManagerInterface) this.mViewManager).setDrawableIconResourceName(t3, obj != null ? (String) obj : null);
                break;
            case 14:
                ((RNSBottomTabsScreenManagerInterface) this.mViewManager).setStandardAppearance(t3, new DynamicFromObject(obj));
                break;
            case 15:
                ((RNSBottomTabsScreenManagerInterface) this.mViewManager).setTitle(t3, obj != null ? (String) obj : null);
                break;
            case 16:
                ((RNSBottomTabsScreenManagerInterface) this.mViewManager).setIconSfSymbolName(t3, obj != null ? (String) obj : null);
                break;
            case 17:
                ((RNSBottomTabsScreenManagerInterface) this.mViewManager).setSystemItem(t3, (String) obj);
                break;
            case 18:
                ((RNSBottomTabsScreenManagerInterface) this.mViewManager).setSelectedIconImageSource(t3, (ReadableMap) obj);
                break;
            case 19:
                ((RNSBottomTabsScreenManagerInterface) this.mViewManager).setBadgeValue(t3, obj != null ? (String) obj : null);
                break;
            case 20:
                ((RNSBottomTabsScreenManagerInterface) this.mViewManager).setTabBarItemBadgeBackgroundColor(t3, ColorPropConverter.getColor(obj, t3.getContext()));
                break;
            case 21:
                ((RNSBottomTabsScreenManagerInterface) this.mViewManager).setTabBarItemBadgeTextColor(t3, ColorPropConverter.getColor(obj, t3.getContext()));
                break;
            case 22:
                ((RNSBottomTabsScreenManagerInterface) this.mViewManager).setImageIconResource(t3, (ReadableMap) obj);
                break;
            default:
                super.kotlinCompat$setProperty(t3, str, obj);
                break;
        }
    }
}

package com.facebook.react.viewmanagers;

import android.view.View;
import com.facebook.react.bridge.ColorPropConverter;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.uimanager.BaseViewManager;
import com.facebook.react.uimanager.BaseViewManagerDelegate;
import com.facebook.react.uimanager.LayoutShadowNode;
import com.facebook.react.viewmanagers.RNSScreenManagerInterface;
import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class RNSScreenManagerDelegate<T extends View, U extends BaseViewManager<T, ? extends LayoutShadowNode> & RNSScreenManagerInterface<T>> extends BaseViewManagerDelegate<T, U> {
    /* JADX WARN: Incorrect types in method signature: (TU;)V */
    public RNSScreenManagerDelegate(BaseViewManager baseViewManager) {
        super(baseViewManager);
    }

    @Override // com.facebook.react.uimanager.BaseViewManagerDelegate, com.facebook.react.uimanager.ViewManagerDelegate
    /* JADX INFO: renamed from: setProperty */
    public void kotlinCompat$setProperty(T t3, String str, Object obj) {
        byte b10;
        str.getClass();
        switch (str) {
            case "bottomScrollEdgeEffect":
                b10 = 0;
                break;
            case "homeIndicatorHidden":
                b10 = 1;
                break;
            case "topScrollEdgeEffect":
                b10 = 2;
                break;
            case "gestureEnabled":
                b10 = 3;
                break;
            case "leftScrollEdgeEffect":
                b10 = 4;
                break;
            case "hideKeyboardOnSwipe":
                b10 = 5;
                break;
            case "rightScrollEdgeEffect":
                b10 = 6;
                break;
            case "sheetCornerRadius":
                b10 = 7;
                break;
            case "navigationBarHidden":
                b10 = 8;
                break;
            case "statusBarTranslucent":
                b10 = 9;
                break;
            case "stackPresentation":
                b10 = 10;
                break;
            case "activityState":
                b10 = 11;
                break;
            case "statusBarColor":
                b10 = 12;
                break;
            case "statusBarStyle":
                b10 = 13;
                break;
            case "fullScreenSwipeShadowEnabled":
                b10 = 14;
                break;
            case "stackAnimation":
                b10 = 15;
                break;
            case "navigationBarColor":
                b10 = 16;
                break;
            case "screenId":
                b10 = 17;
                break;
            case "sheetInitialDetent":
                b10 = 18;
                break;
            case "sheetAllowedDetents":
                b10 = 19;
                break;
            case "replaceAnimation":
                b10 = 20;
                break;
            case "preventNativeDismiss":
                b10 = 21;
                break;
            case "statusBarHidden":
                b10 = 22;
                break;
            case "fullScreenSwipeEnabled":
                b10 = BinaryMemcacheOpcodes.QUITQ;
                break;
            case "gestureResponseDistance":
                b10 = 24;
                break;
            case "screenOrientation":
                b10 = BinaryMemcacheOpcodes.APPENDQ;
                break;
            case "sheetLargestUndimmedDetent":
                b10 = BinaryMemcacheOpcodes.PREPENDQ;
                break;
            case "transitionDuration":
                b10 = 27;
                break;
            case "swipeDirection":
                b10 = BinaryMemcacheOpcodes.TOUCH;
                break;
            case "customAnimationOnSwipe":
                b10 = BinaryMemcacheOpcodes.GAT;
                break;
            case "navigationBarTranslucent":
                b10 = BinaryMemcacheOpcodes.GATQ;
                break;
            case "sheetElevation":
                b10 = 31;
                break;
            case "sheetGrabberVisible":
                b10 = 32;
                break;
            case "statusBarAnimation":
                b10 = 33;
                break;
            case "nativeBackButtonDismissalEnabled":
                b10 = 34;
                break;
            case "sheetExpandsWhenScrolledToEdge":
                b10 = BinaryMemcacheOpcodes.GATK;
                break;
            default:
                b10 = -1;
                break;
        }
        switch (b10) {
            case 0:
                ((RNSScreenManagerInterface) this.mViewManager).setBottomScrollEdgeEffect(t3, (String) obj);
                break;
            case 1:
                ((RNSScreenManagerInterface) this.mViewManager).setHomeIndicatorHidden(t3, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case 2:
                ((RNSScreenManagerInterface) this.mViewManager).setTopScrollEdgeEffect(t3, (String) obj);
                break;
            case 3:
                ((RNSScreenManagerInterface) this.mViewManager).setGestureEnabled(t3, obj != null ? ((Boolean) obj).booleanValue() : true);
                break;
            case 4:
                ((RNSScreenManagerInterface) this.mViewManager).setLeftScrollEdgeEffect(t3, (String) obj);
                break;
            case 5:
                ((RNSScreenManagerInterface) this.mViewManager).setHideKeyboardOnSwipe(t3, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case 6:
                ((RNSScreenManagerInterface) this.mViewManager).setRightScrollEdgeEffect(t3, (String) obj);
                break;
            case 7:
                ((RNSScreenManagerInterface) this.mViewManager).setSheetCornerRadius(t3, obj != null ? ((Double) obj).floatValue() : -1.0f);
                break;
            case 8:
                ((RNSScreenManagerInterface) this.mViewManager).setNavigationBarHidden(t3, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case 9:
                ((RNSScreenManagerInterface) this.mViewManager).setStatusBarTranslucent(t3, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case 10:
                ((RNSScreenManagerInterface) this.mViewManager).setStackPresentation(t3, (String) obj);
                break;
            case 11:
                ((RNSScreenManagerInterface) this.mViewManager).setActivityState(t3, obj != null ? ((Double) obj).floatValue() : -1.0f);
                break;
            case 12:
                ((RNSScreenManagerInterface) this.mViewManager).setStatusBarColor(t3, ColorPropConverter.getColor(obj, t3.getContext()));
                break;
            case 13:
                ((RNSScreenManagerInterface) this.mViewManager).setStatusBarStyle(t3, obj != null ? (String) obj : null);
                break;
            case 14:
                ((RNSScreenManagerInterface) this.mViewManager).setFullScreenSwipeShadowEnabled(t3, obj != null ? ((Boolean) obj).booleanValue() : true);
                break;
            case 15:
                ((RNSScreenManagerInterface) this.mViewManager).setStackAnimation(t3, (String) obj);
                break;
            case 16:
                ((RNSScreenManagerInterface) this.mViewManager).setNavigationBarColor(t3, ColorPropConverter.getColor(obj, t3.getContext()));
                break;
            case 17:
                ((RNSScreenManagerInterface) this.mViewManager).setScreenId(t3, obj == null ? "" : (String) obj);
                break;
            case 18:
                ((RNSScreenManagerInterface) this.mViewManager).setSheetInitialDetent(t3, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case 19:
                ((RNSScreenManagerInterface) this.mViewManager).setSheetAllowedDetents(t3, (ReadableArray) obj);
                break;
            case 20:
                ((RNSScreenManagerInterface) this.mViewManager).setReplaceAnimation(t3, (String) obj);
                break;
            case 21:
                ((RNSScreenManagerInterface) this.mViewManager).setPreventNativeDismiss(t3, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case 22:
                ((RNSScreenManagerInterface) this.mViewManager).setStatusBarHidden(t3, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case 23:
                ((RNSScreenManagerInterface) this.mViewManager).setFullScreenSwipeEnabled(t3, (String) obj);
                break;
            case 24:
                ((RNSScreenManagerInterface) this.mViewManager).setGestureResponseDistance(t3, (ReadableMap) obj);
                break;
            case 25:
                ((RNSScreenManagerInterface) this.mViewManager).setScreenOrientation(t3, obj != null ? (String) obj : null);
                break;
            case 26:
                ((RNSScreenManagerInterface) this.mViewManager).setSheetLargestUndimmedDetent(t3, obj != null ? ((Double) obj).intValue() : -1);
                break;
            case 27:
                ((RNSScreenManagerInterface) this.mViewManager).setTransitionDuration(t3, obj == null ? 500 : ((Double) obj).intValue());
                break;
            case 28:
                ((RNSScreenManagerInterface) this.mViewManager).setSwipeDirection(t3, (String) obj);
                break;
            case 29:
                ((RNSScreenManagerInterface) this.mViewManager).setCustomAnimationOnSwipe(t3, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case 30:
                ((RNSScreenManagerInterface) this.mViewManager).setNavigationBarTranslucent(t3, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case 31:
                ((RNSScreenManagerInterface) this.mViewManager).setSheetElevation(t3, obj != null ? ((Double) obj).intValue() : 24);
                break;
            case 32:
                ((RNSScreenManagerInterface) this.mViewManager).setSheetGrabberVisible(t3, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case 33:
                ((RNSScreenManagerInterface) this.mViewManager).setStatusBarAnimation(t3, obj != null ? (String) obj : null);
                break;
            case 34:
                ((RNSScreenManagerInterface) this.mViewManager).setNativeBackButtonDismissalEnabled(t3, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case 35:
                ((RNSScreenManagerInterface) this.mViewManager).setSheetExpandsWhenScrolledToEdge(t3, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            default:
                super.kotlinCompat$setProperty(t3, str, obj);
                break;
        }
    }
}

package com.facebook.react.viewmanagers;

import android.view.View;
import com.facebook.react.bridge.ColorPropConverter;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.uimanager.BaseViewManager;
import com.facebook.react.uimanager.BaseViewManagerDelegate;
import com.facebook.react.uimanager.LayoutShadowNode;
import com.facebook.react.viewmanagers.RNSModalScreenManagerInterface;
import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class RNSModalScreenManagerDelegate<T extends View, U extends BaseViewManager<T, ? extends LayoutShadowNode> & RNSModalScreenManagerInterface<T>> extends BaseViewManagerDelegate<T, U> {
    /* JADX WARN: Incorrect types in method signature: (TU;)V */
    public RNSModalScreenManagerDelegate(BaseViewManager baseViewManager) {
        super(baseViewManager);
    }

    @Override // com.facebook.react.uimanager.BaseViewManagerDelegate, com.facebook.react.uimanager.ViewManagerDelegate
    /* JADX INFO: renamed from: setProperty */
    public void kotlinCompat$setProperty(T t3, String str, Object obj) {
        byte b10;
        str.getClass();
        switch (str) {
            case "homeIndicatorHidden":
                b10 = 0;
                break;
            case "gestureEnabled":
                b10 = 1;
                break;
            case "hideKeyboardOnSwipe":
                b10 = 2;
                break;
            case "sheetCornerRadius":
                b10 = 3;
                break;
            case "navigationBarHidden":
                b10 = 4;
                break;
            case "statusBarTranslucent":
                b10 = 5;
                break;
            case "stackPresentation":
                b10 = 6;
                break;
            case "activityState":
                b10 = 7;
                break;
            case "statusBarColor":
                b10 = 8;
                break;
            case "statusBarStyle":
                b10 = 9;
                break;
            case "fullScreenSwipeShadowEnabled":
                b10 = 10;
                break;
            case "stackAnimation":
                b10 = 11;
                break;
            case "navigationBarColor":
                b10 = 12;
                break;
            case "screenId":
                b10 = 13;
                break;
            case "sheetInitialDetent":
                b10 = 14;
                break;
            case "sheetAllowedDetents":
                b10 = 15;
                break;
            case "replaceAnimation":
                b10 = 16;
                break;
            case "preventNativeDismiss":
                b10 = 17;
                break;
            case "statusBarHidden":
                b10 = 18;
                break;
            case "fullScreenSwipeEnabled":
                b10 = 19;
                break;
            case "gestureResponseDistance":
                b10 = 20;
                break;
            case "screenOrientation":
                b10 = 21;
                break;
            case "sheetLargestUndimmedDetent":
                b10 = 22;
                break;
            case "transitionDuration":
                b10 = BinaryMemcacheOpcodes.QUITQ;
                break;
            case "swipeDirection":
                b10 = 24;
                break;
            case "customAnimationOnSwipe":
                b10 = BinaryMemcacheOpcodes.APPENDQ;
                break;
            case "navigationBarTranslucent":
                b10 = BinaryMemcacheOpcodes.PREPENDQ;
                break;
            case "sheetElevation":
                b10 = 27;
                break;
            case "sheetGrabberVisible":
                b10 = BinaryMemcacheOpcodes.TOUCH;
                break;
            case "statusBarAnimation":
                b10 = BinaryMemcacheOpcodes.GAT;
                break;
            case "nativeBackButtonDismissalEnabled":
                b10 = BinaryMemcacheOpcodes.GATQ;
                break;
            case "sheetExpandsWhenScrolledToEdge":
                b10 = 31;
                break;
            default:
                b10 = -1;
                break;
        }
        switch (b10) {
            case 0:
                ((RNSModalScreenManagerInterface) this.mViewManager).setHomeIndicatorHidden(t3, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case 1:
                ((RNSModalScreenManagerInterface) this.mViewManager).setGestureEnabled(t3, obj != null ? ((Boolean) obj).booleanValue() : true);
                break;
            case 2:
                ((RNSModalScreenManagerInterface) this.mViewManager).setHideKeyboardOnSwipe(t3, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case 3:
                ((RNSModalScreenManagerInterface) this.mViewManager).setSheetCornerRadius(t3, obj != null ? ((Double) obj).floatValue() : -1.0f);
                break;
            case 4:
                ((RNSModalScreenManagerInterface) this.mViewManager).setNavigationBarHidden(t3, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case 5:
                ((RNSModalScreenManagerInterface) this.mViewManager).setStatusBarTranslucent(t3, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case 6:
                ((RNSModalScreenManagerInterface) this.mViewManager).setStackPresentation(t3, (String) obj);
                break;
            case 7:
                ((RNSModalScreenManagerInterface) this.mViewManager).setActivityState(t3, obj != null ? ((Double) obj).floatValue() : -1.0f);
                break;
            case 8:
                ((RNSModalScreenManagerInterface) this.mViewManager).setStatusBarColor(t3, ColorPropConverter.getColor(obj, t3.getContext()));
                break;
            case 9:
                ((RNSModalScreenManagerInterface) this.mViewManager).setStatusBarStyle(t3, obj != null ? (String) obj : null);
                break;
            case 10:
                ((RNSModalScreenManagerInterface) this.mViewManager).setFullScreenSwipeShadowEnabled(t3, obj != null ? ((Boolean) obj).booleanValue() : true);
                break;
            case 11:
                ((RNSModalScreenManagerInterface) this.mViewManager).setStackAnimation(t3, (String) obj);
                break;
            case 12:
                ((RNSModalScreenManagerInterface) this.mViewManager).setNavigationBarColor(t3, ColorPropConverter.getColor(obj, t3.getContext()));
                break;
            case 13:
                ((RNSModalScreenManagerInterface) this.mViewManager).setScreenId(t3, obj == null ? "" : (String) obj);
                break;
            case 14:
                ((RNSModalScreenManagerInterface) this.mViewManager).setSheetInitialDetent(t3, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case 15:
                ((RNSModalScreenManagerInterface) this.mViewManager).setSheetAllowedDetents(t3, (ReadableArray) obj);
                break;
            case 16:
                ((RNSModalScreenManagerInterface) this.mViewManager).setReplaceAnimation(t3, (String) obj);
                break;
            case 17:
                ((RNSModalScreenManagerInterface) this.mViewManager).setPreventNativeDismiss(t3, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case 18:
                ((RNSModalScreenManagerInterface) this.mViewManager).setStatusBarHidden(t3, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case 19:
                ((RNSModalScreenManagerInterface) this.mViewManager).setFullScreenSwipeEnabled(t3, (String) obj);
                break;
            case 20:
                ((RNSModalScreenManagerInterface) this.mViewManager).setGestureResponseDistance(t3, (ReadableMap) obj);
                break;
            case 21:
                ((RNSModalScreenManagerInterface) this.mViewManager).setScreenOrientation(t3, obj != null ? (String) obj : null);
                break;
            case 22:
                ((RNSModalScreenManagerInterface) this.mViewManager).setSheetLargestUndimmedDetent(t3, obj != null ? ((Double) obj).intValue() : -1);
                break;
            case 23:
                ((RNSModalScreenManagerInterface) this.mViewManager).setTransitionDuration(t3, obj == null ? 500 : ((Double) obj).intValue());
                break;
            case 24:
                ((RNSModalScreenManagerInterface) this.mViewManager).setSwipeDirection(t3, (String) obj);
                break;
            case 25:
                ((RNSModalScreenManagerInterface) this.mViewManager).setCustomAnimationOnSwipe(t3, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case 26:
                ((RNSModalScreenManagerInterface) this.mViewManager).setNavigationBarTranslucent(t3, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case 27:
                ((RNSModalScreenManagerInterface) this.mViewManager).setSheetElevation(t3, obj != null ? ((Double) obj).intValue() : 24);
                break;
            case 28:
                ((RNSModalScreenManagerInterface) this.mViewManager).setSheetGrabberVisible(t3, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case 29:
                ((RNSModalScreenManagerInterface) this.mViewManager).setStatusBarAnimation(t3, obj != null ? (String) obj : null);
                break;
            case 30:
                ((RNSModalScreenManagerInterface) this.mViewManager).setNativeBackButtonDismissalEnabled(t3, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case 31:
                ((RNSModalScreenManagerInterface) this.mViewManager).setSheetExpandsWhenScrolledToEdge(t3, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            default:
                super.kotlinCompat$setProperty(t3, str, obj);
                break;
        }
    }
}

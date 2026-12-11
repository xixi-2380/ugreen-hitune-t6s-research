package com.facebook.react.viewmanagers;

import android.view.View;
import com.facebook.react.bridge.ColorPropConverter;
import com.facebook.react.bridge.DynamicFromObject;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.uimanager.BaseViewManager;
import com.facebook.react.uimanager.BaseViewManagerDelegate;
import com.facebook.react.uimanager.LayoutShadowNode;
import com.facebook.react.uimanager.ViewProps;
import com.facebook.react.viewmanagers.RNSVGLineManagerInterface;
import com.yalantis.ucrop.view.CropImageView;
import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class RNSVGLineManagerDelegate<T extends View, U extends BaseViewManager<T, ? extends LayoutShadowNode> & RNSVGLineManagerInterface<T>> extends BaseViewManagerDelegate<T, U> {
    /* JADX WARN: Incorrect types in method signature: (TU;)V */
    public RNSVGLineManagerDelegate(BaseViewManager baseViewManager) {
        super(baseViewManager);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.facebook.react.uimanager.BaseViewManagerDelegate, com.facebook.react.uimanager.ViewManagerDelegate
    /* JADX INFO: renamed from: setProperty */
    public void kotlinCompat$setProperty(T t3, String str, Object obj) {
        str.getClass();
        byte b10 = -1;
        switch (str.hashCode()) {
            case -1274492040:
                if (str.equals(ViewProps.FILTER)) {
                    b10 = 0;
                }
                break;
            case -1267206133:
                if (str.equals(ViewProps.OPACITY)) {
                    b10 = 1;
                }
                break;
            case -1081239615:
                if (str.equals("matrix")) {
                    b10 = 2;
                }
                break;
            case -993894751:
                if (str.equals("propList")) {
                    b10 = 3;
                }
                break;
            case -933864895:
                if (str.equals("markerEnd")) {
                    b10 = 4;
                }
                break;
            case -933857362:
                if (str.equals("markerMid")) {
                    b10 = 5;
                }
                break;
            case -891980232:
                if (str.equals("stroke")) {
                    b10 = 6;
                }
                break;
            case -729118945:
                if (str.equals("fillRule")) {
                    b10 = 7;
                }
                break;
            case -416535885:
                if (str.equals("strokeOpacity")) {
                    b10 = 8;
                }
                break;
            case -293492298:
                if (str.equals(ViewProps.POINTER_EVENTS)) {
                    b10 = 9;
                }
                break;
            case -53677816:
                if (str.equals("fillOpacity")) {
                    b10 = 10;
                }
                break;
            case -44578051:
                if (str.equals("strokeDashoffset")) {
                    b10 = 11;
                }
                break;
            case 3769:
                if (str.equals("x1")) {
                    b10 = 12;
                }
                break;
            case 3770:
                if (str.equals("x2")) {
                    b10 = 13;
                }
                break;
            case 3800:
                if (str.equals("y1")) {
                    b10 = 14;
                }
                break;
            case 3801:
                if (str.equals("y2")) {
                    b10 = 15;
                }
                break;
            case 3143043:
                if (str.equals("fill")) {
                    b10 = 16;
                }
                break;
            case 3344108:
                if (str.equals("mask")) {
                    b10 = 17;
                }
                break;
            case 3373707:
                if (str.equals("name")) {
                    b10 = 18;
                }
                break;
            case 78845486:
                if (str.equals("strokeMiterlimit")) {
                    b10 = 19;
                }
                break;
            case 94842723:
                if (str.equals(ViewProps.COLOR)) {
                    b10 = 20;
                }
                break;
            case 104482996:
                if (str.equals("vectorEffect")) {
                    b10 = 21;
                }
                break;
            case 217109576:
                if (str.equals("markerStart")) {
                    b10 = 22;
                }
                break;
            case 401643183:
                if (str.equals("strokeDasharray")) {
                    b10 = BinaryMemcacheOpcodes.QUITQ;
                }
                break;
            case 917656469:
                if (str.equals("clipPath")) {
                    b10 = BinaryMemcacheOpcodes.FLUSHQ;
                }
                break;
            case 917735020:
                if (str.equals("clipRule")) {
                    b10 = BinaryMemcacheOpcodes.APPENDQ;
                }
                break;
            case 1027575302:
                if (str.equals("strokeLinecap")) {
                    b10 = BinaryMemcacheOpcodes.PREPENDQ;
                }
                break;
            case 1671764162:
                if (str.equals(ViewProps.DISPLAY)) {
                    b10 = 27;
                }
                break;
            case 1790285174:
                if (str.equals("strokeLinejoin")) {
                    b10 = BinaryMemcacheOpcodes.TOUCH;
                }
                break;
            case 1847674614:
                if (str.equals("responsible")) {
                    b10 = BinaryMemcacheOpcodes.GAT;
                }
                break;
            case 1924065902:
                if (str.equals("strokeWidth")) {
                    b10 = BinaryMemcacheOpcodes.GATQ;
                }
                break;
        }
        float fFloatValue = CropImageView.DEFAULT_ASPECT_RATIO;
        switch (b10) {
            case 0:
                ((RNSVGLineManagerInterface) this.mViewManager).setFilter(t3, obj != null ? (String) obj : null);
                break;
            case 1:
                this.mViewManager.setOpacity(t3, obj != null ? ((Double) obj).floatValue() : 1.0f);
                break;
            case 2:
                ((RNSVGLineManagerInterface) this.mViewManager).setMatrix(t3, (ReadableArray) obj);
                break;
            case 3:
                ((RNSVGLineManagerInterface) this.mViewManager).setPropList(t3, (ReadableArray) obj);
                break;
            case 4:
                ((RNSVGLineManagerInterface) this.mViewManager).setMarkerEnd(t3, obj != null ? (String) obj : null);
                break;
            case 5:
                ((RNSVGLineManagerInterface) this.mViewManager).setMarkerMid(t3, obj != null ? (String) obj : null);
                break;
            case 6:
                ((RNSVGLineManagerInterface) this.mViewManager).setStroke(t3, new DynamicFromObject(obj));
                break;
            case 7:
                ((RNSVGLineManagerInterface) this.mViewManager).setFillRule(t3, obj != null ? ((Double) obj).intValue() : 1);
                break;
            case 8:
                ((RNSVGLineManagerInterface) this.mViewManager).setStrokeOpacity(t3, obj != null ? ((Double) obj).floatValue() : 1.0f);
                break;
            case 9:
                ((RNSVGLineManagerInterface) this.mViewManager).setPointerEvents(t3, obj != null ? (String) obj : null);
                break;
            case 10:
                ((RNSVGLineManagerInterface) this.mViewManager).setFillOpacity(t3, obj != null ? ((Double) obj).floatValue() : 1.0f);
                break;
            case 11:
                RNSVGLineManagerInterface rNSVGLineManagerInterface = (RNSVGLineManagerInterface) this.mViewManager;
                if (obj != null) {
                    fFloatValue = ((Double) obj).floatValue();
                }
                rNSVGLineManagerInterface.setStrokeDashoffset(t3, fFloatValue);
                break;
            case 12:
                ((RNSVGLineManagerInterface) this.mViewManager).setX1(t3, new DynamicFromObject(obj));
                break;
            case 13:
                ((RNSVGLineManagerInterface) this.mViewManager).setX2(t3, new DynamicFromObject(obj));
                break;
            case 14:
                ((RNSVGLineManagerInterface) this.mViewManager).setY1(t3, new DynamicFromObject(obj));
                break;
            case 15:
                ((RNSVGLineManagerInterface) this.mViewManager).setY2(t3, new DynamicFromObject(obj));
                break;
            case 16:
                ((RNSVGLineManagerInterface) this.mViewManager).setFill(t3, new DynamicFromObject(obj));
                break;
            case 17:
                ((RNSVGLineManagerInterface) this.mViewManager).setMask(t3, obj != null ? (String) obj : null);
                break;
            case 18:
                ((RNSVGLineManagerInterface) this.mViewManager).setName(t3, obj != null ? (String) obj : null);
                break;
            case 19:
                RNSVGLineManagerInterface rNSVGLineManagerInterface2 = (RNSVGLineManagerInterface) this.mViewManager;
                if (obj != null) {
                    fFloatValue = ((Double) obj).floatValue();
                }
                rNSVGLineManagerInterface2.setStrokeMiterlimit(t3, fFloatValue);
                break;
            case 20:
                ((RNSVGLineManagerInterface) this.mViewManager).setColor(t3, ColorPropConverter.getColor(obj, t3.getContext()));
                break;
            case 21:
                ((RNSVGLineManagerInterface) this.mViewManager).setVectorEffect(t3, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case 22:
                ((RNSVGLineManagerInterface) this.mViewManager).setMarkerStart(t3, obj != null ? (String) obj : null);
                break;
            case 23:
                ((RNSVGLineManagerInterface) this.mViewManager).setStrokeDasharray(t3, new DynamicFromObject(obj));
                break;
            case 24:
                ((RNSVGLineManagerInterface) this.mViewManager).setClipPath(t3, obj != null ? (String) obj : null);
                break;
            case 25:
                ((RNSVGLineManagerInterface) this.mViewManager).setClipRule(t3, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case 26:
                ((RNSVGLineManagerInterface) this.mViewManager).setStrokeLinecap(t3, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case 27:
                ((RNSVGLineManagerInterface) this.mViewManager).setDisplay(t3, obj != null ? (String) obj : null);
                break;
            case 28:
                ((RNSVGLineManagerInterface) this.mViewManager).setStrokeLinejoin(t3, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case 29:
                ((RNSVGLineManagerInterface) this.mViewManager).setResponsible(t3, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case 30:
                ((RNSVGLineManagerInterface) this.mViewManager).setStrokeWidth(t3, new DynamicFromObject(obj));
                break;
            default:
                super.kotlinCompat$setProperty(t3, str, obj);
                break;
        }
    }
}

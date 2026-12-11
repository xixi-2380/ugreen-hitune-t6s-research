package com.facebook.react.viewmanagers;

import android.view.View;
import com.facebook.react.bridge.ColorPropConverter;
import com.facebook.react.bridge.DynamicFromObject;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.uimanager.BaseViewManager;
import com.facebook.react.uimanager.BaseViewManagerDelegate;
import com.facebook.react.uimanager.LayoutShadowNode;
import com.facebook.react.uimanager.ViewProps;
import com.facebook.react.viewmanagers.RNSVGPatternManagerInterface;
import com.yalantis.ucrop.view.CropImageView;
import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class RNSVGPatternManagerDelegate<T extends View, U extends BaseViewManager<T, ? extends LayoutShadowNode> & RNSVGPatternManagerInterface<T>> extends BaseViewManagerDelegate<T, U> {
    /* JADX WARN: Incorrect types in method signature: (TU;)V */
    public RNSVGPatternManagerDelegate(BaseViewManager baseViewManager) {
        super(baseViewManager);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.facebook.react.uimanager.BaseViewManagerDelegate, com.facebook.react.uimanager.ViewManagerDelegate
    /* JADX INFO: renamed from: setProperty */
    public void kotlinCompat$setProperty(T t3, String str, Object obj) {
        str.getClass();
        byte b10 = -1;
        switch (str.hashCode()) {
            case -1567958285:
                if (str.equals("vbHeight")) {
                    b10 = 0;
                }
                break;
            case -1274492040:
                if (str.equals(ViewProps.FILTER)) {
                    b10 = 1;
                }
                break;
            case -1267206133:
                if (str.equals(ViewProps.OPACITY)) {
                    b10 = 2;
                }
                break;
            case -1221029593:
                if (str.equals("height")) {
                    b10 = 3;
                }
                break;
            case -1081239615:
                if (str.equals("matrix")) {
                    b10 = 4;
                }
                break;
            case -993894751:
                if (str.equals("propList")) {
                    b10 = 5;
                }
                break;
            case -933864895:
                if (str.equals("markerEnd")) {
                    b10 = 6;
                }
                break;
            case -933857362:
                if (str.equals("markerMid")) {
                    b10 = 7;
                }
                break;
            case -891980232:
                if (str.equals("stroke")) {
                    b10 = 8;
                }
                break;
            case -734428249:
                if (str.equals(ViewProps.FONT_WEIGHT)) {
                    b10 = 9;
                }
                break;
            case -729118945:
                if (str.equals("fillRule")) {
                    b10 = 10;
                }
                break;
            case -416535885:
                if (str.equals("strokeOpacity")) {
                    b10 = 11;
                }
                break;
            case -293492298:
                if (str.equals(ViewProps.POINTER_EVENTS)) {
                    b10 = 12;
                }
                break;
            case -207800897:
                if (str.equals("patternUnits")) {
                    b10 = 13;
                }
                break;
            case -128680410:
                if (str.equals("patternContentUnits")) {
                    b10 = 14;
                }
                break;
            case -53677816:
                if (str.equals("fillOpacity")) {
                    b10 = 15;
                }
                break;
            case -44578051:
                if (str.equals("strokeDashoffset")) {
                    b10 = 16;
                }
                break;
            case 120:
                if (str.equals("x")) {
                    b10 = 17;
                }
                break;
            case 121:
                if (str.equals("y")) {
                    b10 = 18;
                }
                break;
            case 3143043:
                if (str.equals("fill")) {
                    b10 = 19;
                }
                break;
            case 3148879:
                if (str.equals("font")) {
                    b10 = 20;
                }
                break;
            case 3344108:
                if (str.equals("mask")) {
                    b10 = 21;
                }
                break;
            case 3351622:
                if (str.equals("minX")) {
                    b10 = 22;
                }
                break;
            case 3351623:
                if (str.equals("minY")) {
                    b10 = BinaryMemcacheOpcodes.QUITQ;
                }
                break;
            case 3373707:
                if (str.equals("name")) {
                    b10 = BinaryMemcacheOpcodes.FLUSHQ;
                }
                break;
            case 78845486:
                if (str.equals("strokeMiterlimit")) {
                    b10 = BinaryMemcacheOpcodes.APPENDQ;
                }
                break;
            case 92903173:
                if (str.equals("align")) {
                    b10 = BinaryMemcacheOpcodes.PREPENDQ;
                }
                break;
            case 94842723:
                if (str.equals(ViewProps.COLOR)) {
                    b10 = 27;
                }
                break;
            case 104482996:
                if (str.equals("vectorEffect")) {
                    b10 = BinaryMemcacheOpcodes.TOUCH;
                }
                break;
            case 113126854:
                if (str.equals("width")) {
                    b10 = BinaryMemcacheOpcodes.GAT;
                }
                break;
            case 217109576:
                if (str.equals("markerStart")) {
                    b10 = BinaryMemcacheOpcodes.GATQ;
                }
                break;
            case 240482938:
                if (str.equals("vbWidth")) {
                    b10 = 31;
                }
                break;
            case 365601008:
                if (str.equals(ViewProps.FONT_SIZE)) {
                    b10 = 32;
                }
                break;
            case 401643183:
                if (str.equals("strokeDasharray")) {
                    b10 = 33;
                }
                break;
            case 746561980:
                if (str.equals("patternTransform")) {
                    b10 = 34;
                }
                break;
            case 917656469:
                if (str.equals("clipPath")) {
                    b10 = BinaryMemcacheOpcodes.GATK;
                }
                break;
            case 917735020:
                if (str.equals("clipRule")) {
                    b10 = BinaryMemcacheOpcodes.GATKQ;
                }
                break;
            case 1027575302:
                if (str.equals("strokeLinecap")) {
                    b10 = 37;
                }
                break;
            case 1671764162:
                if (str.equals(ViewProps.DISPLAY)) {
                    b10 = 38;
                }
                break;
            case 1790285174:
                if (str.equals("strokeLinejoin")) {
                    b10 = 39;
                }
                break;
            case 1847674614:
                if (str.equals("responsible")) {
                    b10 = 40;
                }
                break;
            case 1908075304:
                if (str.equals("meetOrSlice")) {
                    b10 = 41;
                }
                break;
            case 1924065902:
                if (str.equals("strokeWidth")) {
                    b10 = 42;
                }
                break;
        }
        float fFloatValue = CropImageView.DEFAULT_ASPECT_RATIO;
        switch (b10) {
            case 0:
                RNSVGPatternManagerInterface rNSVGPatternManagerInterface = (RNSVGPatternManagerInterface) this.mViewManager;
                if (obj != null) {
                    fFloatValue = ((Double) obj).floatValue();
                }
                rNSVGPatternManagerInterface.setVbHeight(t3, fFloatValue);
                break;
            case 1:
                ((RNSVGPatternManagerInterface) this.mViewManager).setFilter(t3, obj != null ? (String) obj : null);
                break;
            case 2:
                this.mViewManager.setOpacity(t3, obj != null ? ((Double) obj).floatValue() : 1.0f);
                break;
            case 3:
                ((RNSVGPatternManagerInterface) this.mViewManager).setHeight(t3, new DynamicFromObject(obj));
                break;
            case 4:
                ((RNSVGPatternManagerInterface) this.mViewManager).setMatrix(t3, (ReadableArray) obj);
                break;
            case 5:
                ((RNSVGPatternManagerInterface) this.mViewManager).setPropList(t3, (ReadableArray) obj);
                break;
            case 6:
                ((RNSVGPatternManagerInterface) this.mViewManager).setMarkerEnd(t3, obj != null ? (String) obj : null);
                break;
            case 7:
                ((RNSVGPatternManagerInterface) this.mViewManager).setMarkerMid(t3, obj != null ? (String) obj : null);
                break;
            case 8:
                ((RNSVGPatternManagerInterface) this.mViewManager).setStroke(t3, new DynamicFromObject(obj));
                break;
            case 9:
                ((RNSVGPatternManagerInterface) this.mViewManager).setFontWeight(t3, new DynamicFromObject(obj));
                break;
            case 10:
                ((RNSVGPatternManagerInterface) this.mViewManager).setFillRule(t3, obj != null ? ((Double) obj).intValue() : 1);
                break;
            case 11:
                ((RNSVGPatternManagerInterface) this.mViewManager).setStrokeOpacity(t3, obj != null ? ((Double) obj).floatValue() : 1.0f);
                break;
            case 12:
                ((RNSVGPatternManagerInterface) this.mViewManager).setPointerEvents(t3, obj != null ? (String) obj : null);
                break;
            case 13:
                ((RNSVGPatternManagerInterface) this.mViewManager).setPatternUnits(t3, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case 14:
                ((RNSVGPatternManagerInterface) this.mViewManager).setPatternContentUnits(t3, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case 15:
                ((RNSVGPatternManagerInterface) this.mViewManager).setFillOpacity(t3, obj != null ? ((Double) obj).floatValue() : 1.0f);
                break;
            case 16:
                RNSVGPatternManagerInterface rNSVGPatternManagerInterface2 = (RNSVGPatternManagerInterface) this.mViewManager;
                if (obj != null) {
                    fFloatValue = ((Double) obj).floatValue();
                }
                rNSVGPatternManagerInterface2.setStrokeDashoffset(t3, fFloatValue);
                break;
            case 17:
                ((RNSVGPatternManagerInterface) this.mViewManager).setX(t3, new DynamicFromObject(obj));
                break;
            case 18:
                ((RNSVGPatternManagerInterface) this.mViewManager).setY(t3, new DynamicFromObject(obj));
                break;
            case 19:
                ((RNSVGPatternManagerInterface) this.mViewManager).setFill(t3, new DynamicFromObject(obj));
                break;
            case 20:
                ((RNSVGPatternManagerInterface) this.mViewManager).setFont(t3, new DynamicFromObject(obj));
                break;
            case 21:
                ((RNSVGPatternManagerInterface) this.mViewManager).setMask(t3, obj != null ? (String) obj : null);
                break;
            case 22:
                RNSVGPatternManagerInterface rNSVGPatternManagerInterface3 = (RNSVGPatternManagerInterface) this.mViewManager;
                if (obj != null) {
                    fFloatValue = ((Double) obj).floatValue();
                }
                rNSVGPatternManagerInterface3.setMinX(t3, fFloatValue);
                break;
            case 23:
                RNSVGPatternManagerInterface rNSVGPatternManagerInterface4 = (RNSVGPatternManagerInterface) this.mViewManager;
                if (obj != null) {
                    fFloatValue = ((Double) obj).floatValue();
                }
                rNSVGPatternManagerInterface4.setMinY(t3, fFloatValue);
                break;
            case 24:
                ((RNSVGPatternManagerInterface) this.mViewManager).setName(t3, obj != null ? (String) obj : null);
                break;
            case 25:
                RNSVGPatternManagerInterface rNSVGPatternManagerInterface5 = (RNSVGPatternManagerInterface) this.mViewManager;
                if (obj != null) {
                    fFloatValue = ((Double) obj).floatValue();
                }
                rNSVGPatternManagerInterface5.setStrokeMiterlimit(t3, fFloatValue);
                break;
            case 26:
                ((RNSVGPatternManagerInterface) this.mViewManager).setAlign(t3, obj != null ? (String) obj : null);
                break;
            case 27:
                ((RNSVGPatternManagerInterface) this.mViewManager).setColor(t3, ColorPropConverter.getColor(obj, t3.getContext()));
                break;
            case 28:
                ((RNSVGPatternManagerInterface) this.mViewManager).setVectorEffect(t3, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case 29:
                ((RNSVGPatternManagerInterface) this.mViewManager).setWidth(t3, new DynamicFromObject(obj));
                break;
            case 30:
                ((RNSVGPatternManagerInterface) this.mViewManager).setMarkerStart(t3, obj != null ? (String) obj : null);
                break;
            case 31:
                RNSVGPatternManagerInterface rNSVGPatternManagerInterface6 = (RNSVGPatternManagerInterface) this.mViewManager;
                if (obj != null) {
                    fFloatValue = ((Double) obj).floatValue();
                }
                rNSVGPatternManagerInterface6.setVbWidth(t3, fFloatValue);
                break;
            case 32:
                ((RNSVGPatternManagerInterface) this.mViewManager).setFontSize(t3, new DynamicFromObject(obj));
                break;
            case 33:
                ((RNSVGPatternManagerInterface) this.mViewManager).setStrokeDasharray(t3, new DynamicFromObject(obj));
                break;
            case 34:
                ((RNSVGPatternManagerInterface) this.mViewManager).setPatternTransform(t3, (ReadableArray) obj);
                break;
            case 35:
                ((RNSVGPatternManagerInterface) this.mViewManager).setClipPath(t3, obj != null ? (String) obj : null);
                break;
            case 36:
                ((RNSVGPatternManagerInterface) this.mViewManager).setClipRule(t3, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case 37:
                ((RNSVGPatternManagerInterface) this.mViewManager).setStrokeLinecap(t3, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case 38:
                ((RNSVGPatternManagerInterface) this.mViewManager).setDisplay(t3, obj != null ? (String) obj : null);
                break;
            case 39:
                ((RNSVGPatternManagerInterface) this.mViewManager).setStrokeLinejoin(t3, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case 40:
                ((RNSVGPatternManagerInterface) this.mViewManager).setResponsible(t3, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case 41:
                ((RNSVGPatternManagerInterface) this.mViewManager).setMeetOrSlice(t3, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case 42:
                ((RNSVGPatternManagerInterface) this.mViewManager).setStrokeWidth(t3, new DynamicFromObject(obj));
                break;
            default:
                super.kotlinCompat$setProperty(t3, str, obj);
                break;
        }
    }
}

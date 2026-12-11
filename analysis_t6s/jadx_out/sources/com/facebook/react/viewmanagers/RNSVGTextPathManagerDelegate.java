package com.facebook.react.viewmanagers;

import android.view.View;
import com.aliyun.alink.linksdk.alcs.coap.resources.LinkFormat;
import com.facebook.react.bridge.ColorPropConverter;
import com.facebook.react.bridge.DynamicFromObject;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.uimanager.BaseViewManager;
import com.facebook.react.uimanager.BaseViewManagerDelegate;
import com.facebook.react.uimanager.LayoutShadowNode;
import com.facebook.react.uimanager.ViewProps;
import com.facebook.react.viewmanagers.RNSVGTextPathManagerInterface;
import com.yalantis.ucrop.view.CropImageView;
import io.netty.handler.codec.http.HttpConstants;
import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class RNSVGTextPathManagerDelegate<T extends View, U extends BaseViewManager<T, ? extends LayoutShadowNode> & RNSVGTextPathManagerInterface<T>> extends BaseViewManagerDelegate<T, U> {
    /* JADX WARN: Incorrect types in method signature: (TU;)V */
    public RNSVGTextPathManagerDelegate(BaseViewManager baseViewManager) {
        super(baseViewManager);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.facebook.react.uimanager.BaseViewManagerDelegate, com.facebook.react.uimanager.ViewManagerDelegate
    /* JADX INFO: renamed from: setProperty */
    public void kotlinCompat$setProperty(T t3, String str, Object obj) {
        str.getClass();
        byte b10 = -1;
        switch (str.hashCode()) {
            case -2012158909:
                if (str.equals("spacing")) {
                    b10 = 0;
                }
                break;
            case -1993948267:
                if (str.equals("startOffset")) {
                    b10 = 1;
                }
                break;
            case -1603134955:
                if (str.equals("lengthAdjust")) {
                    b10 = 2;
                }
                break;
            case -1274492040:
                if (str.equals(ViewProps.FILTER)) {
                    b10 = 3;
                }
                break;
            case -1267206133:
                if (str.equals(ViewProps.OPACITY)) {
                    b10 = 4;
                }
                break;
            case -1171891896:
                if (str.equals("alignmentBaseline")) {
                    b10 = 5;
                }
                break;
            case -1139902161:
                if (str.equals("verticalAlign")) {
                    b10 = 6;
                }
                break;
            case -1081239615:
                if (str.equals("matrix")) {
                    b10 = 7;
                }
                break;
            case -1077554975:
                if (str.equals("method")) {
                    b10 = 8;
                }
                break;
            case -993894751:
                if (str.equals("propList")) {
                    b10 = 9;
                }
                break;
            case -933864895:
                if (str.equals("markerEnd")) {
                    b10 = 10;
                }
                break;
            case -933857362:
                if (str.equals("markerMid")) {
                    b10 = 11;
                }
                break;
            case -925180581:
                if (str.equals("rotate")) {
                    b10 = 12;
                }
                break;
            case -891980232:
                if (str.equals("stroke")) {
                    b10 = 13;
                }
                break;
            case -734428249:
                if (str.equals(ViewProps.FONT_WEIGHT)) {
                    b10 = 14;
                }
                break;
            case -729118945:
                if (str.equals("fillRule")) {
                    b10 = 15;
                }
                break;
            case -416535885:
                if (str.equals("strokeOpacity")) {
                    b10 = 16;
                }
                break;
            case -293492298:
                if (str.equals(ViewProps.POINTER_EVENTS)) {
                    b10 = 17;
                }
                break;
            case -53677816:
                if (str.equals("fillOpacity")) {
                    b10 = 18;
                }
                break;
            case -44578051:
                if (str.equals("strokeDashoffset")) {
                    b10 = 19;
                }
                break;
            case 120:
                if (str.equals("x")) {
                    b10 = 20;
                }
                break;
            case 121:
                if (str.equals("y")) {
                    b10 = 21;
                }
                break;
            case 3220:
                if (str.equals("dx")) {
                    b10 = 22;
                }
                break;
            case 3221:
                if (str.equals("dy")) {
                    b10 = BinaryMemcacheOpcodes.QUITQ;
                }
                break;
            case 3143043:
                if (str.equals("fill")) {
                    b10 = BinaryMemcacheOpcodes.FLUSHQ;
                }
                break;
            case 3148879:
                if (str.equals("font")) {
                    b10 = BinaryMemcacheOpcodes.APPENDQ;
                }
                break;
            case 3211051:
                if (str.equals(LinkFormat.LINK)) {
                    b10 = BinaryMemcacheOpcodes.PREPENDQ;
                }
                break;
            case 3344108:
                if (str.equals("mask")) {
                    b10 = 27;
                }
                break;
            case 3373707:
                if (str.equals("name")) {
                    b10 = BinaryMemcacheOpcodes.TOUCH;
                }
                break;
            case 3530071:
                if (str.equals("side")) {
                    b10 = BinaryMemcacheOpcodes.GAT;
                }
                break;
            case 78845486:
                if (str.equals("strokeMiterlimit")) {
                    b10 = BinaryMemcacheOpcodes.GATQ;
                }
                break;
            case 94842723:
                if (str.equals(ViewProps.COLOR)) {
                    b10 = 31;
                }
                break;
            case 104482996:
                if (str.equals("vectorEffect")) {
                    b10 = 32;
                }
                break;
            case 217109576:
                if (str.equals("markerStart")) {
                    b10 = 33;
                }
                break;
            case 275888445:
                if (str.equals("baselineShift")) {
                    b10 = 34;
                }
                break;
            case 365601008:
                if (str.equals(ViewProps.FONT_SIZE)) {
                    b10 = BinaryMemcacheOpcodes.GATK;
                }
                break;
            case 401643183:
                if (str.equals("strokeDasharray")) {
                    b10 = BinaryMemcacheOpcodes.GATKQ;
                }
                break;
            case 778043962:
                if (str.equals("inlineSize")) {
                    b10 = 37;
                }
                break;
            case 917656469:
                if (str.equals("clipPath")) {
                    b10 = 38;
                }
                break;
            case 917735020:
                if (str.equals("clipRule")) {
                    b10 = 39;
                }
                break;
            case 1027575302:
                if (str.equals("strokeLinecap")) {
                    b10 = 40;
                }
                break;
            case 1054434908:
                if (str.equals("midLine")) {
                    b10 = 41;
                }
                break;
            case 1637488243:
                if (str.equals("textLength")) {
                    b10 = 42;
                }
                break;
            case 1671764162:
                if (str.equals(ViewProps.DISPLAY)) {
                    b10 = 43;
                }
                break;
            case 1790285174:
                if (str.equals("strokeLinejoin")) {
                    b10 = HttpConstants.COMMA;
                }
                break;
            case 1847674614:
                if (str.equals("responsible")) {
                    b10 = 45;
                }
                break;
            case 1924065902:
                if (str.equals("strokeWidth")) {
                    b10 = 46;
                }
                break;
        }
        float fFloatValue = CropImageView.DEFAULT_ASPECT_RATIO;
        switch (b10) {
            case 0:
                ((RNSVGTextPathManagerInterface) this.mViewManager).setSpacing(t3, obj != null ? (String) obj : null);
                break;
            case 1:
                ((RNSVGTextPathManagerInterface) this.mViewManager).setStartOffset(t3, new DynamicFromObject(obj));
                break;
            case 2:
                ((RNSVGTextPathManagerInterface) this.mViewManager).setLengthAdjust(t3, obj != null ? (String) obj : null);
                break;
            case 3:
                ((RNSVGTextPathManagerInterface) this.mViewManager).setFilter(t3, obj != null ? (String) obj : null);
                break;
            case 4:
                this.mViewManager.setOpacity(t3, obj != null ? ((Double) obj).floatValue() : 1.0f);
                break;
            case 5:
                ((RNSVGTextPathManagerInterface) this.mViewManager).setAlignmentBaseline(t3, obj != null ? (String) obj : null);
                break;
            case 6:
                ((RNSVGTextPathManagerInterface) this.mViewManager).setVerticalAlign(t3, new DynamicFromObject(obj));
                break;
            case 7:
                ((RNSVGTextPathManagerInterface) this.mViewManager).setMatrix(t3, (ReadableArray) obj);
                break;
            case 8:
                ((RNSVGTextPathManagerInterface) this.mViewManager).setMethod(t3, obj != null ? (String) obj : null);
                break;
            case 9:
                ((RNSVGTextPathManagerInterface) this.mViewManager).setPropList(t3, (ReadableArray) obj);
                break;
            case 10:
                ((RNSVGTextPathManagerInterface) this.mViewManager).setMarkerEnd(t3, obj != null ? (String) obj : null);
                break;
            case 11:
                ((RNSVGTextPathManagerInterface) this.mViewManager).setMarkerMid(t3, obj != null ? (String) obj : null);
                break;
            case 12:
                ((RNSVGTextPathManagerInterface) this.mViewManager).setRotate(t3, new DynamicFromObject(obj));
                break;
            case 13:
                ((RNSVGTextPathManagerInterface) this.mViewManager).setStroke(t3, new DynamicFromObject(obj));
                break;
            case 14:
                ((RNSVGTextPathManagerInterface) this.mViewManager).setFontWeight(t3, new DynamicFromObject(obj));
                break;
            case 15:
                ((RNSVGTextPathManagerInterface) this.mViewManager).setFillRule(t3, obj != null ? ((Double) obj).intValue() : 1);
                break;
            case 16:
                ((RNSVGTextPathManagerInterface) this.mViewManager).setStrokeOpacity(t3, obj != null ? ((Double) obj).floatValue() : 1.0f);
                break;
            case 17:
                ((RNSVGTextPathManagerInterface) this.mViewManager).setPointerEvents(t3, obj != null ? (String) obj : null);
                break;
            case 18:
                ((RNSVGTextPathManagerInterface) this.mViewManager).setFillOpacity(t3, obj != null ? ((Double) obj).floatValue() : 1.0f);
                break;
            case 19:
                RNSVGTextPathManagerInterface rNSVGTextPathManagerInterface = (RNSVGTextPathManagerInterface) this.mViewManager;
                if (obj != null) {
                    fFloatValue = ((Double) obj).floatValue();
                }
                rNSVGTextPathManagerInterface.setStrokeDashoffset(t3, fFloatValue);
                break;
            case 20:
                ((RNSVGTextPathManagerInterface) this.mViewManager).setX(t3, new DynamicFromObject(obj));
                break;
            case 21:
                ((RNSVGTextPathManagerInterface) this.mViewManager).setY(t3, new DynamicFromObject(obj));
                break;
            case 22:
                ((RNSVGTextPathManagerInterface) this.mViewManager).setDx(t3, new DynamicFromObject(obj));
                break;
            case 23:
                ((RNSVGTextPathManagerInterface) this.mViewManager).setDy(t3, new DynamicFromObject(obj));
                break;
            case 24:
                ((RNSVGTextPathManagerInterface) this.mViewManager).setFill(t3, new DynamicFromObject(obj));
                break;
            case 25:
                ((RNSVGTextPathManagerInterface) this.mViewManager).setFont(t3, new DynamicFromObject(obj));
                break;
            case 26:
                ((RNSVGTextPathManagerInterface) this.mViewManager).setHref(t3, obj != null ? (String) obj : null);
                break;
            case 27:
                ((RNSVGTextPathManagerInterface) this.mViewManager).setMask(t3, obj != null ? (String) obj : null);
                break;
            case 28:
                ((RNSVGTextPathManagerInterface) this.mViewManager).setName(t3, obj != null ? (String) obj : null);
                break;
            case 29:
                ((RNSVGTextPathManagerInterface) this.mViewManager).setSide(t3, obj != null ? (String) obj : null);
                break;
            case 30:
                RNSVGTextPathManagerInterface rNSVGTextPathManagerInterface2 = (RNSVGTextPathManagerInterface) this.mViewManager;
                if (obj != null) {
                    fFloatValue = ((Double) obj).floatValue();
                }
                rNSVGTextPathManagerInterface2.setStrokeMiterlimit(t3, fFloatValue);
                break;
            case 31:
                ((RNSVGTextPathManagerInterface) this.mViewManager).setColor(t3, ColorPropConverter.getColor(obj, t3.getContext()));
                break;
            case 32:
                ((RNSVGTextPathManagerInterface) this.mViewManager).setVectorEffect(t3, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case 33:
                ((RNSVGTextPathManagerInterface) this.mViewManager).setMarkerStart(t3, obj != null ? (String) obj : null);
                break;
            case 34:
                ((RNSVGTextPathManagerInterface) this.mViewManager).setBaselineShift(t3, new DynamicFromObject(obj));
                break;
            case 35:
                ((RNSVGTextPathManagerInterface) this.mViewManager).setFontSize(t3, new DynamicFromObject(obj));
                break;
            case 36:
                ((RNSVGTextPathManagerInterface) this.mViewManager).setStrokeDasharray(t3, new DynamicFromObject(obj));
                break;
            case 37:
                ((RNSVGTextPathManagerInterface) this.mViewManager).setInlineSize(t3, new DynamicFromObject(obj));
                break;
            case 38:
                ((RNSVGTextPathManagerInterface) this.mViewManager).setClipPath(t3, obj != null ? (String) obj : null);
                break;
            case 39:
                ((RNSVGTextPathManagerInterface) this.mViewManager).setClipRule(t3, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case 40:
                ((RNSVGTextPathManagerInterface) this.mViewManager).setStrokeLinecap(t3, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case 41:
                ((RNSVGTextPathManagerInterface) this.mViewManager).setMidLine(t3, obj != null ? (String) obj : null);
                break;
            case 42:
                ((RNSVGTextPathManagerInterface) this.mViewManager).setTextLength(t3, new DynamicFromObject(obj));
                break;
            case 43:
                ((RNSVGTextPathManagerInterface) this.mViewManager).setDisplay(t3, obj != null ? (String) obj : null);
                break;
            case 44:
                ((RNSVGTextPathManagerInterface) this.mViewManager).setStrokeLinejoin(t3, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case 45:
                ((RNSVGTextPathManagerInterface) this.mViewManager).setResponsible(t3, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case 46:
                ((RNSVGTextPathManagerInterface) this.mViewManager).setStrokeWidth(t3, new DynamicFromObject(obj));
                break;
            default:
                super.kotlinCompat$setProperty(t3, str, obj);
                break;
        }
    }
}

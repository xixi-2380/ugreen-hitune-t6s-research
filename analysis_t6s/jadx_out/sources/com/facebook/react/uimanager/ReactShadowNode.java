package com.facebook.react.uimanager;

import C3.b;
import C3.f;
import com.facebook.react.uimanager.ReactShadowNode;
import com.facebook.yoga.YogaAlign;
import com.facebook.yoga.YogaDirection;
import com.facebook.yoga.YogaDisplay;
import com.facebook.yoga.YogaFlexDirection;
import com.facebook.yoga.YogaJustify;
import com.facebook.yoga.YogaOverflow;
import com.facebook.yoga.YogaPositionType;
import com.facebook.yoga.YogaValue;
import com.facebook.yoga.YogaWrap;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
@Deprecated(since = "This class is part of Legacy Architecture and will be removed in a future release")
public interface ReactShadowNode<T extends ReactShadowNode> {
    void addChildAt(T t3, int i3);

    void addNativeChildAt(T t3, int i3);

    void calculateLayout();

    void calculateLayout(float f10, float f11);

    Iterable<? extends ReactShadowNode> calculateLayoutOnChildren();

    void dirty();

    void dispatchUpdates(float f10, float f11, UIViewOperationQueue uIViewOperationQueue, NativeViewHierarchyOptimizer nativeViewHierarchyOptimizer);

    boolean dispatchUpdatesWillChangeLayout(float f10, float f11);

    void dispose();

    T getChildAt(int i3);

    int getChildCount();

    float getFlex();

    Integer getHeightMeasureSpec();

    String getHierarchyInfo();

    YogaDirection getLayoutDirection();

    float getLayoutHeight();

    T getLayoutParent();

    float getLayoutWidth();

    float getLayoutX();

    float getLayoutY();

    int getNativeChildCount();

    NativeKind getNativeKind();

    int getNativeOffsetForChild(T t3);

    T getNativeParent();

    float getPadding(int i3);

    T getParent();

    int getReactTag();

    int getRootTag();

    int getScreenHeight();

    int getScreenWidth();

    int getScreenX();

    int getScreenY();

    YogaValue getStyleHeight();

    YogaValue getStylePadding(int i3);

    YogaValue getStyleWidth();

    ThemedReactContext getThemedContext();

    int getTotalNativeChildren();

    String getViewClass();

    Integer getWidthMeasureSpec();

    boolean hasNewLayout();

    boolean hasUnseenUpdates();

    boolean hasUpdates();

    boolean hoistNativeChildren();

    int indexOf(T t3);

    int indexOfNativeChild(T t3);

    boolean isDescendantOf(T t3);

    boolean isDirty();

    boolean isLayoutOnly();

    boolean isMeasureDefined();

    boolean isVirtual();

    boolean isVirtualAnchor();

    boolean isYogaLeafNode();

    void markLayoutSeen();

    void markUpdateSeen();

    void markUpdated();

    void onAfterUpdateTransaction();

    void onBeforeLayout(NativeViewHierarchyOptimizer nativeViewHierarchyOptimizer);

    void onCollectExtraUpdates(UIViewOperationQueue uIViewOperationQueue);

    void removeAllNativeChildren();

    void removeAndDisposeAllChildren();

    T removeChildAt(int i3);

    T removeNativeChildAt(int i3);

    void setAlignContent(YogaAlign yogaAlign);

    void setAlignItems(YogaAlign yogaAlign);

    void setAlignSelf(YogaAlign yogaAlign);

    void setBaselineFunction(b bVar);

    void setBorder(int i3, float f10);

    void setColumnGap(float f10);

    void setColumnGapPercent(float f10);

    void setDefaultPadding(int i3, float f10);

    void setDisplay(YogaDisplay yogaDisplay);

    void setFlex(float f10);

    void setFlexBasis(float f10);

    void setFlexBasisAuto();

    void setFlexBasisPercent(float f10);

    void setFlexDirection(YogaFlexDirection yogaFlexDirection);

    void setFlexGrow(float f10);

    void setFlexShrink(float f10);

    void setFlexWrap(YogaWrap yogaWrap);

    void setGap(float f10);

    void setGapPercent(float f10);

    void setIsLayoutOnly(boolean z10);

    void setJustifyContent(YogaJustify yogaJustify);

    void setLayoutDirection(YogaDirection yogaDirection);

    void setLayoutParent(T t3);

    void setLocalData(Object obj);

    void setMargin(int i3, float f10);

    void setMarginAuto(int i3);

    void setMarginPercent(int i3, float f10);

    void setMeasureFunction(f fVar);

    void setMeasureSpecs(int i3, int i10);

    void setOverflow(YogaOverflow yogaOverflow);

    void setPadding(int i3, float f10);

    void setPaddingPercent(int i3, float f10);

    void setPosition(int i3, float f10);

    void setPositionPercent(int i3, float f10);

    void setPositionType(YogaPositionType yogaPositionType);

    void setReactTag(int i3);

    void setRootTag(int i3);

    void setRowGap(float f10);

    void setRowGapPercent(float f10);

    void setShouldNotifyOnLayout(boolean z10);

    void setStyleAspectRatio(float f10);

    void setStyleHeight(float f10);

    void setStyleHeightAuto();

    void setStyleHeightPercent(float f10);

    void setStyleMaxHeight(float f10);

    void setStyleMaxHeightPercent(float f10);

    void setStyleMaxWidth(float f10);

    void setStyleMaxWidthPercent(float f10);

    void setStyleMinHeight(float f10);

    void setStyleMinHeightPercent(float f10);

    void setStyleMinWidth(float f10);

    void setStyleMinWidthPercent(float f10);

    void setStyleWidth(float f10);

    void setStyleWidthAuto();

    void setStyleWidthPercent(float f10);

    void setThemedContext(ThemedReactContext themedReactContext);

    void setViewClassName(String str);

    boolean shouldNotifyOnLayout();

    void updateProperties(ReactStylesDiffMap reactStylesDiffMap);
}

package com.facebook.react.internal.featureflags;

import com.facebook.soloader.SoLoader;
import com.quick.qt.analytics.pro.j;
import kotlin.Metadata;
import p133k3.a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
@a
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b3\n\u0002\u0010\u0006\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004H\u0087 ¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0004H\u0087 ¢\u0006\u0004\b\u0007\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0004H\u0087 ¢\u0006\u0004\b\b\u0010\u0006J\u0010\u0010\t\u001a\u00020\u0004H\u0087 ¢\u0006\u0004\b\t\u0010\u0006J\u0010\u0010\n\u001a\u00020\u0004H\u0087 ¢\u0006\u0004\b\n\u0010\u0006J\u0010\u0010\u000b\u001a\u00020\u0004H\u0087 ¢\u0006\u0004\b\u000b\u0010\u0006J\u0010\u0010\f\u001a\u00020\u0004H\u0087 ¢\u0006\u0004\b\f\u0010\u0006J\u0010\u0010\r\u001a\u00020\u0004H\u0087 ¢\u0006\u0004\b\r\u0010\u0006J\u0010\u0010\u000e\u001a\u00020\u0004H\u0087 ¢\u0006\u0004\b\u000e\u0010\u0006J\u0010\u0010\u000f\u001a\u00020\u0004H\u0087 ¢\u0006\u0004\b\u000f\u0010\u0006J\u0010\u0010\u0010\u001a\u00020\u0004H\u0087 ¢\u0006\u0004\b\u0010\u0010\u0006J\u0010\u0010\u0011\u001a\u00020\u0004H\u0087 ¢\u0006\u0004\b\u0011\u0010\u0006J\u0010\u0010\u0012\u001a\u00020\u0004H\u0087 ¢\u0006\u0004\b\u0012\u0010\u0006J\u0010\u0010\u0013\u001a\u00020\u0004H\u0087 ¢\u0006\u0004\b\u0013\u0010\u0006J\u0010\u0010\u0014\u001a\u00020\u0004H\u0087 ¢\u0006\u0004\b\u0014\u0010\u0006J\u0010\u0010\u0015\u001a\u00020\u0004H\u0087 ¢\u0006\u0004\b\u0015\u0010\u0006J\u0010\u0010\u0016\u001a\u00020\u0004H\u0087 ¢\u0006\u0004\b\u0016\u0010\u0006J\u0010\u0010\u0017\u001a\u00020\u0004H\u0087 ¢\u0006\u0004\b\u0017\u0010\u0006J\u0010\u0010\u0018\u001a\u00020\u0004H\u0087 ¢\u0006\u0004\b\u0018\u0010\u0006J\u0010\u0010\u0019\u001a\u00020\u0004H\u0087 ¢\u0006\u0004\b\u0019\u0010\u0006J\u0010\u0010\u001a\u001a\u00020\u0004H\u0087 ¢\u0006\u0004\b\u001a\u0010\u0006J\u0010\u0010\u001b\u001a\u00020\u0004H\u0087 ¢\u0006\u0004\b\u001b\u0010\u0006J\u0010\u0010\u001c\u001a\u00020\u0004H\u0087 ¢\u0006\u0004\b\u001c\u0010\u0006J\u0010\u0010\u001d\u001a\u00020\u0004H\u0087 ¢\u0006\u0004\b\u001d\u0010\u0006J\u0010\u0010\u001e\u001a\u00020\u0004H\u0087 ¢\u0006\u0004\b\u001e\u0010\u0006J\u0010\u0010\u001f\u001a\u00020\u0004H\u0087 ¢\u0006\u0004\b\u001f\u0010\u0006J\u0010\u0010 \u001a\u00020\u0004H\u0087 ¢\u0006\u0004\b \u0010\u0006J\u0010\u0010!\u001a\u00020\u0004H\u0087 ¢\u0006\u0004\b!\u0010\u0006J\u0010\u0010\"\u001a\u00020\u0004H\u0087 ¢\u0006\u0004\b\"\u0010\u0006J\u0010\u0010#\u001a\u00020\u0004H\u0087 ¢\u0006\u0004\b#\u0010\u0006J\u0010\u0010$\u001a\u00020\u0004H\u0087 ¢\u0006\u0004\b$\u0010\u0006J\u0010\u0010%\u001a\u00020\u0004H\u0087 ¢\u0006\u0004\b%\u0010\u0006J\u0010\u0010&\u001a\u00020\u0004H\u0087 ¢\u0006\u0004\b&\u0010\u0006J\u0010\u0010'\u001a\u00020\u0004H\u0087 ¢\u0006\u0004\b'\u0010\u0006J\u0010\u0010(\u001a\u00020\u0004H\u0087 ¢\u0006\u0004\b(\u0010\u0006J\u0010\u0010)\u001a\u00020\u0004H\u0087 ¢\u0006\u0004\b)\u0010\u0006J\u0010\u0010*\u001a\u00020\u0004H\u0087 ¢\u0006\u0004\b*\u0010\u0006J\u0010\u0010+\u001a\u00020\u0004H\u0087 ¢\u0006\u0004\b+\u0010\u0006J\u0010\u0010,\u001a\u00020\u0004H\u0087 ¢\u0006\u0004\b,\u0010\u0006J\u0010\u0010-\u001a\u00020\u0004H\u0087 ¢\u0006\u0004\b-\u0010\u0006J\u0010\u0010.\u001a\u00020\u0004H\u0087 ¢\u0006\u0004\b.\u0010\u0006J\u0010\u0010/\u001a\u00020\u0004H\u0087 ¢\u0006\u0004\b/\u0010\u0006J\u0010\u00100\u001a\u00020\u0004H\u0087 ¢\u0006\u0004\b0\u0010\u0006J\u0010\u00101\u001a\u00020\u0004H\u0087 ¢\u0006\u0004\b1\u0010\u0006J\u0010\u00102\u001a\u00020\u0004H\u0087 ¢\u0006\u0004\b2\u0010\u0006J\u0010\u00103\u001a\u00020\u0004H\u0087 ¢\u0006\u0004\b3\u0010\u0006J\u0010\u00104\u001a\u00020\u0004H\u0087 ¢\u0006\u0004\b4\u0010\u0006J\u0010\u00105\u001a\u00020\u0004H\u0087 ¢\u0006\u0004\b5\u0010\u0006J\u0010\u00106\u001a\u00020\u0004H\u0087 ¢\u0006\u0004\b6\u0010\u0006J\u0010\u00107\u001a\u00020\u0004H\u0087 ¢\u0006\u0004\b7\u0010\u0006J\u0010\u00109\u001a\u000208H\u0087 ¢\u0006\u0004\b9\u0010:J\u0010\u0010;\u001a\u00020\u0004H\u0087 ¢\u0006\u0004\b;\u0010\u0006J\u0010\u0010<\u001a\u00020\u0004H\u0087 ¢\u0006\u0004\b<\u0010\u0006J\u0010\u0010=\u001a\u00020\u0004H\u0087 ¢\u0006\u0004\b=\u0010\u0006J\u0010\u0010>\u001a\u00020\u0004H\u0087 ¢\u0006\u0004\b>\u0010\u0006J\u0010\u0010?\u001a\u00020\u0004H\u0087 ¢\u0006\u0004\b?\u0010\u0006J\u0010\u0010@\u001a\u00020\u0004H\u0087 ¢\u0006\u0004\b@\u0010\u0006J\u0010\u0010A\u001a\u00020\u0004H\u0087 ¢\u0006\u0004\bA\u0010\u0006J\u0010\u0010B\u001a\u00020\u0004H\u0087 ¢\u0006\u0004\bB\u0010\u0006J\u0010\u0010C\u001a\u00020\u0004H\u0087 ¢\u0006\u0004\bC\u0010\u0006J\u0010\u0010D\u001a\u00020\u0004H\u0087 ¢\u0006\u0004\bD\u0010\u0006J\u0010\u0010E\u001a\u00020\u0004H\u0087 ¢\u0006\u0004\bE\u0010\u0006J\u0010\u0010F\u001a\u00020\u0004H\u0087 ¢\u0006\u0004\bF\u0010\u0006J\u0010\u0010G\u001a\u00020\u0004H\u0087 ¢\u0006\u0004\bG\u0010\u0006J\u0010\u0010H\u001a\u00020\u0004H\u0087 ¢\u0006\u0004\bH\u0010\u0006J\u0010\u0010I\u001a\u00020\u0004H\u0087 ¢\u0006\u0004\bI\u0010\u0006J\u0010\u0010J\u001a\u00020\u0004H\u0087 ¢\u0006\u0004\bJ\u0010\u0006J\u0010\u0010K\u001a\u00020\u0004H\u0087 ¢\u0006\u0004\bK\u0010\u0006J\u0010\u0010L\u001a\u000208H\u0087 ¢\u0006\u0004\bL\u0010:J\u0010\u0010M\u001a\u000208H\u0087 ¢\u0006\u0004\bM\u0010:J\u0018\u0010P\u001a\u00020O2\u0006\u0010N\u001a\u00020\u0001H\u0087 ¢\u0006\u0004\bP\u0010QJ\u0010\u0010R\u001a\u00020OH\u0087 ¢\u0006\u0004\bR\u0010\u0003J\u001a\u0010T\u001a\u0004\u0018\u00010S2\u0006\u0010N\u001a\u00020\u0001H\u0087 ¢\u0006\u0004\bT\u0010U¨\u0006V"}, d2 = {"Lcom/facebook/react/internal/featureflags/ReactNativeFeatureFlagsCxxInterop;", "", "<init>", "()V", "", "commonTestFlag", "()Z", "cdpInteractionMetricsEnabled", "cxxNativeAnimatedEnabled", "cxxNativeAnimatedRemoveJsSync", "disableFabricCommitInCXXAnimated", "disableMountItemReorderingAndroid", "disableOldAndroidAttachmentMetricsWorkarounds", "disableTextLayoutManagerCacheAndroid", "enableAccessibilityOrder", "enableAccumulatedUpdatesInRawPropsAndroid", "enableAndroidTextMeasurementOptimizations", "enableBridgelessArchitecture", "enableCppPropsIteratorSetter", "enableCustomFocusSearchOnClippedElementsAndroid", "enableDestroyShadowTreeRevisionAsync", "enableDoubleMeasurementFixAndroid", "enableEagerMainQueueModulesOnIOS", "enableEagerRootViewAttachment", "enableFabricLogs", "enableFabricRenderer", "enableFontScaleChangesUpdatingLayout", "enableIOSTextBaselineOffsetPerLine", "enableIOSViewClipToPaddingBox", "enableImagePrefetchingAndroid", "enableImmediateUpdateModeForContentOffsetChanges", "enableInteropViewManagerClassLookUpOptimizationIOS", "enableLayoutAnimationsOnAndroid", "enableLayoutAnimationsOnIOS", "enableMainQueueCoordinatorOnIOS", "enableModuleArgumentNSNullConversionIOS", "enableNativeCSSParsing", "enableNetworkEventReporting", "enableNewBackgroundAndBorderDrawables", "enablePreparedTextLayout", "enablePropsUpdateReconciliationAndroid", "enableResourceTimingAPI", "enableViewCulling", "enableViewRecycling", "enableViewRecyclingForScrollView", "enableViewRecyclingForText", "enableViewRecyclingForView", "enableVirtualViewDebugFeatures", "enableVirtualViewRenderState", "enableVirtualViewWindowFocusDetection", "enableWebPerformanceAPIsByDefault", "fixMappingOfEventPrioritiesBetweenFabricAndReact", "fuseboxEnabledRelease", "fuseboxNetworkInspectionEnabled", "hideOffscreenVirtualViewsOnIOS", "perfMonitorV2Enabled", "", "preparedTextCacheSize", "()D", "preventShadowTreeCommitExhaustion", "releaseImageDataWhenConsumed", "shouldPressibilityUseW3CPointerEventsForHover", "skipActivityIdentityAssertionOnHostPause", "sweepActiveTouchOnChildNativeGesturesAndroid", "traceTurboModulePromiseRejectionsOnAndroid", "updateRuntimeShadowNodeReferencesOnCommit", "useAlwaysAvailableJSErrorHandling", "useFabricInterop", "useNativeEqualsInNativeReadableArrayAndroid", "useNativeTransformHelperAndroid", "useNativeViewConfigsInBridgelessMode", "useOptimizedEventBatchingOnAndroid", "useRawPropsJsiValue", "useShadowNodeStateOnClone", "useTurboModuleInterop", "useTurboModules", "virtualViewHysteresisRatio", "virtualViewPrerenderRatio", j.ag, "Lkotlin/m;", "override", "(Ljava/lang/Object;)V", "dangerouslyReset", "", "dangerouslyForceOverride", "(Ljava/lang/Object;)Ljava/lang/String;", "ReactAndroid_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ReactNativeFeatureFlagsCxxInterop {
    public static final ReactNativeFeatureFlagsCxxInterop INSTANCE = new ReactNativeFeatureFlagsCxxInterop();

    static {
        SoLoader.m("react_featureflagsjni");
    }

    private ReactNativeFeatureFlagsCxxInterop() {
    }

    @a
    public static final native boolean cdpInteractionMetricsEnabled();

    @a
    public static final native boolean commonTestFlag();

    @a
    public static final native boolean cxxNativeAnimatedEnabled();

    @a
    public static final native boolean cxxNativeAnimatedRemoveJsSync();

    @a
    public static final native String dangerouslyForceOverride(Object provider);

    @a
    public static final native void dangerouslyReset();

    @a
    public static final native boolean disableFabricCommitInCXXAnimated();

    @a
    public static final native boolean disableMountItemReorderingAndroid();

    @a
    public static final native boolean disableOldAndroidAttachmentMetricsWorkarounds();

    @a
    public static final native boolean disableTextLayoutManagerCacheAndroid();

    @a
    public static final native boolean enableAccessibilityOrder();

    @a
    public static final native boolean enableAccumulatedUpdatesInRawPropsAndroid();

    @a
    public static final native boolean enableAndroidTextMeasurementOptimizations();

    @a
    public static final native boolean enableBridgelessArchitecture();

    @a
    public static final native boolean enableCppPropsIteratorSetter();

    @a
    public static final native boolean enableCustomFocusSearchOnClippedElementsAndroid();

    @a
    public static final native boolean enableDestroyShadowTreeRevisionAsync();

    @a
    public static final native boolean enableDoubleMeasurementFixAndroid();

    @a
    public static final native boolean enableEagerMainQueueModulesOnIOS();

    @a
    public static final native boolean enableEagerRootViewAttachment();

    @a
    public static final native boolean enableFabricLogs();

    @a
    public static final native boolean enableFabricRenderer();

    @a
    public static final native boolean enableFontScaleChangesUpdatingLayout();

    @a
    public static final native boolean enableIOSTextBaselineOffsetPerLine();

    @a
    public static final native boolean enableIOSViewClipToPaddingBox();

    @a
    public static final native boolean enableImagePrefetchingAndroid();

    @a
    public static final native boolean enableImmediateUpdateModeForContentOffsetChanges();

    @a
    public static final native boolean enableInteropViewManagerClassLookUpOptimizationIOS();

    @a
    public static final native boolean enableLayoutAnimationsOnAndroid();

    @a
    public static final native boolean enableLayoutAnimationsOnIOS();

    @a
    public static final native boolean enableMainQueueCoordinatorOnIOS();

    @a
    public static final native boolean enableModuleArgumentNSNullConversionIOS();

    @a
    public static final native boolean enableNativeCSSParsing();

    @a
    public static final native boolean enableNetworkEventReporting();

    @a
    public static final native boolean enableNewBackgroundAndBorderDrawables();

    @a
    public static final native boolean enablePreparedTextLayout();

    @a
    public static final native boolean enablePropsUpdateReconciliationAndroid();

    @a
    public static final native boolean enableResourceTimingAPI();

    @a
    public static final native boolean enableViewCulling();

    @a
    public static final native boolean enableViewRecycling();

    @a
    public static final native boolean enableViewRecyclingForScrollView();

    @a
    public static final native boolean enableViewRecyclingForText();

    @a
    public static final native boolean enableViewRecyclingForView();

    @a
    public static final native boolean enableVirtualViewDebugFeatures();

    @a
    public static final native boolean enableVirtualViewRenderState();

    @a
    public static final native boolean enableVirtualViewWindowFocusDetection();

    @a
    public static final native boolean enableWebPerformanceAPIsByDefault();

    @a
    public static final native boolean fixMappingOfEventPrioritiesBetweenFabricAndReact();

    @a
    public static final native boolean fuseboxEnabledRelease();

    @a
    public static final native boolean fuseboxNetworkInspectionEnabled();

    @a
    public static final native boolean hideOffscreenVirtualViewsOnIOS();

    @a
    public static final native void override(Object provider);

    @a
    public static final native boolean perfMonitorV2Enabled();

    @a
    public static final native double preparedTextCacheSize();

    @a
    public static final native boolean preventShadowTreeCommitExhaustion();

    @a
    public static final native boolean releaseImageDataWhenConsumed();

    @a
    public static final native boolean shouldPressibilityUseW3CPointerEventsForHover();

    @a
    public static final native boolean skipActivityIdentityAssertionOnHostPause();

    @a
    public static final native boolean sweepActiveTouchOnChildNativeGesturesAndroid();

    @a
    public static final native boolean traceTurboModulePromiseRejectionsOnAndroid();

    @a
    public static final native boolean updateRuntimeShadowNodeReferencesOnCommit();

    @a
    public static final native boolean useAlwaysAvailableJSErrorHandling();

    @a
    public static final native boolean useFabricInterop();

    @a
    public static final native boolean useNativeEqualsInNativeReadableArrayAndroid();

    @a
    public static final native boolean useNativeTransformHelperAndroid();

    @a
    public static final native boolean useNativeViewConfigsInBridgelessMode();

    @a
    public static final native boolean useOptimizedEventBatchingOnAndroid();

    @a
    public static final native boolean useRawPropsJsiValue();

    @a
    public static final native boolean useShadowNodeStateOnClone();

    @a
    public static final native boolean useTurboModuleInterop();

    @a
    public static final native boolean useTurboModules();

    @a
    public static final native double virtualViewHysteresisRatio();

    @a
    public static final native double virtualViewPrerenderRatio();
}

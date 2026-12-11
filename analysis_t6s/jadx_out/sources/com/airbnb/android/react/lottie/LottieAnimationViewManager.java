package com.airbnb.android.react.lottie;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.widget.ImageView;
import androidx.core.view.AbstractC0872f0;
import com.airbnb.android.react.lottie.LottieAnimationViewManager;
import com.airbnb.lottie.LottieAnimationView;
import com.airbnb.lottie.RenderMode;
import com.airbnb.lottie.w;
import com.airbnb.lottie.y;
import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.common.MapBuilder;
import com.facebook.react.module.annotations.ReactModule;
import com.facebook.react.uimanager.SimpleViewManager;
import com.facebook.react.uimanager.ThemedReactContext;
import com.facebook.react.uimanager.UIManagerHelper;
import com.facebook.react.uimanager.ViewManagerDelegate;
import com.facebook.react.uimanager.ViewProps;
import com.facebook.react.uimanager.annotations.ReactProp;
import com.facebook.react.uimanager.events.EventDispatcher;
import com.facebook.react.viewmanagers.LottieAnimationViewManagerDelegate;
import com.facebook.react.viewmanagers.LottieAnimationViewManagerInterface;
import com.facebook.react.views.progressbar.ReactProgressBarViewManager;
import com.github.douglasjunior.reactNativePdfRenderer.c;
import com.quick.qt.analytics.pro.j;
import com.swmansion.rnscreens.events.e;
import com.yalantis.ucrop.view.CropImageView;
import java.util.Map;
import java.util.WeakHashMap;
import kotlin.Metadata;
import kotlin.text.q;
import w1.b;
import w1.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@ReactModule(name = "LottieAnimationView")
@Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0012\u0004\u0012\u00020\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\u0006H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u001b\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u001d\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\rJ\u0017\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u0018\u0010\u0019J)\u0010\u001e\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u00022\u0006\u0010\u001b\u001a\u00020\n2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ'\u0010#\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u00022\u0006\u0010!\u001a\u00020 2\u0006\u0010\"\u001a\u00020 H\u0016¢\u0006\u0004\b#\u0010$J\u0017\u0010%\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u0002H\u0016¢\u0006\u0004\b%\u0010\u0019J\u0017\u0010&\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u0002H\u0016¢\u0006\u0004\b&\u0010\u0019J\u0017\u0010'\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u0002H\u0016¢\u0006\u0004\b'\u0010\u0019J!\u0010)\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u00022\b\u0010(\u001a\u0004\u0018\u00010\nH\u0017¢\u0006\u0004\b)\u0010*J!\u0010,\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u00022\b\u0010+\u001a\u0004\u0018\u00010\nH\u0017¢\u0006\u0004\b,\u0010*J!\u0010.\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u00022\b\u0010-\u001a\u0004\u0018\u00010\nH\u0017¢\u0006\u0004\b.\u0010*J!\u0010/\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u00022\b\u0010-\u001a\u0004\u0018\u00010\nH\u0017¢\u0006\u0004\b/\u0010*J\u001f\u00102\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u00022\u0006\u00101\u001a\u000200H\u0017¢\u0006\u0004\b2\u00103J!\u00105\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u00022\b\u00104\u001a\u0004\u0018\u00010\nH\u0017¢\u0006\u0004\b5\u0010*J!\u00107\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u00022\b\u00106\u001a\u0004\u0018\u00010\nH\u0017¢\u0006\u0004\b7\u0010*J\u001f\u0010:\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u00022\u0006\u00109\u001a\u000208H\u0017¢\u0006\u0004\b:\u0010;J\u001f\u0010>\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u00022\u0006\u0010=\u001a\u00020<H\u0017¢\u0006\u0004\b>\u0010?J\u001f\u0010A\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u00022\u0006\u0010@\u001a\u000200H\u0017¢\u0006\u0004\bA\u00103J\u001f\u0010C\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u00022\u0006\u0010B\u001a\u000200H\u0017¢\u0006\u0004\bC\u00103J!\u0010E\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u00022\b\u0010D\u001a\u0004\u0018\u00010\nH\u0017¢\u0006\u0004\bE\u0010*J\u001f\u0010G\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u00022\u0006\u0010F\u001a\u000200H\u0017¢\u0006\u0004\bG\u00103J\u001f\u0010I\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u00022\u0006\u0010H\u001a\u000200H\u0017¢\u0006\u0004\bI\u00103J\u001f\u0010K\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u00022\u0006\u0010J\u001a\u000200H\u0017¢\u0006\u0004\bK\u00103J!\u0010M\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u00022\b\u0010L\u001a\u0004\u0018\u00010\u001cH\u0017¢\u0006\u0004\bM\u0010NJ!\u0010P\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u00022\b\u0010O\u001a\u0004\u0018\u00010\u001cH\u0017¢\u0006\u0004\bP\u0010NJ#\u0010R\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u00022\b\u0010Q\u001a\u0004\u0018\u00010\u001cH\u0016¢\u0006\u0004\bR\u0010NJ!\u0010T\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u00022\b\u0010Q\u001a\u0004\u0018\u00010SH\u0016¢\u0006\u0004\bT\u0010UJ\u0017\u0010W\u001a\u00020V2\u0006\u0010\u0016\u001a\u00020\u0002H\u0002¢\u0006\u0004\bW\u0010XR \u0010Z\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020V0Y8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bZ\u0010[R\u001a\u0010\\\u001a\b\u0012\u0004\u0012\u00020\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\\\u0010]¨\u0006^"}, d2 = {"Lcom/airbnb/android/react/lottie/LottieAnimationViewManager;", "Lcom/facebook/react/uimanager/SimpleViewManager;", "Lcom/airbnb/lottie/LottieAnimationView;", "Lcom/facebook/react/viewmanagers/LottieAnimationViewManagerInterface;", "<init>", "()V", "Lcom/facebook/react/uimanager/ViewManagerDelegate;", "getDelegate", "()Lcom/facebook/react/uimanager/ViewManagerDelegate;", "", "", "", "getExportedViewConstants", "()Ljava/util/Map;", "getName", "()Ljava/lang/String;", "Lcom/facebook/react/uimanager/ThemedReactContext;", j.al, "createViewInstance", "(Lcom/facebook/react/uimanager/ThemedReactContext;)Lcom/airbnb/lottie/LottieAnimationView;", "", "getExportedCustomDirectEventTypeConstants", "view", "Lkotlin/m;", "onAfterUpdateTransaction", "(Lcom/airbnb/lottie/LottieAnimationView;)V", "root", "commandId", "Lcom/facebook/react/bridge/ReadableArray;", "args", "receiveCommand", "(Lcom/airbnb/lottie/LottieAnimationView;Ljava/lang/String;Lcom/facebook/react/bridge/ReadableArray;)V", "", "startFrame", "endFrame", "play", "(Lcom/airbnb/lottie/LottieAnimationView;II)V", "reset", "pause", "resume", "name", "setSourceName", "(Lcom/airbnb/lottie/LottieAnimationView;Ljava/lang/String;)V", "json", "setSourceJson", "urlString", "setSourceURL", "setSourceDotLottieURI", "", "cacheComposition", "setCacheComposition", "(Lcom/airbnb/lottie/LottieAnimationView;Z)V", ViewProps.RESIZE_MODE, "setResizeMode", "renderMode", "setRenderMode", "", ReactProgressBarViewManager.PROP_PROGRESS, "setProgress", "(Lcom/airbnb/lottie/LottieAnimationView;F)V", "", "speed", "setSpeed", "(Lcom/airbnb/lottie/LottieAnimationView;D)V", "loop", "setLoop", "autoPlay", "setAutoPlay", "imageAssetsFolder", "setImageAssetsFolder", "enableMergePaths", "setEnableMergePathsAndroidForKitKatAndAbove", "enableSafeMode", "setEnableSafeModeAndroid", "hardwareAccelerationAndroid", "setHardwareAccelerationAndroid", "colorFilters", "setColorFilters", "(Lcom/airbnb/lottie/LottieAnimationView;Lcom/facebook/react/bridge/ReadableArray;)V", "textFilters", "setTextFiltersAndroid", TmpConstant.PROPERTY_VALUE, "setTextFiltersIOS", "Lcom/facebook/react/bridge/ReadableMap;", "setDummy", "(Lcom/airbnb/lottie/LottieAnimationView;Lcom/facebook/react/bridge/ReadableMap;)V", "Lw1/h;", "getOrCreatePropertyManager", "(Lcom/airbnb/lottie/LottieAnimationView;)Lw1/h;", "Ljava/util/WeakHashMap;", "propManagersMap", "Ljava/util/WeakHashMap;", "delegate", "Lcom/facebook/react/uimanager/ViewManagerDelegate;", "lottie-react-native_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class LottieAnimationViewManager extends SimpleViewManager<LottieAnimationView> implements LottieAnimationViewManagerInterface<LottieAnimationView> {
    private final WeakHashMap<LottieAnimationView, h> propManagersMap = new WeakHashMap<>();
    private final ViewManagerDelegate<LottieAnimationView> delegate = new LottieAnimationViewManagerDelegate(this);

    /* JADX INFO: Access modifiers changed from: private */
    public static final void createViewInstance$lambda$0(LottieAnimationView view, Throwable th) {
        kotlin.jvm.internal.h.d(th);
        kotlin.jvm.internal.h.g(view, "view");
        Context context = view.getContext();
        kotlin.jvm.internal.h.e(context, "null cannot be cast to non-null type com.facebook.react.uimanager.ThemedReactContext");
        ThemedReactContext themedReactContext = (ThemedReactContext) context;
        EventDispatcher eventDispatcherForReactTag = UIManagerHelper.getEventDispatcherForReactTag(themedReactContext, view.getId());
        if (eventDispatcherForReactTag != null) {
            eventDispatcherForReactTag.dispatchEvent(new e(themedReactContext.getSurfaceId(), view.getId(), th, 2));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void createViewInstance$lambda$1(LottieAnimationView view, com.airbnb.lottie.j jVar) {
        kotlin.jvm.internal.h.g(view, "view");
        Context context = view.getContext();
        kotlin.jvm.internal.h.e(context, "null cannot be cast to non-null type com.facebook.react.uimanager.ThemedReactContext");
        ThemedReactContext themedReactContext = (ThemedReactContext) context;
        EventDispatcher eventDispatcherForReactTag = UIManagerHelper.getEventDispatcherForReactTag(themedReactContext, view.getId());
        if (eventDispatcherForReactTag != null) {
            eventDispatcherForReactTag.dispatchEvent(new c(themedReactContext.getSurfaceId(), view.getId(), 14));
        }
    }

    private final h getOrCreatePropertyManager(LottieAnimationView view) {
        h hVar = this.propManagersMap.get(view);
        if (hVar != null) {
            return hVar;
        }
        h hVar2 = new h(view);
        this.propManagersMap.put(view, hVar2);
        return hVar2;
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public LottieAnimationView createViewInstance(ThemedReactContext context) {
        kotlin.jvm.internal.h.g(context, "context");
        final LottieAnimationView lottieAnimationView = new LottieAnimationView(context);
        lottieAnimationView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        lottieAnimationView.setFailureListener(new y() { // from class: w1.a
            @Override // com.airbnb.lottie.y
            public final void onResult(Object obj) {
                LottieAnimationViewManager.createViewInstance$lambda$0(lottieAnimationView, (Throwable) obj);
            }
        });
        b bVar = new b(lottieAnimationView);
        com.airbnb.lottie.j composition = lottieAnimationView.getComposition();
        if (composition != null) {
            createViewInstance$lambda$1(lottieAnimationView, composition);
        }
        lottieAnimationView.f14585l.add(bVar);
        lottieAnimationView.f14580e.f14693b.addListener(new io.mimi.sdk.ux.util.c(lottieAnimationView, 1));
        return lottieAnimationView;
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public ViewManagerDelegate<LottieAnimationView> getDelegate() {
        return this.delegate;
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public Map<String, Object> getExportedCustomDirectEventTypeConstants() {
        return MapBuilder.of("topAnimationFinish", MapBuilder.of("registrationName", "onAnimationFinish"), "topAnimationFailure", MapBuilder.of("registrationName", "onAnimationFailure"), "topAnimationLoaded", MapBuilder.of("registrationName", "onAnimationLoaded"));
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public Map<String, Object> getExportedViewConstants() {
        return MapBuilder.builder().put("VERSION", 1).build();
    }

    @Override // com.facebook.react.uimanager.ViewManager, com.facebook.react.bridge.NativeModule
    public String getName() {
        return "LottieAnimationView";
    }

    @Override // com.facebook.react.viewmanagers.LottieAnimationViewManagerInterface
    public void setDummy(LottieAnimationView view, ReadableMap value) {
        kotlin.jvm.internal.h.g(view, "view");
    }

    @Override // com.facebook.react.viewmanagers.LottieAnimationViewManagerInterface
    public void setTextFiltersIOS(LottieAnimationView view, ReadableArray value) {
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public void onAfterUpdateTransaction(LottieAnimationView view) {
        kotlin.jvm.internal.h.g(view, "view");
        super.onAfterUpdateTransaction(view);
        getOrCreatePropertyManager(view).a();
    }

    @Override // com.facebook.react.viewmanagers.LottieAnimationViewManagerInterface
    public void pause(LottieAnimationView view) {
        kotlin.jvm.internal.h.g(view, "view");
        new Handler(Looper.getMainLooper()).post(new w1.c(view, 2));
    }

    @Override // com.facebook.react.viewmanagers.LottieAnimationViewManagerInterface
    public void play(final LottieAnimationView view, final int startFrame, final int endFrame) {
        kotlin.jvm.internal.h.g(view, "view");
        final boolean z10 = (startFrame == -1 || endFrame == -1) ? false : true;
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: w1.d
            @Override // java.lang.Runnable
            public final void run() {
                LottieAnimationView lottieAnimationView = view;
                w wVar = lottieAnimationView.f14580e;
                boolean z11 = z10;
                if (z11) {
                    int i3 = startFrame;
                    int i10 = endFrame;
                    if (i3 > i10) {
                        wVar.s(i10, i3);
                        if (lottieAnimationView.getSpeed() > CropImageView.DEFAULT_ASPECT_RATIO) {
                            I1.f fVar = wVar.f14693b;
                            fVar.f2571d = -fVar.f2571d;
                        }
                    } else {
                        wVar.s(i3, i10);
                        if (lottieAnimationView.getSpeed() < CropImageView.DEFAULT_ASPECT_RATIO) {
                            I1.f fVar2 = wVar.f14693b;
                            fVar2.f2571d = -fVar2.f2571d;
                        }
                    }
                } else {
                    com.airbnb.lottie.j composition = lottieAnimationView.getComposition();
                    Integer numValueOf = composition != null ? Integer.valueOf((int) composition.f14612l) : null;
                    com.airbnb.lottie.j composition2 = lottieAnimationView.getComposition();
                    Integer numValueOf2 = composition2 != null ? Integer.valueOf((int) composition2.f14613m) : null;
                    int minFrame = (int) lottieAnimationView.getMinFrame();
                    int maxFrame = (int) lottieAnimationView.getMaxFrame();
                    if (numValueOf != null && numValueOf2 != null && (minFrame != numValueOf.intValue() || maxFrame != numValueOf2.intValue())) {
                        wVar.s(numValueOf.intValue(), numValueOf2.intValue());
                    }
                }
                WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
                if (!lottieAnimationView.isAttachedToWindow()) {
                    lottieAnimationView.addOnAttachStateChangeListener(new e(lottieAnimationView, z11));
                } else if (z11) {
                    lottieAnimationView.g();
                } else {
                    lottieAnimationView.h();
                }
            }
        });
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public void receiveCommand(LottieAnimationView root, String commandId, ReadableArray args) {
        kotlin.jvm.internal.h.g(root, "root");
        kotlin.jvm.internal.h.g(commandId, "commandId");
        this.delegate.kotlinCompat$receiveCommandNullableArgs(root, commandId, args);
    }

    @Override // com.facebook.react.viewmanagers.LottieAnimationViewManagerInterface
    public void reset(LottieAnimationView view) {
        kotlin.jvm.internal.h.g(view, "view");
        new Handler(Looper.getMainLooper()).post(new w1.c(view, 0));
    }

    @Override // com.facebook.react.viewmanagers.LottieAnimationViewManagerInterface
    public void resume(LottieAnimationView view) {
        kotlin.jvm.internal.h.g(view, "view");
        new Handler(Looper.getMainLooper()).post(new w1.c(view, 1));
    }

    @Override // com.facebook.react.viewmanagers.LottieAnimationViewManagerInterface
    @ReactProp(name = "autoPlay")
    public void setAutoPlay(LottieAnimationView view, boolean autoPlay) {
        kotlin.jvm.internal.h.g(view, "view");
        h viewManager = getOrCreatePropertyManager(view);
        kotlin.jvm.internal.h.g(viewManager, "viewManager");
        viewManager.f38069q = Boolean.valueOf(autoPlay);
    }

    @Override // com.facebook.react.viewmanagers.LottieAnimationViewManagerInterface
    @ReactProp(name = "cacheComposition")
    public void setCacheComposition(LottieAnimationView view, boolean cacheComposition) {
        kotlin.jvm.internal.h.g(view, "view");
        view.setCacheComposition(cacheComposition);
    }

    @Override // com.facebook.react.viewmanagers.LottieAnimationViewManagerInterface
    @ReactProp(name = "colorFilters")
    public void setColorFilters(LottieAnimationView view, ReadableArray colorFilters) {
        kotlin.jvm.internal.h.g(view, "view");
        h viewManager = getOrCreatePropertyManager(view);
        kotlin.jvm.internal.h.g(viewManager, "viewManager");
        viewManager.f38062h = colorFilters;
    }

    @Override // com.facebook.react.viewmanagers.LottieAnimationViewManagerInterface
    @ReactProp(name = "enableMergePathsAndroidForKitKatAndAbove")
    public void setEnableMergePathsAndroidForKitKatAndAbove(LottieAnimationView view, boolean enableMergePaths) {
        kotlin.jvm.internal.h.g(view, "view");
        h viewManager = getOrCreatePropertyManager(view);
        kotlin.jvm.internal.h.g(viewManager, "viewManager");
        viewManager.f38060f = Boolean.valueOf(enableMergePaths);
    }

    @Override // com.facebook.react.viewmanagers.LottieAnimationViewManagerInterface
    @ReactProp(name = "enableSafeModeAndroid")
    public void setEnableSafeModeAndroid(LottieAnimationView view, boolean enableSafeMode) {
        kotlin.jvm.internal.h.g(view, "view");
        h viewManager = getOrCreatePropertyManager(view);
        kotlin.jvm.internal.h.g(viewManager, "viewManager");
        viewManager.f38061g = Boolean.valueOf(enableSafeMode);
    }

    @Override // com.facebook.react.viewmanagers.LottieAnimationViewManagerInterface
    @ReactProp(name = "hardwareAccelerationAndroid")
    public void setHardwareAccelerationAndroid(LottieAnimationView view, boolean hardwareAccelerationAndroid) {
        kotlin.jvm.internal.h.g(view, "view");
        h viewManager = getOrCreatePropertyManager(view);
        kotlin.jvm.internal.h.g(viewManager, "viewManager");
        viewManager.k = hardwareAccelerationAndroid ? 2 : 1;
    }

    @Override // com.facebook.react.viewmanagers.LottieAnimationViewManagerInterface
    @ReactProp(name = "imageAssetsFolder")
    public void setImageAssetsFolder(LottieAnimationView view, String imageAssetsFolder) {
        kotlin.jvm.internal.h.g(view, "view");
        h viewManager = getOrCreatePropertyManager(view);
        kotlin.jvm.internal.h.g(viewManager, "viewManager");
        viewManager.f38059e = imageAssetsFolder;
    }

    @Override // com.facebook.react.viewmanagers.LottieAnimationViewManagerInterface
    @ReactProp(name = "loop")
    public void setLoop(LottieAnimationView view, boolean loop) {
        kotlin.jvm.internal.h.g(view, "view");
        h viewManager = getOrCreatePropertyManager(view);
        kotlin.jvm.internal.h.g(viewManager, "viewManager");
        viewManager.f38068p = Boolean.valueOf(loop);
    }

    @Override // com.facebook.react.viewmanagers.LottieAnimationViewManagerInterface
    @ReactProp(name = ReactProgressBarViewManager.PROP_PROGRESS)
    public void setProgress(LottieAnimationView view, float progress) {
        kotlin.jvm.internal.h.g(view, "view");
        h viewManager = getOrCreatePropertyManager(view);
        kotlin.jvm.internal.h.g(viewManager, "viewManager");
        viewManager.f38067o = Float.valueOf(progress);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0048  */
    @Override // com.facebook.react.viewmanagers.LottieAnimationViewManagerInterface
    @ReactProp(name = "renderMode")
    public void setRenderMode(LottieAnimationView view, String renderMode) {
        RenderMode renderMode2;
        kotlin.jvm.internal.h.g(view, "view");
        h viewManager = getOrCreatePropertyManager(view);
        kotlin.jvm.internal.h.g(viewManager, "viewManager");
        if (renderMode == null) {
            renderMode2 = null;
        } else {
            int iHashCode = renderMode.hashCode();
            if (iHashCode != 165298699) {
                if (iHashCode != 899536360) {
                    if (iHashCode == 2101957031 && renderMode.equals("SOFTWARE")) {
                        renderMode2 = RenderMode.SOFTWARE;
                    } else {
                        renderMode2 = null;
                    }
                } else if (renderMode.equals("HARDWARE")) {
                    renderMode2 = RenderMode.HARDWARE;
                } else {
                    renderMode2 = null;
                }
            } else if (renderMode.equals("AUTOMATIC")) {
                renderMode2 = RenderMode.AUTOMATIC;
            } else {
                renderMode2 = null;
            }
        }
        viewManager.j = renderMode2;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0048  */
    @Override // com.facebook.react.viewmanagers.LottieAnimationViewManagerInterface
    @ReactProp(name = ViewProps.RESIZE_MODE)
    public void setResizeMode(LottieAnimationView view, String resizeMode) {
        ImageView.ScaleType scaleType;
        kotlin.jvm.internal.h.g(view, "view");
        h viewManager = getOrCreatePropertyManager(view);
        kotlin.jvm.internal.h.g(viewManager, "viewManager");
        if (resizeMode == null) {
            scaleType = null;
        } else {
            int iHashCode = resizeMode.hashCode();
            if (iHashCode != -1364013995) {
                if (iHashCode != 94852023) {
                    if (iHashCode == 951526612 && resizeMode.equals("contain")) {
                        scaleType = ImageView.ScaleType.FIT_CENTER;
                    } else {
                        scaleType = null;
                    }
                } else if (resizeMode.equals("cover")) {
                    scaleType = ImageView.ScaleType.CENTER_CROP;
                } else {
                    scaleType = null;
                }
            } else if (resizeMode.equals("center")) {
                scaleType = ImageView.ScaleType.CENTER_INSIDE;
            } else {
                scaleType = null;
            }
        }
        viewManager.f38058d = scaleType;
    }

    @Override // com.facebook.react.viewmanagers.LottieAnimationViewManagerInterface
    @ReactProp(name = "sourceDotLottieURI")
    public void setSourceDotLottieURI(LottieAnimationView view, String urlString) {
        kotlin.jvm.internal.h.g(view, "view");
        h viewManager = getOrCreatePropertyManager(view);
        kotlin.jvm.internal.h.g(viewManager, "viewManager");
        viewManager.f38066n = urlString;
        viewManager.a();
    }

    @Override // com.facebook.react.viewmanagers.LottieAnimationViewManagerInterface
    @ReactProp(name = "sourceJson")
    public void setSourceJson(LottieAnimationView view, String json) {
        kotlin.jvm.internal.h.g(view, "view");
        h viewManager = getOrCreatePropertyManager(view);
        kotlin.jvm.internal.h.g(viewManager, "viewManager");
        viewManager.f38064l = json;
        viewManager.a();
    }

    @Override // com.facebook.react.viewmanagers.LottieAnimationViewManagerInterface
    @ReactProp(name = "sourceName")
    public void setSourceName(LottieAnimationView view, String name) {
        kotlin.jvm.internal.h.g(view, "view");
        h viewManager = getOrCreatePropertyManager(view);
        kotlin.jvm.internal.h.g(viewManager, "viewManager");
        if (name != null && !q.z0(name, ".", false)) {
            name = name.concat(".json");
        }
        viewManager.c = name;
        viewManager.f38057b = true;
        viewManager.a();
    }

    @Override // com.facebook.react.viewmanagers.LottieAnimationViewManagerInterface
    @ReactProp(name = "sourceURL")
    public void setSourceURL(LottieAnimationView view, String urlString) {
        kotlin.jvm.internal.h.g(view, "view");
        h viewManager = getOrCreatePropertyManager(view);
        kotlin.jvm.internal.h.g(viewManager, "viewManager");
        viewManager.f38065m = urlString;
        viewManager.a();
    }

    @Override // com.facebook.react.viewmanagers.LottieAnimationViewManagerInterface
    @ReactProp(name = "speed")
    public void setSpeed(LottieAnimationView view, double speed) {
        kotlin.jvm.internal.h.g(view, "view");
        h viewManager = getOrCreatePropertyManager(view);
        kotlin.jvm.internal.h.g(viewManager, "viewManager");
        viewManager.f38070r = Float.valueOf((float) speed);
    }

    @Override // com.facebook.react.viewmanagers.LottieAnimationViewManagerInterface
    @ReactProp(name = "textFiltersAndroid")
    public void setTextFiltersAndroid(LottieAnimationView view, ReadableArray textFilters) {
        kotlin.jvm.internal.h.g(view, "view");
        h viewManager = getOrCreatePropertyManager(view);
        kotlin.jvm.internal.h.g(viewManager, "viewManager");
        viewManager.f38063i = textFilters;
    }
}

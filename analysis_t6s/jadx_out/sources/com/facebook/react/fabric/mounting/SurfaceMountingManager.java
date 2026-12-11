package com.facebook.react.fabric.mounting;

import B4.RunnableC0163c;
import D0.c;
import R5.a;
import android.os.Trace;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.appcompat.widget.d1;
import androidx.collection.E;
import androidx.media3.common.d;
import com.facebook.react.bridge.GuardedRunnable;
import com.facebook.react.bridge.NativeModule;
import com.facebook.react.bridge.ReactNoCrashSoftException;
import com.facebook.react.bridge.ReactSoftExceptionLogger;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.RetryableMountingLayerException;
import com.facebook.react.bridge.SoftAssertions;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.common.build.ReactBuildConfig;
import com.facebook.react.fabric.events.EventEmitterWrapper;
import com.facebook.react.fabric.mounting.mountitems.MountItem;
import com.facebook.react.internal.featureflags.ReactNativeFeatureFlags;
import com.facebook.react.touch.JSResponderHandler;
import com.facebook.react.uimanager.IViewGroupManager;
import com.facebook.react.uimanager.IllegalViewOperationException;
import com.facebook.react.uimanager.ReactOverflowViewWithInset;
import com.facebook.react.uimanager.ReactRoot;
import com.facebook.react.uimanager.ReactStylesDiffMap;
import com.facebook.react.uimanager.RootView;
import com.facebook.react.uimanager.RootViewManager;
import com.facebook.react.uimanager.StateWrapper;
import com.facebook.react.uimanager.ThemedReactContext;
import com.facebook.react.uimanager.ViewManager;
import com.facebook.react.uimanager.ViewManagerRegistry;
import io.netty.util.internal.shaded.org.jctools.util.Pow2;
import java.util.ArrayDeque;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import p167n.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class SurfaceMountingManager {
    private static final boolean SHOW_CHANGED_VIEW_HIERARCHIES;
    public static final String TAG = "SurfaceMountingManager";
    private JSResponderHandler mJSResponderHandler;
    private MountingManager.MountItemExecutor mMountItemExecutor;
    private RootViewManager mRootViewManager;
    private final int mSurfaceId;
    private E mTagSetForStoppedSurface;
    private ThemedReactContext mThemedReactContext;
    private ViewManagerRegistry mViewManagerRegistry;
    private volatile boolean mIsStopped = false;
    private volatile boolean mRootViewAttached = false;
    private ConcurrentHashMap<Integer, ViewState> mTagToViewState = new ConcurrentHashMap<>();
    private Queue<MountItem> mOnViewAttachMountItems = new ArrayDeque();
    private final Set<Integer> mErroneouslyReaddedReactTags = new HashSet();
    private final Set<Integer> mViewsWithActiveTouches = new HashSet();
    private final Set<Integer> mViewsToDeleteAfterTouchFinishes = new HashSet();

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class PendingViewEvent {
        private final boolean mCanCoalesceEvent;
        private final int mEventCategory;
        private final String mEventName;
        private final WritableMap mParams;

        public PendingViewEvent(String str, WritableMap writableMap, int i3, boolean z10) {
            this.mEventName = str;
            this.mParams = writableMap;
            this.mEventCategory = i3;
            this.mCanCoalesceEvent = z10;
        }

        public void dispatch(EventEmitterWrapper eventEmitterWrapper) {
            if (this.mCanCoalesceEvent) {
                eventEmitterWrapper.dispatchUnique(this.mEventName, this.mParams);
            } else {
                eventEmitterWrapper.dispatch(this.mEventName, this.mParams, this.mEventCategory);
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class ViewState {
        ReadableMap mCurrentLocalData;
        ReactStylesDiffMap mCurrentProps;
        EventEmitterWrapper mEventEmitter;
        final boolean mIsRoot;
        Queue<PendingViewEvent> mPendingEventQueue;
        final int mReactTag;
        StateWrapper mStateWrapper;
        View mView;
        ViewManager mViewManager;

        public /* synthetic */ ViewState(int i3, int i10) {
            this(i3);
        }

        public String toString() {
            return "ViewState [" + this.mReactTag + "] - isRoot: " + this.mIsRoot + " - props: " + this.mCurrentProps + " - localData: " + this.mCurrentLocalData + " - viewManager: " + this.mViewManager + " - isLayoutOnly: " + (this.mViewManager == null);
        }

        public /* synthetic */ ViewState(int i3, View view, ViewManager viewManager) {
            this(i3, view, viewManager, true);
        }

        private ViewState(int i3) {
            this(i3, null, null, false);
        }

        private ViewState(int i3, View view, ViewManager viewManager, boolean z10) {
            this.mCurrentProps = null;
            this.mCurrentLocalData = null;
            this.mStateWrapper = null;
            this.mEventEmitter = null;
            this.mPendingEventQueue = null;
            this.mReactTag = i3;
            this.mView = view;
            this.mIsRoot = z10;
            this.mViewManager = viewManager;
        }
    }

    static {
        ReactBuildConfig reactBuildConfig = ReactBuildConfig.INSTANCE;
        SHOW_CHANGED_VIEW_HIERARCHIES = false;
    }

    public SurfaceMountingManager(int i3, JSResponderHandler jSResponderHandler, ViewManagerRegistry viewManagerRegistry, RootViewManager rootViewManager, MountingManager.MountItemExecutor mountItemExecutor, ThemedReactContext themedReactContext) {
        this.mSurfaceId = i3;
        this.mJSResponderHandler = jSResponderHandler;
        this.mViewManagerRegistry = viewManagerRegistry;
        this.mRootViewManager = rootViewManager;
        this.mMountItemExecutor = mountItemExecutor;
        this.mThemedReactContext = themedReactContext;
    }

    private void addRootView(final View view) {
        if (isStopped()) {
            return;
        }
        this.mTagToViewState.put(Integer.valueOf(this.mSurfaceId), new ViewState(this.mSurfaceId, view, this.mRootViewManager));
        ThemedReactContext themedReactContext = this.mThemedReactContext;
        a.h(themedReactContext);
        GuardedRunnable guardedRunnable = new GuardedRunnable(themedReactContext) { // from class: com.facebook.react.fabric.mounting.SurfaceMountingManager.1
            @Override // com.facebook.react.bridge.GuardedRunnable
            public void runGuarded() {
                if (SurfaceMountingManager.this.isStopped()) {
                    return;
                }
                if (view.getId() == SurfaceMountingManager.this.mSurfaceId) {
                    ReactSoftExceptionLogger.logSoftException(SurfaceMountingManager.TAG, new IllegalViewOperationException("Race condition in addRootView detected. Trying to set an id of [" + SurfaceMountingManager.this.mSurfaceId + "] on the RootView, but that id has already been set. "));
                } else if (view.getId() != -1) {
                    String str = SurfaceMountingManager.TAG;
                    p252u2.a.h(str, "Trying to add RootTag to RootView that already has a tag: existing tag: [%d] new tag: [%d]", Integer.valueOf(view.getId()), Integer.valueOf(SurfaceMountingManager.this.mSurfaceId));
                    ReactSoftExceptionLogger.logSoftException(str, new IllegalViewOperationException("Trying to add a root view with an explicit id already set. React Native uses the id field to track react tags and will overwrite this field. If that is fine, explicitly overwrite the id field to View.NO_ID before calling addRootView."));
                }
                view.setId(SurfaceMountingManager.this.mSurfaceId);
                KeyEvent.Callback callback = view;
                if (callback instanceof ReactRoot) {
                    ((ReactRoot) callback).setRootViewTag(SurfaceMountingManager.this.mSurfaceId);
                }
                SurfaceMountingManager.this.executeMountItemsOnViewAttach();
                SurfaceMountingManager.this.mRootViewAttached = true;
            }
        };
        if (UiThreadUtil.isOnUiThread()) {
            guardedRunnable.run();
        } else {
            UiThreadUtil.runOnUiThread(guardedRunnable);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void executeMountItemsOnViewAttach() {
        this.mMountItemExecutor.executeItems(this.mOnViewAttachMountItems);
    }

    private ViewState getNullableViewState(int i3) {
        ConcurrentHashMap<Integer, ViewState> concurrentHashMap = this.mTagToViewState;
        if (concurrentHashMap == null) {
            return null;
        }
        return concurrentHashMap.get(Integer.valueOf(i3));
    }

    private static IViewGroupManager<ViewGroup> getViewGroupManager(ViewState viewState) {
        NativeModule nativeModule = viewState.mViewManager;
        if (nativeModule != null) {
            return (IViewGroupManager) nativeModule;
        }
        throw new IllegalStateException("Unable to find ViewManager for view: " + viewState);
    }

    private ViewState getViewState(int i3) {
        ViewState viewState = this.mTagToViewState.get(Integer.valueOf(i3));
        if (viewState != null) {
            return viewState;
        }
        StringBuilder sbP = c.p(i3, "Unable to find viewState for tag ", ". Surface stopped: ");
        sbP.append(isStopped());
        throw new RetryableMountingLayerException(sbP.toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$stopSurface$0() {
        if (ReactNativeFeatureFlags.enableViewRecycling()) {
            this.mViewManagerRegistry.onSurfaceStopped(this.mSurfaceId);
        }
        this.mTagSetForStoppedSurface = new E(0);
        for (Map.Entry<Integer, ViewState> entry : this.mTagToViewState.entrySet()) {
            this.mTagSetForStoppedSurface.e(entry.getKey().intValue(), this);
            onViewStateDeleted(entry.getValue());
        }
        this.mTagToViewState = null;
        this.mJSResponderHandler = null;
        this.mRootViewManager = null;
        this.mMountItemExecutor = null;
        this.mThemedReactContext = null;
        this.mOnViewAttachMountItems.clear();
        p252u2.a.f(TAG, "Surface [" + this.mSurfaceId + "] was stopped on SurfaceMountingManager.");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void logViewHierarchy(ViewGroup viewGroup, boolean z10) {
        int id2 = viewGroup.getId();
        String str = TAG;
        StringBuilder sbP = c.p(id2, "  <ViewGroup tag=", " class=");
        sbP.append(viewGroup.getClass().toString());
        sbP.append(">");
        p252u2.a.f(str, sbP.toString());
        for (int i3 = 0; i3 < viewGroup.getChildCount(); i3++) {
            String str2 = TAG;
            StringBuilder sbP2 = c.p(i3, "     <View idx=", " tag=");
            sbP2.append(viewGroup.getChildAt(i3).getId());
            sbP2.append(" class=");
            sbP2.append(viewGroup.getChildAt(i3).getClass().toString());
            sbP2.append(">");
            p252u2.a.f(str2, sbP2.toString());
        }
        String str3 = TAG;
        p252u2.a.f(str3, "  </ViewGroup tag=" + id2 + ">");
        if (z10) {
            p252u2.a.f(str3, "Displaying Ancestors:");
            for (ViewParent parent = viewGroup.getParent(); parent != null; parent = parent.getParent()) {
                ViewGroup viewGroup2 = parent instanceof ViewGroup ? (ViewGroup) parent : null;
                int id3 = viewGroup2 == null ? -1 : viewGroup2.getId();
                String str4 = TAG;
                StringBuilder sbP3 = c.p(id3, "<ViewParent tag=", " class=");
                sbP3.append(parent.getClass().toString());
                sbP3.append(">");
                p252u2.a.f(str4, sbP3.toString());
            }
        }
    }

    private void onViewStateDeleted(ViewState viewState) {
        StateWrapper stateWrapper = viewState.mStateWrapper;
        if (stateWrapper != null) {
            stateWrapper.destroyState();
            viewState.mStateWrapper = null;
        }
        EventEmitterWrapper eventEmitterWrapper = viewState.mEventEmitter;
        if (eventEmitterWrapper != null) {
            eventEmitterWrapper.destroy();
            viewState.mEventEmitter = null;
        }
        ViewManager viewManager = viewState.mViewManager;
        if (viewState.mIsRoot || viewManager == null) {
            return;
        }
        viewManager.onDropViewInstance(viewState.mView);
    }

    public void addViewAt(final int i3, final int i10, final int i11) {
        UiThreadUtil.assertOnUiThread();
        if (isStopped()) {
            return;
        }
        ViewState viewState = getViewState(i3);
        View view = viewState.mView;
        if (!(view instanceof ViewGroup)) {
            StringBuilder sbL = d.l(i3, i10, "Unable to add a view into a view that is not a ViewGroup. ParentTag: ", " - Tag: ", " - Index: ");
            sbL.append(i11);
            String string = sbL.toString();
            p252u2.a.f(TAG, string);
            throw new IllegalStateException(string);
        }
        final ViewGroup viewGroup = (ViewGroup) view;
        ViewState viewState2 = getViewState(i10);
        View view2 = viewState2.mView;
        if (view2 == null) {
            throw new IllegalStateException("Unable to find view for viewState " + viewState2 + " and tag " + i10);
        }
        boolean z10 = SHOW_CHANGED_VIEW_HIERARCHIES;
        if (z10) {
            String str = TAG;
            StringBuilder sbL2 = d.l(i10, i3, "addViewAt: [", "] -> [", "] idx: ");
            sbL2.append(i11);
            sbL2.append(" BEFORE");
            p252u2.a.f(str, sbL2.toString());
            logViewHierarchy(viewGroup, false);
        }
        ViewParent parent = view2.getParent();
        if (parent != null) {
            boolean z11 = parent instanceof ViewGroup;
            int id2 = z11 ? ((ViewGroup) parent).getId() : -1;
            String str2 = TAG;
            StringBuilder sbL3 = d.l(i10, i3, "addViewAt: cannot insert view [", "] into parent [", "]: View already has a parent: [");
            sbL3.append(id2);
            sbL3.append("]  Parent: ");
            sbL3.append(parent.getClass().getSimpleName());
            sbL3.append(" View: ");
            sbL3.append(view2.getClass().getSimpleName());
            ReactSoftExceptionLogger.logSoftException(str2, new IllegalStateException(sbL3.toString()));
            if (z11) {
                ((ViewGroup) parent).removeView(view2);
            }
            this.mErroneouslyReaddedReactTags.add(Integer.valueOf(i10));
        }
        try {
            getViewGroupManager(viewState).addView(viewGroup, view2, i11);
            if (z10) {
                UiThreadUtil.runOnUiThread(new Runnable() { // from class: com.facebook.react.fabric.mounting.SurfaceMountingManager.2
                    @Override // java.lang.Runnable
                    public void run() {
                        p252u2.a.f(SurfaceMountingManager.TAG, "addViewAt: [" + i10 + "] -> [" + i3 + "] idx: " + i11 + " AFTER");
                        SurfaceMountingManager.logViewHierarchy(viewGroup, false);
                    }
                });
            }
        } catch (IllegalStateException | IndexOutOfBoundsException e10) {
            StringBuilder sbL4 = d.l(i10, i3, "addViewAt: failed to insert view [", "] into parent [", "] at index ");
            sbL4.append(i11);
            throw new IllegalStateException(sbL4.toString(), e10);
        }
    }

    public void attachRootView(View view, ThemedReactContext themedReactContext) {
        this.mThemedReactContext = themedReactContext;
        addRootView(view);
    }

    public void createView(String str, int i3, ReadableMap readableMap, StateWrapper stateWrapper, EventEmitterWrapper eventEmitterWrapper, boolean z10) {
        if (isStopped()) {
            return;
        }
        ViewState nullableViewState = getNullableViewState(i3);
        if (nullableViewState == null || nullableViewState.mView == null) {
            createViewUnsafe(str, i3, readableMap, stateWrapper, eventEmitterWrapper, z10);
        }
    }

    public void createViewUnsafe(String str, int i3, ReadableMap readableMap, StateWrapper stateWrapper, EventEmitterWrapper eventEmitterWrapper, boolean z10) {
        com.bumptech.glide.d.g("SurfaceMountingManager::createViewUnsafe(" + str + ")");
        try {
            ReactStylesDiffMap reactStylesDiffMap = new ReactStylesDiffMap(readableMap);
            ViewState viewState = new ViewState(i3, 0);
            viewState.mCurrentProps = reactStylesDiffMap;
            viewState.mStateWrapper = stateWrapper;
            viewState.mEventEmitter = eventEmitterWrapper;
            this.mTagToViewState.put(Integer.valueOf(i3), viewState);
            if (z10) {
                ViewManager<?, ?> viewManager = this.mViewManagerRegistry.get(str);
                viewState.mView = viewManager.createView(i3, this.mThemedReactContext, reactStylesDiffMap, stateWrapper, this.mJSResponderHandler);
                viewState.mViewManager = viewManager;
            }
        } finally {
            Trace.endSection();
        }
    }

    public void deleteView(int i3) {
        UiThreadUtil.assertOnUiThread();
        if (isStopped()) {
            return;
        }
        ViewState nullableViewState = getNullableViewState(i3);
        if (nullableViewState == null) {
            ReactSoftExceptionLogger.logSoftException(ReactSoftExceptionLogger.Categories.SURFACE_MOUNTING_MANAGER_MISSING_VIEWSTATE, new ReactNoCrashSoftException(d1.m(i3, "Unable to find viewState for tag: ", " for deleteView")));
        } else if (this.mViewsWithActiveTouches.contains(Integer.valueOf(i3))) {
            this.mViewsToDeleteAfterTouchFinishes.add(Integer.valueOf(i3));
        } else {
            this.mTagToViewState.remove(Integer.valueOf(i3));
            onViewStateDeleted(nullableViewState);
        }
    }

    public void enqueuePendingEvent(int i3, String str, boolean z10, WritableMap writableMap, int i10) {
        final ViewState viewState;
        ConcurrentHashMap<Integer, ViewState> concurrentHashMap = this.mTagToViewState;
        if (concurrentHashMap == null || (viewState = concurrentHashMap.get(Integer.valueOf(i3))) == null) {
            return;
        }
        final PendingViewEvent pendingViewEvent = new PendingViewEvent(str, writableMap, i10, z10);
        UiThreadUtil.runOnUiThread(new Runnable() { // from class: com.facebook.react.fabric.mounting.SurfaceMountingManager.4
            @Override // java.lang.Runnable
            public void run() {
                ViewState viewState2 = viewState;
                EventEmitterWrapper eventEmitterWrapper = viewState2.mEventEmitter;
                if (eventEmitterWrapper != null) {
                    pendingViewEvent.dispatch(eventEmitterWrapper);
                    return;
                }
                if (viewState2.mPendingEventQueue == null) {
                    viewState2.mPendingEventQueue = new LinkedList();
                }
                viewState.mPendingEventQueue.add(pendingViewEvent);
            }
        });
    }

    public ThemedReactContext getContext() {
        return this.mThemedReactContext;
    }

    public EventEmitterWrapper getEventEmitter(int i3) {
        ViewState nullableViewState = getNullableViewState(i3);
        if (nullableViewState == null) {
            return null;
        }
        return nullableViewState.mEventEmitter;
    }

    public int getSurfaceId() {
        return this.mSurfaceId;
    }

    public View getView(int i3) {
        ViewState nullableViewState = getNullableViewState(i3);
        View view = nullableViewState == null ? null : nullableViewState.mView;
        if (view != null) {
            return view;
        }
        throw new IllegalViewOperationException(d1.m(i3, "Trying to resolve view with tag ", " which doesn't exist"));
    }

    public boolean getViewExists(int i3) {
        E e10 = this.mTagSetForStoppedSurface;
        if (e10 != null) {
            if (p239t.a.a(e10.c, i3, e10.f8033a) >= 0) {
                return true;
            }
        }
        ConcurrentHashMap<Integer, ViewState> concurrentHashMap = this.mTagToViewState;
        if (concurrentHashMap == null) {
            return false;
        }
        return concurrentHashMap.containsKey(Integer.valueOf(i3));
    }

    public boolean isRootViewAttached() {
        return this.mRootViewAttached;
    }

    public boolean isStopped() {
        return this.mIsStopped;
    }

    public void markActiveTouchForTag(int i3) {
        this.mViewsWithActiveTouches.add(Integer.valueOf(i3));
    }

    public void preallocateView(String str, int i3, ReadableMap readableMap, StateWrapper stateWrapper, boolean z10) {
        UiThreadUtil.assertOnUiThread();
        if (!isStopped() && getNullableViewState(i3) == null) {
            createViewUnsafe(str, i3, readableMap, stateWrapper, null, z10);
        }
    }

    public void printSurfaceState() {
        p252u2.a.h(TAG, "Views created for surface {%d}:", Integer.valueOf(getSurfaceId()));
        for (ViewState viewState : this.mTagToViewState.values()) {
            ViewManager viewManager = viewState.mViewManager;
            Integer numValueOf = null;
            String name = viewManager != null ? viewManager.getName() : null;
            View view = viewState.mView;
            View view2 = view != null ? (View) view.getParent() : null;
            if (view2 != null) {
                numValueOf = Integer.valueOf(view2.getId());
            }
            p252u2.a.h(TAG, "<%s id=%d parentTag=%s isRoot=%b />", name, Integer.valueOf(viewState.mReactTag), numValueOf, Boolean.valueOf(viewState.mIsRoot));
        }
    }

    @Deprecated
    public void receiveCommand(int i3, int i10, ReadableArray readableArray) {
        if (isStopped()) {
            return;
        }
        ViewState nullableViewState = getNullableViewState(i3);
        if (nullableViewState == null) {
            throw new RetryableMountingLayerException(d1.k(i3, i10, "Unable to find viewState for tag: [", "] for commandId: "));
        }
        ViewManager viewManager = nullableViewState.mViewManager;
        if (viewManager == null) {
            throw new RetryableMountingLayerException(B.b(i3, "Unable to find viewManager for tag "));
        }
        View view = nullableViewState.mView;
        if (view == null) {
            throw new RetryableMountingLayerException(B.b(i3, "Unable to find viewState view for tag "));
        }
        viewManager.receiveCommand(view, i10, readableArray);
    }

    public void removeViewAt(final int i3, final int i10, int i11) {
        final int i12;
        if (isStopped()) {
            return;
        }
        if (this.mErroneouslyReaddedReactTags.contains(Integer.valueOf(i3))) {
            ReactSoftExceptionLogger.logSoftException(TAG, new IllegalViewOperationException(d1.m(i3, "removeViewAt tried to remove a React View that was actually reused. This indicates a bug in the Differ (specifically instruction ordering). [", "]")));
            return;
        }
        UiThreadUtil.assertOnUiThread();
        ViewState nullableViewState = getNullableViewState(i10);
        if (nullableViewState == null) {
            ReactSoftExceptionLogger.logSoftException(ReactSoftExceptionLogger.Categories.SURFACE_MOUNTING_MANAGER_MISSING_VIEWSTATE, new IllegalStateException(d1.m(i10, "Unable to find viewState for tag: [", "] for removeViewAt")));
            return;
        }
        View view = nullableViewState.mView;
        if (!(view instanceof ViewGroup)) {
            StringBuilder sbL = d.l(i10, i3, "Unable to remove a view from a view that is not a ViewGroup. ParentTag: ", " - Tag: ", " - Index: ");
            sbL.append(i11);
            String string = sbL.toString();
            p252u2.a.f(TAG, string);
            throw new IllegalStateException(string);
        }
        final ViewGroup viewGroup = (ViewGroup) view;
        int i13 = 0;
        if (SHOW_CHANGED_VIEW_HIERARCHIES) {
            String str = TAG;
            StringBuilder sbL2 = d.l(i3, i10, "removeViewAt: [", "] -> [", "] idx: ");
            sbL2.append(i11);
            sbL2.append(" BEFORE");
            p252u2.a.f(str, sbL2.toString());
            logViewHierarchy(viewGroup, false);
        }
        IViewGroupManager<ViewGroup> viewGroupManager = getViewGroupManager(nullableViewState);
        View childAt = viewGroupManager.getChildAt(viewGroup, i11);
        int id2 = childAt != null ? childAt.getId() : -1;
        if (id2 != i3) {
            int childCount = viewGroup.getChildCount();
            while (true) {
                if (i13 >= childCount) {
                    i13 = -1;
                    break;
                } else if (viewGroup.getChildAt(i13).getId() == i3) {
                    break;
                } else {
                    i13++;
                }
            }
            if (i13 == -1) {
                String str2 = TAG;
                StringBuilder sbL3 = d.l(i3, i10, "removeViewAt: [", "] -> [", "] @");
                sbL3.append(i11);
                sbL3.append(": view already removed from parent! Children in parent: ");
                sbL3.append(childCount);
                p252u2.a.f(str2, sbL3.toString());
                return;
            }
            logViewHierarchy(viewGroup, true);
            String str3 = TAG;
            StringBuilder sbL4 = d.l(i3, i10, "Tried to remove view [", "] of parent [", "] at index ");
            d.B(sbL4, i11, ", but got view tag ", id2, " - actual index of view: ");
            sbL4.append(i13);
            ReactSoftExceptionLogger.logSoftException(str3, new IllegalStateException(sbL4.toString()));
            i12 = i13;
        } else {
            i12 = i11;
        }
        try {
            viewGroupManager.removeViewAt(viewGroup, i12);
            if (SHOW_CHANGED_VIEW_HIERARCHIES) {
                UiThreadUtil.runOnUiThread(new Runnable() { // from class: com.facebook.react.fabric.mounting.SurfaceMountingManager.3
                    @Override // java.lang.Runnable
                    public void run() {
                        p252u2.a.f(SurfaceMountingManager.TAG, "removeViewAt: [" + i3 + "] -> [" + i10 + "] idx: " + i12 + " AFTER");
                        SurfaceMountingManager.logViewHierarchy(viewGroup, false);
                    }
                });
            }
        } catch (RuntimeException e10) {
            int childCount2 = viewGroupManager.getChildCount(viewGroup);
            logViewHierarchy(viewGroup, true);
            StringBuilder sbP = c.p(i12, "Cannot remove child at index ", " from parent ViewGroup [");
            sbP.append(viewGroup.getId());
            sbP.append("], only ");
            sbP.append(childCount2);
            sbP.append(" children in parent. Warning: childCount may be incorrect!");
            throw new IllegalStateException(sbP.toString(), e10);
        }
    }

    public void scheduleMountItemOnViewAttach(MountItem mountItem) {
        this.mOnViewAttachMountItems.add(mountItem);
    }

    public void sendAccessibilityEvent(int i3, int i10) {
        if (isStopped()) {
            return;
        }
        ViewState viewState = getViewState(i3);
        if (viewState.mViewManager == null) {
            throw new RetryableMountingLayerException(B.b(i3, "Unable to find viewState manager for tag "));
        }
        View view = viewState.mView;
        if (view == null) {
            throw new RetryableMountingLayerException(B.b(i3, "Unable to find viewState view for tag "));
        }
        view.sendAccessibilityEvent(i10);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public synchronized void setJSResponder(int i3, int i10, boolean z10) {
        UiThreadUtil.assertOnUiThread();
        if (isStopped()) {
            return;
        }
        if (!z10) {
            this.mJSResponderHandler.setJSResponder(i10, null);
            return;
        }
        ViewState viewState = getViewState(i3);
        View view = viewState.mView;
        if (i10 != i3 && (view instanceof ViewParent)) {
            this.mJSResponderHandler.setJSResponder(i10, (ViewParent) view);
            return;
        }
        if (view == 0) {
            SoftAssertions.assertUnreachable("Cannot find view for tag [" + i3 + "].");
            return;
        }
        if (viewState.mIsRoot) {
            SoftAssertions.assertUnreachable("Cannot block native responder on [" + i3 + "] that is a root view");
        }
        this.mJSResponderHandler.setJSResponder(i10, view.getParent());
    }

    public void stopSurface() {
        p252u2.a.f(TAG, "Stopping surface [" + this.mSurfaceId + "]");
        if (isStopped()) {
            return;
        }
        this.mIsStopped = true;
        for (ViewState viewState : this.mTagToViewState.values()) {
            StateWrapper stateWrapper = viewState.mStateWrapper;
            if (stateWrapper != null) {
                stateWrapper.destroyState();
                viewState.mStateWrapper = null;
            }
            EventEmitterWrapper eventEmitterWrapper = viewState.mEventEmitter;
            if (eventEmitterWrapper != null) {
                eventEmitterWrapper.destroy();
                viewState.mEventEmitter = null;
            }
        }
        RunnableC0163c runnableC0163c = new RunnableC0163c(this, 25);
        if (UiThreadUtil.isOnUiThread()) {
            runnableC0163c.run();
        } else {
            UiThreadUtil.runOnUiThread(runnableC0163c);
        }
    }

    public void sweepActiveTouchForTag(int i3) {
        this.mViewsWithActiveTouches.remove(Integer.valueOf(i3));
        if (this.mViewsToDeleteAfterTouchFinishes.contains(Integer.valueOf(i3))) {
            this.mViewsToDeleteAfterTouchFinishes.remove(Integer.valueOf(i3));
            deleteView(i3);
        }
    }

    public void updateEventEmitter(int i3, EventEmitterWrapper eventEmitterWrapper) {
        UiThreadUtil.assertOnUiThread();
        if (isStopped()) {
            return;
        }
        ViewState viewState = this.mTagToViewState.get(Integer.valueOf(i3));
        if (viewState == null) {
            viewState = new ViewState(i3, 0);
            this.mTagToViewState.put(Integer.valueOf(i3), viewState);
        }
        EventEmitterWrapper eventEmitterWrapper2 = viewState.mEventEmitter;
        viewState.mEventEmitter = eventEmitterWrapper;
        if (eventEmitterWrapper2 != eventEmitterWrapper && eventEmitterWrapper2 != null) {
            eventEmitterWrapper2.destroy();
        }
        Queue<PendingViewEvent> queue = viewState.mPendingEventQueue;
        if (queue != null) {
            Iterator<PendingViewEvent> it = queue.iterator();
            while (it.hasNext()) {
                it.next().dispatch(eventEmitterWrapper);
            }
            viewState.mPendingEventQueue = null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0064  */
    /* JADX WARN: Code duplicated, block: B:32:0x006b  */
    /* JADX WARN: Code duplicated, block: B:35:0x0072  */
    /* JADX WARN: Code duplicated, block: B:39:? A[RETURN, SYNTHETIC] */
    public void updateLayout(int i3, int i10, int i11, int i12, int i13, int i14, int i15, int i16) {
        IViewGroupManager iViewGroupManager;
        int i17;
        if (isStopped()) {
            return;
        }
        ViewState viewState = getViewState(i3);
        if (viewState.mIsRoot) {
            return;
        }
        View view = viewState.mView;
        if (view == null) {
            throw new IllegalStateException(B.b(i3, "Unable to find View for tag: "));
        }
        int i18 = 1;
        if (i16 == 1) {
            i18 = 0;
        } else if (i16 != 2) {
            i18 = 2;
        }
        view.setLayoutDirection(i18);
        view.measure(View.MeasureSpec.makeMeasureSpec(i13, Pow2.MAX_POW2), View.MeasureSpec.makeMeasureSpec(i14, Pow2.MAX_POW2));
        ViewParent parent = view.getParent();
        if (parent instanceof RootView) {
            parent.requestLayout();
        }
        ViewState nullableViewState = getNullableViewState(i10);
        if (nullableViewState != null) {
            NativeModule nativeModule = nullableViewState.mViewManager;
            iViewGroupManager = nativeModule != null ? (IViewGroupManager) nativeModule : null;
            if (iViewGroupManager != null || !iViewGroupManager.needsCustomLayoutForChildren()) {
                view.layout(i11, i12, i13 + i11, i14 + i12);
            }
            i17 = i15 == 0 ? 4 : 0;
            if (view.getVisibility() != i17) {
                view.setVisibility(i17);
            }
        }
        ReactSoftExceptionLogger.logSoftException(ReactSoftExceptionLogger.Categories.SURFACE_MOUNTING_MANAGER_MISSING_VIEWSTATE, new ReactNoCrashSoftException(d1.m(i10, "Unable to find viewState for tag: ", " for updateLayout")));
        if (iViewGroupManager != null) {
            view.layout(i11, i12, i13 + i11, i14 + i12);
        } else {
            view.layout(i11, i12, i13 + i11, i14 + i12);
        }
        if (i15 == 0) {
        }
        if (view.getVisibility() != i17) {
            view.setVisibility(i17);
        }
    }

    public void updateOverflowInset(int i3, int i10, int i11, int i12, int i13) {
        if (isStopped()) {
            return;
        }
        ViewState viewState = getViewState(i3);
        if (viewState.mIsRoot) {
            return;
        }
        KeyEvent.Callback callback = viewState.mView;
        if (callback == null) {
            throw new IllegalStateException(B.b(i3, "Unable to find View for tag: "));
        }
        if (callback instanceof ReactOverflowViewWithInset) {
            ((ReactOverflowViewWithInset) callback).setOverflowInset(i10, i11, i12, i13);
        }
    }

    public void updatePadding(int i3, int i10, int i11, int i12, int i13) {
        UiThreadUtil.assertOnUiThread();
        if (isStopped()) {
            return;
        }
        ViewState viewState = getViewState(i3);
        if (viewState.mIsRoot) {
            return;
        }
        View view = viewState.mView;
        if (view == null) {
            throw new IllegalStateException(B.b(i3, "Unable to find View for tag: "));
        }
        ViewManager viewManager = viewState.mViewManager;
        if (viewManager != null) {
            viewManager.setPadding(view, i10, i11, i12, i13);
        } else {
            throw new IllegalStateException("Unable to find ViewManager for view: " + viewState);
        }
    }

    public void updateProps(int i3, ReadableMap readableMap) {
        if (isStopped()) {
            return;
        }
        ViewState viewState = getViewState(i3);
        viewState.mCurrentProps = new ReactStylesDiffMap(readableMap);
        View view = viewState.mView;
        if (view == null) {
            throw new IllegalStateException(d1.m(i3, "Unable to find view for tag [", "]"));
        }
        ViewManager viewManager = viewState.mViewManager;
        a.h(viewManager);
        viewManager.updateProperties(view, viewState.mCurrentProps);
    }

    public void updateState(int i3, StateWrapper stateWrapper) {
        UiThreadUtil.assertOnUiThread();
        if (isStopped()) {
            return;
        }
        ViewState viewState = getViewState(i3);
        StateWrapper stateWrapper2 = viewState.mStateWrapper;
        viewState.mStateWrapper = stateWrapper;
        ViewManager viewManager = viewState.mViewManager;
        if (viewManager == null) {
            throw new IllegalStateException(B.b(i3, "Unable to find ViewManager for tag: "));
        }
        Object objUpdateState = viewManager.updateState(viewState.mView, viewState.mCurrentProps, stateWrapper);
        if (objUpdateState != null) {
            viewManager.updateExtraData(viewState.mView, objUpdateState);
        }
        if (stateWrapper2 != null) {
            stateWrapper2.destroyState();
        }
    }

    public void receiveCommand(int i3, String str, ReadableArray readableArray) {
        if (isStopped()) {
            return;
        }
        ViewState nullableViewState = getNullableViewState(i3);
        if (nullableViewState != null) {
            ViewManager viewManager = nullableViewState.mViewManager;
            if (viewManager != null) {
                View view = nullableViewState.mView;
                if (view != null) {
                    viewManager.receiveCommand(view, str, readableArray);
                    return;
                }
                throw new RetryableMountingLayerException(B.b(i3, "Unable to find viewState view for tag "));
            }
            throw new RetryableMountingLayerException(B.b(i3, "Unable to find viewState manager for tag "));
        }
        throw new RetryableMountingLayerException(d.d(i3, "Unable to find viewState for tag: ", " for commandId: ", str));
    }
}

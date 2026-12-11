package com.facebook.react.uimanager;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Trace;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.bumptech.glide.d;
import com.facebook.react.R;
import com.facebook.react.bridge.Callback;
import com.facebook.react.bridge.JSApplicationIllegalArgumentException;
import com.facebook.react.bridge.NativeModule;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.RetryableMountingLayerException;
import com.facebook.react.bridge.SoftAssertions;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.common.annotations.internal.LegacyArchitectureLogLevel;
import com.facebook.react.common.annotations.internal.LegacyArchitectureLogger;
import com.facebook.react.common.build.ReactBuildConfig;
import com.facebook.react.touch.JSResponderHandler;
import com.facebook.react.uimanager.layoutanimation.LayoutAnimationController;
import com.facebook.react.uimanager.layoutanimation.LayoutAnimationListener;
import com.facebook.react.views.textinput.ReactEditTextInputConnectionWrapper;
import com.facebook.yoga.YogaDirection;
import com.yalantis.ucrop.view.CropImageView;
import io.netty.util.internal.shaded.org.jctools.util.Pow2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;
import kotlin.jvm.internal.h;
import p167n.B;
import p252u2.b;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
@Deprecated(since = "This class is part of Legacy Architecture and will be removed in a future release")
public class NativeViewHierarchyManager {
    private static final String TAG;
    private final boolean DEBUG_MODE;
    private final RectF mBoundingBox;
    private final JSResponderHandler mJSResponderHandler;
    private volatile boolean mLayoutAnimationEnabled;
    private final LayoutAnimationController mLayoutAnimator;
    private HashMap<Integer, Set<Integer>> mPendingDeletionsForTag;
    private final SparseBooleanArray mRootTags;
    private final RootViewManager mRootViewManager;
    private final SparseArray<ViewManager> mTagsToViewManagers;
    private final SparseArray<View> mTagsToViews;
    private final ViewManagerRegistry mViewManagers;

    static {
        LegacyArchitectureLogger.assertLegacyArchitecture("NativeViewHierarchyManager", LegacyArchitectureLogLevel.ERROR);
        TAG = "NativeViewHierarchyManager";
    }

    public NativeViewHierarchyManager(ViewManagerRegistry viewManagerRegistry) {
        this(viewManagerRegistry, new RootViewManager());
    }

    private boolean arrayContains(int[] iArr, int i3) {
        if (iArr == null) {
            return false;
        }
        for (int i10 : iArr) {
            if (i10 == i3) {
                return true;
            }
        }
        return false;
    }

    private void computeBoundingBox(View view, int[] iArr) {
        this.mBoundingBox.set(CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, view.getWidth(), view.getHeight());
        mapRectFromViewToWindowCoords(view, this.mBoundingBox);
        iArr[0] = Math.round(this.mBoundingBox.left);
        iArr[1] = Math.round(this.mBoundingBox.top);
        RectF rectF = this.mBoundingBox;
        iArr[2] = Math.round(rectF.right - rectF.left);
        RectF rectF2 = this.mBoundingBox;
        iArr[3] = Math.round(rectF2.bottom - rectF2.top);
    }

    private static String constructManageChildrenErrorMessage(ViewGroup viewGroup, ViewGroupManager viewGroupManager, int[] iArr, ViewAtIndex[] viewAtIndexArr, int[] iArr2) {
        StringBuilder sb2 = new StringBuilder();
        if (viewGroup != null) {
            sb2.append("View tag:" + viewGroup.getId() + " View Type:" + viewGroup.getClass().toString() + ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE);
            StringBuilder sb3 = new StringBuilder("  children(");
            sb3.append(viewGroupManager.getChildCount(viewGroup));
            sb3.append("): [\n");
            sb2.append(sb3.toString());
            for (int i3 = 0; viewGroupManager.getChildAt(viewGroup, i3) != null; i3 += 16) {
                int i10 = 0;
                while (true) {
                    int i11 = i3 + i10;
                    if (viewGroupManager.getChildAt(viewGroup, i11) == null || i10 >= 16) {
                        break;
                    }
                    sb2.append(viewGroupManager.getChildAt(viewGroup, i11).getId() + ",");
                    i10++;
                }
                sb2.append(ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE);
            }
            sb2.append(" ],\n");
        }
        if (iArr != null) {
            sb2.append("  indicesToRemove(" + iArr.length + "): [\n");
            for (int i12 = 0; i12 < iArr.length; i12 += 16) {
                int i13 = 0;
                while (true) {
                    int i14 = i12 + i13;
                    if (i14 >= iArr.length || i13 >= 16) {
                        break;
                    }
                    sb2.append(iArr[i14] + ",");
                    i13++;
                }
                sb2.append(ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE);
            }
            sb2.append(" ],\n");
        }
        if (viewAtIndexArr != null) {
            sb2.append("  viewsToAdd(" + viewAtIndexArr.length + "): [\n");
            for (int i15 = 0; i15 < viewAtIndexArr.length; i15 += 16) {
                int i16 = 0;
                while (true) {
                    int i17 = i15 + i16;
                    if (i17 >= viewAtIndexArr.length || i16 >= 16) {
                        break;
                    }
                    sb2.append("[" + viewAtIndexArr[i17].mIndex + "," + viewAtIndexArr[i17].mTag + "],");
                    i16++;
                }
                sb2.append(ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE);
            }
            sb2.append(" ],\n");
        }
        if (iArr2 != null) {
            sb2.append("  tagsToDelete(" + iArr2.length + "): [\n");
            for (int i18 = 0; i18 < iArr2.length; i18 += 16) {
                int i19 = 0;
                while (true) {
                    int i20 = i18 + i19;
                    if (i20 >= iArr2.length || i19 >= 16) {
                        break;
                    }
                    sb2.append(iArr2[i20] + ",");
                    i19++;
                }
                sb2.append(ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE);
            }
            sb2.append(" ]\n");
        }
        return sb2.toString();
    }

    private static String constructSetChildrenErrorMessage(ViewGroup viewGroup, ViewGroupManager viewGroupManager, ReadableArray readableArray) {
        ViewAtIndex[] viewAtIndexArr = new ViewAtIndex[readableArray.size()];
        for (int i3 = 0; i3 < readableArray.size(); i3++) {
            viewAtIndexArr[i3] = new ViewAtIndex(readableArray.getInt(i3), i3);
        }
        return constructManageChildrenErrorMessage(viewGroup, viewGroupManager, null, viewAtIndexArr, null);
    }

    private Set<Integer> getPendingDeletionsForTag(int i3) {
        if (this.mPendingDeletionsForTag == null) {
            this.mPendingDeletionsForTag = new HashMap<>();
        }
        if (!this.mPendingDeletionsForTag.containsKey(Integer.valueOf(i3))) {
            this.mPendingDeletionsForTag.put(Integer.valueOf(i3), new HashSet());
        }
        return this.mPendingDeletionsForTag.get(Integer.valueOf(i3));
    }

    private ThemedReactContext getReactContextForView(int i3) {
        View view = this.mTagsToViews.get(i3);
        if (view != null) {
            return (ThemedReactContext) view.getContext();
        }
        throw new JSApplicationIllegalArgumentException(B.b(i3, "Could not find view with tag "));
    }

    private void mapRectFromViewToWindowCoords(View view, RectF rectF) {
        Matrix matrix = view.getMatrix();
        if (!matrix.isIdentity()) {
            matrix.mapRect(rectF);
        }
        rectF.offset(view.getLeft(), view.getTop());
        Object parent = view.getParent();
        while (parent instanceof View) {
            View view2 = (View) parent;
            rectF.offset(-view2.getScrollX(), -view2.getScrollY());
            Matrix matrix2 = view2.getMatrix();
            if (!matrix2.isIdentity()) {
                matrix2.mapRect(rectF);
            }
            rectF.offset(view2.getLeft(), view2.getTop());
            parent = view2.getParent();
        }
    }

    public synchronized void addRootView(int i3, View view) {
        addRootViewGroup(i3, view);
    }

    public final synchronized void addRootViewGroup(int i3, View view) {
        try {
            if (this.DEBUG_MODE) {
                p252u2.a.d(TAG, "addRootViewGroup[%d]: %s", Integer.valueOf(i3), view != null ? view.toString() : "<null>");
            }
            if (view.getId() != -1) {
                p252u2.a.f(TAG, "Trying to add a root view with an explicit id (" + view.getId() + ") already set. React Native uses the id field to track react tags and will overwrite this field. If that is fine, explicitly overwrite the id field to View.NO_ID before calling addRootView.");
            }
            this.mTagsToViews.put(i3, view);
            this.mTagsToViewManagers.put(i3, this.mRootViewManager);
            this.mRootTags.put(i3, true);
            view.setId(i3);
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void clearJSResponder() {
        this.mJSResponderHandler.clearJSResponder();
    }

    public synchronized void clearLayoutAnimation() {
        this.mLayoutAnimator.reset();
    }

    public synchronized void configureLayoutAnimation(ReadableMap readableMap, Callback callback) {
        this.mLayoutAnimator.initializeFromConfig(readableMap, callback);
    }

    public synchronized void createView(ThemedReactContext themedReactContext, int i3, String value, ReactStylesDiffMap reactStylesDiffMap) {
        try {
            if (this.DEBUG_MODE) {
                p252u2.a.b(TAG, "createView[%d]: %s %s", Integer.valueOf(i3), value, reactStylesDiffMap != null ? reactStylesDiffMap.toString() : "<null>");
            }
            UiThreadUtil.assertOnUiThread();
            ArrayList arrayList = new ArrayList();
            arrayList.add("tag: " + String.valueOf(i3));
            h.g(value, "value");
            arrayList.add("className: " + value.toString());
            d.g("NativeViewHierarchyManager_createView".concat(""));
            try {
                ViewManager<?, ?> viewManager = this.mViewManagers.get(value);
                this.mTagsToViews.put(i3, viewManager.createView(i3, themedReactContext, reactStylesDiffMap, null, this.mJSResponderHandler));
                this.mTagsToViewManagers.put(i3, viewManager);
                Trace.endSection();
            } catch (Throwable th) {
                Trace.endSection();
                throw th;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Deprecated
    public synchronized void dispatchCommand(int i3, int i10, ReadableArray readableArray) {
        try {
            if (this.DEBUG_MODE) {
                p252u2.a.b(TAG, "dispatchCommand[%d]: %d %s", Integer.valueOf(i3), Integer.valueOf(i10), readableArray != null ? readableArray.toString() : "<null>");
            }
            UiThreadUtil.assertOnUiThread();
            View view = this.mTagsToViews.get(i3);
            if (view == null) {
                throw new RetryableMountingLayerException("Trying to send command to a non-existing view with tag [" + i3 + "] and command " + i10);
            }
            resolveViewManager(i3).receiveCommand(view, i10, readableArray);
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void dropView(View view) {
        try {
            if (this.DEBUG_MODE) {
                p252u2.a.c(TAG, "dropView[%d]", Integer.valueOf(view != null ? view.getId() : -1));
            }
            UiThreadUtil.assertOnUiThread();
            if (view == null) {
                return;
            }
            if (this.mTagsToViewManagers.get(view.getId()) == null) {
                return;
            }
            if (!this.mRootTags.get(view.getId())) {
                resolveViewManager(view.getId()).onDropViewInstance(view);
            }
            ViewManager viewManager = this.mTagsToViewManagers.get(view.getId());
            if ((view instanceof ViewGroup) && (viewManager instanceof ViewGroupManager)) {
                ViewGroup viewGroup = (ViewGroup) view;
                ViewGroupManager viewGroupManager = (ViewGroupManager) viewManager;
                for (int childCount = viewGroupManager.getChildCount(viewGroup) - 1; childCount >= 0; childCount--) {
                    View childAt = viewGroupManager.getChildAt(viewGroup, childCount);
                    if (childAt == null) {
                        p252u2.a.f(TAG, "Unable to drop null child view");
                    } else if (this.mTagsToViews.get(childAt.getId()) != null) {
                        dropView(childAt);
                    }
                }
                viewGroupManager.removeAllViews(viewGroup);
            }
            this.mTagsToViews.remove(view.getId());
            this.mTagsToViewManagers.remove(view.getId());
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized int findTargetTagForTouch(int i3, float f10, float f11) {
        View view;
        try {
            if (this.DEBUG_MODE) {
                p252u2.a.b(TAG, "findTargetTagForTouch[%d]: %f %f", Integer.valueOf(i3), Float.valueOf(f10), Float.valueOf(f11));
            }
            UiThreadUtil.assertOnUiThread();
            view = this.mTagsToViews.get(i3);
            if (view == null) {
                throw new JSApplicationIllegalArgumentException("Could not find view with tag " + i3);
            }
        } catch (Throwable th) {
            throw th;
        }
        return TouchTargetHelper.findTargetTagForTouch(f10, f11, (ViewGroup) view);
    }

    public synchronized long getInstanceHandle(int i3) {
        Long l3;
        View view = this.mTagsToViews.get(i3);
        if (view == null) {
            throw new IllegalViewOperationException("Unable to find view for tag: " + i3);
        }
        l3 = (Long) view.getTag(R.id.view_tag_instance_handle);
        if (l3 == null) {
            throw new IllegalViewOperationException("Unable to find instanceHandle for tag: " + i3);
        }
        return l3.longValue();
    }

    public synchronized int getRootViewNum() {
        return this.mRootTags.size();
    }

    public synchronized void manageChildren(int i3, int[] iArr, ViewAtIndex[] viewAtIndexArr, int[] iArr2) throws Throwable {
        Throwable th;
        final int i10;
        try {
            try {
                if (this.DEBUG_MODE) {
                    try {
                        String str = TAG;
                        String string = iArr != null ? iArr.toString() : "<null>";
                        String string2 = viewAtIndexArr != null ? viewAtIndexArr.toString() : "<null>";
                        String string3 = iArr2 != null ? iArr2.toString() : "<null>";
                        b bVar = p252u2.a.f37781a;
                        if (bVar.a(3)) {
                            bVar.getClass();
                            b.b(3, str, "createView[" + i3 + "]: " + string + " " + string2 + " " + string3);
                        }
                    } catch (Throwable th2) {
                        th = th2;
                    }
                }
                UiThreadUtil.assertOnUiThread();
                final Set<Integer> pendingDeletionsForTag = getPendingDeletionsForTag(i3);
                final ViewGroup viewGroup = (ViewGroup) this.mTagsToViews.get(i3);
                final ViewGroupManager viewGroupManager = (ViewGroupManager) resolveViewManager(i3);
                if (viewGroup == null) {
                    throw new IllegalViewOperationException("Trying to manageChildren view with tag " + i3 + " which doesn't exist\n detail: " + constructManageChildrenErrorMessage(viewGroup, viewGroupManager, iArr, viewAtIndexArr, iArr2));
                }
                int childCount = viewGroupManager.getChildCount(viewGroup);
                if (iArr != null) {
                    int length = iArr.length - 1;
                    while (length >= 0) {
                        int i11 = iArr[length];
                        if (i11 < 0) {
                            throw new IllegalViewOperationException("Trying to remove a negative view index:" + i11 + " view tag: " + i3 + "\n detail: " + constructManageChildrenErrorMessage(viewGroup, viewGroupManager, iArr, viewAtIndexArr, iArr2));
                        }
                        if (viewGroupManager.getChildAt(viewGroup, i11) == null) {
                            if (this.mRootTags.get(i3) && viewGroupManager.getChildCount(viewGroup) == 0) {
                                return;
                            }
                            throw new IllegalViewOperationException("Trying to remove a view index above child count " + i11 + " view tag: " + i3 + "\n detail: " + constructManageChildrenErrorMessage(viewGroup, viewGroupManager, iArr, viewAtIndexArr, iArr2));
                        }
                        if (i11 >= childCount) {
                            throw new IllegalViewOperationException("Trying to remove an out of order view index:" + i11 + " view tag: " + i3 + "\n detail: " + constructManageChildrenErrorMessage(viewGroup, viewGroupManager, iArr, viewAtIndexArr, iArr2));
                        }
                        View childAt = viewGroupManager.getChildAt(viewGroup, i11);
                        if (!this.mLayoutAnimationEnabled || !this.mLayoutAnimator.shouldAnimateLayout(childAt) || !arrayContains(iArr2, childAt.getId())) {
                            viewGroupManager.removeViewAt(viewGroup, i11);
                        }
                        length--;
                        childCount = i11;
                    }
                }
                if (iArr2 != null) {
                    int i12 = 0;
                    while (i12 < iArr2.length) {
                        int i13 = iArr2[i12];
                        final View view = this.mTagsToViews.get(i13);
                        if (view == null) {
                            throw new IllegalViewOperationException("Trying to destroy unknown view tag: " + i13 + "\n detail: " + constructManageChildrenErrorMessage(viewGroup, viewGroupManager, iArr, viewAtIndexArr, iArr2));
                        }
                        if (this.mLayoutAnimationEnabled && this.mLayoutAnimator.shouldAnimateLayout(view)) {
                            pendingDeletionsForTag.add(Integer.valueOf(i13));
                            i10 = i3;
                            this.mLayoutAnimator.deleteView(view, new LayoutAnimationListener() { // from class: com.facebook.react.uimanager.NativeViewHierarchyManager.1
                                @Override // com.facebook.react.uimanager.layoutanimation.LayoutAnimationListener
                                public void onAnimationEnd() {
                                    UiThreadUtil.assertOnUiThread();
                                    viewGroupManager.removeView(viewGroup, view);
                                    NativeViewHierarchyManager.this.dropView(view);
                                    pendingDeletionsForTag.remove(Integer.valueOf(view.getId()));
                                    if (pendingDeletionsForTag.isEmpty()) {
                                        NativeViewHierarchyManager.this.mPendingDeletionsForTag.remove(Integer.valueOf(i10));
                                    }
                                }
                            });
                        } else {
                            i10 = i3;
                            dropView(view);
                        }
                        i12++;
                        i3 = i10;
                    }
                }
                int i14 = i3;
                if (viewAtIndexArr != null) {
                    for (ViewAtIndex viewAtIndex : viewAtIndexArr) {
                        View view2 = this.mTagsToViews.get(viewAtIndex.mTag);
                        if (view2 == null) {
                            throw new IllegalViewOperationException("Trying to add unknown view tag: " + viewAtIndex.mTag + "\n detail: " + constructManageChildrenErrorMessage(viewGroup, viewGroupManager, iArr, viewAtIndexArr, iArr2));
                        }
                        int i15 = viewAtIndex.mIndex;
                        if (!pendingDeletionsForTag.isEmpty()) {
                            i15 = 0;
                            int i16 = 0;
                            while (i15 < viewGroup.getChildCount() && i16 != viewAtIndex.mIndex) {
                                if (!pendingDeletionsForTag.contains(Integer.valueOf(viewGroup.getChildAt(i15).getId()))) {
                                    i16++;
                                }
                                i15++;
                            }
                        }
                        viewGroupManager.addView(viewGroup, view2, i15);
                    }
                }
                if (pendingDeletionsForTag.isEmpty()) {
                    this.mPendingDeletionsForTag.remove(Integer.valueOf(i14));
                }
                return;
            } catch (Throwable th3) {
                th = th3;
                th = th;
            }
        } catch (Throwable th4) {
            th = th4;
            th = th;
        }
        throw th;
    }

    public synchronized void measure(int i3, int[] iArr) {
        try {
            if (this.DEBUG_MODE) {
                p252u2.a.c(TAG, "measure[%d]", Integer.valueOf(i3));
            }
            UiThreadUtil.assertOnUiThread();
            View view = this.mTagsToViews.get(i3);
            if (view == null) {
                throw new NoSuchNativeViewException("No native view for " + i3 + " currently exists");
            }
            View view2 = (View) RootViewUtil.getRootView(view);
            if (view2 == null) {
                throw new NoSuchNativeViewException("Native view " + i3 + " is no longer on screen");
            }
            computeBoundingBox(view2, iArr);
            int i10 = iArr[0];
            int i11 = iArr[1];
            computeBoundingBox(view, iArr);
            iArr[0] = iArr[0] - i10;
            iArr[1] = iArr[1] - i11;
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void measureInWindow(int i3, int[] iArr) {
        try {
            if (this.DEBUG_MODE) {
                p252u2.a.c(TAG, "measureInWindow[%d]", Integer.valueOf(i3));
            }
            UiThreadUtil.assertOnUiThread();
            View view = this.mTagsToViews.get(i3);
            if (view == null) {
                throw new NoSuchNativeViewException("No native view for " + i3 + " currently exists");
            }
            view.getLocationOnScreen(iArr);
            Rect rect = new Rect();
            view.getWindowVisibleDisplayFrame(rect);
            iArr[0] = iArr[0] - rect.left;
            iArr[1] = iArr[1] - rect.top;
            iArr[2] = view.getWidth();
            iArr[3] = view.getHeight();
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void removeRootView(int i3) {
        try {
            if (this.DEBUG_MODE) {
                p252u2.a.c(TAG, "removeRootView[%d]", Integer.valueOf(i3));
            }
            UiThreadUtil.assertOnUiThread();
            if (!this.mRootTags.get(i3)) {
                SoftAssertions.assertUnreachable("View with tag " + i3 + " is not registered as a root view");
            }
            View view = this.mTagsToViews.get(i3);
            dropView(view);
            this.mRootTags.delete(i3);
            if (view != null) {
                view.setId(-1);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized View resolveView(int i3) {
        View view;
        view = this.mTagsToViews.get(i3);
        if (view == null) {
            throw new IllegalViewOperationException("Trying to resolve view with tag " + i3 + " which doesn't exist");
        }
        return view;
    }

    public final synchronized ViewManager resolveViewManager(int i3) {
        ViewManager viewManager;
        viewManager = this.mTagsToViewManagers.get(i3);
        if (viewManager == null) {
            throw new IllegalViewOperationException("ViewManager for tag " + i3 + " could not be found.\n");
        }
        return viewManager;
    }

    public synchronized void sendAccessibilityEvent(int i3, int i10) {
        View view = this.mTagsToViews.get(i3);
        if (view == null) {
            throw new RetryableMountingLayerException("Could not find view with tag " + i3);
        }
        view.sendAccessibilityEvent(i10);
    }

    public synchronized void setChildren(int i3, ReadableArray readableArray) {
        try {
            if (this.DEBUG_MODE) {
                p252u2.a.d(TAG, "setChildren[%d]: %s", Integer.valueOf(i3), readableArray != null ? readableArray.toString() : "<null>");
            }
            UiThreadUtil.assertOnUiThread();
            ViewGroup viewGroup = (ViewGroup) this.mTagsToViews.get(i3);
            ViewGroupManager viewGroupManager = (ViewGroupManager) resolveViewManager(i3);
            for (int i10 = 0; i10 < readableArray.size(); i10++) {
                View view = this.mTagsToViews.get(readableArray.getInt(i10));
                if (view == null) {
                    throw new IllegalViewOperationException("Trying to add unknown view tag: " + readableArray.getInt(i10) + "\n detail: " + constructSetChildrenErrorMessage(viewGroup, viewGroupManager, readableArray));
                }
                viewGroupManager.addView(viewGroup, view, i10);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public synchronized void setJSResponder(int i3, int i10, boolean z10) {
        try {
            if (!z10) {
                this.mJSResponderHandler.setJSResponder(i10, null);
                return;
            }
            View view = this.mTagsToViews.get(i3);
            if (i10 != i3 && (view instanceof ViewParent)) {
                this.mJSResponderHandler.setJSResponder(i10, (ViewParent) view);
                return;
            }
            if (this.mRootTags.get(i3)) {
                SoftAssertions.assertUnreachable("Cannot block native responder on " + i3 + " that is a root view");
            }
            this.mJSResponderHandler.setJSResponder(i10, view.getParent());
        } catch (Throwable th) {
            throw th;
        }
    }

    public void setLayoutAnimationEnabled(boolean z10) {
        this.mLayoutAnimationEnabled = z10;
    }

    public synchronized void updateInstanceHandle(int i3, long j) {
        UiThreadUtil.assertOnUiThread();
        try {
            updateInstanceHandle(resolveView(i3), j);
        } catch (IllegalViewOperationException e10) {
            p252u2.a.g(TAG, "Unable to update properties for view tag " + i3, e10);
        }
    }

    @Deprecated
    public void updateLayout(int i3, int i10, int i11, int i12, int i13) throws Throwable {
        updateLayout(i3, i3, i10, i11, i12, i13, YogaDirection.INHERIT);
    }

    public synchronized void updateProperties(int i3, ReactStylesDiffMap reactStylesDiffMap) {
        try {
            if (this.DEBUG_MODE) {
                p252u2.a.d(TAG, "updateProperties[%d]: %s", Integer.valueOf(i3), reactStylesDiffMap.toString());
            }
            UiThreadUtil.assertOnUiThread();
            try {
                ViewManager viewManagerResolveViewManager = resolveViewManager(i3);
                View viewResolveView = resolveView(i3);
                if (reactStylesDiffMap != null) {
                    viewManagerResolveViewManager.updateProperties(viewResolveView, reactStylesDiffMap);
                }
            } catch (IllegalViewOperationException e10) {
                p252u2.a.g(TAG, "Unable to update properties for view tag " + i3, e10);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void updateViewExtraData(int i3, Object obj) {
        try {
            if (this.DEBUG_MODE) {
                p252u2.a.d(TAG, "updateViewExtraData[%d]: %s", Integer.valueOf(i3), obj.toString());
            }
            UiThreadUtil.assertOnUiThread();
            resolveViewManager(i3).updateExtraData(resolveView(i3), obj);
        } catch (Throwable th) {
            throw th;
        }
    }

    public NativeViewHierarchyManager(ViewManagerRegistry viewManagerRegistry, RootViewManager rootViewManager) {
        ReactBuildConfig reactBuildConfig = ReactBuildConfig.INSTANCE;
        this.DEBUG_MODE = false;
        this.mJSResponderHandler = new JSResponderHandler();
        this.mLayoutAnimator = new LayoutAnimationController();
        this.mBoundingBox = new RectF();
        this.mViewManagers = viewManagerRegistry;
        this.mTagsToViews = new SparseArray<>();
        this.mTagsToViewManagers = new SparseArray<>();
        this.mRootTags = new SparseBooleanArray();
        this.mRootViewManager = rootViewManager;
    }

    public synchronized void updateLayout(int i3, int i10, int i11, int i12, int i13, int i14, YogaDirection yogaDirection) throws Throwable {
        Throwable th;
        Throwable th2;
        try {
            try {
                if (this.DEBUG_MODE) {
                    try {
                        String str = TAG;
                        if (p252u2.a.f37781a.a(3)) {
                            p252u2.a.a(str, "updateLayout[" + i10 + "]->[" + i3 + "]: " + i11 + " " + i12 + " " + i13 + " " + i14);
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        throw th;
                    }
                }
                UiThreadUtil.assertOnUiThread();
                ArrayList arrayList = new ArrayList();
                arrayList.add("parentTag: " + String.valueOf(i3));
                arrayList.add("tag: " + String.valueOf(i10));
                d.g("NativeViewHierarchyManager_updateLayout".concat(""));
                try {
                    View viewResolveView = resolveView(i10);
                    viewResolveView.setLayoutDirection(LayoutDirectionUtil.toAndroidFromYoga(yogaDirection));
                    viewResolveView.measure(View.MeasureSpec.makeMeasureSpec(i13, Pow2.MAX_POW2), View.MeasureSpec.makeMeasureSpec(i14, Pow2.MAX_POW2));
                    ViewParent parent = viewResolveView.getParent();
                    if (parent instanceof RootView) {
                        try {
                            parent.requestLayout();
                        } catch (Throwable th4) {
                            th2 = th4;
                            Trace.endSection();
                            throw th2;
                        }
                    }
                    if (this.mRootTags.get(i3)) {
                        try {
                            updateLayout(viewResolveView, i11, i12, i13, i14);
                        } catch (Throwable th5) {
                            th = th5;
                            th2 = th;
                            Trace.endSection();
                            throw th2;
                        }
                    } else {
                        NativeModule nativeModule = (ViewManager) this.mTagsToViewManagers.get(i3);
                        if (!(nativeModule instanceof IViewManagerWithChildren)) {
                            throw new IllegalViewOperationException("Trying to use view with tag " + i3 + " as a parent, but its Manager doesn't implement IViewManagerWithChildren");
                        }
                        IViewManagerWithChildren iViewManagerWithChildren = (IViewManagerWithChildren) nativeModule;
                        if (iViewManagerWithChildren != null && !iViewManagerWithChildren.needsCustomLayoutForChildren()) {
                            updateLayout(viewResolveView, i11, i12, i13, i14);
                        }
                    }
                    Trace.endSection();
                } catch (Throwable th6) {
                    th = th6;
                }
            } catch (Throwable th7) {
                th = th7;
                th = th;
                throw th;
            }
        } catch (Throwable th8) {
            th = th8;
        }
    }

    private void updateInstanceHandle(View view, long j) {
        UiThreadUtil.assertOnUiThread();
        view.setTag(R.id.view_tag_instance_handle, Long.valueOf(j));
    }

    public synchronized void dispatchCommand(int i3, String str, ReadableArray readableArray) {
        try {
            if (this.DEBUG_MODE) {
                p252u2.a.b(TAG, "dispatchCommand[%d]: %s %s", Integer.valueOf(i3), str, readableArray != null ? readableArray.toString() : "<null>");
            }
            UiThreadUtil.assertOnUiThread();
            View view = this.mTagsToViews.get(i3);
            if (view != null) {
                resolveViewManager(i3).receiveCommand(view, str, readableArray);
            } else {
                throw new RetryableMountingLayerException("Trying to send command to a non-existing view with tag [" + i3 + "] and command " + str);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    private void updateLayout(View view, int i3, int i10, int i11, int i12) {
        if (this.mLayoutAnimationEnabled && this.mLayoutAnimator.shouldAnimateLayout(view)) {
            this.mLayoutAnimator.applyLayoutUpdate(view, i3, i10, i11, i12);
        } else {
            view.layout(i3, i10, i3 + i11, i10 + i12);
        }
    }
}

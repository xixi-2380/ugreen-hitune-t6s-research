package androidx.fragment.app;

import android.content.res.Resources;
import android.os.BadParcelableException;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Log;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.appcompat.widget.d1;
import androidx.core.view.AbstractC0872f0;
import androidx.fragment.app.strictmode.FragmentStrictMode$Flag;
import androidx.fragment.app.strictmode.WrongFragmentContainerViolation;
import androidx.fragment.app.strictmode.WrongNestedHierarchyViolation;
import androidx.p011lifecycle.Lifecycle$State;
import com.ugreen.iot.R;
import com.yalantis.ucrop.view.CropImageView;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class t0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final N f13097a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final u0 f13098b;
    public final H c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f13099d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f13100e = -1;

    public t0(N n6, u0 u0Var, H h10) {
        this.f13097a = n6;
        this.f13098b = u0Var;
        this.c = h10;
    }

    public final void a() {
        boolean zN = AbstractC0924k0.N(3);
        H h10 = this.c;
        if (zN) {
            Log.d("FragmentManager", "moveto ACTIVITY_CREATED: " + h10);
        }
        Bundle bundle = h10.mSavedFragmentState;
        Bundle bundle2 = bundle != null ? bundle.getBundle("savedInstanceState") : null;
        h10.performActivityCreated(bundle2);
        this.f13097a.a(h10, bundle2, false);
    }

    public final void b() {
        View view;
        View view2;
        H h10 = this.c;
        H hF = AbstractC0924k0.F(h10.mContainer);
        H parentFragment = h10.getParentFragment();
        if (hF != null && !hF.equals(parentFragment)) {
            int i3 = h10.mContainerId;
            A0.b bVar = A0.c.f45a;
            WrongNestedHierarchyViolation wrongNestedHierarchyViolation = new WrongNestedHierarchyViolation(h10, hF, i3);
            A0.c.c(wrongNestedHierarchyViolation);
            A0.b bVarA = A0.c.a(h10);
            if (bVarA.f43a.contains(FragmentStrictMode$Flag.DETECT_WRONG_NESTED_HIERARCHY) && A0.c.e(bVarA, h10.getClass(), WrongNestedHierarchyViolation.class)) {
                A0.c.b(bVarA, wrongNestedHierarchyViolation);
            }
        }
        ArrayList arrayList = this.f13098b.f13102a;
        ViewGroup viewGroup = h10.mContainer;
        int iIndexOfChild = -1;
        if (viewGroup != null) {
            int iIndexOf = arrayList.indexOf(h10);
            for (int i10 = iIndexOf - 1; i10 >= 0; i10--) {
                H h11 = (H) arrayList.get(i10);
                if (h11.mContainer == viewGroup && (view2 = h11.mView) != null) {
                    iIndexOfChild = viewGroup.indexOfChild(view2) + 1;
                }
            }
            while (true) {
                iIndexOf++;
                if (iIndexOf >= arrayList.size()) {
                    break;
                }
                H h12 = (H) arrayList.get(iIndexOf);
                if (h12.mContainer == viewGroup && (view = h12.mView) != null) {
                    iIndexOfChild = viewGroup.indexOfChild(view);
                    break;
                }
            }
        }
        h10.mContainer.addView(h10.mView, iIndexOfChild);
    }

    public final void c() {
        boolean zN = AbstractC0924k0.N(3);
        H h10 = this.c;
        if (zN) {
            Log.d("FragmentManager", "moveto ATTACHED: " + h10);
        }
        H h11 = h10.mTarget;
        t0 t0Var = null;
        u0 u0Var = this.f13098b;
        if (h11 != null) {
            t0 t0Var2 = (t0) u0Var.f13103b.get(h11.mWho);
            if (t0Var2 == null) {
                throw new IllegalStateException("Fragment " + h10 + " declared target fragment " + h10.mTarget + " that does not belong to this FragmentManager!");
            }
            h10.mTargetWho = h10.mTarget.mWho;
            h10.mTarget = null;
            t0Var = t0Var2;
        } else {
            String str = h10.mTargetWho;
            if (str != null && (t0Var = (t0) u0Var.f13103b.get(str)) == null) {
                StringBuilder sb2 = new StringBuilder("Fragment ");
                sb2.append(h10);
                sb2.append(" declared target fragment ");
                throw new IllegalStateException(d1.p(h10.mTargetWho, " that does not belong to this FragmentManager!", sb2));
            }
        }
        if (t0Var != null) {
            t0Var.k();
        }
        AbstractC0924k0 abstractC0924k0 = h10.mFragmentManager;
        h10.mHost = abstractC0924k0.x;
        h10.mParentFragment = abstractC0924k0.f13039z;
        N n6 = this.f13097a;
        n6.g(h10, false);
        h10.performAttach();
        n6.b(h10, false);
    }

    public final int d() {
        H h10 = this.c;
        if (h10.mFragmentManager == null) {
            return h10.mState;
        }
        int iMin = this.f13100e;
        int i3 = s0.f13095a[h10.mMaxState.ordinal()];
        if (i3 != 1) {
            if (i3 == 2) {
                iMin = Math.min(iMin, 5);
            } else if (i3 != 3) {
                iMin = i3 != 4 ? Math.min(iMin, -1) : Math.min(iMin, 0);
            } else {
                iMin = Math.min(iMin, 1);
            }
        }
        if (h10.mFromLayout) {
            if (h10.mInLayout) {
                iMin = Math.max(this.f13100e, 2);
                View view = h10.mView;
                if (view != null && view.getParent() == null) {
                    iMin = Math.min(iMin, 2);
                }
            } else {
                iMin = this.f13100e < 4 ? Math.min(iMin, h10.mState) : Math.min(iMin, 1);
            }
        }
        if (h10.mInDynamicContainer && h10.mContainer == null) {
            iMin = Math.min(iMin, 4);
        }
        if (!h10.mAdded) {
            iMin = Math.min(iMin, 1);
        }
        ViewGroup viewGroup = h10.mContainer;
        SpecialEffectsController$Operation$LifecycleImpact specialEffectsController$Operation$LifecycleImpact = null;
        if (viewGroup != null) {
            C0933q c0933qJ = C0933q.j(viewGroup, h10.getParentFragmentManager());
            J0 j0G = c0933qJ.g(h10);
            SpecialEffectsController$Operation$LifecycleImpact specialEffectsController$Operation$LifecycleImpact2 = j0G != null ? j0G.f12925b : null;
            J0 j0H = c0933qJ.h(h10);
            specialEffectsController$Operation$LifecycleImpact = j0H != null ? j0H.f12925b : null;
            int i10 = specialEffectsController$Operation$LifecycleImpact2 == null ? -1 : N0.f12939a[specialEffectsController$Operation$LifecycleImpact2.ordinal()];
            if (i10 != -1 && i10 != 1) {
                specialEffectsController$Operation$LifecycleImpact = specialEffectsController$Operation$LifecycleImpact2;
            }
        }
        if (specialEffectsController$Operation$LifecycleImpact == SpecialEffectsController$Operation$LifecycleImpact.ADDING) {
            iMin = Math.min(iMin, 6);
        } else if (specialEffectsController$Operation$LifecycleImpact == SpecialEffectsController$Operation$LifecycleImpact.REMOVING) {
            iMin = Math.max(iMin, 3);
        } else if (h10.mRemoving) {
            iMin = h10.isInBackStack() ? Math.min(iMin, 1) : Math.min(iMin, -1);
        }
        if (h10.mDeferStart && h10.mState < 5) {
            iMin = Math.min(iMin, 4);
        }
        if (h10.mTransitioning) {
            iMin = Math.max(iMin, 3);
        }
        if (AbstractC0924k0.N(2)) {
            Log.v("FragmentManager", "computeExpectedState() of " + iMin + " for " + h10);
        }
        return iMin;
    }

    public final void e() {
        boolean zN = AbstractC0924k0.N(3);
        H h10 = this.c;
        if (zN) {
            Log.d("FragmentManager", "moveto CREATED: " + h10);
        }
        Bundle bundle = h10.mSavedFragmentState;
        Bundle bundle2 = bundle != null ? bundle.getBundle("savedInstanceState") : null;
        if (h10.mIsCreated) {
            h10.mState = 1;
            h10.restoreChildFragmentState();
        } else {
            N n6 = this.f13097a;
            n6.h(h10, bundle2, false);
            h10.performCreate(bundle2);
            n6.c(h10, bundle2, false);
        }
    }

    public final void f() {
        String resourceName;
        H h10 = this.c;
        if (h10.mFromLayout) {
            return;
        }
        if (AbstractC0924k0.N(3)) {
            Log.d("FragmentManager", "moveto CREATE_VIEW: " + h10);
        }
        Bundle bundle = h10.mSavedFragmentState;
        ViewGroup viewGroup = null;
        Bundle bundle2 = bundle != null ? bundle.getBundle("savedInstanceState") : null;
        LayoutInflater layoutInflaterPerformGetLayoutInflater = h10.performGetLayoutInflater(bundle2);
        ViewGroup viewGroup2 = h10.mContainer;
        if (viewGroup2 != null) {
            viewGroup = viewGroup2;
        } else {
            int i3 = h10.mContainerId;
            if (i3 != 0) {
                if (i3 == -1) {
                    throw new IllegalArgumentException(androidx.compose.foundation.text.o.l("Cannot create fragment ", h10, " for a container view with no id"));
                }
                viewGroup = (ViewGroup) h10.mFragmentManager.f13038y.b(i3);
                if (viewGroup == null) {
                    if (!h10.mRestored && !h10.mInDynamicContainer) {
                        try {
                            resourceName = h10.getResources().getResourceName(h10.mContainerId);
                        } catch (Resources.NotFoundException unused) {
                            resourceName = "unknown";
                        }
                        throw new IllegalArgumentException("No view found for id 0x" + Integer.toHexString(h10.mContainerId) + " (" + resourceName + ") for fragment " + h10);
                    }
                } else if (!(viewGroup instanceof FragmentContainerView)) {
                    A0.b bVar = A0.c.f45a;
                    WrongFragmentContainerViolation wrongFragmentContainerViolation = new WrongFragmentContainerViolation(h10, viewGroup);
                    A0.c.c(wrongFragmentContainerViolation);
                    A0.b bVarA = A0.c.a(h10);
                    if (bVarA.f43a.contains(FragmentStrictMode$Flag.DETECT_WRONG_FRAGMENT_CONTAINER) && A0.c.e(bVarA, h10.getClass(), WrongFragmentContainerViolation.class)) {
                        A0.c.b(bVarA, wrongFragmentContainerViolation);
                    }
                }
            }
        }
        h10.mContainer = viewGroup;
        h10.performCreateView(layoutInflaterPerformGetLayoutInflater, viewGroup, bundle2);
        if (h10.mView != null) {
            if (AbstractC0924k0.N(3)) {
                Log.d("FragmentManager", "moveto VIEW_CREATED: " + h10);
            }
            h10.mView.setSaveFromParentEnabled(false);
            h10.mView.setTag(R.id.fragment_container_view_tag, h10);
            if (viewGroup != null) {
                b();
            }
            if (h10.mHidden) {
                h10.mView.setVisibility(8);
            }
            if (h10.mView.isAttachedToWindow()) {
                View view = h10.mView;
                WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
                androidx.core.view.U.c(view);
            } else {
                View view2 = h10.mView;
                view2.addOnAttachStateChangeListener(new r0(view2));
            }
            h10.performViewCreated();
            this.f13097a.m(h10, h10.mView, bundle2, false);
            int visibility = h10.mView.getVisibility();
            h10.setPostOnViewCreatedAlpha(h10.mView.getAlpha());
            if (h10.mContainer != null && visibility == 0) {
                View viewFindFocus = h10.mView.findFocus();
                if (viewFindFocus != null) {
                    h10.setFocusedView(viewFindFocus);
                    if (AbstractC0924k0.N(2)) {
                        Log.v("FragmentManager", "requestFocus: Saved focused view " + viewFindFocus + " for Fragment " + h10);
                    }
                }
                h10.mView.setAlpha(CropImageView.DEFAULT_ASPECT_RATIO);
            }
        }
        h10.mState = 2;
    }

    public final void g() {
        H hB;
        boolean zN = AbstractC0924k0.N(3);
        H h10 = this.c;
        if (zN) {
            Log.d("FragmentManager", "movefrom CREATED: " + h10);
        }
        boolean zIsChangingConfigurations = true;
        boolean z10 = h10.mRemoving && !h10.isInBackStack();
        u0 u0Var = this.f13098b;
        if (z10 && !h10.mBeingSaved) {
            u0Var.i(h10.mWho, null);
        }
        if (!z10) {
            C0930n0 c0930n0 = u0Var.f13104d;
            if (!((c0930n0.f13054b.containsKey(h10.mWho) && c0930n0.f13056e) ? c0930n0.f13057f : true)) {
                String str = h10.mTargetWho;
                if (str != null && (hB = u0Var.b(str)) != null && hB.mRetainInstance) {
                    h10.mTarget = hB;
                }
                h10.mState = 0;
                return;
            }
        }
        S s10 = h10.mHost;
        if (s10 instanceof androidx.p011lifecycle.o0) {
            zIsChangingConfigurations = u0Var.f13104d.f13057f;
        } else {
            M m2 = s10.f12946b;
            if (m2 != null) {
                zIsChangingConfigurations = true ^ m2.isChangingConfigurations();
            }
        }
        if ((z10 && !h10.mBeingSaved) || zIsChangingConfigurations) {
            u0Var.f13104d.j(h10, false);
        }
        h10.performDestroy();
        this.f13097a.d(h10, false);
        for (t0 t0Var : u0Var.d()) {
            if (t0Var != null) {
                H h11 = t0Var.c;
                if (h10.mWho.equals(h11.mTargetWho)) {
                    h11.mTarget = h10;
                    h11.mTargetWho = null;
                }
            }
        }
        String str2 = h10.mTargetWho;
        if (str2 != null) {
            h10.mTarget = u0Var.b(str2);
        }
        u0Var.h(this);
    }

    public final void h() {
        View view;
        boolean zN = AbstractC0924k0.N(3);
        H h10 = this.c;
        if (zN) {
            Log.d("FragmentManager", "movefrom CREATE_VIEW: " + h10);
        }
        ViewGroup viewGroup = h10.mContainer;
        if (viewGroup != null && (view = h10.mView) != null) {
            viewGroup.removeView(view);
        }
        h10.performDestroyView();
        this.f13097a.n(h10, false);
        h10.mContainer = null;
        h10.mView = null;
        h10.mViewLifecycleOwner = null;
        h10.mViewLifecycleOwnerLiveData.h(null);
        h10.mInLayout = false;
    }

    public final void i() {
        boolean zN = AbstractC0924k0.N(3);
        H h10 = this.c;
        if (zN) {
            Log.d("FragmentManager", "movefrom ATTACHED: " + h10);
        }
        h10.performDetach();
        this.f13097a.e(h10, false);
        h10.mState = -1;
        h10.mHost = null;
        h10.mParentFragment = null;
        h10.mFragmentManager = null;
        if (!h10.mRemoving || h10.isInBackStack()) {
            C0930n0 c0930n0 = this.f13098b.f13104d;
            if (!((c0930n0.f13054b.containsKey(h10.mWho) && c0930n0.f13056e) ? c0930n0.f13057f : true)) {
                return;
            }
        }
        if (AbstractC0924k0.N(3)) {
            Log.d("FragmentManager", "initState called for fragment: " + h10);
        }
        h10.initState();
    }

    public final void j() {
        H h10 = this.c;
        if (h10.mFromLayout && h10.mInLayout && !h10.mPerformedCreateView) {
            if (AbstractC0924k0.N(3)) {
                Log.d("FragmentManager", "moveto CREATE_VIEW: " + h10);
            }
            Bundle bundle = h10.mSavedFragmentState;
            Bundle bundle2 = bundle != null ? bundle.getBundle("savedInstanceState") : null;
            h10.performCreateView(h10.performGetLayoutInflater(bundle2), null, bundle2);
            View view = h10.mView;
            if (view != null) {
                view.setSaveFromParentEnabled(false);
                h10.mView.setTag(R.id.fragment_container_view_tag, h10);
                if (h10.mHidden) {
                    h10.mView.setVisibility(8);
                }
                h10.performViewCreated();
                this.f13097a.m(h10, h10.mView, bundle2, false);
                h10.mState = 2;
            }
        }
    }

    public final void k() {
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        ViewGroup viewGroup3;
        boolean z10 = this.f13099d;
        H h10 = this.c;
        if (z10) {
            if (AbstractC0924k0.N(2)) {
                Log.v("FragmentManager", "Ignoring re-entrant call to moveToExpectedState() for " + h10);
                return;
            }
            return;
        }
        try {
            this.f13099d = true;
            boolean z11 = false;
            while (true) {
                int iD = d();
                int i3 = h10.mState;
                u0 u0Var = this.f13098b;
                if (iD == i3) {
                    if (!z11 && i3 == -1 && h10.mRemoving && !h10.isInBackStack() && !h10.mBeingSaved) {
                        if (AbstractC0924k0.N(3)) {
                            Log.d("FragmentManager", "Cleaning up state of never attached fragment: " + h10);
                        }
                        u0Var.f13104d.j(h10, true);
                        u0Var.h(this);
                        if (AbstractC0924k0.N(3)) {
                            Log.d("FragmentManager", "initState called for fragment: " + h10);
                        }
                        h10.initState();
                    }
                    if (h10.mHiddenChanged) {
                        if (h10.mView != null && (viewGroup = h10.mContainer) != null) {
                            C0933q c0933qJ = C0933q.j(viewGroup, h10.getParentFragmentManager());
                            if (h10.mHidden) {
                                if (AbstractC0924k0.N(2)) {
                                    Log.v("FragmentManager", "SpecialEffectsController: Enqueuing hide operation for fragment " + h10);
                                }
                                c0933qJ.d(SpecialEffectsController$Operation$State.GONE, SpecialEffectsController$Operation$LifecycleImpact.NONE, this);
                            } else {
                                if (AbstractC0924k0.N(2)) {
                                    Log.v("FragmentManager", "SpecialEffectsController: Enqueuing show operation for fragment " + h10);
                                }
                                c0933qJ.d(SpecialEffectsController$Operation$State.VISIBLE, SpecialEffectsController$Operation$LifecycleImpact.NONE, this);
                            }
                        }
                        AbstractC0924k0 abstractC0924k0 = h10.mFragmentManager;
                        if (abstractC0924k0 != null && h10.mAdded && AbstractC0924k0.O(h10)) {
                            abstractC0924k0.f13009H = true;
                        }
                        h10.mHiddenChanged = false;
                        h10.onHiddenChanged(h10.mHidden);
                        h10.mChildFragmentManager.o();
                    }
                    return;
                }
                N n6 = this.f13097a;
                if (iD <= i3) {
                    switch (i3 - 1) {
                        case -1:
                            i();
                            break;
                        case 0:
                            if (h10.mBeingSaved) {
                                if (((Bundle) u0Var.c.get(h10.mWho)) == null) {
                                    u0Var.i(h10.mWho, n());
                                }
                            }
                            g();
                            break;
                        case 1:
                            h();
                            h10.mState = 1;
                            break;
                        case 2:
                            h10.mInLayout = false;
                            h10.mState = 2;
                            break;
                        case 3:
                            if (AbstractC0924k0.N(3)) {
                                Log.d("FragmentManager", "movefrom ACTIVITY_CREATED: " + h10);
                            }
                            if (h10.mBeingSaved) {
                                u0Var.i(h10.mWho, n());
                            } else if (h10.mView != null && h10.mSavedViewState == null) {
                                o();
                            }
                            if (h10.mView != null && (viewGroup2 = h10.mContainer) != null) {
                                C0933q c0933qJ2 = C0933q.j(viewGroup2, h10.getParentFragmentManager());
                                if (AbstractC0924k0.N(2)) {
                                    Log.v("FragmentManager", "SpecialEffectsController: Enqueuing remove operation for fragment " + h10);
                                }
                                c0933qJ2.d(SpecialEffectsController$Operation$State.REMOVED, SpecialEffectsController$Operation$LifecycleImpact.REMOVING, this);
                            }
                            h10.mState = 3;
                            break;
                        case 4:
                            if (AbstractC0924k0.N(3)) {
                                Log.d("FragmentManager", "movefrom STARTED: " + h10);
                            }
                            h10.performStop();
                            n6.l(h10, false);
                            break;
                        case 5:
                            h10.mState = 5;
                            break;
                        case 6:
                            if (AbstractC0924k0.N(3)) {
                                Log.d("FragmentManager", "movefrom RESUMED: " + h10);
                            }
                            h10.performPause();
                            n6.f(h10, false);
                            break;
                    }
                } else {
                    switch (i3 + 1) {
                        case 0:
                            c();
                            break;
                        case 1:
                            e();
                            break;
                        case 2:
                            j();
                            f();
                            break;
                        case 3:
                            a();
                            break;
                        case 4:
                            if (h10.mView != null && (viewGroup3 = h10.mContainer) != null) {
                                C0933q c0933qJ3 = C0933q.j(viewGroup3, h10.getParentFragmentManager());
                                SpecialEffectsController$Operation$State finalState = SpecialEffectsController$Operation$State.from(h10.mView.getVisibility());
                                kotlin.jvm.internal.h.g(finalState, "finalState");
                                if (AbstractC0924k0.N(2)) {
                                    Log.v("FragmentManager", "SpecialEffectsController: Enqueuing add operation for fragment " + h10);
                                }
                                c0933qJ3.d(finalState, SpecialEffectsController$Operation$LifecycleImpact.ADDING, this);
                            }
                            h10.mState = 4;
                            break;
                        case 5:
                            if (AbstractC0924k0.N(3)) {
                                Log.d("FragmentManager", "moveto STARTED: " + h10);
                            }
                            h10.performStart();
                            n6.k(h10, false);
                            break;
                        case 6:
                            h10.mState = 6;
                            break;
                        case 7:
                            m();
                            break;
                    }
                }
                z11 = true;
            }
        } finally {
            this.f13099d = false;
        }
    }

    public final void l(ClassLoader classLoader) {
        H h10 = this.c;
        Bundle bundle = h10.mSavedFragmentState;
        if (bundle == null) {
            return;
        }
        bundle.setClassLoader(classLoader);
        if (h10.mSavedFragmentState.getBundle("savedInstanceState") == null) {
            h10.mSavedFragmentState.putBundle("savedInstanceState", new Bundle());
        }
        try {
            h10.mSavedViewState = h10.mSavedFragmentState.getSparseParcelableArray("viewState");
            h10.mSavedViewRegistryState = h10.mSavedFragmentState.getBundle("viewRegistryState");
            q0 q0Var = (q0) h10.mSavedFragmentState.getParcelable("state");
            if (q0Var != null) {
                h10.mTargetWho = q0Var.f13088m;
                h10.mTargetRequestCode = q0Var.f13089n;
                Boolean bool = h10.mSavedUserVisibleHint;
                if (bool != null) {
                    h10.mUserVisibleHint = bool.booleanValue();
                    h10.mSavedUserVisibleHint = null;
                } else {
                    h10.mUserVisibleHint = q0Var.f13090o;
                }
            }
            if (h10.mUserVisibleHint) {
                return;
            }
            h10.mDeferStart = true;
        } catch (BadParcelableException e10) {
            throw new IllegalStateException("Failed to restore view hierarchy state for fragment " + h10, e10);
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x003c  */
    /* JADX WARN: Code duplicated, block: B:18:0x004d  */
    /* JADX WARN: Code duplicated, block: B:19:0x0050  */
    public final void m() {
        boolean zRequestFocus;
        String str;
        boolean zN = AbstractC0924k0.N(3);
        H h10 = this.c;
        if (zN) {
            Log.d("FragmentManager", "moveto RESUMED: " + h10);
        }
        View focusedView = h10.getFocusedView();
        if (focusedView != null) {
            if (focusedView == h10.mView) {
                zRequestFocus = focusedView.requestFocus();
                if (AbstractC0924k0.N(2)) {
                    StringBuilder sb2 = new StringBuilder("requestFocus: Restoring focused view ");
                    sb2.append(focusedView);
                    sb2.append(" ");
                    if (zRequestFocus) {
                        str = "succeeded";
                    } else {
                        str = "failed";
                    }
                    sb2.append(str);
                    sb2.append(" on Fragment ");
                    sb2.append(h10);
                    sb2.append(" resulting in focused view ");
                    sb2.append(h10.mView.findFocus());
                    Log.v("FragmentManager", sb2.toString());
                }
            } else {
                ViewParent parent = focusedView.getParent();
                while (true) {
                    if (parent != null) {
                        if (parent == h10.mView) {
                            break;
                        } else {
                            parent = parent.getParent();
                        }
                    }
                }
                zRequestFocus = focusedView.requestFocus();
                if (AbstractC0924k0.N(2)) {
                    StringBuilder sb3 = new StringBuilder("requestFocus: Restoring focused view ");
                    sb3.append(focusedView);
                    sb3.append(" ");
                    if (zRequestFocus) {
                        str = "succeeded";
                    } else {
                        str = "failed";
                    }
                    sb3.append(str);
                    sb3.append(" on Fragment ");
                    sb3.append(h10);
                    sb3.append(" resulting in focused view ");
                    sb3.append(h10.mView.findFocus());
                    Log.v("FragmentManager", sb3.toString());
                }
            }
        }
        h10.setFocusedView(null);
        h10.performResume();
        this.f13097a.i(h10, false);
        this.f13098b.i(h10.mWho, null);
        h10.mSavedFragmentState = null;
        h10.mSavedViewState = null;
        h10.mSavedViewRegistryState = null;
    }

    public final Bundle n() {
        Bundle bundle;
        Bundle bundle2 = new Bundle();
        H h10 = this.c;
        if (h10.mState == -1 && (bundle = h10.mSavedFragmentState) != null) {
            bundle2.putAll(bundle);
        }
        bundle2.putParcelable("state", new q0(h10));
        if (h10.mState > 0) {
            Bundle bundle3 = new Bundle();
            h10.performSaveInstanceState(bundle3);
            if (!bundle3.isEmpty()) {
                bundle2.putBundle("savedInstanceState", bundle3);
            }
            this.f13097a.j(h10, bundle3, false);
            Bundle bundle4 = new Bundle();
            h10.mSavedStateRegistryController.c(bundle4);
            if (!bundle4.isEmpty()) {
                bundle2.putBundle("registryState", bundle4);
            }
            Bundle bundleB0 = h10.mChildFragmentManager.b0();
            if (!bundleB0.isEmpty()) {
                bundle2.putBundle("childFragmentManager", bundleB0);
            }
            if (h10.mView != null) {
                o();
            }
            SparseArray<Parcelable> sparseArray = h10.mSavedViewState;
            if (sparseArray != null) {
                bundle2.putSparseParcelableArray("viewState", sparseArray);
            }
            Bundle bundle5 = h10.mSavedViewRegistryState;
            if (bundle5 != null) {
                bundle2.putBundle("viewRegistryState", bundle5);
            }
        }
        Bundle bundle6 = h10.mArguments;
        if (bundle6 != null) {
            bundle2.putBundle("arguments", bundle6);
        }
        return bundle2;
    }

    public final void o() {
        H h10 = this.c;
        if (h10.mView == null) {
            return;
        }
        if (AbstractC0924k0.N(2)) {
            Log.v("FragmentManager", "Saving view state for fragment " + h10 + " with view " + h10.mView);
        }
        SparseArray<Parcelable> sparseArray = new SparseArray<>();
        h10.mView.saveHierarchyState(sparseArray);
        if (sparseArray.size() > 0) {
            h10.mSavedViewState = sparseArray;
        }
        Bundle bundle = new Bundle();
        h10.mViewLifecycleOwner.f12908f.c(bundle);
        if (bundle.isEmpty()) {
            return;
        }
        h10.mSavedViewRegistryState = bundle;
    }

    public t0(N n6, u0 u0Var, ClassLoader classLoader, C0904a0 c0904a0, Bundle bundle) {
        this.f13097a = n6;
        this.f13098b = u0Var;
        q0 q0Var = (q0) bundle.getParcelable("state");
        H hA = c0904a0.a(q0Var.f13079a);
        hA.mWho = q0Var.f13080b;
        hA.mFromLayout = q0Var.c;
        hA.mInDynamicContainer = q0Var.f13081d;
        hA.mRestored = true;
        hA.mFragmentId = q0Var.f13082e;
        hA.mContainerId = q0Var.f13083f;
        hA.mTag = q0Var.f13084g;
        hA.mRetainInstance = q0Var.f13085h;
        hA.mRemoving = q0Var.f13086i;
        hA.mDetached = q0Var.j;
        hA.mHidden = q0Var.k;
        hA.mMaxState = Lifecycle$State.values()[q0Var.f13087l];
        hA.mTargetWho = q0Var.f13088m;
        hA.mTargetRequestCode = q0Var.f13089n;
        hA.mUserVisibleHint = q0Var.f13090o;
        this.c = hA;
        hA.mSavedFragmentState = bundle;
        Bundle bundle2 = bundle.getBundle("arguments");
        if (bundle2 != null) {
            bundle2.setClassLoader(classLoader);
        }
        hA.setArguments(bundle2);
        if (AbstractC0924k0.N(2)) {
            Log.v("FragmentManager", "Instantiated fragment " + hA);
        }
    }

    public t0(N n6, u0 u0Var, H h10, Bundle bundle) {
        this.f13097a = n6;
        this.f13098b = u0Var;
        this.c = h10;
        h10.mSavedViewState = null;
        h10.mSavedViewRegistryState = null;
        h10.mBackStackNesting = 0;
        h10.mInLayout = false;
        h10.mAdded = false;
        H h11 = h10.mTarget;
        h10.mTargetWho = h11 != null ? h11.mWho : null;
        h10.mTarget = null;
        h10.mSavedFragmentState = bundle;
        h10.mArguments = bundle.getBundle("arguments");
    }
}

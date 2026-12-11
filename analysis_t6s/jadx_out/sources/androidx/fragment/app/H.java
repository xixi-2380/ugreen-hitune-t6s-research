package androidx.fragment.app;

import android.animation.Animator;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.Application;
import android.content.ComponentCallbacks;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.IntentSender;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import androidx.appcompat.widget.d1;
import androidx.fragment.app.strictmode.FragmentStrictMode$Flag;
import androidx.fragment.app.strictmode.GetRetainInstanceUsageViolation;
import androidx.fragment.app.strictmode.GetTargetFragmentRequestCodeUsageViolation;
import androidx.fragment.app.strictmode.GetTargetFragmentUsageViolation;
import androidx.fragment.app.strictmode.SetRetainInstanceUsageViolation;
import androidx.fragment.app.strictmode.SetTargetFragmentUsageViolation;
import androidx.fragment.app.strictmode.SetUserVisibleHintViolation;
import androidx.p011lifecycle.AbstractC0960s;
import androidx.p011lifecycle.InterfaceC0956n;
import androidx.p011lifecycle.Lifecycle$Event;
import androidx.p011lifecycle.Lifecycle$State;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class H implements ComponentCallbacks, View.OnCreateContextMenuListener, androidx.p011lifecycle.C, androidx.p011lifecycle.o0, InterfaceC0956n, androidx.p012savedstate.h {
    static final int ACTIVITY_CREATED = 4;
    static final int ATTACHED = 0;
    static final int AWAITING_ENTER_EFFECTS = 6;
    static final int AWAITING_EXIT_EFFECTS = 3;
    static final int CREATED = 1;
    static final int INITIALIZING = -1;
    static final int RESUMED = 7;
    static final int STARTED = 5;
    static final Object USE_DEFAULT_TRANSITION = new Object();
    static final int VIEW_CREATED = 2;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f12915a = 0;
    boolean mAdded;
    E mAnimationInfo;
    Bundle mArguments;
    int mBackStackNesting;
    boolean mBeingSaved;
    private boolean mCalled;
    AbstractC0924k0 mChildFragmentManager;
    ViewGroup mContainer;
    int mContainerId;
    private int mContentLayoutId;
    androidx.p011lifecycle.k0 mDefaultFactory;
    boolean mDeferStart;
    boolean mDetached;
    int mFragmentId;
    AbstractC0924k0 mFragmentManager;
    boolean mFromLayout;
    boolean mHasMenu;
    boolean mHidden;
    boolean mHiddenChanged;
    S mHost;
    boolean mInDynamicContainer;
    boolean mInLayout;
    boolean mIsCreated;
    private Boolean mIsPrimaryNavigationFragment;
    LayoutInflater mLayoutInflater;
    androidx.p011lifecycle.E mLifecycleRegistry;
    Lifecycle$State mMaxState;
    boolean mMenuVisible;
    private final AtomicInteger mNextLocalRequestCode;
    private final ArrayList<F> mOnPreAttachedListeners;
    H mParentFragment;
    boolean mPerformedCreateView;
    Runnable mPostponedDurationRunnable;
    Handler mPostponedHandler;
    public String mPreviousWho;
    boolean mRemoving;
    boolean mRestored;
    boolean mRetainInstance;
    boolean mRetainInstanceChangedWhileDetached;
    Bundle mSavedFragmentState;
    private final F mSavedStateAttachListener;
    androidx.p012savedstate.g mSavedStateRegistryController;
    Boolean mSavedUserVisibleHint;
    Bundle mSavedViewRegistryState;
    SparseArray<Parcelable> mSavedViewState;
    int mState;
    String mTag;
    H mTarget;
    int mTargetRequestCode;
    String mTargetWho;
    boolean mTransitioning;
    boolean mUserVisibleHint;
    View mView;
    F0 mViewLifecycleOwner;
    androidx.p011lifecycle.N mViewLifecycleOwnerLiveData;
    String mWho;

    public H() {
        this.mState = -1;
        this.mWho = UUID.randomUUID().toString();
        this.mTargetWho = null;
        this.mIsPrimaryNavigationFragment = null;
        this.mChildFragmentManager = new C0926l0();
        this.mMenuVisible = true;
        this.mUserVisibleHint = true;
        this.mPostponedDurationRunnable = new RunnableC0940y(0, this);
        this.mMaxState = Lifecycle$State.RESUMED;
        this.mViewLifecycleOwnerLiveData = new androidx.p011lifecycle.N();
        this.mNextLocalRequestCode = new AtomicInteger();
        this.mOnPreAttachedListeners = new ArrayList<>();
        this.mSavedStateAttachListener = new C0941z(this);
        g();
    }

    @Deprecated
    public static H instantiate(Context context, String str) {
        return instantiate(context, str, null);
    }

    public final E c() {
        if (this.mAnimationInfo == null) {
            E e10 = new E();
            e10.f12895i = null;
            Object obj = USE_DEFAULT_TRANSITION;
            e10.j = obj;
            e10.k = null;
            e10.f12896l = obj;
            e10.f12897m = null;
            e10.f12898n = obj;
            e10.f12901q = 1.0f;
            e10.f12902r = null;
            this.mAnimationInfo = e10;
        }
        return this.mAnimationInfo;
    }

    public void callStartTransitionListener(boolean z10) {
        ViewGroup viewGroup;
        AbstractC0924k0 abstractC0924k0;
        E e10 = this.mAnimationInfo;
        if (e10 != null) {
            e10.f12903s = false;
        }
        if (this.mView == null || (viewGroup = this.mContainer) == null || (abstractC0924k0 = this.mFragmentManager) == null) {
            return;
        }
        C0933q c0933qJ = C0933q.j(viewGroup, abstractC0924k0);
        c0933qJ.l();
        if (z10) {
            this.mHost.c.post(new r(c0933qJ, 1));
        } else {
            c0933qJ.e();
        }
        Handler handler = this.mPostponedHandler;
        if (handler != null) {
            handler.removeCallbacks(this.mPostponedDurationRunnable);
            this.mPostponedHandler = null;
        }
    }

    public P createFragmentContainer() {
        return new A(this);
    }

    public final int d() {
        Lifecycle$State lifecycle$State = this.mMaxState;
        return (lifecycle$State == Lifecycle$State.INITIALIZED || this.mParentFragment == null) ? lifecycle$State.ordinal() : Math.min(lifecycle$State.ordinal(), this.mParentFragment.d());
    }

    public void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        printWriter.print(str);
        printWriter.print("mFragmentId=#");
        printWriter.print(Integer.toHexString(this.mFragmentId));
        printWriter.print(" mContainerId=#");
        printWriter.print(Integer.toHexString(this.mContainerId));
        printWriter.print(" mTag=");
        printWriter.println(this.mTag);
        printWriter.print(str);
        printWriter.print("mState=");
        printWriter.print(this.mState);
        printWriter.print(" mWho=");
        printWriter.print(this.mWho);
        printWriter.print(" mBackStackNesting=");
        printWriter.println(this.mBackStackNesting);
        printWriter.print(str);
        printWriter.print("mAdded=");
        printWriter.print(this.mAdded);
        printWriter.print(" mRemoving=");
        printWriter.print(this.mRemoving);
        printWriter.print(" mFromLayout=");
        printWriter.print(this.mFromLayout);
        printWriter.print(" mInLayout=");
        printWriter.println(this.mInLayout);
        printWriter.print(str);
        printWriter.print("mHidden=");
        printWriter.print(this.mHidden);
        printWriter.print(" mDetached=");
        printWriter.print(this.mDetached);
        printWriter.print(" mMenuVisible=");
        printWriter.print(this.mMenuVisible);
        printWriter.print(" mHasMenu=");
        printWriter.println(this.mHasMenu);
        printWriter.print(str);
        printWriter.print("mRetainInstance=");
        printWriter.print(this.mRetainInstance);
        printWriter.print(" mUserVisibleHint=");
        printWriter.println(this.mUserVisibleHint);
        if (this.mFragmentManager != null) {
            printWriter.print(str);
            printWriter.print("mFragmentManager=");
            printWriter.println(this.mFragmentManager);
        }
        if (this.mHost != null) {
            printWriter.print(str);
            printWriter.print("mHost=");
            printWriter.println(this.mHost);
        }
        if (this.mParentFragment != null) {
            printWriter.print(str);
            printWriter.print("mParentFragment=");
            printWriter.println(this.mParentFragment);
        }
        if (this.mArguments != null) {
            printWriter.print(str);
            printWriter.print("mArguments=");
            printWriter.println(this.mArguments);
        }
        if (this.mSavedFragmentState != null) {
            printWriter.print(str);
            printWriter.print("mSavedFragmentState=");
            printWriter.println(this.mSavedFragmentState);
        }
        if (this.mSavedViewState != null) {
            printWriter.print(str);
            printWriter.print("mSavedViewState=");
            printWriter.println(this.mSavedViewState);
        }
        if (this.mSavedViewRegistryState != null) {
            printWriter.print(str);
            printWriter.print("mSavedViewRegistryState=");
            printWriter.println(this.mSavedViewRegistryState);
        }
        H hF = f(false);
        if (hF != null) {
            printWriter.print(str);
            printWriter.print("mTarget=");
            printWriter.print(hF);
            printWriter.print(" mTargetRequestCode=");
            printWriter.println(this.mTargetRequestCode);
        }
        printWriter.print(str);
        printWriter.print("mPopDirection=");
        printWriter.println(getPopDirection());
        if (getEnterAnim() != 0) {
            printWriter.print(str);
            printWriter.print("getEnterAnim=");
            printWriter.println(getEnterAnim());
        }
        if (getExitAnim() != 0) {
            printWriter.print(str);
            printWriter.print("getExitAnim=");
            printWriter.println(getExitAnim());
        }
        if (getPopEnterAnim() != 0) {
            printWriter.print(str);
            printWriter.print("getPopEnterAnim=");
            printWriter.println(getPopEnterAnim());
        }
        if (getPopExitAnim() != 0) {
            printWriter.print(str);
            printWriter.print("getPopExitAnim=");
            printWriter.println(getPopExitAnim());
        }
        if (this.mContainer != null) {
            printWriter.print(str);
            printWriter.print("mContainer=");
            printWriter.println(this.mContainer);
        }
        if (this.mView != null) {
            printWriter.print(str);
            printWriter.print("mView=");
            printWriter.println(this.mView);
        }
        if (getAnimatingAway() != null) {
            printWriter.print(str);
            printWriter.print("mAnimatingAway=");
            printWriter.println(getAnimatingAway());
        }
        if (getContext() != null) {
            E0.a.a(this).b(str, printWriter);
        }
        printWriter.print(str);
        printWriter.println("Child " + this.mChildFragmentManager + ":");
        this.mChildFragmentManager.v(androidx.compose.foundation.text.o.m(str, "  "), fileDescriptor, printWriter, strArr);
    }

    public final boolean equals(Object obj) {
        return super.equals(obj);
    }

    public final H f(boolean z10) {
        String str;
        if (z10) {
            A0.b bVar = A0.c.f45a;
            GetTargetFragmentUsageViolation getTargetFragmentUsageViolation = new GetTargetFragmentUsageViolation(this);
            A0.c.c(getTargetFragmentUsageViolation);
            A0.b bVarA = A0.c.a(this);
            if (bVarA.f43a.contains(FragmentStrictMode$Flag.DETECT_TARGET_FRAGMENT_USAGE) && A0.c.e(bVarA, getClass(), GetTargetFragmentUsageViolation.class)) {
                A0.c.b(bVarA, getTargetFragmentUsageViolation);
            }
        }
        H h10 = this.mTarget;
        if (h10 != null) {
            return h10;
        }
        AbstractC0924k0 abstractC0924k0 = this.mFragmentManager;
        if (abstractC0924k0 == null || (str = this.mTargetWho) == null) {
            return null;
        }
        return abstractC0924k0.c.b(str);
    }

    public H findFragmentByWho(String str) {
        return str.equals(this.mWho) ? this : this.mChildFragmentManager.c.c(str);
    }

    public final void g() {
        this.mLifecycleRegistry = new androidx.p011lifecycle.E(this);
        this.mSavedStateRegistryController = new androidx.p012savedstate.g(this);
        this.mDefaultFactory = null;
        if (this.mOnPreAttachedListeners.contains(this.mSavedStateAttachListener)) {
            return;
        }
        F f10 = this.mSavedStateAttachListener;
        if (this.mState >= 0) {
            f10.a();
        } else {
            this.mOnPreAttachedListeners.add(f10);
        }
    }

    public String generateActivityResultKey() {
        return "fragment_" + this.mWho + "_rq#" + this.mNextLocalRequestCode.getAndIncrement();
    }

    public final M getActivity() {
        S s10 = this.mHost;
        if (s10 == null) {
            return null;
        }
        return s10.f12945a;
    }

    public boolean getAllowEnterTransitionOverlap() {
        Boolean bool;
        E e10 = this.mAnimationInfo;
        if (e10 == null || (bool = e10.f12900p) == null) {
            return true;
        }
        return bool.booleanValue();
    }

    public boolean getAllowReturnTransitionOverlap() {
        Boolean bool;
        E e10 = this.mAnimationInfo;
        if (e10 == null || (bool = e10.f12899o) == null) {
            return true;
        }
        return bool.booleanValue();
    }

    public View getAnimatingAway() {
        E e10 = this.mAnimationInfo;
        if (e10 == null) {
            return null;
        }
        e10.getClass();
        return null;
    }

    public final Bundle getArguments() {
        return this.mArguments;
    }

    public final AbstractC0924k0 getChildFragmentManager() {
        if (this.mHost != null) {
            return this.mChildFragmentManager;
        }
        throw new IllegalStateException(androidx.compose.foundation.text.o.l("Fragment ", this, " has not been attached yet."));
    }

    public Context getContext() {
        S s10 = this.mHost;
        if (s10 == null) {
            return null;
        }
        return s10.f12946b;
    }

    @Override // androidx.p011lifecycle.InterfaceC0956n
    public C0.c getDefaultViewModelCreationExtras() {
        Application application;
        Context applicationContext = requireContext().getApplicationContext();
        while (true) {
            if (!(applicationContext instanceof ContextWrapper)) {
                application = null;
                break;
            }
            if (applicationContext instanceof Application) {
                application = (Application) applicationContext;
                break;
            }
            applicationContext = ((ContextWrapper) applicationContext).getBaseContext();
        }
        if (application == null && AbstractC0924k0.N(3)) {
            Log.d("FragmentManager", "Could not find Application instance from Context " + requireContext().getApplicationContext() + ", you will not be able to use AndroidViewModel with the default ViewModelProvider.Factory");
        }
        C0.f fVar = new C0.f(0);
        LinkedHashMap linkedHashMap = fVar.f522a;
        if (application != null) {
            linkedHashMap.put(androidx.p011lifecycle.j0.f13212d, application);
        }
        linkedHashMap.put(androidx.p011lifecycle.A.f13141a, this);
        linkedHashMap.put(androidx.p011lifecycle.A.f13142b, this);
        if (getArguments() != null) {
            linkedHashMap.put(androidx.p011lifecycle.A.c, getArguments());
        }
        return fVar;
    }

    @Override // androidx.p011lifecycle.InterfaceC0956n
    public androidx.p011lifecycle.k0 getDefaultViewModelProviderFactory() {
        Application application;
        if (this.mFragmentManager == null) {
            throw new IllegalStateException("Can't access ViewModels from detached fragment");
        }
        if (this.mDefaultFactory == null) {
            Context applicationContext = requireContext().getApplicationContext();
            while (true) {
                if (!(applicationContext instanceof ContextWrapper)) {
                    application = null;
                    break;
                }
                if (applicationContext instanceof Application) {
                    application = (Application) applicationContext;
                    break;
                }
                applicationContext = ((ContextWrapper) applicationContext).getBaseContext();
            }
            if (application == null && AbstractC0924k0.N(3)) {
                Log.d("FragmentManager", "Could not find Application instance from Context " + requireContext().getApplicationContext() + ", you will need CreationExtras to use AndroidViewModel with the default ViewModelProvider.Factory");
            }
            this.mDefaultFactory = new androidx.p011lifecycle.g0(application, this, getArguments());
        }
        return this.mDefaultFactory;
    }

    public int getEnterAnim() {
        E e10 = this.mAnimationInfo;
        if (e10 == null) {
            return 0;
        }
        return e10.f12889b;
    }

    public Object getEnterTransition() {
        E e10 = this.mAnimationInfo;
        if (e10 == null) {
            return null;
        }
        return e10.f12895i;
    }

    public p055e0.p getEnterTransitionCallback() {
        E e10 = this.mAnimationInfo;
        if (e10 == null) {
            return null;
        }
        e10.getClass();
        return null;
    }

    public int getExitAnim() {
        E e10 = this.mAnimationInfo;
        if (e10 == null) {
            return 0;
        }
        return e10.c;
    }

    public Object getExitTransition() {
        E e10 = this.mAnimationInfo;
        if (e10 == null) {
            return null;
        }
        return e10.k;
    }

    public p055e0.p getExitTransitionCallback() {
        E e10 = this.mAnimationInfo;
        if (e10 == null) {
            return null;
        }
        e10.getClass();
        return null;
    }

    public View getFocusedView() {
        E e10 = this.mAnimationInfo;
        if (e10 == null) {
            return null;
        }
        return e10.f12902r;
    }

    @Deprecated
    public final AbstractC0924k0 getFragmentManager() {
        return this.mFragmentManager;
    }

    public final Object getHost() {
        S s10 = this.mHost;
        if (s10 == null) {
            return null;
        }
        return ((L) s10).f12934e;
    }

    public final int getId() {
        return this.mFragmentId;
    }

    public final LayoutInflater getLayoutInflater() {
        LayoutInflater layoutInflater = this.mLayoutInflater;
        return layoutInflater == null ? performGetLayoutInflater(null) : layoutInflater;
    }

    @Override // androidx.p011lifecycle.C
    public AbstractC0960s getLifecycle() {
        return this.mLifecycleRegistry;
    }

    @Deprecated
    public E0.a getLoaderManager() {
        return E0.a.a(this);
    }

    public int getNextTransition() {
        E e10 = this.mAnimationInfo;
        if (e10 == null) {
            return 0;
        }
        return e10.f12892f;
    }

    public final H getParentFragment() {
        return this.mParentFragment;
    }

    public final AbstractC0924k0 getParentFragmentManager() {
        AbstractC0924k0 abstractC0924k0 = this.mFragmentManager;
        if (abstractC0924k0 != null) {
            return abstractC0924k0;
        }
        throw new IllegalStateException(androidx.compose.foundation.text.o.l("Fragment ", this, " not associated with a fragment manager."));
    }

    public boolean getPopDirection() {
        E e10 = this.mAnimationInfo;
        if (e10 == null) {
            return false;
        }
        return e10.f12888a;
    }

    public int getPopEnterAnim() {
        E e10 = this.mAnimationInfo;
        if (e10 == null) {
            return 0;
        }
        return e10.f12890d;
    }

    public int getPopExitAnim() {
        E e10 = this.mAnimationInfo;
        if (e10 == null) {
            return 0;
        }
        return e10.f12891e;
    }

    public float getPostOnViewCreatedAlpha() {
        E e10 = this.mAnimationInfo;
        if (e10 == null) {
            return 1.0f;
        }
        return e10.f12901q;
    }

    public Object getReenterTransition() {
        E e10 = this.mAnimationInfo;
        if (e10 == null) {
            return null;
        }
        Object obj = e10.f12896l;
        return obj == USE_DEFAULT_TRANSITION ? getExitTransition() : obj;
    }

    public final Resources getResources() {
        return requireContext().getResources();
    }

    @Deprecated
    public final boolean getRetainInstance() {
        A0.b bVar = A0.c.f45a;
        GetRetainInstanceUsageViolation getRetainInstanceUsageViolation = new GetRetainInstanceUsageViolation(this);
        A0.c.c(getRetainInstanceUsageViolation);
        A0.b bVarA = A0.c.a(this);
        if (bVarA.f43a.contains(FragmentStrictMode$Flag.DETECT_RETAIN_INSTANCE_USAGE) && A0.c.e(bVarA, getClass(), GetRetainInstanceUsageViolation.class)) {
            A0.c.b(bVarA, getRetainInstanceUsageViolation);
        }
        return this.mRetainInstance;
    }

    public Object getReturnTransition() {
        E e10 = this.mAnimationInfo;
        if (e10 == null) {
            return null;
        }
        Object obj = e10.j;
        return obj == USE_DEFAULT_TRANSITION ? getEnterTransition() : obj;
    }

    @Override // androidx.p012savedstate.h
    public final androidx.p012savedstate.f getSavedStateRegistry() {
        return this.mSavedStateRegistryController.f13664b;
    }

    public Object getSharedElementEnterTransition() {
        E e10 = this.mAnimationInfo;
        if (e10 == null) {
            return null;
        }
        return e10.f12897m;
    }

    public Object getSharedElementReturnTransition() {
        E e10 = this.mAnimationInfo;
        if (e10 == null) {
            return null;
        }
        Object obj = e10.f12898n;
        return obj == USE_DEFAULT_TRANSITION ? getSharedElementEnterTransition() : obj;
    }

    public ArrayList<String> getSharedElementSourceNames() {
        ArrayList<String> arrayList;
        E e10 = this.mAnimationInfo;
        return (e10 == null || (arrayList = e10.f12893g) == null) ? new ArrayList<>() : arrayList;
    }

    public ArrayList<String> getSharedElementTargetNames() {
        ArrayList<String> arrayList;
        E e10 = this.mAnimationInfo;
        return (e10 == null || (arrayList = e10.f12894h) == null) ? new ArrayList<>() : arrayList;
    }

    public final String getString(int i3) {
        return getResources().getString(i3);
    }

    public final String getTag() {
        return this.mTag;
    }

    @Deprecated
    public final H getTargetFragment() {
        return f(true);
    }

    @Deprecated
    public final int getTargetRequestCode() {
        A0.b bVar = A0.c.f45a;
        GetTargetFragmentRequestCodeUsageViolation getTargetFragmentRequestCodeUsageViolation = new GetTargetFragmentRequestCodeUsageViolation(this);
        A0.c.c(getTargetFragmentRequestCodeUsageViolation);
        A0.b bVarA = A0.c.a(this);
        if (bVarA.f43a.contains(FragmentStrictMode$Flag.DETECT_TARGET_FRAGMENT_USAGE) && A0.c.e(bVarA, getClass(), GetTargetFragmentRequestCodeUsageViolation.class)) {
            A0.c.b(bVarA, getTargetFragmentRequestCodeUsageViolation);
        }
        return this.mTargetRequestCode;
    }

    public final CharSequence getText(int i3) {
        return getResources().getText(i3);
    }

    @Deprecated
    public boolean getUserVisibleHint() {
        return this.mUserVisibleHint;
    }

    public View getView() {
        return this.mView;
    }

    public androidx.p011lifecycle.C getViewLifecycleOwner() {
        F0 f10 = this.mViewLifecycleOwner;
        if (f10 != null) {
            return f10;
        }
        throw new IllegalStateException(androidx.compose.foundation.text.o.l("Can't access the Fragment View's LifecycleOwner for ", this, " when getView() is null i.e., before onCreateView() or after onDestroyView()"));
    }

    public androidx.p011lifecycle.J getViewLifecycleOwnerLiveData() {
        return this.mViewLifecycleOwnerLiveData;
    }

    @Override // androidx.p011lifecycle.o0
    public androidx.p011lifecycle.n0 getViewModelStore() {
        if (this.mFragmentManager == null) {
            throw new IllegalStateException("Can't access ViewModels from detached fragment");
        }
        if (d() == Lifecycle$State.INITIALIZED.ordinal()) {
            throw new IllegalStateException("Calling getViewModelStore() before a Fragment reaches onCreate() when using setMaxLifecycle(INITIALIZED) is not supported");
        }
        HashMap map = this.mFragmentManager.f13017P.f13055d;
        androidx.p011lifecycle.n0 n0Var = (androidx.p011lifecycle.n0) map.get(this.mWho);
        if (n0Var != null) {
            return n0Var;
        }
        androidx.p011lifecycle.n0 n0Var2 = new androidx.p011lifecycle.n0();
        map.put(this.mWho, n0Var2);
        return n0Var2;
    }

    public final C0939x h(p068f.b bVar, p203q.a aVar, androidx.activity.result.c cVar) {
        if (this.mState > 1) {
            throw new IllegalStateException(androidx.compose.foundation.text.o.l("Fragment ", this, " is attempting to registerForActivityResult after being created. Fragments must call registerForActivityResult() before they are created (i.e. initialization, onAttach(), or onCreate())."));
        }
        AtomicReference atomicReference = new AtomicReference();
        D d10 = new D(this, aVar, atomicReference, bVar, cVar);
        if (this.mState >= 0) {
            d10.a();
        } else {
            this.mOnPreAttachedListeners.add(d10);
        }
        return new C0939x(atomicReference);
    }

    @SuppressLint({"KotlinPropertyAccess"})
    public final boolean hasOptionsMenu() {
        return this.mHasMenu;
    }

    public final int hashCode() {
        return super.hashCode();
    }

    public void initState() {
        g();
        this.mPreviousWho = this.mWho;
        this.mWho = UUID.randomUUID().toString();
        this.mAdded = false;
        this.mRemoving = false;
        this.mFromLayout = false;
        this.mInLayout = false;
        this.mRestored = false;
        this.mBackStackNesting = 0;
        this.mFragmentManager = null;
        this.mChildFragmentManager = new C0926l0();
        this.mHost = null;
        this.mFragmentId = 0;
        this.mContainerId = 0;
        this.mTag = null;
        this.mHidden = false;
        this.mDetached = false;
    }

    public final boolean isAdded() {
        return this.mHost != null && this.mAdded;
    }

    public final boolean isDetached() {
        return this.mDetached;
    }

    public final boolean isHidden() {
        if (this.mHidden) {
            return true;
        }
        AbstractC0924k0 abstractC0924k0 = this.mFragmentManager;
        if (abstractC0924k0 != null) {
            H h10 = this.mParentFragment;
            abstractC0924k0.getClass();
            if (h10 == null ? false : h10.isHidden()) {
                return true;
            }
        }
        return false;
    }

    public final boolean isInBackStack() {
        return this.mBackStackNesting > 0;
    }

    public final boolean isInLayout() {
        return this.mInLayout;
    }

    public final boolean isMenuVisible() {
        if (!this.mMenuVisible) {
            return false;
        }
        if (this.mFragmentManager != null) {
            H h10 = this.mParentFragment;
            if (!(h10 == null ? true : h10.isMenuVisible())) {
                return false;
            }
        }
        return true;
    }

    public boolean isPostponed() {
        E e10 = this.mAnimationInfo;
        if (e10 == null) {
            return false;
        }
        return e10.f12903s;
    }

    public final boolean isRemoving() {
        return this.mRemoving;
    }

    public final boolean isResumed() {
        return this.mState >= 7;
    }

    public final boolean isStateSaved() {
        AbstractC0924k0 abstractC0924k0 = this.mFragmentManager;
        if (abstractC0924k0 == null) {
            return false;
        }
        return abstractC0924k0.R();
    }

    public final boolean isVisible() {
        View view;
        return (!isAdded() || isHidden() || (view = this.mView) == null || view.getWindowToken() == null || this.mView.getVisibility() != 0) ? false : true;
    }

    public void noteStateNotSaved() {
        this.mChildFragmentManager.T();
    }

    @Deprecated
    public void onActivityCreated(Bundle bundle) {
        this.mCalled = true;
    }

    @Deprecated
    public void onActivityResult(int i3, int i10, Intent intent) {
        if (AbstractC0924k0.N(2)) {
            Log.v("FragmentManager", "Fragment " + this + " received the following in onActivityResult(): requestCode: " + i3 + " resultCode: " + i10 + " data: " + intent);
        }
    }

    public void onAttach(Context context) {
        this.mCalled = true;
        S s10 = this.mHost;
        M m2 = s10 == null ? null : s10.f12945a;
        if (m2 != null) {
            this.mCalled = false;
            onAttach((Activity) m2);
        }
    }

    @Override // android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        this.mCalled = true;
    }

    public boolean onContextItemSelected(MenuItem menuItem) {
        return false;
    }

    public void onCreate(Bundle bundle) {
        this.mCalled = true;
        restoreChildFragmentState();
        AbstractC0924k0 abstractC0924k0 = this.mChildFragmentManager;
        if (abstractC0924k0.w >= 1) {
            return;
        }
        abstractC0924k0.f13010I = false;
        abstractC0924k0.f13011J = false;
        abstractC0924k0.f13017P.f13058g = false;
        abstractC0924k0.u(1);
    }

    public Animation onCreateAnimation(int i3, boolean z10, int i10) {
        return null;
    }

    public Animator onCreateAnimator(int i3, boolean z10, int i10) {
        return null;
    }

    @Override // android.view.View.OnCreateContextMenuListener
    public void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        requireActivity().onCreateContextMenu(contextMenu, view, contextMenuInfo);
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int i3 = this.mContentLayoutId;
        if (i3 != 0) {
            return layoutInflater.inflate(i3, viewGroup, false);
        }
        return null;
    }

    public void onDestroy() {
        this.mCalled = true;
    }

    public void onDestroyView() {
        this.mCalled = true;
    }

    public void onDetach() {
        this.mCalled = true;
    }

    public LayoutInflater onGetLayoutInflater(Bundle bundle) {
        return getLayoutInflater(bundle);
    }

    public void onInflate(Context context, AttributeSet attributeSet, Bundle bundle) {
        this.mCalled = true;
        S s10 = this.mHost;
        M m2 = s10 == null ? null : s10.f12945a;
        if (m2 != null) {
            this.mCalled = false;
            onInflate((Activity) m2, attributeSet, bundle);
        }
    }

    @Override // android.content.ComponentCallbacks
    public void onLowMemory() {
        this.mCalled = true;
    }

    @Deprecated
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        return false;
    }

    public void onPause() {
        this.mCalled = true;
    }

    public void onResume() {
        this.mCalled = true;
    }

    public void onStart() {
        this.mCalled = true;
    }

    public void onStop() {
        this.mCalled = true;
    }

    public void onViewStateRestored(Bundle bundle) {
        this.mCalled = true;
    }

    public void performActivityCreated(Bundle bundle) {
        this.mChildFragmentManager.T();
        this.mState = 3;
        this.mCalled = false;
        onActivityCreated(bundle);
        if (!this.mCalled) {
            throw new SuperNotCalledException(androidx.compose.foundation.text.o.l("Fragment ", this, " did not call through to super.onActivityCreated()"));
        }
        if (AbstractC0924k0.N(3)) {
            Log.d("FragmentManager", "moveto RESTORE_VIEW_STATE: " + this);
        }
        if (this.mView != null) {
            Bundle bundle2 = this.mSavedFragmentState;
            restoreViewState(bundle2 != null ? bundle2.getBundle("savedInstanceState") : null);
        }
        this.mSavedFragmentState = null;
        AbstractC0924k0 abstractC0924k0 = this.mChildFragmentManager;
        abstractC0924k0.f13010I = false;
        abstractC0924k0.f13011J = false;
        abstractC0924k0.f13017P.f13058g = false;
        abstractC0924k0.u(4);
    }

    public void performAttach() {
        Iterator<F> it = this.mOnPreAttachedListeners.iterator();
        while (it.hasNext()) {
            it.next().a();
        }
        this.mOnPreAttachedListeners.clear();
        this.mChildFragmentManager.b(this.mHost, createFragmentContainer(), this);
        this.mState = 0;
        this.mCalled = false;
        onAttach((Context) this.mHost.f12946b);
        if (!this.mCalled) {
            throw new SuperNotCalledException(androidx.compose.foundation.text.o.l("Fragment ", this, " did not call through to super.onAttach()"));
        }
        Iterator it2 = this.mFragmentManager.f13032q.iterator();
        while (it2.hasNext()) {
            ((o0) it2.next()).a(this);
        }
        AbstractC0924k0 abstractC0924k0 = this.mChildFragmentManager;
        abstractC0924k0.f13010I = false;
        abstractC0924k0.f13011J = false;
        abstractC0924k0.f13017P.f13058g = false;
        abstractC0924k0.u(0);
    }

    public void performConfigurationChanged(Configuration configuration) {
        onConfigurationChanged(configuration);
    }

    public boolean performContextItemSelected(MenuItem menuItem) {
        if (this.mHidden) {
            return false;
        }
        if (onContextItemSelected(menuItem)) {
            return true;
        }
        return this.mChildFragmentManager.j(menuItem);
    }

    public void performCreate(Bundle bundle) {
        this.mChildFragmentManager.T();
        this.mState = 1;
        this.mCalled = false;
        this.mLifecycleRegistry.a(new B(this));
        onCreate(bundle);
        this.mIsCreated = true;
        if (!this.mCalled) {
            throw new SuperNotCalledException(androidx.compose.foundation.text.o.l("Fragment ", this, " did not call through to super.onCreate()"));
        }
        this.mLifecycleRegistry.f(Lifecycle$Event.ON_CREATE);
    }

    public boolean performCreateOptionsMenu(Menu menu, MenuInflater menuInflater) {
        boolean z10 = false;
        if (this.mHidden) {
            return false;
        }
        if (this.mHasMenu && this.mMenuVisible) {
            onCreateOptionsMenu(menu, menuInflater);
            z10 = true;
        }
        return this.mChildFragmentManager.k(menu, menuInflater) | z10;
    }

    public void performCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.mChildFragmentManager.T();
        this.mPerformedCreateView = true;
        this.mViewLifecycleOwner = new F0(this, getViewModelStore(), new RunnableC0929n(this, 1));
        View viewOnCreateView = onCreateView(layoutInflater, viewGroup, bundle);
        this.mView = viewOnCreateView;
        if (viewOnCreateView == null) {
            if (this.mViewLifecycleOwner.f12907e != null) {
                throw new IllegalStateException("Called getViewLifecycleOwner() but onCreateView() returned null");
            }
            this.mViewLifecycleOwner = null;
            return;
        }
        this.mViewLifecycleOwner.b();
        if (AbstractC0924k0.N(3)) {
            Log.d("FragmentManager", "Setting ViewLifecycleOwner on View " + this.mView + " for Fragment " + this);
        }
        androidx.p011lifecycle.A.m(this.mView, this.mViewLifecycleOwner);
        androidx.p011lifecycle.A.n(this.mView, this.mViewLifecycleOwner);
        androidx.p012savedstate.i.b(this.mView, this.mViewLifecycleOwner);
        this.mViewLifecycleOwnerLiveData.h(this.mViewLifecycleOwner);
    }

    public void performDestroy() {
        this.mChildFragmentManager.l();
        this.mLifecycleRegistry.f(Lifecycle$Event.ON_DESTROY);
        this.mState = 0;
        this.mCalled = false;
        this.mIsCreated = false;
        onDestroy();
        if (!this.mCalled) {
            throw new SuperNotCalledException(androidx.compose.foundation.text.o.l("Fragment ", this, " did not call through to super.onDestroy()"));
        }
    }

    public void performDestroyView() {
        this.mChildFragmentManager.u(1);
        if (this.mView != null) {
            F0 f10 = this.mViewLifecycleOwner;
            f10.b();
            if (f10.f12907e.f13147d.isAtLeast(Lifecycle$State.CREATED)) {
                this.mViewLifecycleOwner.a(Lifecycle$Event.ON_DESTROY);
            }
        }
        this.mState = 1;
        this.mCalled = false;
        onDestroyView();
        if (!this.mCalled) {
            throw new SuperNotCalledException(androidx.compose.foundation.text.o.l("Fragment ", this, " did not call through to super.onDestroyView()"));
        }
        androidx.collection.E e10 = E0.a.a(this).f1169b.f1167b;
        if (e10.c > 0) {
            throw d1.h(e10.f8034b[0]);
        }
        this.mPerformedCreateView = false;
    }

    public void performDetach() {
        this.mState = -1;
        this.mCalled = false;
        onDetach();
        this.mLayoutInflater = null;
        if (!this.mCalled) {
            throw new SuperNotCalledException(androidx.compose.foundation.text.o.l("Fragment ", this, " did not call through to super.onDetach()"));
        }
        AbstractC0924k0 abstractC0924k0 = this.mChildFragmentManager;
        if (abstractC0924k0.f13012K) {
            return;
        }
        abstractC0924k0.l();
        this.mChildFragmentManager = new C0926l0();
    }

    public LayoutInflater performGetLayoutInflater(Bundle bundle) {
        LayoutInflater layoutInflaterOnGetLayoutInflater = onGetLayoutInflater(bundle);
        this.mLayoutInflater = layoutInflaterOnGetLayoutInflater;
        return layoutInflaterOnGetLayoutInflater;
    }

    public void performLowMemory() {
        onLowMemory();
    }

    public void performMultiWindowModeChanged(boolean z10) {
        onMultiWindowModeChanged(z10);
    }

    public boolean performOptionsItemSelected(MenuItem menuItem) {
        if (this.mHidden) {
            return false;
        }
        if (this.mHasMenu && this.mMenuVisible && onOptionsItemSelected(menuItem)) {
            return true;
        }
        return this.mChildFragmentManager.p(menuItem);
    }

    public void performOptionsMenuClosed(Menu menu) {
        if (this.mHidden) {
            return;
        }
        if (this.mHasMenu && this.mMenuVisible) {
            onOptionsMenuClosed(menu);
        }
        this.mChildFragmentManager.q(menu);
    }

    public void performPause() {
        this.mChildFragmentManager.u(5);
        if (this.mView != null) {
            this.mViewLifecycleOwner.a(Lifecycle$Event.ON_PAUSE);
        }
        this.mLifecycleRegistry.f(Lifecycle$Event.ON_PAUSE);
        this.mState = 6;
        this.mCalled = false;
        onPause();
        if (!this.mCalled) {
            throw new SuperNotCalledException(androidx.compose.foundation.text.o.l("Fragment ", this, " did not call through to super.onPause()"));
        }
    }

    public void performPictureInPictureModeChanged(boolean z10) {
        onPictureInPictureModeChanged(z10);
    }

    public boolean performPrepareOptionsMenu(Menu menu) {
        boolean z10 = false;
        if (this.mHidden) {
            return false;
        }
        if (this.mHasMenu && this.mMenuVisible) {
            onPrepareOptionsMenu(menu);
            z10 = true;
        }
        return this.mChildFragmentManager.t(menu) | z10;
    }

    public void performPrimaryNavigationFragmentChanged() {
        this.mFragmentManager.getClass();
        boolean zQ = AbstractC0924k0.Q(this);
        Boolean bool = this.mIsPrimaryNavigationFragment;
        if (bool == null || bool.booleanValue() != zQ) {
            this.mIsPrimaryNavigationFragment = Boolean.valueOf(zQ);
            onPrimaryNavigationFragmentChanged(zQ);
            AbstractC0924k0 abstractC0924k0 = this.mChildFragmentManager;
            abstractC0924k0.m0();
            abstractC0924k0.r(abstractC0924k0.f13002A);
        }
    }

    public void performResume() {
        this.mChildFragmentManager.T();
        this.mChildFragmentManager.z(true);
        this.mState = 7;
        this.mCalled = false;
        onResume();
        if (!this.mCalled) {
            throw new SuperNotCalledException(androidx.compose.foundation.text.o.l("Fragment ", this, " did not call through to super.onResume()"));
        }
        androidx.p011lifecycle.E e10 = this.mLifecycleRegistry;
        Lifecycle$Event lifecycle$Event = Lifecycle$Event.ON_RESUME;
        e10.f(lifecycle$Event);
        if (this.mView != null) {
            this.mViewLifecycleOwner.f12907e.f(lifecycle$Event);
        }
        AbstractC0924k0 abstractC0924k0 = this.mChildFragmentManager;
        abstractC0924k0.f13010I = false;
        abstractC0924k0.f13011J = false;
        abstractC0924k0.f13017P.f13058g = false;
        abstractC0924k0.u(7);
    }

    public void performSaveInstanceState(Bundle bundle) {
        onSaveInstanceState(bundle);
    }

    public void performStart() {
        this.mChildFragmentManager.T();
        this.mChildFragmentManager.z(true);
        this.mState = 5;
        this.mCalled = false;
        onStart();
        if (!this.mCalled) {
            throw new SuperNotCalledException(androidx.compose.foundation.text.o.l("Fragment ", this, " did not call through to super.onStart()"));
        }
        androidx.p011lifecycle.E e10 = this.mLifecycleRegistry;
        Lifecycle$Event lifecycle$Event = Lifecycle$Event.ON_START;
        e10.f(lifecycle$Event);
        if (this.mView != null) {
            this.mViewLifecycleOwner.f12907e.f(lifecycle$Event);
        }
        AbstractC0924k0 abstractC0924k0 = this.mChildFragmentManager;
        abstractC0924k0.f13010I = false;
        abstractC0924k0.f13011J = false;
        abstractC0924k0.f13017P.f13058g = false;
        abstractC0924k0.u(5);
    }

    public void performStop() {
        AbstractC0924k0 abstractC0924k0 = this.mChildFragmentManager;
        abstractC0924k0.f13011J = true;
        abstractC0924k0.f13017P.f13058g = true;
        abstractC0924k0.u(4);
        if (this.mView != null) {
            this.mViewLifecycleOwner.a(Lifecycle$Event.ON_STOP);
        }
        this.mLifecycleRegistry.f(Lifecycle$Event.ON_STOP);
        this.mState = 4;
        this.mCalled = false;
        onStop();
        if (!this.mCalled) {
            throw new SuperNotCalledException(androidx.compose.foundation.text.o.l("Fragment ", this, " did not call through to super.onStop()"));
        }
    }

    public void performViewCreated() {
        Bundle bundle = this.mSavedFragmentState;
        onViewCreated(this.mView, bundle != null ? bundle.getBundle("savedInstanceState") : null);
        this.mChildFragmentManager.u(2);
    }

    public void postponeEnterTransition() {
        c().f12903s = true;
    }

    public final <I, O> androidx.activity.result.f registerForActivityResult(p068f.b bVar, androidx.activity.result.c cVar) {
        return h(bVar, new C(this, 0), cVar);
    }

    public void registerForContextMenu(View view) {
        view.setOnCreateContextMenuListener(this);
    }

    @Deprecated
    public final void requestPermissions(String[] permissions, int i3) {
        if (this.mHost == null) {
            throw new IllegalStateException(androidx.compose.foundation.text.o.l("Fragment ", this, " not attached to Activity"));
        }
        AbstractC0924k0 parentFragmentManager = getParentFragmentManager();
        if (parentFragmentManager.f13007F == null) {
            parentFragmentManager.x.getClass();
            kotlin.jvm.internal.h.g(permissions, "permissions");
        } else {
            parentFragmentManager.f13008G.addLast(new C0914f0(this.mWho, i3));
            parentFragmentManager.f13007F.a(permissions);
        }
    }

    public final M requireActivity() {
        M activity = getActivity();
        if (activity != null) {
            return activity;
        }
        throw new IllegalStateException(androidx.compose.foundation.text.o.l("Fragment ", this, " not attached to an activity."));
    }

    public final Bundle requireArguments() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            return arguments;
        }
        throw new IllegalStateException(androidx.compose.foundation.text.o.l("Fragment ", this, " does not have any arguments."));
    }

    public final Context requireContext() {
        Context context = getContext();
        if (context != null) {
            return context;
        }
        throw new IllegalStateException(androidx.compose.foundation.text.o.l("Fragment ", this, " not attached to a context."));
    }

    @Deprecated
    public final AbstractC0924k0 requireFragmentManager() {
        return getParentFragmentManager();
    }

    public final Object requireHost() {
        Object host = getHost();
        if (host != null) {
            return host;
        }
        throw new IllegalStateException(androidx.compose.foundation.text.o.l("Fragment ", this, " not attached to a host."));
    }

    public final H requireParentFragment() {
        H parentFragment = getParentFragment();
        if (parentFragment != null) {
            return parentFragment;
        }
        if (getContext() == null) {
            throw new IllegalStateException(androidx.compose.foundation.text.o.l("Fragment ", this, " is not attached to any Fragment or host"));
        }
        throw new IllegalStateException("Fragment " + this + " is not a child Fragment, it is directly attached to " + getContext());
    }

    public final View requireView() {
        View view = getView();
        if (view != null) {
            return view;
        }
        throw new IllegalStateException(androidx.compose.foundation.text.o.l("Fragment ", this, " did not return a View from onCreateView() or this was called before onCreateView()."));
    }

    public void restoreChildFragmentState() {
        Bundle bundle;
        Bundle bundle2 = this.mSavedFragmentState;
        if (bundle2 == null || (bundle = bundle2.getBundle("childFragmentManager")) == null) {
            return;
        }
        this.mChildFragmentManager.a0(bundle);
        AbstractC0924k0 abstractC0924k0 = this.mChildFragmentManager;
        abstractC0924k0.f13010I = false;
        abstractC0924k0.f13011J = false;
        abstractC0924k0.f13017P.f13058g = false;
        abstractC0924k0.u(1);
    }

    public final void restoreViewState(Bundle bundle) {
        SparseArray<Parcelable> sparseArray = this.mSavedViewState;
        if (sparseArray != null) {
            this.mView.restoreHierarchyState(sparseArray);
            this.mSavedViewState = null;
        }
        this.mCalled = false;
        onViewStateRestored(bundle);
        if (!this.mCalled) {
            throw new SuperNotCalledException(androidx.compose.foundation.text.o.l("Fragment ", this, " did not call through to super.onViewStateRestored()"));
        }
        if (this.mView != null) {
            this.mViewLifecycleOwner.a(Lifecycle$Event.ON_CREATE);
        }
    }

    public void setAllowEnterTransitionOverlap(boolean z10) {
        c().f12900p = Boolean.valueOf(z10);
    }

    public void setAllowReturnTransitionOverlap(boolean z10) {
        c().f12899o = Boolean.valueOf(z10);
    }

    public void setAnimations(int i3, int i10, int i11, int i12) {
        if (this.mAnimationInfo == null && i3 == 0 && i10 == 0 && i11 == 0 && i12 == 0) {
            return;
        }
        c().f12889b = i3;
        c().c = i10;
        c().f12890d = i11;
        c().f12891e = i12;
    }

    public void setArguments(Bundle bundle) {
        if (this.mFragmentManager != null && isStateSaved()) {
            throw new IllegalStateException("Fragment already added and state has been saved");
        }
        this.mArguments = bundle;
    }

    public void setEnterSharedElementCallback(p055e0.p pVar) {
        c().getClass();
    }

    public void setEnterTransition(Object obj) {
        c().f12895i = obj;
    }

    public void setExitSharedElementCallback(p055e0.p pVar) {
        c().getClass();
    }

    public void setExitTransition(Object obj) {
        c().k = obj;
    }

    public void setFocusedView(View view) {
        c().f12902r = view;
    }

    @Deprecated
    public void setHasOptionsMenu(boolean z10) {
        if (this.mHasMenu != z10) {
            this.mHasMenu = z10;
            if (!isAdded() || isHidden()) {
                return;
            }
            ((L) this.mHost).f12934e.invalidateMenu();
        }
    }

    public void setInitialSavedState(G g3) {
        Bundle bundle;
        if (this.mFragmentManager != null) {
            throw new IllegalStateException("Fragment already added");
        }
        if (g3 == null || (bundle = g3.f12912a) == null) {
            bundle = null;
        }
        this.mSavedFragmentState = bundle;
    }

    public void setMenuVisibility(boolean z10) {
        if (this.mMenuVisible != z10) {
            this.mMenuVisible = z10;
            if (this.mHasMenu && isAdded() && !isHidden()) {
                ((L) this.mHost).f12934e.invalidateMenu();
            }
        }
    }

    public void setNextTransition(int i3) {
        if (this.mAnimationInfo == null && i3 == 0) {
            return;
        }
        c();
        this.mAnimationInfo.f12892f = i3;
    }

    public void setPopDirection(boolean z10) {
        if (this.mAnimationInfo == null) {
            return;
        }
        c().f12888a = z10;
    }

    public void setPostOnViewCreatedAlpha(float f10) {
        c().f12901q = f10;
    }

    public void setReenterTransition(Object obj) {
        c().f12896l = obj;
    }

    @Deprecated
    public void setRetainInstance(boolean z10) {
        A0.b bVar = A0.c.f45a;
        SetRetainInstanceUsageViolation setRetainInstanceUsageViolation = new SetRetainInstanceUsageViolation(this);
        A0.c.c(setRetainInstanceUsageViolation);
        A0.b bVarA = A0.c.a(this);
        if (bVarA.f43a.contains(FragmentStrictMode$Flag.DETECT_RETAIN_INSTANCE_USAGE) && A0.c.e(bVarA, getClass(), SetRetainInstanceUsageViolation.class)) {
            A0.c.b(bVarA, setRetainInstanceUsageViolation);
        }
        this.mRetainInstance = z10;
        AbstractC0924k0 abstractC0924k0 = this.mFragmentManager;
        if (abstractC0924k0 == null) {
            this.mRetainInstanceChangedWhileDetached = true;
        } else if (z10) {
            abstractC0924k0.f13017P.i(this);
        } else {
            abstractC0924k0.f13017P.m(this);
        }
    }

    public void setReturnTransition(Object obj) {
        c().j = obj;
    }

    public void setSharedElementEnterTransition(Object obj) {
        c().f12897m = obj;
    }

    public void setSharedElementNames(ArrayList<String> arrayList, ArrayList<String> arrayList2) {
        c();
        E e10 = this.mAnimationInfo;
        e10.f12893g = arrayList;
        e10.f12894h = arrayList2;
    }

    public void setSharedElementReturnTransition(Object obj) {
        c().f12898n = obj;
    }

    @Deprecated
    public void setTargetFragment(H h10, int i3) {
        if (h10 != null) {
            A0.b bVar = A0.c.f45a;
            SetTargetFragmentUsageViolation setTargetFragmentUsageViolation = new SetTargetFragmentUsageViolation(this, h10, i3);
            A0.c.c(setTargetFragmentUsageViolation);
            A0.b bVarA = A0.c.a(this);
            if (bVarA.f43a.contains(FragmentStrictMode$Flag.DETECT_TARGET_FRAGMENT_USAGE) && A0.c.e(bVarA, getClass(), SetTargetFragmentUsageViolation.class)) {
                A0.c.b(bVarA, setTargetFragmentUsageViolation);
            }
        }
        AbstractC0924k0 abstractC0924k0 = this.mFragmentManager;
        AbstractC0924k0 abstractC0924k1 = h10 != null ? h10.mFragmentManager : null;
        if (abstractC0924k0 != null && abstractC0924k1 != null && abstractC0924k0 != abstractC0924k1) {
            throw new IllegalArgumentException(androidx.compose.foundation.text.o.l("Fragment ", h10, " must share the same FragmentManager to be set as a target fragment"));
        }
        for (H hF = h10; hF != null; hF = hF.f(false)) {
            if (hF.equals(this)) {
                throw new IllegalArgumentException("Setting " + h10 + " as the target of " + this + " would create a target cycle");
            }
        }
        if (h10 == null) {
            this.mTargetWho = null;
            this.mTarget = null;
        } else if (this.mFragmentManager == null || h10.mFragmentManager == null) {
            this.mTargetWho = null;
            this.mTarget = h10;
        } else {
            this.mTargetWho = h10.mWho;
            this.mTarget = null;
        }
        this.mTargetRequestCode = i3;
    }

    @Deprecated
    public void setUserVisibleHint(boolean z10) {
        A0.b bVar = A0.c.f45a;
        SetUserVisibleHintViolation setUserVisibleHintViolation = new SetUserVisibleHintViolation(this, z10);
        A0.c.c(setUserVisibleHintViolation);
        A0.b bVarA = A0.c.a(this);
        if (bVarA.f43a.contains(FragmentStrictMode$Flag.DETECT_SET_USER_VISIBLE_HINT) && A0.c.e(bVarA, getClass(), SetUserVisibleHintViolation.class)) {
            A0.c.b(bVarA, setUserVisibleHintViolation);
        }
        boolean z11 = false;
        if (!this.mUserVisibleHint && z10 && this.mState < 5 && this.mFragmentManager != null && isAdded() && this.mIsCreated) {
            AbstractC0924k0 abstractC0924k0 = this.mFragmentManager;
            t0 t0VarG = abstractC0924k0.g(this);
            H h10 = t0VarG.c;
            if (h10.mDeferStart) {
                if (abstractC0924k0.f13020b) {
                    abstractC0924k0.f13013L = true;
                } else {
                    h10.mDeferStart = false;
                    t0VarG.k();
                }
            }
        }
        this.mUserVisibleHint = z10;
        if (this.mState < 5 && !z10) {
            z11 = true;
        }
        this.mDeferStart = z11;
        if (this.mSavedFragmentState != null) {
            this.mSavedUserVisibleHint = Boolean.valueOf(z10);
        }
    }

    public boolean shouldShowRequestPermissionRationale(String str) {
        S s10 = this.mHost;
        if (s10 != null) {
            return p055e0.b.o(((L) s10).f12934e, str);
        }
        return false;
    }

    public void startActivity(Intent intent) {
        startActivity(intent, null);
    }

    @Deprecated
    public void startActivityForResult(Intent intent, int i3) {
        startActivityForResult(intent, i3, null);
    }

    @Deprecated
    public void startIntentSenderForResult(IntentSender intent, int i3, Intent intent2, int i10, int i11, int i12, Bundle bundle) throws IntentSender.SendIntentException {
        if (this.mHost == null) {
            throw new IllegalStateException(androidx.compose.foundation.text.o.l("Fragment ", this, " not attached to Activity"));
        }
        if (AbstractC0924k0.N(2)) {
            Log.v("FragmentManager", "Fragment " + this + " received the following in startIntentSenderForResult() requestCode: " + i3 + " IntentSender: " + intent + " fillInIntent: " + intent2 + " options: " + bundle);
        }
        AbstractC0924k0 parentFragmentManager = getParentFragmentManager();
        if (parentFragmentManager.f13006E == null) {
            S s10 = parentFragmentManager.x;
            s10.getClass();
            kotlin.jvm.internal.h.g(intent, "intent");
            if (i3 != -1) {
                throw new IllegalStateException("Starting intent sender with a requestCode requires a FragmentActivity host");
            }
            M m2 = s10.f12945a;
            if (m2 == null) {
                throw new IllegalStateException("Starting intent sender with a requestCode requires a FragmentActivity host");
            }
            m2.startIntentSenderForResult(intent, i3, intent2, i10, i11, i12, bundle);
            return;
        }
        if (bundle != null) {
            if (intent2 == null) {
                intent2 = new Intent();
                intent2.putExtra("androidx.fragment.extra.ACTIVITY_OPTIONS_BUNDLE", true);
            }
            if (AbstractC0924k0.N(2)) {
                Log.v("FragmentManager", "ActivityOptions " + bundle + " were added to fillInIntent " + intent2 + " for fragment " + this);
            }
            intent2.putExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE", bundle);
        }
        kotlin.jvm.internal.h.g(intent, "intentSender");
        androidx.activity.result.m mVar = new androidx.activity.result.m(intent, intent2, i10, i11);
        parentFragmentManager.f13008G.addLast(new C0914f0(this.mWho, i3));
        if (AbstractC0924k0.N(2)) {
            Log.v("FragmentManager", "Fragment " + this + "is launching an IntentSender for result ");
        }
        parentFragmentManager.f13006E.a(mVar);
    }

    public void startPostponedEnterTransition() {
        if (this.mAnimationInfo == null || !c().f12903s) {
            return;
        }
        if (this.mHost == null) {
            c().f12903s = false;
        } else if (Looper.myLooper() != this.mHost.c.getLooper()) {
            this.mHost.c.postAtFrontOfQueue(new RunnableC0940y(1, this));
        } else {
            callStartTransitionListener(true);
        }
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder(128);
        sb2.append(getClass().getSimpleName());
        sb2.append("{");
        sb2.append(Integer.toHexString(System.identityHashCode(this)));
        sb2.append("} (");
        sb2.append(this.mWho);
        if (this.mFragmentId != 0) {
            sb2.append(" id=0x");
            sb2.append(Integer.toHexString(this.mFragmentId));
        }
        if (this.mTag != null) {
            sb2.append(" tag=");
            sb2.append(this.mTag);
        }
        sb2.append(")");
        return sb2.toString();
    }

    public void unregisterForContextMenu(View view) {
        view.setOnCreateContextMenuListener(null);
    }

    @Deprecated
    public static H instantiate(Context context, String str, Bundle bundle) {
        try {
            H h10 = (H) C0904a0.c(context.getClassLoader(), str).getConstructor(null).newInstance(null);
            if (bundle == null) {
                return h10;
            }
            bundle.setClassLoader(h10.getClass().getClassLoader());
            h10.setArguments(bundle);
            return h10;
        } catch (IllegalAccessException e10) {
            throw new Fragment$InstantiationException(androidx.compose.foundation.text.o.C("Unable to instantiate fragment ", str, ": make sure class name exists, is public, and has an empty constructor that is public"), e10);
        } catch (InstantiationException e11) {
            throw new Fragment$InstantiationException(androidx.compose.foundation.text.o.C("Unable to instantiate fragment ", str, ": make sure class name exists, is public, and has an empty constructor that is public"), e11);
        } catch (NoSuchMethodException e12) {
            throw new Fragment$InstantiationException(androidx.compose.foundation.text.o.C("Unable to instantiate fragment ", str, ": could not find Fragment constructor"), e12);
        } catch (InvocationTargetException e13) {
            throw new Fragment$InstantiationException(androidx.compose.foundation.text.o.C("Unable to instantiate fragment ", str, ": calling Fragment constructor caused an exception"), e13);
        }
    }

    public final String getString(int i3, Object... objArr) {
        return getResources().getString(i3, objArr);
    }

    public final void postponeEnterTransition(long j, TimeUnit timeUnit) {
        c().f12903s = true;
        Handler handler = this.mPostponedHandler;
        if (handler != null) {
            handler.removeCallbacks(this.mPostponedDurationRunnable);
        }
        AbstractC0924k0 abstractC0924k0 = this.mFragmentManager;
        if (abstractC0924k0 != null) {
            this.mPostponedHandler = abstractC0924k0.x.c;
        } else {
            this.mPostponedHandler = new Handler(Looper.getMainLooper());
        }
        this.mPostponedHandler.removeCallbacks(this.mPostponedDurationRunnable);
        this.mPostponedHandler.postDelayed(this.mPostponedDurationRunnable, timeUnit.toMillis(j));
    }

    public final <I, O> androidx.activity.result.f registerForActivityResult(p068f.b bVar, androidx.activity.result.k kVar, androidx.activity.result.c cVar) {
        return h(bVar, new C(kVar, 1), cVar);
    }

    public void startActivity(Intent intent, Bundle bundle) {
        S s10 = this.mHost;
        if (s10 == null) {
            throw new IllegalStateException(androidx.compose.foundation.text.o.l("Fragment ", this, " not attached to Activity"));
        }
        kotlin.jvm.internal.h.g(intent, "intent");
        s10.f12946b.startActivity(intent, bundle);
    }

    @Deprecated
    public void startActivityForResult(Intent intent, int i3, Bundle bundle) {
        if (this.mHost == null) {
            throw new IllegalStateException(androidx.compose.foundation.text.o.l("Fragment ", this, " not attached to Activity"));
        }
        AbstractC0924k0 parentFragmentManager = getParentFragmentManager();
        if (parentFragmentManager.f13005D != null) {
            parentFragmentManager.f13008G.addLast(new C0914f0(this.mWho, i3));
            if (bundle != null) {
                intent.putExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE", bundle);
            }
            parentFragmentManager.f13005D.a(intent);
            return;
        }
        S s10 = parentFragmentManager.x;
        s10.getClass();
        kotlin.jvm.internal.h.g(intent, "intent");
        if (i3 != -1) {
            throw new IllegalStateException("Starting activity with a requestCode requires a FragmentActivity host");
        }
        s10.f12946b.startActivity(intent, bundle);
    }

    @Deprecated
    public LayoutInflater getLayoutInflater(Bundle bundle) {
        S s10 = this.mHost;
        if (s10 != null) {
            M m2 = ((L) s10).f12934e;
            LayoutInflater layoutInflaterCloneInContext = m2.getLayoutInflater().cloneInContext(m2);
            layoutInflaterCloneInContext.setFactory2(this.mChildFragmentManager.f13023f);
            return layoutInflaterCloneInContext;
        }
        throw new IllegalStateException("onGetLayoutInflater() cannot be executed until the Fragment is attached to the FragmentManager.");
    }

    @Deprecated
    public void onAttach(Activity activity) {
        this.mCalled = true;
    }

    @Deprecated
    public void onInflate(Activity activity, AttributeSet attributeSet, Bundle bundle) {
        this.mCalled = true;
    }

    public H(int i3) {
        this();
        this.mContentLayoutId = i3;
    }

    @Deprecated
    public void onDestroyOptionsMenu() {
    }

    @Deprecated
    public void onAttachFragment(H h10) {
    }

    public void onHiddenChanged(boolean z10) {
    }

    public void onMultiWindowModeChanged(boolean z10) {
    }

    @Deprecated
    public void onOptionsMenuClosed(Menu menu) {
    }

    public void onPictureInPictureModeChanged(boolean z10) {
    }

    @Deprecated
    public void onPrepareOptionsMenu(Menu menu) {
    }

    public void onPrimaryNavigationFragmentChanged(boolean z10) {
    }

    public void onSaveInstanceState(Bundle bundle) {
    }

    @Deprecated
    public void onCreateOptionsMenu(Menu menu, MenuInflater menuInflater) {
    }

    public void onViewCreated(View view, Bundle bundle) {
    }

    @Deprecated
    public void onRequestPermissionsResult(int i3, String[] strArr, int[] iArr) {
    }
}

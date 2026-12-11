package androidx.viewpager2.adapter;

import D0.c;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcelable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.collection.C0366b;
import androidx.collection.g;
import androidx.collection.k;
import androidx.core.view.AbstractC0872f0;
import androidx.fragment.app.AbstractC0912e0;
import androidx.fragment.app.AbstractC0924k0;
import androidx.fragment.app.C0903a;
import androidx.fragment.app.G;
import androidx.fragment.app.H;
import androidx.fragment.app.M;
import androidx.fragment.app.N;
import androidx.fragment.app.V;
import androidx.media3.common.d;
import androidx.p011lifecycle.AbstractC0960s;
import androidx.p011lifecycle.C;
import androidx.p011lifecycle.InterfaceC0966y;
import androidx.p011lifecycle.Lifecycle$Event;
import androidx.p011lifecycle.Lifecycle$State;
import androidx.recyclerview.widget.AbstractC0979f0;
import androidx.recyclerview.widget.AbstractC0983h0;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class FragmentStateAdapter extends AbstractC0979f0 implements StatefulAdapter {
    private static final long GRACE_WINDOW_TIME_MS = 10000;
    private static final String KEY_PREFIX_FRAGMENT = "f#";
    private static final String KEY_PREFIX_STATE = "s#";
    FragmentEventDispatcher mFragmentEventDispatcher;
    final AbstractC0924k0 mFragmentManager;
    private FragmentMaxLifecycleEnforcer mFragmentMaxLifecycleEnforcer;
    final k mFragments;
    private boolean mHasStaleFragments;
    boolean mIsInGracePeriod;
    private final k mItemIdToViewHolder;
    final AbstractC0960s mLifecycle;
    private final k mSavedStates;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static abstract class DataSetChangeObserver extends AbstractC0983h0 {
        @Override // androidx.recyclerview.widget.AbstractC0983h0
        public abstract void onChanged();

        @Override // androidx.recyclerview.widget.AbstractC0983h0
        public final void onItemRangeChanged(int i3, int i10) {
            onChanged();
        }

        @Override // androidx.recyclerview.widget.AbstractC0983h0
        public final void onItemRangeInserted(int i3, int i10) {
            onChanged();
        }

        @Override // androidx.recyclerview.widget.AbstractC0983h0
        public final void onItemRangeMoved(int i3, int i10, int i11) {
            onChanged();
        }

        @Override // androidx.recyclerview.widget.AbstractC0983h0
        public final void onItemRangeRemoved(int i3, int i10) {
            onChanged();
        }

        private DataSetChangeObserver() {
        }

        @Override // androidx.recyclerview.widget.AbstractC0983h0
        public final void onItemRangeChanged(int i3, int i10, Object obj) {
            onChanged();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public @interface ExperimentalFragmentStateAdapterApi {
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class FragmentEventDispatcher {
        private List<FragmentTransactionCallback> mCallbacks = new CopyOnWriteArrayList();

        public List<FragmentTransactionCallback.OnPostEventListener> dispatchMaxLifecyclePreUpdated(H h10, Lifecycle$State lifecycle$State) {
            ArrayList arrayList = new ArrayList();
            Iterator<FragmentTransactionCallback> it = this.mCallbacks.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().onFragmentMaxLifecyclePreUpdated(h10, lifecycle$State));
            }
            return arrayList;
        }

        public void dispatchPostEvents(List<FragmentTransactionCallback.OnPostEventListener> list) {
            Iterator<FragmentTransactionCallback.OnPostEventListener> it = list.iterator();
            while (it.hasNext()) {
                it.next().onPost();
            }
        }

        public List<FragmentTransactionCallback.OnPostEventListener> dispatchPreAdded(H h10) {
            ArrayList arrayList = new ArrayList();
            Iterator<FragmentTransactionCallback> it = this.mCallbacks.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().onFragmentPreAdded(h10));
            }
            return arrayList;
        }

        public List<FragmentTransactionCallback.OnPostEventListener> dispatchPreRemoved(H h10) {
            ArrayList arrayList = new ArrayList();
            Iterator<FragmentTransactionCallback> it = this.mCallbacks.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().onFragmentPreRemoved(h10));
            }
            return arrayList;
        }

        public List<FragmentTransactionCallback.OnPostEventListener> dispatchPreSavedInstanceState(H h10) {
            ArrayList arrayList = new ArrayList();
            Iterator<FragmentTransactionCallback> it = this.mCallbacks.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().onFragmentPreSavedInstanceState(h10));
            }
            return arrayList;
        }

        public void registerCallback(FragmentTransactionCallback fragmentTransactionCallback) {
            this.mCallbacks.add(fragmentTransactionCallback);
        }

        public void unregisterCallback(FragmentTransactionCallback fragmentTransactionCallback) {
            this.mCallbacks.remove(fragmentTransactionCallback);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public class FragmentMaxLifecycleEnforcer {
        private AbstractC0983h0 mDataObserver;
        private InterfaceC0966y mLifecycleObserver;
        private ViewPager2.OnPageChangeCallback mPageChangeCallback;
        private long mPrimaryItemId = -1;
        private ViewPager2 mViewPager;

        public FragmentMaxLifecycleEnforcer() {
        }

        private ViewPager2 inferViewPager(RecyclerView recyclerView) {
            ViewParent parent = recyclerView.getParent();
            if (parent instanceof ViewPager2) {
                return (ViewPager2) parent;
            }
            throw new IllegalStateException("Expected ViewPager2 instance. Got: " + parent);
        }

        public void register(RecyclerView recyclerView) {
            this.mViewPager = inferViewPager(recyclerView);
            ViewPager2.OnPageChangeCallback onPageChangeCallback = new ViewPager2.OnPageChangeCallback() { // from class: androidx.viewpager2.adapter.FragmentStateAdapter.FragmentMaxLifecycleEnforcer.1
                @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
                public void onPageScrollStateChanged(int i3) {
                    FragmentMaxLifecycleEnforcer.this.updateFragmentMaxLifecycle(false);
                }

                @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
                public void onPageSelected(int i3) {
                    FragmentMaxLifecycleEnforcer.this.updateFragmentMaxLifecycle(false);
                }
            };
            this.mPageChangeCallback = onPageChangeCallback;
            this.mViewPager.registerOnPageChangeCallback(onPageChangeCallback);
            DataSetChangeObserver dataSetChangeObserver = new DataSetChangeObserver() { // from class: androidx.viewpager2.adapter.FragmentStateAdapter.FragmentMaxLifecycleEnforcer.2
                @Override // androidx.viewpager2.adapter.FragmentStateAdapter.DataSetChangeObserver, androidx.recyclerview.widget.AbstractC0983h0
                public void onChanged() {
                    FragmentMaxLifecycleEnforcer.this.updateFragmentMaxLifecycle(true);
                }
            };
            this.mDataObserver = dataSetChangeObserver;
            FragmentStateAdapter.this.registerAdapterDataObserver(dataSetChangeObserver);
            InterfaceC0966y interfaceC0966y = new InterfaceC0966y() { // from class: androidx.viewpager2.adapter.FragmentStateAdapter.FragmentMaxLifecycleEnforcer.3
                @Override // androidx.p011lifecycle.InterfaceC0966y
                public void onStateChanged(C c, Lifecycle$Event lifecycle$Event) {
                    FragmentMaxLifecycleEnforcer.this.updateFragmentMaxLifecycle(false);
                }
            };
            this.mLifecycleObserver = interfaceC0966y;
            FragmentStateAdapter.this.mLifecycle.a(interfaceC0966y);
        }

        public void unregister(RecyclerView recyclerView) {
            inferViewPager(recyclerView).unregisterOnPageChangeCallback(this.mPageChangeCallback);
            FragmentStateAdapter.this.unregisterAdapterDataObserver(this.mDataObserver);
            FragmentStateAdapter.this.mLifecycle.c(this.mLifecycleObserver);
            this.mViewPager = null;
        }

        public void updateFragmentMaxLifecycle(boolean z10) {
            int currentItem;
            H h10;
            if (FragmentStateAdapter.this.shouldDelayFragmentTransactions() || this.mViewPager.getScrollState() != 0 || FragmentStateAdapter.this.mFragments.e() || FragmentStateAdapter.this.getItemCount() == 0 || (currentItem = this.mViewPager.getCurrentItem()) >= FragmentStateAdapter.this.getItemCount()) {
                return;
            }
            long itemId = FragmentStateAdapter.this.getItemId(currentItem);
            if ((itemId != this.mPrimaryItemId || z10) && (h10 = (H) FragmentStateAdapter.this.mFragments.c(itemId)) != null && h10.isAdded()) {
                this.mPrimaryItemId = itemId;
                AbstractC0924k0 abstractC0924k0 = FragmentStateAdapter.this.mFragmentManager;
                abstractC0924k0.getClass();
                C0903a c0903a = new C0903a(abstractC0924k0);
                ArrayList arrayList = new ArrayList();
                H h11 = null;
                for (int i3 = 0; i3 < FragmentStateAdapter.this.mFragments.i(); i3++) {
                    long jF = FragmentStateAdapter.this.mFragments.f(i3);
                    H h12 = (H) FragmentStateAdapter.this.mFragments.j(i3);
                    if (h12.isAdded()) {
                        if (jF != this.mPrimaryItemId) {
                            Lifecycle$State lifecycle$State = Lifecycle$State.STARTED;
                            c0903a.p(h12, lifecycle$State);
                            arrayList.add(FragmentStateAdapter.this.mFragmentEventDispatcher.dispatchMaxLifecyclePreUpdated(h12, lifecycle$State));
                        } else {
                            h11 = h12;
                        }
                        h12.setMenuVisibility(jF == this.mPrimaryItemId);
                    }
                }
                if (h11 != null) {
                    Lifecycle$State lifecycle$State2 = Lifecycle$State.RESUMED;
                    c0903a.p(h11, lifecycle$State2);
                    arrayList.add(FragmentStateAdapter.this.mFragmentEventDispatcher.dispatchMaxLifecyclePreUpdated(h11, lifecycle$State2));
                }
                if (c0903a.c.isEmpty()) {
                    return;
                }
                if (c0903a.f13122i) {
                    throw new IllegalStateException("This transaction is already being added to the back stack");
                }
                c0903a.j = false;
                c0903a.f12958t.A(c0903a, false);
                Collections.reverse(arrayList);
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    FragmentStateAdapter.this.mFragmentEventDispatcher.dispatchPostEvents((List) it.next());
                }
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static abstract class FragmentTransactionCallback {
        private static final OnPostEventListener NO_OP = new OnPostEventListener() { // from class: androidx.viewpager2.adapter.FragmentStateAdapter.FragmentTransactionCallback.1
            @Override // androidx.viewpager2.adapter.FragmentStateAdapter.FragmentTransactionCallback.OnPostEventListener
            public void onPost() {
            }
        };

        /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
        public interface OnPostEventListener {
            void onPost();
        }

        public OnPostEventListener onFragmentMaxLifecyclePreUpdated(H h10, Lifecycle$State lifecycle$State) {
            return NO_OP;
        }

        public OnPostEventListener onFragmentPreAdded(H h10) {
            return NO_OP;
        }

        public OnPostEventListener onFragmentPreRemoved(H h10) {
            return NO_OP;
        }

        @ExperimentalFragmentStateAdapterApi
        public OnPostEventListener onFragmentPreSavedInstanceState(H h10) {
            return NO_OP;
        }
    }

    public FragmentStateAdapter(M m2) {
        this(m2.getSupportFragmentManager(), m2.getLifecycle());
    }

    private static String createKey(String str, long j) {
        return str + j;
    }

    private void ensureFragment(int i3) {
        long itemId = getItemId(i3);
        if (this.mFragments.d(itemId) >= 0) {
            return;
        }
        H hCreateFragment = createFragment(i3);
        hCreateFragment.setInitialSavedState((G) this.mSavedStates.c(itemId));
        this.mFragments.g(itemId, hCreateFragment);
    }

    private boolean isFragmentViewBound(long j) {
        View view;
        if (this.mItemIdToViewHolder.d(j) >= 0) {
            return true;
        }
        H h10 = (H) this.mFragments.c(j);
        return (h10 == null || (view = h10.getView()) == null || view.getParent() == null) ? false : true;
    }

    private static boolean isValidKey(String str, String str2) {
        return str.startsWith(str2) && str.length() > str2.length();
    }

    private Long itemForViewHolder(int i3) {
        Long lValueOf = null;
        for (int i10 = 0; i10 < this.mItemIdToViewHolder.i(); i10++) {
            if (((Integer) this.mItemIdToViewHolder.j(i10)).intValue() == i3) {
                if (lValueOf != null) {
                    throw new IllegalStateException("Design assumption violated: a ViewHolder can only be bound to one item at a time.");
                }
                lValueOf = Long.valueOf(this.mItemIdToViewHolder.f(i10));
            }
        }
        return lValueOf;
    }

    private static long parseIdFromKey(String str, String str2) {
        return Long.parseLong(str.substring(str2.length()));
    }

    private void removeFragment(long j) {
        ViewParent parent;
        H h10 = (H) this.mFragments.c(j);
        if (h10 == null) {
            return;
        }
        if (h10.getView() != null && (parent = h10.getView().getParent()) != null) {
            ((FrameLayout) parent).removeAllViews();
        }
        if (!containsItem(j)) {
            this.mSavedStates.h(j);
        }
        if (!h10.isAdded()) {
            this.mFragments.h(j);
            return;
        }
        if (shouldDelayFragmentTransactions()) {
            this.mHasStaleFragments = true;
            return;
        }
        if (h10.isAdded() && containsItem(j)) {
            List<FragmentTransactionCallback.OnPostEventListener> listDispatchPreSavedInstanceState = this.mFragmentEventDispatcher.dispatchPreSavedInstanceState(h10);
            G gC0 = this.mFragmentManager.c0(h10);
            this.mFragmentEventDispatcher.dispatchPostEvents(listDispatchPreSavedInstanceState);
            this.mSavedStates.g(j, gC0);
        }
        List<FragmentTransactionCallback.OnPostEventListener> listDispatchPreRemoved = this.mFragmentEventDispatcher.dispatchPreRemoved(h10);
        try {
            AbstractC0924k0 abstractC0924k0 = this.mFragmentManager;
            abstractC0924k0.getClass();
            C0903a c0903a = new C0903a(abstractC0924k0);
            c0903a.o(h10);
            if (c0903a.f13122i) {
                throw new IllegalStateException("This transaction is already being added to the back stack");
            }
            c0903a.j = false;
            c0903a.f12958t.A(c0903a, false);
            this.mFragments.h(j);
            this.mFragmentEventDispatcher.dispatchPostEvents(listDispatchPreRemoved);
        } catch (Throwable th) {
            this.mFragmentEventDispatcher.dispatchPostEvents(listDispatchPreRemoved);
            throw th;
        }
    }

    private void scheduleGracePeriodEnd() {
        final Handler handler = new Handler(Looper.getMainLooper());
        final Runnable runnable = new Runnable() { // from class: androidx.viewpager2.adapter.FragmentStateAdapter.3
            @Override // java.lang.Runnable
            public void run() {
                FragmentStateAdapter fragmentStateAdapter = FragmentStateAdapter.this;
                fragmentStateAdapter.mIsInGracePeriod = false;
                fragmentStateAdapter.gcFragments();
            }
        };
        this.mLifecycle.a(new InterfaceC0966y() { // from class: androidx.viewpager2.adapter.FragmentStateAdapter.4
            @Override // androidx.p011lifecycle.InterfaceC0966y
            public void onStateChanged(C c, Lifecycle$Event lifecycle$Event) {
                if (lifecycle$Event == Lifecycle$Event.ON_DESTROY) {
                    handler.removeCallbacks(runnable);
                    c.getLifecycle().c(this);
                }
            }
        });
        handler.postDelayed(runnable, 10000L);
    }

    private void scheduleViewAttach(final H h10, final FrameLayout frameLayout) {
        AbstractC0924k0 abstractC0924k0 = this.mFragmentManager;
        AbstractC0912e0 abstractC0912e0 = new AbstractC0912e0() { // from class: androidx.viewpager2.adapter.FragmentStateAdapter.2
            @Override // androidx.fragment.app.AbstractC0912e0
            public void onFragmentViewCreated(AbstractC0924k0 abstractC0924k1, H h11, View view, Bundle bundle) {
                if (h11 == h10) {
                    N n6 = abstractC0924k1.f13031p;
                    n6.getClass();
                    synchronized (((CopyOnWriteArrayList) n6.f12938b)) {
                        int size = ((CopyOnWriteArrayList) n6.f12938b).size();
                        for (int i3 = 0; i3 < size; i3++) {
                            if (((V) ((CopyOnWriteArrayList) n6.f12938b).get(i3)).f12951a == this) {
                                ((CopyOnWriteArrayList) n6.f12938b).remove(i3);
                                break;
                            }
                        }
                    }
                    FragmentStateAdapter.this.addViewToContainer(view, frameLayout);
                }
            }
        };
        N n6 = abstractC0924k0.f13031p;
        n6.getClass();
        ((CopyOnWriteArrayList) n6.f12938b).add(new V(abstractC0912e0));
    }

    public void addViewToContainer(View view, FrameLayout frameLayout) {
        if (frameLayout.getChildCount() > 1) {
            throw new IllegalStateException("Design assumption violated.");
        }
        if (view.getParent() == frameLayout) {
            return;
        }
        if (frameLayout.getChildCount() > 0) {
            frameLayout.removeAllViews();
        }
        if (view.getParent() != null) {
            ((ViewGroup) view.getParent()).removeView(view);
        }
        frameLayout.addView(view);
    }

    public boolean containsItem(long j) {
        return j >= 0 && j < ((long) getItemCount());
    }

    public abstract H createFragment(int i3);

    public void gcFragments() {
        if (!this.mHasStaleFragments || shouldDelayFragmentTransactions()) {
            return;
        }
        g gVar = new g(0);
        for (int i3 = 0; i3 < this.mFragments.i(); i3++) {
            long jF = this.mFragments.f(i3);
            if (!containsItem(jF)) {
                gVar.add(Long.valueOf(jF));
                this.mItemIdToViewHolder.h(jF);
            }
        }
        if (!this.mIsInGracePeriod) {
            this.mHasStaleFragments = false;
            for (int i10 = 0; i10 < this.mFragments.i(); i10++) {
                long jF2 = this.mFragments.f(i10);
                if (!isFragmentViewBound(jF2)) {
                    gVar.add(Long.valueOf(jF2));
                }
            }
        }
        C0366b c0366b = new C0366b(gVar);
        while (c0366b.hasNext()) {
            removeFragment(((Long) c0366b.next()).longValue());
        }
    }

    @Override // androidx.recyclerview.widget.AbstractC0979f0
    public long getItemId(int i3) {
        return i3;
    }

    @Override // androidx.recyclerview.widget.AbstractC0979f0
    public void onAttachedToRecyclerView(RecyclerView recyclerView) {
        if (this.mFragmentMaxLifecycleEnforcer != null) {
            throw new IllegalArgumentException();
        }
        FragmentMaxLifecycleEnforcer fragmentMaxLifecycleEnforcer = new FragmentMaxLifecycleEnforcer();
        this.mFragmentMaxLifecycleEnforcer = fragmentMaxLifecycleEnforcer;
        fragmentMaxLifecycleEnforcer.register(recyclerView);
    }

    @Override // androidx.recyclerview.widget.AbstractC0979f0
    public void onDetachedFromRecyclerView(RecyclerView recyclerView) {
        this.mFragmentMaxLifecycleEnforcer.unregister(recyclerView);
        this.mFragmentMaxLifecycleEnforcer = null;
    }

    @Override // androidx.recyclerview.widget.AbstractC0979f0
    public final boolean onFailedToRecycleView(FragmentViewHolder fragmentViewHolder) {
        return true;
    }

    public void placeFragmentInViewHolder(final FragmentViewHolder fragmentViewHolder) {
        H h10 = (H) this.mFragments.c(fragmentViewHolder.getItemId());
        if (h10 == null) {
            throw new IllegalStateException("Design assumption violated.");
        }
        FrameLayout container = fragmentViewHolder.getContainer();
        View view = h10.getView();
        if (!h10.isAdded() && view != null) {
            throw new IllegalStateException("Design assumption violated.");
        }
        if (h10.isAdded() && view == null) {
            scheduleViewAttach(h10, container);
            return;
        }
        if (h10.isAdded() && view.getParent() != null) {
            if (view.getParent() != container) {
                addViewToContainer(view, container);
                return;
            }
            return;
        }
        if (h10.isAdded()) {
            addViewToContainer(view, container);
            return;
        }
        if (shouldDelayFragmentTransactions()) {
            if (this.mFragmentManager.f13012K) {
                return;
            }
            this.mLifecycle.a(new InterfaceC0966y() { // from class: androidx.viewpager2.adapter.FragmentStateAdapter.1
                @Override // androidx.p011lifecycle.InterfaceC0966y
                public void onStateChanged(C c, Lifecycle$Event lifecycle$Event) {
                    if (FragmentStateAdapter.this.shouldDelayFragmentTransactions()) {
                        return;
                    }
                    c.getLifecycle().c(this);
                    FrameLayout container2 = fragmentViewHolder.getContainer();
                    WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
                    if (container2.isAttachedToWindow()) {
                        FragmentStateAdapter.this.placeFragmentInViewHolder(fragmentViewHolder);
                    }
                }
            });
            return;
        }
        scheduleViewAttach(h10, container);
        List<FragmentTransactionCallback.OnPostEventListener> listDispatchPreAdded = this.mFragmentEventDispatcher.dispatchPreAdded(h10);
        try {
            h10.setMenuVisibility(false);
            AbstractC0924k0 abstractC0924k0 = this.mFragmentManager;
            abstractC0924k0.getClass();
            C0903a c0903a = new C0903a(abstractC0924k0);
            c0903a.d(0, h10, "f" + fragmentViewHolder.getItemId(), 1);
            c0903a.p(h10, Lifecycle$State.STARTED);
            if (c0903a.f13122i) {
                throw new IllegalStateException("This transaction is already being added to the back stack");
            }
            c0903a.j = false;
            c0903a.f12958t.A(c0903a, false);
            this.mFragmentMaxLifecycleEnforcer.updateFragmentMaxLifecycle(false);
            this.mFragmentEventDispatcher.dispatchPostEvents(listDispatchPreAdded);
        } catch (Throwable th) {
            this.mFragmentEventDispatcher.dispatchPostEvents(listDispatchPreAdded);
            throw th;
        }
    }

    public void registerFragmentTransactionCallback(FragmentTransactionCallback fragmentTransactionCallback) {
        this.mFragmentEventDispatcher.registerCallback(fragmentTransactionCallback);
    }

    @Override // androidx.viewpager2.adapter.StatefulAdapter
    public final void restoreState(Parcelable parcelable) {
        if (!this.mSavedStates.e() || !this.mFragments.e()) {
            throw new IllegalStateException("Expected the adapter to be 'fresh' while restoring state.");
        }
        Bundle bundle = (Bundle) parcelable;
        if (bundle.getClassLoader() == null) {
            bundle.setClassLoader(getClass().getClassLoader());
        }
        for (String str : bundle.keySet()) {
            if (isValidKey(str, KEY_PREFIX_FRAGMENT)) {
                long idFromKey = parseIdFromKey(str, KEY_PREFIX_FRAGMENT);
                AbstractC0924k0 abstractC0924k0 = this.mFragmentManager;
                abstractC0924k0.getClass();
                String string = bundle.getString(str);
                H h10 = null;
                if (string != null) {
                    H hB = abstractC0924k0.c.b(string);
                    if (hB == null) {
                        abstractC0924k0.l0(new IllegalStateException(d.h("Fragment no longer exists for key ", str, ": unique id ", string)));
                        throw null;
                    }
                    h10 = hB;
                }
                this.mFragments.g(idFromKey, h10);
            } else {
                if (!isValidKey(str, KEY_PREFIX_STATE)) {
                    throw new IllegalArgumentException(c.k("Unexpected key in savedState: ", str));
                }
                long idFromKey2 = parseIdFromKey(str, KEY_PREFIX_STATE);
                G g3 = (G) bundle.getParcelable(str);
                if (containsItem(idFromKey2)) {
                    this.mSavedStates.g(idFromKey2, g3);
                }
            }
        }
        if (this.mFragments.e()) {
            return;
        }
        this.mHasStaleFragments = true;
        this.mIsInGracePeriod = true;
        gcFragments();
        scheduleGracePeriodEnd();
    }

    @Override // androidx.viewpager2.adapter.StatefulAdapter
    public final Parcelable saveState() {
        Bundle bundle = new Bundle(this.mSavedStates.i() + this.mFragments.i());
        for (int i3 = 0; i3 < this.mFragments.i(); i3++) {
            long jF = this.mFragments.f(i3);
            H h10 = (H) this.mFragments.c(jF);
            if (h10 != null && h10.isAdded()) {
                this.mFragmentManager.X(bundle, createKey(KEY_PREFIX_FRAGMENT, jF), h10);
            }
        }
        for (int i10 = 0; i10 < this.mSavedStates.i(); i10++) {
            long jF2 = this.mSavedStates.f(i10);
            if (containsItem(jF2)) {
                bundle.putParcelable(createKey(KEY_PREFIX_STATE, jF2), (Parcelable) this.mSavedStates.c(jF2));
            }
        }
        return bundle;
    }

    @Override // androidx.recyclerview.widget.AbstractC0979f0
    public final void setHasStableIds(boolean z10) {
        throw new UnsupportedOperationException("Stable Ids are required for the adapter to function properly, and the adapter takes care of setting the flag.");
    }

    public boolean shouldDelayFragmentTransactions() {
        return this.mFragmentManager.R();
    }

    public void unregisterFragmentTransactionCallback(FragmentTransactionCallback fragmentTransactionCallback) {
        this.mFragmentEventDispatcher.unregisterCallback(fragmentTransactionCallback);
    }

    public FragmentStateAdapter(H h10) {
        this(h10.getChildFragmentManager(), h10.getLifecycle());
    }

    @Override // androidx.recyclerview.widget.AbstractC0979f0
    public final void onBindViewHolder(FragmentViewHolder fragmentViewHolder, int i3) {
        long itemId = fragmentViewHolder.getItemId();
        int id2 = fragmentViewHolder.getContainer().getId();
        Long lItemForViewHolder = itemForViewHolder(id2);
        if (lItemForViewHolder != null && lItemForViewHolder.longValue() != itemId) {
            removeFragment(lItemForViewHolder.longValue());
            this.mItemIdToViewHolder.h(lItemForViewHolder.longValue());
        }
        this.mItemIdToViewHolder.g(itemId, Integer.valueOf(id2));
        ensureFragment(i3);
        FrameLayout container = fragmentViewHolder.getContainer();
        WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
        if (container.isAttachedToWindow()) {
            placeFragmentInViewHolder(fragmentViewHolder);
        }
        gcFragments();
    }

    @Override // androidx.recyclerview.widget.AbstractC0979f0
    public final FragmentViewHolder onCreateViewHolder(ViewGroup viewGroup, int i3) {
        return FragmentViewHolder.create(viewGroup);
    }

    @Override // androidx.recyclerview.widget.AbstractC0979f0
    public final void onViewAttachedToWindow(FragmentViewHolder fragmentViewHolder) {
        placeFragmentInViewHolder(fragmentViewHolder);
        gcFragments();
    }

    @Override // androidx.recyclerview.widget.AbstractC0979f0
    public final void onViewRecycled(FragmentViewHolder fragmentViewHolder) {
        Long lItemForViewHolder = itemForViewHolder(fragmentViewHolder.getContainer().getId());
        if (lItemForViewHolder != null) {
            removeFragment(lItemForViewHolder.longValue());
            this.mItemIdToViewHolder.h(lItemForViewHolder.longValue());
        }
    }

    public FragmentStateAdapter(AbstractC0924k0 abstractC0924k0, AbstractC0960s abstractC0960s) {
        this.mFragments = new k((Object) null);
        this.mSavedStates = new k((Object) null);
        this.mItemIdToViewHolder = new k((Object) null);
        this.mFragmentEventDispatcher = new FragmentEventDispatcher();
        this.mIsInGracePeriod = false;
        this.mHasStaleFragments = false;
        this.mFragmentManager = abstractC0924k0;
        this.mLifecycle = abstractC0960s;
        super.setHasStableIds(true);
    }
}

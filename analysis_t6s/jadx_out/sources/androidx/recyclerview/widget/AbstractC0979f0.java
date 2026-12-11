package androidx.recyclerview.widget;

import android.os.Trace;
import android.view.ViewGroup;
import java.util.List;

/* JADX INFO: renamed from: androidx.recyclerview.widget.f0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0979f0 {
    private final C0981g0 mObservable = new C0981g0();
    private boolean mHasStableIds = false;
    private RecyclerView$Adapter$StateRestorationPolicy mStateRestorationPolicy = RecyclerView$Adapter$StateRestorationPolicy.ALLOW;

    public final void bindViewHolder(M0 m2, int i3) {
        boolean z10 = m2.mBindingAdapter == null;
        if (z10) {
            m2.mPosition = i3;
            if (hasStableIds()) {
                m2.mItemId = getItemId(i3);
            }
            m2.setFlags(1, 519);
            if (androidx.core.os.h.a()) {
                Trace.beginSection(String.format("RV onBindViewHolder type=0x%X", Integer.valueOf(m2.mItemViewType)));
            }
        }
        m2.mBindingAdapter = this;
        if (RecyclerView.sDebugAssertionsEnabled) {
            if (m2.itemView.getParent() == null && m2.itemView.isAttachedToWindow() != m2.isTmpDetached()) {
                throw new IllegalStateException("Temp-detached state out of sync with reality. holder.isTmpDetached(): " + m2.isTmpDetached() + ", attached to window: " + m2.itemView.isAttachedToWindow() + ", holder: " + m2);
            }
            if (m2.itemView.getParent() == null && m2.itemView.isAttachedToWindow()) {
                throw new IllegalStateException("Attempting to bind attached holder with no parent (AKA temp detached): " + m2);
            }
        }
        onBindViewHolder(m2, i3, m2.getUnmodifiedPayloads());
        if (z10) {
            m2.clearPayload();
            ViewGroup.LayoutParams layoutParams = m2.itemView.getLayoutParams();
            if (layoutParams instanceof C1006t0) {
                ((C1006t0) layoutParams).c = true;
            }
            Trace.endSection();
        }
    }

    public boolean canRestoreState() {
        int iOrdinal = this.mStateRestorationPolicy.ordinal();
        if (iOrdinal != 1) {
            if (iOrdinal == 2) {
                return false;
            }
        } else if (getItemCount() <= 0) {
            return false;
        }
        return true;
    }

    public final M0 createViewHolder(ViewGroup viewGroup, int i3) {
        try {
            if (androidx.core.os.h.a()) {
                Trace.beginSection(String.format("RV onCreateViewHolder type=0x%X", Integer.valueOf(i3)));
            }
            M0 m0OnCreateViewHolder = onCreateViewHolder(viewGroup, i3);
            if (m0OnCreateViewHolder.itemView.getParent() != null) {
                throw new IllegalStateException("ViewHolder views must not be attached when created. Ensure that you are not passing 'true' to the attachToRoot parameter of LayoutInflater.inflate(..., boolean attachToRoot)");
            }
            m0OnCreateViewHolder.mItemViewType = i3;
            Trace.endSection();
            return m0OnCreateViewHolder;
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }

    public int findRelativeAdapterPositionIn(AbstractC0979f0 abstractC0979f0, M0 m2, int i3) {
        if (abstractC0979f0 == this) {
            return i3;
        }
        return -1;
    }

    public abstract int getItemCount();

    public long getItemId(int i3) {
        return -1L;
    }

    public int getItemViewType(int i3) {
        return 0;
    }

    public final RecyclerView$Adapter$StateRestorationPolicy getStateRestorationPolicy() {
        return this.mStateRestorationPolicy;
    }

    public final boolean hasObservers() {
        return this.mObservable.a();
    }

    public final boolean hasStableIds() {
        return this.mHasStableIds;
    }

    public final void notifyDataSetChanged() {
        this.mObservable.b();
    }

    public final void notifyItemChanged(int i3) {
        this.mObservable.d(i3, 1, null);
    }

    public final void notifyItemInserted(int i3) {
        this.mObservable.e(i3, 1);
    }

    public final void notifyItemMoved(int i3, int i10) {
        this.mObservable.c(i3, i10);
    }

    public final void notifyItemRangeChanged(int i3, int i10) {
        this.mObservable.d(i3, i10, null);
    }

    public final void notifyItemRangeInserted(int i3, int i10) {
        this.mObservable.e(i3, i10);
    }

    public final void notifyItemRangeRemoved(int i3, int i10) {
        this.mObservable.f(i3, i10);
    }

    public final void notifyItemRemoved(int i3) {
        this.mObservable.f(i3, 1);
    }

    public abstract void onBindViewHolder(M0 m2, int i3);

    public void onBindViewHolder(M0 m2, int i3, List<Object> list) {
        onBindViewHolder(m2, i3);
    }

    public abstract M0 onCreateViewHolder(ViewGroup viewGroup, int i3);

    public boolean onFailedToRecycleView(M0 m2) {
        return false;
    }

    public void registerAdapterDataObserver(AbstractC0983h0 abstractC0983h0) {
        this.mObservable.registerObserver(abstractC0983h0);
    }

    public void setHasStableIds(boolean z10) {
        if (hasObservers()) {
            throw new IllegalStateException("Cannot change whether this adapter has stable IDs while the adapter has registered observers.");
        }
        this.mHasStableIds = z10;
    }

    public void setStateRestorationPolicy(RecyclerView$Adapter$StateRestorationPolicy recyclerView$Adapter$StateRestorationPolicy) {
        this.mStateRestorationPolicy = recyclerView$Adapter$StateRestorationPolicy;
        this.mObservable.g();
    }

    public void unregisterAdapterDataObserver(AbstractC0983h0 abstractC0983h0) {
        this.mObservable.unregisterObserver(abstractC0983h0);
    }

    public final void notifyItemChanged(int i3, Object obj) {
        this.mObservable.d(i3, 1, obj);
    }

    public final void notifyItemRangeChanged(int i3, int i10, Object obj) {
        this.mObservable.d(i3, i10, obj);
    }

    public void onAttachedToRecyclerView(RecyclerView recyclerView) {
    }

    public void onDetachedFromRecyclerView(RecyclerView recyclerView) {
    }

    public void onViewAttachedToWindow(M0 m2) {
    }

    public void onViewDetachedFromWindow(M0 m2) {
    }

    public void onViewRecycled(M0 m2) {
    }
}

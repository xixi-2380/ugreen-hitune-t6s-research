package com.luck.picture.lib.animators;

import android.animation.Animator;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import androidx.recyclerview.widget.AbstractC0979f0;
import androidx.recyclerview.widget.AbstractC0983h0;
import androidx.recyclerview.widget.M0;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class BaseAnimationAdapter extends AbstractC0979f0 {
    private AbstractC0979f0 mAdapter;
    private int mDuration = 250;
    private Interpolator mInterpolator = new LinearInterpolator();
    private int mLastPosition = -1;
    private boolean isFirstOnly = true;

    public BaseAnimationAdapter(AbstractC0979f0 abstractC0979f0) {
        this.mAdapter = abstractC0979f0;
    }

    public abstract Animator[] getAnimators(View view);

    @Override // androidx.recyclerview.widget.AbstractC0979f0
    public int getItemCount() {
        return this.mAdapter.getItemCount();
    }

    @Override // androidx.recyclerview.widget.AbstractC0979f0
    public long getItemId(int i3) {
        return this.mAdapter.getItemId(i3);
    }

    @Override // androidx.recyclerview.widget.AbstractC0979f0
    public int getItemViewType(int i3) {
        return this.mAdapter.getItemViewType(i3);
    }

    public AbstractC0979f0 getWrappedAdapter() {
        return this.mAdapter;
    }

    @Override // androidx.recyclerview.widget.AbstractC0979f0
    public void onAttachedToRecyclerView(RecyclerView recyclerView) {
        super.onAttachedToRecyclerView(recyclerView);
        this.mAdapter.onAttachedToRecyclerView(recyclerView);
    }

    @Override // androidx.recyclerview.widget.AbstractC0979f0
    public void onBindViewHolder(M0 m2, int i3) {
        this.mAdapter.onBindViewHolder(m2, i3);
        int adapterPosition = m2.getAdapterPosition();
        if (this.isFirstOnly && adapterPosition <= this.mLastPosition) {
            ViewHelper.clear(m2.itemView);
            return;
        }
        for (Animator animator : getAnimators(m2.itemView)) {
            animator.setDuration(this.mDuration).start();
            animator.setInterpolator(this.mInterpolator);
        }
        this.mLastPosition = adapterPosition;
    }

    @Override // androidx.recyclerview.widget.AbstractC0979f0
    public M0 onCreateViewHolder(ViewGroup viewGroup, int i3) {
        return this.mAdapter.onCreateViewHolder(viewGroup, i3);
    }

    @Override // androidx.recyclerview.widget.AbstractC0979f0
    public void onDetachedFromRecyclerView(RecyclerView recyclerView) {
        super.onDetachedFromRecyclerView(recyclerView);
        this.mAdapter.onDetachedFromRecyclerView(recyclerView);
    }

    @Override // androidx.recyclerview.widget.AbstractC0979f0
    public void onViewAttachedToWindow(M0 m2) {
        super.onViewAttachedToWindow(m2);
        this.mAdapter.onViewAttachedToWindow(m2);
    }

    @Override // androidx.recyclerview.widget.AbstractC0979f0
    public void onViewDetachedFromWindow(M0 m2) {
        super.onViewDetachedFromWindow(m2);
        this.mAdapter.onViewDetachedFromWindow(m2);
    }

    @Override // androidx.recyclerview.widget.AbstractC0979f0
    public void onViewRecycled(M0 m2) {
        this.mAdapter.onViewRecycled(m2);
        super.onViewRecycled(m2);
    }

    @Override // androidx.recyclerview.widget.AbstractC0979f0
    public void registerAdapterDataObserver(AbstractC0983h0 abstractC0983h0) {
        super.registerAdapterDataObserver(abstractC0983h0);
        this.mAdapter.registerAdapterDataObserver(abstractC0983h0);
    }

    public void setDuration(int i3) {
        this.mDuration = i3;
    }

    public void setFirstOnly(boolean z10) {
        this.isFirstOnly = z10;
    }

    public void setInterpolator(Interpolator interpolator) {
        this.mInterpolator = interpolator;
    }

    public void setStartPosition(int i3) {
        this.mLastPosition = i3;
    }

    @Override // androidx.recyclerview.widget.AbstractC0979f0
    public void unregisterAdapterDataObserver(AbstractC0983h0 abstractC0983h0) {
        super.unregisterAdapterDataObserver(abstractC0983h0);
        this.mAdapter.unregisterAdapterDataObserver(abstractC0983h0);
    }
}

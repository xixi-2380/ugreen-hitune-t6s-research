package com.jieli.component.base;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import androidx.fragment.app.AbstractC0924k0;
import androidx.fragment.app.C0903a;
import androidx.fragment.app.H;
import com.jieli.component.callbacks.OnFragmentLifeCircle;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class Jl_BaseFragment extends H {
    protected String TAG = getClass().getSimpleName();
    private Bundle bundle;
    private OnFragmentLifeCircle mOnFragmentLifeCircle;

    public void changeFragment(int i3, H h10, String str) {
        if (h10 == null || !isAdded() || isDetached()) {
            return;
        }
        AbstractC0924k0 childFragmentManager = getChildFragmentManager();
        childFragmentManager.getClass();
        C0903a c0903a = new C0903a(childFragmentManager);
        if (TextUtils.isEmpty(str)) {
            c0903a.e(i3, h10, null);
        } else {
            c0903a.e(i3, h10, str);
        }
        c0903a.c(null);
        c0903a.j(true, true);
    }

    public Bundle getBundle() {
        return this.bundle;
    }

    @Override // androidx.fragment.app.H
    public void onDestroyView() {
        OnFragmentLifeCircle onFragmentLifeCircle = this.mOnFragmentLifeCircle;
        if (onFragmentLifeCircle != null) {
            onFragmentLifeCircle.onDestroyView(this, getActivity());
        }
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.H
    public void onHiddenChanged(boolean z10) {
        super.onHiddenChanged(z10);
        OnFragmentLifeCircle onFragmentLifeCircle = this.mOnFragmentLifeCircle;
        if (onFragmentLifeCircle != null) {
            if (z10) {
                onFragmentLifeCircle.onHidden(this, getActivity());
            } else {
                onFragmentLifeCircle.onShow(this, getActivity());
            }
        }
    }

    @Override // androidx.fragment.app.H
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        OnFragmentLifeCircle onFragmentLifeCircle = this.mOnFragmentLifeCircle;
        if (onFragmentLifeCircle != null) {
            onFragmentLifeCircle.onActivityCreated(this, getActivity());
        }
    }

    public void setBundle(Bundle bundle) {
        this.bundle = bundle;
    }

    public void setOnFragmentLifeCircle(OnFragmentLifeCircle onFragmentLifeCircle) {
        this.mOnFragmentLifeCircle = onFragmentLifeCircle;
    }

    public void changeFragment(int i3, H h10) {
        changeFragment(i3, h10, null);
    }
}

package com.ugreen.webview.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.ugreen.common.view.RotatingImageView;
import com.ugreen.webview.R;
import p015b1.a;
import p095h3.d;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class DialogLoadingBinding implements a {
    public final RotatingImageView loadingProgress;
    public final TextView loadingText;
    private final LinearLayout rootView;

    private DialogLoadingBinding(LinearLayout linearLayout, RotatingImageView rotatingImageView, TextView textView) {
        this.rootView = linearLayout;
        this.loadingProgress = rotatingImageView;
        this.loadingText = textView;
    }

    public static DialogLoadingBinding bind(View view) {
        int i3 = R.id.loading_progress;
        RotatingImageView rotatingImageView = (RotatingImageView) d.t(i3, view);
        if (rotatingImageView != null) {
            i3 = R.id.loading_text;
            TextView textView = (TextView) d.t(i3, view);
            if (textView != null) {
                return new DialogLoadingBinding((LinearLayout) view, rotatingImageView, textView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i3)));
    }

    public static DialogLoadingBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static DialogLoadingBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(R.layout.dialog_loading, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // p015b1.a
    public LinearLayout getRoot() {
        return this.rootView;
    }
}

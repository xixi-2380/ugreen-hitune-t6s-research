package com.ugreen.iot.adapter;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.M0;
import com.ugreen.iot.R;

/* JADX INFO: renamed from: com.ugreen.iot.adapter.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class C1548l extends M0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ImageView f28305a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final TextView f28306b;

    public C1548l(View view) {
        super(view);
        View viewFindViewById = view.findViewById(R.id.ivActionIcon);
        kotlin.jvm.internal.h.f(viewFindViewById, "findViewById(...)");
        this.f28305a = (ImageView) viewFindViewById;
        View viewFindViewById2 = view.findViewById(R.id.tvActionText);
        kotlin.jvm.internal.h.f(viewFindViewById2, "findViewById(...)");
        this.f28306b = (TextView) viewFindViewById2;
    }
}

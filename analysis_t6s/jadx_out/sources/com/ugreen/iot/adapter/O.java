package com.ugreen.iot.adapter;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.M0;
import com.ugreen.iot.R;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class O extends M0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TextView f28261a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final TextView f28262b;
    public final ImageView c;

    public O(View view) {
        super(view);
        View viewFindViewById = view.findViewById(R.id.tvName);
        kotlin.jvm.internal.h.f(viewFindViewById, "findViewById(...)");
        this.f28261a = (TextView) viewFindViewById;
        View viewFindViewById2 = view.findViewById(R.id.tv_mac);
        kotlin.jvm.internal.h.f(viewFindViewById2, "findViewById(...)");
        this.f28262b = (TextView) viewFindViewById2;
        View viewFindViewById3 = view.findViewById(R.id.ivDevice);
        kotlin.jvm.internal.h.f(viewFindViewById3, "findViewById(...)");
        this.c = (ImageView) viewFindViewById3;
    }
}

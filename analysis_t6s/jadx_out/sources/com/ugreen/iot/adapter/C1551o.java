package com.ugreen.iot.adapter;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.M0;
import com.ugreen.iot.R;

/* JADX INFO: renamed from: com.ugreen.iot.adapter.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class C1551o extends M0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ImageView f28312a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final TextView f28313b;

    public C1551o(View view) {
        super(view);
        View viewFindViewById = view.findViewById(R.id.ivMoreActionIcon);
        kotlin.jvm.internal.h.f(viewFindViewById, "findViewById(...)");
        this.f28312a = (ImageView) viewFindViewById;
        View viewFindViewById2 = view.findViewById(R.id.tvMoreActionText);
        kotlin.jvm.internal.h.f(viewFindViewById2, "findViewById(...)");
        this.f28313b = (TextView) viewFindViewById2;
    }
}

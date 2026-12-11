package com.ugreen.iot.adapter;

import android.view.View;
import androidx.recyclerview.widget.M0;
import com.ugreen.iot.R;
import com.ugreen.uikit.widget.UListItemView;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class U extends M0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final UListItemView f28269a;

    public U(View view) {
        super(view);
        View viewFindViewById = view.findViewById(R.id.uLvSingleSelect);
        kotlin.jvm.internal.h.f(viewFindViewById, "findViewById(...)");
        this.f28269a = (UListItemView) viewFindViewById;
    }
}

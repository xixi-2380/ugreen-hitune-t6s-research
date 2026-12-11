package com.ugreen.iot.ui.dialog;

import android.app.Dialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.ugreen.iot.R;

/* JADX INFO: renamed from: com.ugreen.iot.ui.dialog.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC1578d extends M4.j {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f28584b;
    public final int c = -2;

    public AbstractC1578d(int i3) {
        this.f28584b = i3;
    }

    @Override // M4.j, p107i.B, androidx.fragment.app.DialogInterfaceOnCancelListenerC0938w
    public final Dialog onCreateDialog(Bundle bundle) {
        M4.i iVar = new M4.i(requireContext(), R.style.BottomSheet_NoNavOverlap);
        iVar.setOnShowListener(new DialogInterfaceOnShowListenerC1576b(this, 1));
        return iVar;
    }

    @Override // androidx.fragment.app.H
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        kotlin.jvm.internal.h.g(inflater, "inflater");
        return inflater.inflate(this.f28584b, viewGroup, false);
    }
}

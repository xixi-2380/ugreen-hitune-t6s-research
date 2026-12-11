package com.ugreen.uikit.dialog;

import android.app.Dialog;
import android.os.Bundle;
import androidx.fragment.app.AbstractC0924k0;
import androidx.fragment.app.C0903a;
import com.ugreen.iot.R;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static f0 f29737a;

    public static P a(CharSequence charSequence, int i3, boolean z10, int i10, int i11, CharSequence charSequence2, int i12, CharSequence charSequence3, int i13, String str, Integer num, int i14) {
        CharSequence charSequence4 = (i14 & 1) != 0 ? null : charSequence;
        int i15 = (i14 & 2) != 0 ? 0 : i3;
        boolean z11 = (i14 & 4) != 0 ? false : z10;
        int i16 = (i14 & 16) != 0 ? 0 : i10;
        int i17 = (i14 & 32) != 0 ? 0 : i11;
        CharSequence charSequence5 = (i14 & 64) != 0 ? null : charSequence2;
        int i18 = (i14 & 128) != 0 ? 0 : i12;
        CharSequence charSequence6 = (i14 & 512) != 0 ? null : charSequence3;
        int i19 = (i14 & 1024) != 0 ? 0 : i13;
        String str2 = (i14 & 2048) != 0 ? null : str;
        int i20 = (i14 & 4096) != 0 ? 0 : R.string.cancel;
        boolean z12 = (i14 & 8192) != 0;
        Integer num2 = (131072 & i14) != 0 ? null : num;
        int i21 = (i14 & 262144) == 0 ? 2 : 0;
        P p3 = new P();
        CharSequence charSequence7 = charSequence5;
        S.y(p3, 0, charSequence4, i15, z11, charSequence6, i19, str2, i20, z12, null, num2, i21, 1);
        Bundle arguments = p3.getArguments();
        Bundle bundleD = com.bumptech.glide.c.d(new Pair("arg_image_source", null), new Pair("arg_image_res", Integer.valueOf(i16)), new Pair("arg_lottie_res", Integer.valueOf(i17)), new Pair("arg_content", charSequence7), new Pair("arg_content_res", Integer.valueOf(i18)), new Pair("arg_content_gravity", 17));
        bundleD.putAll(arguments);
        p3.setArguments(bundleD);
        return p3;
    }

    public static Y b(int i3, String str, String str2, List devices, boolean z10) {
        boolean z11 = (i3 & 128) != 0 ? false : z10;
        kotlin.jvm.internal.h.g(devices, "devices");
        if (devices.isEmpty()) {
            throw new IllegalArgumentException("devices must not be empty");
        }
        List listE1 = kotlin.collections.s.e1(devices);
        int iQ = p000a.a.q(0, kotlin.collections.t.Z(listE1));
        Y y6 = new Y();
        y6.f29710o = listE1;
        y6.f29711p = iQ;
        S.y(y6, 0, str, 0, true, str2, 0, null, 0, true, null, 100, 0, 124097);
        Bundle arguments = y6.getArguments();
        Bundle bundleD = com.bumptech.glide.c.d(new Pair("arg_device_found_dialog_devices", new ArrayList(listE1)), new Pair("arg_device_found_dialog_init_position", Integer.valueOf(iQ)), new Pair("arg_device_found_dialog_show_mac_address", Boolean.valueOf(z11)));
        bundleD.putAll(arguments);
        y6.setArguments(bundleD);
        return y6;
    }

    public static c0 c(String str, String str2, String str3, String str4, p119ic.i iVar, String str5) {
        c0 c0Var = new c0();
        S.y(c0Var, R.layout.uikit_dialog_input, str, 0, true, str5, 0, null, 0, true, null, null, 0, 122880);
        Bundle arguments = c0Var.getArguments();
        Bundle bundleD = com.bumptech.glide.c.d(new Pair("arg_input_text", str2), new Pair("arg_input_text_res", 0), new Pair("arg_hint", str3), new Pair("arg_hint_res", 0), new Pair("arg_input_tip", null), new Pair("arg_input_tip_res", 0), new Pair("arg_error_text", str4), new Pair("arg_error_text_res", 0), new Pair("arg_input_type", 1), new Pair("arg_clear_icon_show", true), new Pair("arg_show_keyboard", true));
        bundleD.putInt("arg_input_length_range_start", iVar.f31153a);
        bundleD.putInt("arg_input_length_range_end", iVar.f31154b);
        bundleD.putAll(arguments);
        c0Var.setArguments(bundleD);
        return c0Var;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x005c  */
    public static void d(AbstractC0924k0 abstractC0924k0, int i3) {
        boolean z10;
        boolean zX;
        f0 f0Var = f29737a;
        if (f0Var == null) {
            z10 = false;
        } else {
            Bundle arguments = f0Var.getArguments();
            if (arguments == null) {
                arguments = new Bundle();
            }
            arguments.putInt("arg_loading_text_res", i3);
            arguments.putBoolean("arg_cancelable", false);
            arguments.remove("arg_loading_text");
            f0Var.setArguments(arguments);
            if (f0Var.isAdded()) {
                Dialog dialog = f0Var.getDialog();
                if (dialog != null) {
                    dialog.setCancelable(false);
                }
                Dialog dialog2 = f0Var.getDialog();
                if (dialog2 != null) {
                    dialog2.setCanceledOnTouchOutside(false);
                }
            }
            if (!f0Var.isAdded() || f0Var.getView() == null) {
                zX = false;
            } else {
                CharSequence text = f0Var.getText(i3);
                kotlin.jvm.internal.h.f(text, "getText(...)");
                zX = f0Var.x(text);
            }
            if (zX) {
                z10 = true;
            } else {
                z10 = false;
            }
        }
        if (z10) {
            return;
        }
        f0 f0Var2 = f29737a;
        if (f0Var2 != null) {
            f0Var2.dismissAllowingStateLoss();
        }
        f0 f0Var3 = new f0();
        Bundle bundle = new Bundle();
        bundle.putInt("arg_loading_text_res", i3);
        bundle.putBoolean("arg_cancelable", false);
        f0Var3.setArguments(bundle);
        f29737a = f0Var3;
        androidx.fragment.app.H hE = abstractC0924k0.E("ULoadingDialog");
        if (hE != null) {
            C0903a c0903a = new C0903a(abstractC0924k0);
            c0903a.o(hE);
            c0903a.k();
        }
        C0903a c0903a2 = new C0903a(abstractC0924k0);
        c0903a2.d(0, f0Var3, "ULoadingDialog", 1);
        c0903a2.k();
    }
}

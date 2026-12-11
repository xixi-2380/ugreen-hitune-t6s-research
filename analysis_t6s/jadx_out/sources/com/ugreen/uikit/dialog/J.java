package com.ugreen.uikit.dialog;

import android.os.Bundle;
import com.ugreen.iot.R;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class J {
    public static UActionSheet a(List items, String str, int i3, String str2, UActionSheet.Mode mode, int i10) {
        String str3 = (i10 & 2) != 0 ? null : str;
        int i11 = (i10 & 4) != 0 ? 0 : i3;
        boolean z10 = (i10 & 32) == 0;
        int i12 = (i10 & 128) != 0 ? 0 : R.string.search_country_region;
        String str4 = (i10 & 512) != 0 ? null : str2;
        int i13 = (i10 & 1024) != 0 ? 0 : R.string.confirm;
        boolean z11 = (i10 & 8192) != 0;
        boolean z12 = (i10 & 16384) != 0;
        kotlin.jvm.internal.h.g(items, "items");
        kotlin.jvm.internal.h.g(mode, "mode");
        boolean z13 = true;
        UActionSheet uActionSheet = new UActionSheet();
        if (mode == UActionSheet.Mode.INSTANT) {
            z13 = false;
        }
        S.y(uActionSheet, R.layout.uikit_dialog_action_sheet, str3, i11, true, z13 ? str4 : null, z13 ? i13 : 0, null, 0, z12, null, null, 0, 126144);
        Bundle arguments = uActionSheet.getArguments();
        Bundle bundleD = com.bumptech.glide.c.d(new Pair("arg_action_sheet_items", new ArrayList(items)), new Pair("arg_action_sheet_content", null), new Pair("arg_action_sheet_content_res", 0), new Pair("arg_action_sheet_search_show", Boolean.valueOf(z10)), new Pair("arg_action_sheet_search_hint", null), new Pair("arg_action_sheet_search_hint_res", Integer.valueOf(i12)), new Pair("arg_action_sheet_mode", mode.name()), new Pair("arg_action_sheet_select_on_item_click", Boolean.valueOf(z11)));
        bundleD.putAll(arguments);
        uActionSheet.setArguments(bundleD);
        return uActionSheet;
    }
}

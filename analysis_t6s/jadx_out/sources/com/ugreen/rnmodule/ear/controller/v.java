package com.ugreen.rnmodule.ear.controller;

import android.app.Activity;
import com.ugreen.rnmodule.ear.C1699n;
import com.ugreen.rnmodule.ear.model.ShareAudioWithTextParams;
import com.ugreen.rnmodule.ear.model.ShareTextAsFileParams;
import kotlinx.coroutines.D;
import kotlinx.coroutines.L;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class v {
    public static void a(kotlinx.coroutines.B scope, Activity activity, ShareAudioWithTextParams params, C1699n c1699n) {
        kotlin.jvm.internal.h.g(scope, "scope");
        kotlin.jvm.internal.h.g(params, "params");
        String name = params.getName();
        if (kotlin.text.q.z0(name, ":", false)) {
            name = kotlin.text.x.s0(name, ":", "_");
        }
        D.A(scope, L.f35055b, null, new UGRNAIShareController$shareAudioWithText$1(activity, params, name, c1699n, null), 2);
    }

    public static void b(kotlinx.coroutines.B scope, Activity activity, ShareTextAsFileParams params, C1699n c1699n) {
        kotlin.jvm.internal.h.g(scope, "scope");
        kotlin.jvm.internal.h.g(params, "params");
        String fileName = params.getFileName();
        if (kotlin.text.q.z0(fileName, ":", false)) {
            fileName = kotlin.text.x.s0(fileName, ":", "_");
        }
        D.A(scope, L.f35055b, null, new UGRNAIShareController$shareTextAsFile$1(activity, params, fileName, c1699n, null), 2);
    }
}

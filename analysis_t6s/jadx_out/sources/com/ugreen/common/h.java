package com.ugreen.common;

import android.content.Context;
import com.tencent.mmkv.MMKV;
import com.ugreen.iot.base.MyApplication;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final w2.c f27662b = new w2.c(16);
    public static volatile h c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public MyApplication f27663a;

    public static MMKV b(h hVar, String id2) {
        kotlin.jvm.internal.h.g(id2, "id");
        if (MMKV.f26782f != null) {
            return MMKV.c(2, MMKV.getMMKVWithID(id2, 2, null, null, 0L), id2);
        }
        throw new IllegalStateException("You should Call MMKV.initialize() first.");
    }

    public final Context a() {
        MyApplication myApplication = this.f27663a;
        if (myApplication != null) {
            return myApplication;
        }
        kotlin.jvm.internal.h.n("mContext");
        throw null;
    }
}

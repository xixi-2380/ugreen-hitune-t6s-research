package androidx.compose.ui.graphics;

import android.graphics.Canvas;

/* JADX INFO: renamed from: androidx.compose.ui.graphics.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0722e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Canvas f11237a = new Canvas();

    public static final Canvas a(InterfaceC0735s interfaceC0735s) {
        kotlin.jvm.internal.h.e(interfaceC0735s, "null cannot be cast to non-null type androidx.compose.ui.graphics.AndroidCanvas");
        return ((C0721d) interfaceC0735s).f11234a;
    }
}

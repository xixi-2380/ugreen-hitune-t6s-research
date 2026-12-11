package com.ugreen.uikit.dialog;

import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.flow.AbstractC2086k;

/* JADX INFO: renamed from: com.ugreen.uikit.dialog.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class C1711j implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29757a;

    public /* synthetic */ C1711j(int i3) {
        this.f29757a = i3;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f29757a) {
            case 0:
                return Boolean.valueOf(BaseDialogFragment$showFlowWithPriority$2.invokeSuspend$lambda$3(obj));
            case 1:
                return Boolean.valueOf(BaseDialogFragment$showFlowWithPriority$2.invokeSuspend$lambda$4(obj));
            case 2:
                String it = (String) obj;
                kotlin.jvm.internal.h.g(it, "it");
                return AbstractC2086k.b(0, 16, null, 5);
            default:
                kotlin.jvm.internal.h.g((C1713l) obj, "<this>");
                return kotlin.m.f33901a;
        }
    }
}

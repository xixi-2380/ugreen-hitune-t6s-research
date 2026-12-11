package io.mimi.sdk.testflow.util;

import io.mimi.sdk.core.model.tests.MimiTestType;
import io.mimi.sdk.testflow.activity.TestType;
import kotlin.NoWhenBranchMatchedException;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class i {
    public static final TestType a(MimiTestType mimiTestType) {
        kotlin.jvm.internal.h.g(mimiTestType, "<this>");
        int i3 = h.f32551b[mimiTestType.ordinal()];
        if (i3 == 1) {
            return TestType.MT;
        }
        if (i3 == 2) {
            return TestType.PTT;
        }
        throw new NoWhenBranchMatchedException();
    }
}

package io.mimi.sdk.profile.results.ptt;

import io.mimi.sdk.core.model.tests.MimiTestResults;
import java.util.Iterator;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class c {
    public static final MimiTestResults.MimiPTTTestResultData a(MimiTestResults.MimiPTTTestResult mimiPTTTestResult, MimiTestResults.EarType side) {
        Object next;
        h.g(side, "side");
        Iterator<T> it = mimiPTTTestResult.getResults().iterator();
        while (it.hasNext()) {
            next = it.next();
            if (((MimiTestResults.MimiPTTTestResultData) next).getEar() == side) {
                return (MimiTestResults.MimiPTTTestResultData) next;
            }
        }
        next = null;
        return (MimiTestResults.MimiPTTTestResultData) next;
    }
}

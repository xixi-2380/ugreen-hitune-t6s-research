package sb;

import io.mimi.sdk.core.model.tests.MimiTestResults;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MimiTestResults.MimiPTTTestResult f37696a;

    public b(MimiTestResults.MimiPTTTestResult mimiPTTTestResult) {
        this.f37696a = mimiPTTTestResult;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof b) && h.b(this.f37696a, ((b) obj).f37696a);
    }

    public final int hashCode() {
        return this.f37696a.hashCode();
    }

    public final String toString() {
        return "PTT(pttTestResult=" + this.f37696a + ')';
    }
}

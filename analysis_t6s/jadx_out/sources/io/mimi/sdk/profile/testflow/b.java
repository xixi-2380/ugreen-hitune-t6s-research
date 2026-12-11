package io.mimi.sdk.profile.testflow;

import androidx.p011lifecycle.A;
import io.mimi.sdk.core.model.personalization.PersonalizationVisualization;
import io.mimi.sdk.core.model.tests.MimiTestResult;
import io.mimi.sdk.core.model.tests.MimiTestResults;
import io.mimi.sdk.core.model.tests.response.MimiSubmitHearingTestResponse;
import io.mimi.sdk.profile.MimiProfileFragment;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.h;
import kotlin.m;
import kotlinx.coroutines.D;
import sb.d;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class b {
    public static final void a(MimiProfileFragment mimiProfileFragment, Function1 function1, final Function1 function2) {
        D.A(A.h(mimiProfileFragment), null, null, new TestFlowLauncherKt$startTestFlow$3(function1, mimiProfileFragment, new Function1() { // from class: io.mimi.sdk.profile.testflow.TestFlowLauncherKt$startTestFlowForVisualization$2
            {
                super(1);
            }

            public final void invoke(TestFlowResultData it) {
                PersonalizationVisualization personalizationVisualization;
                h.g(it, "it");
                int i3 = d.f37697a[it.getSelectedTest().ordinal()];
                Object aVar = null;
                if (i3 == 1) {
                    MimiSubmitHearingTestResponse embeddedSubmitResponse = it.getEmbeddedSubmitResponse();
                    if (embeddedSubmitResponse != null && (personalizationVisualization = embeddedSubmitResponse.getPersonalizationVisualization()) != null) {
                        aVar = new sb.a(personalizationVisualization);
                    }
                } else if (i3 == 2) {
                    MimiSubmitHearingTestResponse embeddedSubmitResponse2 = it.getEmbeddedSubmitResponse();
                    MimiTestResult testResult = embeddedSubmitResponse2 != null ? embeddedSubmitResponse2.getTestResult() : null;
                    MimiTestResults.MimiPTTTestResult mimiPTTTestResult = testResult instanceof MimiTestResults.MimiPTTTestResult ? (MimiTestResults.MimiPTTTestResult) testResult : null;
                    if (mimiPTTTestResult != null) {
                        aVar = new sb.b(mimiPTTTestResult);
                    }
                }
                if (aVar != null) {
                    function2.invoke(aVar);
                }
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((TestFlowResultData) obj);
                return m.f33901a;
            }
        }, null), 3);
    }
}

package io.mimi.sdk.profile.testflow;

import com.squareup.moshi.l;
import io.mimi.sdk.core.model.tests.response.MimiSubmitHearingTestResponse;
import io.mimi.sdk.testflow.activity.TestType;
import kotlin.Metadata;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@p080g.a
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0019"}, d2 = {"Lio/mimi/sdk/profile/testflow/TestFlowResultData;", "", "selectedTest", "Lio/mimi/sdk/testflow/activity/TestType;", "embeddedSubmitResponse", "Lio/mimi/sdk/core/model/tests/response/MimiSubmitHearingTestResponse;", "(Lio/mimi/sdk/testflow/activity/TestType;Lio/mimi/sdk/core/model/tests/response/MimiSubmitHearingTestResponse;)V", "getEmbeddedSubmitResponse", "()Lio/mimi/sdk/core/model/tests/response/MimiSubmitHearingTestResponse;", "setEmbeddedSubmitResponse", "(Lio/mimi/sdk/core/model/tests/response/MimiSubmitHearingTestResponse;)V", "getSelectedTest", "()Lio/mimi/sdk/testflow/activity/TestType;", "setSelectedTest", "(Lio/mimi/sdk/testflow/activity/TestType;)V", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "libprofile_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@l(generateAdapter = true)
public final /* data */ class TestFlowResultData {
    private MimiSubmitHearingTestResponse embeddedSubmitResponse;
    private TestType selectedTest;

    public TestFlowResultData(TestType selectedTest, MimiSubmitHearingTestResponse mimiSubmitHearingTestResponse) {
        h.g(selectedTest, "selectedTest");
        this.selectedTest = selectedTest;
        this.embeddedSubmitResponse = mimiSubmitHearingTestResponse;
    }

    public static /* synthetic */ TestFlowResultData copy$default(TestFlowResultData testFlowResultData, TestType testType, MimiSubmitHearingTestResponse mimiSubmitHearingTestResponse, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            testType = testFlowResultData.selectedTest;
        }
        if ((i3 & 2) != 0) {
            mimiSubmitHearingTestResponse = testFlowResultData.embeddedSubmitResponse;
        }
        return testFlowResultData.copy(testType, mimiSubmitHearingTestResponse);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final TestType getSelectedTest() {
        return this.selectedTest;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final MimiSubmitHearingTestResponse getEmbeddedSubmitResponse() {
        return this.embeddedSubmitResponse;
    }

    public final TestFlowResultData copy(TestType selectedTest, MimiSubmitHearingTestResponse embeddedSubmitResponse) {
        h.g(selectedTest, "selectedTest");
        return new TestFlowResultData(selectedTest, embeddedSubmitResponse);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TestFlowResultData)) {
            return false;
        }
        TestFlowResultData testFlowResultData = (TestFlowResultData) other;
        return this.selectedTest == testFlowResultData.selectedTest && h.b(this.embeddedSubmitResponse, testFlowResultData.embeddedSubmitResponse);
    }

    public final MimiSubmitHearingTestResponse getEmbeddedSubmitResponse() {
        return this.embeddedSubmitResponse;
    }

    public final TestType getSelectedTest() {
        return this.selectedTest;
    }

    public int hashCode() {
        int iHashCode = this.selectedTest.hashCode() * 31;
        MimiSubmitHearingTestResponse mimiSubmitHearingTestResponse = this.embeddedSubmitResponse;
        return iHashCode + (mimiSubmitHearingTestResponse == null ? 0 : mimiSubmitHearingTestResponse.hashCode());
    }

    public final void setEmbeddedSubmitResponse(MimiSubmitHearingTestResponse mimiSubmitHearingTestResponse) {
        this.embeddedSubmitResponse = mimiSubmitHearingTestResponse;
    }

    public final void setSelectedTest(TestType testType) {
        h.g(testType, "<set-?>");
        this.selectedTest = testType;
    }

    public String toString() {
        return "TestFlowResultData(selectedTest=" + this.selectedTest + ", embeddedSubmitResponse=" + this.embeddedSubmitResponse + ')';
    }
}

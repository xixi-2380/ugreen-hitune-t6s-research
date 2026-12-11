package io.mimi.sdk.testflow.flowfactory;

import io.mimi.hte.EarSideType;
import io.mimi.sdk.core.model.headphones.Headphone;
import io.mimi.sdk.core.model.tests.HearingTest;
import io.mimi.sdk.core.model.tests.response.MimiSubmitHearingTestResponse;
import io.mimi.sdk.testflow.activity.TestType;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@p080g.a
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BI\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u001a\u0010\u0006\u001a\u0016\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u0007j\u0004\u0018\u0001`\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\u0002\u0010\u000fJ\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001d\u0010\u001c\u001a\u0016\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u0007j\u0004\u0018\u0001`\nHÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\fHÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u000eHÆ\u0003JW\u0010\u001f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u001c\b\u0002\u0010\u0006\u001a\u0016\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u0007j\u0004\u0018\u0001`\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000eHÆ\u0001J\u0013\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010#\u001a\u00020$HÖ\u0001J\t\u0010%\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R%\u0010\u0006\u001a\u0016\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u0007j\u0004\u0018\u0001`\n¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019¨\u0006&"}, d2 = {"Lio/mimi/sdk/testflow/flowfactory/TestFlowResponse;", "", "hteVersion", "", "usedHeadphone", "Lio/mimi/sdk/core/model/headphones/Headphone;", "hearingTestResults", "", "Lio/mimi/hte/EarSideType;", "Lio/mimi/sdk/core/model/tests/HearingTest$TestRun;", "Lio/mimi/sdk/testflow/flowfactory/HearingTestResults;", "selectedTest", "Lio/mimi/sdk/testflow/activity/TestType;", "embeddedSubmitResponse", "Lio/mimi/sdk/core/model/tests/response/MimiSubmitHearingTestResponse;", "(Ljava/lang/String;Lio/mimi/sdk/core/model/headphones/Headphone;Ljava/util/Map;Lio/mimi/sdk/testflow/activity/TestType;Lio/mimi/sdk/core/model/tests/response/MimiSubmitHearingTestResponse;)V", "getEmbeddedSubmitResponse", "()Lio/mimi/sdk/core/model/tests/response/MimiSubmitHearingTestResponse;", "getHearingTestResults", "()Ljava/util/Map;", "getHteVersion", "()Ljava/lang/String;", "getSelectedTest", "()Lio/mimi/sdk/testflow/activity/TestType;", "getUsedHeadphone", "()Lio/mimi/sdk/core/model/headphones/Headphone;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "libtestflow_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class TestFlowResponse {
    private final MimiSubmitHearingTestResponse embeddedSubmitResponse;
    private final Map<EarSideType, HearingTest.TestRun> hearingTestResults;
    private final String hteVersion;
    private final TestType selectedTest;
    private final Headphone usedHeadphone;

    public TestFlowResponse(String str, Headphone headphone, Map<EarSideType, HearingTest.TestRun> map, TestType testType, MimiSubmitHearingTestResponse mimiSubmitHearingTestResponse) {
        this.hteVersion = str;
        this.usedHeadphone = headphone;
        this.hearingTestResults = map;
        this.selectedTest = testType;
        this.embeddedSubmitResponse = mimiSubmitHearingTestResponse;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TestFlowResponse copy$default(TestFlowResponse testFlowResponse, String str, Headphone headphone, Map map, TestType testType, MimiSubmitHearingTestResponse mimiSubmitHearingTestResponse, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = testFlowResponse.hteVersion;
        }
        if ((i3 & 2) != 0) {
            headphone = testFlowResponse.usedHeadphone;
        }
        if ((i3 & 4) != 0) {
            map = testFlowResponse.hearingTestResults;
        }
        if ((i3 & 8) != 0) {
            testType = testFlowResponse.selectedTest;
        }
        if ((i3 & 16) != 0) {
            mimiSubmitHearingTestResponse = testFlowResponse.embeddedSubmitResponse;
        }
        MimiSubmitHearingTestResponse mimiSubmitHearingTestResponse2 = mimiSubmitHearingTestResponse;
        Map map2 = map;
        return testFlowResponse.copy(str, headphone, map2, testType, mimiSubmitHearingTestResponse2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getHteVersion() {
        return this.hteVersion;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Headphone getUsedHeadphone() {
        return this.usedHeadphone;
    }

    public final Map<EarSideType, HearingTest.TestRun> component3() {
        return this.hearingTestResults;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final TestType getSelectedTest() {
        return this.selectedTest;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final MimiSubmitHearingTestResponse getEmbeddedSubmitResponse() {
        return this.embeddedSubmitResponse;
    }

    public final TestFlowResponse copy(String hteVersion, Headphone usedHeadphone, Map<EarSideType, HearingTest.TestRun> hearingTestResults, TestType selectedTest, MimiSubmitHearingTestResponse embeddedSubmitResponse) {
        return new TestFlowResponse(hteVersion, usedHeadphone, hearingTestResults, selectedTest, embeddedSubmitResponse);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TestFlowResponse)) {
            return false;
        }
        TestFlowResponse testFlowResponse = (TestFlowResponse) other;
        return kotlin.jvm.internal.h.b(this.hteVersion, testFlowResponse.hteVersion) && kotlin.jvm.internal.h.b(this.usedHeadphone, testFlowResponse.usedHeadphone) && kotlin.jvm.internal.h.b(this.hearingTestResults, testFlowResponse.hearingTestResults) && this.selectedTest == testFlowResponse.selectedTest && kotlin.jvm.internal.h.b(this.embeddedSubmitResponse, testFlowResponse.embeddedSubmitResponse);
    }

    public final MimiSubmitHearingTestResponse getEmbeddedSubmitResponse() {
        return this.embeddedSubmitResponse;
    }

    public final Map<EarSideType, HearingTest.TestRun> getHearingTestResults() {
        return this.hearingTestResults;
    }

    public final String getHteVersion() {
        return this.hteVersion;
    }

    public final TestType getSelectedTest() {
        return this.selectedTest;
    }

    public final Headphone getUsedHeadphone() {
        return this.usedHeadphone;
    }

    public int hashCode() {
        String str = this.hteVersion;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Headphone headphone = this.usedHeadphone;
        int iHashCode2 = (iHashCode + (headphone == null ? 0 : headphone.hashCode())) * 31;
        Map<EarSideType, HearingTest.TestRun> map = this.hearingTestResults;
        int iHashCode3 = (iHashCode2 + (map == null ? 0 : map.hashCode())) * 31;
        TestType testType = this.selectedTest;
        int iHashCode4 = (iHashCode3 + (testType == null ? 0 : testType.hashCode())) * 31;
        MimiSubmitHearingTestResponse mimiSubmitHearingTestResponse = this.embeddedSubmitResponse;
        return iHashCode4 + (mimiSubmitHearingTestResponse != null ? mimiSubmitHearingTestResponse.hashCode() : 0);
    }

    public String toString() {
        return "TestFlowResponse(hteVersion=" + this.hteVersion + ", usedHeadphone=" + this.usedHeadphone + ", hearingTestResults=" + this.hearingTestResults + ", selectedTest=" + this.selectedTest + ", embeddedSubmitResponse=" + this.embeddedSubmitResponse + ')';
    }
}

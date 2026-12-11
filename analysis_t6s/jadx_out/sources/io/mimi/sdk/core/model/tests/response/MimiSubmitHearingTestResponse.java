package io.mimi.sdk.core.model.tests.response;

import io.mimi.sdk.core.model.personalization.PersonalizationVisualization;
import io.mimi.sdk.core.model.tests.MimiTestResult;
import kotlin.Metadata;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0015"}, d2 = {"Lio/mimi/sdk/core/model/tests/response/MimiSubmitHearingTestResponse;", "", "testResult", "Lio/mimi/sdk/core/model/tests/MimiTestResult;", "personalizationVisualization", "Lio/mimi/sdk/core/model/personalization/PersonalizationVisualization;", "(Lio/mimi/sdk/core/model/tests/MimiTestResult;Lio/mimi/sdk/core/model/personalization/PersonalizationVisualization;)V", "getPersonalizationVisualization", "()Lio/mimi/sdk/core/model/personalization/PersonalizationVisualization;", "getTestResult", "()Lio/mimi/sdk/core/model/tests/MimiTestResult;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "libcore_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class MimiSubmitHearingTestResponse {
    private final PersonalizationVisualization personalizationVisualization;
    private final MimiTestResult testResult;

    public MimiSubmitHearingTestResponse(MimiTestResult testResult, PersonalizationVisualization personalizationVisualization) {
        h.g(testResult, "testResult");
        h.g(personalizationVisualization, "personalizationVisualization");
        this.testResult = testResult;
        this.personalizationVisualization = personalizationVisualization;
    }

    public static /* synthetic */ MimiSubmitHearingTestResponse copy$default(MimiSubmitHearingTestResponse mimiSubmitHearingTestResponse, MimiTestResult mimiTestResult, PersonalizationVisualization personalizationVisualization, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            mimiTestResult = mimiSubmitHearingTestResponse.testResult;
        }
        if ((i3 & 2) != 0) {
            personalizationVisualization = mimiSubmitHearingTestResponse.personalizationVisualization;
        }
        return mimiSubmitHearingTestResponse.copy(mimiTestResult, personalizationVisualization);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final MimiTestResult getTestResult() {
        return this.testResult;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final PersonalizationVisualization getPersonalizationVisualization() {
        return this.personalizationVisualization;
    }

    public final MimiSubmitHearingTestResponse copy(MimiTestResult testResult, PersonalizationVisualization personalizationVisualization) {
        h.g(testResult, "testResult");
        h.g(personalizationVisualization, "personalizationVisualization");
        return new MimiSubmitHearingTestResponse(testResult, personalizationVisualization);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MimiSubmitHearingTestResponse)) {
            return false;
        }
        MimiSubmitHearingTestResponse mimiSubmitHearingTestResponse = (MimiSubmitHearingTestResponse) other;
        return h.b(this.testResult, mimiSubmitHearingTestResponse.testResult) && h.b(this.personalizationVisualization, mimiSubmitHearingTestResponse.personalizationVisualization);
    }

    public final PersonalizationVisualization getPersonalizationVisualization() {
        return this.personalizationVisualization;
    }

    public final MimiTestResult getTestResult() {
        return this.testResult;
    }

    public int hashCode() {
        return this.personalizationVisualization.hashCode() + (this.testResult.hashCode() * 31);
    }

    public String toString() {
        return "MimiSubmitHearingTestResponse(testResult=" + this.testResult + ", personalizationVisualization=" + this.personalizationVisualization + ')';
    }
}

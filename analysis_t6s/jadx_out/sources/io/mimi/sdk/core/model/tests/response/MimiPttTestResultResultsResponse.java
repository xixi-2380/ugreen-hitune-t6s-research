package io.mimi.sdk.core.model.tests.response;

import D0.c;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B1\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0002\u0010\nJ\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000eJ\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000eJ\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0003JB\u0010\u0017\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0001¢\u0006\u0002\u0010\u0018J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cHÖ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\r\u0010\u000eR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\u0010\u0010\u000eR\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006 "}, d2 = {"Lio/mimi/sdk/core/model/tests/response/MimiPttTestResultResultsResponse;", "Lio/mimi/sdk/core/model/tests/response/MimiTestResultResultsResponse;", "overallHearingGrade", "", "overallHearingGradeWho2021", "earSymmetry", "Lio/mimi/sdk/core/model/tests/response/MimiTestResultEarSymmetryResponse;", "runsResults", "", "Lio/mimi/sdk/core/model/tests/response/MimiPttTestResultDataResponse;", "(Ljava/lang/Integer;Ljava/lang/Integer;Lio/mimi/sdk/core/model/tests/response/MimiTestResultEarSymmetryResponse;Ljava/util/List;)V", "getEarSymmetry", "()Lio/mimi/sdk/core/model/tests/response/MimiTestResultEarSymmetryResponse;", "getOverallHearingGrade", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getOverallHearingGradeWho2021", "getRunsResults", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/Integer;Ljava/lang/Integer;Lio/mimi/sdk/core/model/tests/response/MimiTestResultEarSymmetryResponse;Ljava/util/List;)Lio/mimi/sdk/core/model/tests/response/MimiPttTestResultResultsResponse;", "equals", "", "other", "", "hashCode", "toString", "", "libcore_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class MimiPttTestResultResultsResponse implements MimiTestResultResultsResponse {
    private final MimiTestResultEarSymmetryResponse earSymmetry;
    private final Integer overallHearingGrade;
    private final Integer overallHearingGradeWho2021;
    private final List<MimiPttTestResultDataResponse> runsResults;

    public MimiPttTestResultResultsResponse(Integer num, Integer num2, MimiTestResultEarSymmetryResponse mimiTestResultEarSymmetryResponse, List<MimiPttTestResultDataResponse> runsResults) {
        h.g(runsResults, "runsResults");
        this.overallHearingGrade = num;
        this.overallHearingGradeWho2021 = num2;
        this.earSymmetry = mimiTestResultEarSymmetryResponse;
        this.runsResults = runsResults;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MimiPttTestResultResultsResponse copy$default(MimiPttTestResultResultsResponse mimiPttTestResultResultsResponse, Integer num, Integer num2, MimiTestResultEarSymmetryResponse mimiTestResultEarSymmetryResponse, List list, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            num = mimiPttTestResultResultsResponse.overallHearingGrade;
        }
        if ((i3 & 2) != 0) {
            num2 = mimiPttTestResultResultsResponse.overallHearingGradeWho2021;
        }
        if ((i3 & 4) != 0) {
            mimiTestResultEarSymmetryResponse = mimiPttTestResultResultsResponse.earSymmetry;
        }
        if ((i3 & 8) != 0) {
            list = mimiPttTestResultResultsResponse.runsResults;
        }
        return mimiPttTestResultResultsResponse.copy(num, num2, mimiTestResultEarSymmetryResponse, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Integer getOverallHearingGrade() {
        return this.overallHearingGrade;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getOverallHearingGradeWho2021() {
        return this.overallHearingGradeWho2021;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final MimiTestResultEarSymmetryResponse getEarSymmetry() {
        return this.earSymmetry;
    }

    public final List<MimiPttTestResultDataResponse> component4() {
        return this.runsResults;
    }

    public final MimiPttTestResultResultsResponse copy(Integer overallHearingGrade, Integer overallHearingGradeWho2021, MimiTestResultEarSymmetryResponse earSymmetry, List<MimiPttTestResultDataResponse> runsResults) {
        h.g(runsResults, "runsResults");
        return new MimiPttTestResultResultsResponse(overallHearingGrade, overallHearingGradeWho2021, earSymmetry, runsResults);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MimiPttTestResultResultsResponse)) {
            return false;
        }
        MimiPttTestResultResultsResponse mimiPttTestResultResultsResponse = (MimiPttTestResultResultsResponse) other;
        return h.b(this.overallHearingGrade, mimiPttTestResultResultsResponse.overallHearingGrade) && h.b(this.overallHearingGradeWho2021, mimiPttTestResultResultsResponse.overallHearingGradeWho2021) && this.earSymmetry == mimiPttTestResultResultsResponse.earSymmetry && h.b(this.runsResults, mimiPttTestResultResultsResponse.runsResults);
    }

    @Override // io.mimi.sdk.core.model.tests.response.MimiTestResultResultsResponse
    public MimiTestResultEarSymmetryResponse getEarSymmetry() {
        return this.earSymmetry;
    }

    @Override // io.mimi.sdk.core.model.tests.response.MimiTestResultResultsResponse
    public Integer getOverallHearingGrade() {
        return this.overallHearingGrade;
    }

    @Override // io.mimi.sdk.core.model.tests.response.MimiTestResultResultsResponse
    public Integer getOverallHearingGradeWho2021() {
        return this.overallHearingGradeWho2021;
    }

    @Override // io.mimi.sdk.core.model.tests.response.MimiTestResultResultsResponse
    public List<MimiPttTestResultDataResponse> getRunsResults() {
        return this.runsResults;
    }

    public int hashCode() {
        Integer num = this.overallHearingGrade;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.overallHearingGradeWho2021;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        MimiTestResultEarSymmetryResponse mimiTestResultEarSymmetryResponse = this.earSymmetry;
        return this.runsResults.hashCode() + ((iHashCode2 + (mimiTestResultEarSymmetryResponse != null ? mimiTestResultEarSymmetryResponse.hashCode() : 0)) * 31);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("MimiPttTestResultResultsResponse(overallHearingGrade=");
        sb2.append(this.overallHearingGrade);
        sb2.append(", overallHearingGradeWho2021=");
        sb2.append(this.overallHearingGradeWho2021);
        sb2.append(", earSymmetry=");
        sb2.append(this.earSymmetry);
        sb2.append(", runsResults=");
        return c.o(sb2, this.runsResults, ')');
    }
}

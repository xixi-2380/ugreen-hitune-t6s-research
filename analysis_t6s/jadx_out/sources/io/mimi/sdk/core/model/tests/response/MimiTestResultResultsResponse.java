package io.mimi.sdk.core.model.tests.response;

import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001R\u0014\u0010\u0002\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0006\u001a\u0004\u0018\u00010\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u0004\u0018\u00010\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\tR\u0018\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rX¦\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lio/mimi/sdk/core/model/tests/response/MimiTestResultResultsResponse;", "", "earSymmetry", "Lio/mimi/sdk/core/model/tests/response/MimiTestResultEarSymmetryResponse;", "getEarSymmetry", "()Lio/mimi/sdk/core/model/tests/response/MimiTestResultEarSymmetryResponse;", "overallHearingGrade", "", "getOverallHearingGrade", "()Ljava/lang/Integer;", "overallHearingGradeWho2021", "getOverallHearingGradeWho2021", "runsResults", "", "Lio/mimi/sdk/core/model/tests/response/MimiTestResultDataResponse;", "getRunsResults", "()Ljava/util/List;", "libcore_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public interface MimiTestResultResultsResponse {
    MimiTestResultEarSymmetryResponse getEarSymmetry();

    Integer getOverallHearingGrade();

    Integer getOverallHearingGradeWho2021();

    List<MimiTestResultDataResponse> getRunsResults();
}

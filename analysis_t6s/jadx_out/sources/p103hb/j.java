package p103hb;

import io.mimi.sdk.core.model.tests.HearingGrade;
import io.mimi.sdk.core.model.tests.HearingGradeWho2021;
import io.mimi.sdk.core.model.tests.HearingTest;
import io.mimi.sdk.core.model.tests.MimiTestResult;
import io.mimi.sdk.core.model.tests.MimiTestResultEarSymmetry;
import io.mimi.sdk.core.model.tests.MimiTestResultIssue;
import io.mimi.sdk.core.model.tests.MimiTestResults;
import io.mimi.sdk.core.model.tests.response.MimiMtTestResultDataResponse;
import io.mimi.sdk.core.model.tests.response.MimiMtTestResultResponse;
import io.mimi.sdk.core.model.tests.response.MimiPttTestResultDataResponse;
import io.mimi.sdk.core.model.tests.response.MimiPttTestResultResponse;
import io.mimi.sdk.core.model.tests.response.MimiTestResultResponse;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.EmptyList;
import kotlin.collections.u;
import kotlin.jvm.internal.k;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class j {
    public static MimiTestResult a(MimiTestResultResponse mimiTestResultResponse) {
        if (mimiTestResultResponse instanceof MimiMtTestResultResponse) {
            MimiMtTestResultResponse mimiMtTestResultResponse = (MimiMtTestResultResponse) mimiTestResultResponse;
            String id2 = mimiMtTestResultResponse.getId();
            long timestamp = mimiMtTestResultResponse.getTimestamp();
            HearingGrade hearingGradeFromScore = HearingGrade.INSTANCE.fromScore(mimiMtTestResultResponse.getResults().getOverallHearingGrade());
            HearingGradeWho2021 hearingGradeWho2021FromScore = HearingGradeWho2021.INSTANCE.fromScore(mimiMtTestResultResponse.getResults().getOverallHearingGradeWho2021());
            HearingTest.Metadata metadata = mimiMtTestResultResponse.getMetadata();
            MimiTestResultEarSymmetry mimiTestResultEarSymmetryFromResponse$libcore_release = MimiTestResultEarSymmetry.INSTANCE.fromResponse$libcore_release(mimiMtTestResultResponse.getResults().getEarSymmetry());
            List<MimiMtTestResultDataResponse> runsResults = mimiMtTestResultResponse.getResults().getRunsResults();
            ArrayList arrayList = new ArrayList(u.h0(runsResults));
            for (MimiMtTestResultDataResponse mimiMtTestResultDataResponse : runsResults) {
                MimiTestResults.EarType ear = mimiMtTestResultDataResponse.getEar();
                HearingGrade hearingGradeFromScore2 = HearingGrade.INSTANCE.fromScore(mimiMtTestResultDataResponse.getHearingGrade());
                HearingGradeWho2021 hearingGradeWho2021FromScore2 = HearingGradeWho2021.INSTANCE.fromScore(mimiMtTestResultDataResponse.getHearingGradeWho2021());
                MimiTestResultIssue error = mimiMtTestResultDataResponse.getError();
                List<MimiTestResultIssue> warnings = mimiMtTestResultDataResponse.getWarnings();
                if (warnings == null) {
                    warnings = EmptyList.INSTANCE;
                }
                arrayList.add(new MimiTestResults.MimiMTTestResultData(ear, hearingGradeFromScore2, hearingGradeWho2021FromScore2, error, warnings));
            }
            return new MimiTestResults.MimiMTTestResult(id2, timestamp, hearingGradeFromScore, hearingGradeWho2021FromScore, metadata, mimiTestResultEarSymmetryFromResponse$libcore_release, arrayList);
        }
        if (!(mimiTestResultResponse instanceof MimiPttTestResultResponse)) {
            throw new IllegalStateException(("Unknown test result type " + k.f33897a.b(mimiTestResultResponse.getClass()).w()).toString());
        }
        MimiPttTestResultResponse mimiPttTestResultResponse = (MimiPttTestResultResponse) mimiTestResultResponse;
        String id3 = mimiPttTestResultResponse.getId();
        long timestamp2 = mimiPttTestResultResponse.getTimestamp();
        HearingGrade hearingGradeFromScore3 = HearingGrade.INSTANCE.fromScore(mimiPttTestResultResponse.getResults().getOverallHearingGrade());
        HearingGradeWho2021 hearingGradeWho2021FromScore3 = HearingGradeWho2021.INSTANCE.fromScore(mimiPttTestResultResponse.getResults().getOverallHearingGradeWho2021());
        HearingTest.Metadata metadata2 = mimiPttTestResultResponse.getMetadata();
        MimiTestResultEarSymmetry mimiTestResultEarSymmetryFromResponse$libcore_release2 = MimiTestResultEarSymmetry.INSTANCE.fromResponse$libcore_release(mimiPttTestResultResponse.getResults().getEarSymmetry());
        List<MimiPttTestResultDataResponse> runsResults2 = mimiPttTestResultResponse.getResults().getRunsResults();
        ArrayList arrayList2 = new ArrayList(u.h0(runsResults2));
        for (MimiPttTestResultDataResponse mimiPttTestResultDataResponse : runsResults2) {
            HearingGrade hearingGradeFromScore4 = HearingGrade.INSTANCE.fromScore(mimiPttTestResultDataResponse.getHearingGrade());
            Pair pair = i.f30834a[hearingGradeFromScore4.ordinal()] == 1 ? new Pair(null, null) : new Pair(mimiPttTestResultDataResponse.getHearingPercentage(), mimiPttTestResultDataResponse.getDbHearingLoss());
            Integer num = (Integer) pair.component1();
            Integer num2 = (Integer) pair.component2();
            MimiTestResults.EarType ear2 = mimiPttTestResultDataResponse.getEar();
            HearingGradeWho2021 hearingGradeWho2021FromScore4 = HearingGradeWho2021.INSTANCE.fromScore(mimiPttTestResultDataResponse.getHearingGradeWho2021());
            MimiTestResultIssue error2 = mimiPttTestResultDataResponse.getError();
            List<MimiTestResultIssue> warnings2 = mimiPttTestResultDataResponse.getWarnings();
            if (warnings2 == null) {
                warnings2 = EmptyList.INSTANCE;
            }
            List<MimiTestResultIssue> list = warnings2;
            List<MimiTestResults.PTTDataPoint> audiogram = mimiPttTestResultDataResponse.getAudiogram();
            if (audiogram == null) {
                audiogram = EmptyList.INSTANCE;
            }
            arrayList2.add(new MimiTestResults.MimiPTTTestResultData(num, num2, audiogram, ear2, hearingGradeFromScore4, hearingGradeWho2021FromScore4, error2, list));
        }
        return new MimiTestResults.MimiPTTTestResult(id3, timestamp2, hearingGradeFromScore3, hearingGradeWho2021FromScore3, metadata2, mimiTestResultEarSymmetryFromResponse$libcore_release2, arrayList2);
    }
}

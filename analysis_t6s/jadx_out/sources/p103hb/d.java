package p103hb;

import io.mimi.sdk.core.model.tests.MimiTestResult;
import io.mimi.sdk.core.model.tests.MimiTestResults;
import io.mimi.sdk.core.model.tests.response.MimiLatestTestResultsResponse;
import io.mimi.sdk.core.model.tests.response.MimiMtTestResultResponse;
import io.mimi.sdk.core.model.tests.response.MimiPttTestResultResponse;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class d {
    public d(j jVar) {
    }

    public final MimiTestResults a(MimiLatestTestResultsResponse latestTestResultsV2) {
        h.g(latestTestResultsV2, "latestTestResultsV2");
        MimiMtTestResultResponse mt = latestTestResultsV2.getMt();
        MimiTestResult mimiTestResultA = mt != null ? j.a(mt) : null;
        MimiTestResults.MimiMTTestResult mimiMTTestResult = mimiTestResultA instanceof MimiTestResults.MimiMTTestResult ? (MimiTestResults.MimiMTTestResult) mimiTestResultA : null;
        MimiPttTestResultResponse ptt = latestTestResultsV2.getPtt();
        MimiTestResult mimiTestResultA2 = ptt != null ? j.a(ptt) : null;
        return new MimiTestResults(mimiMTTestResult, mimiTestResultA2 instanceof MimiTestResults.MimiPTTTestResult ? (MimiTestResults.MimiPTTTestResult) mimiTestResultA2 : null);
    }
}

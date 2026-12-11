package p258ub;

import io.mimi.sdk.core.model.tests.MimiTestResultIssueReason;
import io.mimi.sdk.profile.results.model.TestResultIssueUiData;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import k7.a;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.s;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class b {
    public static final List a(a aVar) {
        TestResultIssueUiData testResultIssueUiData;
        h.g(aVar, "<this>");
        Set<MimiTestResultIssueReason> set = aVar.f37837a;
        ArrayList arrayList = new ArrayList();
        for (MimiTestResultIssueReason mimiTestResultIssueReason : set) {
            if (mimiTestResultIssueReason instanceof MimiTestResultIssueReason.UncalibratedHeadphones) {
                testResultIssueUiData = TestResultIssueUiData.UNCALIBRATED_HEADPHONES;
            } else if (mimiTestResultIssueReason instanceof MimiTestResultIssueReason.LoudEnvironment) {
                testResultIssueUiData = TestResultIssueUiData.LOUD_ENVIRONMENT;
            } else if (mimiTestResultIssueReason instanceof MimiTestResultIssueReason.AudiogramThresholdsClipped) {
                testResultIssueUiData = TestResultIssueUiData.ITEM_OUT_OF_BOUNDS;
            } else if (mimiTestResultIssueReason instanceof MimiTestResultIssueReason.VisualizationComputation ? true : h.b(mimiTestResultIssueReason, MimiTestResultIssueReason.VisualizationMissingData.INSTANCE) ? true : h.b(mimiTestResultIssueReason, MimiTestResultIssueReason.ValidationMissingData.INSTANCE) ? true : h.b(mimiTestResultIssueReason, MimiTestResultIssueReason.AudiogramTechnicalLimits.INSTANCE) ? true : h.b(mimiTestResultIssueReason, MimiTestResultIssueReason.MissingPTA4.INSTANCE) ? true : h.b(mimiTestResultIssueReason, MimiTestResultIssueReason.ReversalInterpolationError.INSTANCE) ? true : h.b(mimiTestResultIssueReason, MimiTestResultIssueReason.InsightComputationFailed.INSTANCE)) {
                testResultIssueUiData = TestResultIssueUiData.MISSING_DATA;
            } else if (mimiTestResultIssueReason instanceof MimiTestResultIssueReason.BluetoothAbsoluteVolumeUnknownHost) {
                testResultIssueUiData = TestResultIssueUiData.ABSOLUTE_VOLUME_UNKNOWN_HOST;
            } else {
                if (!(mimiTestResultIssueReason instanceof MimiTestResultIssueReason.UnsupportedTest ? true : mimiTestResultIssueReason instanceof MimiTestResultIssueReason.Unknown)) {
                    throw new NoWhenBranchMatchedException();
                }
                testResultIssueUiData = null;
            }
            if (testResultIssueUiData != null) {
                arrayList.add(testResultIssueUiData);
            }
        }
        return s.Y0(s.y0(arrayList), new a(5));
    }
}

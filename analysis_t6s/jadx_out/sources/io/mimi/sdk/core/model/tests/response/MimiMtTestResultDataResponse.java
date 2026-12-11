package io.mimi.sdk.core.model.tests.response;

import D0.c;
import com.quick.qt.analytics.pro.j;
import io.mimi.sdk.core.model.tests.MimiTestResultIssue;
import io.mimi.sdk.core.model.tests.MimiTestResults;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\n¢\u0006\u0002\u0010\u000bJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0011J\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0011J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\bHÆ\u0003J\u0011\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\nHÆ\u0003JN\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\nHÆ\u0001¢\u0006\u0002\u0010\u001cJ\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010 HÖ\u0003J\t\u0010!\u001a\u00020\u0005HÖ\u0001J\t\u0010\"\u001a\u00020#HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0016\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0010\u0010\u0011R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0013\u0010\u0011R\u001c\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\nX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006$"}, d2 = {"Lio/mimi/sdk/core/model/tests/response/MimiMtTestResultDataResponse;", "Lio/mimi/sdk/core/model/tests/response/MimiTestResultDataResponse;", "ear", "Lio/mimi/sdk/core/model/tests/MimiTestResults$EarType;", "hearingGrade", "", "hearingGradeWho2021", j.ai, "Lio/mimi/sdk/core/model/tests/MimiTestResultIssue;", "warnings", "", "(Lio/mimi/sdk/core/model/tests/MimiTestResults$EarType;Ljava/lang/Integer;Ljava/lang/Integer;Lio/mimi/sdk/core/model/tests/MimiTestResultIssue;Ljava/util/List;)V", "getEar", "()Lio/mimi/sdk/core/model/tests/MimiTestResults$EarType;", "getError", "()Lio/mimi/sdk/core/model/tests/MimiTestResultIssue;", "getHearingGrade", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getHearingGradeWho2021", "getWarnings", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "component5", "copy", "(Lio/mimi/sdk/core/model/tests/MimiTestResults$EarType;Ljava/lang/Integer;Ljava/lang/Integer;Lio/mimi/sdk/core/model/tests/MimiTestResultIssue;Ljava/util/List;)Lio/mimi/sdk/core/model/tests/response/MimiMtTestResultDataResponse;", "equals", "", "other", "", "hashCode", "toString", "", "libcore_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class MimiMtTestResultDataResponse implements MimiTestResultDataResponse {
    private final MimiTestResults.EarType ear;
    private final MimiTestResultIssue error;
    private final Integer hearingGrade;
    private final Integer hearingGradeWho2021;
    private final List<MimiTestResultIssue> warnings;

    public MimiMtTestResultDataResponse(MimiTestResults.EarType ear, Integer num, Integer num2, MimiTestResultIssue mimiTestResultIssue, List<MimiTestResultIssue> list) {
        h.g(ear, "ear");
        this.ear = ear;
        this.hearingGrade = num;
        this.hearingGradeWho2021 = num2;
        this.error = mimiTestResultIssue;
        this.warnings = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MimiMtTestResultDataResponse copy$default(MimiMtTestResultDataResponse mimiMtTestResultDataResponse, MimiTestResults.EarType earType, Integer num, Integer num2, MimiTestResultIssue mimiTestResultIssue, List list, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            earType = mimiMtTestResultDataResponse.ear;
        }
        if ((i3 & 2) != 0) {
            num = mimiMtTestResultDataResponse.hearingGrade;
        }
        if ((i3 & 4) != 0) {
            num2 = mimiMtTestResultDataResponse.hearingGradeWho2021;
        }
        if ((i3 & 8) != 0) {
            mimiTestResultIssue = mimiMtTestResultDataResponse.error;
        }
        if ((i3 & 16) != 0) {
            list = mimiMtTestResultDataResponse.warnings;
        }
        List list2 = list;
        Integer num3 = num2;
        return mimiMtTestResultDataResponse.copy(earType, num, num3, mimiTestResultIssue, list2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final MimiTestResults.EarType getEar() {
        return this.ear;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getHearingGrade() {
        return this.hearingGrade;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Integer getHearingGradeWho2021() {
        return this.hearingGradeWho2021;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final MimiTestResultIssue getError() {
        return this.error;
    }

    public final List<MimiTestResultIssue> component5() {
        return this.warnings;
    }

    public final MimiMtTestResultDataResponse copy(MimiTestResults.EarType ear, Integer hearingGrade, Integer hearingGradeWho2021, MimiTestResultIssue error, List<MimiTestResultIssue> warnings) {
        h.g(ear, "ear");
        return new MimiMtTestResultDataResponse(ear, hearingGrade, hearingGradeWho2021, error, warnings);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MimiMtTestResultDataResponse)) {
            return false;
        }
        MimiMtTestResultDataResponse mimiMtTestResultDataResponse = (MimiMtTestResultDataResponse) other;
        return this.ear == mimiMtTestResultDataResponse.ear && h.b(this.hearingGrade, mimiMtTestResultDataResponse.hearingGrade) && h.b(this.hearingGradeWho2021, mimiMtTestResultDataResponse.hearingGradeWho2021) && h.b(this.error, mimiMtTestResultDataResponse.error) && h.b(this.warnings, mimiMtTestResultDataResponse.warnings);
    }

    @Override // io.mimi.sdk.core.model.tests.response.MimiTestResultDataResponse
    public MimiTestResults.EarType getEar() {
        return this.ear;
    }

    @Override // io.mimi.sdk.core.model.tests.response.MimiTestResultDataResponse
    public MimiTestResultIssue getError() {
        return this.error;
    }

    @Override // io.mimi.sdk.core.model.tests.response.MimiTestResultDataResponse
    public Integer getHearingGrade() {
        return this.hearingGrade;
    }

    @Override // io.mimi.sdk.core.model.tests.response.MimiTestResultDataResponse
    public Integer getHearingGradeWho2021() {
        return this.hearingGradeWho2021;
    }

    @Override // io.mimi.sdk.core.model.tests.response.MimiTestResultDataResponse
    public List<MimiTestResultIssue> getWarnings() {
        return this.warnings;
    }

    public int hashCode() {
        int iHashCode = this.ear.hashCode() * 31;
        Integer num = this.hearingGrade;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.hearingGradeWho2021;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        MimiTestResultIssue mimiTestResultIssue = this.error;
        int iHashCode4 = (iHashCode3 + (mimiTestResultIssue == null ? 0 : mimiTestResultIssue.hashCode())) * 31;
        List<MimiTestResultIssue> list = this.warnings;
        return iHashCode4 + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("MimiMtTestResultDataResponse(ear=");
        sb2.append(this.ear);
        sb2.append(", hearingGrade=");
        sb2.append(this.hearingGrade);
        sb2.append(", hearingGradeWho2021=");
        sb2.append(this.hearingGradeWho2021);
        sb2.append(", error=");
        sb2.append(this.error);
        sb2.append(", warnings=");
        return c.o(sb2, this.warnings, ')');
    }
}

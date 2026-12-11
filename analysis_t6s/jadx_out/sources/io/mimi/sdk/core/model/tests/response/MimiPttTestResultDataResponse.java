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
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B_\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r\u0012\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\b¢\u0006\u0002\u0010\u000fJ\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0013J\u0010\u0010\u001f\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0013J\u0011\u0010 \u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bHÆ\u0003J\u0010\u0010!\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0013J\u0010\u0010\"\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0013J\u000b\u0010#\u001a\u0004\u0018\u00010\rHÆ\u0003J\u0011\u0010$\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\bHÆ\u0003Jx\u0010%\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\bHÆ\u0001¢\u0006\u0002\u0010&J\u0013\u0010'\u001a\u00020(2\b\u0010)\u001a\u0004\u0018\u00010*HÖ\u0003J\t\u0010+\u001a\u00020\u0005HÖ\u0001J\t\u0010,\u001a\u00020-HÖ\u0001R\u0019\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0015\u0010\u000b\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0016\u0010\f\u001a\u0004\u0018\u00010\rX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0019\u0010\u0013R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u001a\u0010\u0013R\u0015\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u001b\u0010\u0013R\u001c\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0011¨\u0006."}, d2 = {"Lio/mimi/sdk/core/model/tests/response/MimiPttTestResultDataResponse;", "Lio/mimi/sdk/core/model/tests/response/MimiTestResultDataResponse;", "ear", "Lio/mimi/sdk/core/model/tests/MimiTestResults$EarType;", "hearingGrade", "", "hearingGradeWho2021", "audiogram", "", "Lio/mimi/sdk/core/model/tests/MimiTestResults$PTTDataPoint;", "hearingPercentage", "dbHearingLoss", j.ai, "Lio/mimi/sdk/core/model/tests/MimiTestResultIssue;", "warnings", "(Lio/mimi/sdk/core/model/tests/MimiTestResults$EarType;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/util/List;Ljava/lang/Integer;Ljava/lang/Integer;Lio/mimi/sdk/core/model/tests/MimiTestResultIssue;Ljava/util/List;)V", "getAudiogram", "()Ljava/util/List;", "getDbHearingLoss", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getEar", "()Lio/mimi/sdk/core/model/tests/MimiTestResults$EarType;", "getError", "()Lio/mimi/sdk/core/model/tests/MimiTestResultIssue;", "getHearingGrade", "getHearingGradeWho2021", "getHearingPercentage", "getWarnings", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "(Lio/mimi/sdk/core/model/tests/MimiTestResults$EarType;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/util/List;Ljava/lang/Integer;Ljava/lang/Integer;Lio/mimi/sdk/core/model/tests/MimiTestResultIssue;Ljava/util/List;)Lio/mimi/sdk/core/model/tests/response/MimiPttTestResultDataResponse;", "equals", "", "other", "", "hashCode", "toString", "", "libcore_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class MimiPttTestResultDataResponse implements MimiTestResultDataResponse {
    private final List<MimiTestResults.PTTDataPoint> audiogram;
    private final Integer dbHearingLoss;
    private final MimiTestResults.EarType ear;
    private final MimiTestResultIssue error;
    private final Integer hearingGrade;
    private final Integer hearingGradeWho2021;
    private final Integer hearingPercentage;
    private final List<MimiTestResultIssue> warnings;

    public MimiPttTestResultDataResponse(MimiTestResults.EarType ear, Integer num, Integer num2, List<MimiTestResults.PTTDataPoint> list, Integer num3, Integer num4, MimiTestResultIssue mimiTestResultIssue, List<MimiTestResultIssue> list2) {
        h.g(ear, "ear");
        this.ear = ear;
        this.hearingGrade = num;
        this.hearingGradeWho2021 = num2;
        this.audiogram = list;
        this.hearingPercentage = num3;
        this.dbHearingLoss = num4;
        this.error = mimiTestResultIssue;
        this.warnings = list2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MimiPttTestResultDataResponse copy$default(MimiPttTestResultDataResponse mimiPttTestResultDataResponse, MimiTestResults.EarType earType, Integer num, Integer num2, List list, Integer num3, Integer num4, MimiTestResultIssue mimiTestResultIssue, List list2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            earType = mimiPttTestResultDataResponse.ear;
        }
        if ((i3 & 2) != 0) {
            num = mimiPttTestResultDataResponse.hearingGrade;
        }
        if ((i3 & 4) != 0) {
            num2 = mimiPttTestResultDataResponse.hearingGradeWho2021;
        }
        if ((i3 & 8) != 0) {
            list = mimiPttTestResultDataResponse.audiogram;
        }
        if ((i3 & 16) != 0) {
            num3 = mimiPttTestResultDataResponse.hearingPercentage;
        }
        if ((i3 & 32) != 0) {
            num4 = mimiPttTestResultDataResponse.dbHearingLoss;
        }
        if ((i3 & 64) != 0) {
            mimiTestResultIssue = mimiPttTestResultDataResponse.error;
        }
        if ((i3 & 128) != 0) {
            list2 = mimiPttTestResultDataResponse.warnings;
        }
        MimiTestResultIssue mimiTestResultIssue2 = mimiTestResultIssue;
        List list3 = list2;
        Integer num5 = num3;
        Integer num6 = num4;
        return mimiPttTestResultDataResponse.copy(earType, num, num2, list, num5, num6, mimiTestResultIssue2, list3);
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

    public final List<MimiTestResults.PTTDataPoint> component4() {
        return this.audiogram;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Integer getHearingPercentage() {
        return this.hearingPercentage;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Integer getDbHearingLoss() {
        return this.dbHearingLoss;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final MimiTestResultIssue getError() {
        return this.error;
    }

    public final List<MimiTestResultIssue> component8() {
        return this.warnings;
    }

    public final MimiPttTestResultDataResponse copy(MimiTestResults.EarType ear, Integer hearingGrade, Integer hearingGradeWho2021, List<MimiTestResults.PTTDataPoint> audiogram, Integer hearingPercentage, Integer dbHearingLoss, MimiTestResultIssue error, List<MimiTestResultIssue> warnings) {
        h.g(ear, "ear");
        return new MimiPttTestResultDataResponse(ear, hearingGrade, hearingGradeWho2021, audiogram, hearingPercentage, dbHearingLoss, error, warnings);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MimiPttTestResultDataResponse)) {
            return false;
        }
        MimiPttTestResultDataResponse mimiPttTestResultDataResponse = (MimiPttTestResultDataResponse) other;
        return this.ear == mimiPttTestResultDataResponse.ear && h.b(this.hearingGrade, mimiPttTestResultDataResponse.hearingGrade) && h.b(this.hearingGradeWho2021, mimiPttTestResultDataResponse.hearingGradeWho2021) && h.b(this.audiogram, mimiPttTestResultDataResponse.audiogram) && h.b(this.hearingPercentage, mimiPttTestResultDataResponse.hearingPercentage) && h.b(this.dbHearingLoss, mimiPttTestResultDataResponse.dbHearingLoss) && h.b(this.error, mimiPttTestResultDataResponse.error) && h.b(this.warnings, mimiPttTestResultDataResponse.warnings);
    }

    public final List<MimiTestResults.PTTDataPoint> getAudiogram() {
        return this.audiogram;
    }

    public final Integer getDbHearingLoss() {
        return this.dbHearingLoss;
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

    public final Integer getHearingPercentage() {
        return this.hearingPercentage;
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
        List<MimiTestResults.PTTDataPoint> list = this.audiogram;
        int iHashCode4 = (iHashCode3 + (list == null ? 0 : list.hashCode())) * 31;
        Integer num3 = this.hearingPercentage;
        int iHashCode5 = (iHashCode4 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.dbHearingLoss;
        int iHashCode6 = (iHashCode5 + (num4 == null ? 0 : num4.hashCode())) * 31;
        MimiTestResultIssue mimiTestResultIssue = this.error;
        int iHashCode7 = (iHashCode6 + (mimiTestResultIssue == null ? 0 : mimiTestResultIssue.hashCode())) * 31;
        List<MimiTestResultIssue> list2 = this.warnings;
        return iHashCode7 + (list2 != null ? list2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("MimiPttTestResultDataResponse(ear=");
        sb2.append(this.ear);
        sb2.append(", hearingGrade=");
        sb2.append(this.hearingGrade);
        sb2.append(", hearingGradeWho2021=");
        sb2.append(this.hearingGradeWho2021);
        sb2.append(", audiogram=");
        sb2.append(this.audiogram);
        sb2.append(", hearingPercentage=");
        sb2.append(this.hearingPercentage);
        sb2.append(", dbHearingLoss=");
        sb2.append(this.dbHearingLoss);
        sb2.append(", error=");
        sb2.append(this.error);
        sb2.append(", warnings=");
        return c.o(sb2, this.warnings, ')');
    }
}

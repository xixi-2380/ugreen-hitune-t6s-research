package io.mimi.sdk.core.model.tests;

import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0012\u0010\n\u001a\u00020\u000bX¦\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0012\u0010\u000e\u001a\u00020\u000fX¦\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u0012\u0010\u0012\u001a\u00020\u0013X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R\u0018\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001aR\u0012\u0010\u001b\u001a\u00020\u001cX¦\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, d2 = {"Lio/mimi/sdk/core/model/tests/MimiTestResult;", "", "earSymmetry", "Lio/mimi/sdk/core/model/tests/MimiTestResultEarSymmetry;", "getEarSymmetry", "()Lio/mimi/sdk/core/model/tests/MimiTestResultEarSymmetry;", "hearingGrade", "Lio/mimi/sdk/core/model/tests/HearingGrade;", "getHearingGrade", "()Lio/mimi/sdk/core/model/tests/HearingGrade;", "hearingGradeWho2021", "Lio/mimi/sdk/core/model/tests/HearingGradeWho2021;", "getHearingGradeWho2021", "()Lio/mimi/sdk/core/model/tests/HearingGradeWho2021;", "id", "", "getId", "()Ljava/lang/String;", "metadata", "Lio/mimi/sdk/core/model/tests/HearingTest$Metadata;", "getMetadata", "()Lio/mimi/sdk/core/model/tests/HearingTest$Metadata;", "results", "", "Lio/mimi/sdk/core/model/tests/MimiTestResultData;", "getResults", "()Ljava/util/List;", "timestamp", "", "getTimestamp", "()J", "libcore_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public interface MimiTestResult {
    MimiTestResultEarSymmetry getEarSymmetry();

    HearingGrade getHearingGrade();

    HearingGradeWho2021 getHearingGradeWho2021();

    String getId();

    HearingTest.Metadata getMetadata();

    List<MimiTestResultData> getResults();

    long getTimestamp();
}

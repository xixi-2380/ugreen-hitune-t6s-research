package io.mimi.sdk.core.model.tests.response;

import io.mimi.sdk.core.model.tests.HearingTest;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0012\u0010\n\u001a\u00020\u000bX¦\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0012\u0010\u000e\u001a\u00020\u000fX¦\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lio/mimi/sdk/core/model/tests/response/MimiTestResultResponse;", "", "id", "", "getId", "()Ljava/lang/String;", "metadata", "Lio/mimi/sdk/core/model/tests/HearingTest$Metadata;", "getMetadata", "()Lio/mimi/sdk/core/model/tests/HearingTest$Metadata;", "results", "Lio/mimi/sdk/core/model/tests/response/MimiTestResultResultsResponse;", "getResults", "()Lio/mimi/sdk/core/model/tests/response/MimiTestResultResultsResponse;", "timestamp", "", "getTimestamp", "()J", "libcore_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public interface MimiTestResultResponse {
    String getId();

    HearingTest.Metadata getMetadata();

    MimiTestResultResultsResponse getResults();

    long getTimestamp();
}

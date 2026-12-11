package io.mimi.sdk.core.model.tests.response;

import androidx.appcompat.widget.d1;
import io.mimi.sdk.core.model.tests.HearingTest;
import kotlin.Metadata;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0016\u001a\u00020\tHÆ\u0003J1\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bHÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\u0006\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\b\u001a\u00020\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001f"}, d2 = {"Lio/mimi/sdk/core/model/tests/response/MimiPttTestResultResponse;", "Lio/mimi/sdk/core/model/tests/response/MimiTestResultResponse;", "id", "", "timestamp", "", "metadata", "Lio/mimi/sdk/core/model/tests/HearingTest$Metadata;", "results", "Lio/mimi/sdk/core/model/tests/response/MimiPttTestResultResultsResponse;", "(Ljava/lang/String;JLio/mimi/sdk/core/model/tests/HearingTest$Metadata;Lio/mimi/sdk/core/model/tests/response/MimiPttTestResultResultsResponse;)V", "getId", "()Ljava/lang/String;", "getMetadata", "()Lio/mimi/sdk/core/model/tests/HearingTest$Metadata;", "getResults", "()Lio/mimi/sdk/core/model/tests/response/MimiPttTestResultResultsResponse;", "getTimestamp", "()J", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "", "toString", "libcore_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class MimiPttTestResultResponse implements MimiTestResultResponse {
    private final String id;
    private final HearingTest.Metadata metadata;
    private final MimiPttTestResultResultsResponse results;
    private final long timestamp;

    public MimiPttTestResultResponse(String id2, long j, HearingTest.Metadata metadata, MimiPttTestResultResultsResponse results) {
        h.g(id2, "id");
        h.g(metadata, "metadata");
        h.g(results, "results");
        this.id = id2;
        this.timestamp = j;
        this.metadata = metadata;
        this.results = results;
    }

    public static /* synthetic */ MimiPttTestResultResponse copy$default(MimiPttTestResultResponse mimiPttTestResultResponse, String str, long j, HearingTest.Metadata metadata, MimiPttTestResultResultsResponse mimiPttTestResultResultsResponse, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = mimiPttTestResultResponse.id;
        }
        if ((i3 & 2) != 0) {
            j = mimiPttTestResultResponse.timestamp;
        }
        if ((i3 & 4) != 0) {
            metadata = mimiPttTestResultResponse.metadata;
        }
        if ((i3 & 8) != 0) {
            mimiPttTestResultResultsResponse = mimiPttTestResultResponse.results;
        }
        return mimiPttTestResultResponse.copy(str, j, metadata, mimiPttTestResultResultsResponse);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getTimestamp() {
        return this.timestamp;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final HearingTest.Metadata getMetadata() {
        return this.metadata;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final MimiPttTestResultResultsResponse getResults() {
        return this.results;
    }

    public final MimiPttTestResultResponse copy(String id2, long timestamp, HearingTest.Metadata metadata, MimiPttTestResultResultsResponse results) {
        h.g(id2, "id");
        h.g(metadata, "metadata");
        h.g(results, "results");
        return new MimiPttTestResultResponse(id2, timestamp, metadata, results);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MimiPttTestResultResponse)) {
            return false;
        }
        MimiPttTestResultResponse mimiPttTestResultResponse = (MimiPttTestResultResponse) other;
        return h.b(this.id, mimiPttTestResultResponse.id) && this.timestamp == mimiPttTestResultResponse.timestamp && h.b(this.metadata, mimiPttTestResultResponse.metadata) && h.b(this.results, mimiPttTestResultResponse.results);
    }

    @Override // io.mimi.sdk.core.model.tests.response.MimiTestResultResponse
    public String getId() {
        return this.id;
    }

    @Override // io.mimi.sdk.core.model.tests.response.MimiTestResultResponse
    public HearingTest.Metadata getMetadata() {
        return this.metadata;
    }

    @Override // io.mimi.sdk.core.model.tests.response.MimiTestResultResponse
    public long getTimestamp() {
        return this.timestamp;
    }

    public int hashCode() {
        return this.results.hashCode() + ((this.metadata.hashCode() + d1.d(this.id.hashCode() * 31, 31, this.timestamp)) * 31);
    }

    public String toString() {
        return "MimiPttTestResultResponse(id=" + this.id + ", timestamp=" + this.timestamp + ", metadata=" + this.metadata + ", results=" + this.results + ')';
    }

    @Override // io.mimi.sdk.core.model.tests.response.MimiTestResultResponse
    public MimiPttTestResultResultsResponse getResults() {
        return this.results;
    }
}

package io.mimi.sdk.testflow.steps.analytics;

import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\b\u0080\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, d2 = {"Lio/mimi/sdk/testflow/steps/analytics/Reason;", "", "propertyName", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getPropertyName$libtestflow_release", "()Ljava/lang/String;", "HEADPHONE_LOAD_FAILURE", "FAILED_SUBMISSION", "HEADPHONE_DISCONNECTION_INTERRUPTION", "SOFT_INACTIVITY_INTERRUPTION", "AMBIENT_NOISE_INTERRUPTION", "AUDIO_AVAILABILITY_INTERRUPTION", "VOLUME_INTERRUPTION", "PAUSE_INTERRUPTION", "libtestflow_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public enum Reason {
    HEADPHONE_LOAD_FAILURE("headphoneLoadFailure"),
    FAILED_SUBMISSION("failedSubmission"),
    HEADPHONE_DISCONNECTION_INTERRUPTION("headphoneDisconnectionInterruption"),
    SOFT_INACTIVITY_INTERRUPTION("softInactivityInterruption"),
    AMBIENT_NOISE_INTERRUPTION("ambientNoiseInterruption"),
    AUDIO_AVAILABILITY_INTERRUPTION("audioAvailabilityInterruption"),
    VOLUME_INTERRUPTION("volumeChange"),
    PAUSE_INTERRUPTION("pauseInterruption");

    private final String propertyName;

    Reason(String str) {
        this.propertyName = str;
    }

    /* JADX INFO: renamed from: getPropertyName$libtestflow_release, reason: from getter */
    public final String getPropertyName() {
        return this.propertyName;
    }
}

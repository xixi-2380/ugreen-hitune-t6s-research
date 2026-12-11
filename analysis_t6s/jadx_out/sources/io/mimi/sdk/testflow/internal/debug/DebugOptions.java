package io.mimi.sdk.testflow.internal.debug;

import io.mimi.sdk.testflow.activity.TestType;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BO\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0002\u0010\fJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u000bHÆ\u0003JS\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000bHÆ\u0001J\u0013\u0010\u001c\u001a\u00020\u00032\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eHÖ\u0003J\t\u0010\u001f\u001a\u00020 HÖ\u0001J\t\u0010!\u001a\u00020\tHÖ\u0001R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u000eR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u000eR\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\""}, d2 = {"Lio/mimi/sdk/testflow/internal/debug/DebugOptions;", "Ljava/io/Serializable;", "isMockedHeadphones", "", "ignoreInactivityWarnings", "isEnvironmentLoudnessInterruptionEnabled", "isInterruptionCountdownEnabled", "allowSkippingVolumeAdjustmentRamp", "resultData", "", "testType", "Lio/mimi/sdk/testflow/activity/TestType;", "(ZZZZZLjava/lang/String;Lio/mimi/sdk/testflow/activity/TestType;)V", "getAllowSkippingVolumeAdjustmentRamp", "()Z", "getIgnoreInactivityWarnings", "getResultData", "()Ljava/lang/String;", "getTestType", "()Lio/mimi/sdk/testflow/activity/TestType;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "", "hashCode", "", "toString", "libtestflow_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class DebugOptions implements Serializable {
    private final boolean allowSkippingVolumeAdjustmentRamp;
    private final boolean ignoreInactivityWarnings;
    private final boolean isEnvironmentLoudnessInterruptionEnabled;
    private final boolean isInterruptionCountdownEnabled;
    private final boolean isMockedHeadphones;
    private final String resultData;
    private final TestType testType;

    public DebugOptions() {
        this(false, false, false, false, false, null, null, 127, null);
    }

    public static /* synthetic */ DebugOptions copy$default(DebugOptions debugOptions, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, String str, TestType testType, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            z10 = debugOptions.isMockedHeadphones;
        }
        if ((i3 & 2) != 0) {
            z11 = debugOptions.ignoreInactivityWarnings;
        }
        if ((i3 & 4) != 0) {
            z12 = debugOptions.isEnvironmentLoudnessInterruptionEnabled;
        }
        if ((i3 & 8) != 0) {
            z13 = debugOptions.isInterruptionCountdownEnabled;
        }
        if ((i3 & 16) != 0) {
            z14 = debugOptions.allowSkippingVolumeAdjustmentRamp;
        }
        if ((i3 & 32) != 0) {
            str = debugOptions.resultData;
        }
        if ((i3 & 64) != 0) {
            testType = debugOptions.testType;
        }
        String str2 = str;
        TestType testType2 = testType;
        boolean z15 = z14;
        boolean z16 = z12;
        return debugOptions.copy(z10, z11, z16, z13, z15, str2, testType2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getIsMockedHeadphones() {
        return this.isMockedHeadphones;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getIgnoreInactivityWarnings() {
        return this.ignoreInactivityWarnings;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getIsEnvironmentLoudnessInterruptionEnabled() {
        return this.isEnvironmentLoudnessInterruptionEnabled;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getIsInterruptionCountdownEnabled() {
        return this.isInterruptionCountdownEnabled;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getAllowSkippingVolumeAdjustmentRamp() {
        return this.allowSkippingVolumeAdjustmentRamp;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getResultData() {
        return this.resultData;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final TestType getTestType() {
        return this.testType;
    }

    public final DebugOptions copy(boolean isMockedHeadphones, boolean ignoreInactivityWarnings, boolean isEnvironmentLoudnessInterruptionEnabled, boolean isInterruptionCountdownEnabled, boolean allowSkippingVolumeAdjustmentRamp, String resultData, TestType testType) {
        return new DebugOptions(isMockedHeadphones, ignoreInactivityWarnings, isEnvironmentLoudnessInterruptionEnabled, isInterruptionCountdownEnabled, allowSkippingVolumeAdjustmentRamp, resultData, testType);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DebugOptions)) {
            return false;
        }
        DebugOptions debugOptions = (DebugOptions) other;
        return this.isMockedHeadphones == debugOptions.isMockedHeadphones && this.ignoreInactivityWarnings == debugOptions.ignoreInactivityWarnings && this.isEnvironmentLoudnessInterruptionEnabled == debugOptions.isEnvironmentLoudnessInterruptionEnabled && this.isInterruptionCountdownEnabled == debugOptions.isInterruptionCountdownEnabled && this.allowSkippingVolumeAdjustmentRamp == debugOptions.allowSkippingVolumeAdjustmentRamp && h.b(this.resultData, debugOptions.resultData) && this.testType == debugOptions.testType;
    }

    public final boolean getAllowSkippingVolumeAdjustmentRamp() {
        return this.allowSkippingVolumeAdjustmentRamp;
    }

    public final boolean getIgnoreInactivityWarnings() {
        return this.ignoreInactivityWarnings;
    }

    public final String getResultData() {
        return this.resultData;
    }

    public final TestType getTestType() {
        return this.testType;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v3, types: [int] */
    /* JADX WARN: Type inference failed for: r0v5, types: [int] */
    /* JADX WARN: Type inference failed for: r0v7, types: [int] */
    /* JADX WARN: Type inference failed for: r0v9, types: [int] */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r2v1, types: [int] */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v3, types: [int] */
    /* JADX WARN: Type inference failed for: r2v5, types: [int] */
    public int hashCode() {
        boolean z10 = this.isMockedHeadphones;
        ?? r3 = z10;
        if (z10) {
            r3 = 1;
        }
        int i3 = r3 * 31;
        boolean z11 = this.ignoreInactivityWarnings;
        ?? r5 = z11;
        if (z11) {
            r5 = 1;
        }
        int i10 = (i3 + r5) * 31;
        boolean z12 = this.isEnvironmentLoudnessInterruptionEnabled;
        ?? r8 = z12;
        if (z12) {
            r8 = 1;
        }
        int i11 = (i10 + r8) * 31;
        boolean z13 = this.isInterruptionCountdownEnabled;
        ?? r10 = z13;
        if (z13) {
            r10 = 1;
        }
        int i12 = (i11 + r10) * 31;
        boolean z14 = this.allowSkippingVolumeAdjustmentRamp;
        int i13 = (i12 + (z14 ? 1 : z14)) * 31;
        String str = this.resultData;
        int iHashCode = (i13 + (str == null ? 0 : str.hashCode())) * 31;
        TestType testType = this.testType;
        return iHashCode + (testType != null ? testType.hashCode() : 0);
    }

    public final boolean isEnvironmentLoudnessInterruptionEnabled() {
        return this.isEnvironmentLoudnessInterruptionEnabled;
    }

    public final boolean isInterruptionCountdownEnabled() {
        return this.isInterruptionCountdownEnabled;
    }

    public final boolean isMockedHeadphones() {
        return this.isMockedHeadphones;
    }

    public String toString() {
        return "DebugOptions(isMockedHeadphones=" + this.isMockedHeadphones + ", ignoreInactivityWarnings=" + this.ignoreInactivityWarnings + ", isEnvironmentLoudnessInterruptionEnabled=" + this.isEnvironmentLoudnessInterruptionEnabled + ", isInterruptionCountdownEnabled=" + this.isInterruptionCountdownEnabled + ", allowSkippingVolumeAdjustmentRamp=" + this.allowSkippingVolumeAdjustmentRamp + ", resultData=" + this.resultData + ", testType=" + this.testType + ')';
    }

    public DebugOptions(boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, String str, TestType testType) {
        this.isMockedHeadphones = z10;
        this.ignoreInactivityWarnings = z11;
        this.isEnvironmentLoudnessInterruptionEnabled = z12;
        this.isInterruptionCountdownEnabled = z13;
        this.allowSkippingVolumeAdjustmentRamp = z14;
        this.resultData = str;
        this.testType = testType;
    }

    public /* synthetic */ DebugOptions(boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, String str, TestType testType, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? false : z10, (i3 & 2) != 0 ? false : z11, (i3 & 4) != 0 ? true : z12, (i3 & 8) != 0 ? true : z13, (i3 & 16) != 0 ? false : z14, (i3 & 32) != 0 ? null : str, (i3 & 64) != 0 ? null : testType);
    }
}

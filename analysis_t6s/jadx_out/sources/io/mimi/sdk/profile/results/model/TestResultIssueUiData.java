package io.mimi.sdk.profile.results.model;

import com.ugreen.iot.R;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u000e\b\u0080\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B-\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0005¢\u0006\u0002\u0010\bR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\fR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\nj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012¨\u0006\u0013"}, d2 = {"Lio/mimi/sdk/profile/results/model/TestResultIssueUiData;", "", "isError", "", "icon", "", "description", "shortDescription", "(Ljava/lang/String;IZIII)V", "getDescription", "()I", "getIcon", "()Z", "getShortDescription", "MISSING_DATA", "LOUD_ENVIRONMENT", "UNCALIBRATED_HEADPHONES", "ABSOLUTE_VOLUME_UNKNOWN_HOST", "ITEM_OUT_OF_BOUNDS", "libprofile_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public enum TestResultIssueUiData {
    MISSING_DATA(true, R.drawable.mimi_ic_info, R.string.mimi_result_issues_item_missing_data, R.string.mimi_result_issues_item_missing_data_short),
    LOUD_ENVIRONMENT(false, R.drawable.mimi_ic_small_noise_on, R.string.mimi_result_issues_item_ambient_noise, R.string.mimi_result_issues_item_ambient_noise_short),
    UNCALIBRATED_HEADPHONES(false, R.drawable.mimi_ic_small_headphones, R.string.mimi_result_issues_item_uncalibrated_headphones, R.string.mimi_result_issues_item_uncalibrated_headphones_short),
    ABSOLUTE_VOLUME_UNKNOWN_HOST(false, R.drawable.mimi_ic_phone, R.string.mimi_result_issues_item_unsupported_phone, R.string.mimi_result_issues_item_unsupported_phone_short),
    ITEM_OUT_OF_BOUNDS(false, R.drawable.mimi_ic_help, R.string.mimi_result_issues_item_out_of_bounds, R.string.mimi_result_issues_item_out_of_bounds_short);

    private final int description;
    private final int icon;
    private final boolean isError;
    private final int shortDescription;

    TestResultIssueUiData(boolean z10, int i3, int i10, int i11) {
        this.isError = z10;
        this.icon = i3;
        this.description = i10;
        this.shortDescription = i11;
    }

    public final int getDescription() {
        return this.description;
    }

    public final int getIcon() {
        return this.icon;
    }

    public final int getShortDescription() {
        return this.shortDescription;
    }

    /* JADX INFO: renamed from: isError, reason: from getter */
    public final boolean getIsError() {
        return this.isError;
    }
}

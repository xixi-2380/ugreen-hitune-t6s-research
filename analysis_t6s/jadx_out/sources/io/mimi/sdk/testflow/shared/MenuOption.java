package io.mimi.sdk.testflow.shared;

import com.ugreen.iot.R;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\t\b\u0080\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lio/mimi/sdk/testflow/shared/MenuOption;", "", "resId", "", "(Ljava/lang/String;II)V", "getResId", "()I", "RESUME", "PRACTICE_AGAIN", "RESTART_TEST", "SKIP_EAR", "EXIT", "libtestflow_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public enum MenuOption {
    RESUME(R.id.resumeButton),
    PRACTICE_AGAIN(R.id.practiceAgainOption),
    RESTART_TEST(R.id.restartOption),
    SKIP_EAR(R.id.skipOption),
    EXIT(R.id.exitOption);

    private final int resId;

    MenuOption(int i3) {
        this.resId = i3;
    }

    public final int getResId() {
        return this.resId;
    }
}

package io.mimi.sdk.core.model.tests;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\f\b\u0086\u0001\u0018\u0000 \u000e2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000eB\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000f"}, d2 = {"Lio/mimi/sdk/core/model/tests/HearingGradeWho2021;", "", "score", "", "(Ljava/lang/String;II)V", "getScore", "()I", "PROFOUND", "SEVERE", "MODERATELY_SEVERE", "MODERATE", "MILD", "NORMAL", "UNKNOWN", "Companion", "libcore_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public enum HearingGradeWho2021 {
    PROFOUND(6),
    SEVERE(5),
    MODERATELY_SEVERE(4),
    MODERATE(3),
    MILD(2),
    NORMAL(1),
    UNKNOWN(-1);


    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final int score;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0015\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007¨\u0006\b"}, d2 = {"Lio/mimi/sdk/core/model/tests/HearingGradeWho2021$Companion;", "", "()V", "fromScore", "Lio/mimi/sdk/core/model/tests/HearingGradeWho2021;", "score", "", "(Ljava/lang/Integer;)Lio/mimi/sdk/core/model/tests/HearingGradeWho2021;", "libcore_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Code duplicated, block: B:13:0x001e  */
        /* JADX WARN: Code duplicated, block: B:15:0x0021 A[RETURN] */
        public final HearingGradeWho2021 fromScore(Integer score) {
            for (HearingGradeWho2021 hearingGradeWho2021 : HearingGradeWho2021.values()) {
                int score2 = hearingGradeWho2021.getScore();
                if (score != null && score2 == score.intValue()) {
                    if (hearingGradeWho2021 == null) {
                        return HearingGradeWho2021.UNKNOWN;
                    }
                    return hearingGradeWho2021;
                }
            }
            hearingGradeWho2021 = null;
            if (hearingGradeWho2021 == null) {
                return HearingGradeWho2021.UNKNOWN;
            }
            return hearingGradeWho2021;
        }

        private Companion() {
        }
    }

    HearingGradeWho2021(int i3) {
        this.score = i3;
    }

    public final int getScore() {
        return this.score;
    }
}

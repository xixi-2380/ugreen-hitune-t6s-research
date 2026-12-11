package javax.validation.constraints;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public enum Pattern$Flag {
    UNIX_LINES(1),
    CASE_INSENSITIVE(2),
    COMMENTS(4),
    MULTILINE(8),
    DOTALL(32),
    UNICODE_CASE(64),
    CANON_EQ(128);

    private final int value;

    Pattern$Flag(int i3) {
        this.value = i3;
    }

    public int getValue() {
        return this.value;
    }
}

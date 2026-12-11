package j$.time.chrono;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class B implements k {
    public static final B BEFORE_ROC;
    public static final B ROC;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ B[] f33188a;

    public static B valueOf(String str) {
        return (B) Enum.valueOf(B.class, str);
    }

    public static B[] values() {
        return (B[]) f33188a.clone();
    }

    static {
        B b10 = new B("BEFORE_ROC", 0);
        BEFORE_ROC = b10;
        B b11 = new B("ROC", 1);
        ROC = b11;
        f33188a = new B[]{b10, b11};
    }

    @Override // j$.time.chrono.k
    public final int getValue() {
        return ordinal();
    }
}

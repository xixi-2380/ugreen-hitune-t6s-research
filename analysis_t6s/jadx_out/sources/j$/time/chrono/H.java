package j$.time.chrono;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class H implements k {
    public static final H BE;
    public static final H BEFORE_BE;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ H[] f33195a;

    public static H valueOf(String str) {
        return (H) Enum.valueOf(H.class, str);
    }

    public static H[] values() {
        return (H[]) f33195a.clone();
    }

    static {
        H h10 = new H("BEFORE_BE", 0);
        BEFORE_BE = h10;
        H h11 = new H("BE", 1);
        BE = h11;
        f33195a = new H[]{h10, h11};
    }

    @Override // j$.time.chrono.k
    public final int getValue() {
        return ordinal();
    }
}

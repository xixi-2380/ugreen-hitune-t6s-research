package j$.time.format;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class C {
    public static final C ALWAYS;
    public static final C EXCEEDS_PAD;
    public static final C NEVER;
    public static final C NORMAL;
    public static final C NOT_NEGATIVE;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ C[] f33249a;

    public static C valueOf(String str) {
        return (C) Enum.valueOf(C.class, str);
    }

    public static C[] values() {
        return (C[]) f33249a.clone();
    }

    static {
        C c = new C("NORMAL", 0);
        NORMAL = c;
        C c10 = new C("ALWAYS", 1);
        ALWAYS = c10;
        C c11 = new C("NEVER", 2);
        NEVER = c11;
        C c12 = new C("NOT_NEGATIVE", 3);
        NOT_NEGATIVE = c12;
        C c13 = new C("EXCEEDS_PAD", 4);
        EXCEEDS_PAD = c13;
        f33249a = new C[]{c, c10, c11, c12, c13};
    }
}

package com.quick.qt.analytics;

import java.util.Locale;
import p167n.B;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'Male' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByField(EnumVisitor.java:399)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByWrappedInsn(EnumVisitor.java:364)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:349)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInvoke(EnumVisitor.java:315)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:288)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:153)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class Gender {
    public static final Gender Female;
    public static final Gender Male;
    public static final Gender Unknown;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final /* synthetic */ Gender[] f23719a = a();
    public int value;

    /* JADX INFO: renamed from: com.quick.qt.analytics.Gender$4, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static /* synthetic */ class AnonymousClass4 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f23720a;

        static {
            int[] iArr = new int[Gender.values().length];
            f23720a = iArr;
            try {
                iArr[Gender.Male.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f23720a[Gender.Female.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f23720a[Gender.Unknown.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    static {
        int i3 = 0;
        int i10 = 1;
        Male = new Gender("Male", i3, i10) { // from class: com.quick.qt.analytics.Gender.1
            @Override // java.lang.Enum
            public String toString() {
                Locale locale = Locale.US;
                return B.b(this.value, "Male:");
            }
        };
        int i11 = 2;
        Female = new Gender("Female", i10, i11) { // from class: com.quick.qt.analytics.Gender.2
            @Override // java.lang.Enum
            public String toString() {
                Locale locale = Locale.US;
                return B.b(this.value, "Female:");
            }
        };
        Unknown = new Gender("Unknown", i11, i3) { // from class: com.quick.qt.analytics.Gender.3
            @Override // java.lang.Enum
            public String toString() {
                Locale locale = Locale.US;
                return B.b(this.value, "Unknown:");
            }
        };
    }

    private static /* synthetic */ Gender[] a() {
        return new Gender[]{Male, Female, Unknown};
    }

    public static Gender getGender(int i3) {
        if (i3 != 1) {
            return i3 != 2 ? Unknown : Female;
        }
        return Male;
    }

    public static com.quick.qt.commonsdk.statistics.proto.Gender transGender(Gender gender) {
        int i3 = AnonymousClass4.f23720a[gender.ordinal()];
        if (i3 != 1) {
            return i3 != 2 ? com.quick.qt.commonsdk.statistics.proto.Gender.UNKNOWN : com.quick.qt.commonsdk.statistics.proto.Gender.FEMALE;
        }
        return com.quick.qt.commonsdk.statistics.proto.Gender.MALE;
    }

    public static Gender valueOf(String str) {
        return (Gender) Enum.valueOf(Gender.class, str);
    }

    public static Gender[] values() {
        return (Gender[]) f23719a.clone();
    }

    public int value() {
        return this.value;
    }

    private Gender(String str, int i3, int i10) {
        super(str, i3);
        this.value = i10;
    }
}

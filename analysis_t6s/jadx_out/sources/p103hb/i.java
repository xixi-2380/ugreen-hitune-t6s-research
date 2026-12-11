package p103hb;

import io.mimi.sdk.core.model.tests.HearingGrade;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract /* synthetic */ class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f30834a;

    static {
        int[] iArr = new int[HearingGrade.values().length];
        try {
            iArr[HearingGrade.UNKNOWN.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        f30834a = iArr;
    }
}

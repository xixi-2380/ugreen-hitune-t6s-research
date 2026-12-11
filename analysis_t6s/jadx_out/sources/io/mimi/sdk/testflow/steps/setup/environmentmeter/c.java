package io.mimi.sdk.testflow.steps.setup.environmentmeter;

import io.mimi.hte.AmbientLoudnessRating;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract /* synthetic */ class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f32362a;

    static {
        int[] iArr = new int[AmbientLoudnessRating.values().length];
        try {
            iArr[AmbientLoudnessRating.QUIET.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[AmbientLoudnessRating.OK.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[AmbientLoudnessRating.LOUD.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        f32362a = iArr;
    }
}

package com.facebook.imagepipeline.producers;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public abstract /* synthetic */ class D {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f20082a;

    static {
        int[] iArr = new int[JobScheduler$JobState.values().length];
        f20082a = iArr;
        try {
            iArr[JobScheduler$JobState.IDLE.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f20082a[JobScheduler$JobState.QUEUED.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            f20082a[JobScheduler$JobState.RUNNING.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            f20082a[JobScheduler$JobState.RUNNING_AND_PENDING.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
    }
}

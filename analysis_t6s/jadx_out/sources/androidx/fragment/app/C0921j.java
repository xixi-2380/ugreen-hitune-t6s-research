package androidx.fragment.app;

import android.animation.AnimatorSet;

/* JADX INFO: renamed from: androidx.fragment.app.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0921j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C0921j f12999a = new C0921j();

    public final void a(AnimatorSet animatorSet) {
        kotlin.jvm.internal.h.g(animatorSet, "animatorSet");
        animatorSet.reverse();
    }

    public final void b(AnimatorSet animatorSet, long j) {
        kotlin.jvm.internal.h.g(animatorSet, "animatorSet");
        animatorSet.setCurrentPlayTime(j);
    }
}

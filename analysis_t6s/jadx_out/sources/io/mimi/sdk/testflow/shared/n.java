package io.mimi.sdk.testflow.shared;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Enum f32219a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final f f32220b;
    public final Function1 c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Enum f32221d;

    public n(Enum interruptionState, f stateMachine, Function1 resumeStateConverter) {
        kotlin.jvm.internal.h.g(interruptionState, "interruptionState");
        kotlin.jvm.internal.h.g(stateMachine, "stateMachine");
        kotlin.jvm.internal.h.g(resumeStateConverter, "resumeStateConverter");
        this.f32219a = interruptionState;
        this.f32220b = stateMachine;
        this.c = resumeStateConverter;
    }

    public /* synthetic */ n(Enum r3, f fVar) {
        this(r3, fVar, new Function1() { // from class: io.mimi.sdk.testflow.shared.StateMachineInterruptionListener$1
            @Override // kotlin.jvm.functions.Function1
            public final Enum<?> invoke(Enum<?> it) {
                kotlin.jvm.internal.h.g(it, "it");
                return it;
            }
        });
    }
}

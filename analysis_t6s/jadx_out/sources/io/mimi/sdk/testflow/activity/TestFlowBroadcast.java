package io.mimi.sdk.testflow.activity;

import android.app.Activity;
import android.content.Intent;
import kotlin.Metadata;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.h;
import kotlin.jvm.internal.k;
import kotlin.reflect.y;
import p031c5.e;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001b\u0010\u0013\u001a\u00020\u000e8BX\u0082\u0084\u0002¢\u0006\f\u001a\u0004\b\u000f\u0010\u0010*\u0004\b\u0011\u0010\u0012j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019¨\u0006\u001a"}, d2 = {"Lio/mimi/sdk/testflow/activity/TestFlowBroadcast;", "", "", "action", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Landroid/app/Activity;", "activity", "Lkotlin/m;", "send", "(Landroid/app/Activity;)V", "Ljava/lang/String;", "getAction", "()Ljava/lang/String;", "LQa/b;", "getLog", "()LQa/b;", "getLog$delegate", "(Lio/mimi/sdk/testflow/activity/TestFlowBroadcast;)Ljava/lang/Object;", "log", "ACTION_START", "ACTION_RESUME", "ACTION_PAUSE", "ACTION_TEST_SUBMITTED", "ACTION_TEST_SUBMISSION_FAILED", "ACTION_FINISH", "libtestflow_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public enum TestFlowBroadcast {
    ACTION_START("io.mimi.sdk.testflow.START"),
    ACTION_RESUME("io.mimi.sdk.testflow.RESUME"),
    ACTION_PAUSE("io.mimi.sdk.testflow.PAUSE"),
    ACTION_TEST_SUBMITTED("io.mimi.sdk.testflow.TEST_SUBMITTED"),
    ACTION_TEST_SUBMISSION_FAILED("io.mimi.sdk.testflow.TEST_SUBMISSION_FAILED"),
    ACTION_FINISH("io.mimi.sdk.testflow.FINISH");

    static final /* synthetic */ y[] $$delegatedProperties = {k.f33897a.h(new PropertyReference1Impl(TestFlowBroadcast.class, "log", "getLog()Lio/mimi/sdk/common/logging/MimiLog;", 0))};
    private final String action;

    TestFlowBroadcast(String str) {
        this.action = str;
        e eVar = Qa.b.f4319b;
    }

    private final Qa.b getLog() {
        e eVar = Qa.b.f4319b;
        return e.y(this, $$delegatedProperties[0]);
    }

    public final String getAction() {
        return this.action;
    }

    public final void send(Activity activity) {
        h.g(activity, "activity");
        Qa.b.c(getLog(), this.action);
        activity.sendBroadcast(new Intent(this.action));
    }
}

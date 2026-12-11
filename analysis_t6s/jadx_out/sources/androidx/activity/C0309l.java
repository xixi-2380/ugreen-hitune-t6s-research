package androidx.activity;

import android.content.Intent;
import android.content.IntentSender;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;

/* JADX INFO: renamed from: androidx.activity.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0309l extends androidx.activity.result.k {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ androidx.fragment.app.M f7473h;

    public C0309l(androidx.fragment.app.M m2) {
        this.f7473h = m2;
    }

    @Override // androidx.activity.result.k
    public final void b(int i3, p068f.b contract, Object obj) {
        Bundle bundleExtra;
        int i10;
        kotlin.jvm.internal.h.g(contract, "contract");
        androidx.fragment.app.M m2 = this.f7473h;
        p068f.a synchronousResult = contract.getSynchronousResult(m2, obj);
        if (synchronousResult != null) {
            new Handler(Looper.getMainLooper()).post(new C4.h(this, i3, synchronousResult, 1));
            return;
        }
        Intent intentCreateIntent = contract.createIntent(m2, obj);
        if (intentCreateIntent.getExtras() != null) {
            Bundle extras = intentCreateIntent.getExtras();
            kotlin.jvm.internal.h.d(extras);
            if (extras.getClassLoader() == null) {
                intentCreateIntent.setExtrasClassLoader(m2.getClassLoader());
            }
        }
        if (intentCreateIntent.hasExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE")) {
            bundleExtra = intentCreateIntent.getBundleExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
            intentCreateIntent.removeExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
        } else {
            bundleExtra = null;
        }
        Bundle bundle = bundleExtra;
        if ("androidx.activity.result.contract.action.REQUEST_PERMISSIONS".equals(intentCreateIntent.getAction())) {
            String[] stringArrayExtra = intentCreateIntent.getStringArrayExtra("androidx.activity.result.contract.extra.PERMISSIONS");
            if (stringArrayExtra == null) {
                stringArrayExtra = new String[0];
            }
            p055e0.b.n(m2, stringArrayExtra, i3);
            return;
        }
        if (!"androidx.activity.result.contract.action.INTENT_SENDER_REQUEST".equals(intentCreateIntent.getAction())) {
            m2.startActivityForResult(intentCreateIntent, i3, bundle);
            return;
        }
        androidx.activity.result.m mVar = (androidx.activity.result.m) intentCreateIntent.getParcelableExtra("androidx.activity.result.contract.extra.INTENT_SENDER_REQUEST");
        try {
            kotlin.jvm.internal.h.d(mVar);
            i10 = i3;
            try {
                m2.startIntentSenderForResult(mVar.f7501a, i10, mVar.f7502b, mVar.c, mVar.f7503d, 0, bundle);
            } catch (IntentSender.SendIntentException e10) {
                e = e10;
                new Handler(Looper.getMainLooper()).post(new C4.h(this, i10, e, 2));
            }
        } catch (IntentSender.SendIntentException e11) {
            e = e11;
            i10 = i3;
        }
    }
}

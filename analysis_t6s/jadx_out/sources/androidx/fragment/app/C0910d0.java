package androidx.fragment.app;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.Pair;

/* JADX INFO: renamed from: androidx.fragment.app.d0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0910d0 extends p068f.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12983a;

    public /* synthetic */ C0910d0(int i3) {
        this.f12983a = i3;
    }

    @Override // p068f.b
    public final Intent createIntent(Context context, Object obj) {
        Bundle bundleExtra;
        switch (this.f12983a) {
            case 0:
                androidx.activity.result.m mVar = (androidx.activity.result.m) obj;
                Intent intent = new Intent("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST");
                Intent intent2 = mVar.f7502b;
                if (intent2 != null && (bundleExtra = intent2.getBundleExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE")) != null) {
                    intent.putExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE", bundleExtra);
                    intent2.removeExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
                    if (intent2.getBooleanExtra("androidx.fragment.extra.ACTIVITY_OPTIONS_BUNDLE", false)) {
                        mVar = new androidx.activity.result.m(mVar.f7501a, null, mVar.c, mVar.f7503d);
                    }
                }
                intent.putExtra("androidx.activity.result.contract.extra.INTENT_SENDER_REQUEST", mVar);
                if (AbstractC0924k0.N(2)) {
                    Log.v("FragmentManager", "CreateIntent created the following intent: " + intent);
                }
                return intent;
            case 1:
                String[] input = (String[]) obj;
                kotlin.jvm.internal.h.g(input, "input");
                Intent intentPutExtra = new Intent("androidx.activity.result.contract.action.REQUEST_PERMISSIONS").putExtra("androidx.activity.result.contract.extra.PERMISSIONS", input);
                kotlin.jvm.internal.h.f(intentPutExtra, "Intent(ACTION_REQUEST_PE…EXTRA_PERMISSIONS, input)");
                return intentPutExtra;
            case 2:
                String input2 = (String) obj;
                kotlin.jvm.internal.h.g(input2, "input");
                Intent intentPutExtra2 = new Intent("androidx.activity.result.contract.action.REQUEST_PERMISSIONS").putExtra("androidx.activity.result.contract.extra.PERMISSIONS", new String[]{input2});
                kotlin.jvm.internal.h.f(intentPutExtra2, "Intent(ACTION_REQUEST_PE…EXTRA_PERMISSIONS, input)");
                return intentPutExtra2;
            default:
                Intent input3 = (Intent) obj;
                kotlin.jvm.internal.h.g(input3, "input");
                return input3;
        }
    }

    @Override // p068f.b
    public p068f.a getSynchronousResult(Context context, Object obj) {
        switch (this.f12983a) {
            case 1:
                String[] input = (String[]) obj;
                kotlin.jvm.internal.h.g(context, "context");
                kotlin.jvm.internal.h.g(input, "input");
                if (input.length == 0) {
                    return new p068f.a((Serializable) kotlin.collections.E.J());
                }
                for (String str : input) {
                    if (T4.c.a(context, str) != 0) {
                        return null;
                    }
                }
                int iM = kotlin.collections.E.M(input.length);
                if (iM < 16) {
                    iM = 16;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap(iM);
                for (String str2 : input) {
                    Pair pair = new Pair(str2, Boolean.TRUE);
                    linkedHashMap.put(pair.getFirst(), pair.getSecond());
                }
                return new p068f.a(linkedHashMap);
            case 2:
                String input2 = (String) obj;
                kotlin.jvm.internal.h.g(context, "context");
                kotlin.jvm.internal.h.g(input2, "input");
                if (T4.c.a(context, input2) == 0) {
                    return new p068f.a(Boolean.TRUE);
                }
                return null;
            default:
                return super.getSynchronousResult(context, obj);
        }
    }

    @Override // p068f.b
    public final Object parseResult(int i3, Intent intent) {
        switch (this.f12983a) {
            case 0:
                return new androidx.activity.result.b(i3, intent);
            case 1:
                if (i3 != -1) {
                    return kotlin.collections.E.J();
                }
                if (intent == null) {
                    return kotlin.collections.E.J();
                }
                String[] stringArrayExtra = intent.getStringArrayExtra("androidx.activity.result.contract.extra.PERMISSIONS");
                int[] intArrayExtra = intent.getIntArrayExtra("androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS");
                if (intArrayExtra == null || stringArrayExtra == null) {
                    return kotlin.collections.E.J();
                }
                ArrayList arrayList = new ArrayList(intArrayExtra.length);
                for (int i10 : intArrayExtra) {
                    arrayList.add(Boolean.valueOf(i10 == 0));
                }
                return kotlin.collections.E.S(kotlin.collections.s.l1(kotlin.collections.p.t0(stringArrayExtra), arrayList));
            case 2:
                if (intent == null || i3 != -1) {
                    return Boolean.FALSE;
                }
                int[] intArrayExtra2 = intent.getIntArrayExtra("androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS");
                boolean z10 = false;
                if (intArrayExtra2 != null) {
                    for (int i11 : intArrayExtra2) {
                        if (i11 == 0) {
                            z10 = true;
                        }
                    }
                }
                return Boolean.valueOf(z10);
            default:
                return new androidx.activity.result.b(i3, intent);
        }
    }
}

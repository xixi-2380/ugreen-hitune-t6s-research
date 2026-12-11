package androidx.fragment.app;

import android.util.Log;
import java.util.ArrayList;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class X implements androidx.activity.result.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12954a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AbstractC0924k0 f12955b;

    public /* synthetic */ X(AbstractC0924k0 abstractC0924k0, int i3) {
        this.f12954a = i3;
        this.f12955b = abstractC0924k0;
    }

    @Override // androidx.activity.result.c
    public final void onActivityResult(Object obj) {
        switch (this.f12954a) {
            case 0:
                Map map = (Map) obj;
                String[] strArr = (String[]) map.keySet().toArray(new String[0]);
                ArrayList arrayList = new ArrayList(map.values());
                int[] iArr = new int[arrayList.size()];
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    iArr[i3] = ((Boolean) arrayList.get(i3)).booleanValue() ? 0 : -1;
                }
                AbstractC0924k0 abstractC0924k0 = this.f12955b;
                C0914f0 c0914f0 = (C0914f0) abstractC0924k0.f13008G.pollFirst();
                if (c0914f0 == null) {
                    Log.w("FragmentManager", "No permissions were requested for " + this);
                } else {
                    String str = c0914f0.f12986a;
                    int i10 = c0914f0.f12987b;
                    H hC = abstractC0924k0.c.c(str);
                    if (hC == null) {
                        Log.w("FragmentManager", "Permission request result delivered for unknown Fragment " + str);
                    } else {
                        hC.onRequestPermissionsResult(i10, strArr, iArr);
                    }
                }
                break;
            case 1:
                androidx.activity.result.b bVar = (androidx.activity.result.b) obj;
                AbstractC0924k0 abstractC0924k1 = this.f12955b;
                C0914f0 c0914f1 = (C0914f0) abstractC0924k1.f13008G.pollLast();
                if (c0914f1 == null) {
                    Log.w("FragmentManager", "No Activities were started for result for " + this);
                } else {
                    String str2 = c0914f1.f12986a;
                    int i11 = c0914f1.f12987b;
                    H hC2 = abstractC0924k1.c.c(str2);
                    if (hC2 == null) {
                        Log.w("FragmentManager", "Activity result delivered for unknown Fragment " + str2);
                    } else {
                        hC2.onActivityResult(i11, bVar.f7483a, bVar.f7484b);
                    }
                }
                break;
            default:
                androidx.activity.result.b bVar2 = (androidx.activity.result.b) obj;
                AbstractC0924k0 abstractC0924k2 = this.f12955b;
                C0914f0 c0914f2 = (C0914f0) abstractC0924k2.f13008G.pollFirst();
                if (c0914f2 == null) {
                    Log.w("FragmentManager", "No IntentSenders were started for " + this);
                } else {
                    String str3 = c0914f2.f12986a;
                    int i12 = c0914f2.f12987b;
                    H hC3 = abstractC0924k2.c.c(str3);
                    if (hC3 == null) {
                        Log.w("FragmentManager", "Intent Sender result delivered for unknown Fragment " + str3);
                    } else {
                        hC3.onActivityResult(i12, bVar2.f7483a, bVar2.f7484b);
                    }
                }
                break;
        }
    }
}

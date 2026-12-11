package androidx.activity.result;

import java.util.ArrayList;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class j extends f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7492a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ k f7493b;
    public final /* synthetic */ String c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p068f.b f7494d;

    public /* synthetic */ j(k kVar, String str, p068f.b bVar, int i3) {
        this.f7492a = i3;
        this.f7493b = kVar;
        this.c = str;
        this.f7494d = bVar;
    }

    @Override // androidx.activity.result.f
    public final void a(Object obj) {
        switch (this.f7492a) {
            case 0:
                k kVar = this.f7493b;
                ArrayList arrayList = kVar.f7497d;
                LinkedHashMap linkedHashMap = kVar.f7496b;
                String str = this.c;
                Object obj2 = linkedHashMap.get(str);
                p068f.b bVar = this.f7494d;
                if (obj2 == null) {
                    throw new IllegalStateException(("Attempting to launch an unregistered ActivityResultLauncher with contract " + bVar + " and input " + obj + ". You must ensure the ActivityResultLauncher is registered before calling launch().").toString());
                }
                int iIntValue = ((Number) obj2).intValue();
                arrayList.add(str);
                try {
                    kVar.b(iIntValue, bVar, obj);
                    return;
                } catch (Exception e10) {
                    arrayList.remove(str);
                    throw e10;
                }
            default:
                k kVar2 = this.f7493b;
                ArrayList arrayList2 = kVar2.f7497d;
                LinkedHashMap linkedHashMap2 = kVar2.f7496b;
                String str2 = this.c;
                Object obj3 = linkedHashMap2.get(str2);
                p068f.b bVar2 = this.f7494d;
                if (obj3 == null) {
                    throw new IllegalStateException(("Attempting to launch an unregistered ActivityResultLauncher with contract " + bVar2 + " and input " + obj + ". You must ensure the ActivityResultLauncher is registered before calling launch().").toString());
                }
                int iIntValue2 = ((Number) obj3).intValue();
                arrayList2.add(str2);
                try {
                    kVar2.b(iIntValue2, bVar2, obj);
                    return;
                } catch (Exception e11) {
                    arrayList2.remove(str2);
                    throw e11;
                }
        }
    }

    @Override // androidx.activity.result.f
    public final void b() {
        switch (this.f7492a) {
            case 0:
                this.f7493b.f(this.c);
                break;
            default:
                this.f7493b.f(this.c);
                break;
        }
    }
}

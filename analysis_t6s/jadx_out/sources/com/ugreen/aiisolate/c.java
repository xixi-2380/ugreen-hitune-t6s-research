package com.ugreen.aiisolate;

import A.n;
import C4.C0171f;
import android.content.Context;
import com.ugreen.aiaudio.contract.N;
import com.ugreen.aiaudio.contract.O;
import com.ugreen.aiaudio.core.j;
import com.ugreen.aiaudio.vendor.joygem.i;
import com.ugreen.aiaudio.vendor.sparkchain.m;
import com.ugreen.iot.utils.o;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.E;
import kotlin.collections.EmptyList;
import kotlin.collections.EmptySet;
import kotlin.collections.J;
import kotlin.collections.p;
import kotlin.collections.s;
import kotlin.collections.t;
import kotlin.collections.u;
import kotlin.jvm.internal.h;
import kotlinx.coroutines.flow.InterfaceC2082i;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class c implements com.ugreen.rnmodule.ear.ai.isolate.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.ugreen.rnmodule.ear.ai.isolate.c f27486a;

    public c(Context context, EmptyList additionalFactories, Map map, Map map2, EmptySet additionalAgentAuthTypes) {
        o oVar = o.f29090a;
        h.g(additionalFactories, "additionalFactories");
        h.g(additionalAgentAuthTypes, "additionalAgentAuthTypes");
        Context applicationContext = context.getApplicationContext();
        h.f(applicationContext, "getApplicationContext(...)");
        com.ugreen.rnmodule.ear.ai.isolate.e eVar = new com.ugreen.rnmodule.ear.ai.isolate.e();
        eVar.f29475b = "";
        String absolutePath = new File(applicationContext.getFilesDir(), "u_log/joygem_log.txt").getAbsolutePath();
        boolean z10 = (applicationContext.getApplicationInfo().flags & 2) != 0;
        D1.e eVar2 = new D1.e(applicationContext, 15);
        i iVar = new i(new a(applicationContext, absolutePath, z10));
        d.f27488b = new DomesticIsolateAiProvider$Companion$createDelegate$1(iVar);
        m mVar = new m(new S8.a(applicationContext));
        ArrayList arrayListP0 = s.P0(additionalFactories, t.b0(iVar, mVar));
        n nVar = new n(applicationContext);
        C0171f c0171f = new C0171f(arrayListP0);
        synchronized (c0171f) {
            c0171f.f600b = true;
        }
        com.ugreen.aiaudio.core.i iVar2 = new com.ugreen.aiaudio.core.i(new j(), new com.ugreen.aiaudio.core.h(c0171f, nVar, eVar2));
        Map mapJ = E.J();
        LinkedHashMap linkedHashMapQ = E.Q(E.O(new Pair(new N(O.f27014a), iVar), new Pair(new N(O.f27015b), mVar)), map);
        int iM = E.M(u.h0(arrayListP0));
        LinkedHashMap linkedHashMap = new LinkedHashMap(iM < 16 ? 16 : iM);
        Iterator it = arrayListP0.iterator();
        while (it.hasNext()) {
            Pair pair = new Pair(new N(((com.ugreen.aiaudio.core.b) it.next()).a()), oVar);
            linkedHashMap.put(pair.getFirst(), pair.getSecond());
        }
        int iM2 = E.M(u.h0(arrayListP0));
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(iM2 >= 16 ? iM2 : 16);
        Iterator it2 = arrayListP0.iterator();
        while (it2.hasNext()) {
            Pair pair2 = new Pair(new N(((com.ugreen.aiaudio.core.b) it2.next()).a()), oVar);
            linkedHashMap2.put(pair2.getFirst(), pair2.getSecond());
        }
        String str = O.f27014a;
        Pair pair3 = new Pair(new N(str), iVar);
        String str2 = O.f27015b;
        this.f27486a = new com.ugreen.rnmodule.ear.ai.isolate.c(iVar2, eVar, mapJ, linkedHashMapQ, linkedHashMap, linkedHashMap2, E.Q(E.O(pair3, new Pair(new N(str2), mVar)), map2), J.V(p.U0(new N[]{new N(str), new N(str2)}), additionalAgentAuthTypes));
    }

    @Override // com.ugreen.rnmodule.ear.ai.isolate.d
    public final InterfaceC2082i a(int i3, String text, String language) {
        h.g(text, "text");
        h.g(language, "language");
        return this.f27486a.a(i3, text, language);
    }

    @Override // com.ugreen.rnmodule.ear.ai.isolate.d
    public final InterfaceC2082i b(String filePath, String str, String str2) {
        h.g(filePath, "filePath");
        return this.f27486a.b(filePath, str, str2);
    }

    @Override // com.ugreen.rnmodule.ear.ai.isolate.d
    public final InterfaceC2082i c(Context context, String str, int i3, int i10, String str2, String str3) {
        h.g(context, "context");
        return this.f27486a.c(context, str, i3, i10, str2, str3);
    }

    @Override // com.ugreen.rnmodule.ear.ai.isolate.d
    public final p116i9.a d() {
        return this.f27486a.d();
    }

    @Override // com.ugreen.rnmodule.ear.ai.isolate.d
    public final InterfaceC2082i e(String recordId, String text, String language, String summaryTemplateId, String str, int i3) {
        h.g(recordId, "recordId");
        h.g(text, "text");
        h.g(language, "language");
        h.g(summaryTemplateId, "summaryTemplateId");
        return this.f27486a.e(recordId, text, language, summaryTemplateId, str, i3);
    }

    @Override // com.ugreen.rnmodule.ear.ai.isolate.d
    public final InterfaceC2082i f(boolean z10) {
        return this.f27486a.f(z10);
    }

    @Override // com.ugreen.rnmodule.ear.ai.isolate.d
    public final InterfaceC2082i g(String text, String from, String to) {
        h.g(text, "text");
        h.g(from, "from");
        h.g(to, "to");
        return this.f27486a.g(text, from, to);
    }

    public final void h() {
        this.f27486a.x();
    }
}

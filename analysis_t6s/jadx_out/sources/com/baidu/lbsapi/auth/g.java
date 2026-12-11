package com.baidu.lbsapi.auth;

import android.content.Context;
import androidx.appcompat.widget.d1;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f16006a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<HashMap<String, String>> f16007b = null;
    private a<String> c = null;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public interface a<Result> {
        void a(Result result);
    }

    public g(Context context) {
        this.f16006a = context;
    }

    public void a(HashMap<String, String> map, String[] strArr, a<String> aVar) {
        this.f16007b = a(map, strArr);
        this.c = aVar;
        new Thread(new h(this)).start();
    }

    private void a(String str) {
        JSONObject jSONObject;
        if (str == null) {
            str = "";
        }
        try {
            jSONObject = new JSONObject(str);
            if (!jSONObject.has("status")) {
                jSONObject.put("status", -1);
            }
        } catch (JSONException unused) {
            jSONObject = new JSONObject();
            try {
                jSONObject.put("status", -1);
            } catch (JSONException e10) {
                e10.printStackTrace();
            }
        }
        a<String> aVar = this.c;
        if (aVar != null) {
            aVar.a(jSONObject.toString());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(List<HashMap<String, String>> list) throws Throwable {
        int i3;
        b.a("syncConnect start Thread id = " + String.valueOf(Thread.currentThread().getId()));
        if (list != null && list.size() != 0) {
            ArrayList arrayList = new ArrayList();
            int i10 = 0;
            while (i10 < list.size()) {
                b.a(d1.m(i10, "syncConnect resuest ", "  start!!!"));
                HashMap<String, String> map = list.get(i10);
                i iVar = new i(this.f16006a);
                if (iVar.a()) {
                    String strA = iVar.a(map);
                    if (strA == null) {
                        strA = "";
                    }
                    b.a(androidx.media3.common.d.d(i10, "syncConnect resuest ", "  result:", strA));
                    arrayList.add(strA);
                    try {
                        JSONObject jSONObject = new JSONObject(strA);
                        if (jSONObject.has("status") && jSONObject.getInt("status") == 0) {
                            b.a("auth end and break");
                            a(strA);
                            return;
                        }
                    } catch (JSONException unused) {
                        b.a("continue-------------------------------");
                    }
                } else {
                    b.a("Current network is not available.");
                    arrayList.add(ErrorMessage.a("Current network is not available."));
                }
                b.a("syncConnect end");
                i10++;
            }
            StringBuilder sbP = D0.c.p(i10, "--iiiiii:", "<><>paramList.size():");
            sbP.append(list.size());
            sbP.append("<><>authResults.size():");
            sbP.append(arrayList.size());
            b.a(sbP.toString());
            if (list.size() <= 0 || i10 != list.size() || arrayList.size() <= 0 || i10 != arrayList.size() || (i3 = i10 - 1) <= 0) {
                return;
            }
            try {
                JSONObject jSONObject2 = new JSONObject((String) arrayList.get(i3));
                if (!jSONObject2.has("status") || jSONObject2.getInt("status") == 0) {
                    return;
                }
                b.a("i-1 result is not 0,return first result");
                a((String) arrayList.get(0));
                return;
            } catch (JSONException e10) {
                a(ErrorMessage.a("JSONException:" + e10.getMessage()));
                return;
            }
        }
        b.c("syncConnect failed,params list is null or size is 0");
    }

    private List<HashMap<String, String>> a(HashMap<String, String> map, String[] strArr) {
        ArrayList arrayList = new ArrayList();
        if (strArr != null && strArr.length > 0) {
            for (String str : strArr) {
                HashMap map2 = new HashMap();
                Iterator<String> it = map.keySet().iterator();
                while (it.hasNext()) {
                    String string = it.next().toString();
                    map2.put(string, map.get(string));
                }
                map2.put("mcode", str);
                arrayList.add(map2);
            }
            return arrayList;
        }
        HashMap map3 = new HashMap();
        Iterator<String> it2 = map.keySet().iterator();
        while (it2.hasNext()) {
            String string2 = it2.next().toString();
            map3.put(string2, map.get(string2));
        }
        arrayList.add(map3);
        return arrayList;
    }
}

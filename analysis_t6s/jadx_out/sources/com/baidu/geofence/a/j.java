package com.baidu.geofence.a;

import android.text.TextUtils;
import androidx.appcompat.widget.d1;
import com.baidu.location.Jni;
import com.baidu.location.b.x;
import com.baidu.location.e.o;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class j extends com.baidu.location.e.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f15974a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<String> f15975b = null;
    private boolean c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f15976d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ArrayList<StringBuilder> f15977e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private a f15978f;

    public interface a {
        void clear();
    }

    public j() {
        this.k = new HashMap();
        this.f15974a = 0;
    }

    public void a(a aVar) {
        this.f15978f = aVar;
    }

    @Override // com.baidu.location.e.g
    public void b() {
        Map<String, Object> map;
        String str;
        String strM;
        this.k.clear();
        this.k.put("qt", "cltrw");
        this.f16842h = o.d();
        for (int i3 = 0; i3 < this.f15975b.size(); i3++) {
            ArrayList<StringBuilder> arrayList = this.f15977e;
            if (arrayList == null || arrayList.isEmpty() || TextUtils.isEmpty(this.f15977e.get(i3).toString())) {
                map = this.k;
                strM = d1.m(i3, "cltr[", "]");
                str = this.f15975b.get(i3);
            } else {
                map = this.k;
                strM = d1.m(i3, "cltr[", "]");
                str = this.f15975b.get(i3) + "&" + Jni.encode(this.f15977e.get(i3).toString());
            }
            map.put(strM, str);
        }
        this.k.put("info", Jni.encode(com.baidu.location.e.b.a().d() + "&isgeofence=1"));
        this.k.put("trtm", String.format(Locale.CHINA, "%d", Long.valueOf(System.currentTimeMillis())));
        this.f15975b.clear();
    }

    public void a(ArrayList<StringBuilder> arrayList) {
        this.f15977e = arrayList;
    }

    @Override // com.baidu.location.e.g
    public void a(boolean z10) {
        String str;
        this.f15976d = false;
        if (z10 && (str = this.j) != null) {
            try {
                new JSONObject(str);
                a aVar = this.f15978f;
                if (aVar != null) {
                    aVar.clear();
                }
                this.f15976d = true;
            } catch (Exception unused) {
            }
        }
        boolean z11 = this.f15976d;
        if (!z11) {
            this.f15974a++;
        }
        if (z11) {
            this.f15974a = 0;
        }
        this.f15975b.clear();
        this.c = false;
    }

    public boolean a(String[] strArr) {
        if (!this.c && this.f15974a < 10) {
            if (strArr != null) {
                for (String str : strArr) {
                    if (this.f15975b == null) {
                        this.f15975b = new ArrayList();
                    }
                    this.f15975b.add(str);
                }
            }
            List<String> list = this.f15975b;
            if (list != null && list.size() > 0) {
                this.c = true;
                ExecutorService executorServiceC = x.a().c();
                if (executorServiceC != null) {
                    a(executorServiceC, o.d());
                } else {
                    e(o.d());
                }
                return true;
            }
        }
        return false;
    }
}

package Me;

import B4.p;
import C4.A;
import C4.G;
import android.content.Context;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import com.google.common.base.y;
import com.google.common.collect.ImmutableList;
import java.util.HashMap;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static a f3483f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f3484a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f3485b;
    public Object c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f3486d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f3487e;

    public a() {
        this.f3485b = false;
        new B6.a(this, 7);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0024  */
    /* JADX WARN: Multi-variable type inference failed */
    public a(Context context) {
        String strD;
        this.c = context.getApplicationContext();
        int i3 = G.f575a;
        TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
        if (telephonyManager != null) {
            String networkCountryIso = telephonyManager.getNetworkCountryIso();
            if (TextUtils.isEmpty(networkCountryIso)) {
                strD = y.D(Locale.getDefault().getCountry());
            } else {
                strD = y.D(networkCountryIso);
            }
        } else {
            strD = y.D(Locale.getDefault().getCountry());
        }
        ImmutableList immutableListOf = p.f260n.get(strD);
        immutableListOf = immutableListOf.isEmpty() ? ImmutableList.of(2, 2, 2, 2, 2, 2) : immutableListOf;
        HashMap map = new HashMap(8);
        map.put(0, 1000000L);
        ImmutableList immutableList = p.f261o;
        map.put(2, (Long) immutableList.get(((Integer) immutableListOf.get(0)).intValue()));
        map.put(3, (Long) p.f262p.get(((Integer) immutableListOf.get(1)).intValue()));
        map.put(4, (Long) p.f263q.get(((Integer) immutableListOf.get(2)).intValue()));
        map.put(5, (Long) p.f264r.get(((Integer) immutableListOf.get(3)).intValue()));
        map.put(10, (Long) p.f265s.get(((Integer) immutableListOf.get(4)).intValue()));
        map.put(9, (Long) p.f266t.get(((Integer) immutableListOf.get(5)).intValue()));
        map.put(7, (Long) immutableList.get(((Integer) immutableListOf.get(0)).intValue()));
        this.f3486d = map;
        this.f3484a = 2000;
        this.f3487e = A.f562a;
        this.f3485b = true;
    }
}

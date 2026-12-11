package com.baidu.mshield.sharedpreferences;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.TextUtils;
import com.baidu.mshield.utility.g;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class c implements SharedPreferences {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public SharedPreferences f18427a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Context f18428b;
    public int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public SharedPreferences.Editor f18429d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f18430e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f18431f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f18432g;

    public c(Context context, SharedPreferences sharedPreferences, String str, boolean z10, int i3) {
        this(context, sharedPreferences, str, z10, i3, null);
    }

    public final Bundle a(String str, String str2, String str3) {
        try {
            com.baidu.mshield.b.c.a.b("SPT callProviderGet:" + str + "_" + str2 + "_" + str3);
            Bundle bundle = new Bundle();
            bundle.putString("operation", str);
            bundle.putString("pref_name", this.f18431f);
            bundle.putString("key", str2);
            bundle.putString("defult_value", str3);
            if (this.f18430e) {
                return TextUtils.isEmpty(this.f18432g) ? g.a(this.f18428b, "CallPreferences", bundle) : g.a(this.f18428b, "CallPreferences", bundle, this.f18432g);
            }
            return g.a(this.f18428b, "CallPreferences", bundle);
        } catch (Throwable th) {
            com.baidu.mshield.utility.a.a(th);
            return null;
        }
    }

    @Override // android.content.SharedPreferences
    public boolean contains(String str) {
        throw new RuntimeException("This preference not allow to call contains.");
    }

    @Override // android.content.SharedPreferences
    public SharedPreferences.Editor edit() {
        SharedPreferences.Editor editor = this.f18429d;
        if (editor != null) {
            return editor;
        }
        SharedPreferences sharedPreferences = this.f18427a;
        if (sharedPreferences != null) {
            return sharedPreferences.edit();
        }
        return null;
    }

    @Override // android.content.SharedPreferences
    public Map<String, ?> getAll() {
        throw new RuntimeException("This preference not allow to call getAll.");
    }

    @Override // android.content.SharedPreferences
    public boolean getBoolean(String str, boolean z10) {
        try {
            if (this.c != 1 || (this.f18430e && !TextUtils.isEmpty(this.f18432g))) {
                Bundle bundleA = a("getBoolean", str, String.valueOf(z10));
                if (bundleA != null) {
                    com.baidu.mshield.b.c.a.b("SPT getBoolean:return by resultBundle");
                    return bundleA.getBoolean("result", z10);
                }
            } else if (this.f18427a != null) {
                com.baidu.mshield.b.c.a.b("SPT getBoolean:return by mBase");
                return this.f18427a.getBoolean(str, z10);
            }
            return z10;
        } catch (Throwable th) {
            com.baidu.mshield.utility.a.a(th);
            return z10;
        }
    }

    @Override // android.content.SharedPreferences
    public float getFloat(String str, float f10) {
        try {
            if (this.c != 1 || (this.f18430e && !TextUtils.isEmpty(this.f18432g))) {
                Bundle bundleA = a("getFloat", str, String.valueOf(f10));
                if (bundleA != null) {
                    com.baidu.mshield.b.c.a.b("SPT getFloat:return by resultBundle");
                    return bundleA.getFloat("result", f10);
                }
            } else if (this.f18427a != null) {
                com.baidu.mshield.b.c.a.b("SPT getFloat:return by mBase");
                return this.f18427a.getFloat(str, f10);
            }
            return f10;
        } catch (Throwable th) {
            com.baidu.mshield.utility.a.a(th);
            return f10;
        }
    }

    @Override // android.content.SharedPreferences
    public int getInt(String str, int i3) {
        try {
            if (this.c != 1 || (this.f18430e && !TextUtils.isEmpty(this.f18432g))) {
                Bundle bundleA = a("getInt", str, String.valueOf(i3));
                if (bundleA != null) {
                    com.baidu.mshield.b.c.a.b("SPT getInt:return by resultBundle");
                    return bundleA.getInt("result", i3);
                }
            } else if (this.f18427a != null) {
                com.baidu.mshield.b.c.a.b("SPT getInt:return by mBase");
                return this.f18427a.getInt(str, i3);
            }
            return i3;
        } catch (Throwable th) {
            com.baidu.mshield.utility.a.a(th);
            return i3;
        }
    }

    @Override // android.content.SharedPreferences
    public long getLong(String str, long j) {
        try {
            if (this.c != 1 || (this.f18430e && !TextUtils.isEmpty(this.f18432g))) {
                Bundle bundleA = a("getLong", str, String.valueOf(j));
                if (bundleA != null) {
                    com.baidu.mshield.b.c.a.b("SPT getLong:return by resultBundle");
                    return bundleA.getLong("result", j);
                }
            } else if (this.f18427a != null) {
                com.baidu.mshield.b.c.a.b("SPT getLong:return by mBase");
                return this.f18427a.getLong(str, j);
            }
            return j;
        } catch (Throwable th) {
            com.baidu.mshield.utility.a.a(th);
            return j;
        }
    }

    @Override // android.content.SharedPreferences
    public String getString(String str, String str2) {
        try {
            if (this.c != 1 || (this.f18430e && !TextUtils.isEmpty(this.f18432g))) {
                Bundle bundleA = a("getString", str, str2);
                if (bundleA != null) {
                    com.baidu.mshield.b.c.a.b("SPT getString:return by resultBundle");
                    return bundleA.getString("result", str2);
                }
            } else if (this.f18427a != null) {
                com.baidu.mshield.b.c.a.b("SPT getString:return by mBase");
                return this.f18427a.getString(str, str2);
            }
            return str2;
        } catch (Throwable th) {
            com.baidu.mshield.utility.a.a(th);
            return str2;
        }
    }

    @Override // android.content.SharedPreferences
    public Set<String> getStringSet(String str, Set<String> set) {
        throw new RuntimeException("This preference not allow to call getStringSet.");
    }

    @Override // android.content.SharedPreferences
    public void registerOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
        try {
            SharedPreferences sharedPreferences = this.f18427a;
            if (sharedPreferences != null) {
                sharedPreferences.registerOnSharedPreferenceChangeListener(onSharedPreferenceChangeListener);
            }
        } catch (Throwable th) {
            com.baidu.mshield.utility.a.a(th);
        }
    }

    @Override // android.content.SharedPreferences
    public void unregisterOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
        try {
            SharedPreferences sharedPreferences = this.f18427a;
            if (sharedPreferences != null) {
                sharedPreferences.unregisterOnSharedPreferenceChangeListener(onSharedPreferenceChangeListener);
            }
        } catch (Throwable th) {
            com.baidu.mshield.utility.a.a(th);
        }
    }

    public c(Context context, SharedPreferences sharedPreferences, String str, boolean z10, int i3, String str2) {
        this.f18428b = context;
        this.c = i3;
        this.f18427a = sharedPreferences;
        this.f18429d = new b(context, sharedPreferences != null ? sharedPreferences.edit() : null, str, z10, this.c);
        this.f18430e = z10;
        this.f18431f = str;
        this.f18432g = str2;
    }
}

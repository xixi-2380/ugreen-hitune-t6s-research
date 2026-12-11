package com.baidu.mshield.sharedpreferences;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.TextUtils;
import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.baidu.mshield.utility.g;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class b implements SharedPreferences.Editor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public SharedPreferences.Editor f18422a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Context f18423b;
    public int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f18424d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f18425e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f18426f;

    public b(Context context, SharedPreferences.Editor editor, String str, boolean z10, int i3) {
        this(context, editor, str, z10, i3, null);
    }

    public final Bundle a(Bundle bundle) {
        try {
            com.baidu.mshield.b.c.a.b("SPT callProviderPut:" + bundle);
            bundle.putString("pref_name", this.f18424d);
            if (this.f18425e) {
                return TextUtils.isEmpty(this.f18426f) ? g.a(this.f18423b, "CallPreferences", bundle) : g.a(this.f18423b, "CallPreferences", bundle, this.f18426f);
            }
            return g.a(this.f18423b, "CallPreferences", bundle);
        } catch (Throwable th) {
            com.baidu.mshield.utility.a.a(th);
            return null;
        }
    }

    @Override // android.content.SharedPreferences.Editor
    public void apply() {
        SharedPreferences.Editor editor;
        if (this.c == 1) {
            if ((!this.f18425e || TextUtils.isEmpty(this.f18426f)) && (editor = this.f18422a) != null) {
                editor.apply();
            }
        }
    }

    @Override // android.content.SharedPreferences.Editor
    public SharedPreferences.Editor clear() {
        throw new RuntimeException("This editor not allow to call clear.");
    }

    @Override // android.content.SharedPreferences.Editor
    public boolean commit() {
        SharedPreferences.Editor editor;
        if (this.c != 1 || ((this.f18425e && !TextUtils.isEmpty(this.f18426f)) || (editor = this.f18422a) == null)) {
            return true;
        }
        return editor.commit();
    }

    @Override // android.content.SharedPreferences.Editor
    public SharedPreferences.Editor putBoolean(String str, boolean z10) {
        try {
            if (this.c != 1 || (this.f18425e && !TextUtils.isEmpty(this.f18426f))) {
                Bundle bundle = new Bundle();
                bundle.putString("operation", "putBoolean");
                bundle.putString("key", str);
                bundle.putBoolean(TmpConstant.PROPERTY_VALUE, z10);
                a(bundle);
                return this;
            }
            if (this.f18422a != null) {
                com.baidu.mshield.b.c.a.b("SPT putBoolean:put by mBase");
                SharedPreferences.Editor editor = this.f18422a;
                if (editor != null) {
                    editor.putBoolean(str, z10);
                }
            }
            return this;
        } catch (Throwable th) {
            com.baidu.mshield.utility.a.a(th);
            return this;
        }
    }

    @Override // android.content.SharedPreferences.Editor
    public SharedPreferences.Editor putFloat(String str, float f10) {
        try {
            if (this.c != 1 || (this.f18425e && !TextUtils.isEmpty(this.f18426f))) {
                Bundle bundle = new Bundle();
                bundle.putString("operation", "putFloat");
                bundle.putString("key", str);
                bundle.putFloat(TmpConstant.PROPERTY_VALUE, f10);
                a(bundle);
                return this;
            }
            if (this.f18422a != null) {
                com.baidu.mshield.b.c.a.b("SPT putFloat:put by mBase");
                SharedPreferences.Editor editor = this.f18422a;
                if (editor != null) {
                    editor.putFloat(str, f10);
                }
            }
            return this;
        } catch (Throwable th) {
            com.baidu.mshield.utility.a.a(th);
            return this;
        }
    }

    @Override // android.content.SharedPreferences.Editor
    public SharedPreferences.Editor putInt(String str, int i3) {
        try {
            if (this.c != 1 || (this.f18425e && !TextUtils.isEmpty(this.f18426f))) {
                Bundle bundle = new Bundle();
                bundle.putString("operation", "putInt");
                bundle.putString("key", str);
                bundle.putInt(TmpConstant.PROPERTY_VALUE, i3);
                a(bundle);
                return this;
            }
            if (this.f18422a != null) {
                com.baidu.mshield.b.c.a.b("SPT putInt:put by mBase");
                SharedPreferences.Editor editor = this.f18422a;
                if (editor != null) {
                    editor.putInt(str, i3);
                }
            }
            return this;
        } catch (Throwable th) {
            com.baidu.mshield.utility.a.a(th);
            return this;
        }
    }

    @Override // android.content.SharedPreferences.Editor
    public SharedPreferences.Editor putLong(String str, long j) {
        try {
            if (this.c != 1 || (this.f18425e && !TextUtils.isEmpty(this.f18426f))) {
                Bundle bundle = new Bundle();
                bundle.putString("operation", "putLong");
                bundle.putString("key", str);
                bundle.putLong(TmpConstant.PROPERTY_VALUE, j);
                a(bundle);
                return this;
            }
            if (this.f18422a != null) {
                com.baidu.mshield.b.c.a.b("SPT putLong:put by mBase");
                SharedPreferences.Editor editor = this.f18422a;
                if (editor != null) {
                    editor.putLong(str, j);
                }
            }
            return this;
        } catch (Throwable th) {
            com.baidu.mshield.utility.a.a(th);
            return this;
        }
    }

    @Override // android.content.SharedPreferences.Editor
    public SharedPreferences.Editor putString(String str, String str2) {
        try {
            if (this.c != 1 || (this.f18425e && !TextUtils.isEmpty(this.f18426f))) {
                Bundle bundle = new Bundle();
                bundle.putString("operation", "putString");
                bundle.putString("key", str);
                bundle.putString(TmpConstant.PROPERTY_VALUE, str2);
                a(bundle);
                return this;
            }
            if (this.f18422a != null) {
                com.baidu.mshield.b.c.a.b("SPT putString:put by mBase");
                SharedPreferences.Editor editor = this.f18422a;
                if (editor != null) {
                    editor.putString(str, str2);
                }
            }
            return this;
        } catch (Throwable th) {
            com.baidu.mshield.utility.a.a(th);
            return this;
        }
    }

    @Override // android.content.SharedPreferences.Editor
    public SharedPreferences.Editor putStringSet(String str, Set<String> set) {
        throw new RuntimeException("This editor not allow to call putStringSet.");
    }

    @Override // android.content.SharedPreferences.Editor
    public SharedPreferences.Editor remove(String str) {
        throw new RuntimeException("This editor not allow to call remove.");
    }

    public b(Context context, SharedPreferences.Editor editor, String str, boolean z10, int i3, String str2) {
        this.f18423b = context;
        this.f18422a = editor;
        this.c = i3;
        this.f18424d = str;
        this.f18425e = z10;
        this.f18426f = str2;
    }
}

package j$.time.format;

import java.text.ParsePosition;

/* JADX INFO: loaded from: classes2.dex */
public class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f33300a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f33301b;
    public final char c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public m f33302d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public m f33303e;

    public boolean b(char c, char c10) {
        return c == c10;
    }

    public m(String str, String str2, m mVar) {
        this.f33300a = str;
        this.f33301b = str2;
        this.f33302d = mVar;
        if (str.isEmpty()) {
            this.c = (char) 65535;
        } else {
            this.c = this.f33300a.charAt(0);
        }
    }

    public final String c(CharSequence charSequence, ParsePosition parsePosition) {
        int index = parsePosition.getIndex();
        int length = charSequence.length();
        if (!e(charSequence, index, length)) {
            return null;
        }
        int length2 = this.f33300a.length() + index;
        m mVar = this.f33302d;
        if (mVar != null && length2 != length) {
            while (!b(mVar.c, charSequence.charAt(length2))) {
                mVar = mVar.f33303e;
                if (mVar == null) {
                }
            }
            parsePosition.setIndex(length2);
            String strC = mVar.c(charSequence, parsePosition);
            if (strC != null) {
                return strC;
            }
        }
        parsePosition.setIndex(length2);
        return this.f33301b;
    }

    public m d(String str, String str2, m mVar) {
        return new m(str, str2, mVar);
    }

    public boolean e(CharSequence charSequence, int i3, int i10) {
        if (charSequence instanceof String) {
            return ((String) charSequence).startsWith(this.f33300a, i3);
        }
        int length = this.f33300a.length();
        if (length > i10 - i3) {
            return false;
        }
        int i11 = 0;
        while (true) {
            int i12 = length - 1;
            if (length <= 0) {
                return true;
            }
            int i13 = i11 + 1;
            int i14 = i3 + 1;
            if (!b(this.f33300a.charAt(i11), charSequence.charAt(i3))) {
                return false;
            }
            i3 = i14;
            length = i12;
            i11 = i13;
        }
    }

    public final boolean a(String str, String str2) {
        int i3 = 0;
        while (i3 < str.length() && i3 < this.f33300a.length() && b(str.charAt(i3), this.f33300a.charAt(i3))) {
            i3++;
        }
        if (i3 == this.f33300a.length()) {
            if (i3 < str.length()) {
                String strSubstring = str.substring(i3);
                for (m mVar = this.f33302d; mVar != null; mVar = mVar.f33303e) {
                    if (b(mVar.c, strSubstring.charAt(0))) {
                        return mVar.a(strSubstring, str2);
                    }
                }
                m mVarD = d(strSubstring, str2, null);
                mVarD.f33303e = this.f33302d;
                this.f33302d = mVarD;
                return true;
            }
            this.f33301b = str2;
            return true;
        }
        m mVarD2 = d(this.f33300a.substring(i3), this.f33301b, this.f33302d);
        this.f33300a = str.substring(0, i3);
        this.f33302d = mVarD2;
        if (i3 < str.length()) {
            this.f33302d.f33303e = d(str.substring(i3), str2, null);
            this.f33301b = null;
            return true;
        }
        this.f33301b = str2;
        return true;
    }
}

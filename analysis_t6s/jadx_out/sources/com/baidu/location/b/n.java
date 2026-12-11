package com.baidu.location.b;

import android.util.Base64;
import com.baidu.location.Jni;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes.dex */
public class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f16306a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String[] f16307b;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static n f16308a = new n();
    }

    private n() {
        this.f16306a = false;
        this.f16307b = null;
        try {
            String str = Jni.getldkaiv();
            if (str == null || !str.contains("|")) {
                return;
            }
            String[] strArrSplit = str.split("\\|");
            this.f16307b = strArrSplit;
            if (strArrSplit == null || strArrSplit.length != 2) {
                return;
            }
            this.f16306a = true;
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    public static n a() {
        return a.f16308a;
    }

    public synchronized String b(String str) {
        if (!this.f16306a) {
            return null;
        }
        try {
            IvParameterSpec ivParameterSpec = new IvParameterSpec(this.f16307b[1].getBytes("UTF-8"));
            SecretKeySpec secretKeySpec = new SecretKeySpec(this.f16307b[0].getBytes("UTF-8"), "AES");
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5PADDING");
            cipher.init(2, secretKeySpec, ivParameterSpec);
            return new String(cipher.doFinal(Base64.decode(str, 0)), "UTF-8");
        } catch (Exception e10) {
            e10.printStackTrace();
            return null;
        }
    }

    public synchronized String a(String str) {
        if (this.f16306a) {
            try {
                IvParameterSpec ivParameterSpec = new IvParameterSpec(this.f16307b[1].getBytes("UTF-8"));
                SecretKeySpec secretKeySpec = new SecretKeySpec(this.f16307b[0].getBytes("UTF-8"), "AES");
                Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5PADDING");
                cipher.init(1, secretKeySpec, ivParameterSpec);
                return Base64.encodeToString(cipher.doFinal(str.getBytes()), 0);
            } catch (Exception e10) {
                e10.printStackTrace();
                return null;
            }
        }
        return null;
    }

    public boolean b() {
        return this.f16306a;
    }
}

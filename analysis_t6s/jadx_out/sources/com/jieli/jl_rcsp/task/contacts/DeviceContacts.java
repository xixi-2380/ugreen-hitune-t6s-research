package com.jieli.jl_rcsp.task.contacts;

import android.text.TextUtils;
import androidx.appcompat.widget.d1;
import com.google.android.exoplayer2.AbstractC1141j;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class DeviceContacts {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public short f23200a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f23201b;
    public String c;

    public DeviceContacts(short s10, String str, String str2) {
        this.f23200a = s10;
        this.f23201b = str;
        this.c = str2;
    }

    public static List<DeviceContacts> fromData(short s10, byte[] bArr) {
        ArrayList arrayList = new ArrayList();
        if (bArr != null && bArr.length >= 40) {
            for (int i3 = 0; i3 <= bArr.length - 40; i3 += 40) {
                byte[] bArr2 = new byte[20];
                byte[] bArr3 = new byte[20];
                System.arraycopy(bArr, i3, bArr2, 0, 20);
                System.arraycopy(bArr, i3 + 20, bArr3, 0, 20);
                arrayList.add(new DeviceContacts(s10, new String(bArr2).trim(), new String(bArr3).trim()));
            }
        }
        return arrayList;
    }

    public static byte[] getTextData(String str) {
        if (TextUtils.isEmpty(str)) {
            return new byte[0];
        }
        byte[] bytes = str.getBytes();
        while (bytes.length > 20) {
            str = AbstractC1141j.l(1, 0, str);
            bytes = str.getBytes();
        }
        return bytes;
    }

    public static String toString(List<DeviceContacts> list) {
        if (list == null || list.size() < 1) {
            return "no contacts";
        }
        StringBuilder sb2 = new StringBuilder();
        Iterator<DeviceContacts> it = list.iterator();
        while (it.hasNext()) {
            sb2.append(it.next().toString());
        }
        return sb2.toString();
    }

    public short getFileId() {
        return this.f23200a;
    }

    public String getMobile() {
        return this.c;
    }

    public String getName() {
        return this.f23201b;
    }

    public void setMobile(String str) {
        this.c = str;
    }

    public void setName(String str) {
        this.f23201b = str;
    }

    public byte[] toData() {
        byte[] textData = getTextData(this.f23201b);
        byte[] textData2 = getTextData(this.c);
        return ByteBuffer.allocate(40).put(textData).put(new byte[20 - textData.length]).put(textData2).put(new byte[20 - textData2.length]).array();
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("DeviceContacts{fileId=");
        sb2.append((int) this.f23200a);
        sb2.append(", name='");
        sb2.append(this.f23201b);
        sb2.append("', mobile='");
        return d1.p(this.c, "'}", sb2);
    }

    public static byte[] toData(List<DeviceContacts> list) {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(list.size() * 40);
        Iterator<DeviceContacts> it = list.iterator();
        while (it.hasNext()) {
            byteBufferAllocate.put(it.next().toData());
        }
        return byteBufferAllocate.array();
    }
}

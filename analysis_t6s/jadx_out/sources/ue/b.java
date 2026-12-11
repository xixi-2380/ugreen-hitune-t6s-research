package ue;

import com.google.android.exoplayer2.AbstractC1141j;
import java.io.BufferedWriter;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import org.bouncycastle.util.encoders.EncoderException;

/* JADX INFO: loaded from: classes5.dex */
public final class b extends BufferedWriter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public char[] f37891a;

    public final void a(a aVar) throws IOException {
        int i3;
        String str = aVar.f37889a;
        write("-----BEGIN " + str + "-----");
        newLine();
        List list = aVar.f37890b;
        if (!list.isEmpty()) {
            Iterator it = list.iterator();
            if (it.hasNext()) {
                throw AbstractC1141j.j(it);
            }
            newLine();
        }
        byte[] bArr = aVar.c;
        char[] cArr = this.f37891a;
        p082g1.a aVar2 = se.a.f37707a;
        int length = bArr.length;
        p082g1.a aVar3 = se.a.f37707a;
        aVar3.getClass();
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(((length + 2) / 3) * 4);
        try {
            aVar3.d(bArr, 0, length, byteArrayOutputStream);
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            for (int length2 = 0; length2 < byteArray.length; length2 += cArr.length) {
                int i10 = 0;
                while (i10 != cArr.length && (i3 = length2 + i10) < byteArray.length) {
                    cArr[i10] = (char) byteArray[i3];
                    i10++;
                }
                write(cArr, 0, i10);
                newLine();
            }
            write("-----END " + str + "-----");
            newLine();
        } catch (Exception e10) {
            throw new EncoderException("exception encoding base64 string: " + e10.getMessage(), e10);
        }
    }
}

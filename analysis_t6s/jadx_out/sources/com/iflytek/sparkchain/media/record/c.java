package com.iflytek.sparkchain.media.record;

import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private RandomAccessFile f22604a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private short f22605b;
    private int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private short f22606d;

    public c(File file, int i3) throws IOException {
        a(file, (short) 1, i3, (short) 16);
    }

    public void a() throws IOException {
        RandomAccessFile randomAccessFile = this.f22604a;
        if (randomAccessFile != null) {
            randomAccessFile.close();
            this.f22604a = null;
        }
    }

    public int b() throws IOException {
        return (int) (this.f22604a.length() - 44);
    }

    public void c() throws IOException {
        this.f22604a.seek(0L);
        a("RIFF");
        a(b() + 36);
        a("WAVE");
        a("fmt ");
        a(16);
        a((short) 1);
        a(this.f22605b);
        a(this.c);
        a(((this.f22605b * this.c) * this.f22606d) / 8);
        a((short) ((this.f22605b * this.f22606d) / 8));
        a(this.f22606d);
        a("data");
        a(b());
    }

    public void a(int i3) throws IOException {
        this.f22604a.write(i3);
        this.f22604a.write(i3 >> 8);
        this.f22604a.write(i3 >> 16);
        this.f22604a.write(i3 >> 24);
    }

    public void a(String str) throws IOException {
        for (int i3 = 0; i3 < str.length(); i3++) {
            this.f22604a.write(str.charAt(i3));
        }
    }

    public void a(short s10) throws IOException {
        this.f22604a.write(s10);
        this.f22604a.write(s10 >> 8);
    }

    private boolean a(File file, short s10, int i3, short s11) throws IOException {
        if (file == null) {
            return false;
        }
        RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
        this.f22604a = randomAccessFile;
        this.f22605b = s10;
        this.c = i3;
        this.f22606d = s11;
        randomAccessFile.write(new byte[44]);
        return true;
    }
}

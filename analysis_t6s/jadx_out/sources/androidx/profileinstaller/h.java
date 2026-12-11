package androidx.profileinstaller;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f13254a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f13255b;
    public final long c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f13256d;

    public h(int i3, int i10, long j, long j2) {
        this.f13254a = i3;
        this.f13255b = i10;
        this.c = j;
        this.f13256d = j2;
    }

    public static h a(File file) throws IOException {
        DataInputStream dataInputStream = new DataInputStream(new FileInputStream(file));
        try {
            h hVar = new h(dataInputStream.readInt(), dataInputStream.readInt(), dataInputStream.readLong(), dataInputStream.readLong());
            dataInputStream.close();
            return hVar;
        } catch (Throwable th) {
            try {
                dataInputStream.close();
                throw th;
            } catch (Throwable th2) {
                th.addSuppressed(th2);
                throw th;
            }
        }
    }

    public final void b(File file) throws IOException {
        file.delete();
        DataOutputStream dataOutputStream = new DataOutputStream(new FileOutputStream(file));
        try {
            dataOutputStream.writeInt(this.f13254a);
            dataOutputStream.writeInt(this.f13255b);
            dataOutputStream.writeLong(this.c);
            dataOutputStream.writeLong(this.f13256d);
            dataOutputStream.close();
        } catch (Throwable th) {
            try {
                dataOutputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && (obj instanceof h)) {
            h hVar = (h) obj;
            if (this.f13255b == hVar.f13255b && this.c == hVar.c && this.f13254a == hVar.f13254a && this.f13256d == hVar.f13256d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.f13255b), Long.valueOf(this.c), Integer.valueOf(this.f13254a), Long.valueOf(this.f13256d));
    }
}

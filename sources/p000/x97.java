package p000;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class x97 {

    /* JADX INFO: renamed from: a */
    public final int f39984a;

    /* JADX INFO: renamed from: b */
    public final int f39985b;

    /* JADX INFO: renamed from: c */
    public final long f39986c;

    /* JADX INFO: renamed from: d */
    public final long f39987d;

    public x97(long j, int i, int i2, long j2) {
        this.f39984a = i;
        this.f39985b = i2;
        this.f39986c = j;
        this.f39987d = j2;
    }

    /* JADX INFO: renamed from: a */
    public static x97 m11987a(File file) throws IOException {
        DataInputStream dataInputStream = new DataInputStream(new FileInputStream(file));
        try {
            x97 x97Var = new x97(dataInputStream.readLong(), dataInputStream.readInt(), dataInputStream.readInt(), dataInputStream.readLong());
            dataInputStream.close();
            return x97Var;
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

    /* JADX INFO: renamed from: b */
    public final void m11988b(File file) throws IOException {
        file.delete();
        DataOutputStream dataOutputStream = new DataOutputStream(new FileOutputStream(file));
        try {
            dataOutputStream.writeInt(this.f39984a);
            dataOutputStream.writeInt(this.f39985b);
            dataOutputStream.writeLong(this.f39986c);
            dataOutputStream.writeLong(this.f39987d);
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
        if (obj != null && (obj instanceof x97)) {
            x97 x97Var = (x97) obj;
            if (this.f39985b == x97Var.f39985b && this.f39986c == x97Var.f39986c && this.f39984a == x97Var.f39984a && this.f39987d == x97Var.f39987d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.f39985b), Long.valueOf(this.f39986c), Integer.valueOf(this.f39984a), Long.valueOf(this.f39987d));
    }
}

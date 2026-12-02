package p000;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class fy0 extends InputStream {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f10208i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ Object f10209j;

    public /* synthetic */ fy0(Object obj, byte b) {
        this.f10208i = b;
        this.f10209j = obj;
    }

    @Override // java.io.InputStream
    public final int available() throws IOException {
        byte b = this.f10208i;
        Object obj = this.f10209j;
        switch (b) {
            case 1:
                return (int) Math.min(((s01) obj).f31374j, 2147483647L);
            case 2:
                return ((fy0) obj).available();
            case 3:
                ue7 ue7Var = (ue7) obj;
                if (!ue7Var.f35568k) {
                    return (int) Math.min(ue7Var.f35567j.f31374j, 2147483647L);
                }
                bf2.m1141l("closed");
                return 0;
            default:
                return super.available();
        }
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        byte b = this.f10208i;
        Object obj = this.f10209j;
        switch (b) {
            case 0:
                ld0.m6762o((n31) obj);
                break;
            case 1:
                break;
            case 2:
                super.close();
                ((fy0) obj).close();
                break;
            default:
                ((ue7) obj).close();
                break;
        }
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) throws Throwable {
        byte b = this.f10208i;
        Object obj = this.f10209j;
        bArr.getClass();
        switch (b) {
            case 0:
                n31 n31Var = (n31) obj;
                if (!n31Var.mo1160h()) {
                    if (n31Var.mo1158f().mo287r()) {
                        zl5.m13016P(tn2.f34412i, new C0045b4(n31Var, null, (byte) 10));
                    }
                    t01 t01VarMo1158f = n31Var.mo1158f();
                    t01VarMo1158f.getClass();
                    int iM9975g = n31Var.mo1158f().m9975g(bArr, i, Math.min((int) t01VarMo1158f.f33168k, i2) + i);
                    if (iM9975g >= 0) {
                        return iM9975g;
                    }
                    if (!n31Var.mo1160h()) {
                        return 0;
                    }
                }
                return -1;
            case 1:
                return ((s01) obj).read(bArr, i, i2);
            case 2:
                return ((fy0) obj).read(bArr, i, i2);
            default:
                ue7 ue7Var = (ue7) obj;
                s01 s01Var = ue7Var.f35567j;
                if (ue7Var.f35568k) {
                    bf2.m1141l("closed");
                    return 0;
                }
                ni0.m7575w(bArr.length, i, i2);
                if (s01Var.f31374j == 0 && ue7Var.f35566i.mo1811L(8192L, s01Var) == -1) {
                    return -1;
                }
                return s01Var.read(bArr, i, i2);
        }
    }

    public final String toString() {
        byte b = this.f10208i;
        Object obj = this.f10209j;
        switch (b) {
            case 1:
                return ((s01) obj) + ".inputStream()";
            case 2:
            default:
                return super.toString();
            case 3:
                return ((ue7) obj) + ".inputStream()";
        }
    }

    @Override // java.io.InputStream
    public final long transferTo(OutputStream outputStream) throws IOException {
        switch (this.f10208i) {
            case 3:
                outputStream.getClass();
                ue7 ue7Var = (ue7) this.f10209j;
                s01 s01Var = ue7Var.f35567j;
                if (ue7Var.f35568k) {
                    bf2.m1141l("closed");
                    return 0L;
                }
                long j = 0;
                while (true) {
                    if (s01Var.f31374j == 0 && ue7Var.f35566i.mo1811L(8192L, s01Var) == -1) {
                        return j;
                    }
                    long j2 = s01Var.f31374j;
                    j += j2;
                    ni0.m7575w(j2, 0L, j2);
                    x18 x18Var = s01Var.f31373i;
                    while (j2 > 0) {
                        x18Var.getClass();
                        int iMin = (int) Math.min(j2, x18Var.f39590c - x18Var.f39589b);
                        outputStream.write(x18Var.f39588a, x18Var.f39589b, iMin);
                        int i = x18Var.f39589b + iMin;
                        x18Var.f39589b = i;
                        long j3 = iMin;
                        s01Var.f31374j -= j3;
                        j2 -= j3;
                        if (i == x18Var.f39590c) {
                            x18 x18VarM11803a = x18Var.m11803a();
                            s01Var.f31373i = x18VarM11803a;
                            a28.m73a(x18Var);
                            x18Var = x18VarM11803a;
                        }
                    }
                }
                break;
            default:
                return super.transferTo(outputStream);
        }
    }

    /* JADX INFO: renamed from: f */
    private final void m3711f() {
    }

    @Override // java.io.InputStream
    public final int read() throws Throwable {
        byte b = this.f10208i;
        Object obj = this.f10209j;
        switch (b) {
            case 0:
                n31 n31Var = (n31) obj;
                if (n31Var.mo1160h()) {
                    return -1;
                }
                if (n31Var.mo1158f().mo287r()) {
                    zl5.m13016P(tn2.f34412i, new C0045b4(n31Var, null, (byte) 10));
                }
                if (n31Var.mo1160h()) {
                    return -1;
                }
                return n31Var.mo1158f().readByte() & 255;
            case 1:
                s01 s01Var = (s01) obj;
                if (s01Var.f31374j > 0) {
                    return s01Var.readByte() & 255;
                }
                return -1;
            case 2:
                return ((fy0) obj).read();
            default:
                ue7 ue7Var = (ue7) obj;
                s01 s01Var2 = ue7Var.f35567j;
                if (ue7Var.f35568k) {
                    bf2.m1141l("closed");
                    return 0;
                }
                if (s01Var2.f31374j == 0 && ue7Var.f35566i.mo1811L(8192L, s01Var2) == -1) {
                    return -1;
                }
                return s01Var2.readByte() & 255;
        }
    }
}

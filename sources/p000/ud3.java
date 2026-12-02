package p000;

import java.io.EOFException;
import java.io.IOException;
import java.util.zip.CRC32;
import java.util.zip.Inflater;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ud3 implements ze8 {

    /* JADX INFO: renamed from: i */
    public byte f35485i;

    /* JADX INFO: renamed from: j */
    public final ue7 f35486j;

    /* JADX INFO: renamed from: k */
    public final Inflater f35487k;

    /* JADX INFO: renamed from: l */
    public final dy3 f35488l;

    /* JADX INFO: renamed from: m */
    public final CRC32 f35489m;

    public ud3(j11 j11Var) {
        j11Var.getClass();
        ue7 ue7Var = new ue7(j11Var);
        this.f35486j = ue7Var;
        Inflater inflater = new Inflater(true);
        this.f35487k = inflater;
        this.f35488l = new dy3(ue7Var, inflater);
        this.f35489m = new CRC32();
    }

    /* JADX INFO: renamed from: f */
    public static void m10688f(int i, String str, int i2) throws IOException {
        if (i2 == i) {
            return;
        }
        throw new IOException(str + ": actual 0x" + nl8.m7659u0(8, ni0.m7561m0(i2)) + " != expected 0x" + nl8.m7659u0(8, ni0.m7561m0(i)));
    }

    @Override // p000.ze8
    /* JADX INFO: renamed from: L */
    public final long mo1811L(long j, s01 s01Var) throws IOException {
        byte b;
        ud3 ud3Var = this;
        ue7 ue7Var = ud3Var.f35486j;
        s01 s01Var2 = ue7Var.f35567j;
        s01Var.getClass();
        if (j < 0) {
            fr2.m3611j(ml1.m7221i(j, "byteCount < 0: "));
            return 0L;
        }
        if (j == 0) {
            return 0L;
        }
        byte b2 = ud3Var.f35485i;
        CRC32 crc32 = ud3Var.f35489m;
        if (b2 == 0) {
            ue7Var.m10700V(10L);
            byte bM9475i = s01Var2.m9475i(3L);
            boolean z = ((bM9475i >> 1) & 1) == 1;
            if (z) {
                ud3Var.m10689g(s01Var2, 0L, 10L);
            }
            m10688f(8075, "ID1ID2", ue7Var.m10706p());
            ue7Var.m10711y(8L);
            if (((bM9475i >> 2) & 1) == 1) {
                ue7Var.m10700V(2L);
                if (z) {
                    m10689g(s01Var2, 0L, 2L);
                }
                long jM9458B = s01Var2.m9458B() & 65535;
                ue7Var.m10700V(jM9458B);
                if (z) {
                    m10689g(s01Var2, 0L, jM9458B);
                }
                ue7Var.m10711y(jM9458B);
            }
            if (((bM9475i >> 3) & 1) == 1) {
                long jM10701f = ue7Var.m10701f((byte) 0, 0L, Long.MAX_VALUE);
                if (jM10701f == -1) {
                    throw new EOFException();
                }
                if (z) {
                    m10689g(s01Var2, 0L, jM10701f + 1);
                }
                ue7Var.m10711y(jM10701f + 1);
            }
            if (((bM9475i >> 4) & 1) == 1) {
                long jM10701f2 = ue7Var.m10701f((byte) 0, 0L, Long.MAX_VALUE);
                if (jM10701f2 == -1) {
                    throw new EOFException();
                }
                if (z) {
                    ud3Var = this;
                    ud3Var.m10689g(s01Var2, 0L, jM10701f2 + 1);
                } else {
                    ud3Var = this;
                }
                ue7Var.m10711y(jM10701f2 + 1);
            } else {
                ud3Var = this;
            }
            if (z) {
                m10688f(ue7Var.m10708t(), "FHCRC", (short) crc32.getValue());
                crc32.reset();
            }
            ud3Var.f35485i = (byte) 1;
            b2 = 1;
        }
        if (b2 == 1) {
            long j2 = s01Var.f31374j;
            long jMo1811L = ud3Var.f35488l.mo1811L(j, s01Var);
            if (jMo1811L != -1) {
                ud3Var.m10689g(s01Var, j2, jMo1811L);
                return jMo1811L;
            }
            b = 2;
            ud3Var.f35485i = (byte) 2;
            b2 = 2;
        } else {
            b = 2;
        }
        if (b2 == b) {
            m10688f(ue7Var.m10704j(), "CRC", (int) crc32.getValue());
            m10688f(ue7Var.m10704j(), "ISIZE", (int) ud3Var.f35487k.getBytesWritten());
            ud3Var.f35485i = (byte) 3;
            if (!ue7Var.m10707r()) {
                bf2.m1141l("gzip finished without exhausting source");
                return 0L;
            }
        }
        return -1L;
    }

    @Override // p000.ze8
    /* JADX INFO: renamed from: c */
    public final mz8 mo1812c() {
        return this.f35486j.f35566i.mo1812c();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f35488l.close();
    }

    /* JADX INFO: renamed from: g */
    public final void m10689g(s01 s01Var, long j, long j2) {
        x18 x18Var = s01Var.f31373i;
        x18Var.getClass();
        while (true) {
            long j3 = x18Var.f39590c - x18Var.f39589b;
            if (j < j3) {
                break;
            }
            j -= j3;
            x18Var = x18Var.f39593f;
            x18Var.getClass();
        }
        while (j2 > 0) {
            int i = (int) (((long) x18Var.f39589b) + j);
            int iMin = (int) Math.min(x18Var.f39590c - i, j2);
            this.f35489m.update(x18Var.f39588a, i, iMin);
            j2 -= (long) iMin;
            x18Var = x18Var.f39593f;
            x18Var.getClass();
            j = 0;
        }
    }
}

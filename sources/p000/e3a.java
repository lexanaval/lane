package p000;

import java.io.ByteArrayInputStream;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.util.ArrayDeque;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class e3a implements Closeable {

    /* JADX INFO: renamed from: i */
    public final ByteArrayInputStream f7083i;

    /* JADX INFO: renamed from: j */
    public d3a f7084j;

    /* JADX INFO: renamed from: k */
    public final byte[] f7085k = new byte[8];

    /* JADX INFO: renamed from: l */
    public final fz9 f7086l = new fz9((byte) 2);

    public e3a(ByteArrayInputStream byteArrayInputStream) {
        this.f7083i = byteArrayInputStream;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.f7083i.close();
        this.f7086l.m3873b();
    }

    /* JADX INFO: renamed from: f */
    public final long m2746f() {
        m2753u((byte) -128);
        m2752t();
        long jM2751p = m2751p();
        if (jM2751p < 0) {
            px7.m8575l("the maximum supported array length is 9223372036854775807");
            return 0L;
        }
        if (jM2751p > 0) {
            ((ArrayDeque) this.f7086l.f10284i).push(Long.valueOf(jM2751p));
        }
        return jM2751p;
    }

    /* JADX INFO: renamed from: g */
    public final long m2747g() {
        boolean z;
        m2749j();
        byte b = this.f7084j.f5473a;
        if (b == 0) {
            z = true;
        } else {
            if (b != 32) {
                fr2.m3619r(ov6.m8185m((b >> 5) & 7, "expected major type 0 or 1 but found "));
                return 0L;
            }
            z = false;
        }
        long jM2751p = m2751p();
        if (jM2751p >= 0) {
            return z ? jM2751p : ~jM2751p;
        }
        px7.m8575l("the maximum supported unsigned/negative integer is 9223372036854775807");
        return 0L;
    }

    /* JADX INFO: renamed from: i */
    public final long m2748i() {
        m2753u((byte) -96);
        m2752t();
        long jM2751p = m2751p();
        if (jM2751p < 0 || jM2751p > 4611686018427387903L) {
            px7.m8575l("the maximum supported map length is 4611686018427387903L");
            return 0L;
        }
        if (jM2751p > 0) {
            ((ArrayDeque) this.f7086l.f10284i).push(Long.valueOf(jM2751p << 1));
        }
        return jM2751p;
    }

    /* JADX WARN: Code duplicated, block: B:40:0x008b  */
    /* JADX WARN: Code duplicated, block: B:53:0x00cb  */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x008d, code lost:
    
        if (r2 != (-2)) goto L42;
     */
    /* JADX INFO: renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final p000.d3a m2749j() {
        /*
            Method dump skipped, instruction units count: 217
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.e3a.m2749j():d3a");
    }

    /* JADX INFO: renamed from: l */
    public final boolean m2750l() {
        m2753u((byte) -32);
        if (this.f7084j.f5474b > 24) {
            fr2.m3619r("expected simple value");
            return false;
        }
        int iM2751p = (int) m2751p();
        if (iM2751p == 20) {
            return false;
        }
        if (iM2751p == 21) {
            return true;
        }
        fr2.m3619r("expected FALSE or TRUE");
        return false;
    }

    /* JADX INFO: renamed from: p */
    public final long m2751p() throws IOException {
        d3a d3aVar = this.f7084j;
        byte b = d3aVar.f5474b;
        if (b < 24) {
            long j = b;
            this.f7084j = null;
            return j;
        }
        if (b == 24) {
            int i = this.f7083i.read();
            if (i == -1) {
                throw new EOFException();
            }
            this.f7084j = null;
            return ((long) i) & 255;
        }
        byte[] bArr = this.f7085k;
        if (b == 25) {
            m2754w(2, bArr);
            return ((((long) bArr[0]) & 255) << 8) | (((long) bArr[1]) & 255);
        }
        if (b == 26) {
            m2754w(4, bArr);
            return ((((long) bArr[0]) & 255) << 24) | ((((long) bArr[1]) & 255) << 16) | ((((long) bArr[2]) & 255) << 8) | (((long) bArr[3]) & 255);
        }
        if (b != 27) {
            bf2.m1141l(tc5.m10167j(b, (d3aVar.f5473a >> 5) & 7, "invalid additional information ", " for major type "));
            return 0L;
        }
        m2754w(8, bArr);
        return ((bArr[0] & 255) << 56) | ((bArr[1] & 255) << 48) | ((bArr[2] & 255) << 40) | ((bArr[3] & 255) << 32) | ((((long) bArr[4]) & 255) << 24) | ((((long) bArr[5]) & 255) << 16) | ((((long) bArr[6]) & 255) << 8) | (((long) bArr[7]) & 255);
    }

    /* JADX INFO: renamed from: t */
    public final void m2752t() {
        m2749j();
        byte b = this.f7084j.f5474b;
        if (b != 31) {
            return;
        }
        fr2.m3619r(ov6.m8185m(b, "expected definite length but found "));
    }

    /* JADX INFO: renamed from: u */
    public final void m2753u(byte b) {
        m2749j();
        byte b2 = this.f7084j.f5473a;
        if (b2 == b) {
            return;
        }
        fr2.m3619r(tc5.m10167j((b >> 5) & 7, (b2 >> 5) & 7, "expected major type ", " but found "));
    }

    /* JADX INFO: renamed from: w */
    public final void m2754w(int i, byte[] bArr) throws IOException {
        int i2 = 0;
        while (i2 != i) {
            int i3 = this.f7083i.read(bArr, i2, i - i2);
            if (i3 == -1) {
                throw new EOFException();
            }
            i2 += i3;
        }
        this.f7084j = null;
    }

    /* JADX INFO: renamed from: y */
    public final byte[] m2755y() {
        m2752t();
        long jM2751p = m2751p();
        if (jM2751p < 0 || jM2751p > 2147483647L) {
            px7.m8575l("the maximum supported byte/text string length is 2147483647 bytes");
            return null;
        }
        if (this.f7083i.available() < jM2751p) {
            throw new EOFException();
        }
        int i = (int) jM2751p;
        byte[] bArr = new byte[i];
        m2754w(i, bArr);
        return bArr;
    }
}

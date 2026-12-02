package p000;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class jz3 implements ze8 {

    /* JADX INFO: renamed from: i */
    public final InputStream f17041i;

    /* JADX INFO: renamed from: j */
    public final mz8 f17042j;

    public jz3(InputStream inputStream, mz8 mz8Var) {
        inputStream.getClass();
        this.f17041i = inputStream;
        this.f17042j = mz8Var;
    }

    @Override // p000.ze8
    /* JADX INFO: renamed from: L */
    public final long mo1811L(long j, s01 s01Var) throws IOException {
        s01Var.getClass();
        if (j == 0) {
            return 0L;
        }
        if (j < 0) {
            fr2.m3611j(ml1.m7221i(j, "byteCount < 0: "));
            return 0L;
        }
        try {
            this.f17042j.mo2741f();
            x18 x18VarM9463P = s01Var.m9463P(1);
            int i = this.f17041i.read(x18VarM9463P.f39588a, x18VarM9463P.f39590c, (int) Math.min(j, 8192 - x18VarM9463P.f39590c));
            if (i != -1) {
                x18VarM9463P.f39590c += i;
                long j2 = i;
                s01Var.f31374j += j2;
                return j2;
            }
            if (x18VarM9463P.f39589b != x18VarM9463P.f39590c) {
                return -1L;
            }
            s01Var.f31373i = x18VarM9463P.m11803a();
            a28.m73a(x18VarM9463P);
            return -1L;
        } catch (AssertionError e) {
            if (or9.m8129a(e)) {
                throw new IOException(e);
            }
            throw e;
        }
    }

    @Override // p000.ze8
    /* JADX INFO: renamed from: c */
    public final mz8 mo1812c() {
        return this.f17042j;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.f17041i.close();
    }

    public final String toString() {
        return "source(" + this.f17041i + ')';
    }
}

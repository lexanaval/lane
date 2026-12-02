package p000;

import java.io.EOFException;
import java.io.IOException;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class dy3 implements ze8 {

    /* JADX INFO: renamed from: i */
    public final ue7 f6893i;

    /* JADX INFO: renamed from: j */
    public final Inflater f6894j;

    /* JADX INFO: renamed from: k */
    public int f6895k;

    /* JADX INFO: renamed from: l */
    public boolean f6896l;

    public dy3(ue7 ue7Var, Inflater inflater) {
        this.f6893i = ue7Var;
        this.f6894j = inflater;
    }

    @Override // p000.ze8
    /* JADX INFO: renamed from: L */
    public final long mo1811L(long j, s01 s01Var) throws IOException {
        long j2;
        s01Var.getClass();
        while (j >= 0) {
            if (this.f6896l) {
                fr2.m3619r("closed");
                return 0L;
            }
            ue7 ue7Var = this.f6893i;
            Inflater inflater = this.f6894j;
            if (j != 0) {
                try {
                    x18 x18VarM9463P = s01Var.m9463P(1);
                    int iMin = (int) Math.min(j, 8192 - x18VarM9463P.f39590c);
                    if (inflater.needsInput() && !ue7Var.m10707r()) {
                        x18 x18Var = ue7Var.f35567j.f31373i;
                        x18Var.getClass();
                        int i = x18Var.f39590c;
                        int i2 = x18Var.f39589b;
                        int i3 = i - i2;
                        this.f6895k = i3;
                        inflater.setInput(x18Var.f39588a, i2, i3);
                    }
                    int iInflate = inflater.inflate(x18VarM9463P.f39588a, x18VarM9463P.f39590c, iMin);
                    int i4 = this.f6895k;
                    if (i4 != 0) {
                        int remaining = i4 - inflater.getRemaining();
                        this.f6895k -= remaining;
                        ue7Var.m10711y(remaining);
                    }
                    if (iInflate > 0) {
                        x18VarM9463P.f39590c += iInflate;
                        j2 = iInflate;
                        s01Var.f31374j += j2;
                    } else {
                        if (x18VarM9463P.f39589b == x18VarM9463P.f39590c) {
                            s01Var.f31373i = x18VarM9463P.m11803a();
                            a28.m73a(x18VarM9463P);
                        }
                        j2 = 0;
                    }
                } catch (DataFormatException e) {
                    throw new IOException(e);
                }
            } else {
                j2 = 0;
            }
            if (j2 > 0) {
                return j2;
            }
            if (inflater.finished() || inflater.needsDictionary()) {
                return -1L;
            }
            if (ue7Var.m10707r()) {
                throw new EOFException("source exhausted prematurely");
            }
        }
        fr2.m3611j(ml1.m7221i(j, "byteCount < 0: "));
        return 0L;
    }

    @Override // p000.ze8
    /* JADX INFO: renamed from: c */
    public final mz8 mo1812c() {
        return this.f6893i.f35566i.mo1812c();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.f6896l) {
            return;
        }
        this.f6894j.end();
        this.f6896l = true;
        this.f6893i.close();
    }
}

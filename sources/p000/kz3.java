package p000;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class kz3 implements ke7 {

    /* JADX INFO: renamed from: i */
    public final InputStream f18859i;

    public kz3(InputStream inputStream) {
        inputStream.getClass();
        this.f18859i = inputStream;
    }

    @Override // java.lang.AutoCloseable
    public final void close() throws IOException {
        this.f18859i.close();
    }

    @Override // p000.ke7
    /* JADX INFO: renamed from: s */
    public final long mo4814s(t01 t01Var, long j) throws IOException {
        if (j == 0) {
            return 0L;
        }
        if (j < 0) {
            fr2.m3611j(ml1.m7222j(j, "byteCount (", ") < 0"));
            return 0L;
        }
        try {
            w18 w18VarM9982w = t01Var.m9982w(1);
            byte[] bArr = w18VarM9982w.f37964a;
            int i = w18VarM9982w.f37966c;
            long j2 = this.f18859i.read(bArr, i, (int) Math.min(j, bArr.length - i));
            int i2 = j2 == -1 ? 0 : (int) j2;
            if (i2 == 1) {
                w18VarM9982w.f37966c += i2;
                t01Var.f33168k += (long) i2;
                return j2;
            }
            if (i2 < 0 || i2 > w18VarM9982w.m11234a()) {
                throw new IllegalStateException(("Invalid number of bytes written: " + i2 + ". Should be in 0.." + w18VarM9982w.m11234a()).toString());
            }
            if (i2 != 0) {
                w18VarM9982w.f37966c += i2;
                t01Var.f33168k += (long) i2;
                return j2;
            }
            if (w18VarM9982w.m11235b() == 0) {
                t01Var.m9978l();
            }
            return j2;
        } catch (AssertionError e) {
            if (e.getCause() != null) {
                String message = e.getMessage();
                if (message != null ? nl8.m7641c0(message, "getsockname failed", false) : false) {
                    throw new IOException(e);
                }
            }
            throw e;
        }
    }

    public final String toString() {
        return "RawSource(" + this.f18859i + ')';
    }
}

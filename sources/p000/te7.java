package p000;

import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class te7 implements i11 {

    /* JADX INFO: renamed from: i */
    public final fb8 f33865i;

    /* JADX INFO: renamed from: j */
    public final s01 f33866j;

    /* JADX INFO: renamed from: k */
    public boolean f33867k;

    public te7(fb8 fb8Var) {
        fb8Var.getClass();
        this.f33865i = fb8Var;
        this.f33866j = new s01();
    }

    @Override // p000.i11
    /* JADX INFO: renamed from: D */
    public final i11 mo4819D(String str) {
        str.getClass();
        if (this.f33867k) {
            fr2.m3619r("closed");
            return null;
        }
        this.f33866j.m9471e0(str);
        m10267f();
        return this;
    }

    @Override // p000.fb8
    /* JADX INFO: renamed from: R */
    public final void mo2418R(long j, s01 s01Var) {
        s01Var.getClass();
        if (this.f33867k) {
            fr2.m3619r("closed");
        } else {
            this.f33866j.mo2418R(j, s01Var);
            m10267f();
        }
    }

    @Override // p000.fb8
    /* JADX INFO: renamed from: c */
    public final mz8 mo2419c() {
        return this.f33865i.mo2419c();
    }

    @Override // p000.fb8, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws Throwable {
        fb8 fb8Var = this.f33865i;
        if (this.f33867k) {
            return;
        }
        s01 s01Var = this.f33866j;
        long j = s01Var.f31374j;
        if (j > 0) {
            fb8Var.mo2418R(j, s01Var);
        }
        th = null;
        try {
            fb8Var.close();
        } catch (Throwable th) {
            if (th == null) {
                th = th;
            }
        }
        this.f33867k = true;
        if (th != null) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: f */
    public final i11 m10267f() {
        if (this.f33867k) {
            fr2.m3619r("closed");
            return null;
        }
        s01 s01Var = this.f33866j;
        long j = s01Var.f31374j;
        if (j == 0) {
            j = 0;
        } else {
            x18 x18Var = s01Var.f31373i;
            x18Var.getClass();
            x18 x18Var2 = x18Var.f39594g;
            x18Var2.getClass();
            int i = x18Var2.f39590c;
            if (i < 8192 && x18Var2.f39592e) {
                j -= (long) (i - x18Var2.f39589b);
            }
        }
        if (j > 0) {
            this.f33865i.mo2418R(j, s01Var);
        }
        return this;
    }

    @Override // p000.fb8, java.io.Flushable
    public final void flush() {
        if (this.f33867k) {
            fr2.m3619r("closed");
            return;
        }
        s01 s01Var = this.f33866j;
        long j = s01Var.f31374j;
        fb8 fb8Var = this.f33865i;
        if (j > 0) {
            fb8Var.mo2418R(j, s01Var);
        }
        fb8Var.flush();
    }

    /* JADX INFO: renamed from: g */
    public final i11 m10268g(k41 k41Var) {
        k41Var.getClass();
        if (this.f33867k) {
            fr2.m3619r("closed");
            return null;
        }
        this.f33866j.m9464S(k41Var);
        m10267f();
        return this;
    }

    /* JADX INFO: renamed from: i */
    public final i11 m10269i(byte[] bArr) {
        if (this.f33867k) {
            fr2.m3619r("closed");
            return null;
        }
        this.f33866j.write(bArr, 0, bArr.length);
        m10267f();
        return this;
    }

    @Override // java.nio.channels.Channel
    public final boolean isOpen() {
        return !this.f33867k;
    }

    /* JADX INFO: renamed from: j */
    public final long m10270j(ze8 ze8Var) {
        ze8Var.getClass();
        long j = 0;
        while (true) {
            long jMo1811L = ze8Var.mo1811L(8192L, this.f33866j);
            if (jMo1811L == -1) {
                return j;
            }
            j += jMo1811L;
            m10267f();
        }
    }

    /* JADX INFO: renamed from: l */
    public final i11 m10271l(long j) {
        if (this.f33867k) {
            fr2.m3619r("closed");
            return null;
        }
        this.f33866j.m9467a0(j);
        m10267f();
        return this;
    }

    /* JADX INFO: renamed from: p */
    public final i11 m10272p(int i) {
        if (this.f33867k) {
            fr2.m3619r("closed");
            return null;
        }
        this.f33866j.m9469c0(i);
        m10267f();
        return this;
    }

    public final String toString() {
        return "buffer(" + this.f33865i + ')';
    }

    @Override // java.nio.channels.WritableByteChannel
    public final int write(ByteBuffer byteBuffer) {
        byteBuffer.getClass();
        if (this.f33867k) {
            fr2.m3619r("closed");
            return 0;
        }
        int iWrite = this.f33866j.write(byteBuffer);
        m10267f();
        return iWrite;
    }

    @Override // p000.i11
    public final i11 writeByte(int i) {
        if (this.f33867k) {
            fr2.m3619r("closed");
            return null;
        }
        this.f33866j.m9466Z(i);
        m10267f();
        return this;
    }
}

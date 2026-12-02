package p000;

import java.io.IOException;
import java.net.ProtocolException;
import java.util.TimeZone;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class fl3 extends cl3 {

    /* JADX INFO: renamed from: m */
    public long f9558m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ hl3 f9559n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fl3(hl3 hl3Var, mp3 mp3Var, long j) {
        super(hl3Var, mp3Var);
        mp3Var.getClass();
        this.f9559n = hl3Var;
        this.f9558m = j;
        if (j == 0) {
            m1813f(af3.f691j);
        }
    }

    @Override // p000.cl3, p000.ze8
    /* JADX INFO: renamed from: L */
    public final long mo1811L(long j, s01 s01Var) throws IOException {
        s01Var.getClass();
        if (j < 0) {
            fr2.m3611j(ml1.m7221i(j, "byteCount < 0: "));
            return 0L;
        }
        if (this.f4608k) {
            fr2.m3619r("closed");
            return 0L;
        }
        long j2 = this.f9558m;
        if (j2 == 0) {
            return -1L;
        }
        long jMo1811L = super.mo1811L(Math.min(j2, j), s01Var);
        if (jMo1811L == -1) {
            this.f9559n.f12967b.mo1785e();
            ProtocolException protocolException = new ProtocolException("unexpected end of stream");
            m1813f(hl3.f12965f);
            throw protocolException;
        }
        long j3 = this.f9558m - jMo1811L;
        this.f9558m = j3;
        if (j3 == 0) {
            m1813f(af3.f691j);
        }
        return jMo1811L;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        boolean zM11720f;
        if (this.f4608k) {
            return;
        }
        if (this.f9558m != 0) {
            TimeZone timeZone = wx9.f39436a;
            TimeUnit.MILLISECONDS.getClass();
            try {
                zM11720f = wx9.m11720f(this, 100);
            } catch (IOException unused) {
                zM11720f = false;
            }
            if (!zM11720f) {
                this.f9559n.f12967b.mo1785e();
                m1813f(hl3.f12965f);
            }
        }
        this.f4608k = true;
    }
}

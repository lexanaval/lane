package p000;

import java.io.IOException;
import java.util.TimeZone;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class el3 extends cl3 {

    /* JADX INFO: renamed from: m */
    public long f7937m;

    /* JADX INFO: renamed from: n */
    public boolean f7938n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ hl3 f7939o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public el3(hl3 hl3Var, mp3 mp3Var) {
        super(hl3Var, mp3Var);
        mp3Var.getClass();
        this.f7939o = hl3Var;
        this.f7937m = -1L;
        this.f7938n = true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:44:0x00c5, code lost:
    
        if (r18.f7938n == false) goto L45;
     */
    @Override // p000.cl3, p000.ze8
    /* JADX INFO: renamed from: L */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final long mo1811L(long r19, p000.s01 r21) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 304
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.el3.mo1811L(long, s01):long");
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        boolean zM11720f;
        if (this.f4608k) {
            return;
        }
        if (this.f7938n) {
            TimeZone timeZone = wx9.f39436a;
            TimeUnit.MILLISECONDS.getClass();
            try {
                zM11720f = wx9.m11720f(this, 100);
            } catch (IOException unused) {
                zM11720f = false;
            }
            if (!zM11720f) {
                this.f7939o.f12967b.mo1785e();
                m1813f(hl3.f12965f);
            }
        }
        this.f4608k = true;
    }
}

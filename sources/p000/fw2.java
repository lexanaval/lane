package p000;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class fw2 extends d23 {

    /* JADX INFO: renamed from: j */
    public final long f10143j;

    /* JADX INFO: renamed from: k */
    public final boolean f10144k;

    /* JADX INFO: renamed from: l */
    public long f10145l;

    public fw2(ze8 ze8Var, long j, boolean z) {
        super(ze8Var);
        this.f10143j = j;
        this.f10144k = z;
    }

    @Override // p000.d23, p000.ze8
    /* JADX INFO: renamed from: L */
    public final long mo1811L(long j, s01 s01Var) throws IOException {
        s01Var.getClass();
        long j2 = this.f10145l;
        long j3 = this.f10143j;
        if (j2 > j3) {
            j = 0;
        } else if (this.f10144k) {
            long j4 = j3 - j2;
            if (j4 == 0) {
                return -1L;
            }
            j = Math.min(j, j4);
        }
        long jMo1811L = this.f5383i.mo1811L(j, s01Var);
        if (jMo1811L != -1) {
            this.f10145l += jMo1811L;
        }
        long j5 = this.f10145l;
        if ((j5 >= j3 || jMo1811L != -1) && j5 <= j3) {
            return jMo1811L;
        }
        if (jMo1811L > 0 && j5 > j3) {
            long j6 = s01Var.f31374j - (j5 - j3);
            s01 s01Var2 = new s01();
            s01Var2.m9465Y(s01Var);
            s01Var.mo2418R(j6, s01Var2);
            s01Var2.m9472f();
        }
        StringBuilder sbM10176s = tc5.m10176s(j3, "expected ", " bytes but got ");
        sbM10176s.append(this.f10145l);
        throw new IOException(sbM10176s.toString());
    }
}

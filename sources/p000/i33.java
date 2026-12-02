package p000;

import java.io.EOFException;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class i33 extends d23 {

    /* JADX INFO: renamed from: k */
    public static final k41 f13685k;

    /* JADX INFO: renamed from: j */
    public final s01 f13686j;

    static {
        k41 k41Var = k41.f17258l;
        f13685k = C0769up.m10778r("0021F904");
    }

    public i33(j11 j11Var) {
        super(j11Var);
        this.f13686j = new s01();
    }

    @Override // p000.d23, p000.ze8
    /* JADX INFO: renamed from: L */
    public final long mo1811L(long j, s01 s01Var) throws EOFException {
        m4863f(j);
        s01 s01Var2 = this.f13686j;
        if (s01Var2.f31374j == 0) {
            return j == 0 ? 0L : -1L;
        }
        long j2 = 0;
        loop0: while (true) {
            long jM9476j = -1;
            while (true) {
                k41 k41Var = f13685k;
                jM9476j = s01Var2.m9476j(k41Var.f17259i[0], jM9476j + 1, Long.MAX_VALUE);
                if (jM9476j == -1) {
                    break loop0;
                }
                if (!m4863f(k41Var.f17259i.length) || !s01Var2.m9478p(jM9476j, k41Var, k41Var.mo1486d())) {
                }
            }
            long jMo1811L = s01Var2.mo1811L(jM9476j + 4, s01Var);
            if (jMo1811L < 0) {
                jMo1811L = 0;
            }
            j2 += jMo1811L;
            if (m4863f(5L) && s01Var2.m9475i(4L) == 0 && (((s01Var2.m9475i(2L) & 255) << 8) | (s01Var2.m9475i(1L) & 255)) < 2) {
                s01Var.m9466Z(s01Var2.m9475i(0L));
                s01Var.m9466Z(10);
                s01Var.m9466Z(0);
                s01Var2.m9461K(3L);
            }
        }
        if (j2 < j) {
            long jMo1811L2 = s01Var2.mo1811L(j - j2, s01Var);
            if (jMo1811L2 < 0) {
                jMo1811L2 = 0;
            }
            j2 += jMo1811L2;
        }
        if (j2 == 0) {
            return -1L;
        }
        return j2;
    }

    /* JADX INFO: renamed from: f */
    public final boolean m4863f(long j) {
        s01 s01Var = this.f13686j;
        long j2 = s01Var.f31374j;
        if (j2 >= j) {
            return true;
        }
        long j3 = j - j2;
        return this.f5383i.mo1811L(j3, s01Var) == j3;
    }
}

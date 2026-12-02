package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class jn1 {

    /* JADX INFO: renamed from: a */
    public final de8 f16469a = new de8();

    /* JADX INFO: renamed from: b */
    public static void m5768b(jn1 jn1Var, m83 m83Var, bh1 bh1Var, w73 w73Var, int i) {
        if ((i & 8) != 0) {
            bh1Var = null;
        }
        jn1Var.f16469a.add(new bh1(-1789283891, true, new kh4(m83Var, jn1Var, bh1Var, w73Var)));
    }

    /* JADX INFO: renamed from: a */
    public final void m5769a(in1 in1Var, k93 k93Var, int i) {
        k93Var.m6067d0(-798501095);
        int i2 = (k93Var.m6070f(in1Var) ? 4 : 2) | i | (k93Var.m6070f(this) ? 32 : 16);
        if (k93Var.m6053T(i2 & 1, (i2 & 19) != 18)) {
            de8 de8Var = this.f16469a;
            int size = de8Var.size();
            for (int i3 = 0; i3 < size; i3++) {
                ((n83) de8Var.get(i3)).mo25g(in1Var, k93Var, Integer.valueOf(i2 & 14));
            }
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new C0090cd(this, in1Var, i, (byte) 12);
        }
    }
}

package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class rn9 {

    /* JADX INFO: renamed from: a */
    public static final ce5 f30842a;

    /* JADX INFO: renamed from: b */
    public static final pn9[] f30843b;

    static {
        ce5 ce5Var = new ce5(8);
        pn9.f27563a.getClass();
        qn9 qn9Var = on9.f25967g;
        ce5Var.m1685i(1, qn9Var);
        qn9 qn9Var2 = on9.f25966f;
        ce5Var.m1685i(2, qn9Var2);
        qn9 qn9Var3 = on9.f25962b;
        ce5Var.m1685i(4, qn9Var3);
        qn9 qn9Var4 = on9.f25964d;
        ce5Var.m1685i(8, qn9Var4);
        qn9 qn9Var5 = on9.f25968h;
        ce5Var.m1685i(16, qn9Var5);
        qn9 qn9Var6 = on9.f25965e;
        ce5Var.m1685i(32, qn9Var6);
        qn9 qn9Var7 = on9.f25969i;
        ce5Var.m1685i(64, qn9Var7);
        qn9 qn9Var8 = on9.f25963c;
        ce5Var.m1685i(128, qn9Var8);
        f30842a = ce5Var;
        f30843b = new pn9[]{qn9Var, qn9Var2, qn9Var3, qn9Var7, qn9Var5, qn9Var6, qn9Var4, on9.f25970j, qn9Var8};
    }

    /* JADX INFO: renamed from: a */
    public static final void m9370a(vu4 vu4Var, zy3 zy3Var, long j, int i, int i2) {
        if (y95.m12546x(j, -1L)) {
            return;
        }
        vu4Var.m11107a(zy3Var.f44082b, (int) ((j >>> 48) & 65535));
        vu4Var.m11107a(zy3Var.f44083c, (int) ((j >>> 32) & 65535));
        vu4Var.m11107a(zy3Var.f44084d, i - ((int) ((j >>> 16) & 65535)));
        vu4Var.m11107a(zy3Var.f44085e, i2 - ((int) (j & 65535)));
    }
}

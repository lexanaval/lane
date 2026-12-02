package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class py7 {

    /* JADX INFO: renamed from: a */
    public static final ny7 f28134a = new ny7();

    /* JADX INFO: renamed from: b */
    public static final c92 f28135b = new c92(2);

    /* JADX INFO: renamed from: c */
    public static final ex5 f28136c = new ex5((byte) 1);

    /* JADX INFO: renamed from: a */
    public static ob5 m8580a(ob5 ob5Var, uy7 uy7Var, bv5 bv5Var, boolean z, boolean z2, ee5 ee5Var) {
        return ob5Var.mo6714D(new my7(uy7Var, bv5Var, z, z2, ee5Var));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: b */
    public static final Object m8581b(zy7 zy7Var, long j, pn1 pn1Var) {
        oy7 oy7Var;
        zj7 zj7Var;
        zy7 zy7Var2;
        if (pn1Var instanceof oy7) {
            oy7Var = (oy7) pn1Var;
            int i = oy7Var.f26493o;
            if ((i & Integer.MIN_VALUE) != 0) {
                oy7Var.f26493o = i - Integer.MIN_VALUE;
            } else {
                oy7Var = new oy7(pn1Var);
            }
        } else {
            oy7Var = new oy7(pn1Var);
        }
        Object obj = oy7Var.f26492n;
        int i2 = oy7Var.f26493o;
        if (i2 == 0) {
            yy4.m12769w(obj);
            zj7Var = new zj7();
            C0572pe c0572pe = new C0572pe(zy7Var, j, zj7Var, (nn1) null);
            oy7Var.f26490l = zy7Var;
            oy7Var.f26491m = zj7Var;
            oy7Var.f26493o = 1;
            Object objM13172g = zy7Var.m13172g(nf5.f23753i, c0572pe, oy7Var);
            ap1 ap1Var = ap1.f1423i;
            if (objM13172g == ap1Var) {
                return ap1Var;
            }
            zy7Var2 = zy7Var;
        } else {
            if (i2 != 1) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            zj7 zj7Var2 = oy7Var.f26491m;
            zy7 zy7Var3 = oy7Var.f26490l;
            yy4.m12769w(obj);
            zj7Var = zj7Var2;
            zy7Var2 = zy7Var3;
        }
        return new nq5(zy7Var2.m13174i(zj7Var.f43474i));
    }
}

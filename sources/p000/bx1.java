package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class bx1 {

    /* JADX INFO: renamed from: c */
    public static final fv6 f3382c = new fv6("library_sort_order");

    /* JADX INFO: renamed from: a */
    public final gv1 f3383a;

    /* JADX INFO: renamed from: b */
    public final iw1 f3384b;

    public bx1(gv1 gv1Var) {
        this.f3383a = gv1Var;
        byte b = 3;
        this.f3384b = new iw1(new ov1(gv1Var.getData(), new yw1((int) b, (nn1) null, (byte) 0), b), (byte) 1);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: a */
    public final Object m1361a(sm4 sm4Var, pn1 pn1Var) {
        xw1 xw1Var;
        if (pn1Var instanceof xw1) {
            xw1Var = (xw1) pn1Var;
            int i = xw1Var.f40980n;
            if ((i & Integer.MIN_VALUE) != 0) {
                xw1Var.f40980n = i - Integer.MIN_VALUE;
            } else {
                xw1Var = new xw1(this, pn1Var);
            }
        } else {
            xw1Var = new xw1(this, pn1Var);
        }
        Object obj = xw1Var.f40978l;
        int i2 = xw1Var.f40980n;
        nn1 nn1Var = null;
        if (i2 == 0) {
            yy4.m12769w(obj);
            C0905yd c0905yd = new C0905yd(sm4Var, nn1Var, (byte) 13);
            xw1Var.f40980n = 1;
            Object objM3733T = fy4.m3733T(this.f3383a, c0905yd, xw1Var);
            ap1 ap1Var = ap1.f1423i;
            if (objM3733T == ap1Var) {
                return ap1Var;
            }
        } else {
            if (i2 != 1) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            yy4.m12769w(obj);
        }
        return dc9.f5870a;
    }
}

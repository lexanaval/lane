package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class l80 {

    /* JADX INFO: renamed from: a */
    public static final l80 f19285a = new l80();

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: a */
    public final Object m6585a(ff7 ff7Var, br3 br3Var, pn1 pn1Var) {
        k80 k80Var;
        if (pn1Var instanceof k80) {
            k80Var = (k80) pn1Var;
            int i = k80Var.f17406o;
            if ((i & Integer.MIN_VALUE) != 0) {
                k80Var.f17406o = i - Integer.MIN_VALUE;
            } else {
                k80Var = new k80(this, pn1Var);
            }
        } else {
            k80Var = new k80(this, pn1Var);
        }
        Object objM3494b = k80Var.f17404m;
        int i2 = k80Var.f17406o;
        if (i2 == 0) {
            yy4.m12769w(objM3494b);
            k80Var.f17403l = br3Var;
            k80Var.f17406o = 1;
            objM3494b = ff7Var.m3494b(br3Var, k80Var);
            Object obj = ap1.f1423i;
            if (objM3494b == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            br3Var = k80Var.f17403l;
            yy4.m12769w(objM3494b);
        }
        ir3 ir3Var = (ir3) objM3494b;
        if (ir3Var instanceof wn8) {
            wn8 wn8Var = (wn8) ir3Var;
            return new g80(jo7.m5807n(wn8Var.f39005a, br3Var.f3157a, 1), wn8Var);
        }
        if (!(ir3Var instanceof cr2)) {
            fr2.m3615n();
            return null;
        }
        cr2 cr2Var = (cr2) ir3Var;
        oq3 oq3Var = cr2Var.f4990a;
        return new e80(oq3Var != null ? jo7.m5807n(oq3Var, br3Var.f3157a, 1) : null, cr2Var);
    }
}

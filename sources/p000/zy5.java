package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class zy5 {

    /* JADX INFO: renamed from: a */
    public final ff3 f44098a;

    public zy5(ff3 ff3Var) {
        this.f44098a = ff3Var;
        final byte b = 0;
        w73 w73Var = new w73(this) { // from class: wy5

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ zy5 f39450j;

            {
                this.f39450j = this;
            }

            @Override // p000.w73
            /* JADX INFO: renamed from: b */
            public final Object mo240b() {
                byte b2 = b;
                zy5 zy5Var = this.f39450j;
                switch (b2) {
                    case 0:
                        String strMo5733e = zy5Var.f44098a.mo5733e("Content-Disposition");
                        if (strMo5733e == null) {
                            return null;
                        }
                        int i = em1.f7973l;
                        we3 we3Var = (we3) xb1.m12067r0(C0823w5.m11342E(strMo5733e));
                        return new em1(we3Var.f38610a, we3Var.f38611b);
                    default:
                        String strMo5733e2 = zy5Var.f44098a.mo5733e("Content-Type");
                        if (strMo5733e2 == null) {
                            return null;
                        }
                        an1 an1Var = an1.f1089n;
                        return jo7.m5786I(strMo5733e2);
                }
            }
        };
        hj4 hj4Var = hj4.f12911k;
        o99.m7840K(hj4Var, w73Var);
        final byte b2 = 1;
        o99.m7840K(hj4Var, new w73(this) { // from class: wy5

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ zy5 f39450j;

            {
                this.f39450j = this;
            }

            @Override // p000.w73
            /* JADX INFO: renamed from: b */
            public final Object mo240b() {
                byte b3 = b2;
                zy5 zy5Var = this.f39450j;
                switch (b3) {
                    case 0:
                        String strMo5733e = zy5Var.f44098a.mo5733e("Content-Disposition");
                        if (strMo5733e == null) {
                            return null;
                        }
                        int i = em1.f7973l;
                        we3 we3Var = (we3) xb1.m12067r0(C0823w5.m11342E(strMo5733e));
                        return new em1(we3Var.f38610a, we3Var.f38611b);
                    default:
                        String strMo5733e2 = zy5Var.f44098a.mo5733e("Content-Type");
                        if (strMo5733e2 == null) {
                            return null;
                        }
                        an1 an1Var = an1.f1089n;
                        return jo7.m5786I(strMo5733e2);
                }
            }
        });
    }
}

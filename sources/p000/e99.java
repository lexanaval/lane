package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class e99 implements a74 {

    /* JADX INFO: renamed from: a */
    public final a74 f7364a;

    /* JADX INFO: renamed from: b */
    public final a74 f7365b;

    /* JADX INFO: renamed from: c */
    public final a74 f7366c;

    /* JADX INFO: renamed from: d */
    public final i48 f7367d;

    public e99(a74 a74Var, a74 a74Var2, a74 a74Var3) {
        i48 i48Var;
        this.f7364a = a74Var;
        this.f7365b = a74Var2;
        this.f7366c = a74Var3;
        g48[] g48VarArr = new g48[0];
        es8 es8Var = new es8(this, (byte) 9);
        if (nl8.m7654p0("kotlin.Triple")) {
            fr2.m3618q("Blank serial names are prohibited");
            i48Var = null;
        } else {
            q91 q91Var = new q91("kotlin.Triple");
            es8Var.mo37c(q91Var);
            i48Var = new i48("kotlin.Triple", wl8.f38939d, q91Var.f28533c.size(), r00.m9104o0(g48VarArr), q91Var);
        }
        this.f7367d = i48Var;
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: c */
    public final Object mo22c(rz1 rz1Var) {
        i48 i48Var = this.f7367d;
        yi1 yi1VarMo2661c = rz1Var.mo2661c(i48Var);
        Object obj = iz1.f15399l;
        Object objMo2672r = obj;
        Object objMo2672r2 = objMo2672r;
        Object objMo2672r3 = objMo2672r2;
        while (true) {
            int iMo3317j = yi1VarMo2661c.mo3317j(i48Var);
            if (iMo3317j == -1) {
                yi1VarMo2661c.mo2660a(i48Var);
                if (objMo2672r == obj) {
                    px7.m8574k("Element 'first' is missing");
                    return null;
                }
                if (objMo2672r2 == obj) {
                    px7.m8574k("Element 'second' is missing");
                    return null;
                }
                if (objMo2672r3 != obj) {
                    return new d99(objMo2672r, objMo2672r2, objMo2672r3);
                }
                px7.m8574k("Element 'third' is missing");
                return null;
            }
            if (iMo3317j == 0) {
                objMo2672r = yi1VarMo2661c.mo2672r(i48Var, 0, this.f7364a, null);
            } else if (iMo3317j == 1) {
                objMo2672r2 = yi1VarMo2661c.mo2672r(i48Var, 1, this.f7365b, null);
            } else {
                if (iMo3317j != 2) {
                    px7.m8574k(ov6.m8185m(iMo3317j, "Unexpected index "));
                    return null;
                }
                objMo2672r3 = yi1VarMo2661c.mo2672r(i48Var, 2, this.f7366c, null);
            }
        }
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: d */
    public final void mo23d(eo2 eo2Var, Object obj) {
        d99 d99Var = (d99) obj;
        d99Var.getClass();
        i48 i48Var = this.f7367d;
        zi1 zi1VarMo148c = eo2Var.mo148c(i48Var);
        zi1VarMo148c.mo161p(i48Var, 0, this.f7364a, d99Var.f5746i);
        zi1VarMo148c.mo161p(i48Var, 1, this.f7365b, d99Var.f5747j);
        zi1VarMo148c.mo161p(i48Var, 2, this.f7366c, d99Var.f5748k);
        zi1VarMo148c.mo146a(i48Var);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: e */
    public final g48 mo24e() {
        return this.f7367d;
    }
}

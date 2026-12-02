package p000;

/* JADX INFO: renamed from: l1 */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0411l1 implements a74 {
    @Override // p000.a74
    /* JADX INFO: renamed from: c */
    public final Object mo22c(rz1 rz1Var) {
        g48 g48VarMo24e = mo24e();
        yi1 yi1VarMo2661c = rz1Var.mo2661c(g48VarMo24e);
        Object objMo2672r = null;
        String strMo2668n = null;
        while (true) {
            int iMo3317j = yi1VarMo2661c.mo3317j(mo24e());
            if (iMo3317j == -1) {
                if (objMo2672r != null) {
                    yi1VarMo2661c.mo2660a(g48VarMo24e);
                    return objMo2672r;
                }
                fr2.m3611j(wv8.m11686e("Polymorphic value has not been read for class ", strMo2668n));
                return null;
            }
            if (iMo3317j == 0) {
                strMo2668n = yi1VarMo2661c.mo2668n(mo24e(), iMo3317j);
            } else {
                if (iMo3317j != 1) {
                    StringBuilder sb = new StringBuilder("Invalid index in polymorphic deserialization of ");
                    if (strMo2668n == null) {
                        strMo2668n = "unknown class";
                    }
                    sb.append(strMo2668n);
                    sb.append("\n Expected 0, 1 or DECODE_DONE(-1), but found ");
                    sb.append(iMo3317j);
                    throw new m48(sb.toString());
                }
                if (strMo2668n == null) {
                    fr2.m3618q("Cannot read polymorphic value before its type token");
                    return null;
                }
                objMo2672r = yi1VarMo2661c.mo2672r(mo24e(), iMo3317j, cr4.m2074j(this, yi1VarMo2661c, strMo2668n), null);
            }
        }
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: d */
    public final void mo23d(eo2 eo2Var, Object obj) {
        obj.getClass();
        a74 a74VarM2075k = cr4.m2075k(this, eo2Var, obj);
        g48 g48VarMo24e = mo24e();
        zi1 zi1VarMo148c = eo2Var.mo148c(g48VarMo24e);
        zi1VarMo148c.mo170y(mo24e(), 0, a74VarM2075k.mo24e().mo3220a());
        zi1VarMo148c.mo161p(mo24e(), 1, a74VarM2075k, obj);
        zi1VarMo148c.mo146a(g48VarMo24e);
    }

    /* JADX INFO: renamed from: f */
    public a74 mo3869f(yi1 yi1Var, String str) {
        de7 de7VarMo10068b = yi1Var.mo10068b();
        p91 p91VarMo3871h = mo3871h();
        de7VarMo10068b.getClass();
        p91VarMo3871h.getClass();
        return null;
    }

    /* JADX INFO: renamed from: g */
    public a74 mo3870g(eo2 eo2Var, Object obj) {
        obj.getClass();
        de7 de7VarMo147b = eo2Var.mo147b();
        p91 p91VarMo3871h = mo3871h();
        de7VarMo147b.getClass();
        p91VarMo3871h.getClass();
        p91VarMo3871h.m8339e(obj);
        return null;
    }

    /* JADX INFO: renamed from: h */
    public p91 mo3871h() {
        return fk7.m3566a(ry1.class);
    }
}

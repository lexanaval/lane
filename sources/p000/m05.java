package p000;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class m05 implements a74 {

    /* JADX INFO: renamed from: a */
    public final a74 f20638a;

    /* JADX INFO: renamed from: b */
    public final a74 f20639b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ byte f20640c;

    /* JADX INFO: renamed from: d */
    public final i48 f20641d;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public m05(a74 a74Var, a74 a74Var2, byte b) {
        this(a74Var, a74Var2, (char) 0);
        this.f20640c = b;
        switch (b) {
            case 1:
                this(a74Var, a74Var2, (char) 0);
                g48[] g48VarArr = new g48[0];
                if (nl8.m7654p0("kotlin.Pair")) {
                    fr2.m3618q("Blank serial names are prohibited");
                    throw null;
                }
                q91 q91Var = new q91("kotlin.Pair");
                q91Var.m8686a("first", a74Var.mo24e());
                q91Var.m8686a("second", a74Var2.mo24e());
                this.f20641d = new i48("kotlin.Pair", wl8.f38939d, q91Var.f28533c.size(), r00.m9104o0(g48VarArr), q91Var);
                return;
            default:
                this.f20641d = sd5.m9749v("kotlin.collections.Map.Entry", wl8.f38941f, new g48[0], new mw4(a74Var, a74Var2, (byte) 7));
                return;
        }
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: c */
    public final Object mo22c(rz1 rz1Var) {
        Object l05Var;
        g48 g48VarMo24e = mo24e();
        yi1 yi1VarMo2661c = rz1Var.mo2661c(g48VarMo24e);
        Object obj = iz1.f15399l;
        Object objMo2672r = obj;
        Object objMo2672r2 = objMo2672r;
        while (true) {
            int iMo3317j = yi1VarMo2661c.mo3317j(mo24e());
            if (iMo3317j == -1) {
                if (objMo2672r == obj) {
                    px7.m8574k("Element 'key' is missing");
                    return null;
                }
                if (objMo2672r2 == obj) {
                    px7.m8574k("Element 'value' is missing");
                    return null;
                }
                switch (this.f20640c) {
                    case 0:
                        l05Var = new l05(objMo2672r, objMo2672r2);
                        break;
                    default:
                        l05Var = new ox5(objMo2672r, objMo2672r2);
                        break;
                }
                yi1VarMo2661c.mo2660a(g48VarMo24e);
                return l05Var;
            }
            if (iMo3317j == 0) {
                objMo2672r = yi1VarMo2661c.mo2672r(mo24e(), 0, this.f20638a, null);
            } else {
                if (iMo3317j != 1) {
                    px7.m8574k(ov6.m8185m(iMo3317j, "Invalid index: "));
                    return null;
                }
                objMo2672r2 = yi1VarMo2661c.mo2672r(mo24e(), 1, this.f20639b, null);
            }
        }
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: d */
    public final void mo23d(eo2 eo2Var, Object obj) {
        Object key;
        Object value;
        zi1 zi1VarMo148c = eo2Var.mo148c(mo24e());
        g48 g48VarMo24e = mo24e();
        a74 a74Var = this.f20638a;
        byte b = this.f20640c;
        switch (b) {
            case 0:
                Map.Entry entry = (Map.Entry) obj;
                entry.getClass();
                key = entry.getKey();
                break;
            default:
                ox5 ox5Var = (ox5) obj;
                ox5Var.getClass();
                key = ox5Var.f26456i;
                break;
        }
        zi1VarMo148c.mo161p(g48VarMo24e, 0, a74Var, key);
        g48 g48VarMo24e2 = mo24e();
        a74 a74Var2 = this.f20639b;
        switch (b) {
            case 0:
                Map.Entry entry2 = (Map.Entry) obj;
                entry2.getClass();
                value = entry2.getValue();
                break;
            default:
                ox5 ox5Var2 = (ox5) obj;
                ox5Var2.getClass();
                value = ox5Var2.f26457j;
                break;
        }
        zi1VarMo148c.mo161p(g48VarMo24e2, 1, a74Var2, value);
        zi1VarMo148c.mo146a(mo24e());
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: e */
    public final g48 mo24e() {
        byte b = this.f20640c;
        return this.f20641d;
    }

    public m05(a74 a74Var, a74 a74Var2, char c) {
        this.f20638a = a74Var;
        this.f20639b = a74Var2;
    }
}

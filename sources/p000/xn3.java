package p000;

import java.nio.charset.Charset;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class xn3 extends zo8 implements n83 {

    /* JADX INFO: renamed from: m */
    public /* synthetic */ ho3 f40642m;

    /* JADX INFO: renamed from: n */
    public /* synthetic */ Object f40643n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ String f40644o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ Charset f40645p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xn3(String str, Charset charset, nn1 nn1Var) {
        super(3, nn1Var);
        this.f40644o = str;
        this.f40645p = charset;
    }

    @Override // p000.n83
    /* JADX INFO: renamed from: g */
    public final Object mo25g(Object obj, Object obj2, Object obj3) {
        xn3 xn3Var = new xn3(this.f40644o, this.f40645p, (nn1) obj3);
        xn3Var.f40642m = (ho3) obj;
        xn3Var.f40643n = obj2;
        return xn3Var.mo7w(dc9.f5870a);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        Charset charsetM2428a;
        ho3 ho3Var = this.f40642m;
        Object obj2 = this.f40643n;
        yy4.m12769w(obj);
        qt4 qt4Var = zn3.f43636a;
        String str = this.f40644o;
        if (str != null && ho3Var.f13110c.m5291c1("Accept-Charset") == null) {
            qt4 qt4Var2 = zn3.f43636a;
            StringBuilder sbM8188p = ov6.m8188p("Adding Accept-Charset=", str, " to ");
            sbM8188p.append(ho3Var.f13108a);
            qt4Var2.mo7288h(sbM8188p.toString());
            ho3Var.f13110c.m5313y1("Accept-Charset", str);
        }
        if (!(obj2 instanceof String)) {
            return null;
        }
        an1 an1VarM6463k = l14.m6463k(ho3Var);
        if (an1VarM6463k != null && !z14.m12812k(an1VarM6463k.f1090l, zm1.f43583a.f1090l)) {
            return null;
        }
        String str2 = (String) obj2;
        an1 an1Var = an1VarM6463k == null ? zm1.f43583a : an1VarM6463k;
        if (an1VarM6463k == null || (charsetM2428a = dn1.m2428a(an1VarM6463k)) == null) {
            charsetM2428a = this.f40645p;
        }
        zn3.f43636a.mo7288h("Sending request body to " + ho3Var.f13108a + " as text/plain with charset " + charsetM2428a);
        int i = dn1.f6394a;
        an1Var.getClass();
        charsetM2428a.getClass();
        String strName = charsetM2428a.name();
        strName.getClass();
        return new rr8(str2, an1Var.m421b1("charset", strName));
    }
}

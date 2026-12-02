package p000;

import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class jv1 {

    /* JADX INFO: renamed from: a */
    public final gv1 f16810a;

    /* JADX INFO: renamed from: b */
    public final fv6 f16811b;

    public jv1(gv1 gv1Var) {
        this.f16810a = gv1Var;
        String lowerCase = "DEV".toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        this.f16811b = new fv6("api_region_" + lowerCase + "_preferred_origin");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: a */
    public final Object m5886a(nn1 nn1Var) {
        hv1 hv1Var;
        if (nn1Var instanceof hv1) {
            hv1Var = (hv1) nn1Var;
            int i = hv1Var.f13369n;
            if ((i & Integer.MIN_VALUE) != 0) {
                hv1Var.f13369n = i - Integer.MIN_VALUE;
            } else {
                hv1Var = new hv1(this, nn1Var);
            }
        } else {
            hv1Var = new hv1(this, nn1Var);
        }
        Object objM6767t = hv1Var.f13367l;
        int i2 = hv1Var.f13369n;
        if (i2 == 0) {
            yy4.m12769w(objM6767t);
            ex2 data = this.f16810a.getData();
            hv1Var.f13369n = 1;
            objM6767t = ld0.m6767t(data, hv1Var);
            ap1 ap1Var = ap1.f1423i;
            if (objM6767t == ap1Var) {
                return ap1Var;
            }
        } else {
            if (i2 != 1) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            yy4.m12769w(objM6767t);
        }
        return ((te5) objM6767t).m10259c(this.f16811b);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: b */
    public final Object m5887b(String str, pn1 pn1Var) {
        iv1 iv1Var;
        if (pn1Var instanceof iv1) {
            iv1Var = (iv1) pn1Var;
            int i = iv1Var.f15250n;
            if ((i & Integer.MIN_VALUE) != 0) {
                iv1Var.f15250n = i - Integer.MIN_VALUE;
            } else {
                iv1Var = new iv1(this, pn1Var);
            }
        } else {
            iv1Var = new iv1(this, pn1Var);
        }
        Object obj = iv1Var.f15248l;
        int i2 = iv1Var.f15250n;
        nn1 nn1Var = null;
        if (i2 == 0) {
            yy4.m12769w(obj);
            C0872xh c0872xh = new C0872xh((Object) str, (Object) this, nn1Var, (byte) 5);
            iv1Var.f15250n = 1;
            Object objM3733T = fy4.m3733T(this.f16810a, c0872xh, iv1Var);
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

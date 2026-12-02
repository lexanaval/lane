package p000;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class jx1 {

    /* JADX INFO: renamed from: a */
    public final gv1 f16878a;

    /* JADX INFO: renamed from: b */
    public final l54 f16879b = yb4.m12578h(new xp1((byte) 6));

    public jx1(gv1 gv1Var) {
        this.f16878a = gv1Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: a */
    public final Object m5890a(String str, pn1 pn1Var) {
        gx1 gx1Var;
        if (pn1Var instanceof gx1) {
            gx1Var = (gx1) pn1Var;
            int i = gx1Var.f11899o;
            if ((i & Integer.MIN_VALUE) != 0) {
                gx1Var.f11899o = i - Integer.MIN_VALUE;
            } else {
                gx1Var = new gx1(this, pn1Var);
            }
        } else {
            gx1Var = new gx1(this, pn1Var);
        }
        Object objM6767t = gx1Var.f11897m;
        int i2 = gx1Var.f11899o;
        try {
            if (i2 == 0) {
                yy4.m12769w(objM6767t);
                ex2 data = this.f16878a.getData();
                gx1Var.f11896l = str;
                gx1Var.f11899o = 1;
                objM6767t = ld0.m6767t(data, gx1Var);
                ap1 ap1Var = ap1.f1423i;
                if (objM6767t == ap1Var) {
                    return ap1Var;
                }
            } else {
                if (i2 != 1) {
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                str = gx1Var.f11896l;
                yy4.m12769w(objM6767t);
            }
            String str2 = (String) ((te5) objM6767t).m10259c(new fv6("premium_activation_".concat(AbstractC0454m7.m7106a(str))));
            if (str2 != null) {
                return (xw6) this.f16879b.m2762b(xw6.Companion.serializer(), str2);
            }
        } catch (IOException | m48 unused) {
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: b */
    public final Object m5891b(String str, xw6 xw6Var, w73 w73Var, pn1 pn1Var) {
        hx1 hx1Var;
        qo1 qo1Var;
        if (pn1Var instanceof hx1) {
            hx1Var = (hx1) pn1Var;
            int i = hx1Var.f13428o;
            if ((i & Integer.MIN_VALUE) != 0) {
                hx1Var.f13428o = i - Integer.MIN_VALUE;
            } else {
                hx1Var = new hx1(this, pn1Var);
            }
        } else {
            hx1Var = new hx1(this, pn1Var);
        }
        Object obj = hx1Var.f13426m;
        int i2 = hx1Var.f13428o;
        dc9 dc9Var = dc9.f5870a;
        if (i2 == 0) {
            yy4.m12769w(obj);
            qo1 qo1Var2 = hx1Var.f27540j;
            qo1Var2.getClass();
            b04.m782t(qo1Var2);
            if (!((Boolean) w73Var.mo240b()).booleanValue()) {
                return dc9Var;
            }
            try {
                gv1 gv1Var = this.f16878a;
                ix1 ix1Var = new ix1(qo1Var2, w73Var, this, str, xw6Var, (nn1) null);
                hx1Var.f13425l = qo1Var2;
                hx1Var.f13428o = 1;
                Object objM3733T = fy4.m3733T(gv1Var, ix1Var, hx1Var);
                ap1 ap1Var = ap1.f1423i;
                if (objM3733T == ap1Var) {
                    return ap1Var;
                }
            } catch (IOException unused) {
            }
            qo1Var = qo1Var2;
        } else {
            if (i2 != 1) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            qo1Var = hx1Var.f13425l;
            try {
                yy4.m12769w(obj);
            } catch (IOException unused2) {
            }
        }
        b04.m782t(qo1Var);
        return dc9Var;
    }
}

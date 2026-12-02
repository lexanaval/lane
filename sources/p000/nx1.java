package p000;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class nx1 {

    /* JADX INFO: renamed from: a */
    public final gv1 f24510a;

    /* JADX INFO: renamed from: b */
    public final l54 f24511b = yb4.m12578h(new xp1((byte) 7));

    public nx1(gv1 gv1Var) {
        this.f24510a = gv1Var;
    }

    /* JADX INFO: renamed from: a */
    public static fv6 m7769a(String str, String str2) {
        return new fv6("resource_preload_manifest_".concat(AbstractC0454m7.m7106a(str.length() + ":" + str + str2)));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: b */
    public final Object m7770b(String str, String str2, pn1 pn1Var) {
        kx1 kx1Var;
        if (pn1Var instanceof kx1) {
            kx1Var = (kx1) pn1Var;
            int i = kx1Var.f18686p;
            if ((i & Integer.MIN_VALUE) != 0) {
                kx1Var.f18686p = i - Integer.MIN_VALUE;
            } else {
                kx1Var = new kx1(this, pn1Var);
            }
        } else {
            kx1Var = new kx1(this, pn1Var);
        }
        Object objM6767t = kx1Var.f18684n;
        int i2 = kx1Var.f18686p;
        try {
            if (i2 == 0) {
                yy4.m12769w(objM6767t);
                ex2 data = this.f24510a.getData();
                kx1Var.f18682l = str;
                kx1Var.f18683m = str2;
                kx1Var.f18686p = 1;
                objM6767t = ld0.m6767t(data, kx1Var);
                ap1 ap1Var = ap1.f1423i;
                if (objM6767t == ap1Var) {
                    return ap1Var;
                }
            } else {
                if (i2 != 1) {
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                str2 = kx1Var.f18683m;
                str = kx1Var.f18682l;
                yy4.m12769w(objM6767t);
            }
            String str3 = (String) ((te5) objM6767t).m10259c(m7769a(str, str2));
            if (str3 != null) {
                dw7 dw7Var = (dw7) this.f24511b.m2762b(dw7.Companion.serializer(), str3);
                p51 p51Var = dw7Var.f6808c;
                if (z14.m12812k(dw7Var.f6806a, str) && z14.m12812k(dw7Var.f6807b, str2)) {
                    return p51Var;
                }
            }
        } catch (IOException | m48 unused) {
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    /* JADX INFO: renamed from: c */
    public final Object m7771c(String str, String str2, p51 p51Var, w73 w73Var, pn1 pn1Var) {
        lx1 lx1Var;
        qo1 qo1Var;
        w73 w73Var2;
        if (pn1Var instanceof lx1) {
            lx1Var = (lx1) pn1Var;
            int i = lx1Var.f20517p;
            if ((i & Integer.MIN_VALUE) != 0) {
                lx1Var.f20517p = i - Integer.MIN_VALUE;
            } else {
                lx1Var = new lx1(this, pn1Var);
            }
        } else {
            lx1Var = new lx1(this, pn1Var);
        }
        lx1 lx1Var2 = lx1Var;
        Object obj = lx1Var2.f20515n;
        int i2 = lx1Var2.f20517p;
        if (i2 == 0) {
            yy4.m12769w(obj);
            qo1Var = lx1Var2.f27540j;
            qo1Var.getClass();
            b04.m782t(qo1Var);
            if (!((Boolean) w73Var.mo240b()).booleanValue()) {
                return Boolean.FALSE;
            }
            dw7 dw7Var = new dw7(str, str2, p51Var);
            String strM2764d = this.f24511b.m2764d(dw7.Companion.serializer(), dw7Var);
            try {
                gv1 gv1Var = this.f24510a;
                mx1 mx1Var = new mx1(qo1Var, w73Var, this, str, str2, strM2764d, null);
                lx1Var2.f20513l = w73Var;
                lx1Var2.f20514m = qo1Var;
                lx1Var2.f20517p = 1;
                Object objM3733T = fy4.m3733T(gv1Var, mx1Var, lx1Var2);
                ap1 ap1Var = ap1.f1423i;
                if (objM3733T == ap1Var) {
                    return ap1Var;
                }
            } catch (IOException unused) {
            }
            w73Var2 = w73Var;
        } else {
            if (i2 != 1) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            qo1Var = lx1Var2.f20514m;
            w73Var2 = lx1Var2.f20513l;
            try {
                yy4.m12769w(obj);
            } catch (IOException unused2) {
            }
        }
        b04.m782t(qo1Var);
        return w73Var2.mo240b();
    }
}

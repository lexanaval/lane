package p000;

import android.os.Build;
import android.view.ViewConfiguration;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class yc5 extends u55 {

    /* JADX INFO: renamed from: f */
    public final b0a f41679f;

    /* JADX INFO: renamed from: g */
    public final f11 f41680g;

    /* JADX INFO: renamed from: h */
    public xf8 f41681h;

    public yc5(zy7 zy7Var, b0a b0aVar, ah1 ah1Var, e42 e42Var) {
        super(zy7Var, ah1Var, e42Var);
        this.f41679f = b0aVar;
        this.f41680g = fy5.m3814c(Integer.MAX_VALUE, 6, null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: G */
    public static final Object m12602G(yc5 yc5Var, ck7 ck7Var, zj7 zj7Var, zy7 zy7Var, ck7 ck7Var2, long j, pn1 pn1Var) {
        xc5 xc5Var;
        boolean z;
        if (pn1Var instanceof xc5) {
            xc5Var = (xc5) pn1Var;
            int i = xc5Var.f40110r;
            if ((i & Integer.MIN_VALUE) != 0) {
                xc5Var.f40110r = i - Integer.MIN_VALUE;
            } else {
                xc5Var = new xc5(pn1Var);
            }
        } else {
            xc5Var = new xc5(pn1Var);
        }
        Object objM9501P = xc5Var.f40109q;
        int i2 = xc5Var.f40110r;
        nn1 nn1Var = null;
        byte b = 1;
        if (i2 == 0) {
            yy4.m12769w(objM9501P);
            if (j < 0) {
                return Boolean.FALSE;
            }
            w05 w05Var = new w05(yc5Var, nn1Var, b);
            xc5Var.f40104l = yc5Var;
            xc5Var.f40105m = ck7Var;
            xc5Var.f40106n = zj7Var;
            xc5Var.f40107o = zy7Var;
            xc5Var.f40108p = ck7Var2;
            xc5Var.f40110r = 1;
            objM9501P = s05.m9501P(j, w05Var, xc5Var);
            ap1 ap1Var = ap1.f1423i;
            if (objM9501P == ap1Var) {
                return ap1Var;
            }
        } else {
            if (i2 != 1) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ck7Var2 = xc5Var.f40108p;
            zy7Var = xc5Var.f40107o;
            zj7Var = xc5Var.f40106n;
            ck7Var = xc5Var.f40105m;
            yc5Var = xc5Var.f40104l;
            yy4.m12769w(objM9501P);
        }
        uc5 uc5Var = (uc5) objM9501P;
        if (uc5Var != null) {
            long j2 = uc5Var.f35413b;
            long j3 = uc5Var.f35412a;
            ((uc5) ck7Var.f4584i).getClass();
            ck7Var.f4584i = new uc5(j3, j2);
            zj7Var.f43474i = zy7Var.m13175j(zy7Var.m13171f(j3));
            ck7Var2.f4584i = C0860x5.m11848a(0.0f, 0.0f, 30);
            d65 d65Var = (d65) yc5Var.f35132e;
            ((yi9) d65Var.f5580j).m12650a(Float.intBitsToFloat((int) (j3 >> 32)), j2);
            ((yi9) d65Var.f5581k).m12650a(Float.intBitsToFloat((int) (j3 & 4294967295L)), j2);
            z = !bv4.m1357y(zj7Var.f43474i);
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    /* JADX INFO: renamed from: I */
    public static uc5 m12603I(f11 f11Var) {
        uc5 uc5Var = null;
        b48 b48VarM3764m0 = fy4.m3764m0(new C0115d(new sc5(f11Var, (byte) 0), null));
        while (b48VarM3764m0.hasNext()) {
            uc5 uc5VarM10671a = (uc5) b48VarM3764m0.next();
            if (uc5Var != null) {
                uc5VarM10671a = uc5Var.m10671a(uc5VarM10671a);
            }
            uc5Var = uc5VarM10671a;
        }
        return uc5Var;
    }

    /* JADX INFO: renamed from: E */
    public final float m12604E(xy7 xy7Var, float f) {
        zy7 zy7Var = (zy7) this.f35129b;
        long jM13174i = zy7Var.m13174i(zy7Var.m13170e(f));
        zy7 zy7Var2 = xy7Var.f41067a;
        return zy7Var.m13173h(zy7Var.m13171f(zy7Var2.m13169d(zy7Var2.f44116k, jM13174i, 1)));
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0021  */
    /* JADX INFO: renamed from: F */
    public final Object m12605F(zy7 zy7Var, uc5 uc5Var, float f, float f2, pn1 pn1Var) {
        vc5 vc5Var;
        dc9 dc9Var;
        Object obj;
        zj7 zj7Var;
        float f3;
        zy7 zy7Var2;
        d65 d65Var = (d65) this.f35132e;
        if (pn1Var instanceof vc5) {
            vc5Var = (vc5) pn1Var;
            int i = vc5Var.f36853q;
            if ((i & Integer.MIN_VALUE) != 0) {
                vc5Var.f36853q = i - Integer.MIN_VALUE;
            } else {
                vc5Var = new vc5(this, pn1Var);
            }
        } else {
            vc5Var = new vc5(this, pn1Var);
        }
        vc5 vc5Var2 = vc5Var;
        Object obj2 = vc5Var2.f36851o;
        int i2 = vc5Var2.f36853q;
        dc9 dc9Var2 = dc9.f5870a;
        Object obj3 = ap1.f1423i;
        if (i2 == 0) {
            ck7 ck7VarM7217e = ml1.m7217e(obj2);
            ck7VarM7217e.f4584i = uc5Var;
            dc9Var = dc9Var2;
            long j = uc5Var.f35413b;
            long j2 = uc5Var.f35412a;
            ((yi9) d65Var.f5580j).m12650a(Float.intBitsToFloat((int) (j2 >> 32)), j);
            ((yi9) d65Var.f5581k).m12650a(Float.intBitsToFloat((int) (j2 & 4294967295L)), j);
            uc5 uc5VarM12603I = m12603I(this.f41680g);
            if (uc5VarM12603I != null) {
                long j3 = uc5VarM12603I.f35413b;
                long j4 = uc5VarM12603I.f35412a;
                ((yi9) d65Var.f5580j).m12650a(Float.intBitsToFloat((int) (j4 >> 32)), j3);
                ((yi9) d65Var.f5581k).m12650a(Float.intBitsToFloat((int) (j4 & 4294967295L)), j3);
                ck7VarM7217e.f4584i = ((uc5) ck7VarM7217e.f4584i).m10671a(uc5VarM12603I);
            }
            zj7 zj7Var2 = new zj7();
            float fM13173h = zy7Var.m13173h(zy7Var.m13171f(((uc5) ck7VarM7217e.f4584i).f35412a));
            zj7Var2.f43474i = fM13173h;
            if (!bv4.m1357y(fM13173h)) {
                ck7 ck7Var = new ck7();
                ck7Var.f4584i = C0860x5.m11848a(0.0f, 0.0f, 30);
                obj = obj3;
                m83 wc5Var = new wc5(zj7Var2, ck7Var, ck7VarM7217e, f, this, f2, zy7Var, null);
                vc5Var2.f36848l = zy7Var;
                vc5Var2.f36849m = zj7Var2;
                vc5Var2.f36850n = f2;
                vc5Var2.f36853q = 1;
                if (m10616D(wc5Var, vc5Var2) != obj) {
                    zj7Var = zj7Var2;
                    f3 = f2;
                    zy7Var2 = zy7Var;
                }
            }
        }
        if (i2 != 1) {
            if (i2 == 2) {
                yy4.m12769w(obj2);
                return dc9Var2;
            }
            fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        f3 = vc5Var2.f36850n;
        zj7Var = vc5Var2.f36849m;
        zy7Var2 = vc5Var2.f36848l;
        yy4.m12769w(obj2);
        obj = obj3;
        dc9Var = dc9Var2;
        long jM2029l = cp4.m2029l(((yi9) d65Var.f5580j).m12652c(Float.MAX_VALUE), ((yi9) d65Var.f5581k).m12652c(Float.MAX_VALUE));
        if (jM2029l == 0) {
            float fM13170e = zy7Var2.m13170e(Math.signum(zj7Var.f43474i)) * Math.min(Math.abs(zj7Var.f43474i) / 100.0f, f3) * 1000.0f;
            if (fM13170e == 0.0f) {
                jM2029l = 0;
            } else {
                jM2029l = zy7Var2.f44109d == bv5.f3295j ? cp4.m2029l(fM13170e, 0.0f) : cp4.m2029l(0.0f, fM13170e);
            }
        }
        m83 m83Var = (m83) this.f35130c;
        wi9 wi9Var = new wi9(jM2029l);
        vc5Var2.f36848l = null;
        vc5Var2.f36849m = null;
        vc5Var2.f36853q = 2;
        return m83Var.mo5o(wi9Var, vc5Var2) == obj ? obj : dc9Var;
    }

    /* JADX INFO: renamed from: H */
    public final boolean m12606H(ft6 ft6Var) {
        long j;
        e42 e42Var = (e42) this.f35131d;
        ViewConfiguration viewConfiguration = (ViewConfiguration) this.f41679f.f1944i;
        int i = Build.VERSION.SDK_INT;
        float f = -(i > 26 ? viewConfiguration.getScaledVerticalScrollFactor() : e42Var.mo859r0(64.0f));
        float f2 = -(i > 26 ? viewConfiguration.getScaledHorizontalScrollFactor() : e42Var.mo859r0(64.0f));
        List list = ft6Var.f9983a;
        nq5 nq5Var = new nq5(0L);
        int size = list.size();
        boolean zMo2593d = false;
        int i2 = 0;
        while (true) {
            j = nq5Var.f24231a;
            if (i2 >= size) {
                break;
            }
            nq5Var = new nq5(nq5.m7695g(j, ((nt6) list.get(i2)).f24352j));
            i2++;
        }
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (j >> 32)) * f2)) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (j & 4294967295L)) * f)) & 4294967295L);
        zy7 zy7Var = (zy7) this.f35129b;
        float fM13175j = zy7Var.m13175j(zy7Var.m13171f(jFloatToRawIntBits));
        if (fM13175j != 0.0f) {
            uy7 uy7Var = zy7Var.f44106a;
            zMo2593d = fM13175j > 0.0f ? uy7Var.mo2593d() : uy7Var.mo2592c();
        }
        if (zMo2593d) {
            return !(this.f41680g.mo3253d(new uc5(jFloatToRawIntBits, ((nt6) xb1.m12058i0(ft6Var.f9983a)).f24344b)) instanceof f81);
        }
        return this.f35128a;
    }
}

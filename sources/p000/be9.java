package p000;

import android.content.Context;
import android.graphics.ColorMatrixColorFilter;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class be9 {

    /* JADX INFO: renamed from: a */
    public static final long f2566a = jo7.m5801h(4279571733L);

    /* JADX INFO: renamed from: b */
    public static final jc1 f2567b;

    /* JADX INFO: renamed from: c */
    public static final List f2568c;

    static {
        float[] fArr = {0.149f, 0.246f, 0.025f, 0.0f, 0.0f, 0.073f, 0.322f, 0.025f, 0.0f, 0.0f, 0.073f, 0.246f, 0.1f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f};
        jc1 jc1Var = new jc1(new ColorMatrixColorFilter(fArr));
        jc1Var.f15997b = fArr;
        f2567b = jc1Var;
        f2568c = zl5.m13004D(new pe8(jo7.m5801h(4286019959L), 4539628425406830346L, 1.05f, 0.53f, 0.27f));
    }

    /* JADX INFO: renamed from: a */
    public static final void m1134a(String str, ob5 ob5Var, k93 k93Var, int i) {
        Object mx1Var;
        String str2;
        ef5 ef5Var;
        ef5 ef5Var2;
        boolean z;
        lx5 lx5Var;
        C0769up c0769up;
        float f;
        C0769up c0769up2;
        boolean z2;
        boolean z3;
        k93 k93Var2 = k93Var;
        k93Var2.m6067d0(1991214333);
        int i2 = i | (k93Var2.m6070f(str) ? 4 : 2) | (k93Var2.m6070f(ob5Var) ? 32 : 16);
        if (k93Var2.m6053T(i2 & 1, (i2 & 19) != 18)) {
            String str3 = (str == null || nl8.m7654p0(str)) ? null : str;
            Object objM6051Q = k93Var2.m6051Q();
            C0769up c0769up3 = ti1.f33974a;
            if (objM6051Q == c0769up3) {
                objM6051Q = i15.m4847q(new ib8(0L));
                k93Var2.m6083l0(objM6051Q);
            }
            ef5 ef5Var3 = (ef5) objM6051Q;
            boolean zM6070f = k93Var2.m6070f(str3);
            Object objM6051Q2 = k93Var2.m6051Q();
            if (zM6070f || objM6051Q2 == c0769up3) {
                objM6051Q2 = i15.m4847q(null);
                k93Var2.m6083l0(objM6051Q2);
            }
            ef5 ef5Var4 = (ef5) objM6051Q2;
            boolean zM6070f2 = k93Var2.m6070f(str3);
            Object objM6051Q3 = k93Var2.m6051Q();
            if (zM6070f2 || objM6051Q3 == c0769up3) {
                objM6051Q3 = i15.m4847q(wn2.f38991i);
                k93Var2.m6083l0(objM6051Q3);
            }
            ef5 ef5Var5 = (ef5) objM6051Q3;
            boolean zM6070f3 = k93Var2.m6070f(str3);
            Object objM6051Q4 = k93Var2.m6051Q();
            if (zM6070f3 || objM6051Q4 == c0769up3) {
                objM6051Q4 = i15.m4847q(Boolean.FALSE);
                k93Var2.m6083l0(objM6051Q4);
            }
            ef5 ef5Var6 = (ef5) objM6051Q4;
            e42 e42Var = (e42) k93Var2.m6078j(oj1.f25525h);
            ce4 ce4Var = (ce4) k93Var2.m6078j(oj1.f25531n);
            Context context = (Context) k93Var2.m6078j(AbstractC0097ck.f4513b);
            boolean zM6070f4 = k93Var2.m6070f(str3) | k93Var2.m6070f(context);
            Object objM6051Q5 = k93Var2.m6051Q();
            if (zM6070f4 || objM6051Q5 == c0769up3) {
                if (str3 == null) {
                    objM6051Q5 = null;
                } else {
                    yq3 yq3Var = new yq3(context);
                    yq3Var.f42225c = str3;
                    C0826w8 c0826w8 = dr3.f6558a;
                    er3.m3149a(yq3Var, 0);
                    objM6051Q5 = yq3Var.m12708a();
                }
                k93Var2.m6083l0(objM6051Q5);
            }
            br3 br3Var = (br3) objM6051Q5;
            lx5 lx5Var2 = (lx5) ef5Var4.getValue();
            ib8 ib8Var = (ib8) ef5Var3.getValue();
            long j = ib8Var.f14199a;
            Object[] objArr = {str3, lx5Var2, ib8Var, e42Var, ce4Var};
            boolean zM6070f5 = k93Var2.m6070f(str3) | k93Var2.m6070f(ef5Var4) | k93Var2.m6070f(ef5Var5) | k93Var2.m6070f(e42Var) | k93Var2.m6072g(false) | k93Var2.m6066d(ce4Var.ordinal()) | k93Var2.m6070f(ef5Var6);
            Object objM6051Q6 = k93Var2.m6051Q();
            if (zM6070f5 || objM6051Q6 == c0769up3) {
                str2 = str3;
                mx1Var = new mx1(str2, e42Var, ce4Var, ef5Var4, ef5Var3, ef5Var5, ef5Var6, (nn1) null);
                ef5Var = ef5Var4;
                ef5Var2 = ef5Var5;
                k93Var2.m6083l0(mx1Var);
            } else {
                str2 = str3;
                ef5Var = ef5Var4;
                mx1Var = objM6051Q6;
                ef5Var2 = ef5Var5;
            }
            ni0.m7562n(objArr, (m83) mx1Var, k93Var2);
            boolean zIsEmpty = ((List) ef5Var2.getValue()).isEmpty();
            lx5 lx5Var3 = (lx5) ef5Var.getValue();
            ob5 ob5VarM2814h = e72.m2814h(ob5Var, ot7.m8137c(34.0f, 34.0f, 12));
            Object objM6051Q7 = k93Var2.m6051Q();
            if (objM6051Q7 == c0769up3) {
                objM6051Q7 = new h19(ef5Var3, (byte) 9);
                k93Var2.m6083l0(objM6051Q7);
            }
            ob5 ob5VarM5965v = k15.m5965v(mr9.m7311u(ob5VarM2814h, (y73) objM6051Q7), f2566a, f2568c, (List) ef5Var2.getValue(), 8);
            s15 s15VarM9036c = qz0.m9036c(fv7.f10105j, false);
            int iHashCode = Long.hashCode(k93Var2.f17470T);
            n16 n16VarM6082l = k93Var2.m6082l();
            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var2, ob5VarM5965v);
            ni1.f23866d.getClass();
            k93Var2.m6071f0();
            if (k93Var2.f17469S) {
                k93Var2.m6080k(te4.f33812a0);
            } else {
                k93Var2.m6089o0();
            }
            tt4.m10372G(fv7.f10075F, k93Var2, s15VarM9036c);
            tt4.m10372G(fv7.f10074E, k93Var2, n16VarM6082l);
            tt4.m10372G(fv7.f10076G, k93Var2, Integer.valueOf(iHashCode));
            tt4.m10369D(k93Var2);
            tt4.m10372G(fv7.f10073D, k93Var2, ob5VarM11941P);
            if (str2 != null) {
                k93Var2.m6065c0(1194768538);
                lb5 lb5Var = lb5.f19503i;
                jc1 jc1Var = f2567b;
                C0769up c0769up4 = tm1.f34371a;
                if (lx5Var3 != null) {
                    k93Var2.m6065c0(1194803847);
                    lx5Var = lx5Var3;
                    c0769up2 = c0769up4;
                    c0769up = c0769up3;
                    f = 1.0f;
                    vv6.m11118d(lx5Var, null, e72.m2813g(jo7.m5819z(ob8.m7958b(ob8.m7962f(lb5Var, 1.0f), 1.0f), 0.18f, 1.0f, true), 44.0f, 44.0f, null), null, c0769up2, 0.5f, jc1Var, k93Var2, 1794104, 8);
                    k93Var2.m6090p(false);
                } else {
                    lx5Var = lx5Var3;
                    c0769up = c0769up3;
                    f = 1.0f;
                    c0769up2 = c0769up4;
                    k93Var2.m6065c0(1195375115);
                    k93Var2.m6090p(false);
                }
                if (!zIsEmpty || lx5Var == null) {
                    z2 = false;
                    z3 = true;
                    k93Var2.m6065c0(1196084395);
                    k93Var2.m6090p(false);
                } else {
                    k93Var2.m6065c0(1195471804);
                    z3 = true;
                    vv6.m11118d(lx5Var, null, jo7.m5819z(ob8.m7958b(ob8.m7962f(lb5Var, f), f), 0.17f, 0.42f, true), null, c0769up2, 0.9f, jc1Var, k93Var2, 1794104, 8);
                    z2 = false;
                    k93Var2.m6090p(false);
                }
                ob5 ob5VarM7958b = ob8.m7958b(ob8.m7962f(lb5Var, f), f);
                Object objM6051Q8 = k93Var2.m6051Q();
                C0769up c0769up5 = c0769up;
                if (objM6051Q8 == c0769up5) {
                    objM6051Q8 = new z59((byte) 8);
                    k93Var2.m6083l0(objM6051Q8);
                }
                ob5 ob5VarM12788B = z14.m12788B(ob5VarM7958b, (y73) objM6051Q8);
                boolean zM6070f6 = k93Var2.m6070f(ef5Var);
                Object objM6051Q9 = k93Var2.m6051Q();
                if (zM6070f6 || objM6051Q9 == c0769up5) {
                    objM6051Q9 = new h19(ef5Var, (byte) 10);
                    k93Var2.m6083l0(objM6051Q9);
                }
                y73 y73Var = (y73) objM6051Q9;
                boolean zM6070f7 = k93Var2.m6070f(ef5Var) | k93Var2.m6070f(ef5Var2);
                Object objM6051Q10 = k93Var2.m6051Q();
                if (zM6070f7 || objM6051Q10 == c0769up5) {
                    objM6051Q10 = new p50(ef5Var, ef5Var2, (byte) 7);
                    k93Var2.m6083l0(objM6051Q10);
                }
                z = z3;
                l14.m6457d(br3Var, null, ob5VarM12788B, y73Var, (y73) objM6051Q10, null, c0769up2, 0.0f, null, 0, false, null, k93Var, 12583344, 0, 8008);
                k93Var2 = k93Var;
                k93Var2.m6090p(z2);
            } else {
                z = true;
                k93Var2.m6065c0(1196599243);
                k93Var2.m6090p(false);
            }
            k93Var2.m6090p(z);
        } else {
            k93Var2.m6056W();
        }
        hj7 hj7VarM6095u = k93Var2.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new vs5(str, ob5Var, i, (byte) 7);
        }
    }
}

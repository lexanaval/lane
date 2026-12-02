package p000;

import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class op2 {

    /* JADX INFO: renamed from: a */
    public static final l99 f26034a = new l99(C0660rr.f31036s, C0660rr.f31037t);

    /* JADX INFO: renamed from: b */
    public static final tf8 f26035b = x11.m11775L(0.0f, 400.0f, null, 5);

    /* JADX INFO: renamed from: c */
    public static final tf8 f26036c = x11.m11775L(0.0f, 400.0f, null, 5);

    /* JADX INFO: renamed from: d */
    public static final tf8 f26037d;

    /* JADX INFO: renamed from: e */
    public static final tf8 f26038e;

    static {
        Map map = uk9.f35825a;
        f26037d = x11.m11775L(0.0f, 400.0f, new p04(4294967297L), 1);
        f26038e = x11.m11775L(0.0f, 400.0f, new x04(4294967297L), 1);
    }

    /* JADX INFO: renamed from: a */
    public static final void m8096a(b89 b89Var, w73 w73Var, k93 k93Var, int i) {
        int i2;
        k93Var.m6067d0(-1186853286);
        if ((i & 6) == 0) {
            i2 = (k93Var.m6070f(b89Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= k93Var.m6074h(w73Var) ? 32 : 16;
        }
        if (k93Var.m6053T(i2 & 1, (i2 & 19) != 18)) {
            ky5 ky5Var = b89Var.f2278e;
            ky5 ky5Var2 = b89Var.f2277d;
            boolean z = ky5Var.getValue() != null;
            if (z14.m12812k(b89Var.f2274a.mo5295h1(), ky5Var2.getValue()) && !z) {
                w73Var.mo240b();
            }
            Object objM6051Q = k93Var.m6051Q();
            C0769up c0769up = ti1.f33974a;
            Object obj = objM6051Q;
            if (objM6051Q == c0769up) {
                boolean[] zArr = {z};
                k93Var.m6083l0(zArr);
                obj = zArr;
            }
            boolean[] zArr2 = (boolean[]) obj;
            Object objM6051Q2 = k93Var.m6051Q();
            if (objM6051Q2 == c0769up) {
                objM6051Q2 = new Object[1];
                k93Var.m6083l0(objM6051Q2);
            }
            Object[] objArr = (Object[]) objM6051Q2;
            if (!z14.m12812k(objArr[0], ky5Var2.getValue())) {
                if (!z && !zArr2[0]) {
                    w73Var.mo240b();
                }
                objArr[0] = ky5Var2.getValue();
            }
            zArr2[0] = z;
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new hp2(b89Var, w73Var, i);
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x028a  */
    /* JADX WARN: Code duplicated, block: B:102:0x02a6  */
    /* JADX WARN: Code duplicated, block: B:107:0x02e7  */
    /* JADX WARN: Code duplicated, block: B:111:0x030d  */
    /* JADX WARN: Code duplicated, block: B:115:0x0332  */
    /* JADX WARN: Code duplicated, block: B:47:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:49:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:51:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:53:0x0113  */
    /* JADX WARN: Code duplicated, block: B:55:0x0124  */
    /* JADX WARN: Code duplicated, block: B:57:0x0132  */
    /* JADX WARN: Code duplicated, block: B:59:0x014e  */
    /* JADX WARN: Code duplicated, block: B:61:0x015c  */
    /* JADX WARN: Code duplicated, block: B:63:0x0168  */
    /* JADX WARN: Code duplicated, block: B:65:0x0186  */
    /* JADX WARN: Code duplicated, block: B:68:0x019a  */
    /* JADX WARN: Code duplicated, block: B:70:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:72:0x01de  */
    /* JADX WARN: Code duplicated, block: B:80:0x0203  */
    /* JADX WARN: Code duplicated, block: B:89:0x0217  */
    /* JADX WARN: Code duplicated, block: B:91:0x0223  */
    /* JADX WARN: Code duplicated, block: B:93:0x0243  */
    /* JADX WARN: Code duplicated, block: B:95:0x0255  */
    /* JADX WARN: Code duplicated, block: B:97:0x0261  */
    /* JADX WARN: Code duplicated, block: B:99:0x027c  */
    /* JADX INFO: renamed from: b */
    public static final ob5 m8097b(b89 b89Var, tp2 tp2Var, ks2 ks2Var, g88 g88Var, String str, k93 k93Var, int i, int i2) {
        tp2 tp2VarM8106k;
        ks2 ks2VarM8107l;
        boolean z;
        boolean z2;
        boolean z3;
        a89 a89Var;
        u79 u79Var;
        u79 u79Var2;
        u79 u79Var3;
        boolean z4;
        ir7 ir7Var;
        lb5 lb5Var;
        tp2 tp2Var2;
        lb5 lb5Var2;
        g88 g88Var2;
        ks2 ks2Var2;
        k93 k93Var2;
        ob5 ti9Var;
        l99 l99Var;
        boolean z5;
        k93 k93Var3;
        l99 l99Var2;
        u79 u79VarM6467o;
        boolean z6;
        u79 u79VarM6467o2;
        b89 b89Var2;
        k93 k93Var4;
        u79 u79Var4;
        u79 u79VarM6467o3;
        boolean zM6074h;
        Object objM6051Q;
        k93 k93Var5;
        tp2 tp2Var3;
        ks2 ks2Var3;
        g88 g88Var3;
        boolean zM6074h2;
        Object objM6051Q2;
        boolean zM6072g;
        Object objM6051Q3;
        Object objM6051Q4;
        Object objM6051Q5;
        Object objM6051Q6;
        Object objM6051Q7;
        Object objM6051Q8;
        Object objM6051Q9;
        l99 l99Var3 = kg3.f17827H;
        byte b = 1;
        boolean z7 = (i2 & 4) != 0;
        Object objM6051Q10 = k93Var.m6051Q();
        C0769up c0769up = ti1.f33974a;
        if (objM6051Q10 == c0769up) {
            objM6051Q10 = c32.f3602l;
            k93Var.m6083l0(objM6051Q10);
        }
        w73 w73Var = (w73) objM6051Q10;
        g88 g88Var4 = (i2 & 16) != 0 ? null : g88Var;
        if (z7) {
            k93Var.m6065c0(-1491184033);
            tp2VarM8106k = m8106k(b89Var, tp2Var, k93Var, 0);
            k93Var.m6090p(false);
            k93Var.m6065c0(-1491181156);
            ks2VarM8107l = m8107l(b89Var, ks2Var, k93Var, 0);
        } else {
            tp2VarM8106k = tp2Var;
            ks2VarM8107l = ks2Var;
            k93Var.m6065c0(-1491182875);
            k93Var.m6090p(false);
            k93Var.m6065c0(-1491180092);
        }
        k93Var.m6090p(false);
        tp2 tp2Var4 = tp2VarM8106k;
        ks2 ks2Var4 = ks2VarM8107l;
        if (g88Var4 == null) {
            k93Var.m6065c0(-968938819);
            boolean zM6070f = k93Var.m6070f(b89Var);
            Object objM6051Q11 = k93Var.m6051Q();
            if (zM6070f || objM6051Q11 == c0769up) {
                objM6051Q11 = new g88();
                k93Var.m6083l0(objM6051Q11);
            }
            g88Var4 = (g88) objM6051Q11;
        } else {
            k93Var.m6065c0(-31257052);
        }
        k93Var.m6090p(false);
        g88 g88Var5 = g88Var4;
        g88Var5.m3972c(b89Var.f2278e.getValue() != null);
        boolean zM6074h3 = k93Var.m6074h(g88Var5);
        Object objM6051Q12 = k93Var.m6051Q();
        if (zM6074h3 || objM6051Q12 == c0769up) {
            objM6051Q12 = new lp2(g88Var5, b);
            k93Var.m6083l0(objM6051Q12);
        }
        m8096a(b89Var, (w73) objM6051Q12, k93Var, 0);
        a89 a89Var2 = tp2Var4.f34483a;
        a89 a89Var3 = ks2Var4.f18531a;
        a89 a89Var4 = ks2Var4.f18531a;
        boolean zM10669a = ua9.m10669a(g88Var5.f10716e, bc1.f2454h);
        if (a89Var2.f370b == null && a89Var4.f370b == null) {
            z = true;
            if (p04.m8246b(g88Var5.f10720i, 0L)) {
                z2 = false;
            }
            if (a89Var2.f371c == null || a89Var4.f371c != null) {
                z3 = z;
            } else {
                z3 = false;
            }
            if (z2) {
                k93Var.m6065c0(1018653691);
                objM6051Q9 = k93Var.m6051Q();
                if (objM6051Q9 == c0769up) {
                    objM6051Q9 = str.concat(" slide");
                    k93Var.m6083l0(objM6051Q9);
                }
                a89Var = a89Var4;
                u79 u79VarM6467o4 = l14.m6467o(b89Var, l99Var3, (String) objM6051Q9, k93Var, 384, 0);
                k93Var.m6090p(false);
                u79Var = u79VarM6467o4;
            } else {
                a89Var = a89Var4;
                k93Var.m6065c0(1018759494);
                k93Var.m6090p(false);
                u79Var = null;
            }
            if (z3) {
                k93Var.m6065c0(1018851285);
                l99 l99Var4 = kg3.f17828I;
                objM6051Q8 = k93Var.m6051Q();
                if (objM6051Q8 == c0769up) {
                    objM6051Q8 = str.concat(" shrink/expand");
                    k93Var.m6083l0(objM6051Q8);
                }
                u79 u79VarM6467o5 = l14.m6467o(b89Var, l99Var4, (String) objM6051Q8, k93Var, 384, 0);
                k93Var.m6090p(false);
                u79Var2 = u79VarM6467o5;
            } else {
                k93Var.m6065c0(1018962109);
                k93Var.m6090p(false);
                u79Var2 = null;
            }
            if (z3) {
                k93Var.m6065c0(1019035735);
                objM6051Q7 = k93Var.m6051Q();
                if (objM6051Q7 == c0769up) {
                    objM6051Q7 = str.concat(" InterruptionHandlingOffset");
                    k93Var.m6083l0(objM6051Q7);
                }
                u79 u79VarM6467o6 = l14.m6467o(b89Var, l99Var3, (String) objM6051Q7, k93Var, 384, 0);
                k93Var.m6090p(false);
                u79Var3 = u79VarM6467o6;
            } else {
                k93Var.m6065c0(1019206141);
                k93Var.m6090p(false);
                u79Var3 = null;
            }
            z4 = !z3;
            ir7Var = sc1.f32081e;
            lb5Var = lb5.f19503i;
            if (zM10669a) {
                tp2Var2 = tp2Var4;
                lb5Var2 = lb5Var;
                g88Var2 = g88Var5;
                ks2Var2 = ks2Var4;
                k93Var2 = k93Var;
                k93Var2.m6065c0(1020031362);
                k93Var2.m6090p(false);
                ti9Var = lb5Var2;
            } else {
                k93Var.m6065c0(1019733235);
                l99 l99Var5 = new l99(C0660rr.f31034q, new C0808vr(ir7Var, (byte) 2));
                objM6051Q6 = k93Var.m6051Q();
                if (objM6051Q6 == c0769up) {
                    objM6051Q6 = str.concat(" veil");
                    k93Var.m6083l0(objM6051Q6);
                }
                lb5Var2 = lb5Var;
                k93Var2 = k93Var;
                ti9Var = new ti9(b89Var, l14.m6467o(b89Var, l99Var5, (String) objM6051Q6, k93Var, 384, 0), tp2Var4, ks2Var4, g88Var5);
                ks2Var2 = ks2Var4;
                g88Var2 = g88Var5;
                tp2Var2 = tp2Var4;
                k93Var2.m6090p(false);
            }
            l99Var = kg3.f17821B;
            if (a89Var2.f369a != null && a89Var.f369a == null && g88Var2.f10717f == 1.0f) {
                z5 = false;
            } else {
                z5 = z;
            }
            if (a89Var2.f372d == null && a89Var.f372d == null && g88Var2.f10718g == 1.0f) {
                z = false;
            }
            if (z5) {
                k93Var2.m6065c0(-1511865571);
                objM6051Q5 = k93Var2.m6051Q();
                if (objM6051Q5 == c0769up) {
                    objM6051Q5 = str.concat(" alpha");
                    k93Var2.m6083l0(objM6051Q5);
                }
                String str2 = (String) objM6051Q5;
                l99Var2 = l99Var;
                k93Var3 = k93Var2;
                u79VarM6467o = l14.m6467o(b89Var, l99Var2, str2, k93Var3, 384, 0);
                k93Var3.m6090p(false);
            } else {
                k93Var3 = k93Var2;
                l99Var2 = l99Var;
                k93Var3.m6065c0(-1511696126);
                k93Var3.m6090p(false);
                u79VarM6467o = null;
            }
            if (z) {
                k93Var3.m6065c0(-1511628483);
                objM6051Q4 = k93Var3.m6051Q();
                if (objM6051Q4 == c0769up) {
                    objM6051Q4 = str.concat(" scale");
                    k93Var3.m6083l0(objM6051Q4);
                }
                u79VarM6467o2 = l14.m6467o(b89Var, l99Var2, (String) objM6051Q4, k93Var3, 384, 0);
                z6 = false;
                k93Var3.m6090p(false);
            } else {
                z6 = false;
                k93Var3.m6065c0(-1511459038);
                k93Var3.m6090p(false);
                u79VarM6467o2 = null;
            }
            if (z) {
                k93Var3.m6065c0(-1511381382);
                u79Var4 = u79VarM6467o2;
                b89Var2 = b89Var;
                u79VarM6467o3 = l14.m6467o(b89Var2, f26034a, "TransformOriginInterruptionHandling", k93Var3, 384, 0);
                k93Var4 = k93Var3;
                k93Var4.m6090p(z6);
            } else {
                b89Var2 = b89Var;
                k93Var4 = k93Var3;
                u79Var4 = u79VarM6467o2;
                k93Var4.m6065c0(-1511209054);
                k93Var4.m6090p(z6);
                u79VarM6467o3 = null;
            }
            zM6074h = k93Var4.m6074h(u79VarM6467o) | k93Var4.m6070f(tp2Var2) | k93Var4.m6070f(ks2Var2) | k93Var4.m6074h(g88Var2) | k93Var4.m6074h(u79Var4) | k93Var4.m6070f(b89Var2) | k93Var4.m6074h(u79VarM6467o3);
            objM6051Q = k93Var4.m6051Q();
            if (!zM6074h || objM6051Q == c0769up) {
                g88 g88Var6 = g88Var2;
                k93Var5 = k93Var4;
                tp2Var3 = tp2Var2;
                ks2Var3 = ks2Var2;
                gp2 gp2Var = new gp2(u79VarM6467o, g88Var6, u79Var4, b89Var, tp2Var3, ks2Var3, u79VarM6467o3);
                g88Var3 = g88Var6;
                k93Var5.m6083l0(gp2Var);
                objM6051Q = gp2Var;
            } else {
                tp2Var3 = tp2Var2;
                g88Var3 = g88Var2;
                ks2Var3 = ks2Var2;
                k93Var5 = k93Var4;
            }
            gp2 gp2Var2 = (gp2) objM6051Q;
            db7 db7Var = d32.f5424a;
            zM6074h2 = k93Var5.m6074h(g88Var3);
            objM6051Q2 = k93Var5.m6051Q();
            if (zM6074h2 || objM6051Q2 == c0769up) {
                objM6051Q2 = new lp2(g88Var3, (byte) 0);
                k93Var5.m6083l0(objM6051Q2);
            }
            ob5 ob5VarMo6714D = new rb5((w73) objM6051Q2).mo6714D(lb5Var2);
            zM6072g = k93Var5.m6072g(z4) | k93Var5.m6070f(w73Var);
            objM6051Q3 = k93Var5.m6051Q();
            if (zM6072g || objM6051Q3 == c0769up) {
                objM6051Q3 = new mp2(z4, w73Var);
                k93Var5.m6083l0(objM6051Q3);
            }
            return ob5VarMo6714D.mo6714D(z14.m12788B(lb5Var2, (y73) objM6051Q3)).mo6714D(new fp2(b89Var, u79Var2, u79Var3, u79Var, tp2Var3, ks2Var3, g88Var3, w73Var, gp2Var2)).mo6714D(ti9Var);
        }
        z = true;
        z2 = z;
        if (a89Var2.f371c == null) {
            z3 = z;
        } else {
            z3 = z;
        }
        if (z2) {
            k93Var.m6065c0(1018653691);
            objM6051Q9 = k93Var.m6051Q();
            if (objM6051Q9 == c0769up) {
                objM6051Q9 = str.concat(" slide");
                k93Var.m6083l0(objM6051Q9);
            }
            a89Var = a89Var4;
            u79 u79VarM6467o7 = l14.m6467o(b89Var, l99Var3, (String) objM6051Q9, k93Var, 384, 0);
            k93Var.m6090p(false);
            u79Var = u79VarM6467o7;
        } else {
            a89Var = a89Var4;
            k93Var.m6065c0(1018759494);
            k93Var.m6090p(false);
            u79Var = null;
        }
        if (z3) {
            k93Var.m6065c0(1018851285);
            l99 l99Var6 = kg3.f17828I;
            objM6051Q8 = k93Var.m6051Q();
            if (objM6051Q8 == c0769up) {
                objM6051Q8 = str.concat(" shrink/expand");
                k93Var.m6083l0(objM6051Q8);
            }
            u79 u79VarM6467o8 = l14.m6467o(b89Var, l99Var6, (String) objM6051Q8, k93Var, 384, 0);
            k93Var.m6090p(false);
            u79Var2 = u79VarM6467o8;
        } else {
            k93Var.m6065c0(1018962109);
            k93Var.m6090p(false);
            u79Var2 = null;
        }
        if (z3) {
            k93Var.m6065c0(1019035735);
            objM6051Q7 = k93Var.m6051Q();
            if (objM6051Q7 == c0769up) {
                objM6051Q7 = str.concat(" InterruptionHandlingOffset");
                k93Var.m6083l0(objM6051Q7);
            }
            u79 u79VarM6467o9 = l14.m6467o(b89Var, l99Var3, (String) objM6051Q7, k93Var, 384, 0);
            k93Var.m6090p(false);
            u79Var3 = u79VarM6467o9;
        } else {
            k93Var.m6065c0(1019206141);
            k93Var.m6090p(false);
            u79Var3 = null;
        }
        z4 = !z3;
        ir7Var = sc1.f32081e;
        lb5Var = lb5.f19503i;
        if (zM10669a) {
            k93Var.m6065c0(1019733235);
            l99 l99Var7 = new l99(C0660rr.f31034q, new C0808vr(ir7Var, (byte) 2));
            objM6051Q6 = k93Var.m6051Q();
            if (objM6051Q6 == c0769up) {
                objM6051Q6 = str.concat(" veil");
                k93Var.m6083l0(objM6051Q6);
            }
            lb5Var2 = lb5Var;
            k93Var2 = k93Var;
            ti9Var = new ti9(b89Var, l14.m6467o(b89Var, l99Var7, (String) objM6051Q6, k93Var, 384, 0), tp2Var4, ks2Var4, g88Var5);
            ks2Var2 = ks2Var4;
            g88Var2 = g88Var5;
            tp2Var2 = tp2Var4;
            k93Var2.m6090p(false);
        } else {
            tp2Var2 = tp2Var4;
            lb5Var2 = lb5Var;
            g88Var2 = g88Var5;
            ks2Var2 = ks2Var4;
            k93Var2 = k93Var;
            k93Var2.m6065c0(1020031362);
            k93Var2.m6090p(false);
            ti9Var = lb5Var2;
        }
        l99Var = kg3.f17821B;
        if (a89Var2.f369a != null) {
            z5 = z;
        } else {
            z5 = z;
        }
        if (a89Var2.f372d == null) {
            z = false;
        }
        if (z5) {
            k93Var2.m6065c0(-1511865571);
            objM6051Q5 = k93Var2.m6051Q();
            if (objM6051Q5 == c0769up) {
                objM6051Q5 = str.concat(" alpha");
                k93Var2.m6083l0(objM6051Q5);
            }
            String str3 = (String) objM6051Q5;
            l99Var2 = l99Var;
            k93Var3 = k93Var2;
            u79VarM6467o = l14.m6467o(b89Var, l99Var2, str3, k93Var3, 384, 0);
            k93Var3.m6090p(false);
        } else {
            k93Var3 = k93Var2;
            l99Var2 = l99Var;
            k93Var3.m6065c0(-1511696126);
            k93Var3.m6090p(false);
            u79VarM6467o = null;
        }
        if (z) {
            k93Var3.m6065c0(-1511628483);
            objM6051Q4 = k93Var3.m6051Q();
            if (objM6051Q4 == c0769up) {
                objM6051Q4 = str.concat(" scale");
                k93Var3.m6083l0(objM6051Q4);
            }
            u79VarM6467o2 = l14.m6467o(b89Var, l99Var2, (String) objM6051Q4, k93Var3, 384, 0);
            z6 = false;
            k93Var3.m6090p(false);
        } else {
            z6 = false;
            k93Var3.m6065c0(-1511459038);
            k93Var3.m6090p(false);
            u79VarM6467o2 = null;
        }
        if (z) {
            k93Var3.m6065c0(-1511381382);
            u79Var4 = u79VarM6467o2;
            b89Var2 = b89Var;
            u79VarM6467o3 = l14.m6467o(b89Var2, f26034a, "TransformOriginInterruptionHandling", k93Var3, 384, 0);
            k93Var4 = k93Var3;
            k93Var4.m6090p(z6);
        } else {
            b89Var2 = b89Var;
            k93Var4 = k93Var3;
            u79Var4 = u79VarM6467o2;
            k93Var4.m6065c0(-1511209054);
            k93Var4.m6090p(z6);
            u79VarM6467o3 = null;
        }
        zM6074h = k93Var4.m6074h(u79VarM6467o) | k93Var4.m6070f(tp2Var2) | k93Var4.m6070f(ks2Var2) | k93Var4.m6074h(g88Var2) | k93Var4.m6074h(u79Var4) | k93Var4.m6070f(b89Var2) | k93Var4.m6074h(u79VarM6467o3);
        objM6051Q = k93Var4.m6051Q();
        if (zM6074h) {
            g88 g88Var7 = g88Var2;
            k93Var5 = k93Var4;
            tp2Var3 = tp2Var2;
            ks2Var3 = ks2Var2;
            gp2 gp2Var3 = new gp2(u79VarM6467o, g88Var7, u79Var4, b89Var, tp2Var3, ks2Var3, u79VarM6467o3);
            g88Var3 = g88Var7;
            k93Var5.m6083l0(gp2Var3);
            objM6051Q = gp2Var3;
        } else {
            g88 g88Var8 = g88Var2;
            k93Var5 = k93Var4;
            tp2Var3 = tp2Var2;
            ks2Var3 = ks2Var2;
            gp2 gp2Var4 = new gp2(u79VarM6467o, g88Var8, u79Var4, b89Var, tp2Var3, ks2Var3, u79VarM6467o3);
            g88Var3 = g88Var8;
            k93Var5.m6083l0(gp2Var4);
            objM6051Q = gp2Var4;
        }
        gp2 gp2Var5 = (gp2) objM6051Q;
        db7 db7Var2 = d32.f5424a;
        zM6074h2 = k93Var5.m6074h(g88Var3);
        objM6051Q2 = k93Var5.m6051Q();
        if (zM6074h2) {
            objM6051Q2 = new lp2(g88Var3, (byte) 0);
            k93Var5.m6083l0(objM6051Q2);
        } else {
            objM6051Q2 = new lp2(g88Var3, (byte) 0);
            k93Var5.m6083l0(objM6051Q2);
        }
        ob5 ob5VarMo6714D2 = new rb5((w73) objM6051Q2).mo6714D(lb5Var2);
        zM6072g = k93Var5.m6072g(z4) | k93Var5.m6070f(w73Var);
        objM6051Q3 = k93Var5.m6051Q();
        if (zM6072g) {
            objM6051Q3 = new mp2(z4, w73Var);
            k93Var5.m6083l0(objM6051Q3);
        } else {
            objM6051Q3 = new mp2(z4, w73Var);
            k93Var5.m6083l0(objM6051Q3);
        }
        return ob5VarMo6714D2.mo6714D(z14.m12788B(lb5Var2, (y73) objM6051Q3)).mo6714D(new fp2(b89Var, u79Var2, u79Var3, u79Var, tp2Var3, ks2Var3, g88Var3, w73Var, gp2Var5)).mo6714D(ti9Var);
    }

    /* JADX INFO: renamed from: c */
    public static final tp2 m8098c(mx0 mx0Var, ev2 ev2Var, y73 y73Var) {
        return new tp2(new a89((zs2) null, (sb8) null, new r71(mx0Var, ev2Var, y73Var), (ex7) null, (LinkedHashMap) null, 123));
    }

    /* JADX INFO: renamed from: d */
    public static tp2 m8099d(k99 k99Var, int i) {
        ev2 ev2VarM11775L = k99Var;
        if ((i & 1) != 0) {
            ev2VarM11775L = x11.m11775L(0.0f, 400.0f, null, 5);
        }
        return new tp2(new a89(new zs2(0.0f, ev2VarM11775L), (sb8) null, (r71) null, (ex7) null, (LinkedHashMap) null, 126));
    }

    /* JADX INFO: renamed from: e */
    public static ks2 m8100e(k99 k99Var, int i) {
        ev2 ev2VarM11775L = k99Var;
        if ((i & 1) != 0) {
            ev2VarM11775L = x11.m11775L(0.0f, 400.0f, null, 5);
        }
        return new ks2(new a89(new zs2(0.0f, ev2VarM11775L), (sb8) null, (r71) null, (ex7) null, (LinkedHashMap) null, 126));
    }

    /* JADX INFO: renamed from: f */
    public static final ks2 m8101f(mx0 mx0Var, ev2 ev2Var, y73 y73Var) {
        return new ks2(new a89((zs2) null, (sb8) null, new r71(mx0Var, ev2Var, y73Var), (ex7) null, (LinkedHashMap) null, 123));
    }

    /* JADX INFO: renamed from: g */
    public static final tp2 m8102g(k99 k99Var, y73 y73Var) {
        return new tp2(new a89((zs2) null, new sb8(k99Var, new np2(y73Var, (byte) 0)), (r71) null, (ex7) null, (LinkedHashMap) null, 125));
    }

    /* JADX INFO: renamed from: h */
    public static final tp2 m8103h(ev2 ev2Var, y73 y73Var) {
        return new tp2(new a89((zs2) null, new sb8(ev2Var, new np2(y73Var, (byte) 1)), (r71) null, (ex7) null, (LinkedHashMap) null, 125));
    }

    /* JADX INFO: renamed from: i */
    public static final ks2 m8104i(k99 k99Var, y73 y73Var) {
        return new ks2(new a89((zs2) null, new sb8(k99Var, new np2(y73Var, (byte) 2)), (r71) null, (ex7) null, (LinkedHashMap) null, 125));
    }

    /* JADX INFO: renamed from: j */
    public static final ks2 m8105j(k99 k99Var, y73 y73Var) {
        return new ks2(new a89((zs2) null, new sb8(k99Var, new np2(y73Var, (byte) 3)), (r71) null, (ex7) null, (LinkedHashMap) null, 125));
    }

    /* JADX INFO: renamed from: k */
    public static final tp2 m8106k(b89 b89Var, tp2 tp2Var, k93 k93Var, int i) {
        boolean z = (((i & 14) ^ 6) > 4 && k93Var.m6070f(b89Var)) || (i & 6) == 4;
        Object objM6051Q = k93Var.m6051Q();
        if (z || objM6051Q == ti1.f33974a) {
            objM6051Q = i15.m4847q(tp2Var);
            k93Var.m6083l0(objM6051Q);
        }
        ef5 ef5Var = (ef5) objM6051Q;
        iv0 iv0Var = b89Var.f2274a;
        ky5 ky5Var = b89Var.f2277d;
        if (iv0Var.mo5295h1() == ky5Var.getValue() && b89Var.f2274a.mo5295h1() == ep2.f8160j) {
            if (b89Var.m963h()) {
                ef5Var.setValue(tp2Var);
            } else {
                ef5Var.setValue(tp2.f34482b);
            }
        } else if (ky5Var.getValue() != ep2.f8161k) {
            ef5Var.setValue(((tp2) ef5Var.getValue()).m10355a(tp2Var));
        }
        return (tp2) ef5Var.getValue();
    }

    /* JADX INFO: renamed from: l */
    public static final ks2 m8107l(b89 b89Var, ks2 ks2Var, k93 k93Var, int i) {
        sb8 sb8Var;
        boolean z = (((i & 14) ^ 6) > 4 && k93Var.m6070f(b89Var)) || (i & 6) == 4;
        Object objM6051Q = k93Var.m6051Q();
        C0769up c0769up = ti1.f33974a;
        if (z || objM6051Q == c0769up) {
            objM6051Q = i15.m4847q(ks2Var);
            k93Var.m6083l0(objM6051Q);
        }
        ef5 ef5Var = (ef5) objM6051Q;
        iv0 iv0Var = b89Var.f2274a;
        ky5 ky5Var = b89Var.f2277d;
        Object objMo5295h1 = iv0Var.mo5295h1();
        Object value = ky5Var.getValue();
        ep2 ep2Var = ep2.f8160j;
        if (objMo5295h1 == value && b89Var.f2274a.mo5295h1() == ep2Var) {
            k93Var.m6065c0(-505142498);
            k93Var.m6090p(false);
            if (b89Var.m963h()) {
                ef5Var.setValue(ks2Var);
            } else {
                ef5Var.setValue(ks2.f18529b);
            }
        } else if (ky5Var.getValue() != ep2Var) {
            k93Var.m6065c0(-504838512);
            zs2 zs2Var = ((ks2) ef5Var.getValue()).f18531a.f369a;
            r71 r71Var = null;
            zs2 zs2Var2 = zs2Var != null ? new zs2(1.0f, zs2Var.f43856b) : null;
            ex7 ex7Var = ((ks2) ef5Var.getValue()).f18531a.f372d;
            ex7 ex7Var2 = ex7Var != null ? new ex7(1.0f, ex7Var.f8574b, ex7Var.f8575c) : null;
            sb8 sb8Var2 = ((ks2) ef5Var.getValue()).f18531a.f370b;
            if (sb8Var2 == null) {
                k93Var.m6065c0(-504119809);
                k93Var.m6090p(false);
                sb8Var = null;
            } else {
                k93Var.m6065c0(-708998590);
                Object objM6051Q2 = k93Var.m6051Q();
                if (objM6051Q2 == c0769up) {
                    objM6051Q2 = C0660rr.f31039v;
                    k93Var.m6083l0(objM6051Q2);
                }
                sb8 sb8Var3 = new sb8(sb8Var2.f32063b, (y73) objM6051Q2);
                k93Var.m6090p(false);
                sb8Var = sb8Var3;
            }
            r71 r71Var2 = ((ks2) ef5Var.getValue()).f18531a.f371c;
            if (r71Var2 == null) {
                k93Var.m6065c0(-504024174);
            } else {
                k93Var.m6065c0(-708995505);
                Object objM6051Q3 = k93Var.m6051Q();
                if (objM6051Q3 == c0769up) {
                    objM6051Q3 = C0660rr.f31040w;
                    k93Var.m6083l0(objM6051Q3);
                }
                r71Var = new r71(r71Var2.f30069a, r71Var2.f30071c, (y73) objM6051Q3);
            }
            k93Var.m6090p(false);
            r71 r71Var3 = r71Var;
            a89 a89Var = ((ks2) ef5Var.getValue()).f18531a;
            ef5Var.setValue(new ks2(new a89(zs2Var2, sb8Var, r71Var3, ex7Var2, (LinkedHashMap) null, 96)).m6384a(ks2Var));
            k93Var.m6090p(false);
        } else {
            k93Var.m6065c0(-503833306);
            k93Var.m6090p(false);
        }
        return (ks2) ef5Var.getValue();
    }
}

package p000;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ht3 {

    /* JADX INFO: renamed from: a */
    public static final long f13303a = jo7.m5801h(4282729797L);

    /* JADX INFO: renamed from: a */
    public static final void m4706a(it3 it3Var, jg8 jg8Var, k93 k93Var, int i) {
        pr3 pr3VarM12826z;
        k93Var.m6067d0(2028069774);
        int i2 = (k93Var.m6066d(it3Var.ordinal()) ? 4 : 2) | i | (k93Var.m6070f(jg8Var) ? 32 : 16);
        if (k93Var.m6053T(i2 & 1, (i2 & 19) != 18)) {
            int iOrdinal = it3Var.ordinal();
            if (iOrdinal == 0) {
                pr3VarM12826z = z14.m12826z();
            } else {
                if (iOrdinal != 1 && iOrdinal != 2) {
                    fr2.m3615n();
                    return;
                }
                pr3VarM12826z = tt4.m10399y();
            }
            ji9 ji9VarM12262B = xo4.m12262B(pr3VarM12826z, k93Var);
            ob5 ob5VarM7970n = ob8.m7970n(lb5.f19503i, 24.0f);
            boolean zM6074h = k93Var.m6074h(ji9VarM12262B) | ((i2 & 112) == 32);
            Object objM6051Q = k93Var.m6051Q();
            if (zM6074h || objM6051Q == ti1.f33974a) {
                objM6051Q = new sa3(ji9VarM12262B, jg8Var, (byte) 9);
                k93Var.m6083l0(objM6051Q);
            }
            z14.m12803a(ob5VarM7970n, (y73) objM6051Q, k93Var, 6);
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new C0090cd(it3Var, jg8Var, i, (byte) 28);
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m4707b(final it3 it3Var, final long j, final boolean z, final boolean z2, final w73 w73Var, k93 k93Var, final int i) {
        String strM2880a;
        String strM2880a2;
        long jM5801h;
        jg8 jg8Var;
        int i2;
        boolean z3;
        ob5 ob5VarM2498q;
        k93 k93Var2 = k93Var;
        k93Var2.m6067d0(-1397402720);
        int i3 = i | (k93Var2.m6066d(it3Var.ordinal()) ? 4 : 2) | (k93Var2.m6068e(j) ? 32 : 16) | (k93Var2.m6072g(z) ? 256 : 128) | (k93Var2.m6072g(z2) ? 2048 : 1024) | (k93Var2.m6074h(w73Var) ? 16384 : 8192);
        if (k93Var2.m6053T(i3 & 1, (i3 & 9363) != 9362)) {
            int iOrdinal = it3Var.ordinal();
            if (iOrdinal == 0) {
                k93Var2.m6065c0(1420757131);
                strM2880a = ec4.m2880a((dl8) bk8.f2822I0.getValue(), new Object[0], k93Var2);
                k93Var2.m6090p(false);
            } else if (iOrdinal == 1) {
                k93Var2.m6065c0(1420759751);
                strM2880a = ec4.m2880a((dl8) kk8.f18187g0.getValue(), new Object[0], k93Var2);
                k93Var2.m6090p(false);
            } else {
                if (iOrdinal != 2) {
                    throw tc5.m10163f(1420755553, k93Var2, false);
                }
                k93Var2.m6065c0(1420762181);
                strM2880a = ec4.m2880a((dl8) tk8.f34241J0.getValue(), new Object[0], k93Var2);
                k93Var2.m6090p(false);
            }
            int iOrdinal2 = it3Var.ordinal();
            if (iOrdinal2 == 0) {
                k93Var2.m6065c0(1420766011);
                strM2880a2 = ec4.m2880a((dl8) oj8.f25658j.getValue(), new Object[0], k93Var2);
                k93Var2.m6090p(false);
            } else if (iOrdinal2 == 1) {
                k93Var2.m6065c0(1420769147);
                strM2880a2 = ec4.m2880a((dl8) cj8.f4508z.getValue(), new Object[0], k93Var2);
                k93Var2.m6090p(false);
            } else {
                if (iOrdinal2 != 2) {
                    throw tc5.m10163f(1420764483, k93Var2, false);
                }
                k93Var2.m6065c0(1420772227);
                strM2880a2 = ec4.m2880a((dl8) oj8.f25660k.getValue(), new Object[0], k93Var2);
                k93Var2.m6090p(false);
            }
            String str = strM2880a2;
            boolean z4 = z2 && !z;
            k99 k99VarM11780Q = x11.m11780Q(400, 0, cf2.f4164a, 2);
            long j2 = f13303a;
            jg8 jg8VarM12565a = ya8.m12565a(z4 ? j2 : bc1.f2451e, k99VarM11780Q, "import-" + it3Var + "-title", k93Var2, 0, 8);
            jg8 jg8VarM12565a2 = ya8.m12565a(z4 ? j2 : nv3.f24433a, k99VarM11780Q, "import-" + it3Var + "-subtitle", k93Var, 0, 8);
            if (z) {
                j2 = iv3.f15262a;
            } else if (!z4) {
                j2 = nv3.f24433a;
            }
            jg8 jg8VarM12565a3 = ya8.m12565a(j2, k99VarM11780Q, "import-" + it3Var + "-icon", k93Var, 0, 8);
            if (z) {
                jM5801h = j;
            } else {
                jM5801h = z4 ? jo7.m5801h(4279571733L) : bc1.f2454h;
            }
            jg8 jg8VarM12565a4 = ya8.m12565a(jM5801h, k99VarM11780Q, "import-" + it3Var + "-tile", k93Var, 0, 8);
            lb5 lb5Var = lb5.f19503i;
            ob5 ob5VarM7966j = ob8.m7966j(ob8.m7962f(lb5Var, 1.0f), 64.0f, 0.0f, 2);
            if (w73Var != null) {
                k93Var.m6065c0(1095280368);
                jg8Var = jg8VarM12565a3;
                i2 = 256;
                ob5VarM2498q = ds7.m2498q(lb5Var, false, ec4.m2880a((dl8) ok8.f25790l0.getValue(), new Object[]{strM2880a}, k93Var), new tr7(3), w73Var, 9);
                z3 = false;
                k93Var.m6090p(false);
            } else {
                jg8Var = jg8VarM12565a3;
                i2 = 256;
                z3 = false;
                k93Var.m6065c0(1420810664);
                k93Var.m6090p(false);
                ob5VarM2498q = lb5Var;
            }
            ob5 ob5VarMo6714D = ob5VarM7966j.mo6714D(ob5VarM2498q);
            boolean z5 = (i3 & 896) == i2 ? true : z3;
            Object objM6051Q = k93Var.m6051Q();
            C0769up c0769up = ti1.f33974a;
            if (z5 || objM6051Q == c0769up) {
                objM6051Q = new h20((byte) 9, z);
                k93Var.m6083l0(objM6051Q);
            }
            ob5 ob5VarM2744b = e38.m2744b(ob5VarMo6714D, z3, (y73) objM6051Q);
            cu7 cu7VarM628a = au7.m628a(new C0964zz(14.0f, true, new fr2((byte) 3)), fv7.f10115t, k93Var, 54);
            int iHashCode = Long.hashCode(k93Var.f17470T);
            n16 n16VarM6082l = k93Var.m6082l();
            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var, ob5VarM2744b);
            ni1.f23866d.getClass();
            k93Var.m6071f0();
            boolean z6 = k93Var.f17469S;
            dc4 dc4Var = te4.f33812a0;
            if (z6) {
                k93Var.m6080k(dc4Var);
            } else {
                k93Var.m6089o0();
            }
            qh1 qh1Var = fv7.f10075F;
            tt4.m10372G(qh1Var, k93Var, cu7VarM628a);
            qh1 qh1Var2 = fv7.f10074E;
            tt4.m10372G(qh1Var2, k93Var, n16VarM6082l);
            Integer numValueOf = Integer.valueOf(iHashCode);
            qh1 qh1Var3 = fv7.f10076G;
            tt4.m10372G(qh1Var3, k93Var, numValueOf);
            tt4.m10369D(k93Var);
            qh1 qh1Var4 = fv7.f10073D;
            tt4.m10372G(qh1Var4, k93Var, ob5VarM11941P);
            ob5 ob5VarM7970n = ob8.m7970n(lb5Var, 50.0f);
            boolean zM6070f = k93Var.m6070f(jg8VarM12565a4);
            Object objM6051Q2 = k93Var.m6051Q();
            if (zM6070f || objM6051Q2 == c0769up) {
                objM6051Q2 = new ip0(jg8VarM12565a4, (byte) 12);
                k93Var.m6083l0(objM6051Q2);
            }
            ob5 ob5VarM6765r = ld0.m6765r(ob5VarM7970n, (y73) objM6051Q2);
            s15 s15VarM9036c = qz0.m9036c(fv7.f10109n, false);
            int iHashCode2 = Long.hashCode(k93Var.f17470T);
            n16 n16VarM6082l2 = k93Var.m6082l();
            ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var, ob5VarM6765r);
            k93Var.m6071f0();
            if (k93Var.f17469S) {
                k93Var.m6080k(dc4Var);
            } else {
                k93Var.m6089o0();
            }
            tt4.m10372G(qh1Var, k93Var, s15VarM9036c);
            tt4.m10372G(qh1Var2, k93Var, n16VarM6082l2);
            ml1.m7232t(iHashCode2, k93Var, qh1Var3, k93Var);
            tt4.m10372G(qh1Var4, k93Var, ob5VarM11941P2);
            m4706a(it3Var, jg8Var, k93Var, i3 & 14);
            k93Var.m6090p(true);
            if4 if4Var = new if4(1.0f, true);
            xc1 xc1VarM11457a = wc1.m11457a(new C0964zz(8.0f, true, new fr2((byte) 3)), fv7.f10117v, k93Var, 6);
            int iHashCode3 = Long.hashCode(k93Var.f17470T);
            n16 n16VarM6082l3 = k93Var.m6082l();
            ob5 ob5VarM11941P3 = C0863x8.m11941P(k93Var, if4Var);
            k93Var.m6071f0();
            if (k93Var.f17469S) {
                k93Var.m6080k(dc4Var);
            } else {
                k93Var.m6089o0();
            }
            tt4.m10372G(qh1Var, k93Var, xc1VarM11457a);
            tt4.m10372G(qh1Var2, k93Var, n16VarM6082l3);
            ml1.m7232t(iHashCode3, k93Var, qh1Var3, k93Var);
            tt4.m10372G(qh1Var4, k93Var, ob5VarM11941P3);
            lx8 lx8Var = new lx8(0L, qu4.m8959o(17), null, null, cp4.m1997D(k93Var), 0L, null, null, 0, 0, qu4.m8959o(24), null, 16646109);
            boolean zM6070f2 = k93Var.m6070f(jg8VarM12565a);
            Object objM6051Q3 = k93Var.m6051Q();
            if (zM6070f2 || objM6051Q3 == c0769up) {
                objM6051Q3 = new gt3(jg8VarM12565a, (byte) 0);
                k93Var.m6083l0(objM6051Q3);
            }
            AbstractC0021ak.m333b(strM2880a, null, lx8Var, null, 0, false, 0, 0, (lc1) objM6051Q3, null, k93Var, 0, 762);
            lx8 lx8Var2 = new lx8(0L, qu4.m8959o(13), null, null, cp4.m1997D(k93Var), 0L, null, null, 0, 0, qu4.m8959o(20), null, 16646109);
            boolean zM6070f3 = k93Var.m6070f(jg8VarM12565a2);
            Object objM6051Q4 = k93Var.m6051Q();
            if (zM6070f3 || objM6051Q4 == c0769up) {
                objM6051Q4 = new gt3(jg8VarM12565a2, (byte) 1);
                k93Var.m6083l0(objM6051Q4);
            }
            AbstractC0021ak.m333b(str, null, lx8Var2, null, 0, false, 0, 0, (lc1) objM6051Q4, null, k93Var, 0, 762);
            k93Var2 = k93Var;
            k93Var2.m6090p(true);
            k93Var2.m6090p(true);
        } else {
            k93Var2.m6056W();
        }
        hj7 hj7VarM6095u = k93Var2.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new m83(j, z, z2, w73Var, i) { // from class: et3

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ long f8371j;

                /* JADX INFO: renamed from: k */
                public final /* synthetic */ boolean f8372k;

                /* JADX INFO: renamed from: l */
                public final /* synthetic */ boolean f8373l;

                /* JADX INFO: renamed from: m */
                public final /* synthetic */ w73 f8374m;

                @Override // p000.m83
                /* JADX INFO: renamed from: o */
                public final Object mo5o(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM4828F = i15.m4828F(1);
                    ht3.m4707b(this.f8370i, this.f8371j, this.f8372k, this.f8373l, this.f8374m, (k93) obj, iM4828F);
                    return dc9.f5870a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: c */
    public static final void m4708c(jv3 jv3Var, w73 w73Var, ob5 ob5Var, y73 y73Var, k93 k93Var, int i) {
        ob5 ob5Var2;
        Object next;
        int iOrdinal;
        jv3Var.getClass();
        w73Var.getClass();
        k93Var.m6067d0(-682943585);
        int i2 = i | (k93Var.m6066d(jv3Var.ordinal()) ? 4 : 2) | (k93Var.m6074h(w73Var) ? 32 : 16) | 384 | (k93Var.m6074h(y73Var) ? 2048 : 1024);
        boolean z = false;
        if (k93Var.m6053T(i2 & 1, (i2 & 1171) != 1170)) {
            boolean z2 = jv3Var == jv3.TELEGRAM;
            int i3 = i2 & 14;
            boolean z3 = i3 == 4;
            Object objM6051Q = k93Var.m6051Q();
            C0769up c0769up = ti1.f33974a;
            if (z3 || objM6051Q == c0769up) {
                objM6051Q = z2 ? zl5.m13004D(it3.f15149k) : zl5.m13005E(it3.f15147i, it3.f15148j);
                k93Var.m6083l0(objM6051Q);
            }
            List list = (List) objM6051Q;
            Object[] objArr = {jv3Var.name()};
            boolean zM6072g = k93Var.m6072g(z2);
            Object objM6051Q2 = k93Var.m6051Q();
            if (zM6072g || objM6051Q2 == c0769up) {
                objM6051Q2 = new yp1((byte) 2, z2);
                k93Var.m6083l0(objM6051Q2);
            }
            ef5 ef5Var = (ef5) cp4.m2007N(objArr, (w73) objM6051Q2, k93Var, 0);
            Iterator it = list.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!z14.m12812k(((it3) next).name(), (String) ef5Var.getValue()));
            it3 it3Var = (it3) next;
            if (it3Var != null) {
                iOrdinal = it3Var.ordinal();
                z = true;
            } else {
                iOrdinal = -1;
            }
            boolean zM6066d = k93Var.m6066d(iOrdinal) | ((i2 & 7168) == 2048);
            Object objM6051Q3 = k93Var.m6051Q();
            if (zM6066d || objM6051Q3 == c0769up) {
                objM6051Q3 = new ee1(it3Var, y73Var, (byte) 28);
                k93Var.m6083l0(objM6051Q3);
            }
            lb5 lb5Var = lb5.f19503i;
            nv3.m7736c(jv3Var, 2, w73Var, z, (w73) objM6051Q3, lb5Var, e72.m2831y(-1046796835, new dk2(jv3Var, z2, list, it3Var, ef5Var), k93Var), k93Var, i3 | 1572912 | ((i2 << 3) & 896) | 196608);
            ob5Var2 = lb5Var;
        } else {
            k93Var.m6056W();
            ob5Var2 = ob5Var;
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new d20((Object) jv3Var, w73Var, (Object) ob5Var2, (Object) y73Var, i, (byte) 14);
        }
    }
}

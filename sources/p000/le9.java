package p000;

import android.content.Context;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class le9 {

    /* JADX INFO: renamed from: a */
    public static final long f19653a = jo7.m5801h(4279045389L);

    /* JADX INFO: renamed from: b */
    public static final long f19654b = jo7.m5801h(4286940549L);

    /* JADX INFO: renamed from: c */
    public static final /* synthetic */ int f19655c = 0;

    /* JADX INFO: renamed from: a */
    public static final void m6786a(String str, boolean z, w73 w73Var, k93 k93Var, int i) {
        k93Var.m6067d0(717344436);
        int i2 = i | (k93Var.m6070f(str) ? 4 : 2) | (k93Var.m6072g(z) ? 32 : 16) | (k93Var.m6074h(w73Var) ? 256 : 128);
        if (k93Var.m6053T(i2 & 1, (i2 & 147) != 146)) {
            ob5 ob5VarM8834C = qp4.m8834C(C0863x8.m11969p(e72.m2814h(ob8.m7966j(lb5.f19503i, 36.0f, 0.0f, 2), ot7.m8135a(50)), z ? bc1.f2451e : jo7.m5801h(4279834905L), e65.f7205r), 0.97f, false, null, new tr7(4), w73Var, 6);
            boolean z2 = (i2 & 112) == 32;
            Object objM6051Q = k93Var.m6051Q();
            if (z2 || objM6051Q == ti1.f33974a) {
                objM6051Q = new uz6((byte) 8, z);
                k93Var.m6083l0(objM6051Q);
            }
            ob5 ob5VarM7530Q = ni0.m7530Q(e38.m2744b(ob5VarM8834C, false, (y73) objM6051Q), 18.0f, 8.0f);
            s15 s15VarM9036c = qz0.m9036c(fv7.f10109n, false);
            int iHashCode = Long.hashCode(k93Var.f17470T);
            n16 n16VarM6082l = k93Var.m6082l();
            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var, ob5VarM7530Q);
            ni1.f23866d.getClass();
            k93Var.m6071f0();
            if (k93Var.f17469S) {
                k93Var.m6080k(te4.f33812a0);
            } else {
                k93Var.m6089o0();
            }
            tt4.m10372G(fv7.f10075F, k93Var, s15VarM9036c);
            tt4.m10372G(fv7.f10074E, k93Var, n16VarM6082l);
            tt4.m10372G(fv7.f10076G, k93Var, Integer.valueOf(iHashCode));
            tt4.m10369D(k93Var);
            tt4.m10372G(fv7.f10073D, k93Var, ob5VarM11941P);
            m6789d(str, null, z ? bc1.f2448b : f19654b, k93Var, i2 & 14, 2);
            k93Var.m6090p(true);
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new g67(str, z, w73Var, i, (byte) 3);
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m6787b(ob5 ob5Var, k93 k93Var, int i) {
        int i2;
        k93Var.m6067d0(-875299020);
        if ((i & 6) == 0) {
            i2 = i | (k93Var.m6070f(ob5Var) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (k93Var.m6053T(i2 & 1, (i2 & 3) != 2)) {
            String strM2880a = ec4.m2880a((dl8) oj8.f25665m0.getValue(), new Object[0], k93Var);
            Object objM6051Q = k93Var.m6051Q();
            if (objM6051Q == ti1.f33974a) {
                objM6051Q = new z59((byte) 12);
                k93Var.m6083l0(objM6051Q);
            }
            pw8.m8565b(strM2880a, e38.m2744b(ob5Var, false, (y73) objM6051Q), bc1.f2451e, qu4.m8959o(24), null, p13.f26603o, cp4.m1997D(k93Var), 0L, null, null, qu4.m8959o(32), 0, false, 0, 0, null, null, k93Var, 1597824, 48, 259880);
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new pz0(ob5Var, i, (byte) 2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX INFO: renamed from: c */
    public static final void m6788c(ge9 ge9Var, ob5 ob5Var, k93 k93Var, int i, int i2) {
        ob5 ob5Var2;
        int i3;
        ob5 ob5Var3;
        ob5 ob5Var4;
        int i4;
        k93 k93Var2 = k93Var;
        k93Var2.m6067d0(-816630288);
        int i5 = i | (k93Var2.m6070f(ge9Var) ? 4 : 2);
        int i6 = i2 & 2;
        if (i6 != 0) {
            i3 = i5 | 48;
            ob5Var2 = ob5Var;
        } else {
            ob5Var2 = ob5Var;
            i3 = i5 | (k93Var2.m6070f(ob5Var2) ? 32 : 16);
        }
        if (k93Var2.m6053T(i3 & 1, (i3 & 19) != 18)) {
            lb5 lb5Var = lb5.f19503i;
            ob5 ob5Var5 = i6 != 0 ? lb5Var : ob5Var2;
            cu7 cu7VarM628a = au7.m628a(r00.f29640a, fv7.f10115t, k93Var2, 48);
            int iHashCode = Long.hashCode(k93Var2.f17470T);
            n16 n16VarM6082l = k93Var2.m6082l();
            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var2, ob5Var5);
            ni1.f23866d.getClass();
            k93Var2.m6071f0();
            boolean z = k93Var2.f17469S;
            dc4 dc4Var = te4.f33812a0;
            if (z) {
                k93Var2.m6080k(dc4Var);
            } else {
                k93Var2.m6089o0();
            }
            qh1 qh1Var = fv7.f10075F;
            tt4.m10372G(qh1Var, k93Var2, cu7VarM628a);
            qh1 qh1Var2 = fv7.f10074E;
            tt4.m10372G(qh1Var2, k93Var2, n16VarM6082l);
            Integer numValueOf = Integer.valueOf(iHashCode);
            qh1 qh1Var3 = fv7.f10076G;
            tt4.m10372G(qh1Var3, k93Var2, numValueOf);
            tt4.m10369D(k93Var2);
            qh1 qh1Var4 = fv7.f10073D;
            tt4.m10372G(qh1Var4, k93Var2, ob5VarM11941P);
            ob5 ob5VarM11969p = C0863x8.m11969p(e72.m2814h(ob8.m7970n(lb5Var, 17.0f), ot7.f26218a), bc1.m1005c(0.08f, bc1.f2451e), e65.f7205r);
            s15 s15VarM9036c = qz0.m9036c(fv7.f10109n, false);
            int iHashCode2 = Long.hashCode(k93Var2.f17470T);
            n16 n16VarM6082l2 = k93Var2.m6082l();
            ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var2, ob5VarM11969p);
            k93Var2.m6071f0();
            if (k93Var2.f17469S) {
                k93Var2.m6080k(dc4Var);
            } else {
                k93Var2.m6089o0();
            }
            tt4.m10372G(qh1Var, k93Var2, s15VarM9036c);
            tt4.m10372G(qh1Var2, k93Var2, n16VarM6082l2);
            ml1.m7232t(iHashCode2, k93Var2, qh1Var3, k93Var2);
            tt4.m10372G(qh1Var4, k93Var2, ob5VarM11941P2);
            if (nl8.m7654p0(ge9Var.f10988c)) {
                ob5Var4 = ob5Var5;
                i4 = 0;
                k93Var2.m6065c0(-117771063);
                lq3.m6935a(s85.m9670q(), null, ob8.m7970n(lb5Var, 13.0f), f19654b, k93Var2, 3504, 0);
                k93Var2.m6090p(false);
            } else {
                k93Var2.m6065c0(-117774663);
                i4 = 0;
                ob5Var4 = ob5Var5;
                l14.m6457d(ge9Var.f10988c, null, ob8.m7960d(lb5Var, 1.0f), null, null, null, tm1.f34371a, 0.0f, null, 0, false, null, k93Var2, 12583344, 0, 8056);
                k93Var2.m6090p(false);
            }
            ov6.m8195w(k93Var2, true, lb5Var, 6.0f, k93Var2);
            String strM7661w0 = nl8.m7661w0(nl8.m7639L0(ge9Var.f10987b).toString(), "@");
            if (nl8.m7654p0(strM7661w0)) {
                strM7661w0 = null;
            }
            String strConcat = strM7661w0 != null ? "@".concat(strM7661w0) : null;
            if (strConcat == null) {
                k93Var2.m6065c0(-1891825668);
                strConcat = ec4.m2880a((dl8) bk8.f2894v0.getValue(), new Object[i4], k93Var2);
            } else {
                k93Var2.m6065c0(-1891828334);
            }
            k93Var2.m6090p(i4);
            pw8.m8565b(strConcat, new if4(1.0f, i4), f19654b, qu4.m8959o(13), null, null, cp4.m1997D(k93Var2), 0L, null, null, qu4.m8959o(20), 2, false, 1, 0, null, null, k93Var, 24960, 25008, 239464);
            k93Var2 = k93Var;
            k93Var2.m6090p(true);
            ob5Var3 = ob5Var4;
        } else {
            k93Var2.m6056W();
            ob5Var3 = ob5Var2;
        }
        hj7 hj7VarM6095u = k93Var2.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new ce1(ge9Var, ob5Var3, i, i2, (byte) 9);
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0035  */
    /* JADX WARN: Code duplicated, block: B:21:0x003a  */
    /* JADX WARN: Code duplicated, block: B:23:0x003e  */
    /* JADX WARN: Code duplicated, block: B:25:0x0046  */
    /* JADX WARN: Code duplicated, block: B:26:0x0049  */
    /* JADX WARN: Code duplicated, block: B:30:0x0052  */
    /* JADX WARN: Code duplicated, block: B:31:0x0054  */
    /* JADX WARN: Code duplicated, block: B:34:0x005d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:35:0x005f  */
    /* JADX WARN: Code duplicated, block: B:36:0x0063  */
    /* JADX WARN: Code duplicated, block: B:38:0x0066  */
    /* JADX WARN: Code duplicated, block: B:39:0x0069  */
    /* JADX WARN: Code duplicated, block: B:41:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:44:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:46:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: d */
    public static final void m6789d(String str, ob5 ob5Var, long j, k93 k93Var, int i, int i2) {
        ob5 ob5Var2;
        int i3;
        long j2;
        int i4;
        boolean z;
        ob5 ob5Var3;
        long j3;
        hj7 hj7VarM6095u;
        ob5 ob5Var4;
        long j4;
        k93Var.m6067d0(1684219077);
        int i5 = (k93Var.m6070f(str) ? 4 : 2) | i;
        int i6 = i2 & 2;
        if (i6 == 0) {
            if ((i & 48) == 0) {
                ob5Var2 = ob5Var;
                i5 |= k93Var.m6070f(ob5Var2) ? 32 : 16;
            }
            i3 = i2 & 4;
            if (i3 != 0) {
                if ((i & 384) == 0) {
                    j2 = j;
                    if (k93Var.m6068e(j2)) {
                        i4 = 256;
                    } else {
                        i4 = 128;
                    }
                    i5 |= i4;
                }
                if ((i5 & 147) != 146) {
                    z = true;
                } else {
                    z = false;
                }
                if (k93Var.m6053T(i5 & 1, z)) {
                    if (i6 != 0) {
                        ob5Var4 = lb5.f19503i;
                    } else {
                        ob5Var4 = ob5Var2;
                    }
                    if (i3 != 0) {
                        j4 = bc1.f2451e;
                    } else {
                        j4 = j2;
                    }
                    long j5 = j4;
                    pw8.m8565b(str, ob5Var4, j5, qu4.m8959o(14), null, null, cp4.m1997D(k93Var), 0L, null, null, qu4.m8959o(20), 0, false, 0, 0, null, null, k93Var, (i5 & 14) | 24576 | (i5 & 112) | (i5 & 896), 48, 259944);
                    j3 = j5;
                    ob5Var3 = ob5Var4;
                } else {
                    k93Var.m6056W();
                    ob5Var3 = ob5Var2;
                    j3 = j2;
                }
                hj7VarM6095u = k93Var.m6095u();
                if (hj7VarM6095u != null) {
                    hj7VarM6095u.f12920d = new C0467mk(str, ob5Var3, j3, i, i2, (byte) 1);
                }
            }
            i5 |= 384;
            j2 = j;
            if ((i5 & 147) != 146) {
                z = true;
            } else {
                z = false;
            }
            if (k93Var.m6053T(i5 & 1, z)) {
                if (i6 != 0) {
                    ob5Var4 = lb5.f19503i;
                } else {
                    ob5Var4 = ob5Var2;
                }
                if (i3 != 0) {
                    j4 = bc1.f2451e;
                } else {
                    j4 = j2;
                }
                long j6 = j4;
                pw8.m8565b(str, ob5Var4, j6, qu4.m8959o(14), null, null, cp4.m1997D(k93Var), 0L, null, null, qu4.m8959o(20), 0, false, 0, 0, null, null, k93Var, (i5 & 14) | 24576 | (i5 & 112) | (i5 & 896), 48, 259944);
                j3 = j6;
                ob5Var3 = ob5Var4;
            } else {
                k93Var.m6056W();
                ob5Var3 = ob5Var2;
                j3 = j2;
            }
            hj7VarM6095u = k93Var.m6095u();
            if (hj7VarM6095u != null) {
                hj7VarM6095u.f12920d = new C0467mk(str, ob5Var3, j3, i, i2, (byte) 1);
            }
        }
        i5 |= 48;
        ob5Var2 = ob5Var;
        i3 = i2 & 4;
        if (i3 != 0) {
            if ((i & 384) == 0) {
                j2 = j;
                if (k93Var.m6068e(j2)) {
                    i4 = 256;
                } else {
                    i4 = 128;
                }
                i5 |= i4;
            }
            if ((i5 & 147) != 146) {
                z = true;
            } else {
                z = false;
            }
            if (k93Var.m6053T(i5 & 1, z)) {
                if (i6 != 0) {
                    ob5Var4 = lb5.f19503i;
                } else {
                    ob5Var4 = ob5Var2;
                }
                if (i3 != 0) {
                    j4 = bc1.f2451e;
                } else {
                    j4 = j2;
                }
                long j7 = j4;
                pw8.m8565b(str, ob5Var4, j7, qu4.m8959o(14), null, null, cp4.m1997D(k93Var), 0L, null, null, qu4.m8959o(20), 0, false, 0, 0, null, null, k93Var, (i5 & 14) | 24576 | (i5 & 112) | (i5 & 896), 48, 259944);
                j3 = j7;
                ob5Var3 = ob5Var4;
            } else {
                k93Var.m6056W();
                ob5Var3 = ob5Var2;
                j3 = j2;
            }
            hj7VarM6095u = k93Var.m6095u();
            if (hj7VarM6095u != null) {
                hj7VarM6095u.f12920d = new C0467mk(str, ob5Var3, j3, i, i2, (byte) 1);
            }
        }
        i5 |= 384;
        j2 = j;
        if ((i5 & 147) != 146) {
            z = true;
        } else {
            z = false;
        }
        if (k93Var.m6053T(i5 & 1, z)) {
            if (i6 != 0) {
                ob5Var4 = lb5.f19503i;
            } else {
                ob5Var4 = ob5Var2;
            }
            if (i3 != 0) {
                j4 = bc1.f2451e;
            } else {
                j4 = j2;
            }
            long j8 = j4;
            pw8.m8565b(str, ob5Var4, j8, qu4.m8959o(14), null, null, cp4.m1997D(k93Var), 0L, null, null, qu4.m8959o(20), 0, false, 0, 0, null, null, k93Var, (i5 & 14) | 24576 | (i5 & 112) | (i5 & 896), 48, 259944);
            j3 = j8;
            ob5Var3 = ob5Var4;
        } else {
            k93Var.m6056W();
            ob5Var3 = ob5Var2;
            j3 = j2;
        }
        hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new C0467mk(str, ob5Var3, j3, i, i2, (byte) 1);
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01d7  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: e */
    public static final void m6790e(final ge9 ge9Var, final List list, final Map map, final boolean z, final boolean z2, final boolean z3, final String str, final w73 w73Var, final y73 y73Var, final w73 w73Var2, final w73 w73Var3, ob5 ob5Var, final y73 y73Var2, final boolean z4, k93 k93Var, final int i) {
        final ob5 ob5Var2;
        ox5 ox5Var;
        ArrayList arrayList;
        List list2;
        Object obj;
        final mg4 mg4Var;
        ge9Var.getClass();
        String str2 = ge9Var.f10986a;
        list.getClass();
        map.getClass();
        w73Var.getClass();
        y73Var.getClass();
        w73Var2.getClass();
        w73Var3.getClass();
        k93Var.m6067d0(-2042638970);
        int i2 = i | (k93Var.m6070f(ge9Var) ? 4 : 2) | (k93Var.m6070f(list) ? 32 : 16) | (k93Var.m6070f(map) ? 256 : 128) | (k93Var.m6072g(z) ? 2048 : 1024) | (k93Var.m6072g(z2) ? 16384 : 8192) | (k93Var.m6072g(z3) ? 131072 : 65536) | (k93Var.m6070f(str) ? 1048576 : 524288) | (k93Var.m6074h(w73Var) ? 8388608 : 4194304) | (k93Var.m6074h(y73Var) ? 67108864 : 33554432) | (k93Var.m6074h(w73Var2) ? 536870912 : 268435456);
        int i3 = (k93Var.m6074h(w73Var3) ? (char) 4 : (char) 2) | '0' | (k93Var.m6074h(y73Var2) ? 256 : 128) | (k93Var.m6072g(z4) ? 2048 : 1024);
        if (k93Var.m6053T(i2 & 1, ((i2 & 306783379) == 306783378 && (i3 & 1171) == 1170) ? false : true)) {
            Object[] objArr = {str2};
            Object objM6051Q = k93Var.m6051Q();
            Object obj2 = ti1.f33974a;
            if (objM6051Q == obj2) {
                objM6051Q = new w39((byte) 20);
                k93Var.m6083l0(objM6051Q);
            }
            final ef5 ef5Var = (ef5) cp4.m2007N(objArr, (w73) objM6051Q, k93Var, 48);
            int i4 = i2 & 112;
            boolean zM6070f = (i4 == 32) | k93Var.m6070f((String) ef5Var.getValue());
            Object objM6051Q2 = k93Var.m6051Q();
            if (zM6070f || objM6051Q2 == obj2) {
                ArrayList arrayList2 = new ArrayList();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    String str3 = ((yp0) it.next()).f42176b.f25985m;
                    if (str3 == null || nl8.m7654p0(str3)) {
                        str3 = null;
                    }
                    if (str3 != null) {
                        arrayList2.add(str3);
                    }
                }
                objM6051Q2 = xb1.m12040T0(xb1.m12044X0(xb1.m12073x0(arrayList2, zl5.m13007G((String) ef5Var.getValue()))));
                k93Var.m6083l0(objM6051Q2);
            }
            List list3 = (List) objM6051Q2;
            boolean zM6070f2 = k93Var.m6070f(list3) | ((i2 & 896) == 256);
            Object objM6051Q3 = k93Var.m6051Q();
            Object obj3 = objM6051Q3;
            if (zM6070f2 || objM6051Q3 == obj2) {
                ArrayList arrayList3 = new ArrayList();
                Iterator it2 = list3.iterator();
                while (it2.hasNext()) {
                    Iterator it3 = it2;
                    String str4 = (String) it2.next();
                    String str5 = (String) map.get(str4);
                    if (str5 == null) {
                        ox5Var = null;
                    } else {
                        String str6 = !nl8.m7654p0(str5) ? str5 : null;
                        if (str6 != null) {
                            ox5Var = new ox5(str4, str6);
                        } else {
                            ox5Var = null;
                        }
                    }
                    if (ox5Var != null) {
                        arrayList3.add(ox5Var);
                    }
                    it2 = it3;
                }
                k93Var.m6083l0(arrayList3);
                obj3 = arrayList3;
            }
            List list4 = (List) obj3;
            boolean zM6070f3 = (i4 == 32) | k93Var.m6070f((String) ef5Var.getValue());
            Object objM6051Q4 = k93Var.m6051Q();
            if (zM6070f3 || objM6051Q4 == obj2) {
                if (((String) ef5Var.getValue()) == null) {
                    arrayList = list;
                } else {
                    arrayList = new ArrayList();
                    for (Object obj4 : list) {
                        List list5 = list4;
                        if (z14.m12812k(((yp0) obj4).f42176b.f25985m, (String) ef5Var.getValue())) {
                            arrayList.add(obj4);
                        }
                        list4 = list5;
                    }
                }
                list2 = list4;
                k93Var.m6083l0(arrayList);
                obj = arrayList;
            } else {
                list2 = list4;
                obj = objM6051Q4;
            }
            final List list6 = (List) obj;
            mg4 mg4VarM8013a = og4.m8013a(k93Var);
            ef5 ef5VarM4851u = i15.m4851u(w73Var2, k93Var);
            ef5 ef5VarM4851u2 = i15.m4851u(y73Var2, k93Var);
            String str7 = (String) ef5Var.getValue();
            boolean zM6070f4 = k93Var.m6070f(mg4VarM8013a);
            Object objM6051Q5 = k93Var.m6051Q();
            if (zM6070f4 || objM6051Q5 == obj2) {
                objM6051Q5 = new ly8(mg4VarM8013a, null, (byte) 4);
                k93Var.m6083l0(objM6051Q5);
            }
            ni0.m7558l(str2, str7, (m83) objM6051Q5, k93Var);
            Boolean boolValueOf = Boolean.valueOf(z4);
            int i5 = i3 & 7168;
            boolean zM6070f5 = (i5 == 2048) | k93Var.m6070f(mg4VarM8013a) | k93Var.m6074h(list6) | k93Var.m6070f(ef5VarM4851u2);
            Object objM6051Q6 = k93Var.m6051Q();
            if (zM6070f5 || objM6051Q6 == obj2) {
                objM6051Q6 = new bf1(z4, mg4VarM8013a, list6, ef5VarM4851u2, null, (byte) 4);
                mg4Var = mg4VarM8013a;
                k93Var.m6083l0(objM6051Q6);
            } else {
                mg4Var = mg4VarM8013a;
            }
            ni0.m7560m(mg4Var, list6, boolValueOf, (m83) objM6051Q6, k93Var);
            Object[] objArr2 = {mg4Var, ge9Var.f10986a, Integer.valueOf(list.size()), Integer.valueOf(list6.size()), (String) ef5Var.getValue(), Boolean.valueOf(z), Boolean.valueOf(z2), Boolean.valueOf(z3), str, Boolean.valueOf(z4)};
            boolean zM6074h = (i5 == 2048) | ((458752 & i2) == 131072) | ((i2 & 7168) == 2048) | ((57344 & i2) == 16384) | ((i2 & 3670016) == 1048576) | k93Var.m6074h(list6) | k93Var.m6070f(ef5VarM4851u) | k93Var.m6070f(mg4Var);
            Object objM6051Q7 = k93Var.m6051Q();
            if (zM6074h || objM6051Q7 == obj2) {
                objM6051Q7 = new ke9(z4, z3, z, z2, str, list6, ef5VarM4851u, mg4Var, null);
                k93Var.m6083l0(objM6051Q7);
            }
            ni0.m7562n(objArr2, (m83) objM6051Q7, k93Var);
            lb5 lb5Var = lb5.f19503i;
            final List list7 = list2;
            C0863x8.m11953b(j15.m5437E(C0863x8.m11969p(ob8.m7960d(lb5Var, 1.0f), f19653a, e65.f7205r)), null, e72.m2831y(2003023324, new n83() { // from class: he9
                @Override // p000.n83
                /* JADX INFO: renamed from: g */
                public final Object mo25g(Object obj5, Object obj6, Object obj7) {
                    boolean z5;
                    float f;
                    float f2;
                    wz0 wz0Var = (wz0) obj5;
                    k93 k93Var2 = (k93) obj6;
                    int iIntValue = ((Integer) obj7).intValue();
                    wz0Var.getClass();
                    if ((iIntValue & 6) == 0) {
                        iIntValue |= k93Var2.m6070f(wz0Var) ? 4 : 2;
                    }
                    if (k93Var2.m6053T(iIntValue & 1, (iIntValue & 19) != 18)) {
                        float fM11729d = (wz0Var.m11729d() - 40.0f) * 0.48f;
                        boolean z6 = ((e42) k93Var2.m6078j(oj1.f25525h)).mo188k0() > 1.3f;
                        lb5 lb5Var2 = lb5.f19503i;
                        ob5 ob5VarM7960d = ob8.m7960d(lb5Var2, 1.0f);
                        C0890xz c0890xz = r00.f29642c;
                        kx0 kx0Var = fv7.f10117v;
                        xc1 xc1VarM11457a = wc1.m11457a(c0890xz, kx0Var, k93Var2, 0);
                        int iHashCode = Long.hashCode(k93Var2.f17470T);
                        n16 n16VarM6082l = k93Var2.m6082l();
                        ob5 ob5VarM11941P = C0863x8.m11941P(k93Var2, ob5VarM7960d);
                        ni1.f23866d.getClass();
                        k93Var2.m6071f0();
                        boolean z7 = k93Var2.f17469S;
                        dc4 dc4Var = te4.f33812a0;
                        if (z7) {
                            k93Var2.m6080k(dc4Var);
                        } else {
                            k93Var2.m6089o0();
                        }
                        qh1 qh1Var = fv7.f10075F;
                        tt4.m10372G(qh1Var, k93Var2, xc1VarM11457a);
                        qh1 qh1Var2 = fv7.f10074E;
                        tt4.m10372G(qh1Var2, k93Var2, n16VarM6082l);
                        Integer numValueOf = Integer.valueOf(iHashCode);
                        qh1 qh1Var3 = fv7.f10076G;
                        tt4.m10372G(qh1Var3, k93Var2, numValueOf);
                        tt4.m10369D(k93Var2);
                        qh1 qh1Var4 = fv7.f10073D;
                        tt4.m10372G(qh1Var4, k93Var2, ob5VarM11941P);
                        boolean z8 = z6;
                        ob5 ob5VarM7533T = ni0.m7533T(ni0.m7531R(ob8.m7962f(lb5Var2, 1.0f), 20.0f, 0.0f, 2), 0.0f, 24.0f, 0.0f, 0.0f, 13);
                        xc1 xc1VarM11457a2 = wc1.m11457a(c0890xz, kx0Var, k93Var2, 0);
                        int iHashCode2 = Long.hashCode(k93Var2.f17470T);
                        n16 n16VarM6082l2 = k93Var2.m6082l();
                        ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var2, ob5VarM7533T);
                        k93Var2.m6071f0();
                        if (k93Var2.f17469S) {
                            k93Var2.m6080k(dc4Var);
                        } else {
                            k93Var2.m6089o0();
                        }
                        tt4.m10372G(qh1Var, k93Var2, xc1VarM11457a2);
                        tt4.m10372G(qh1Var2, k93Var2, n16VarM6082l2);
                        ml1.m7232t(iHashCode2, k93Var2, qh1Var3, k93Var2);
                        tt4.m10372G(qh1Var4, k93Var2, ob5VarM11941P2);
                        ob5 ob5VarM7970n = ob8.m7970n(lb5Var2, 46.0f);
                        long j = bc1.f2451e;
                        long jM1005c = bc1.m1005c(0.11f, j);
                        mt7 mt7Var = ot7.f26218a;
                        qp4.m8843b(w73Var, C0863x8.m11969p(kg3.m6292o(ob5VarM7970n, 0.75f, jM1005c, mt7Var), bc1.m1005c(0.01f, j), mt7Var), false, jd4.m5641b(mc4.f21653e0, new Object[0]), null, kf2.f17763o, k93Var2, 196608, 20);
                        xo4.m12268c(k93Var2, ob8.m7964h(lb5Var2, 24.0f));
                        ge9 ge9Var2 = ge9Var;
                        if (z8) {
                            k93Var2.m6065c0(76733034);
                            f = 1.0f;
                            le9.m6787b(ob8.m7962f(lb5Var2, 1.0f), k93Var2, 6);
                            xo4.m12268c(k93Var2, ob8.m7964h(lb5Var2, 12.0f));
                            le9.m6788c(ge9Var2, null, k93Var2, 0, 2);
                            k93Var2.m6090p(false);
                            z5 = true;
                            f2 = 0.0f;
                        } else {
                            k93Var2.m6065c0(76940052);
                            ob5 ob5VarM7962f = ob8.m7962f(lb5Var2, 1.0f);
                            cu7 cu7VarM628a = au7.m628a(new C0964zz(12.0f, true, new fr2((byte) 3)), fv7.f10115t, k93Var2, 54);
                            int iHashCode3 = Long.hashCode(k93Var2.f17470T);
                            n16 n16VarM6082l3 = k93Var2.m6082l();
                            ob5 ob5VarM11941P3 = C0863x8.m11941P(k93Var2, ob5VarM7962f);
                            k93Var2.m6071f0();
                            if (k93Var2.f17469S) {
                                k93Var2.m6080k(dc4Var);
                            } else {
                                k93Var2.m6089o0();
                            }
                            tt4.m10372G(qh1Var, k93Var2, cu7VarM628a);
                            tt4.m10372G(qh1Var2, k93Var2, n16VarM6082l3);
                            ml1.m7232t(iHashCode3, k93Var2, qh1Var3, k93Var2);
                            z5 = true;
                            f = 1.0f;
                            le9.m6787b(tc5.m10164g(k93Var2, ob5VarM11941P3, qh1Var4, 1.0f, true), k93Var2, 0);
                            f2 = 0.0f;
                            le9.m6788c(ge9Var2, ob8.m7975s(lb5Var2, 0.0f, fM11729d, 1), k93Var2, 0, 0);
                            k93Var2.m6090p(true);
                            k93Var2.m6090p(false);
                        }
                        wv8.m11689h(lb5Var2, 20.0f, k93Var2, z5);
                        ob5 ob5VarM4228G = gp4.m4228G(ob8.m7962f(lb5Var2, f));
                        iw5 iw5VarM7564o = ni0.m7564o(2, 20.0f);
                        C0964zz c0964zz = new C0964zz(10.0f, z5, new fr2((byte) 3));
                        ef5 ef5Var2 = ef5Var;
                        boolean zM6070f6 = k93Var2.m6070f(ef5Var2);
                        List list8 = list7;
                        boolean zM6074h2 = zM6070f6 | k93Var2.m6074h(list8);
                        Object objM6051Q8 = k93Var2.m6051Q();
                        C0769up c0769up = ti1.f33974a;
                        if (zM6074h2 || objM6051Q8 == c0769up) {
                            objM6051Q8 = new xw7(list8, ef5Var2, (byte) 27);
                            k93Var2.m6083l0(objM6051Q8);
                        }
                        zl5.m13027f(ob5VarM4228G, null, iw5VarM7564o, c0964zz, null, null, false, null, (y73) objM6051Q8, k93Var2, 24966, 490);
                        xo4.m12268c(k93Var2, ob8.m7964h(lb5Var2, 24.0f));
                        od3 od3Var = new od3();
                        ob5 ob5VarM7962f2 = ob8.m7962f(new if4(1.0f, true), 1.0f);
                        iw5 iw5VarM7566p = ni0.m7566p(20.0f, f2, 20.0f, 24.0f, 2);
                        C0964zz c0964zz2 = new C0964zz(14.0f, true, new fr2((byte) 3));
                        C0964zz c0964zz3 = new C0964zz(16.0f, true, new fr2((byte) 3));
                        final List list9 = list6;
                        boolean zM6074h3 = k93Var2.m6074h(list9);
                        final y73 y73Var3 = y73Var;
                        boolean zM6070f7 = zM6074h3 | k93Var2.m6070f(y73Var3);
                        final boolean z9 = z;
                        boolean zM6072g = zM6070f7 | k93Var2.m6072g(z9);
                        final boolean z10 = z2;
                        boolean zM6072g2 = zM6072g | k93Var2.m6072g(z10);
                        final String str8 = str;
                        boolean zM6070f8 = zM6072g2 | k93Var2.m6070f(str8);
                        final w73 w73Var4 = w73Var3;
                        boolean zM6070f9 = zM6070f8 | k93Var2.m6070f(w73Var4);
                        final boolean z11 = z3;
                        boolean zM6072g3 = zM6070f9 | k93Var2.m6072g(z11);
                        final List list10 = list;
                        boolean zM6074h4 = zM6072g3 | k93Var2.m6074h(list10);
                        Object objM6051Q9 = k93Var2.m6051Q();
                        if (zM6074h4 || objM6051Q9 == c0769up) {
                            y73 y73Var4 = new y73() { // from class: je9
                                @Override // p000.y73
                                /* JADX INFO: renamed from: c */
                                public final Object mo37c(Object obj8) {
                                    sf4 sf4Var = (sf4) obj8;
                                    sf4Var.getClass();
                                    z59 z59Var = new z59((byte) 13);
                                    z59 z59Var2 = new z59((byte) 14);
                                    List list11 = list9;
                                    sf4Var.m9781S(list11.size(), new m67(z59Var, list11, (byte) 17), new m67(z59Var2, list11, (byte) 18), new bh1(-1117249557, true, new C0757ud(list11, y73Var3, (byte) 4)));
                                    boolean z12 = z9;
                                    boolean z13 = z10;
                                    if (z12 || z13) {
                                        sf4.m9780R(sf4Var, "loading", new z59((byte) 15), kf2.f17764p, 4);
                                    }
                                    String str9 = str8;
                                    if (str9 != null) {
                                        sf4.m9780R(sf4Var, "error", new z59((byte) 9), new bh1(-1419200172, true, new um0(str9, w73Var4, (byte) 10)), 4);
                                    }
                                    if (list11.isEmpty() && !z12 && !z13 && str9 == null && !z11) {
                                        sf4.m9780R(sf4Var, "empty", new z59((byte) 10), new bh1(1831114636, true, new on8(list10, (byte) 5)), 4);
                                    }
                                    return dc9.f5870a;
                                }
                            };
                            k93Var2.m6083l0(y73Var4);
                            objM6051Q9 = y73Var4;
                        }
                        fy5.m3816e(od3Var, ob5VarM7962f2, mg4Var, iw5VarM7566p, c0964zz3, c0964zz2, null, false, null, (y73) objM6051Q9, k93Var2, 1772544, 912);
                        k93Var2.m6090p(true);
                    } else {
                        k93Var2.m6056W();
                    }
                    return dc9.f5870a;
                }
            }, k93Var), k93Var, 3072, 6);
            ob5Var2 = lb5Var;
        } else {
            k93Var.m6056W();
            ob5Var2 = ob5Var;
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new m83(list, map, z, z2, z3, str, w73Var, y73Var, w73Var2, w73Var3, ob5Var2, y73Var2, z4, i) { // from class: ie9

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ List f14446j;

                /* JADX INFO: renamed from: k */
                public final /* synthetic */ Map f14447k;

                /* JADX INFO: renamed from: l */
                public final /* synthetic */ boolean f14448l;

                /* JADX INFO: renamed from: m */
                public final /* synthetic */ boolean f14449m;

                /* JADX INFO: renamed from: n */
                public final /* synthetic */ boolean f14450n;

                /* JADX INFO: renamed from: o */
                public final /* synthetic */ String f14451o;

                /* JADX INFO: renamed from: p */
                public final /* synthetic */ w73 f14452p;

                /* JADX INFO: renamed from: q */
                public final /* synthetic */ y73 f14453q;

                /* JADX INFO: renamed from: r */
                public final /* synthetic */ w73 f14454r;

                /* JADX INFO: renamed from: s */
                public final /* synthetic */ w73 f14455s;

                /* JADX INFO: renamed from: t */
                public final /* synthetic */ ob5 f14456t;

                /* JADX INFO: renamed from: u */
                public final /* synthetic */ y73 f14457u;

                /* JADX INFO: renamed from: v */
                public final /* synthetic */ boolean f14458v;

                @Override // p000.m83
                /* JADX INFO: renamed from: o */
                public final Object mo5o(Object obj5, Object obj6) {
                    ((Integer) obj6).getClass();
                    int iM4828F = i15.m4828F(1);
                    le9.m6790e(this.f14445i, this.f14446j, this.f14447k, this.f14448l, this.f14449m, this.f14450n, this.f14451o, this.f14452p, this.f14453q, this.f14454r, this.f14455s, this.f14456t, this.f14457u, this.f14458v, (k93) obj5, iM4828F);
                    return dc9.f5870a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: f */
    public static final void m6791f(yp0 yp0Var, ob5 ob5Var, w73 w73Var, k93 k93Var, int i) {
        ef5 ef5Var;
        ef5 ef5Var2;
        boolean z;
        C0769up c0769up;
        ef5 ef5Var3;
        k93 k93Var2 = k93Var;
        k93Var2.m6067d0(558108591);
        int i2 = i | (k93Var2.m6070f(yp0Var) ? 4 : 2) | (k93Var2.m6074h(w73Var) ? 256 : 128);
        if (k93Var2.m6053T(i2 & 1, (i2 & 147) != 146)) {
            String str = yp0Var.f42176b.f25983k.f4382e;
            Context context = (Context) k93Var2.m6078j(AbstractC0097ck.f4513b);
            boolean zM6070f = k93Var2.m6070f(context) | k93Var2.m6070f(str);
            Object objM6051Q = k93Var2.m6051Q();
            C0769up c0769up2 = ti1.f33974a;
            if (zM6070f || objM6051Q == c0769up2) {
                objM6051Q = C0863x8.m11977x(context, str);
                k93Var2.m6083l0(objM6051Q);
            }
            br3 br3Var = (br3) objM6051Q;
            boolean zM6070f2 = k93Var2.m6070f(str);
            Object objM6051Q2 = k93Var2.m6051Q();
            if (zM6070f2 || objM6051Q2 == c0769up2) {
                objM6051Q2 = i15.m4847q(null);
                k93Var2.m6083l0(objM6051Q2);
            }
            ef5 ef5Var4 = (ef5) objM6051Q2;
            boolean zM6070f3 = k93Var2.m6070f(str);
            Object objM6051Q3 = k93Var2.m6051Q();
            if (zM6070f3 || objM6051Q3 == c0769up2) {
                objM6051Q3 = i15.m4847q(null);
                k93Var2.m6083l0(objM6051Q3);
            }
            ef5 ef5Var5 = (ef5) objM6051Q3;
            e42 e42Var = (e42) k93Var2.m6078j(oj1.f25525h);
            ce4 ce4Var = (ce4) k93Var2.m6078j(oj1.f25531n);
            lx5 lx5Var = (lx5) ef5Var4.getValue();
            boolean zM6070f4 = k93Var2.m6070f(ef5Var4) | k93Var2.m6070f(ef5Var5) | k93Var2.m6070f(e42Var) | k93Var2.m6066d(ce4Var.ordinal());
            Object objM6051Q4 = k93Var2.m6051Q();
            if (zM6070f4 || objM6051Q4 == c0769up2) {
                ef5Var = ef5Var5;
                ef5Var2 = ef5Var4;
                C0879xo c0879xo = new C0879xo(e42Var, ce4Var, ef5Var2, ef5Var, (nn1) null, (byte) 17);
                k93Var2.m6083l0(c0879xo);
                objM6051Q4 = c0879xo;
            } else {
                ef5Var = ef5Var5;
                ef5Var2 = ef5Var4;
            }
            ni0.m7560m(lx5Var, e42Var, ce4Var, (m83) objM6051Q4, k93Var2);
            boolean zM6070f5 = k93Var2.m6070f((bc1) ef5Var.getValue());
            Object objM6051Q5 = k93Var2.m6051Q();
            if (zM6070f5 || objM6051Q5 == c0769up2) {
                bc1 bc1Var = (bc1) ef5Var.getValue();
                objM6051Q5 = zl5.m13005E(new pe8(bc1Var != null ? bc1Var.f2457a : jo7.m5801h(4286019447L), 4541069575951786967L, 0.82f, 0.72f, 0.45f), new pe8(jo7.m5801h(4286874756L), 4536746120139390321L, 0.65f, 0.62f, 0.15f));
                k93Var2.m6083l0(objM6051Q5);
            }
            mt7 mt7VarM8136b = ot7.m8136b(30.0f);
            ob5 ob5VarM5965v = k15.m5965v(e72.m2814h(ob5Var, mt7VarM8136b), jo7.m5801h(4279834905L), (List) objM6051Q5, null, 12);
            long j = bc1.f2451e;
            ob5 ob5VarM2477S = ds7.m2477S(qp4.m8834C(kg3.m6292o(ob5VarM5965v, 0.75f, bc1.m1005c(0.11f, j), mt7VarM8136b), 0.97f, false, null, new tr7(0), w73Var, 6), "user_badge_card_" + yp0Var.f42175a.f37393a);
            boolean z2 = (i2 & 14) == 4;
            Object objM6051Q6 = k93Var2.m6051Q();
            if (z2 || objM6051Q6 == c0769up2) {
                objM6051Q6 = new es8(yp0Var, (byte) 10);
                k93Var2.m6083l0(objM6051Q6);
            }
            ob5 ob5VarM2744b = e38.m2744b(ob5VarM2477S, false, (y73) objM6051Q6);
            s15 s15VarM9036c = qz0.m9036c(fv7.f10109n, false);
            int iHashCode = Long.hashCode(k93Var2.f17470T);
            n16 n16VarM6082l = k93Var2.m6082l();
            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var2, ob5VarM2744b);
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
            if (((lx5) ef5Var2.getValue()) == null) {
                k93Var2.m6065c0(650627249);
                ef5Var3 = ef5Var2;
                z = false;
                c0769up = c0769up2;
                pw8.m8565b("3D", null, bc1.m1005c(0.08f, j), qu4.m8959o(24), null, null, cp4.m1996C(k93Var2), 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var, 24966, 0, 261994);
                k93Var2 = k93Var;
            } else {
                z = false;
                c0769up = c0769up2;
                ef5Var3 = ef5Var2;
                k93Var2.m6065c0(650727193);
            }
            k93Var2.m6090p(z);
            ob5 ob5VarM7529P = ni0.m7529P(ob8.m7960d(lb5.f19503i, 1.0f), 7.0f);
            boolean zM6070f6 = k93Var2.m6070f(ef5Var3);
            Object objM6051Q7 = k93Var2.m6051Q();
            if (zM6070f6 || objM6051Q7 == c0769up) {
                objM6051Q7 = new h19(ef5Var3, (byte) 11);
                k93Var2.m6083l0(objM6051Q7);
            }
            l14.m6457d(br3Var, null, ob5VarM7529P, (y73) objM6051Q7, null, null, tm1.f34372b, 0.0f, null, 0, false, null, k93Var2, 12583344, 0, 8040);
            k93Var2.m6090p(true);
        } else {
            k93Var2.m6056W();
        }
        hj7 hj7VarM6095u = k93Var2.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new rw6(yp0Var, ob5Var, w73Var, i);
        }
    }
}

package p000;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class az4 {

    /* JADX INFO: renamed from: a */
    public static final List f1875a = zl5.m13004D(new pe8(jo7.m5801h(4281346599L), 4539628425446592348L, 0.45f, 0.22f, 0.45f));

    /* JADX INFO: renamed from: b */
    public static final List f1876b = zl5.m13005E(new pe8(jo7.m5801h(4283583035L), 4564848585065271132L, 1.3f, 0.45f, 0.78f), new pe8(jo7.m5801h(4281743663L), -4748595444355705078L, 0.95f, 0.38f, 0.55f), new pe8(jo7.m5801h(4284638045L), -4758683510746602537L, 1.0f, 0.35f, 0.7f), new pe8(jo7.m5801h(4284435223L), 4568451461348977541L, 0.6f, 0.25f, 0.45f));

    /* JADX WARN: Code duplicated, block: B:36:0x0096  */
    /* JADX INFO: renamed from: a */
    public static final void m715a(zy4 zy4Var, boolean z, boolean z2, ob5 ob5Var, bh1 bh1Var, k93 k93Var, int i) {
        rv4 rv4Var;
        lb5 lb5Var;
        Object objM11969p;
        int i2;
        xv4 xv4Var;
        boolean z3;
        boolean z4;
        bh1Var = bh1Var;
        qh1 qh1Var = fv7.f10073D;
        qh1 qh1Var2 = fv7.f10076G;
        qh1 qh1Var3 = fv7.f10074E;
        qh1 qh1Var4 = fv7.f10075F;
        mx0 mx0Var = fv7.f10105j;
        zy4Var.getClass();
        k93Var.m6067d0(723899297);
        int i3 = i | (k93Var.m6066d(zy4Var.ordinal()) ? 4 : 2) | (k93Var.m6072g(z) ? 32 : 16) | (k93Var.m6072g(z2) ? 256 : 128) | (k93Var.m6074h(bh1Var) ? 16384 : 8192);
        if (k93Var.m6053T(i3 & 1, (i3 & 9363) != 9362)) {
            int iM8695a = qc4.m8695a((EnumC0218ft) k93Var.m6078j(qc4.f28609c), 400);
            xv4 xv4Var2 = (xv4) k93Var.m6078j(yv4.f42430a);
            rv4 rv4Var2 = rv4.f31191i;
            if (z2) {
                rv4Var = rv4.f31194l;
            } else if (zy4Var == zy4.Community) {
                rv4Var = rv4.f31195m;
            } else if (zy4Var == zy4.Search) {
                if (z) {
                    rv4Var = rv4.f31193k;
                } else {
                    rv4Var = rv4.f31192j;
                }
            } else if (zy4Var == zy4.Menu) {
                rv4Var = rv4.f31192j;
            } else {
                rv4Var = rv4Var2;
            }
            k93Var.m6065c0(-117449936);
            cq2 cq2Var = rv4.f31197o;
            ArrayList arrayList = new ArrayList(yb1.m12566V(cq2Var, 10));
            C0002a1 c0002a1 = new C0002a1(cq2Var, (byte) 0);
            while (c0002a1.hasNext()) {
                rv4 rv4Var3 = (rv4) c0002a1.next();
                ArrayList arrayList2 = arrayList;
                arrayList2.add(AbstractC0622qr.m8873b(rv4Var3 == rv4Var ? 1.0f : 0.0f, x11.m11780Q(iM8695a, 0, cf2.f4164a, 2), wv8.m11686e("main-background-", rv4Var3.name()), k93Var, 0, 20));
                arrayList = arrayList2;
                iM8695a = iM8695a;
                rv4Var = rv4Var;
                xv4Var2 = xv4Var2;
                i3 = i3;
                cq2Var = cq2Var;
            }
            int i4 = i3;
            Object obj = arrayList;
            cq2 cq2Var2 = cq2Var;
            rv4 rv4Var4 = rv4Var;
            xv4 xv4Var3 = xv4Var2;
            rv4 rv4Var5 = rv4Var2;
            k93Var.m6090p(false);
            s15 s15VarM9036c = qz0.m9036c(mx0Var, false);
            int iHashCode = Long.hashCode(k93Var.f17470T);
            n16 n16VarM6082l = k93Var.m6082l();
            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var, ob5Var);
            ni1.f23866d.getClass();
            k93Var.m6071f0();
            boolean z5 = k93Var.f17469S;
            w73 w73Var = te4.f33812a0;
            if (z5) {
                k93Var.m6080k(w73Var);
            } else {
                k93Var.m6089o0();
            }
            tt4.m10372G(qh1Var4, k93Var, s15VarM9036c);
            tt4.m10372G(qh1Var3, k93Var, n16VarM6082l);
            ml1.m7232t(iHashCode, k93Var, qh1Var2, k93Var);
            tt4.m10372G(qh1Var, k93Var, ob5VarM11941P);
            k93Var.m6065c0(-2067163185);
            C0002a1 c0002a2 = new C0002a1(cq2Var2, (byte) 0);
            int i5 = 0;
            while (c0002a2.hasNext()) {
                Object next = c0002a2.next();
                int i6 = i5 + 1;
                if (i5 < 0) {
                    zl5.m13018R();
                    throw null;
                }
                rv4 rv4Var6 = (rv4) next;
                boolean zM6066d = k93Var.m6066d(rv4Var6.ordinal());
                Object objM6051Q = k93Var.m6051Q();
                lb5 lb5Var2 = lb5.f19503i;
                C0002a1 c0002a3 = c0002a2;
                Object obj2 = ti1.f33974a;
                if (zM6066d || objM6051Q == obj2) {
                    int iOrdinal = rv4Var6.ordinal();
                    if (iOrdinal != 0) {
                        if (iOrdinal == 1) {
                            objM11969p = k15.m5965v(lb5Var2, jo7.m5801h(4279045389L), wn2.f38991i, null, 12);
                        } else if (iOrdinal == 2) {
                            objM11969p = k15.m5965v(lb5Var2, jo7.m5801h(4279045389L), f1875a, null, 12);
                        } else if (iOrdinal == 3) {
                            List list = v43.f36525a;
                            objM11969p = k15.m5965v(lb5Var2, jo7.m5801h(4279045389L), v43.f36525a, null, 12);
                        } else {
                            if (iOrdinal != 4) {
                                fr2.m3615n();
                                return;
                            }
                            objM11969p = k15.m5965v(lb5Var2, jo7.m5801h(4279045389L), f1876b, null, 12);
                        }
                        lb5Var = lb5Var2;
                    } else {
                        lb5Var = lb5Var2;
                        objM11969p = C0863x8.m11969p(lb5Var, sh3.f32289a, e65.f7205r);
                    }
                    k93Var.m6083l0(objM11969p);
                } else {
                    objM11969p = objM6051Q;
                    lb5Var = lb5Var2;
                    i6 = i6;
                }
                ob5 ob5Var2 = (ob5) objM11969p;
                ob5 ob5VarM7960d = ob8.m7960d(lb5Var, 1.0f);
                boolean zM6066d2 = k93Var.m6066d(rv4Var6.ordinal()) | k93Var.m6066d(rv4Var4.ordinal()) | k93Var.m6074h(obj) | k93Var.m6066d(i5);
                Object obj3 = obj;
                Object objM6051Q2 = k93Var.m6051Q();
                if (zM6066d2 || objM6051Q2 == obj2) {
                    int i7 = i5;
                    objM6051Q2 = new o42((byte) 3, i7, rv4Var6, rv4Var4, obj3);
                    i2 = i7;
                    k93Var.m6083l0(objM6051Q2);
                } else {
                    i2 = i5;
                }
                ob5 ob5VarM6766s = ld0.m6766s(ob5VarM7960d, (y73) objM6051Q2);
                boolean zM6066d3 = k93Var.m6066d(i2) | k93Var.m6074h(obj3);
                Object objM6051Q3 = k93Var.m6051Q();
                if (zM6066d3 || objM6051Q3 == obj2) {
                    objM6051Q3 = new hv3(i2, obj3, (byte) 1);
                    k93Var.m6083l0(objM6051Q3);
                }
                ob5 ob5VarMo6714D = z14.m12788B(ob5VarM6766s, (y73) objM6051Q3).mo6714D(ob5Var2);
                s15 s15VarM9036c2 = qz0.m9036c(mx0Var, false);
                ArrayList arrayList3 = obj3;
                int iHashCode2 = Long.hashCode(k93Var.f17470T);
                n16 n16VarM6082l2 = k93Var.m6082l();
                ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var, ob5VarMo6714D);
                ni1.f23866d.getClass();
                k93Var.m6071f0();
                if (k93Var.f17469S) {
                    k93Var.m6080k(w73Var);
                } else {
                    k93Var.m6089o0();
                }
                tt4.m10372G(qh1Var4, k93Var, s15VarM9036c2);
                tt4.m10372G(qh1Var3, k93Var, n16VarM6082l2);
                ml1.m7232t(iHashCode2, k93Var, qh1Var2, k93Var);
                tt4.m10372G(qh1Var, k93Var, ob5VarM11941P2);
                if (rv4Var6 != rv4Var5 || bh1Var == null) {
                    xv4Var = xv4Var3;
                } else {
                    xv4Var = xv4Var3;
                    if (xv4Var != null) {
                        if (xv4Var.f40959a.containsKey(vv4.f37614i)) {
                            k93Var.m6065c0(565042063);
                            arrayList3 = arrayList3;
                            Object obj4 = (jg8) arrayList3.get(i2);
                            boolean zM6070f = k93Var.m6070f(xv4Var);
                            Object objM6051Q4 = k93Var.m6051Q();
                            if (zM6070f || objM6051Q4 == obj2) {
                                objM6051Q4 = ae8.m271b(new py4(xv4Var, (byte) 2));
                                k93Var.m6083l0(objM6051Q4);
                            }
                            jg8 jg8Var = (jg8) objM6051Q4;
                            boolean zM6066d4 = k93Var.m6066d(rv4Var4.ordinal()) | k93Var.m6070f(obj4);
                            Object objM6051Q5 = k93Var.m6051Q();
                            if (zM6066d4 || objM6051Q5 == obj2) {
                                rv4Var4 = rv4Var4;
                                objM6051Q5 = ae8.m271b(new nt3(rv4Var4, obj4, (byte) 27));
                                k93Var.m6083l0(objM6051Q5);
                            } else {
                                rv4Var4 = rv4Var4;
                            }
                            jg8 jg8Var2 = (jg8) objM6051Q5;
                            boolean zM6070f2 = k93Var.m6070f(jg8Var);
                            Object objM6051Q6 = k93Var.m6051Q();
                            if (zM6070f2 || objM6051Q6 == obj2) {
                                objM6051Q6 = ae8.m271b(new h50(jg8Var, (byte) 13));
                                k93Var.m6083l0(objM6051Q6);
                            }
                            jg8 jg8Var3 = (jg8) objM6051Q6;
                            if (((Boolean) jg8Var2.getValue()).booleanValue()) {
                                k93Var.m6065c0(565654592);
                                Object objM6051Q7 = k93Var.m6051Q();
                                if (objM6051Q7 == obj2) {
                                    objM6051Q7 = i15.m4847q(Boolean.FALSE);
                                    k93Var.m6083l0(objM6051Q7);
                                }
                                ef5 ef5Var = (ef5) objM6051Q7;
                                if (!((Boolean) jg8Var3.getValue()).booleanValue() || ((Boolean) ef5Var.getValue()).booleanValue()) {
                                    rv4Var5 = rv4Var5;
                                    z4 = false;
                                    k93Var.m6065c0(565833741);
                                } else {
                                    k93Var.m6065c0(-258843172);
                                    Object objM6051Q8 = k93Var.m6051Q();
                                    if (objM6051Q8 == obj2) {
                                        objM6051Q8 = new lx4(ef5Var, (byte) 5);
                                        k93Var.m6083l0(objM6051Q8);
                                    }
                                    ni0.m7568q((w73) objM6051Q8, k93Var);
                                    z4 = false;
                                }
                                k93Var.m6090p(z4);
                                boolean z6 = ((Boolean) jg8Var3.getValue()).booleanValue() || ((Boolean) ef5Var.getValue()).booleanValue();
                                k93Var.m6090p(false);
                                z3 = z6;
                            } else {
                                arrayList3 = arrayList3;
                                rv4Var5 = rv4Var5;
                                k93Var.m6065c0(565920443);
                                k93Var.m6090p(false);
                                z3 = false;
                            }
                            ob5 ob5VarM7960d2 = ob8.m7960d(lb5Var, 1.0f);
                            boolean zM6070f3 = k93Var.m6070f(jg8Var);
                            Object objM6051Q9 = k93Var.m6051Q();
                            if (zM6070f3 || objM6051Q9 == obj2) {
                                objM6051Q9 = new ip0(jg8Var, (byte) 18);
                                k93Var.m6083l0(objM6051Q9);
                            }
                            ob5 ob5VarM6766s2 = ld0.m6766s(ob5VarM7960d2, (y73) objM6051Q9);
                            s15 s15VarM9036c3 = qz0.m9036c(mx0Var, false);
                            int iHashCode3 = Long.hashCode(k93Var.f17470T);
                            n16 n16VarM6082l3 = k93Var.m6082l();
                            ob5 ob5VarM11941P3 = C0863x8.m11941P(k93Var, ob5VarM6766s2);
                            k93Var.m6071f0();
                            boolean z7 = z3;
                            if (k93Var.f17469S) {
                                k93Var.m6080k(w73Var);
                            } else {
                                k93Var.m6089o0();
                            }
                            tt4.m10372G(qh1Var4, k93Var, s15VarM9036c3);
                            tt4.m10372G(qh1Var3, k93Var, n16VarM6082l3);
                            ml1.m7232t(iHashCode3, k93Var, qh1Var2, k93Var);
                            tt4.m10372G(qh1Var, k93Var, ob5VarM11941P3);
                            bh1Var = bh1Var;
                            bh1Var.mo272m(Boolean.valueOf(z7), Boolean.valueOf(((Boolean) jg8Var2.getValue()).booleanValue() && ((Boolean) jg8Var3.getValue()).booleanValue()), k93Var, Integer.valueOf((i4 >> 6) & 896));
                            k93Var.m6090p(true);
                            k93Var.m6090p(false);
                        }
                        k93Var.m6090p(true);
                        xv4Var3 = xv4Var;
                        rv4Var4 = rv4Var4;
                        c0002a2 = c0002a3;
                        rv4Var5 = rv4Var5;
                        obj = arrayList3;
                        i5 = i6;
                    }
                }
                k93Var.m6065c0(566393229);
                k93Var.m6090p(false);
                k93Var.m6090p(true);
                xv4Var3 = xv4Var;
                rv4Var4 = rv4Var4;
                c0002a2 = c0002a3;
                rv4Var5 = rv4Var5;
                obj = arrayList3;
                i5 = i6;
            }
            k93Var.m6090p(false);
            k93Var.m6090p(true);
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new os1(zy4Var, z, z2, ob5Var, bh1Var, i);
        }
    }
}

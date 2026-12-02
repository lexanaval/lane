package p000;

import android.content.ContentResolver;
import android.content.Context;
import android.content.res.Resources;
import android.os.Build;
import android.os.Trace;
import android.provider.Settings;
import android.util.Log;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class f95 {

    /* JADX INFO: renamed from: a */
    public static pr3 f9009a;

    /* JADX INFO: renamed from: b */
    public static pr3 f9010b;

    /* JADX INFO: renamed from: c */
    public static long f9011c;

    /* JADX INFO: renamed from: d */
    public static Method f9012d;

    /* JADX INFO: renamed from: A */
    public static final ArrayList m3329A(j39 j39Var, l69 l69Var) {
        Object obj;
        ArrayList arrayListM3353u = m3353u(j39Var);
        List<C0568pa> list = l69Var != null ? l69Var.f19230c : null;
        if (list == null) {
            list = wn2.f38991i;
        }
        if (list.isEmpty()) {
            return arrayListM3353u;
        }
        ArrayList arrayList = new ArrayList(yb1.m12566V(list, 10));
        for (C0568pa c0568pa : list) {
            String str = c0568pa.f26981d;
            if (nl8.m7654p0(str)) {
                str = j39Var.f15652b;
            }
            int size = arrayListM3353u.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    obj = null;
                    break;
                }
                obj = arrayListM3353u.get(i);
                i++;
                C0568pa c0568pa2 = (C0568pa) obj;
                if (z14.m12812k(c0568pa2.f26978a, c0568pa.f26978a) && z14.m12812k(c0568pa2.f26981d, str)) {
                    break;
                }
            }
            C0568pa c0568pa3 = (C0568pa) obj;
            String str2 = c0568pa.f26979b;
            if (nl8.m7654p0(str2)) {
                str2 = c0568pa3 != null ? c0568pa3.f26979b : null;
                if (str2 == null) {
                    str2 = "";
                }
            }
            String str3 = c0568pa.f26980c;
            if (nl8.m7654p0(str3)) {
                String str4 = c0568pa3 != null ? c0568pa3.f26980c : null;
                str3 = str4 != null ? str4 : "";
            }
            arrayList.add(C0568pa.m8340a(c0568pa, str2, str3, str, 1));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: B */
    public static final th9 m3330B() {
        byte[] bArr = new byte[16];
        m18.f20683a.nextBytes(bArr);
        byte b = (byte) (bArr[6] & 15);
        bArr[6] = b;
        bArr[6] = (byte) (b | 64);
        byte b2 = (byte) (bArr[8] & 63);
        bArr[8] = b2;
        bArr[8] = (byte) (b2 | 128);
        long jM3343k = m3343k(0, bArr);
        long jM3343k2 = m3343k(8, bArr);
        return (jM3343k == 0 && jM3343k2 == 0) ? th9.f33968k : new th9(jM3343k, jM3343k2);
    }

    /* JADX INFO: renamed from: C */
    public static final String m3331C(g48 g48Var) {
        return xb1.m12066q0(nv4.m7740D(0, g48Var.mo3927f()), ", ", g48Var.mo3220a() + '(', ")", new oy4(g48Var, (byte) 24), 24);
    }

    /* JADX INFO: renamed from: D */
    public static final void m3332D(int i, String str, String str2) {
        str.getClass();
        throw new IllegalArgumentException("Expected " + str2 + " at index " + i + ", but was '" + str.charAt(i) + '\'');
    }

    /* JADX INFO: renamed from: a */
    public static final void m3333a(final ex6 ex6Var, final ob5 ob5Var, k93 k93Var, final int i) {
        hj7 hj7VarM6095u;
        m83 m83Var;
        k93Var.m6067d0(-297913984);
        int i2 = (k93Var.m6066d(ex6Var.ordinal()) ? 4 : 2) | i;
        final byte b = 0;
        final byte b2 = 1;
        if (k93Var.m6053T(i2 & 1, (i2 & 19) != 18)) {
            if (ex6Var == ex6.f8569i) {
                hj7VarM6095u = k93Var.m6095u();
                if (hj7VarM6095u == null) {
                    return;
                } else {
                    m83Var = new m83(ex6Var, ob5Var, i, b) { // from class: oz6

                        /* JADX INFO: renamed from: i */
                        public final /* synthetic */ byte f26530i;

                        /* JADX INFO: renamed from: j */
                        public final /* synthetic */ ex6 f26531j;

                        /* JADX INFO: renamed from: k */
                        public final /* synthetic */ ob5 f26532k;

                        {
                            this.f26530i = b;
                        }

                        @Override // p000.m83
                        /* JADX INFO: renamed from: o */
                        public final Object mo5o(Object obj, Object obj2) {
                            byte b3 = this.f26530i;
                            dc9 dc9Var = dc9.f5870a;
                            ob5 ob5Var2 = this.f26532k;
                            ex6 ex6Var2 = this.f26531j;
                            k93 k93Var2 = (k93) obj;
                            ((Integer) obj2).getClass();
                            switch (b3) {
                                case 0:
                                    f95.m3333a(ex6Var2, ob5Var2, k93Var2, i15.m4828F(49));
                                    break;
                                default:
                                    f95.m3333a(ex6Var2, ob5Var2, k93Var2, i15.m4828F(49));
                                    break;
                            }
                            return dc9Var;
                        }
                    };
                }
            } else {
                boolean z = ex6Var == ex6.f8571k;
                lq3.m6936b(hr3.m4698b(z ? (ae2) ud2.f35448G.getValue() : (ae2) ud2.f35447F.getValue(), k93Var, 0), z ? "Lane Premium Lifetime" : "Lane Premium", ob5Var, bc1.f2455i, k93Var, 3464, 0);
            }
            hj7VarM6095u.f12920d = m83Var;
        }
        k93Var.m6056W();
        hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            m83Var = new m83(ex6Var, ob5Var, i, b2) { // from class: oz6

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ byte f26530i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ ex6 f26531j;

                /* JADX INFO: renamed from: k */
                public final /* synthetic */ ob5 f26532k;

                {
                    this.f26530i = b2;
                }

                @Override // p000.m83
                /* JADX INFO: renamed from: o */
                public final Object mo5o(Object obj, Object obj2) {
                    byte b3 = this.f26530i;
                    dc9 dc9Var = dc9.f5870a;
                    ob5 ob5Var2 = this.f26532k;
                    ex6 ex6Var2 = this.f26531j;
                    k93 k93Var2 = (k93) obj;
                    ((Integer) obj2).getClass();
                    switch (b3) {
                        case 0:
                            f95.m3333a(ex6Var2, ob5Var2, k93Var2, i15.m4828F(49));
                            break;
                        default:
                            f95.m3333a(ex6Var2, ob5Var2, k93Var2, i15.m4828F(49));
                            break;
                    }
                    return dc9Var;
                }
            };
            hj7VarM6095u.f12920d = m83Var;
        }
    }

    /* JADX WARN: Code duplicated, block: B:63:0x028b  */
    /* JADX WARN: Code duplicated, block: B:68:0x0299  */
    /* JADX INFO: renamed from: b */
    public static final void m3334b(final List list, final m83 m83Var, ob5 ob5Var, k93 k93Var, final int i) {
        int i2;
        m83 m83Var2;
        final ob5 ob5Var2;
        hj7 hj7VarM6095u;
        m83 m83Var3;
        ob5 ob5VarM2470L;
        List list2;
        boolean z;
        boolean z2;
        Object objM6051Q;
        k93 k93Var2 = k93Var;
        list.getClass();
        m83Var.getClass();
        k93Var2.m6067d0(-793124090);
        if ((i & 6) == 0) {
            i2 = i | ((i & 8) == 0 ? k93Var2.m6070f(list) : k93Var2.m6074h(list) ? 4 : 2);
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            m83Var2 = m83Var;
            i2 |= k93Var2.m6074h(m83Var2) ? 32 : 16;
        } else {
            m83Var2 = m83Var;
        }
        int i3 = i2 | 384;
        if (k93Var2.m6053T(i3 & 1, (i3 & 147) != 146)) {
            boolean zIsEmpty = list.isEmpty();
            final lb5 lb5Var = lb5.f19503i;
            if (zIsEmpty) {
                hj7VarM6095u = k93Var2.m6095u();
                if (hj7VarM6095u == null) {
                    return;
                }
                final byte b = 0;
                final m83 m83Var4 = m83Var2;
                m83Var3 = new m83() { // from class: x87
                    @Override // p000.m83
                    /* JADX INFO: renamed from: o */
                    public final Object mo5o(Object obj, Object obj2) {
                        byte b2 = b;
                        dc9 dc9Var = dc9.f5870a;
                        int i4 = i;
                        ob5 ob5Var3 = lb5Var;
                        m83 m83Var5 = m83Var4;
                        List list3 = list;
                        k93 k93Var3 = (k93) obj;
                        ((Integer) obj2).getClass();
                        int i5 = i4 | 1;
                        switch (b2) {
                            case 0:
                                f95.m3334b(list3, m83Var5, ob5Var3, k93Var3, i15.m4828F(i5));
                                break;
                            default:
                                f95.m3334b(list3, m83Var5, ob5Var3, k93Var3, i15.m4828F(i5));
                                break;
                        }
                        return dc9Var;
                    }
                };
            } else {
                q03 q03VarM1997D = cp4.m1997D(k93Var2);
                we2 we2Var = pw8.f28031a;
                lx8 lx8VarM7016e = ((lx8) k93Var2.m6078j(we2Var)).m7016e(new lx8(0L, qu4.m8959o(14), p13.f26602n, null, q03VarM1997D, 0L, null, null, 0, 0, qu4.m8959o(18), null, 16646105));
                lx8 lx8VarM7016e2 = ((lx8) k93Var2.m6078j(we2Var)).m7016e(new lx8(0L, qu4.m8959o(12), null, null, q03VarM1997D, 0L, null, null, 0, 0, qu4.m8959o(16), null, 16646109));
                zw8 zw8VarM4226E = gp4.m4226E(2, 6, 0, k93Var2);
                e42 e42Var = (e42) k93Var2.m6078j(oj1.f25525h);
                float fMo854b0 = e42Var.mo854b0(e42Var.mo849H0(2.0f) + ((int) (zw8.m13149a(zw8VarM4226E, "H\nH", lx8VarM7016e, 0L, null, null, 1020).f32984c & 4294967295L)) + ((int) (zw8.m13149a(zw8VarM4226E, "H\nH", lx8VarM7016e2, 0L, null, null, 1020).f32984c & 4294967295L)));
                Object objM6051Q2 = k93Var2.m6051Q();
                C0769up c0769up = ti1.f33974a;
                if (objM6051Q2 == c0769up) {
                    objM6051Q2 = i15.m4847q(Boolean.FALSE);
                    k93Var2.m6083l0(objM6051Q2);
                }
                ef5 ef5Var = (ef5) objM6051Q2;
                if (((Boolean) ef5Var.getValue()).booleanValue()) {
                    k93Var2.m6065c0(-1983000338);
                    k93Var2.m6090p(false);
                    ob5VarM2470L = lb5Var;
                } else {
                    k93Var2.m6065c0(-1982999522);
                    Object objM6051Q3 = k93Var2.m6051Q();
                    if (objM6051Q3 == c0769up) {
                        objM6051Q3 = new v26(ef5Var, (byte) 14);
                        k93Var2.m6083l0(objM6051Q3);
                    }
                    ob5VarM2470L = ds7.m2470L(lb5Var, (y73) objM6051Q3);
                    k93Var2.m6090p(false);
                }
                xc1 xc1VarM11457a = wc1.m11457a(r00.f29642c, fv7.f10117v, k93Var2, 0);
                int iHashCode = Long.hashCode(k93Var2.f17470T);
                n16 n16VarM6082l = k93Var2.m6082l();
                ob5 ob5VarM11941P = C0863x8.m11941P(k93Var2, ob5VarM2470L);
                ni1.f23866d.getClass();
                k93Var2.m6071f0();
                if (k93Var2.f17469S) {
                    k93Var2.m6080k(te4.f33812a0);
                } else {
                    k93Var2.m6089o0();
                }
                tt4.m10372G(fv7.f10075F, k93Var2, xc1VarM11457a);
                tt4.m10372G(fv7.f10074E, k93Var2, n16VarM6082l);
                tt4.m10372G(fv7.f10076G, k93Var2, Integer.valueOf(iHashCode));
                tt4.m10369D(k93Var2);
                tt4.m10372G(fv7.f10073D, k93Var2, ob5VarM11941P);
                ob5 ob5VarM7964h = ob8.m7964h(ob8.m7962f(lb5Var, 1.0f), 0.5f);
                long j = bc1.f2451e;
                qz0.m9034a(C0863x8.m11969p(ob5VarM7964h, bc1.m1005c(0.07f, j), e65.f7205r), k93Var2, 6);
                xo4.m12268c(k93Var2, ob8.m7964h(lb5Var, 18.0f));
                String strM2880a = ec4.m2880a((dl8) kk8.f18133D0.getValue(), new Object[0], k93Var2);
                q03 q03VarM1996C = cp4.m1996C(k93Var2);
                long jM8959o = qu4.m8959o(16);
                long jM8959o2 = qu4.m8959o(22);
                Object objM6051Q4 = k93Var2.m6051Q();
                if (objM6051Q4 == c0769up) {
                    objM6051Q4 = new h67((byte) 26);
                    k93Var2.m6083l0(objM6051Q4);
                }
                boolean z3 = false;
                pw8.m8565b(strM2880a, e38.m2744b(lb5Var, false, (y73) objM6051Q4), j, jM8959o, null, null, q03VarM1996C, 0L, null, null, jM8959o2, 0, false, 0, 0, null, null, k93Var, 24960, 48, 259944);
                k93Var2 = k93Var;
                xo4.m12268c(k93Var2, ob8.m7964h(lb5Var, 16.0f));
                C0964zz c0964zz = new C0964zz(12.0f, true, new fr2((byte) 3));
                if ((i3 & 14) != 4) {
                    list2 = list;
                    if ((i3 & 8) == 0 || !k93Var2.m6074h(list2)) {
                        z = false;
                    }
                    boolean zM6070f = z | k93Var2.m6070f(lx8VarM7016e) | k93Var2.m6070f(lx8VarM7016e2) | k93Var2.m6064c(fMo854b0);
                    if ((i3 & 112) == 32) {
                        z3 = true;
                    }
                    z2 = zM6070f | z3;
                    objM6051Q = k93Var2.m6051Q();
                    if (z2 || objM6051Q == c0769up) {
                        objM6051Q = new y87(list2, lx8VarM7016e, lx8VarM7016e2, fMo854b0, m83Var, ef5Var);
                        k93Var2.m6083l0(objM6051Q);
                    }
                    zl5.m13027f(null, null, null, c0964zz, null, null, false, null, (y73) objM6051Q, k93Var2, 24576, 495);
                    k93Var2.m6090p(true);
                    ob5Var2 = lb5Var;
                } else {
                    list2 = list;
                }
                z = true;
                boolean zM6070f2 = z | k93Var2.m6070f(lx8VarM7016e) | k93Var2.m6070f(lx8VarM7016e2) | k93Var2.m6064c(fMo854b0);
                if ((i3 & 112) == 32) {
                    z3 = true;
                }
                z2 = zM6070f2 | z3;
                objM6051Q = k93Var2.m6051Q();
                if (z2) {
                    objM6051Q = new y87(list2, lx8VarM7016e, lx8VarM7016e2, fMo854b0, m83Var, ef5Var);
                    k93Var2.m6083l0(objM6051Q);
                } else {
                    objM6051Q = new y87(list2, lx8VarM7016e, lx8VarM7016e2, fMo854b0, m83Var, ef5Var);
                    k93Var2.m6083l0(objM6051Q);
                }
                zl5.m13027f(null, null, null, c0964zz, null, null, false, null, (y73) objM6051Q, k93Var2, 24576, 495);
                k93Var2.m6090p(true);
                ob5Var2 = lb5Var;
            }
            hj7VarM6095u.f12920d = m83Var3;
        }
        k93Var2.m6056W();
        ob5Var2 = ob5Var;
        hj7VarM6095u = k93Var2.m6095u();
        if (hj7VarM6095u != null) {
            final byte b2 = 1;
            m83Var3 = new m83() { // from class: x87
                @Override // p000.m83
                /* JADX INFO: renamed from: o */
                public final Object mo5o(Object obj, Object obj2) {
                    byte b3 = b2;
                    dc9 dc9Var = dc9.f5870a;
                    int i4 = i;
                    ob5 ob5Var3 = ob5Var2;
                    m83 m83Var5 = m83Var;
                    List list3 = list;
                    k93 k93Var3 = (k93) obj;
                    ((Integer) obj2).getClass();
                    int i5 = i4 | 1;
                    switch (b3) {
                        case 0:
                            f95.m3334b(list3, m83Var5, ob5Var3, k93Var3, i15.m4828F(i5));
                            break;
                        default:
                            f95.m3334b(list3, m83Var5, ob5Var3, k93Var3, i15.m4828F(i5));
                            break;
                    }
                    return dc9Var;
                }
            };
            hj7VarM6095u.f12920d = m83Var3;
        }
    }

    /* JADX INFO: renamed from: c */
    public static final void m3335c(w87 w87Var, boolean z, lx8 lx8Var, lx8 lx8Var2, float f, w73 w73Var, ob5 ob5Var, k93 k93Var, int i) {
        lb5 lb5Var;
        boolean z2;
        qh1 qh1Var;
        qh1 qh1Var2;
        k93 k93Var2 = k93Var;
        k93Var2.m6067d0(2033655698);
        int i2 = i | (k93Var2.m6070f(w87Var) ? 4 : 2) | (k93Var2.m6072g(z) ? 32 : 16) | (k93Var2.m6070f(lx8Var) ? 256 : 128) | (k93Var2.m6070f(lx8Var2) ? 2048 : 1024) | (k93Var2.m6064c(f) ? 16384 : 8192) | (k93Var2.m6074h(w73Var) ? 131072 : 65536);
        if (k93Var2.m6053T(i2 & 1, (599187 & i2) != 599186)) {
            ob5 ob5VarM2498q = ds7.m2498q(ob5Var, false, ec4.m2880a((dl8) kk8.f18130C.getValue(), new Object[]{w87Var.f38365b}, k93Var2), new tr7(0), w73Var, 9);
            C0964zz c0964zz = new C0964zz(10.0f, true, new fr2((byte) 3));
            kx0 kx0Var = fv7.f10117v;
            xc1 xc1VarM11457a = wc1.m11457a(c0964zz, kx0Var, k93Var2, 6);
            int iHashCode = Long.hashCode(k93Var2.f17470T);
            n16 n16VarM6082l = k93Var2.m6082l();
            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var2, ob5VarM2498q);
            ni1.f23866d.getClass();
            k93Var2.m6071f0();
            boolean z3 = k93Var2.f17469S;
            dc4 dc4Var = te4.f33812a0;
            if (z3) {
                k93Var2.m6080k(dc4Var);
            } else {
                k93Var2.m6089o0();
            }
            qh1 qh1Var3 = fv7.f10075F;
            tt4.m10372G(qh1Var3, k93Var2, xc1VarM11457a);
            qh1 qh1Var4 = fv7.f10074E;
            tt4.m10372G(qh1Var4, k93Var2, n16VarM6082l);
            Integer numValueOf = Integer.valueOf(iHashCode);
            qh1 qh1Var5 = fv7.f10076G;
            tt4.m10372G(qh1Var5, k93Var2, numValueOf);
            tt4.m10369D(k93Var2);
            qh1 qh1Var6 = fv7.f10073D;
            tt4.m10372G(qh1Var6, k93Var2, ob5VarM11941P);
            lb5 lb5Var2 = lb5.f19503i;
            ob5 ob5VarM11969p = C0863x8.m11969p(e72.m2814h(ob8.m7964h(ob8.m7962f(lb5Var2, 1.0f), 164.0f), ot7.m8136b(16.0f)), jo7.m5801h(4280492835L), e65.f7205r);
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
            tt4.m10372G(qh1Var3, k93Var2, s15VarM9036c);
            tt4.m10372G(qh1Var4, k93Var2, n16VarM6082l2);
            ml1.m7232t(iHashCode2, k93Var2, qh1Var5, k93Var2);
            tt4.m10372G(qh1Var6, k93Var2, ob5VarM11941P2);
            lq3.m6935a(yy4.m12763q(), null, ob8.m7970n(lb5Var2, 36.0f), jo7.m5801h(4286940549L), k93Var2, 3504, 0);
            if (!z || nl8.m7654p0(w87Var.f38366c)) {
                lb5Var = lb5Var2;
                z2 = false;
                qh1Var = qh1Var6;
                qh1Var2 = qh1Var5;
                k93Var2.m6065c0(1842195380);
                k93Var2.m6090p(false);
            } else {
                k93Var2.m6065c0(1841954696);
                lb5Var = lb5Var2;
                z2 = false;
                qh1Var2 = qh1Var5;
                qh1Var = qh1Var6;
                l14.m6457d(w87Var.f38366c, null, ob8.m7960d(lb5Var2, 1.0f), null, null, null, tm1.f34371a, 0.0f, null, 0, false, null, k93Var, 12583344, 0, 8056);
                k93Var2 = k93Var;
                k93Var2.m6090p(false);
            }
            k93Var2.m6090p(true);
            ob5 ob5VarM7966j = ob8.m7966j(lb5Var, f, 0.0f, 2);
            xc1 xc1VarM11457a2 = wc1.m11457a(new C0964zz(2.0f, true, new fr2((byte) 3)), kx0Var, k93Var2, 6);
            int iHashCode3 = Long.hashCode(k93Var2.f17470T);
            n16 n16VarM6082l3 = k93Var2.m6082l();
            ob5 ob5VarM11941P3 = C0863x8.m11941P(k93Var2, ob5VarM7966j);
            k93Var2.m6071f0();
            if (k93Var2.f17469S) {
                k93Var2.m6080k(dc4Var);
            } else {
                k93Var2.m6089o0();
            }
            tt4.m10372G(qh1Var3, k93Var2, xc1VarM11457a2);
            tt4.m10372G(qh1Var4, k93Var2, n16VarM6082l3);
            ml1.m7232t(iHashCode3, k93Var2, qh1Var2, k93Var2);
            tt4.m10372G(qh1Var, k93Var2, ob5VarM11941P3);
            pw8.m8565b(w87Var.f38365b, ob8.m7962f(lb5Var, 1.0f), bc1.f2451e, 0L, null, null, null, 0L, null, null, 0L, 2, false, 2, 0, null, lx8Var, k93Var, 432, ((i2 << 15) & 29360128) | 24960, 110584);
            k93Var2 = k93Var;
            if (nl8.m7654p0(w87Var.f38367d)) {
                k93Var2.m6065c0(-490866652);
                k93Var2.m6090p(z2);
            } else {
                k93Var2.m6065c0(-491123673);
                pw8.m8565b(w87Var.f38367d, null, jo7.m5801h(4286940549L), 0L, null, null, null, 0L, null, null, 0L, 2, false, 2, 0, null, lx8Var2, k93Var, 384, ((i2 << 12) & 29360128) | 24960, 110586);
                k93Var2 = k93Var;
                k93Var2.m6090p(z2);
            }
            k93Var2.m6090p(true);
            k93Var2.m6090p(true);
        } else {
            k93Var2.m6056W();
        }
        hj7 hj7VarM6095u = k93Var2.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new ns1(w87Var, z, lx8Var, lx8Var2, f, w73Var, ob5Var, i);
        }
    }

    /* JADX INFO: renamed from: d */
    public static final jt7 m3336d(float f, float f2, float f3, float f4, float f5, float f6) {
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(f5)) << 32) | (((long) Float.floatToRawIntBits(f6)) & 4294967295L);
        return new jt7(f, f2, f3, f4, jFloatToRawIntBits, jFloatToRawIntBits, jFloatToRawIntBits, jFloatToRawIntBits);
    }

    /* JADX INFO: renamed from: e */
    public static void m3337e(String str) {
        if (str.length() > 127) {
            str = str.substring(0, 127);
        }
        Trace.beginSection(str);
    }

    /* JADX INFO: renamed from: f */
    public static final void m3338f(y73 y73Var, Object obj, qo1 qo1Var) {
        sf1 sf1Var = null;
        try {
            y73Var.mo37c(obj);
        } catch (Throwable th) {
            sf1Var = new sf1("Exception in undelivered element handler for " + obj, th);
        }
        if (sf1Var != null) {
            l14.m6475w(qo1Var, sf1Var);
        }
    }

    /* JADX INFO: renamed from: g */
    public static m99 m3339g(String str, n99 n99Var) {
        List list;
        String string;
        str.getClass();
        n99Var.getClass();
        String strM7631D0 = nl8.m7631D0(str, "<", str);
        int iM7656r0 = nl8.m7656r0(6, strM7631D0, ">");
        if (iM7656r0 != -1) {
            strM7631D0 = strM7631D0.substring(0, iM7656r0);
        }
        List listM7628A0 = nl8.m7628A0(strM7631D0, new String[]{","});
        r99 r99Var = n99Var.f23464b;
        List listM12056g0 = null;
        if (r99Var != null && (list = r99Var.f30189b) != null) {
            ArrayList arrayList = new ArrayList(yb1.m12566V(list, 10));
            int i = 0;
            for (Object obj : list) {
                int i2 = i + 1;
                if (i < 0) {
                    zl5.m13018R();
                    throw null;
                }
                d74 d74Var = (d74) obj;
                String str2 = (String) xb1.m12061l0(i, listM7628A0);
                if (str2 == null || (string = nl8.m7639L0(str2).toString()) == null) {
                    string = "";
                }
                r99 r99Var2 = d74Var.f5631b;
                r64 r64Var = r99Var2 != null ? r99Var2.f30188a : null;
                p91 p91Var = r64Var instanceof p91 ? (p91) r64Var : null;
                arrayList.add(p91Var == null ? null : m3339g(string, new n99(p91Var, r99Var2)));
                i = i2;
            }
            listM12056g0 = xb1.m12056g0(arrayList);
        }
        if (listM12056g0 == null) {
            listM12056g0 = wn2.f38991i;
        }
        int iM7652n0 = nl8.m7652n0(str, "<", 0, false, 6);
        if (iM7652n0 != -1) {
            str = str.substring(0, iM7652n0);
        }
        return new m99(str, listM12056g0, n99Var);
    }

    /* JADX INFO: renamed from: h */
    public static qi5 m3340h(ti5 ti5Var) {
        Iterator it = d48.m2224E0(new yx4((byte) 23), ti5Var).iterator();
        if (!it.hasNext()) {
            px7.m8571h("Sequence is empty.");
            return null;
        }
        Object next = it.next();
        while (it.hasNext()) {
            next = it.next();
        }
        return (qi5) next;
    }

    /* JADX INFO: renamed from: i */
    public static final String m3341i(String str) {
        long j = -3750763034362895579L;
        for (byte b : ul8.m10753Q(str)) {
            j = (j ^ (((long) b) & 255)) * 1099511628211L;
        }
        vv6.m11125k(16);
        return jt4.m5874v(16, j);
    }

    /* JADX INFO: renamed from: j */
    public static final void m3342j(long j, byte[] bArr, int i, int i2, int i3) {
        int i4 = 7 - i2;
        int i5 = 8 - i3;
        if (i5 > i4) {
            return;
        }
        while (true) {
            int i6 = qf3.f28703a[(int) ((j >> (i4 << 3)) & 255)];
            int i7 = i + 1;
            bArr[i] = (byte) (i6 >> 8);
            i += 2;
            bArr[i7] = (byte) i6;
            if (i4 == i5) {
                return;
            } else {
                i4--;
            }
        }
    }

    /* JADX INFO: renamed from: k */
    public static final long m3343k(int i, byte[] bArr) {
        return ((((long) bArr[i]) & 255) << 56) | ((((long) bArr[i + 1]) & 255) << 48) | ((((long) bArr[i + 2]) & 255) << 40) | ((((long) bArr[i + 3]) & 255) << 32) | ((((long) bArr[i + 4]) & 255) << 24) | ((((long) bArr[i + 5]) & 255) << 16) | ((((long) bArr[i + 6]) & 255) << 8) | (((long) bArr[i + 7]) & 255);
    }

    /* JADX INFO: renamed from: l */
    public static final pr3 m3344l() {
        pr3 pr3Var = f9010b;
        if (pr3Var != null) {
            return pr3Var;
        }
        or3 or3Var = new or3("Outlined.PersonOutline", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = hi9.f12865a;
        te8 te8Var = new te8(bc1.f2448b);
        vk1 vk1VarM7216d = ml1.m7216d(12.0f, 5.9f);
        vk1VarM7216d.m11066y(1.16f, 0.0f, 2.1f, 0.94f, 2.1f, 2.1f);
        vk1VarM7216d.m11056J(-0.94f, 2.1f, -2.1f, 2.1f);
        vk1VarM7216d.m11055I(9.9f, 9.16f, 9.9f, 8.0f);
        vk1VarM7216d.m11056J(0.94f, -2.1f, 2.1f, -2.1f);
        vk1VarM7216d.m11053G(0.0f, 9.0f);
        vk1VarM7216d.m11066y(2.97f, 0.0f, 6.1f, 1.46f, 6.1f, 2.1f);
        vk1VarM7216d.m11061O(1.1f);
        vk1VarM7216d.m11049C(5.9f, 18.1f);
        vk1VarM7216d.m11049C(5.9f, 17.0f);
        vk1VarM7216d.m11066y(0.0f, -0.64f, 3.13f, -2.1f, 6.1f, -2.1f);
        vk1VarM7216d.m11052F(12.0f, 4.0f);
        vk1VarM7216d.m11065x(9.79f, 4.0f, 8.0f, 5.79f, 8.0f, 8.0f);
        vk1VarM7216d.m11056J(1.79f, 4.0f, 4.0f, 4.0f);
        vk1VarM7216d.m11056J(4.0f, -1.79f, 4.0f, -4.0f);
        vk1VarM7216d.m11056J(-1.79f, -4.0f, -4.0f, -4.0f);
        vk1VarM7216d.m11064w();
        vk1VarM7216d.m11052F(12.0f, 13.0f);
        vk1VarM7216d.m11066y(-2.67f, 0.0f, -8.0f, 1.34f, -8.0f, 4.0f);
        vk1VarM7216d.m11061O(3.0f);
        vk1VarM7216d.m11048B(16.0f);
        vk1VarM7216d.m11061O(-3.0f);
        vk1VarM7216d.m11066y(0.0f, -2.66f, -5.33f, -4.0f, -8.0f, -4.0f);
        vk1VarM7216d.m11064w();
        or3.m8122d(or3Var, (ArrayList) vk1VarM7216d.f37208i, te8Var);
        pr3 pr3VarM8125e = or3Var.m8125e();
        f9010b = pr3VarM8125e;
        return pr3VarM8125e;
    }

    /* JADX INFO: renamed from: m */
    public static final C0699st m3345m(bw8 bw8Var) {
        C0699st c0699st = bw8Var.f3361a;
        long j = bw8Var.f3362b;
        c0699st.getClass();
        return c0699st.subSequence(dx8.m2614g(j), dx8.m2613f(j));
    }

    /* JADX INFO: renamed from: n */
    public static final String m3346n(int i, k93 k93Var) {
        k93Var.m6078j(AbstractC0097ck.f4512a);
        return ((Resources) k93Var.m6078j(AbstractC0097ck.f4514c)).getString(i);
    }

    /* JADX INFO: renamed from: o */
    public static final C0699st m3347o(bw8 bw8Var, int i) {
        C0699st c0699st = bw8Var.f3361a;
        C0699st c0699st2 = bw8Var.f3361a;
        long j = bw8Var.f3362b;
        int iM2613f = dx8.m2613f(j);
        int iM2613f2 = dx8.m2613f(j);
        int length = iM2613f2 + i;
        if (((iM2613f2 ^ length) & (i ^ length)) < 0) {
            length = c0699st2.f32825j.length();
        }
        return c0699st.subSequence(iM2613f, Math.min(length, c0699st2.f32825j.length()));
    }

    /* JADX INFO: renamed from: p */
    public static final C0699st m3348p(bw8 bw8Var, int i) {
        C0699st c0699st = bw8Var.f3361a;
        long j = bw8Var.f3362b;
        int iM2614g = dx8.m2614g(j);
        int i2 = iM2614g - i;
        if (((i ^ iM2614g) & (iM2614g ^ i2)) < 0) {
            i2 = 0;
        }
        return c0699st.subSequence(Math.max(0, i2), dx8.m2614g(j));
    }

    /* JADX INFO: renamed from: q */
    public static final int m3349q(g48 g48Var, g48[] g48VarArr) {
        g48VarArr.getClass();
        int iHashCode = (g48Var.mo3220a().hashCode() * 31) + Arrays.hashCode(g48VarArr);
        int iMo3927f = g48Var.mo3927f();
        int i = 1;
        while (true) {
            int iHashCode2 = 0;
            if (!(iMo3927f > 0)) {
                break;
            }
            int i2 = iMo3927f - 1;
            int i3 = i * 31;
            String strMo3220a = g48Var.mo537j(g48Var.mo3927f() - iMo3927f).mo3220a();
            if (strMo3220a != null) {
                iHashCode2 = strMo3220a.hashCode();
            }
            i = i3 + iHashCode2;
            iMo3927f = i2;
        }
        int iMo3927f2 = g48Var.mo3927f();
        int iHashCode3 = 1;
        while (true) {
            if (!(iMo3927f2 > 0)) {
                return (((iHashCode * 31) + i) * 31) + iHashCode3;
            }
            int i4 = iMo3927f2 - 1;
            int i5 = iHashCode3 * 31;
            yy4 yy4VarMo536e = g48Var.mo537j(g48Var.mo3927f() - iMo3927f2).mo536e();
            iHashCode3 = i5 + (yy4VarMo536e != null ? yy4VarMo536e.hashCode() : 0);
            iMo3927f2 = i4;
        }
    }

    /* JADX INFO: renamed from: r */
    public static boolean m3350r() {
        if (Build.VERSION.SDK_INT >= 29) {
            return b19.m827a();
        }
        try {
            Method method = f9012d;
            if (method == null) {
                f9011c = Trace.class.getField("TRACE_TAG_APP").getLong(null);
                method = Trace.class.getMethod("isTagEnabled", Long.TYPE);
                f9012d = method;
            }
            return ((Boolean) method.invoke(null, Long.valueOf(f9011c))).booleanValue();
        } catch (Exception e) {
            if (!(e instanceof InvocationTargetException)) {
                Log.v("Trace", "Unable to call isTagEnabled via reflection", e);
                return false;
            }
            Throwable cause = e.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            throw new RuntimeException(cause);
        }
    }

    /* JADX INFO: renamed from: s */
    public static boolean m3351s(int i) {
        int type = Character.getType(i);
        return type == 23 || type == 20 || type == 22 || type == 30 || type == 29 || type == 24 || type == 21;
    }

    /* JADX INFO: renamed from: t */
    public static final boolean m3352t(jt7 jt7Var) {
        long j = jt7Var.f16774e;
        return (j >>> 32) == (4294967295L & j) && j == jt7Var.f16775f && j == jt7Var.f16776g && j == jt7Var.f16777h;
    }

    /* JADX INFO: renamed from: u */
    public static final ArrayList m3353u(j39 j39Var) {
        String str;
        List listM5502b = j39Var.m5502b();
        String str2 = j39Var.f15654d;
        ArrayList arrayList = new ArrayList();
        for (Object obj : listM5502b) {
            if (!nl8.m7654p0((String) obj)) {
                arrayList.add(obj);
            }
        }
        List listM12040T0 = xb1.m12040T0(xb1.m12044X0(arrayList));
        int i = 0;
        List listM7664z0 = nl8.m7664z0(str2, new char[]{','});
        ArrayList arrayList2 = new ArrayList(yb1.m12566V(listM7664z0, 10));
        Iterator it = listM7664z0.iterator();
        while (it.hasNext()) {
            arrayList2.add(nl8.m7639L0((String) it.next()).toString());
        }
        if (arrayList2.size() != listM12040T0.size()) {
            arrayList2 = null;
        }
        ArrayList arrayList3 = new ArrayList(yb1.m12566V(listM12040T0, 10));
        for (Object obj2 : listM12040T0) {
            int i2 = i + 1;
            if (i < 0) {
                zl5.m13018R();
                throw null;
            }
            String str3 = (String) obj2;
            String str4 = "";
            if (listM12040T0.size() == 1) {
                str = str2;
            } else {
                str = arrayList2 != null ? (String) xb1.m12061l0(i, arrayList2) : null;
                if (str == null) {
                    str = "";
                }
            }
            String str5 = (String) xb1.m12061l0(i, j39Var.f15662l);
            if (str5 != null) {
                str4 = str5;
            }
            arrayList3.add(new C0568pa(str3, str, str4, j39Var.f15652b));
            i = i2;
        }
        return arrayList3;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0080  */
    /* JADX INFO: renamed from: v */
    public static final f78 m3354v(f78 f78Var, f78 f78Var2, float f) {
        float fM4843m = i15.m4843m(f78Var.f8940a, f78Var2.f8940a, f);
        float fM4843m2 = i15.m4843m(f78Var.f8941b, f78Var2.f8941b, f);
        long j = f78Var.f8942c;
        long j2 = f78Var2.f8942c;
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(i15.m4843m(ib2.m4924a(j), ib2.m4924a(j2), f))) << 32) | (((long) Float.floatToRawIntBits(i15.m4843m(ib2.m4925b(j), ib2.m4925b(j2), f))) & 4294967295L);
        long jM5779B = jo7.m5779B(f78Var.f8944e, f78Var2.f8944e, f);
        Object obj = f78Var.f8945f;
        Object obj2 = f78Var2.f8945f;
        if (!z14.m12812k(obj, obj2)) {
            Object objMo4656b = obj instanceof q14 ? ((q14) obj).mo4656b(f, obj2) : null;
            if (objMo4656b == null && (obj2 instanceof q14)) {
                objMo4656b = ((q14) obj2).mo4656b(1.0f - f, obj);
            }
            if (objMo4656b != null) {
                obj = objMo4656b;
            } else if (f >= 0.5f) {
                obj = obj2;
            }
        } else if (f >= 0.5f) {
            obj = obj2;
        }
        o01 o01Var = obj instanceof o01 ? (o01) obj : null;
        float fM4843m3 = i15.m4843m(f78Var.f8946g, f78Var2.f8946g, f);
        if (f >= 0.5f) {
            f78Var = f78Var2;
        }
        return new f78(fM4843m, fM4843m2, jFloatToRawIntBits, jM5779B, o01Var, fM4843m3, f78Var.f8943d);
    }

    /* JADX INFO: renamed from: w */
    public static final ArrayList m3355w(j39 j39Var, l69 l69Var) {
        j39Var.getClass();
        ArrayList arrayListM3329A = m3329A(j39Var, l69Var);
        ArrayList arrayList = new ArrayList();
        int size = arrayListM3329A.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayListM3329A.get(i2);
            i2++;
            if (!nl8.m7654p0(((C0568pa) obj).f26978a)) {
                arrayList.add(obj);
            }
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList2 = new ArrayList();
        int size2 = arrayList.size();
        while (i < size2) {
            Object obj2 = arrayList.get(i);
            i++;
            C0568pa c0568pa = (C0568pa) obj2;
            if (hashSet.add(new ox5(c0568pa.f26981d, c0568pa.f26978a))) {
                arrayList2.add(obj2);
            }
        }
        return arrayList2.isEmpty() ? m3353u(j39Var) : arrayList2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.util.ArrayList] */
    /* JADX INFO: renamed from: x */
    public static final ih6 m3356x(j39 j39Var, l69 l69Var) {
        ?? arrayList;
        j39Var.getClass();
        String str = j39Var.f15654d;
        ArrayList arrayListM3329A = m3329A(j39Var, l69Var);
        List list = l69Var != null ? l69Var.f19230c : null;
        int i = 0;
        boolean z = list == null || list.isEmpty();
        if (!z) {
            ArrayList arrayList2 = new ArrayList(yb1.m12566V(arrayListM3329A, 10));
            int size = arrayListM3329A.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayListM3329A.get(i2);
                i2++;
                arrayList2.add(((C0568pa) obj).f26979b);
            }
            ArrayList arrayList3 = new ArrayList();
            int size2 = arrayList2.size();
            int i3 = 0;
            while (i3 < size2) {
                Object obj2 = arrayList2.get(i3);
                i3++;
                if (!nl8.m7654p0((String) obj2)) {
                    arrayList3.add(obj2);
                }
            }
            String strM12066q0 = xb1.m12066q0(arrayList3, ", ", null, null, null, 62);
            if (!nl8.m7654p0(strM12066q0)) {
                str = strM12066q0;
            }
        }
        if (z) {
            arrayList = j39Var.f15662l;
        } else {
            ArrayList arrayList4 = new ArrayList(yb1.m12566V(arrayListM3329A, 10));
            int size3 = arrayListM3329A.size();
            int i4 = 0;
            while (i4 < size3) {
                Object obj3 = arrayListM3329A.get(i4);
                i4++;
                arrayList4.add(((C0568pa) obj3).f26980c);
            }
            arrayList = new ArrayList();
            int size4 = arrayList4.size();
            while (i < size4) {
                Object obj4 = arrayList4.get(i);
                i++;
                if (!nl8.m7654p0((String) obj4)) {
                    arrayList.add(obj4);
                }
            }
        }
        return new ih6(j39Var, str, arrayList, m3355w(j39Var, l69Var));
    }

    /* JADX INFO: renamed from: y */
    public static final boolean m3357y(k93 k93Var) {
        ContentResolver contentResolver = ((Context) k93Var.m6078j(AbstractC0097ck.f4513b)).getContentResolver();
        boolean zM6070f = k93Var.m6070f(contentResolver);
        Object objM6051Q = k93Var.m6051Q();
        Object obj = ti1.f33974a;
        if (zM6070f || objM6051Q == obj) {
            objM6051Q = i15.m4847q(Boolean.valueOf(m3358z(contentResolver)));
            k93Var.m6083l0(objM6051Q);
        }
        ef5 ef5Var = (ef5) objM6051Q;
        boolean zM6070f2 = k93Var.m6070f(ef5Var) | k93Var.m6074h(contentResolver);
        Object objM6051Q2 = k93Var.m6051Q();
        if (zM6070f2 || objM6051Q2 == obj) {
            objM6051Q2 = new a90(contentResolver, ef5Var, (byte) 1);
            k93Var.m6083l0(objM6051Q2);
        }
        ni0.m7542b(contentResolver, (y73) objM6051Q2, k93Var);
        return ((Boolean) ef5Var.getValue()).booleanValue();
    }

    /* JADX INFO: renamed from: z */
    public static final boolean m3358z(ContentResolver contentResolver) {
        return Settings.Global.getFloat(contentResolver, "animator_duration_scale", 1.0f) == 0.0f;
    }
}

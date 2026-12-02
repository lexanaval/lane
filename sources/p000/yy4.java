package p000;

import android.os.Build;
import android.text.Spanned;
import android.view.View;
import android.view.Window;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.text.BreakIterator;
import java.util.ArrayList;
import java.util.List;
import java.util.TreeMap;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class yy4 {

    /* JADX INFO: renamed from: b */
    public static pr3 f42527b;

    /* JADX INFO: renamed from: c */
    public static pr3 f42528c;

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ byte f42529a;

    public /* synthetic */ yy4(byte b) {
        this.f42529a = b;
    }

    /* JADX INFO: renamed from: A */
    public static final void m12747A(byte b, long j) throws eb1 {
        switch (b) {
            case 24:
                if (j < 24) {
                    throw new eb1(ml1.m7222j(j, "Integer value ", " after add info could have been represented in 0 additional bytes, but used 1"));
                }
                return;
            case 25:
                if (j < 256) {
                    throw new eb1(ml1.m7222j(j, "Integer value ", " after add info could have been represented in 0-1 additional bytes, but used 2"));
                }
                return;
            case 26:
                if (j < 65536) {
                    throw new eb1(ml1.m7222j(j, "Integer value ", " after add info could have been represented in 0-2 additional bytes, but used 4"));
                }
                return;
            case 27:
                if (j < 4294967296L) {
                    throw new eb1(ml1.m7222j(j, "Integer value ", " after add info could have been represented in 0-4 additional bytes, but used 8"));
                }
                return;
            default:
                return;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final void m12748a(hd4 hd4Var, y73 y73Var, y73 y73Var2, gy5 gy5Var, w73 w73Var, boolean z, ob5 ob5Var, k93 k93Var, int i) {
        w73 w73Var2;
        y73Var.getClass();
        y73Var2.getClass();
        w73Var.getClass();
        k93Var.m6067d0(-363150650);
        int i2 = i | (k93Var.m6070f(hd4Var) ? 4 : 2) | (k93Var.m6074h(y73Var) ? 32 : 16) | (k93Var.m6074h(y73Var2) ? 256 : 128) | (k93Var.m6070f(gy5Var) ? 2048 : 1024) | (k93Var.m6072g(z) ? 131072 : 65536) | (k93Var.m6070f(ob5Var) ? 1048576 : 524288);
        if (k93Var.m6053T(i2 & 1, (599187 & i2) != 599186)) {
            WeakHashMap weakHashMap = nn9.f24117w;
            C0363jr c0363jr = s05.m9513l(k93Var).f24122e;
            ob5 ob5VarM7531R = ni0.m7531R(ob5Var, 24.0f, 0.0f, 2);
            boolean zM6070f = k93Var.m6070f(c0363jr) | ((458752 & i2) == 131072) | ((i2 & 7168) == 2048);
            Object objM6051Q = k93Var.m6051Q();
            if (zM6070f || objM6051Q == ti1.f33974a) {
                w73Var2 = w73Var;
                objM6051Q = new C0435lp(c0363jr, z, w73Var2, gy5Var);
                k93Var.m6083l0(objM6051Q);
            } else {
                w73Var2 = w73Var;
            }
            gd4.m4038b(hd4Var, y73Var, y73Var2, jo7.m5782E(ob5VarM7531R, (y73) objM6051Q), k93Var, i2 & 1022);
        } else {
            w73Var2 = w73Var;
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new xy4(hd4Var, y73Var, y73Var2, gy5Var, w73Var2, z, ob5Var, i);
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m12749b(pz6 pz6Var, w73 w73Var, w73 w73Var2, k93 k93Var, int i) {
        int i2;
        k93Var.m6067d0(-1922693103);
        if ((i & 6) == 0) {
            i2 = (k93Var.m6066d(pz6Var.ordinal()) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= k93Var.m6074h(w73Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= k93Var.m6074h(w73Var2) ? 256 : 128;
        }
        if (k93Var.m6053T(i2 & 1, (i2 & 147) != 146)) {
            AbstractC0841wn.m11590b(fv7.f10106k, new ru6(30, false, false), e72.m2831y(763255860, new rw6(pz6Var, w73Var, w73Var2, (byte) 0), k93Var), k93Var, 27654);
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new C0727tk((Object) pz6Var, w73Var, (Object) w73Var2, i, (byte) 21);
        }
    }

    /* JADX INFO: renamed from: c */
    public static final void m12750c(int i, long j, k93 k93Var, ob5 ob5Var, String str, boolean z) {
        ob5 ob5Var2;
        k93 k93Var2;
        final ke6 ke6Var;
        boolean z2;
        final boolean z3 = z;
        str.getClass();
        k93Var.m6067d0(571061981);
        int i2 = i | (k93Var.m6072g(z3) ? 4 : 2) | (k93Var.m6068e(j) ? 32 : 16) | (k93Var.m6070f(str) ? 256 : 128);
        final byte b = 0;
        if (k93Var.m6053T(i2 & 1, (i2 & 1171) != 1170)) {
            Object objM6051Q = k93Var.m6051Q();
            C0769up c0769up = ti1.f33974a;
            if (objM6051Q == c0769up) {
                objM6051Q = new ke6(j, z3);
                k93Var.m6083l0(objM6051Q);
            }
            ke6 ke6Var2 = (ke6) objM6051Q;
            Boolean boolValueOf = Boolean.valueOf(z3);
            Long lValueOf = Long.valueOf(j);
            int i3 = i2 & 14;
            boolean z4 = (i3 == 4) | ((i2 & 112) == 32);
            Object objM6051Q2 = k93Var.m6051Q();
            if (z4 || objM6051Q2 == c0769up) {
                he6 he6Var = new he6(ke6Var2, z, j, null);
                ke6Var = ke6Var2;
                z3 = z;
                k93Var.m6083l0(he6Var);
                objM6051Q2 = he6Var;
            } else {
                ke6Var = ke6Var2;
            }
            ni0.m7558l(boolValueOf, lValueOf, (m83) objM6051Q2, k93Var);
            boolean z5 = (i2 & 896) == 256;
            Object objM6051Q3 = k93Var.m6051Q();
            if (z5 || objM6051Q3 == c0769up) {
                objM6051Q3 = new li4(str, (byte) 11);
                k93Var.m6083l0(objM6051Q3);
            }
            ob5Var2 = ob5Var;
            ob5 ob5VarM2744b = e38.m2744b(ob5Var2, false, (y73) objM6051Q3);
            boolean z6 = i3 == 4;
            Object objM6051Q4 = k93Var.m6051Q();
            if (z6 || objM6051Q4 == c0769up) {
                objM6051Q4 = new y73() { // from class: ee6
                    @Override // p000.y73
                    /* JADX INFO: renamed from: c */
                    public final Object mo37c(Object obj) {
                        byte b2 = b;
                        dc9 dc9Var = dc9.f5870a;
                        float f = 1.0f;
                        boolean z7 = z3;
                        ke6 ke6Var3 = ke6Var;
                        switch (b2) {
                            case 0:
                                ar7 ar7Var = (ar7) obj;
                                ar7Var.getClass();
                                float fFloatValue = ((Number) ke6Var3.f17727b.m8478e()).floatValue();
                                ar7Var.m572q(((z7 ? 0.24f : -0.16f) * fFloatValue) + 1.0f);
                                ar7Var.m573r(ar7Var.f1554j);
                                ar7Var.m571n(fFloatValue * (z7 ? -8.0f : 10.0f));
                                break;
                            default:
                                md2 md2Var = (md2) obj;
                                md2Var.getClass();
                                float fFloatValue2 = ((Number) ke6Var3.f17728c.m8478e()).floatValue();
                                if (fFloatValue2 > 0.0f && fFloatValue2 < 1.0f) {
                                    float f2 = (1.0f - fFloatValue2) * (z7 ? 0.28f : 0.16f);
                                    float fM8198z = ov6.m8198z(fFloatValue2, 0.65f, 0.5f, ib8.m4954c(md2Var.mo7155h()));
                                    md2.m7150h0(md2Var, bc1.m1005c(f2, bc1.f2451e), fM8198z, 0L, 0.0f, new vl8(md2Var.mo859r0(1.0f), 0.0f, 0, 0, null, 30), 108);
                                    if (z7) {
                                        int i4 = 0;
                                        while (i4 < 6) {
                                            double d = (float) (((((double) i4) * 3.141592653589793d) / 3.0d) + 0.5235987755982988d);
                                            md2.m7150h0(md2Var, bc1.m1005c(1.5f * f2, bc1.f2451e), md2Var.mo859r0(f), nq5.m7695g(md2Var.mo7154K0(), nq5.m7696h(md2Var.mo859r0(3.0f) + fM8198z, (((long) Float.floatToRawIntBits((float) Math.cos(d))) << 32) | (((long) Float.floatToRawIntBits((float) Math.sin(d))) & 4294967295L))), 0.0f, null, 120);
                                            i4++;
                                            f = f;
                                        }
                                    }
                                }
                                break;
                        }
                        return dc9Var;
                    }
                };
                k93Var.m6083l0(objM6051Q4);
            }
            ob5 ob5VarM12788B = z14.m12788B(ob5VarM2744b, (y73) objM6051Q4);
            s15 s15VarM9036c = qz0.m9036c(fv7.f10105j, false);
            int iHashCode = Long.hashCode(k93Var.f17470T);
            n16 n16VarM6082l = k93Var.m6082l();
            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var, ob5VarM12788B);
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
            lb5 lb5Var = lb5.f19503i;
            ob5 ob5VarM7960d = ob8.m7960d(lb5Var, 1.0f);
            boolean z7 = i3 == 4;
            Object objM6051Q5 = k93Var.m6051Q();
            if (z7 || objM6051Q5 == c0769up) {
                final byte b2 = 1;
                objM6051Q5 = new y73() { // from class: ee6
                    @Override // p000.y73
                    /* JADX INFO: renamed from: c */
                    public final Object mo37c(Object obj) {
                        byte b3 = b2;
                        dc9 dc9Var = dc9.f5870a;
                        float f = 1.0f;
                        boolean z8 = z3;
                        ke6 ke6Var3 = ke6Var;
                        switch (b3) {
                            case 0:
                                ar7 ar7Var = (ar7) obj;
                                ar7Var.getClass();
                                float fFloatValue = ((Number) ke6Var3.f17727b.m8478e()).floatValue();
                                ar7Var.m572q(((z8 ? 0.24f : -0.16f) * fFloatValue) + 1.0f);
                                ar7Var.m573r(ar7Var.f1554j);
                                ar7Var.m571n(fFloatValue * (z8 ? -8.0f : 10.0f));
                                break;
                            default:
                                md2 md2Var = (md2) obj;
                                md2Var.getClass();
                                float fFloatValue2 = ((Number) ke6Var3.f17728c.m8478e()).floatValue();
                                if (fFloatValue2 > 0.0f && fFloatValue2 < 1.0f) {
                                    float f2 = (1.0f - fFloatValue2) * (z8 ? 0.28f : 0.16f);
                                    float fM8198z = ov6.m8198z(fFloatValue2, 0.65f, 0.5f, ib8.m4954c(md2Var.mo7155h()));
                                    md2.m7150h0(md2Var, bc1.m1005c(f2, bc1.f2451e), fM8198z, 0L, 0.0f, new vl8(md2Var.mo859r0(1.0f), 0.0f, 0, 0, null, 30), 108);
                                    if (z8) {
                                        int i4 = 0;
                                        while (i4 < 6) {
                                            double d = (float) (((((double) i4) * 3.141592653589793d) / 3.0d) + 0.5235987755982988d);
                                            md2.m7150h0(md2Var, bc1.m1005c(1.5f * f2, bc1.f2451e), md2Var.mo859r0(f), nq5.m7695g(md2Var.mo7154K0(), nq5.m7696h(md2Var.mo859r0(3.0f) + fM8198z, (((long) Float.floatToRawIntBits((float) Math.cos(d))) << 32) | (((long) Float.floatToRawIntBits((float) Math.sin(d))) & 4294967295L))), 0.0f, null, 120);
                                            i4++;
                                            f = f;
                                        }
                                    }
                                }
                                break;
                        }
                        return dc9Var;
                    }
                };
                k93Var.m6083l0(objM6051Q5);
            }
            z14.m12803a(ob5VarM7960d, (y73) objM6051Q5, k93Var, 6);
            pr3 pr3VarM12826z = z14.m12826z();
            ob5 ob5VarM7960d2 = ob8.m7960d(lb5Var, 1.0f);
            Object objM6051Q6 = k93Var.m6051Q();
            if (objM6051Q6 == c0769up) {
                objM6051Q6 = new y73() { // from class: fe6
                    @Override // p000.y73
                    /* JADX INFO: renamed from: c */
                    public final Object mo37c(Object obj) {
                        byte b3 = b;
                        dc9 dc9Var = dc9.f5870a;
                        ke6 ke6Var3 = ke6Var;
                        ar7 ar7Var = (ar7) obj;
                        ar7Var.getClass();
                        switch (b3) {
                            case 0:
                                ar7Var.m562c(1.0f - ((Number) ke6Var3.f17726a.m8478e()).floatValue());
                                break;
                            default:
                                ar7Var.m562c(((Number) ke6Var3.f17726a.m8478e()).floatValue());
                                break;
                        }
                        return dc9Var;
                    }
                };
                k93Var.m6083l0(objM6051Q6);
            }
            ob5 ob5VarM12788B2 = z14.m12788B(ob5VarM7960d2, (y73) objM6051Q6);
            final ke6 ke6Var3 = ke6Var;
            long j2 = bc1.f2451e;
            k93Var2 = k93Var;
            lq3.m6935a(pr3VarM12826z, null, ob5VarM12788B2, j2, k93Var2, 3504, 0);
            pr3 pr3VarM12590t = yb4.m12590t();
            ob5 ob5VarM7960d3 = ob8.m7960d(lb5Var, 1.0f);
            Object objM6051Q7 = k93Var2.m6051Q();
            if (objM6051Q7 == c0769up) {
                z2 = true;
                final boolean z8 = true ? 1 : 0;
                objM6051Q7 = new y73() { // from class: fe6
                    @Override // p000.y73
                    /* JADX INFO: renamed from: c */
                    public final Object mo37c(Object obj) {
                        byte b3 = z8;
                        dc9 dc9Var = dc9.f5870a;
                        ke6 ke6Var4 = ke6Var3;
                        ar7 ar7Var = (ar7) obj;
                        ar7Var.getClass();
                        switch (b3) {
                            case 0:
                                ar7Var.m562c(1.0f - ((Number) ke6Var4.f17726a.m8478e()).floatValue());
                                break;
                            default:
                                ar7Var.m562c(((Number) ke6Var4.f17726a.m8478e()).floatValue());
                                break;
                        }
                        return dc9Var;
                    }
                };
                k93Var2.m6083l0(objM6051Q7);
            } else {
                z2 = true;
            }
            lq3.m6935a(pr3VarM12590t, null, z14.m12788B(ob5VarM7960d3, (y73) objM6051Q7), j2, k93Var2, 3504, 0);
            k93Var2.m6090p(z2);
        } else {
            ob5Var2 = ob5Var;
            k93Var2 = k93Var;
            k93Var2.m6056W();
        }
        hj7 hj7VarM6095u = k93Var2.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new ge6(z, j, str, ob5Var2, i);
        }
    }

    /* JADX INFO: renamed from: d */
    public static final void m12751d(final j39 j39Var, final boolean z, final boolean z2, final boolean z3, final w73 w73Var, final w73 w73Var2, k93 k93Var, final int i) {
        dc4 dc4Var;
        boolean z4;
        boolean z5;
        boolean z6;
        k93 k93Var2 = k93Var;
        k93Var2.m6067d0(-698401077);
        int i2 = i | ((i & 8) == 0 ? k93Var2.m6070f(j39Var) : k93Var2.m6074h(j39Var) ? 4 : 2) | (k93Var2.m6072g(z) ? 32 : 16) | (k93Var2.m6072g(z2) ? 256 : 128) | (k93Var2.m6072g(z3) ? 2048 : 1024) | (k93Var2.m6074h(w73Var) ? 16384 : 8192) | (k93Var2.m6074h(w73Var2) ? 131072 : 65536);
        if (k93Var2.m6053T(i2 & 1, (74899 & i2) != 74898)) {
            lb5 lb5Var = lb5.f19503i;
            ob5 ob5VarM7966j = ob8.m7966j(ob8.m7962f(lb5Var, 1.0f), 66.0f, 0.0f, 2);
            lx0 lx0Var = fv7.f10115t;
            cu7 cu7VarM628a = au7.m628a(r00.f29640a, lx0Var, k93Var2, 48);
            int iHashCode = Long.hashCode(k93Var2.f17470T);
            n16 n16VarM6082l = k93Var2.m6082l();
            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var2, ob5VarM7966j);
            ni1.f23866d.getClass();
            k93Var2.m6071f0();
            boolean z7 = k93Var2.f17469S;
            dc4 dc4Var2 = te4.f33812a0;
            if (z7) {
                k93Var2.m6080k(dc4Var2);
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
            if (1.0f <= 0.0d) {
                qy3.m9032a("invalid weight; must be greater than zero");
            }
            ob5 ob5VarM7531R = ni0.m7531R(qp4.m8834C(ob8.m7966j(new if4(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true), 66.0f, 0.0f, 2), 0.0f, false, null, new tr7(0), w73Var, 7), 0.0f, 8.0f, 1);
            cu7 cu7VarM628a2 = au7.m628a(new C0964zz(12.0f, true, new fr2((byte) 3)), lx0Var, k93Var2, 54);
            int iHashCode2 = Long.hashCode(k93Var2.f17470T);
            n16 n16VarM6082l2 = k93Var2.m6082l();
            ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var2, ob5VarM7531R);
            k93Var2.m6071f0();
            if (k93Var2.f17469S) {
                dc4Var = dc4Var2;
                k93Var2.m6080k(dc4Var);
            } else {
                dc4Var = dc4Var2;
                k93Var2.m6089o0();
            }
            tt4.m10372G(qh1Var, k93Var2, cu7VarM628a2);
            tt4.m10372G(qh1Var2, k93Var2, n16VarM6082l2);
            ml1.m7232t(iHashCode2, k93Var2, qh1Var3, k93Var2);
            tt4.m10372G(qh1Var4, k93Var2, ob5VarM11941P2);
            hq6.m4694z(j39Var.f15655e, ob8.m7970n(lb5Var, 42.0f), z, k93Var2, ((i2 << 3) & 896) | 48);
            if (1.0f <= 0.0d) {
                qy3.m9032a("invalid weight; must be greater than zero");
            }
            if4 if4Var = new if4(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true);
            xc1 xc1VarM11457a = wc1.m11457a(new C0964zz(3.0f, true, new fr2((byte) 3)), fv7.f10117v, k93Var2, 6);
            int iHashCode3 = Long.hashCode(k93Var2.f17470T);
            n16 n16VarM6082l3 = k93Var2.m6082l();
            ob5 ob5VarM11941P3 = C0863x8.m11941P(k93Var2, if4Var);
            k93Var2.m6071f0();
            if (k93Var2.f17469S) {
                k93Var2.m6080k(dc4Var);
            } else {
                k93Var2.m6089o0();
            }
            tt4.m10372G(qh1Var, k93Var2, xc1VarM11457a);
            tt4.m10372G(qh1Var2, k93Var2, n16VarM6082l3);
            ml1.m7232t(iHashCode3, k93Var2, qh1Var3, k93Var2);
            tt4.m10372G(qh1Var4, k93Var2, ob5VarM11941P3);
            dc4 dc4Var3 = dc4Var;
            pw8.m8565b(j39Var.f15653c, null, bc1.f2451e, qu4.m8959o(16), null, null, cp4.m1997D(k93Var), 0L, null, null, 0L, 2, false, 1, 0, null, null, k93Var, 24960, 24960, 241514);
            String str = j39Var.f15654d;
            long j = hq6.f13222b;
            pw8.m8565b(str, null, j, qu4.m8959o(12), null, null, cp4.m1997D(k93Var), 0L, null, null, 0L, 2, false, 1, 0, null, null, k93Var, 24576, 24960, 241514);
            k93Var2 = k93Var;
            k93Var2.m6090p(true);
            k93Var2.m6090p(true);
            if (w73Var2 != null) {
                k93Var2.m6065c0(1971476054);
                ob5 ob5VarM8834C = qp4.m8834C(ob8.m7970n(lb5Var, 48.0f), 0.0f, z3, null, new tr7(0), w73Var2, 5);
                boolean z8 = (i2 & 14) == 4 || ((i2 & 8) != 0 && k93Var2.m6074h(j39Var));
                Object objM6051Q = k93Var2.m6051Q();
                if (z8 || objM6051Q == ti1.f33974a) {
                    z5 = false;
                    objM6051Q = new tm6(j39Var, (byte) 0);
                    k93Var2.m6083l0(objM6051Q);
                } else {
                    z5 = false;
                }
                ob5 ob5VarM2744b = e38.m2744b(ob5VarM8834C, z5, (y73) objM6051Q);
                s15 s15VarM9036c = qz0.m9036c(fv7.f10110o, z5);
                int iHashCode4 = Long.hashCode(k93Var2.f17470T);
                n16 n16VarM6082l4 = k93Var2.m6082l();
                ob5 ob5VarM11941P4 = C0863x8.m11941P(k93Var2, ob5VarM2744b);
                k93Var2.m6071f0();
                if (k93Var2.f17469S) {
                    k93Var2.m6080k(dc4Var3);
                } else {
                    k93Var2.m6089o0();
                }
                tt4.m10372G(qh1Var, k93Var2, s15VarM9036c);
                tt4.m10372G(qh1Var2, k93Var2, n16VarM6082l4);
                ml1.m7232t(iHashCode4, k93Var2, qh1Var3, k93Var2);
                tt4.m10372G(qh1Var4, k93Var2, ob5VarM11941P4);
                if (z2) {
                    k93Var2.m6065c0(-1146005493);
                    la7.m6675a(ob8.m7970n(lb5Var, 20.0f), j, 2.0f, 0L, 0, 0.0f, k93Var2, 390, 56);
                    z6 = false;
                    k93Var2.m6090p(false);
                } else {
                    k93Var2.m6065c0(-1145862614);
                    pr3 pr3VarM8125e = yb4.f41637m;
                    if (pr3VarM8125e == null) {
                        or3 or3Var = new or3("Outlined.AddCircleOutline", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                        int i3 = hi9.f12865a;
                        te8 te8Var = new te8(bc1.f2448b);
                        vk1 vk1Var = new vk1((byte) 14);
                        vk1Var.m11052F(13.0f, 7.0f);
                        vk1Var.m11048B(-2.0f);
                        vk1Var.m11061O(4.0f);
                        vk1Var.m11049C(7.0f, 11.0f);
                        vk1Var.m11061O(2.0f);
                        vk1Var.m11048B(4.0f);
                        vk1Var.m11061O(4.0f);
                        vk1Var.m11048B(2.0f);
                        vk1Var.m11061O(-4.0f);
                        vk1Var.m11048B(4.0f);
                        vk1Var.m11061O(-2.0f);
                        vk1Var.m11048B(-4.0f);
                        vk1Var.m11049C(13.0f, 7.0f);
                        vk1Var.m11064w();
                        vk1Var.m11052F(12.0f, 2.0f);
                        vk1Var.m11065x(6.48f, 2.0f, 2.0f, 6.48f, 2.0f, 12.0f);
                        vk1Var.m11056J(4.48f, 10.0f, 10.0f, 10.0f);
                        vk1Var.m11056J(10.0f, -4.48f, 10.0f, -10.0f);
                        vk1Var.m11055I(17.52f, 2.0f, 12.0f, 2.0f);
                        vk1Var.m11064w();
                        vk1Var.m11052F(12.0f, 20.0f);
                        vk1Var.m11066y(-4.41f, 0.0f, -8.0f, -3.59f, -8.0f, -8.0f);
                        vk1Var.m11056J(3.59f, -8.0f, 8.0f, -8.0f);
                        vk1Var.m11056J(8.0f, 3.59f, 8.0f, 8.0f);
                        vk1Var.m11056J(-3.59f, 8.0f, -8.0f, 8.0f);
                        vk1Var.m11064w();
                        or3.m8122d(or3Var, (ArrayList) vk1Var.f37208i, te8Var);
                        pr3VarM8125e = or3Var.m8125e();
                        yb4.f41637m = pr3VarM8125e;
                    }
                    lq3.m6935a(pr3VarM8125e, null, ob8.m7970n(lb5Var, 24.0f), bc1.m1005c(z3 ? 1.0f : 0.45f, j), k93Var2, 432, 0);
                    z6 = false;
                    k93Var2.m6090p(false);
                }
                z4 = true;
                k93Var2.m6090p(true);
                k93Var2.m6090p(z6);
            } else {
                z4 = true;
                k93Var2.m6065c0(1972180467);
                k93Var2.m6090p(false);
            }
            k93Var2.m6090p(z4);
        } else {
            k93Var2.m6056W();
        }
        hj7 hj7VarM6095u = k93Var2.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new m83() { // from class: um6
                @Override // p000.m83
                /* JADX INFO: renamed from: o */
                public final Object mo5o(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    yy4.m12751d(j39Var, z, z2, z3, w73Var, w73Var2, (k93) obj, i15.m4828F(i | 1));
                    return dc9.f5870a;
                }
            };
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX INFO: renamed from: e */
    public static final void m12752e(xm6 xm6Var, lh6 lh6Var, y73 y73Var, y73 y73Var2, w73 w73Var, ob5 ob5Var, k93 k93Var, int i) {
        xm6 xm6Var2;
        k93 k93Var2;
        w73 w73Var2;
        String strM2880a;
        qh1 qh1Var;
        lb5 lb5Var;
        float f;
        w73 w73Var3;
        k93 k93Var3;
        int i2;
        String strM2880a2;
        k93 k93Var4;
        boolean z;
        k93 k93Var5;
        k93 k93Var6 = k93Var;
        qh1 qh1Var2 = fv7.f10073D;
        qh1 qh1Var3 = fv7.f10076G;
        qh1 qh1Var4 = fv7.f10074E;
        qh1 qh1Var5 = fv7.f10075F;
        xm6Var.getClass();
        boolean z2 = xm6Var.f40604d;
        List list = xm6Var.f40602b;
        boolean z3 = xm6Var.f40603c;
        y73Var.getClass();
        w73Var.getClass();
        k93Var6.m6067d0(814073815);
        int i3 = i | (k93Var6.m6074h(xm6Var) ? 4 : 2) | (k93Var6.m6070f(lh6Var) ? 32 : 16) | (k93Var6.m6074h(y73Var) ? 256 : 128) | (k93Var6.m6074h(y73Var2) ? 2048 : 1024) | (k93Var6.m6074h(w73Var) ? 16384 : 8192) | (k93Var6.m6070f(ob5Var) ? 131072 : 65536);
        if (k93Var6.m6053T(i3 & 1, (i3 & 74899) != 74898)) {
            ob5 ob5VarM7962f = ob8.m7962f(ob5Var, 1.0f);
            C0890xz c0890xz = r00.f29642c;
            kx0 kx0Var = fv7.f10117v;
            xc1 xc1VarM11457a = wc1.m11457a(c0890xz, kx0Var, k93Var6, 0);
            int iHashCode = Long.hashCode(k93Var6.f17470T);
            n16 n16VarM6082l = k93Var6.m6082l();
            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var6, ob5VarM7962f);
            ni1.f23866d.getClass();
            k93Var6.m6071f0();
            boolean z4 = k93Var6.f17469S;
            w73 w73Var4 = te4.f33812a0;
            if (z4) {
                k93Var6.m6080k(w73Var4);
            } else {
                k93Var6.m6089o0();
            }
            tt4.m10372G(qh1Var5, k93Var6, xc1VarM11457a);
            tt4.m10372G(qh1Var4, k93Var6, n16VarM6082l);
            ml1.m7232t(iHashCode, k93Var6, qh1Var3, k93Var6);
            tt4.m10372G(qh1Var2, k93Var6, ob5VarM11941P);
            long j = bc1.f2451e;
            boolean z5 = false;
            fy5.m3815d(null, 0.0f, bc1.m1005c(0.07f, j), k93Var6, 384, 3);
            lb5 lb5Var2 = lb5.f19503i;
            xo4.m12268c(k93Var6, ob8.m7964h(lb5Var2, 18.0f));
            String strM2880a3 = ec4.m2880a((dl8) kk8.f18149L0.getValue(), new Object[0], k93Var6);
            Object objM6051Q = k93Var6.m6051Q();
            if (objM6051Q == ti1.f33974a) {
                objM6051Q = new lk6((byte) 11);
                k93Var6.m6083l0(objM6051Q);
            }
            lb5 lb5Var3 = lb5Var2;
            pw8.m8565b(strM2880a3, e38.m2744b(lb5Var2, false, (y73) objM6051Q), j, qu4.m8959o(18), null, p13.f26603o, cp4.m1997D(k93Var6), 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var, 1597824, 0, 261928);
            xo4.m12268c(k93Var, ob8.m7964h(lb5Var3, 12.0f));
            pw8.m8565b(ec4.m2880a((dl8) tk8.f34285j.getValue(), new Object[0], k93Var), null, hq6.f13222b, qu4.m8959o(14), null, null, cp4.m1997D(k93Var), 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var, 24576, 0, 261994);
            xo4.m12268c(k93Var, ob8.m7964h(lb5Var3, 14.0f));
            float f2 = 0.0f;
            if (z3 && list.isEmpty()) {
                k93Var.m6065c0(-694607619);
                ob5 ob5VarM6216A = kf2.m6216A(ob8.m7962f(lb5Var3, 1.0f), null, k93Var, 6, 1);
                xc1 xc1VarM11457a2 = wc1.m11457a(c0890xz, kx0Var, k93Var, 0);
                int iHashCode2 = Long.hashCode(k93Var.f17470T);
                n16 n16VarM6082l2 = k93Var.m6082l();
                ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var, ob5VarM6216A);
                k93Var.m6071f0();
                w73Var2 = w73Var4;
                if (k93Var.f17469S) {
                    k93Var.m6080k(w73Var2);
                } else {
                    k93Var.m6089o0();
                }
                tt4.m10372G(qh1Var5, k93Var, xc1VarM11457a2);
                tt4.m10372G(qh1Var4, k93Var, n16VarM6082l2);
                ml1.m7232t(iHashCode2, k93Var, qh1Var3, k93Var);
                tt4.m10372G(qh1Var2, k93Var, ob5VarM11941P2);
                k93Var.m6065c0(10385140);
                int i4 = 0;
                while (i4 < 4) {
                    ob5 ob5VarM7966j = ob8.m7966j(ob8.m7962f(lb5Var3, 1.0f), 66.0f, f2, 2);
                    s15 s15VarM9036c = qz0.m9036c(fv7.f10108m, false);
                    int iHashCode3 = Long.hashCode(k93Var.f17470T);
                    n16 n16VarM6082l3 = k93Var.m6082l();
                    ob5 ob5VarM11941P3 = C0863x8.m11941P(k93Var, ob5VarM7966j);
                    ni1.f23866d.getClass();
                    k93Var.m6071f0();
                    if (k93Var.f17469S) {
                        k93Var.m6080k(w73Var2);
                    } else {
                        k93Var.m6089o0();
                    }
                    tt4.m10372G(qh1Var5, k93Var, s15VarM9036c);
                    tt4.m10372G(qh1Var4, k93Var, n16VarM6082l3);
                    ml1.m7232t(iHashCode3, k93Var, qh1Var3, k93Var);
                    tt4.m10372G(qh1Var2, k93Var, ob5VarM11941P3);
                    hq6.m4667C(0, k93Var);
                    k93Var.m6090p(true);
                    i4++;
                    f2 = 0.0f;
                }
                ov6.m8196x(k93Var, false, true, false);
            } else {
                w73Var2 = w73Var4;
                k93Var.m6065c0(-694307787);
                k93Var.m6090p(false);
            }
            k93Var.m6065c0(-1684963448);
            for (j39 j39Var : xb1.m12033M0(list, 4)) {
                k93Var.m6061a0(-1973578979, j39Var.f15651a);
                boolean z6 = z5;
                jp8.m5824a(j39Var, null, e72.m2831y(-1691519684, new ek2(j39Var, lh6Var, xm6Var, y73Var, y73Var2, (byte) 10), k93Var), k93Var, j39.f15649n | 384, 2);
                k93Var.m6090p(z6);
                qh1Var3 = qh1Var3;
                qh1Var4 = qh1Var4;
                qh1Var5 = qh1Var5;
                z5 = z6;
                qh1Var2 = qh1Var2;
                lb5Var3 = lb5Var3;
                list = list;
            }
            qh1 qh1Var6 = qh1Var2;
            lb5 lb5Var4 = lb5Var3;
            qh1 qh1Var7 = qh1Var3;
            qh1 qh1Var8 = qh1Var4;
            int i5 = z5;
            List list2 = list;
            xm6Var2 = xm6Var;
            qh1 qh1Var9 = qh1Var5;
            k93Var.m6090p(i5);
            if (z2 || xm6Var2.f40606f) {
                k93Var.m6065c0(-693604087);
                if (z2) {
                    k93Var.m6065c0(-1684940984);
                    strM2880a = ec4.m2880a((dl8) tj8.f34127c.getValue(), new Object[i5], k93Var);
                } else {
                    k93Var.m6065c0(-1684938911);
                    strM2880a = ec4.m2880a((dl8) oj8.f25602D0.getValue(), new Object[i5], k93Var);
                }
                k93Var.m6090p(i5);
                String str = strM2880a;
                qh1Var = qh1Var6;
                lb5Var = lb5Var4;
                f = 0.0f;
                boolean z7 = i5;
                w73Var3 = w73Var2;
                pw8.m8565b(str, ni0.m7533T(lb5Var4, 0.0f, 8.0f, 0.0f, 0.0f, 13), hq6.f13222b, qu4.m8959o(14), null, null, cp4.m1997D(k93Var), 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var, 24624, 0, 261992);
                k93 k93Var7 = k93Var;
                k93Var7.m6090p(z7);
                i2 = z7;
                k93Var3 = k93Var7;
            } else {
                k93Var.m6065c0(-693244363);
                k93Var.m6090p(i5);
                k93Var3 = k93Var;
                i2 = i5;
                w73Var3 = w73Var2;
                qh1Var = qh1Var6;
                lb5Var = lb5Var4;
                f = 0.0f;
            }
            if (xm6Var2.f40607g || z2 || (z3 && !list2.isEmpty())) {
                tc5.m10179v(k93Var3, -693112179, lb5Var, 16.0f, k93Var3);
                if (z2 && list2.isEmpty()) {
                    k93Var3.m6065c0(-1684923464);
                    strM2880a2 = ec4.m2880a((dl8) oj8.f25681u0.getValue(), new Object[i2], k93Var3);
                } else {
                    k93Var3.m6065c0(-1684921901);
                    strM2880a2 = ec4.m2880a((dl8) kk8.f18151M0.getValue(), new Object[i2], k93Var3);
                }
                k93Var3.m6090p(i2);
                ob5 ob5VarM7531R = ni0.m7531R(qp4.m8834C(ob8.m7966j(C0863x8.m11969p(e72.m2814h(new gk3(fv7.f10118w), ot7.f26218a), bc1.f2451e, e65.f7205r), 52.0f, f, 2), 0.0f, (z3 || xm6Var2.f40605e != null) ? i2 : 1, null, new tr7(i2), w73Var, 5), 18.0f, f, 2);
                s15 s15VarM9036c2 = qz0.m9036c(fv7.f10109n, i2);
                int iHashCode4 = Long.hashCode(k93Var3.f17470T);
                n16 n16VarM6082l4 = k93Var3.m6082l();
                ob5 ob5VarM11941P4 = C0863x8.m11941P(k93Var3, ob5VarM7531R);
                ni1.f23866d.getClass();
                k93Var3.m6071f0();
                if (k93Var3.f17469S) {
                    k93Var3.m6080k(w73Var3);
                } else {
                    k93Var3.m6089o0();
                }
                tt4.m10372G(qh1Var9, k93Var3, s15VarM9036c2);
                tt4.m10372G(qh1Var8, k93Var3, n16VarM6082l4);
                ml1.m7232t(iHashCode4, k93Var3, qh1Var7, k93Var3);
                tt4.m10372G(qh1Var, k93Var3, ob5VarM11941P4);
                ob5 ob5VarM340i = AbstractC0021ak.m340i(lb5Var, z3 ? f : 1.0f);
                long j2 = bc1.f2448b;
                k93 k93Var8 = k93Var3;
                pw8.m8565b(strM2880a2, ob5VarM340i, j2, qu4.m8959o(14), null, p13.f26603o, cp4.m1997D(k93Var3), 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var8, 1597824, 0, 261928);
                k93 k93Var9 = k93Var8;
                if (z3) {
                    k93Var9.m6065c0(1314919292);
                    la7.m6675a(ob8.m7970n(lb5Var, 18.0f), j2, 2.0f, 0L, 0, 0.0f, k93Var, 438, 56);
                    k93 k93Var10 = k93Var;
                    k93Var10.m6090p(i2);
                    k93Var4 = k93Var10;
                } else {
                    k93Var9.m6065c0(1315042300);
                    k93Var9.m6090p(i2);
                    k93Var4 = k93Var9;
                }
                z = true;
                k93Var4.m6090p(true);
                k93Var4.m6090p(i2);
                k93Var5 = k93Var4;
            } else {
                k93Var3.m6065c0(-692120427);
                k93Var3.m6090p(i2);
                z = true;
                k93Var5 = k93Var3;
            }
            k93Var5.m6090p(z);
            k93Var2 = k93Var5;
        } else {
            xm6Var2 = xm6Var;
            k93Var6.m6056W();
            k93Var2 = k93Var6;
        }
        hj7 hj7VarM6095u = k93Var2.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new C0422lc(xm6Var2, lh6Var, y73Var, y73Var2, w73Var, ob5Var, i);
        }
    }

    /* JADX INFO: renamed from: f */
    public static final void m12753f(wv6 wv6Var, boolean z, w73 w73Var, w73 w73Var2, w73 w73Var3, w73 w73Var4, y73 y73Var, k93 k93Var, int i) {
        y73 y73Var2;
        boolean z2;
        w73 w73Var5 = w73Var;
        wv6Var.getClass();
        pz6 pz6Var = wv6Var.f39345b;
        uw6 uw6Var = wv6Var.f39344a;
        w73Var5.getClass();
        w73Var2.getClass();
        w73Var3.getClass();
        w73Var4.getClass();
        k93Var.m6067d0(1675380158);
        int i2 = i | (k93Var.m6074h(wv6Var) ? 4 : 2) | (k93Var.m6072g(z) ? 32 : 16) | (k93Var.m6074h(w73Var5) ? 256 : 128) | (k93Var.m6074h(w73Var2) ? 2048 : 1024) | (k93Var.m6074h(w73Var3) ? 16384 : 8192) | (k93Var.m6074h(w73Var4) ? 131072 : 65536);
        if (k93Var.m6053T(i2 & 1, (599187 & i2) != 599186)) {
            Object objM6051Q = k93Var.m6051Q();
            C0769up c0769up = ti1.f33974a;
            if (objM6051Q == c0769up) {
                objM6051Q = i15.m4847q(uw6Var);
                k93Var.m6083l0(objM6051Q);
            }
            ef5 ef5Var = (ef5) objM6051Q;
            boolean z3 = (i2 & 14) == 4 || k93Var.m6074h(wv6Var);
            Object objM6051Q2 = k93Var.m6051Q();
            if (z3 || objM6051Q2 == c0769up) {
                objM6051Q2 = new yk6(wv6Var, ef5Var, null, (byte) 3);
                k93Var.m6083l0(objM6051Q2);
            }
            ni0.m7556k((m83) objM6051Q2, k93Var, uw6Var);
            uw6 uw6Var2 = (uw6) ef5Var.getValue();
            if (uw6Var2 == null) {
                k93Var.m6065c0(-564193008);
                k93Var.m6090p(false);
                y73Var2 = y73Var;
            } else {
                long j = uw6Var2.f36225b;
                String str = uw6Var2.f36224a;
                k93Var.m6065c0(-564193007);
                k93Var.m6061a0(1580260052, k93Var.m6042H(str, Long.valueOf(j)));
                boolean z4 = uw6Var != null && z14.m12812k(uw6Var.f36224a, str) && uw6Var.f36225b == j;
                Object objM6051Q3 = k93Var.m6051Q();
                if (objM6051Q3 == c0769up) {
                    objM6051Q3 = new jf5(Boolean.FALSE);
                    k93Var.m6083l0(objM6051Q3);
                }
                jf5 jf5Var = (jf5) objM6051Q3;
                if (z4 || ((Boolean) jf5Var.f16159j.getValue()).booleanValue() || !jf5Var.m5686G1()) {
                    k93Var.m6065c0(1743730490);
                    Object objM6051Q4 = k93Var.m6051Q();
                    if (objM6051Q4 == c0769up) {
                        y73Var2 = y73Var;
                        objM6051Q4 = new C0534od(y73Var2, (byte) 13);
                        k93Var.m6083l0(objM6051Q4);
                    } else {
                        y73Var2 = y73Var;
                    }
                    ni0.m7542b(dc9.f5870a, (y73) objM6051Q4, k93Var);
                    la6 la6Var = new la6(uw6Var2, z4, z, w73Var5, w73Var4, jf5Var);
                    w73Var5 = w73Var5;
                    sd5.m9741n(w73Var5, e72.m2831y(-1659728881, la6Var, k93Var), k93Var, ((i2 >> 6) & 14) | 48);
                    z2 = false;
                    k93Var.m6090p(false);
                } else {
                    k93Var.m6065c0(1744107202);
                    z2 = false;
                    k93Var.m6090p(false);
                    y73Var2 = y73Var;
                }
                k93Var.m6090p(z2);
                k93Var.m6090p(z2);
            }
            if (z && uw6Var == null && pz6Var != pz6.f28157i) {
                k93Var.m6065c0(-563359045);
                m12749b(pz6Var, w73Var2, w73Var3, k93Var, (i2 >> 6) & 1008);
                k93Var.m6090p(false);
            } else {
                k93Var.m6065c0(-563258140);
                k93Var.m6090p(false);
            }
        } else {
            y73Var2 = y73Var;
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new xy4(wv6Var, z, w73Var5, w73Var2, w73Var3, w73Var4, y73Var2, i);
        }
    }

    /* JADX WARN: Code duplicated, block: B:157:0x0347  */
    /* JADX WARN: Code duplicated, block: B:158:0x0349  */
    /* JADX WARN: Code duplicated, block: B:162:0x0353  */
    /* JADX WARN: Code duplicated, block: B:166:0x037c  */
    /* JADX WARN: Code duplicated, block: B:169:0x039b  */
    /* JADX WARN: Code duplicated, block: B:171:0x03a7  */
    /* JADX WARN: Code duplicated, block: B:174:0x03bb  */
    /* JADX WARN: Code duplicated, block: B:180:0x03d9  */
    /* JADX WARN: Code duplicated, block: B:188:0x03f2  */
    /* JADX WARN: Code duplicated, block: B:191:0x0403  */
    /* JADX WARN: Code duplicated, block: B:195:0x040c  */
    /* JADX INFO: renamed from: g */
    public static final void m12754g(uw6 uw6Var, boolean z, boolean z2, w73 w73Var, w73 w73Var2, bh1 bh1Var, jf5 jf5Var, k93 k93Var, int i) {
        boolean z3;
        bh1 bh1Var2;
        bh1 bh1Var3;
        jf5 jf5Var2;
        ef5 ef5Var;
        boolean z4;
        Object objM7218f;
        boolean z5;
        Object objM7218f2;
        jf5 jf5Var3;
        boolean z6;
        boolean z7;
        boolean z8;
        Object objM6051Q;
        ob5 ob5VarM2743a;
        boolean zM6070f;
        Object objM6051Q2;
        boolean z9;
        boolean z10;
        boolean z11;
        Object objM6051Q3;
        Object objM6051Q4;
        w73Var.getClass();
        w73Var2.getClass();
        k93Var.m6067d0(358563493);
        int i2 = i | (k93Var.m6070f(uw6Var) ? 4 : 2) | (k93Var.m6072g(z) ? 32 : 16) | (k93Var.m6072g(z2) ? 256 : 128) | (k93Var.m6074h(w73Var) ? 2048 : 1024) | (k93Var.m6074h(w73Var2) ? 16384 : 8192) | 196608 | (k93Var.m6070f(jf5Var) ? 1048576 : 524288);
        if (k93Var.m6053T(i2 & 1, (599187 & i2) != 599186)) {
            k93Var.m6058Y();
            if ((i & 1) == 0 || k93Var.m6036B()) {
                bh1Var3 = b04.f1916n;
            } else {
                k93Var.m6056W();
                bh1Var3 = bh1Var;
            }
            k93Var.m6091q();
            Object objM6051Q5 = k93Var.m6051Q();
            C0769up c0769up = ti1.f33974a;
            if (objM6051Q5 == c0769up) {
                objM6051Q5 = i15.m4847q(Boolean.FALSE);
                k93Var.m6083l0(objM6051Q5);
            }
            ef5 ef5Var2 = (ef5) objM6051Q5;
            Object objM6051Q6 = k93Var.m6051Q();
            if (objM6051Q6 == c0769up) {
                objM6051Q6 = i15.m4847q(Boolean.FALSE);
                k93Var.m6083l0(objM6051Q6);
            }
            ef5 ef5Var3 = (ef5) objM6051Q6;
            Boolean bool = (Boolean) ef5Var2.getValue();
            bool.booleanValue();
            Boolean boolValueOf = Boolean.valueOf(z);
            Boolean boolValueOf2 = Boolean.valueOf(z2);
            int i3 = i2 & 112;
            boolean z12 = ((((i2 & 3670016) ^ 1572864) > 1048576 && k93Var.m6074h(jf5Var)) || (i2 & 1572864) == 1048576) | (i3 == 32) | ((i2 & 896) == 256);
            Object objM6051Q7 = k93Var.m6051Q();
            if (z12 || objM6051Q7 == c0769up) {
                jf5Var2 = jf5Var;
                ef5Var = ef5Var2;
                objM6051Q7 = new w60(jf5Var2, z, z2, ef5Var, (nn1) null);
                k93Var.m6083l0(objM6051Q7);
            } else {
                jf5Var2 = jf5Var;
                ef5Var = ef5Var2;
            }
            ni0.m7560m(bool, boolValueOf, boolValueOf2, (m83) objM6051Q7, k93Var);
            b89 b89VarM6448C = l14.m6448C(jf5Var2, "premium_welcome_entrance", k93Var, 48 | ((i2 >> 18) & 14));
            ef5 ef5Var4 = ef5Var;
            l99 l99Var = kg3.f17821B;
            boolean zM963h = b89VarM6448C.m963h();
            iv0 iv0Var = b89VarM6448C.f2274a;
            if (zM963h) {
                z4 = false;
                objM7218f = ml1.m7218f(k93Var, 1666827533, false, iv0Var);
            } else {
                k93Var.m6065c0(1666573488);
                boolean zM6070f2 = k93Var.m6070f(b89VarM6448C);
                objM7218f = k93Var.m6051Q();
                if (zM6070f2 || objM7218f == c0769up) {
                    nd8 nd8VarM4155c = gm7.m4155c();
                    y73 y73VarMo1705e = nd8VarM4155c != null ? nd8VarM4155c.mo1705e() : null;
                    nd8 nd8VarM4156d = gm7.m4156d(nd8VarM4155c);
                    try {
                        Object objMo5295h1 = iv0Var.mo5295h1();
                        gm7.m4158f(nd8VarM4155c, nd8VarM4156d, y73VarMo1705e);
                        k93Var.m6083l0(objMo5295h1);
                        objM7218f = objMo5295h1;
                    } catch (Throwable th) {
                        gm7.m4158f(nd8VarM4155c, nd8VarM4156d, y73VarMo1705e);
                        throw th;
                    }
                }
                z4 = false;
                k93Var.m6090p(false);
            }
            boolean zBooleanValue = ((Boolean) objM7218f).booleanValue();
            k93Var.m6065c0(-1875988670);
            float f = zBooleanValue ? 1.0f : 0.0f;
            k93Var.m6090p(z4);
            Float fValueOf = Float.valueOf(f);
            boolean zM6070f3 = k93Var.m6070f(b89VarM6448C);
            Object objM6051Q8 = k93Var.m6051Q();
            if (zM6070f3 || objM6051Q8 == c0769up) {
                objM6051Q8 = ae8.m271b(new d91(b89VarM6448C, (byte) 26));
                k93Var.m6083l0(objM6051Q8);
            }
            boolean zBooleanValue2 = ((Boolean) ((jg8) objM6051Q8).getValue()).booleanValue();
            k93Var.m6065c0(-1875988670);
            float f2 = zBooleanValue2 ? 1.0f : 0.0f;
            k93Var.m6090p(false);
            Float fValueOf2 = Float.valueOf(f2);
            boolean zM6070f4 = k93Var.m6070f(b89VarM6448C);
            Object objM6051Q9 = k93Var.m6051Q();
            if (zM6070f4 || objM6051Q9 == c0769up) {
                objM6051Q9 = ae8.m271b(new d91(b89VarM6448C, (byte) 27));
                k93Var.m6083l0(objM6051Q9);
            }
            w79 w79Var = (w79) ((jg8) objM6051Q9).getValue();
            w79Var.getClass();
            k93Var.m6065c0(-900191203);
            k99 k99VarM11780Q = x11.m11780Q(((Boolean) w79Var.mo6383d()).booleanValue() ? 350 : 250, 0, null, 6);
            k93Var.m6090p(false);
            y79 y79VarM6468p = l14.m6468p(b89VarM6448C, fValueOf, fValueOf2, k99VarM11780Q, l99Var, k93Var, 196608);
            if (b89VarM6448C.m963h()) {
                z5 = false;
                objM7218f2 = ml1.m7218f(k93Var, 1666827533, false, iv0Var);
            } else {
                k93Var.m6065c0(1666573488);
                boolean zM6070f5 = k93Var.m6070f(b89VarM6448C);
                objM7218f2 = k93Var.m6051Q();
                if (zM6070f5 || objM7218f2 == c0769up) {
                    nd8 nd8VarM4155c2 = gm7.m4155c();
                    y73 y73VarMo1705e2 = nd8VarM4155c2 != null ? nd8VarM4155c2.mo1705e() : null;
                    nd8 nd8VarM4156d2 = gm7.m4156d(nd8VarM4155c2);
                    try {
                        Object objMo5295h2 = iv0Var.mo5295h1();
                        gm7.m4158f(nd8VarM4155c2, nd8VarM4156d2, y73VarMo1705e2);
                        k93Var.m6083l0(objMo5295h2);
                        objM7218f2 = objMo5295h2;
                    } catch (Throwable th2) {
                        gm7.m4158f(nd8VarM4155c2, nd8VarM4156d2, y73VarMo1705e2);
                        throw th2;
                    }
                }
                k93Var.m6090p(false);
                z5 = false;
            }
            boolean zBooleanValue3 = ((Boolean) objM7218f2).booleanValue();
            k93Var.m6065c0(414247030);
            float f3 = zBooleanValue3 ? 0.0f : 1.0f;
            k93Var.m6090p(z5);
            Float fValueOf3 = Float.valueOf(f3);
            boolean zM6070f6 = k93Var.m6070f(b89VarM6448C);
            Object objM6051Q10 = k93Var.m6051Q();
            if (zM6070f6 || objM6051Q10 == c0769up) {
                objM6051Q10 = ae8.m271b(new d91(b89VarM6448C, (byte) 28));
                k93Var.m6083l0(objM6051Q10);
            }
            boolean zBooleanValue4 = ((Boolean) ((jg8) objM6051Q10).getValue()).booleanValue();
            k93Var.m6065c0(414247030);
            float f4 = zBooleanValue4 ? 0.0f : 1.0f;
            k93Var.m6090p(false);
            Float fValueOf4 = Float.valueOf(f4);
            boolean zM6070f7 = k93Var.m6070f(b89VarM6448C);
            Object objM6051Q11 = k93Var.m6051Q();
            if (zM6070f7 || objM6051Q11 == c0769up) {
                objM6051Q11 = ae8.m271b(new d91(b89VarM6448C, (byte) 29));
                k93Var.m6083l0(objM6051Q11);
            }
            w79 w79Var2 = (w79) ((jg8) objM6051Q11).getValue();
            w79Var2.getClass();
            k93Var.m6065c0(-557171589);
            k99 k99VarM11780Q2 = x11.m11780Q(((Boolean) w79Var2.mo6383d()).booleanValue() ? 450 : 350, 0, null, 6);
            k93Var.m6090p(false);
            y79 y79VarM6468p2 = l14.m6468p(b89VarM6448C, fValueOf3, fValueOf4, k99VarM11780Q2, l99Var, k93Var, 196608);
            z3 = z;
            if (((Boolean) ef5Var4.getValue()).booleanValue() && z3 && z2) {
                jf5Var3 = jf5Var;
                if (((Boolean) jf5Var3.f16159j.getValue()).booleanValue() && jf5Var3.m5686G1()) {
                    z6 = true;
                }
                Boolean boolValueOf3 = Boolean.valueOf(z6);
                boolean zM6072g = k93Var.m6072g(z6);
                if ((57344 & i2) == 16384) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                z8 = zM6072g | z7;
                objM6051Q = k93Var.m6051Q();
                if (z8 || objM6051Q == c0769up) {
                    objM6051Q = new h86(z6, w73Var2, ef5Var3, (nn1) null);
                    k93Var.m6083l0(objM6051Q);
                }
                ni0.m7556k((m83) objM6051Q, k93Var, boolValueOf3);
                String str = uw6Var.f36226c;
                ob5VarM2743a = lb5.f19503i;
                ob5 ob5VarM7960d = ob8.m7960d(ob5VarM2743a, 1.0f);
                zM6070f = k93Var.m6070f(y79VarM6468p) | k93Var.m6070f(y79VarM6468p2);
                objM6051Q2 = k93Var.m6051Q();
                if (zM6070f || objM6051Q2 == c0769up) {
                    objM6051Q2 = new sw6(y79VarM6468p, y79VarM6468p2, (byte) 0);
                    k93Var.m6083l0(objM6051Q2);
                }
                ob5 ob5VarM12788B = z14.m12788B(ob5VarM7960d, (y73) objM6051Q2);
                if (((Number) y79VarM6468p.f41490r.getValue()).floatValue() == 0.0f) {
                    k93Var.m6065c0(982193757);
                    objM6051Q4 = k93Var.m6051Q();
                    if (objM6051Q4 == c0769up) {
                        objM6051Q4 = new mu6((byte) 6);
                        k93Var.m6083l0(objM6051Q4);
                    }
                    ob5VarM2743a = e38.m2743a(ob5VarM2743a, (y73) objM6051Q4);
                    z9 = false;
                } else {
                    z9 = false;
                    k93Var.m6065c0(982194701);
                }
                k93Var.m6090p(z9);
                ob5 ob5VarMo6714D = ob5VarM12788B.mo6714D(ob5VarM2743a);
                if (((Boolean) ef5Var4.getValue()).booleanValue() && z3 && z2) {
                    z10 = true;
                } else {
                    z10 = z9;
                }
                if (((Boolean) ef5Var4.getValue()).booleanValue() || !z2 || (!z3 && jf5Var3.m5686G1())) {
                    z11 = z9;
                } else {
                    z11 = true;
                }
                float fFloatValue = ((Number) y79VarM6468p.f41490r.getValue()).floatValue();
                if (i3 == 32) {
                    z9 = true;
                }
                objM6051Q3 = k93Var.m6051Q();
                if (z9 || objM6051Q3 == c0769up) {
                    objM6051Q3 = new C0901y9(z3, ef5Var4, (byte) 2);
                    k93Var.m6083l0(objM6051Q3);
                }
                bh1 bh1Var4 = bh1Var3;
                mw6.m7357g(str, w73Var, ob5VarMo6714D, z6, z10, z11, fFloatValue, (w73) objM6051Q3, bh1Var4, k93Var, ((i2 >> 6) & 112) | 805306368);
                bh1Var2 = bh1Var4;
            } else {
                jf5Var3 = jf5Var;
            }
            z6 = false;
            Boolean boolValueOf4 = Boolean.valueOf(z6);
            boolean zM6072g2 = k93Var.m6072g(z6);
            if ((57344 & i2) == 16384) {
                z7 = true;
            } else {
                z7 = false;
            }
            z8 = zM6072g2 | z7;
            objM6051Q = k93Var.m6051Q();
            if (z8) {
                objM6051Q = new h86(z6, w73Var2, ef5Var3, (nn1) null);
                k93Var.m6083l0(objM6051Q);
            } else {
                objM6051Q = new h86(z6, w73Var2, ef5Var3, (nn1) null);
                k93Var.m6083l0(objM6051Q);
            }
            ni0.m7556k((m83) objM6051Q, k93Var, boolValueOf4);
            String str2 = uw6Var.f36226c;
            ob5VarM2743a = lb5.f19503i;
            ob5 ob5VarM7960d2 = ob8.m7960d(ob5VarM2743a, 1.0f);
            zM6070f = k93Var.m6070f(y79VarM6468p) | k93Var.m6070f(y79VarM6468p2);
            objM6051Q2 = k93Var.m6051Q();
            if (zM6070f) {
                objM6051Q2 = new sw6(y79VarM6468p, y79VarM6468p2, (byte) 0);
                k93Var.m6083l0(objM6051Q2);
            } else {
                objM6051Q2 = new sw6(y79VarM6468p, y79VarM6468p2, (byte) 0);
                k93Var.m6083l0(objM6051Q2);
            }
            ob5 ob5VarM12788B2 = z14.m12788B(ob5VarM7960d2, (y73) objM6051Q2);
            if (((Number) y79VarM6468p.f41490r.getValue()).floatValue() == 0.0f) {
                k93Var.m6065c0(982193757);
                objM6051Q4 = k93Var.m6051Q();
                if (objM6051Q4 == c0769up) {
                    objM6051Q4 = new mu6((byte) 6);
                    k93Var.m6083l0(objM6051Q4);
                }
                ob5VarM2743a = e38.m2743a(ob5VarM2743a, (y73) objM6051Q4);
                z9 = false;
            } else {
                z9 = false;
                k93Var.m6065c0(982194701);
            }
            k93Var.m6090p(z9);
            ob5 ob5VarMo6714D2 = ob5VarM12788B2.mo6714D(ob5VarM2743a);
            if (((Boolean) ef5Var4.getValue()).booleanValue()) {
                z10 = z9;
            } else {
                z10 = z9;
            }
            if (((Boolean) ef5Var4.getValue()).booleanValue()) {
                z11 = z9;
            } else {
                z11 = z9;
            }
            float fFloatValue2 = ((Number) y79VarM6468p.f41490r.getValue()).floatValue();
            if (i3 == 32) {
                z9 = true;
            }
            objM6051Q3 = k93Var.m6051Q();
            if (z9) {
                objM6051Q3 = new C0901y9(z3, ef5Var4, (byte) 2);
                k93Var.m6083l0(objM6051Q3);
            } else {
                objM6051Q3 = new C0901y9(z3, ef5Var4, (byte) 2);
                k93Var.m6083l0(objM6051Q3);
            }
            bh1 bh1Var5 = bh1Var3;
            mw6.m7357g(str2, w73Var, ob5VarMo6714D2, z6, z10, z11, fFloatValue2, (w73) objM6051Q3, bh1Var5, k93Var, ((i2 >> 6) & 112) | 805306368);
            bh1Var2 = bh1Var5;
        } else {
            z3 = z;
            k93Var.m6056W();
            bh1Var2 = bh1Var;
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new qm0(uw6Var, z3, z2, w73Var, w73Var2, bh1Var2, jf5Var, i, (byte) 2);
        }
    }

    /* JADX INFO: renamed from: h */
    public static final void m12755h(String str, x67 x67Var, w73 w73Var, y73 y73Var, float f, l77 l77Var, k93 k93Var, int i) {
        x67 x67Var2;
        l77 l77Var2;
        int i2;
        l77 l77Var3;
        Object yp6Var;
        final l77 l77Var4;
        Object obj = str;
        obj.getClass();
        x67Var.getClass();
        w73Var.getClass();
        y73Var.getClass();
        k93Var.m6067d0(-1185860408);
        int i3 = i | (k93Var.m6070f(obj) ? 4 : 2) | (k93Var.m6066d(x67Var.ordinal()) ? 32 : 16) | (k93Var.m6074h(w73Var) ? 256 : 128) | (k93Var.m6074h(y73Var) ? 2048 : 1024) | (k93Var.m6064c(f) ? 16384 : 8192) | 65536;
        final byte b = 0;
        if (k93Var.m6053T(i3 & 1, (74899 & i3) != 74898)) {
            k93Var.m6058Y();
            if ((i & 1) == 0 || k93Var.m6036B()) {
                pk9 pk9VarM13103a = zs4.m13103a(k93Var);
                if (pk9VarM13103a == null) {
                    fr2.m3619r("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                    return;
                } else {
                    i2 = i3 & (-458753);
                    l77Var3 = (l77) x11.m11772I(fk7.m3566a(l77.class), pk9VarM13103a.mo1183e(), null, kf2.m6234n(pk9VarM13103a), c84.m1626a(k93Var), null);
                }
            } else {
                k93Var.m6056W();
                i2 = i3 & (-458753);
                l77Var3 = l77Var;
            }
            k93Var.m6091q();
            ef5 ef5VarM3832u = fy5.m3832u(l77Var3.f19272c, k93Var, 0);
            Object objM6051Q = k93Var.m6051Q();
            C0769up c0769up = ti1.f33974a;
            if (objM6051Q == c0769up) {
                objM6051Q = i15.m4847q(Boolean.FALSE);
                k93Var.m6083l0(objM6051Q);
            }
            final ef5 ef5Var = (ef5) objM6051Q;
            boolean zM6074h = k93Var.m6074h(l77Var3) | ((i2 & 14) == 4) | ((i2 & 112) == 32);
            Object objM6051Q2 = k93Var.m6051Q();
            if (zM6074h || objM6051Q2 == c0769up) {
                l77 l77Var5 = l77Var3;
                yp6Var = new yp6(l77Var5, obj, x67Var, null, (byte) 3);
                l77Var4 = l77Var5;
                obj = obj;
                x67Var2 = x67Var;
                k93Var.m6083l0(yp6Var);
            } else {
                l77Var4 = l77Var3;
                yp6Var = objM6051Q2;
                x67Var2 = x67Var;
            }
            ni0.m7558l(obj, x67Var2, (m83) yp6Var, k93Var);
            boolean zM6074h2 = k93Var.m6074h(l77Var4);
            Object objM6051Q3 = k93Var.m6051Q();
            if (zM6074h2 || objM6051Q3 == c0769up) {
                objM6051Q3 = new y73() { // from class: b77
                    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
                        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v9 java.lang.Object, still in use, count: 2, list:
                          (r0v9 java.lang.Object) from 0x0054: PHI (r0 I:??) = (r0v4 java.lang.Object), (r0v9 java.lang.Object) binds: [B:18:0x0053, B:38:0x0054] A[DONT_GENERATE, DONT_INLINE]
                          (r0v9 java.lang.Object) from 0x0048: CHECK_CAST (w67) (r0v9 java.lang.Object)
                        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
                        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
                        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:93)
                        	at jadx.core.dex.visitors.regions.TernaryMod.makeTernaryInsn(TernaryMod.java:132)
                        	at jadx.core.dex.visitors.regions.TernaryMod.processRegion(TernaryMod.java:67)
                        	at jadx.core.dex.visitors.regions.TernaryMod.enterRegion(TernaryMod.java:50)
                        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:96)
                        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
                        	at jadx.core.dex.visitors.regions.TernaryMod.process(TernaryMod.java:36)
                        	at jadx.core.dex.visitors.regions.IfRegionVisitor.process(IfRegionVisitor.java:44)
                        	at jadx.core.dex.visitors.regions.IfRegionVisitor.visit(IfRegionVisitor.java:30)
                        */
                    @Override // p000.y73
                    /* JADX INFO: renamed from: c */
                    public final java.lang.Object mo37c(java.lang.Object r12) {
                        /*
                            r11 = this;
                            byte r0 = r3
                            ef5 r1 = r2
                            l77 r11 = r1
                            r2 = 1
                            switch(r0) {
                                case 0: goto L9d;
                                default: goto La;
                            }
                        La:
                            r5 = r12
                            java.lang.String r5 = (java.lang.String) r5
                            r5.getClass()
                            java.lang.Object r12 = r1.getValue()
                            java.lang.Boolean r12 = (java.lang.Boolean) r12
                            boolean r12 = r12.booleanValue()
                            if (r12 == 0) goto L9a
                            i77 r4 = r11.f19271b
                            java.util.LinkedHashMap r11 = r4.f14019r
                            boolean r12 = r4.f14015n
                            if (r12 != 0) goto L9a
                            boolean r12 = r4.f14014m
                            if (r12 == 0) goto L9a
                            boolean r12 = r4.m4900b()
                            if (r12 == 0) goto L9a
                            mg8 r12 = r4.f14009h
                            java.lang.Object r12 = r12.getValue()
                            j77 r12 = (p000.j77) r12
                            java.util.List r12 = r12.f15865b
                            java.util.Iterator r12 = r12.iterator()
                        L3c:
                            boolean r0 = r12.hasNext()
                            r1 = 0
                            if (r0 == 0) goto L53
                            java.lang.Object r0 = r12.next()
                            r3 = r0
                            w67 r3 = (p000.w67) r3
                            java.lang.String r3 = r3.f38296a
                            boolean r3 = r3.equals(r5)
                            if (r3 == 0) goto L3c
                            goto L54
                        L53:
                            r0 = r1
                        L54:
                            w67 r0 = (p000.w67) r0
                            if (r0 == 0) goto L9a
                            java.lang.String r12 = r4.f14013l
                            if (r12 == 0) goto L9a
                            boolean r12 = r0.f38301f
                            if (r12 != 0) goto L9a
                            boolean r12 = r0.f38302g
                            if (r12 != 0) goto L9a
                            java.lang.Object r12 = r11.get(r5)
                            p34 r12 = (p000.p34) r12
                            if (r12 == 0) goto L72
                            boolean r12 = r12.mo892g()
                            if (r12 == r2) goto L9a
                        L72:
                            f77 r7 = r4.f14012k
                            if (r7 == 0) goto L9a
                            long r8 = r4.f14016o
                            boolean r12 = r0.f38300e
                            r6 = r12 ^ 1
                            h67 r12 = new h67
                            r0 = 11
                            r12.<init>(r0)
                            r4.m4908j(r5, r12)
                            db1 r12 = r4.f14002a
                            se r3 = new se
                            r10 = 0
                            r3.<init>(r4, r5, r6, r7, r8, r10)
                            cp1 r0 = p000.cp1.f4895j
                            xf8 r12 = p000.e65.m2776G(r12, r1, r0, r3, r2)
                            r11.put(r5, r12)
                            r12.start()
                        L9a:
                            dc9 r11 = p000.dc9.f5870a
                            return r11
                        L9d:
                            sn4 r12 = (p000.sn4) r12
                            r12.getClass()
                            java.lang.Boolean r0 = java.lang.Boolean.TRUE
                            r1.setValue(r0)
                            r11.m6584t(r2)
                            om0 r0 = new om0
                            r2 = 5
                            r0.<init>(r12, r11, r1, r2)
                            return r0
                        */
                        throw new UnsupportedOperationException("Method not decompiled: p000.b77.mo37c(java.lang.Object):java.lang.Object");
                    }
                };
                k93Var.m6083l0(objM6051Q3);
            }
            int i4 = i2 << 3;
            final l77 l77Var6 = l77Var4;
            fy5.m3819h(l77Var6, obj, x67Var2, null, (y73) objM6051Q3, k93Var, 8 | (i4 & 112) | (i4 & 896));
            j77 j77Var = ((j77) ef5VarM3832u.getValue()).f15864a == x67Var2 ? (j77) ef5VarM3832u.getValue() : new j77(x67Var2, false, null, 126);
            b = (i2 & 7168) == 2048 ? (byte) 1 : (byte) 0;
            Object objM6051Q4 = k93Var.m6051Q();
            if (b != 0 || objM6051Q4 == c0769up) {
                objM6051Q4 = new C0275hc(y73Var, ef5Var, (byte) 6);
                k93Var.m6083l0(objM6051Q4);
            }
            y73 y73Var2 = (y73) objM6051Q4;
            boolean zM6074h3 = k93Var.m6074h(l77Var6);
            Object objM6051Q5 = k93Var.m6051Q();
            if (zM6074h3 || objM6051Q5 == c0769up) {
                final byte b2 = 1;
                objM6051Q5 = new y73() { // from class: b77
                    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
                        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v9 java.lang.Object, still in use, count: 2, list:
                          (r0v9 java.lang.Object) from 0x0054: PHI (r0 I:??) = (r0v4 java.lang.Object), (r0v9 java.lang.Object) binds: [B:18:0x0053, B:38:0x0054] A[DONT_GENERATE, DONT_INLINE]
                          (r0v9 java.lang.Object) from 0x0048: CHECK_CAST (w67) (r0v9 java.lang.Object)
                        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
                        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
                        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:93)
                        	at jadx.core.dex.visitors.regions.TernaryMod.makeTernaryInsn(TernaryMod.java:132)
                        	at jadx.core.dex.visitors.regions.TernaryMod.processRegion(TernaryMod.java:67)
                        	at jadx.core.dex.visitors.regions.TernaryMod.enterRegion(TernaryMod.java:50)
                        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:96)
                        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
                        	at jadx.core.dex.visitors.regions.TernaryMod.process(TernaryMod.java:36)
                        	at jadx.core.dex.visitors.regions.IfRegionVisitor.process(IfRegionVisitor.java:44)
                        */
                    @Override // p000.y73
                    /* JADX INFO: renamed from: c */
                    public final java.lang.Object mo37c(java.lang.Object r12) {
                        /*
                            r11 = this;
                            byte r0 = r3
                            ef5 r1 = r2
                            l77 r11 = r1
                            r2 = 1
                            switch(r0) {
                                case 0: goto L9d;
                                default: goto La;
                            }
                        La:
                            r5 = r12
                            java.lang.String r5 = (java.lang.String) r5
                            r5.getClass()
                            java.lang.Object r12 = r1.getValue()
                            java.lang.Boolean r12 = (java.lang.Boolean) r12
                            boolean r12 = r12.booleanValue()
                            if (r12 == 0) goto L9a
                            i77 r4 = r11.f19271b
                            java.util.LinkedHashMap r11 = r4.f14019r
                            boolean r12 = r4.f14015n
                            if (r12 != 0) goto L9a
                            boolean r12 = r4.f14014m
                            if (r12 == 0) goto L9a
                            boolean r12 = r4.m4900b()
                            if (r12 == 0) goto L9a
                            mg8 r12 = r4.f14009h
                            java.lang.Object r12 = r12.getValue()
                            j77 r12 = (p000.j77) r12
                            java.util.List r12 = r12.f15865b
                            java.util.Iterator r12 = r12.iterator()
                        L3c:
                            boolean r0 = r12.hasNext()
                            r1 = 0
                            if (r0 == 0) goto L53
                            java.lang.Object r0 = r12.next()
                            r3 = r0
                            w67 r3 = (p000.w67) r3
                            java.lang.String r3 = r3.f38296a
                            boolean r3 = r3.equals(r5)
                            if (r3 == 0) goto L3c
                            goto L54
                        L53:
                            r0 = r1
                        L54:
                            w67 r0 = (p000.w67) r0
                            if (r0 == 0) goto L9a
                            java.lang.String r12 = r4.f14013l
                            if (r12 == 0) goto L9a
                            boolean r12 = r0.f38301f
                            if (r12 != 0) goto L9a
                            boolean r12 = r0.f38302g
                            if (r12 != 0) goto L9a
                            java.lang.Object r12 = r11.get(r5)
                            p34 r12 = (p000.p34) r12
                            if (r12 == 0) goto L72
                            boolean r12 = r12.mo892g()
                            if (r12 == r2) goto L9a
                        L72:
                            f77 r7 = r4.f14012k
                            if (r7 == 0) goto L9a
                            long r8 = r4.f14016o
                            boolean r12 = r0.f38300e
                            r6 = r12 ^ 1
                            h67 r12 = new h67
                            r0 = 11
                            r12.<init>(r0)
                            r4.m4908j(r5, r12)
                            db1 r12 = r4.f14002a
                            se r3 = new se
                            r10 = 0
                            r3.<init>(r4, r5, r6, r7, r8, r10)
                            cp1 r0 = p000.cp1.f4895j
                            xf8 r12 = p000.e65.m2776G(r12, r1, r0, r3, r2)
                            r11.put(r5, r12)
                            r12.start()
                        L9a:
                            dc9 r11 = p000.dc9.f5870a
                            return r11
                        L9d:
                            sn4 r12 = (p000.sn4) r12
                            r12.getClass()
                            java.lang.Boolean r0 = java.lang.Boolean.TRUE
                            r1.setValue(r0)
                            r11.m6584t(r2)
                            om0 r0 = new om0
                            r2 = 5
                            r0.<init>(r12, r11, r1, r2)
                            return r0
                        */
                        throw new UnsupportedOperationException("Method not decompiled: p000.b77.mo37c(java.lang.Object):java.lang.Object");
                    }
                };
                k93Var.m6083l0(objM6051Q5);
            }
            y73 y73Var3 = (y73) objM6051Q5;
            boolean zM6074h4 = k93Var.m6074h(l77Var6);
            Object objM6051Q6 = k93Var.m6051Q();
            if (zM6074h4 || objM6051Q6 == c0769up) {
                v57 v57Var = new v57(0, l77Var6, l77.class, "loadMore", "loadMore()V", 0, (byte) 3);
                k93Var.m6083l0(v57Var);
                objM6051Q6 = v57Var;
            }
            w73 w73Var2 = (w73) ((x83) objM6051Q6);
            boolean zM6074h5 = k93Var.m6074h(l77Var6);
            Object objM6051Q7 = k93Var.m6051Q();
            if (zM6074h5 || objM6051Q7 == c0769up) {
                v57 v57Var2 = new v57(0, l77Var6, l77.class, "retry", "retry()V", 0, (byte) 4);
                k93Var.m6083l0(v57Var2);
                objM6051Q7 = v57Var2;
            }
            e77.m2838e(j77Var, w73Var, y73Var2, y73Var3, w73Var2, (w73) ((x83) objM6051Q7), f, null, k93Var, ((i2 >> 3) & 112) | ((i2 << 6) & 3670016));
            l77Var2 = l77Var6;
        } else {
            x67Var2 = x67Var;
            k93Var.m6056W();
            l77Var2 = l77Var;
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new C0635r3(str, x67Var2, w73Var, y73Var, f, l77Var2, i);
        }
    }

    /* JADX INFO: renamed from: i */
    public static final long m12756i(float f, float f2) {
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(f)) << 32) | (((long) Float.floatToRawIntBits(f2)) & 4294967295L);
        int i = j79.f15876c;
        return jFloatToRawIntBits;
    }

    /* JADX INFO: renamed from: k */
    public static ef5 m12757k() {
        return new ky5(dc9.f5870a, ko3.f18341A);
    }

    /* JADX INFO: renamed from: l */
    public static final oq7 m12758l(Throwable th) {
        th.getClass();
        return new oq7(th);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0046  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0, types: [java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r12v1, types: [java.text.BreakIterator] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.Object, oa1] */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v4, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: m */
    public static final int m12759m(int i, String str) {
        ?? r5;
        ?? r6;
        int spanEnd;
        vm2 vm2VarM12761o = m12761o();
        Integer num = null;
        if (vm2VarM12761o != null) {
            bv4.m1344l("Not initialized yet", vm2VarM12761o.m11071c() == 1);
            bv4.m1343k(str, "charSequence cannot be null");
            ?? r4 = vm2VarM12761o.f37273e.f30735b;
            r4.getClass();
            if (i < 0 || i >= str.length()) {
                r6 = str;
                spanEnd = -1;
            } else if (str instanceof Spanned) {
                Spanned spanned = (Spanned) str;
                z99[] z99VarArr = (z99[]) spanned.getSpans(i, i + 1, z99.class);
                if (z99VarArr.length > 0) {
                    spanEnd = spanned.getSpanEnd(z99VarArr[0]);
                    r6 = str;
                } else {
                    ?? r7 = str;
                    spanEnd = ((gn2) r4.m7897N(r7, Math.max(0, i - 16), Math.min(str.length(), i + 16), Integer.MAX_VALUE, true, new gn2(i))).f11511k;
                    r6 = r7;
                }
            } else {
                ?? r8 = str;
                spanEnd = ((gn2) r4.m7897N(r8, Math.max(0, i - 16), Math.min(str.length(), i + 16), Integer.MAX_VALUE, true, new gn2(i))).f11511k;
                r6 = r8;
            }
            Integer numValueOf = Integer.valueOf(spanEnd);
            r5 = r6;
            if (spanEnd != -1) {
                num = numValueOf;
                r5 = r6;
            }
        } else {
            r5 = str;
        }
        if (num != null) {
            return num.intValue();
        }
        ?? characterInstance = BreakIterator.getCharacterInstance();
        characterInstance.setText(r5);
        return characterInstance.following(i);
    }

    /* JADX INFO: renamed from: n */
    public static final int m12760n(int i, String str) {
        vm2 vm2VarM12761o = m12761o();
        Integer num = null;
        if (vm2VarM12761o != null) {
            Integer numValueOf = Integer.valueOf(vm2VarM12761o.m11070b(str, Math.max(0, i - 1)));
            if (numValueOf.intValue() != -1) {
                num = numValueOf;
            }
        }
        if (num != null) {
            return num.intValue();
        }
        BreakIterator characterInstance = BreakIterator.getCharacterInstance();
        characterInstance.setText(str);
        return characterInstance.preceding(i);
    }

    /* JADX INFO: renamed from: o */
    public static final vm2 m12761o() {
        if (!vm2.m11069d()) {
            return null;
        }
        vm2 vm2VarM11068a = vm2.m11068a();
        if (vm2VarM11068a.m11071c() == 1) {
            return vm2VarM11068a;
        }
        return null;
    }

    /* JADX INFO: renamed from: p */
    public static final boolean m12762p(lx8 lx8Var) {
        t46 t46Var;
        j56 j56Var = lx8Var.f20535c;
        jn2 jn2Var = (j56Var == null || (t46Var = j56Var.f15736b) == null) ? null : new jn2(t46Var.f33352b);
        boolean z = false;
        if (jn2Var != null && jn2Var.f16470a == 1) {
            z = true;
        }
        return !z;
    }

    /* JADX INFO: renamed from: q */
    public static final pr3 m12763q() {
        pr3 pr3Var = f42527b;
        if (pr3Var != null) {
            return pr3Var;
        }
        or3 or3Var = new or3("Outlined.MusicNote", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = hi9.f12865a;
        te8 te8Var = new te8(bc1.f2448b);
        vk1 vk1Var = new vk1((byte) 14);
        vk1Var.m11052F(12.0f, 3.0f);
        vk1Var.m11050D(0.01f, 10.55f);
        vk1Var.m11066y(-0.59f, -0.34f, -1.27f, -0.55f, -2.0f, -0.55f);
        vk1Var.m11065x(7.79f, 13.0f, 6.0f, 14.79f, 6.0f, 17.0f);
        vk1Var.m11056J(1.79f, 4.0f, 4.01f, 4.0f);
        vk1Var.m11055I(14.0f, 19.21f, 14.0f, 17.0f);
        vk1Var.m11049C(14.0f, 7.0f);
        vk1Var.m11048B(4.0f);
        vk1Var.m11049C(18.0f, 3.0f);
        vk1Var.m11048B(-6.0f);
        vk1Var.m11064w();
        vk1Var.m11052F(10.01f, 19.0f);
        vk1Var.m11066y(-1.1f, 0.0f, -2.0f, -0.9f, -2.0f, -2.0f);
        vk1Var.m11056J(0.9f, -2.0f, 2.0f, -2.0f);
        vk1Var.m11056J(2.0f, 0.9f, 2.0f, 2.0f);
        vk1Var.m11056J(-0.9f, 2.0f, -2.0f, 2.0f);
        vk1Var.m11064w();
        or3.m8122d(or3Var, (ArrayList) vk1Var.f37208i, te8Var);
        pr3 pr3VarM8125e = or3Var.m8125e();
        f42527b = pr3VarM8125e;
        return pr3VarM8125e;
    }

    /* JADX INFO: renamed from: r */
    public static final pr3 m12764r() {
        pr3 pr3Var = f42528c;
        if (pr3Var != null) {
            return pr3Var;
        }
        or3 or3Var = new or3("Outlined.ThumbUp", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = hi9.f12865a;
        te8 te8Var = new te8(bc1.f2448b);
        vk1 vk1Var = new vk1((byte) 14);
        vk1Var.m11052F(9.0f, 21.0f);
        vk1Var.m11048B(9.0f);
        vk1Var.m11066y(0.83f, 0.0f, 1.54f, -0.5f, 1.84f, -1.22f);
        vk1Var.m11050D(3.02f, -7.05f);
        vk1Var.m11066y(0.09f, -0.23f, 0.14f, -0.47f, 0.14f, -0.73f);
        vk1Var.m11061O(-2.0f);
        vk1Var.m11066y(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        vk1Var.m11048B(-6.31f);
        vk1Var.m11050D(0.95f, -4.57f);
        vk1Var.m11050D(0.03f, -0.32f);
        vk1Var.m11066y(0.0f, -0.41f, -0.17f, -0.79f, -0.44f, -1.06f);
        vk1Var.m11049C(14.17f, 1.0f);
        vk1Var.m11049C(7.58f, 7.59f);
        vk1Var.m11065x(7.22f, 7.95f, 7.0f, 8.45f, 7.0f, 9.0f);
        vk1Var.m11061O(10.0f);
        vk1Var.m11066y(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        vk1Var.m11064w();
        vk1Var.m11052F(9.0f, 9.0f);
        vk1Var.m11050D(4.34f, -4.34f);
        vk1Var.m11049C(12.0f, 10.0f);
        vk1Var.m11048B(9.0f);
        vk1Var.m11061O(2.0f);
        vk1Var.m11050D(-3.0f, 7.0f);
        vk1Var.m11047A(9.0f);
        vk1Var.m11060N(9.0f);
        vk1Var.m11064w();
        vk1Var.m11052F(1.0f, 9.0f);
        vk1Var.m11048B(4.0f);
        vk1Var.m11061O(12.0f);
        vk1Var.m11047A(1.0f);
        vk1Var.m11064w();
        or3.m8122d(or3Var, (ArrayList) vk1Var.f37208i, te8Var);
        pr3 pr3VarM8125e = or3Var.m8125e();
        f42528c = pr3VarM8125e;
        return pr3VarM8125e;
    }

    /* JADX INFO: renamed from: s */
    public static final boolean m12765s(char c) {
        return '0' <= c && c < ':';
    }

    /* JADX INFO: renamed from: t */
    public static void m12766t(bw8 bw8Var, os8 os8Var, sw8 sw8Var, be4 be4Var, lw8 lw8Var, boolean z, wq5 wq5Var) {
        uj7 uj7VarM9949b;
        if (z) {
            int iMo10783l = wq5Var.mo10783l(dx8.m2613f(bw8Var.f3362b));
            String str = pt8.f27871a;
            if (iMo10783l < sw8Var.f32982a.f31251a.f32825j.length()) {
                uj7VarM9949b = sw8Var.m9949b(iMo10783l);
            } else {
                uj7VarM9949b = iMo10783l != 0 ? sw8Var.m9949b(iMo10783l - 1) : new uj7(0.0f, 0.0f, 1.0f, (int) (pt8.m8498a(os8Var.f26186b, os8Var.f26188d, os8Var.f26189e) & 4294967295L));
            }
            float f = uj7VarM9949b.f35800b;
            float f2 = uj7VarM9949b.f35799a;
            long jMo636P = be4Var.mo636P((((long) Float.floatToRawIntBits(f2)) << 32) | (((long) Float.floatToRawIntBits(f)) & 4294967295L));
            uj7 uj7VarM9657d = s85.m9657d((((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (jMo636P >> 32)))) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (jMo636P & 4294967295L)))) & 4294967295L), (((long) Float.floatToRawIntBits(uj7VarM9949b.f35801c - f2)) << 32) | (((long) Float.floatToRawIntBits(uj7VarM9949b.f35802d - f)) & 4294967295L));
            if (z14.m12812k((lw8) lw8Var.f20499a.f15321b.get(), lw8Var)) {
                lw8Var.f20500b.mo3010h(uj7VarM9657d);
            }
        }
    }

    /* JADX INFO: renamed from: u */
    public static final String m12767u(int i, String str) {
        int iM7651m0;
        CharSequence charSequenceSubSequence;
        if (str.length() >= i + 12 && nl8.m7642d0("+-", str.charAt(0)) && (iM7651m0 = nl8.m7651m0(str, '-', 1, 4)) >= 12) {
            int i2 = 0;
            while (true) {
                int i3 = i2 + 1;
                if (str.charAt(i3) != '0') {
                    break;
                }
                i2 = i3;
            }
            if (iM7651m0 - i2 < 12) {
                int i4 = iM7651m0 - 10;
                if (i4 < 1) {
                    fr2.m3616o(tc5.m10168k(i4, "End index (", ") is less than start index (1)."));
                    return null;
                }
                if (i4 == 1) {
                    charSequenceSubSequence = str.subSequence(0, str.length());
                } else {
                    StringBuilder sb = new StringBuilder(str.length() - (iM7651m0 - 11));
                    sb.append((CharSequence) str, 0, 1);
                    sb.append((CharSequence) str, i4, str.length());
                    charSequenceSubSequence = sb;
                }
                return charSequenceSubSequence.toString();
            }
        }
        return str;
    }

    /* JADX INFO: renamed from: v */
    public static void m12768v(Window window, boolean z) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 35) {
            AbstractC0783v2.m10933g(window, z);
        } else {
            if (i >= 30) {
                AbstractC0783v2.m10932f(window, z);
                return;
            }
            View decorView = window.getDecorView();
            int systemUiVisibility = decorView.getSystemUiVisibility();
            decorView.setSystemUiVisibility(z ? systemUiVisibility & (-1793) : systemUiVisibility | 1792);
        }
    }

    /* JADX INFO: renamed from: w */
    public static final void m12769w(Object obj) {
        if (obj instanceof oq7) {
            throw ((oq7) obj).f26085i;
        }
    }

    /* JADX INFO: renamed from: x */
    public static final long m12770x(long j, long j2) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j2 >> 32)) * Float.intBitsToFloat((int) (j >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j2 & 4294967295L)) * Float.intBitsToFloat((int) (j & 4294967295L));
        return (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) & 4294967295L);
    }

    /* JADX INFO: renamed from: y */
    public static final ti7 m12771y(xf7 xf7Var) {
        xf7Var.getClass();
        int iOrdinal = xf7Var.ordinal();
        if (iOrdinal == 0) {
            return ti7.f34003j;
        }
        if (iOrdinal == 1) {
            return ti7.f34004k;
        }
        if (iOrdinal == 2) {
            return ti7.f34005l;
        }
        fr2.m3615n();
        return null;
    }

    /* JADX INFO: renamed from: z */
    public static final c3a m12772z(e3a e3aVar) throws x2a {
        try {
            d3a d3aVarM2749j = e3aVar.m2749j();
            if (d3aVarM2749j == null) {
                throw new x2a("Parser being asked to parse an empty input stream");
            }
            try {
                byte b = d3aVarM2749j.f5474b;
                byte b2 = d3aVarM2749j.f5473a;
                int i = 0;
                if (b2 == -128) {
                    long jM2746f = e3aVar.m2746f();
                    if (jM2746f > 1000) {
                        throw new x2a("Parser being asked to read a large CBOR array");
                    }
                    m12747A(b, jM2746f);
                    c3a[] c3aVarArr = new c3a[(int) jM2746f];
                    while (i < jM2746f) {
                        c3aVarArr[i] = m12772z(e3aVar);
                        i++;
                    }
                    return new u2a(g1a.m3907n(c3aVarArr));
                }
                if (b2 != -96) {
                    if (b2 == -64) {
                        throw new x2a("Tags are currently unsupported");
                    }
                    if (b2 == -32) {
                        return new v2a(e3aVar.m2750l());
                    }
                    if (b2 == 0 || b2 == 32) {
                        long jM2747g = e3aVar.m2747g();
                        m12747A(b, jM2747g > 0 ? jM2747g : ~jM2747g);
                        return new y2a(jM2747g);
                    }
                    if (b2 == 64) {
                        e3aVar.m2753u((byte) 64);
                        byte[] bArrM2755y = e3aVar.m2755y();
                        int length = bArrM2755y.length;
                        m12747A(b, length);
                        return new w2a(q2a.m8633j(length, bArrM2755y));
                    }
                    if (b2 != 96) {
                        throw new x2a("Unidentifiable major type: " + ((b2 >> 5) & 7));
                    }
                    e3aVar.m2753u((byte) 96);
                    String str = new String(e3aVar.m2755y(), StandardCharsets.UTF_8);
                    m12747A(b, str.length());
                    return new a3a(str);
                }
                long jM2748i = e3aVar.m2748i();
                if (jM2748i > 1000) {
                    throw new x2a("Parser being asked to read a large CBOR map");
                }
                m12747A(b, jM2748i);
                int i2 = (int) jM2748i;
                aq9[] aq9VarArr = new aq9[i2];
                c3a c3aVar = null;
                int i3 = 0;
                while (i3 < jM2748i) {
                    c3a c3aVarM12772z = m12772z(e3aVar);
                    if (c3aVar != null && c3aVarM12772z.compareTo(c3aVar) <= 0) {
                        throw new eb1("Keys in CBOR Map not in strictly ascending natural order:\nPrevious key: " + c3aVar.toString() + "\nCurrent key: " + c3aVarM12772z.toString());
                    }
                    aq9VarArr[i3] = new aq9(c3aVarM12772z, m12772z(e3aVar));
                    i3++;
                    c3aVar = c3aVarM12772z;
                }
                TreeMap treeMap = new TreeMap();
                while (i < i2) {
                    aq9 aq9Var = aq9VarArr[i];
                    if (treeMap.containsKey((c3a) aq9Var.f1495i)) {
                        throw new eb1("Attempted to add duplicate key to canonical CBOR Map.");
                    }
                    treeMap.put((c3a) aq9Var.f1495i, (c3a) aq9Var.f1496j);
                    i++;
                }
                return new z2a(l1a.m6489c(treeMap));
            } catch (IOException | RuntimeException e) {
                throw new x2a(e);
            }
        } catch (IOException e2) {
            throw new x2a(e2);
        }
    }

    public final int hashCode() {
        switch (this.f42529a) {
            case 11:
                return toString().hashCode();
            default:
                return super.hashCode();
        }
    }

    public final String toString() {
        switch (this.f42529a) {
            case 11:
                String strM8338d = fk7.m3566a(getClass()).m8338d();
                strM8338d.getClass();
                return strM8338d;
            default:
                return super.toString();
        }
    }

    /* JADX INFO: renamed from: j */
    public void mo7988j() {
    }
}

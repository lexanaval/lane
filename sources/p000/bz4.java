package p000;

import android.view.KeyEvent;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class bz4 {

    /* JADX INFO: renamed from: a */
    public static pr3 f3466a;

    /* JADX INFO: renamed from: b */
    public static pr3 f3467b;

    /* JADX INFO: renamed from: a */
    public static final void m1387a(se7 se7Var, j39 j39Var, boolean z, ob5 ob5Var, k93 k93Var, int i) {
        int i2;
        ob5 ob5Var2;
        j39Var.getClass();
        k93Var.m6067d0(2074097882);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? k93Var.m6070f(se7Var) : k93Var.m6074h(se7Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? k93Var.m6070f(j39Var) : k93Var.m6074h(j39Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= k93Var.m6072g(z) ? 256 : 128;
        }
        int i3 = i2 | 3072;
        if (k93Var.m6053T(i3 & 1, (i3 & 1171) != 1170)) {
            String str = j39Var.f15651a;
            String str2 = j39Var.f15652b;
            boolean zM6070f = ((i3 & 14) == 4 || ((i3 & 8) != 0 && k93Var.m6070f(se7Var))) | k93Var.m6070f(str) | k93Var.m6070f(str2);
            Object objM6051Q = k93Var.m6051Q();
            Object obj = ti1.f33974a;
            if (zM6070f || objM6051Q == obj) {
                objM6051Q = iz1.m5373w(new oe6(se7Var, str, str2, (byte) 0));
                k93Var.m6083l0(objM6051Q);
            }
            ef5 ef5VarM3830s = fy5.m3830s((ex2) objM6051Q, Boolean.valueOf(m1399m((sa6) se7Var.f32186i.getValue(), str, str2)), k93Var, 0);
            Object objM6051Q2 = k93Var.m6051Q();
            if (objM6051Q2 == obj) {
                objM6051Q2 = new jf5(Boolean.FALSE);
                k93Var.m6083l0(objM6051Q2);
            }
            jf5 jf5Var = (jf5) objM6051Q2;
            jf5Var.m5687H1(Boolean.valueOf(z && ((Boolean) ef5VarM3830s.getValue()).booleanValue()));
            tp2 tp2VarM8099d = op2.m8099d(x11.m11780Q(220, 0, null, 6), 2);
            k99 k99VarM11780Q = x11.m11780Q(220, 0, null, 6);
            Object objM6051Q3 = k93Var.m6051Q();
            if (objM6051Q3 == obj) {
                objM6051Q3 = new ec6((byte) 10);
                k93Var.m6083l0(objM6051Q3);
            }
            tp2 tp2VarM10355a = tp2VarM8099d.m10355a(op2.m8103h(k99VarM11780Q, (y73) objM6051Q3));
            ks2 ks2VarM8100e = op2.m8100e(x11.m11780Q(180, 0, null, 6), 2);
            k99 k99VarM11780Q2 = x11.m11780Q(180, 0, null, 6);
            Object objM6051Q4 = k93Var.m6051Q();
            if (objM6051Q4 == obj) {
                objM6051Q4 = new ec6((byte) 11);
                k93Var.m6083l0(objM6051Q4);
            }
            lb5 lb5Var = lb5.f19503i;
            hz0.m4749I(jf5Var, lb5Var, tp2VarM10355a, ks2VarM8100e.m6384a(op2.m8105j(k99VarM11780Q2, (y73) objM6051Q4)), "playerLosslessBadge", C0823w5.f38211f, k93Var, 224640 | ((i3 >> 6) & 112), 0);
            ob5Var2 = lb5Var;
        } else {
            k93Var.m6056W();
            ob5Var2 = ob5Var;
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new C0608qd((byte) 4, i, se7Var, j39Var, ob5Var2, z);
        }
    }

    /* JADX WARN: Code duplicated, block: B:82:0x0144  */
    /* JADX INFO: renamed from: b */
    public static final void m1388b(final fx6 fx6Var, ob5 ob5Var, final boolean z, final w73 w73Var, k93 k93Var, int i) {
        int i2;
        sq0 sq0VarM10358b;
        boolean z2;
        final boolean z3;
        String str;
        cj0 cj0Var;
        String str2;
        k93Var.m6067d0(-1058600673);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? k93Var.m6070f(fx6Var) : k93Var.m6074h(fx6Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= k93Var.m6070f(ob5Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= k93Var.m6072g(z) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= k93Var.m6074h(w73Var) ? 2048 : 1024;
        }
        if (k93Var.m6053T(i2 & 1, (i2 & 1171) != 1170)) {
            final fj0 fj0Var = fx6Var.f10194b;
            boolean zM6070f = k93Var.m6070f(fj0Var);
            Object objM6051Q = k93Var.m6051Q();
            Object obj = ti1.f33974a;
            if (zM6070f || objM6051Q == obj) {
                objM6051Q = new hy5(0);
                k93Var.m6083l0(objM6051Q);
            }
            final hy5 hy5Var = (hy5) objM6051Q;
            boolean zM6070f2 = k93Var.m6070f(fj0Var);
            Object objM6051Q2 = k93Var.m6051Q();
            if (zM6070f2 || objM6051Q2 == obj) {
                objM6051Q2 = i15.m4847q(Boolean.FALSE);
                k93Var.m6083l0(objM6051Q2);
            }
            final ef5 ef5Var = (ef5) objM6051Q2;
            boolean zM6070f3 = k93Var.m6070f(fj0Var) | k93Var.m6066d(hy5Var.m4727h());
            Object objM6051Q3 = k93Var.m6051Q();
            if (zM6070f3 || objM6051Q3 == obj) {
                objM6051Q3 = i15.m4847q(Boolean.FALSE);
                k93Var.m6083l0(objM6051Q3);
            }
            final ef5 ef5Var2 = (ef5) objM6051Q3;
            k93Var.m6061a0(592016624, k93Var.m6042H(fj0Var, Integer.valueOf(hy5Var.m4727h())));
            if (hy5Var.m4727h() > 0) {
                k93Var.m6065c0(592018654);
                sq0VarM10358b = tq0.m10358b(k93Var);
                k93Var.m6090p(false);
            } else {
                k93Var.m6065c0(1172744958);
                k93Var.m6090p(false);
                sq0VarM10358b = null;
            }
            k93Var.m6090p(false);
            if (sq0VarM10358b == null) {
                k93Var.m6065c0(592022470);
                sq0VarM10358b = (sq0) k93Var.m6078j(tq0.f34520a);
            } else {
                k93Var.m6065c0(592020920);
            }
            k93Var.m6090p(false);
            if (fx6Var.f10196d || ((Boolean) ef5Var.getValue()).booleanValue()) {
                z2 = true;
                z3 = true;
            } else {
                z2 = true;
                z3 = false;
            }
            if (!z || fj0Var == null || fx6Var.f10193a || z3) {
                z2 = false;
            }
            if (fj0Var == null || (cj0Var = fj0Var.f9497g) == null || (str2 = cj0Var.f4382e) == null) {
                str = fx6Var.f10195c;
            } else {
                str = nl8.m7654p0(str2) ? null : str2;
                if (str == null) {
                    str = fx6Var.f10195c;
                }
            }
            final jg8 jg8Var = (jg8) k93Var.m6078j(tq0.f34522c);
            final sq0 sq0Var = sq0VarM10358b;
            final boolean z4 = z2;
            final String str3 = str;
            C0863x8.m11953b(ob5Var, fv7.f10109n, e72.m2831y(-1019700855, new n83() { // from class: bx6
                /* JADX WARN: Code duplicated, block: B:58:0x021f  */
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r1v2 */
                /* JADX WARN: Type inference failed for: r1v4 */
                @Override // p000.n83
                /* JADX INFO: renamed from: g */
                public final Object mo25g(Object obj2, Object obj3, Object obj4) {
                    ef5 ef5Var3;
                    hy5 hy5Var2;
                    ef5 ef5Var4;
                    String strM2880a;
                    lb5 lb5Var;
                    C0769up c0769up;
                    int i3;
                    jg8 jg8Var2;
                    boolean z5;
                    String str4;
                    k93 k93Var2;
                    lb5 lb5Var2;
                    jg8 jg8Var3;
                    C0769up c0769up2;
                    C0769up c0769up3;
                    jg8 jg8Var4;
                    boolean z6;
                    k93 k93Var3;
                    C0769up c0769up4;
                    Object objM6051Q4;
                    fj0 fj0Var2;
                    wz0 wz0Var = (wz0) obj2;
                    k93 k93Var4 = (k93) obj3;
                    int iIntValue = ((Integer) obj4).intValue();
                    wz0Var.getClass();
                    if ((iIntValue & 6) == 0) {
                        iIntValue |= k93Var4.m6070f(wz0Var) ? 4 : 2;
                    }
                    if (k93Var4.m6053T(iIntValue & 1, (iIntValue & 19) != 18)) {
                        lb5 lb5Var3 = lb5.f19503i;
                        ob5 ob5VarM7960d = ob8.m7960d(lb5Var3, 1.0f);
                        jg8 jg8Var5 = jg8Var;
                        boolean zM6070f4 = k93Var4.m6070f(jg8Var5);
                        Object objM6051Q5 = k93Var4.m6051Q();
                        C0769up c0769up5 = ti1.f33974a;
                        if (zM6070f4 || objM6051Q5 == c0769up5) {
                            objM6051Q5 = new ip0(jg8Var5, (byte) 26);
                            k93Var4.m6083l0(objM6051Q5);
                        }
                        ax6.m698a(z14.m12788B(ob5VarM7960d, (y73) objM6051Q5), k93Var4, 0);
                        ob5 ob5VarM7970n = ob8.m7970n(lb5Var3, ((gb2) C0860x5.m11839H(new gb2(wz0Var.m11729d() * 0.84f), new gb2(wz0Var.m11728c() * 0.9f))).f10801i);
                        s15 s15VarM9036c = qz0.m9036c(fv7.f10109n, false);
                        int iHashCode = Long.hashCode(k93Var4.f17470T);
                        n16 n16VarM6082l = k93Var4.m6082l();
                        ob5 ob5VarM11941P = C0863x8.m11941P(k93Var4, ob5VarM7970n);
                        ni1.f23866d.getClass();
                        k93Var4.m6071f0();
                        if (k93Var4.f17469S) {
                            k93Var4.m6080k(te4.f33812a0);
                        } else {
                            k93Var4.m6089o0();
                        }
                        tt4.m10372G(fv7.f10075F, k93Var4, s15VarM9036c);
                        tt4.m10372G(fv7.f10074E, k93Var4, n16VarM6082l);
                        tt4.m10372G(fv7.f10076G, k93Var4, Integer.valueOf(iHashCode));
                        tt4.m10369D(k93Var4);
                        tt4.m10372G(fv7.f10073D, k93Var4, ob5VarM11941P);
                        ef5 ef5Var5 = ef5Var;
                        hy5 hy5Var3 = hy5Var;
                        boolean z7 = z4;
                        ef5 ef5Var6 = ef5Var2;
                        if (!z7 || (fj0Var2 = fj0Var) == null) {
                            ef5Var3 = ef5Var5;
                            hy5Var2 = hy5Var3;
                            ef5Var4 = ef5Var6;
                            k93Var4.m6065c0(1047921951);
                            k93Var4.m6090p(false);
                        } else {
                            k93Var4.m6065c0(1047196396);
                            ef5Var3 = ef5Var5;
                            hy5Var2 = hy5Var3;
                            ef5Var4 = ef5Var6;
                            yb4.m12573c(new fb7[]{tq0.f34520a.mo1659a(sq0Var), yq0.f42219a.mo1659a(Boolean.TRUE)}, e72.m2831y(-665709240, new C0278hf(fj0Var2, hy5Var3.m4727h(), hy5Var2, ef5Var3, ef5Var4), k93Var4), k93Var4, 48);
                            k93Var4.m6090p(false);
                        }
                        boolean zBooleanValue = ((Boolean) ef5Var4.getValue()).booleanValue();
                        boolean z8 = z3;
                        String str5 = str3;
                        if ((zBooleanValue && !z8) || str5 == null || nl8.m7654p0(str5)) {
                            lb5Var = lb5Var3;
                            z5 = z8;
                            str4 = str5;
                            i3 = 0;
                            jg8Var2 = jg8Var5;
                            c0769up = c0769up5;
                            k93Var4.m6065c0(1048252287);
                            k93Var4.m6090p(false);
                        } else {
                            k93Var4.m6065c0(1047999544);
                            if (z7) {
                                k93Var4.m6065c0(1048049050);
                                k93Var4.m6090p(false);
                                strM2880a = null;
                            } else {
                                k93Var4.m6065c0(1280734384);
                                strM2880a = ec4.m2880a((dl8) bk8.f2884q0.getValue(), new Object[0], k93Var4);
                                k93Var4.m6090p(false);
                            }
                            ob5 ob5VarM7960d2 = ob8.m7960d(lb5Var3, 1.0f);
                            boolean zM6070f5 = k93Var4.m6070f(jg8Var5);
                            Object objM6051Q6 = k93Var4.m6051Q();
                            if (zM6070f5 || objM6051Q6 == c0769up5) {
                                objM6051Q6 = new ip0(jg8Var5, (byte) 27);
                                k93Var4.m6083l0(objM6051Q6);
                            }
                            lb5Var = lb5Var3;
                            c0769up = c0769up5;
                            i3 = 0;
                            jg8Var2 = jg8Var5;
                            z5 = z8;
                            l14.m6457d(str5, strM2880a, z14.m12788B(ob5VarM7960d2, (y73) objM6051Q6), null, null, null, tm1.f34372b, 0.0f, null, 0, false, null, k93Var4, 12582912, 0, 8056);
                            str4 = str5;
                            k93Var4.m6090p(false);
                        }
                        boolean z9 = fx6Var.f10193a;
                        boolean z10 = z;
                        if (z9 && z10 && !z5) {
                            k93Var4.m6065c0(1048316116);
                            lb5 lb5Var4 = lb5Var;
                            ob5 ob5VarM7970n2 = ob8.m7970n(lb5Var4, 20.0f);
                            jg8 jg8Var6 = jg8Var2;
                            boolean zM6070f6 = k93Var4.m6070f(jg8Var6);
                            Object objM6051Q7 = k93Var4.m6051Q();
                            if (zM6070f6) {
                                c0769up4 = c0769up;
                            } else {
                                c0769up4 = c0769up;
                                if (objM6051Q7 == c0769up4) {
                                }
                                ob5 ob5VarM12788B = z14.m12788B(ob5VarM7970n2, (y73) objM6051Q7);
                                objM6051Q4 = k93Var4.m6051Q();
                                if (objM6051Q4 == c0769up4) {
                                    objM6051Q4 = new mu6((byte) 7);
                                    k93Var4.m6083l0(objM6051Q4);
                                }
                                jg8Var3 = jg8Var6;
                                c0769up2 = c0769up4;
                                lb5Var2 = lb5Var4;
                                la7.m6675a(e38.m2744b(ob5VarM12788B, i3, (y73) objM6051Q4), bc1.m1005c(0.7f, bc1.f2451e), 1.5f, 0L, 0, 0.0f, k93Var4, 432, 56);
                                k93Var2 = k93Var4;
                                k93Var2.m6090p(i3);
                            }
                            objM6051Q7 = new ip0(jg8Var6, (byte) 28);
                            k93Var4.m6083l0(objM6051Q7);
                            ob5 ob5VarM12788B2 = z14.m12788B(ob5VarM7970n2, (y73) objM6051Q7);
                            objM6051Q4 = k93Var4.m6051Q();
                            if (objM6051Q4 == c0769up4) {
                                objM6051Q4 = new mu6((byte) 7);
                                k93Var4.m6083l0(objM6051Q4);
                            }
                            jg8Var3 = jg8Var6;
                            c0769up2 = c0769up4;
                            lb5Var2 = lb5Var4;
                            la7.m6675a(e38.m2744b(ob5VarM12788B2, i3, (y73) objM6051Q4), bc1.m1005c(0.7f, bc1.f2451e), 1.5f, 0L, 0, 0.0f, k93Var4, 432, 56);
                            k93Var2 = k93Var4;
                            k93Var2.m6090p(i3);
                        } else {
                            k93Var2 = k93Var4;
                            lb5Var2 = lb5Var;
                            jg8Var3 = jg8Var2;
                            c0769up2 = c0769up;
                            k93Var2.m6065c0(1048603455);
                            k93Var2.m6090p(i3);
                        }
                        if (z5 && z10 && (str4 == 0 || nl8.m7654p0(str4))) {
                            k93Var2.m6065c0(1048689418);
                            String strM2880a2 = ec4.m2880a((dl8) oj8.f25640a.getValue(), new Object[i3], k93Var2);
                            long jM5801h = jo7.m5801h(4290032823L);
                            q03 q03VarM1997D = cp4.m1997D(k93Var2);
                            long jM8959o = qu4.m8959o(13);
                            long jM8959o2 = qu4.m8959o(20);
                            boolean zM6070f7 = k93Var2.m6070f(jg8Var3);
                            Object objM6051Q8 = k93Var2.m6051Q();
                            if (zM6070f7 || objM6051Q8 == c0769up2) {
                                objM6051Q8 = new ip0(jg8Var3, (byte) 29);
                                k93Var2.m6083l0(objM6051Q8);
                            }
                            ob5 ob5VarM12788B3 = z14.m12788B(lb5Var2, (y73) objM6051Q8);
                            k93 k93Var5 = k93Var2;
                            z6 = z10;
                            jg8Var4 = jg8Var3;
                            c0769up3 = c0769up2;
                            pw8.m8565b(strM2880a2, ob5VarM12788B3, jM5801h, jM8959o, null, null, q03VarM1997D, 0L, null, null, jM8959o2, 0, false, 0, 0, null, null, k93Var5, 24960, 48, 259944);
                            k93Var3 = k93Var5;
                            k93Var3.m6090p(i3);
                        } else {
                            c0769up3 = c0769up2;
                            jg8Var4 = jg8Var3;
                            z6 = z10;
                            k93Var3 = k93Var2;
                            k93Var3.m6065c0(1048938751);
                            k93Var3.m6090p(i3);
                        }
                        k93Var3.m6090p(true);
                        if (z5 && z6) {
                            k93Var3.m6065c0(397634480);
                            ef5 ef5Var7 = ef5Var3;
                            hy5 hy5Var4 = hy5Var2;
                            boolean zM6070f8 = k93Var3.m6070f(ef5Var7) | k93Var3.m6070f(hy5Var4);
                            w73 w73Var2 = w73Var;
                            boolean zM6070f9 = zM6070f8 | k93Var3.m6070f(w73Var2);
                            Object objM6051Q9 = k93Var3.m6051Q();
                            if (zM6070f9 || objM6051Q9 == c0769up3) {
                                objM6051Q9 = new qw4((byte) 17, ef5Var7, w73Var2, hy5Var4);
                                k93Var3.m6083l0(objM6051Q9);
                            }
                            w73 w73Var3 = (w73) objM6051Q9;
                            ob5 ob5VarM7531R = ni0.m7531R(ob8.m7964h(wz0Var.m11727b(lb5Var2, fv7.f10112q), 44.0f), 12.0f, 0.0f, 2);
                            jg8 jg8Var7 = jg8Var4;
                            boolean zM6070f10 = k93Var3.m6070f(jg8Var7);
                            Object objM6051Q10 = k93Var3.m6051Q();
                            if (zM6070f10 || objM6051Q10 == c0769up3) {
                                objM6051Q10 = new dx6(jg8Var7, i3);
                                k93Var3.m6083l0(objM6051Q10);
                            }
                            qp4.m8843b(w73Var3, z14.m12788B(ob5VarM7531R, (y73) objM6051Q10), false, null, null, C0863x8.f39929h, k93Var3, 196608, 28);
                            k93Var3.m6090p(i3);
                        } else {
                            k93Var3.m6065c0(398258169);
                            k93Var3.m6090p(i3);
                        }
                    } else {
                        k93Var4.m6056W();
                    }
                    return dc9.f5870a;
                }
            }, k93Var), k93Var, ((i2 >> 3) & 14) | 3120, 4);
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new C0608qd(fx6Var, ob5Var, z, w73Var, i);
        }
    }

    /* JADX INFO: renamed from: c */
    public static final void m1389c(w73 w73Var, float f, oi7 oi7Var, k93 k93Var, int i) {
        oi7 oi7Var2;
        w73Var.getClass();
        k93Var.m6067d0(-1062641768);
        int i2 = i | (k93Var.m6074h(w73Var) ? 4 : 2) | (k93Var.m6064c(f) ? 32 : 16) | 128;
        if (k93Var.m6053T(i2 & 1, (i2 & 147) != 146)) {
            k93Var.m6058Y();
            if ((i & 1) == 0 || k93Var.m6036B()) {
                pk9 pk9VarM13103a = zs4.m13103a(k93Var);
                if (pk9VarM13103a == null) {
                    fr2.m3619r("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                    return;
                }
                oi7Var = (oi7) x11.m11772I(fk7.m3566a(oi7.class), pk9VarM13103a.mo1183e(), null, kf2.m6234n(pk9VarM13103a), c84.m1626a(k93Var), null);
            } else {
                k93Var.m6056W();
            }
            int i3 = i2 & (-897);
            oi7 oi7Var3 = oi7Var;
            k93Var.m6091q();
            ef5 ef5VarM3832u = fy5.m3832u(oi7Var3.f25507c, k93Var, 0);
            boolean zM6070f = k93Var.m6070f(oi7Var3);
            Object objM6051Q = k93Var.m6051Q();
            if (zM6070f || objM6051Q == ti1.f33974a) {
                objM6051Q = new C0935z6(oi7Var3, null, (byte) 23);
                k93Var.m6083l0(objM6051Q);
            }
            ni0.m7556k((m83) objM6051Q, k93Var, oi7Var3);
            int i4 = i3 << 6;
            ji7.m5715b((ni7) ef5VarM3832u.getValue(), oi7Var3, w73Var, f, k93Var, ni7.f23884k | (i4 & 896) | (i4 & 7168));
            oi7Var2 = oi7Var3;
        } else {
            k93Var.m6056W();
            oi7Var2 = oi7Var;
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new C0425lf(w73Var, f, oi7Var2, i, (byte) 8);
        }
    }

    /* JADX INFO: renamed from: d */
    public static final al8 m1390d(e44 e44Var, String str) {
        e44Var.getClass();
        str.getClass();
        return new al8(str, e44Var.f7101a);
    }

    /* JADX INFO: renamed from: e */
    public static float m1391e(float[] fArr) {
        if (fArr.length < 6) {
            return 0.0f;
        }
        float f = fArr[0];
        float f2 = fArr[1];
        float f3 = fArr[2];
        float f4 = fArr[3];
        float f5 = fArr[4];
        float f6 = fArr[5];
        float fM10159b = tc5.m10159b(f, f6, (((f3 * f6) + ((f2 * f5) + (f * f4))) - (f4 * f5)) - (f2 * f3), 0.5f);
        return fM10159b < 0.0f ? -fM10159b : fM10159b;
    }

    /* JADX INFO: renamed from: f */
    public static final int m1392f(long[] jArr, long j) {
        int length = jArr.length - 1;
        int i = 0;
        while (i <= length) {
            int i2 = (i + length) >>> 1;
            long j2 = jArr[i2];
            if (j > j2) {
                i = i2 + 1;
            } else {
                if (j >= j2) {
                    return i2;
                }
                length = i2 - 1;
            }
        }
        return -(i + 1);
    }

    /* JADX INFO: renamed from: g */
    public static final a74 m1393g(Collection collection, de7 de7Var) {
        Collection collection2 = collection;
        ArrayList arrayListM12056g0 = xb1.m12056g0(collection2);
        ArrayList arrayList = new ArrayList(yb1.m12566V(arrayListM12056g0, 10));
        int size = arrayListM12056g0.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayListM12056g0.get(i2);
            i2++;
            arrayList.add(m1395i(obj, de7Var));
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList2 = new ArrayList();
        int size2 = arrayList.size();
        int i3 = 0;
        while (i3 < size2) {
            Object obj2 = arrayList.get(i3);
            i3++;
            if (hashSet.add(((a74) obj2).mo24e().mo3220a())) {
                arrayList2.add(obj2);
            }
        }
        if (arrayList2.size() > 1) {
            StringBuilder sb = new StringBuilder("Serializing collections of different element types is not yet supported. Selected serializers: ");
            ArrayList arrayList3 = new ArrayList(yb1.m12566V(arrayList2, 10));
            int size3 = arrayList2.size();
            while (i < size3) {
                Object obj3 = arrayList2.get(i);
                i++;
                arrayList3.add(((a74) obj3).mo24e().mo3220a());
            }
            sb.append(arrayList3);
            throw new IllegalStateException(sb.toString().toString());
        }
        a74 a74Var = (a74) xb1.m12030J0(arrayList2);
        if (a74Var == null) {
            a74Var = hl8.f12990a;
        }
        if (!a74Var.mo24e().mo3925c() && (!(collection2 instanceof Collection) || !collection2.isEmpty())) {
            Iterator it = collection2.iterator();
            while (it.hasNext()) {
                if (it.next() == null) {
                    return fy5.m3837z(a74Var);
                }
            }
        }
        return a74Var;
    }

    /* JADX INFO: renamed from: h */
    public static final pr3 m1394h() {
        pr3 pr3Var = f3466a;
        if (pr3Var != null) {
            return pr3Var;
        }
        or3 or3Var = new or3("Filled.MusicNote", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = hi9.f12865a;
        te8 te8Var = new te8(bc1.f2448b);
        vk1 vk1Var = new vk1((byte) 14);
        vk1Var.m11052F(12.0f, 3.0f);
        vk1Var.m11061O(10.55f);
        vk1Var.m11066y(-0.59f, -0.34f, -1.27f, -0.55f, -2.0f, -0.55f);
        vk1Var.m11066y(-2.21f, 0.0f, -4.0f, 1.79f, -4.0f, 4.0f);
        vk1Var.m11056J(1.79f, 4.0f, 4.0f, 4.0f);
        vk1Var.m11056J(4.0f, -1.79f, 4.0f, -4.0f);
        vk1Var.m11060N(7.0f);
        vk1Var.m11048B(4.0f);
        vk1Var.m11060N(3.0f);
        vk1Var.m11048B(-6.0f);
        vk1Var.m11064w();
        or3.m8122d(or3Var, (ArrayList) vk1Var.f37208i, te8Var);
        pr3 pr3VarM8125e = or3Var.m8125e();
        f3466a = pr3VarM8125e;
        return pr3VarM8125e;
    }

    /* JADX INFO: renamed from: i */
    public static final a74 m1395i(Object obj, de7 de7Var) {
        de7Var.getClass();
        if (obj == null) {
            return fy5.m3837z(hl8.f12990a);
        }
        if (obj instanceof List) {
            return new h00(m1393g((Collection) obj, de7Var), (byte) 0);
        }
        if (obj instanceof Object[]) {
            Object[] objArr = (Object[]) obj;
            Object obj2 = objArr.length == 0 ? null : objArr[0];
            return obj2 != null ? m1395i(obj2, de7Var) : new h00(hl8.f12990a, (byte) 0);
        }
        if (obj instanceof Set) {
            return new h00(m1393g((Collection) obj, de7Var), (byte) 2);
        }
        if (obj instanceof Map) {
            Map map = (Map) obj;
            return new se3(m1393g(map.keySet(), de7Var), m1393g(map.values(), de7Var), (byte) 1);
        }
        fk7.m3566a(obj.getClass());
        return vz4.m11164A(fk7.m3566a(obj.getClass()));
    }

    /* JADX INFO: renamed from: j */
    public static int m1396j(int i) {
        if (i == 1) {
            return 0;
        }
        if (i == 2) {
            return 1;
        }
        if (i == 4) {
            return 2;
        }
        if (i == 8) {
            return 3;
        }
        if (i == 16) {
            return 4;
        }
        if (i == 32) {
            return 5;
        }
        if (i == 64) {
            return 6;
        }
        if (i == 128) {
            return 7;
        }
        if (i == 256) {
            return 8;
        }
        if (i == 512) {
            return 9;
        }
        fr2.m3618q(ov6.m8185m(i, "type needs to be >= FIRST and <= LAST, type="));
        return 0;
    }

    /* JADX INFO: renamed from: k */
    public static final boolean m1397k(uk5 uk5Var) {
        if (z14.m12812k(uk5Var, sk5.f32500i)) {
            return true;
        }
        pk5 pk5Var = uk5Var instanceof pk5 ? (pk5) uk5Var : null;
        return pk5Var != null && pk5Var.f27406i == 401;
    }

    /* JADX INFO: renamed from: l */
    public static final boolean m1398l(int i, KeyEvent keyEvent) {
        return ((int) (ds7.m2466H(keyEvent) >> 32)) == i;
    }

    /* JADX INFO: renamed from: m */
    public static final boolean m1399m(sa6 sa6Var, String str, String str2) {
        j39 j39VarM9709c = sa6Var.m9709c();
        return j39VarM9709c != null && sa6Var.f32027u && z14.m12812k(j39VarM9709c.f15651a, str) && ul8.m10755S(j39VarM9709c.f15652b, str2, true);
    }

    /* JADX INFO: renamed from: n */
    public static long m1400n(long j, y04 y04Var, a38 a38Var) {
        long jM8900c;
        int i = dx8.f6869c;
        long jM12373a = y04Var.m12373a((int) (j >> 32), true);
        long jM12373a2 = dx8.m2611d(j) ? jM12373a : y04Var.m12373a((int) (j & 4294967295L), true);
        xl9 xl9Var = null;
        xl9 xl9Var2 = a38Var != null ? a38Var.f120a : null;
        if (dx8.m2611d(j)) {
            xl9Var = xl9Var2;
        } else if (a38Var != null) {
            xl9Var = a38Var.f121b;
        }
        if (xl9Var2 != null && !dx8.m2611d(jM12373a)) {
            int iOrdinal = xl9Var2.ordinal();
            if (iOrdinal == 0) {
                int i2 = (int) (jM12373a >> 32);
                jM12373a = qr4.m8900c(i2, i2);
            } else {
                if (iOrdinal != 1) {
                    fr2.m3615n();
                    return 0L;
                }
                int i3 = (int) (jM12373a & 4294967295L);
                jM12373a = qr4.m8900c(i3, i3);
            }
        }
        if (xl9Var != null && !dx8.m2611d(jM12373a2)) {
            int iOrdinal2 = xl9Var.ordinal();
            if (iOrdinal2 == 0) {
                int i4 = (int) (jM12373a2 >> 32);
                jM8900c = qr4.m8900c(i4, i4);
            } else {
                if (iOrdinal2 != 1) {
                    fr2.m3615n();
                    return 0L;
                }
                int i5 = (int) (jM12373a2 & 4294967295L);
                jM8900c = qr4.m8900c(i5, i5);
            }
            jM12373a2 = jM8900c;
        }
        int iMin = Math.min(dx8.m2614g(jM12373a), dx8.m2614g(jM12373a2));
        int iMax = Math.max(dx8.m2613f(jM12373a), dx8.m2613f(jM12373a2));
        return dx8.m2615h(j) ? qr4.m8900c(iMax, iMin) : qr4.m8900c(iMin, iMax);
    }

    /* JADX INFO: renamed from: o */
    public static tn1 m1401o(vy5 vy5Var, String str, tn1 tn1Var) throws qy5 {
        String string;
        tn1Var.getClass();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayListM13010J = zl5.m13010J(new ry5(tn1Var, vy5Var, 0));
        while (true) {
            ry5 ry5Var = (ry5) xb1.m12025E0(arrayListM13010J);
            if (ry5Var != null) {
                tn1 tn1Var2 = (tn1) ry5Var.f31320a.mo673a();
                int iIntValue = ry5Var.f31322c;
                vy5 vy5Var2 = ry5Var.f31321b;
                List list = vy5Var2.f37825a;
                List list2 = vy5Var2.f37826b;
                int size = list.size();
                int i = 0;
                while (true) {
                    if (i >= size) {
                        if (!list2.isEmpty()) {
                            int size2 = list2.size() - 1;
                            if (size2 < 0) {
                                break;
                            }
                            while (true) {
                                int i2 = size2 - 1;
                                arrayListM13010J.add(new ry5(tn1Var2, (vy5) list2.get(size2), iIntValue));
                                if (i2 >= 0) {
                                    size2 = i2;
                                }
                            }
                        } else {
                            if (iIntValue != str.length()) {
                                arrayList.add(new py5(iIntValue, C0158e6.f7178m));
                                break;
                            }
                            return tn1Var2;
                        }
                    } else {
                        Object objMo212a = ((uy5) vy5Var2.f37825a.get(i)).mo212a(tn1Var2, str, iIntValue);
                        if (!(objMo212a instanceof Integer)) {
                            if (objMo212a instanceof py5) {
                                arrayList.add((py5) objMo212a);
                                break;
                            }
                            fr2.m3619r(ov6.m8186n(objMo212a, "Unexpected parse result: "));
                            return null;
                        }
                        iIntValue = ((Number) objMo212a).intValue();
                        i++;
                    }
                }
            } else {
                if (arrayList.size() > 1) {
                    ac1.m224X(arrayList, new vk4((byte) 4));
                }
                if (arrayList.size() == 1) {
                    string = "Position " + ((py5) arrayList.get(0)).f28132a + ": " + ((String) ((py5) arrayList.get(0)).f28133b.mo240b());
                } else {
                    StringBuilder sb = new StringBuilder(arrayList.size() * 33);
                    xb1.m12065p0(arrayList, sb, ", ", new xs5((byte) 13), 56);
                    string = sb.toString();
                }
                throw new qy5(string);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: p */
    public static final void m1402p(nb5 nb5Var, w73 w73Var) {
        jp5 jp5Var = nb5Var.f23507o;
        if (jp5Var == null) {
            jp5Var = new jp5((ip5) nb5Var);
            nb5Var.f23507o = jp5Var;
        }
        bw5 snapshotObserver = C0823w5.m11356S(nb5Var).getSnapshotObserver();
        snapshotObserver.f3348a.m4495d(w73Var, jp5.f16590j, jp5Var);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: q */
    public static final Object m1403q(ha4 ha4Var, pn1 pn1Var) {
        kh9 kh9Var;
        ha4 ha4Var2;
        Throwable th;
        s01 s01Var;
        if (pn1Var instanceof kh9) {
            kh9Var = (kh9) pn1Var;
            int i = kh9Var.f17915o;
            if ((i & Integer.MIN_VALUE) != 0) {
                kh9Var.f17915o = i - Integer.MIN_VALUE;
            } else {
                kh9Var = new kh9(pn1Var);
            }
        } else {
            kh9Var = new kh9(pn1Var);
        }
        Object obj = kh9Var.f17914n;
        int i2 = kh9Var.f17915o;
        if (i2 != 0) {
            if (i2 != 1) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            s01Var = kh9Var.f17913m;
            ha4Var2 = kh9Var.f17912l;
            try {
                yy4.m12769w(obj);
                kf2.m6232l(ha4Var2, null);
                return s01Var;
            } catch (Throwable th2) {
                th = th2;
                try {
                    throw th;
                } catch (Throwable th3) {
                    kf2.m6232l(ha4Var2, th);
                    throw th3;
                }
            }
        }
        yy4.m12769w(obj);
        try {
            s01 s01Var2 = new s01();
            kh9Var.f17912l = ha4Var;
            kh9Var.f17913m = s01Var2;
            kh9Var.f17915o = 1;
            Object objM10888T = v15.m10888T(ha4Var.f12445i, s01Var2, kh9Var);
            ap1 ap1Var = ap1.f1423i;
            if (objM10888T == ap1Var) {
                return ap1Var;
            }
            ha4Var2 = ha4Var;
            s01Var = s01Var2;
            kf2.m6232l(ha4Var2, null);
            return s01Var;
        } catch (Throwable th4) {
            ha4Var2 = ha4Var;
            th = th4;
            throw th;
        }
    }

    /* JADX INFO: renamed from: r */
    public static final ob5 m1404r(ob5 ob5Var, float f, float f2) {
        return (f == 1.0f && f2 == 1.0f) ? ob5Var : z14.m12789C(ob5Var, f, f2, 0.0f, 0.0f, null, 1048572);
    }

    /* JADX INFO: renamed from: s */
    public static final void m1405s(xi5 xi5Var, zy4 zy4Var) {
        Object obj;
        xi5Var.getClass();
        zy4Var.getClass();
        int iOrdinal = zy4Var.ordinal();
        if (iOrdinal == 0) {
            obj = ai3.INSTANCE;
        } else if (iOrdinal == 1) {
            obj = n08.INSTANCE;
        } else if (iOrdinal == 2) {
            obj = cf1.INSTANCE;
        } else {
            if (iOrdinal != 3) {
                fr2.m3615n();
                return;
            }
            obj = r95.INSTANCE;
        }
        qi5 qi5VarM5114g = xi5Var.f40371b.m5114g();
        if (qi5VarM5114g != null) {
            int i = qi5.f28866m;
            if (s85.m9673t(qi5VarM5114g, fk7.m3566a(obj.getClass()))) {
                return;
            }
        }
        xi5Var.m12194b(new kw4(xi5Var, (byte) 21), obj);
    }

    /* JADX INFO: renamed from: t */
    public static final a74 m1406t(de7 de7Var, n99 n99Var) {
        de7Var.getClass();
        n99Var.getClass();
        p91 p91Var = n99Var.f23463a;
        r99 r99Var = n99Var.f23464b;
        if (r99Var != null) {
            List list = r99Var.f30189b;
            a74 a74Var = null;
            if (!list.isEmpty()) {
                a74 a74VarM11165B = vz4.m11165B(de7Var, r99Var, false);
                if (a74VarM11165B == null) {
                    ArrayList arrayList = new ArrayList();
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        try {
                            r99 r99Var2 = ((d74) it.next()).f5631b;
                            if (r99Var2 == null || vz4.m11165B(de7Var, r99Var2, false) != null) {
                                r99Var2 = null;
                            }
                            if (r99Var2 != null) {
                                arrayList.add(r99Var2);
                            }
                        } catch (Exception unused) {
                        }
                    }
                    if (!arrayList.isEmpty()) {
                        String strM12066q0 = xb1.m12066q0(arrayList, null, null, null, new sw7((byte) 20), 31);
                        ox5 ox5Var = arrayList.size() == 1 ? new ox5("", "is") : new ox5("s", "are");
                        String str = (String) ox5Var.f26456i;
                        String str2 = (String) ox5Var.f26457j;
                        StringBuilder sb = new StringBuilder("Serializer for type argument");
                        sb.append(str);
                        sb.append(' ');
                        sb.append(strM12066q0);
                        sb.append(' ');
                        sb.append(str2);
                        sb.append(" not found for '");
                        sb.append(p91Var.m8338d());
                        sb.append("'. Ensure that the listed type");
                        sb.append(str);
                        sb.append(' ');
                        px7.m8574k(ov6.m8187o(sb, str2, " marked as '@Serializable'."));
                        return null;
                    }
                } else {
                    a74Var = a74VarM11165B;
                }
            }
            if (a74Var != null) {
                return a74Var;
            }
        }
        a74 a74VarM11164A = vz4.m11164A(p91Var);
        if (r99Var != null && r99Var.mo926a()) {
            a74VarM11164A = fy5.m3837z(a74VarM11164A);
        }
        return a74VarM11164A;
    }

    /* JADX INFO: renamed from: u */
    public static final boolean m1407u(qi5 qi5Var) {
        qi5Var.getClass();
        int i = qi5.f28866m;
        return s85.m9673t(qi5Var, fk7.m3566a(ai3.class)) || s85.m9673t(qi5Var, fk7.m3566a(n08.class)) || s85.m9673t(qi5Var, fk7.m3566a(cf1.class)) || s85.m9673t(qi5Var, fk7.m3566a(r95.class));
    }

    /* JADX INFO: renamed from: v */
    public static String m1408v(int i) {
        if (i == 0) {
            return "Clamp";
        }
        if (i == 1) {
            return "Repeated";
        }
        if (i == 2) {
            return "Mirror";
        }
        return i == 3 ? "Decal" : "Unknown";
    }

    /* JADX INFO: renamed from: w */
    public static void m1409w(int i, int i2) {
        String strM11185X;
        if (i < 0 || i >= i2) {
            if (i < 0) {
                strM11185X = vz4.m11185X("%s (%s) must not be negative", "index", Integer.valueOf(i));
            } else {
                if (i2 < 0) {
                    StringBuilder sb = new StringBuilder(String.valueOf(i2).length() + 15);
                    sb.append("negative size: ");
                    sb.append(i2);
                    throw new IllegalArgumentException(sb.toString());
                }
                strM11185X = vz4.m11185X("%s (%s) must be less than size (%s)", "index", Integer.valueOf(i), Integer.valueOf(i2));
            }
            throw new IndexOutOfBoundsException(strM11185X);
        }
    }

    /* JADX INFO: renamed from: x */
    public static void m1410x(int i, int i2, int i3) {
        String strM1411y;
        if (i < 0 || i2 < i || i2 > i3) {
            if (i < 0 || i > i3) {
                strM1411y = m1411y(i, "start index", i3);
            } else {
                strM1411y = (i2 < 0 || i2 > i3) ? m1411y(i2, "end index", i3) : vz4.m11185X("end index (%s) must not be less than start index (%s)", Integer.valueOf(i2), Integer.valueOf(i));
            }
            throw new IndexOutOfBoundsException(strM1411y);
        }
    }

    /* JADX INFO: renamed from: y */
    public static String m1411y(int i, String str, int i2) {
        if (i < 0) {
            return vz4.m11185X("%s (%s) must not be negative", str, Integer.valueOf(i));
        }
        if (i2 >= 0) {
            return vz4.m11185X("%s (%s) must not be greater than size (%s)", str, Integer.valueOf(i), Integer.valueOf(i2));
        }
        StringBuilder sb = new StringBuilder(String.valueOf(i2).length() + 15);
        sb.append("negative size: ");
        sb.append(i2);
        throw new IllegalArgumentException(sb.toString());
    }
}

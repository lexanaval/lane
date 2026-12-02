package p000;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.database.SQLException;
import android.os.Build;
import android.os.Bundle;
import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class rq4 {

    /* JADX INFO: renamed from: a */
    public static pr3 f31005a;

    /* JADX INFO: renamed from: b */
    public static pr3 f31006b;

    /* JADX WARN: Code duplicated, block: B:10:0x001f  */
    /* JADX INFO: renamed from: A */
    public static final u62 m9381A(c82 c82Var, String str) {
        c82Var.getClass();
        str.getClass();
        h62 h62VarM1606e = c82Var.m1606e();
        if (h62VarM1606e.m4387a()) {
            u62 u62Var = h62VarM1606e.f12235a;
            if (!z14.m12812k(u62Var != null ? u62Var.f35180b : null, str)) {
                h62VarM1606e = null;
            }
        } else {
            h62VarM1606e = null;
        }
        if (h62VarM1606e != null) {
            return h62VarM1606e.f12235a;
        }
        return null;
    }

    /* JADX INFO: renamed from: B */
    public static void m9382B(int i, Object[] objArr) {
        for (int i2 = 0; i2 < i; i2++) {
            if (objArr[i2] == null) {
                StringBuilder sb = new StringBuilder(String.valueOf(i2).length() + 9);
                sb.append("at index ");
                sb.append(i2);
                throw new NullPointerException(sb.toString());
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:103:0x02a8  */
    /* JADX WARN: Code duplicated, block: B:140:0x0408  */
    /* JADX WARN: Code duplicated, block: B:72:0x0190  */
    /* JADX WARN: Code duplicated, block: B:77:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:81:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:85:0x0214  */
    /* JADX WARN: Code duplicated, block: B:89:0x023e  */
    /* JADX WARN: Code duplicated, block: B:92:0x026b  */
    /* JADX WARN: Code duplicated, block: B:93:0x026d  */
    /* JADX WARN: Code duplicated, block: B:98:0x027b  */
    /* JADX INFO: renamed from: a */
    public static final void m9383a(w73 w73Var, m83 m83Var, float f, ir4 ir4Var, v78 v78Var, m83 m83Var2, y73 y73Var, y73 y73Var2, k93 k93Var, int i) {
        k93 k93Var2;
        ir4 ir4Var2;
        v78 v78Var2;
        ir4 ir4Var3;
        int i2;
        v78 v78Var3;
        C0769up c0769up;
        boolean z;
        boolean zM6074h;
        Object objM6051Q;
        ir4 ir4Var4;
        r49 r49Var;
        ef5 ef5Var;
        boolean zM6074h2;
        Object objM6051Q2;
        boolean zM6074h3;
        Object objM6051Q3;
        boolean zM6074h4;
        Object objM6051Q4;
        boolean z2;
        boolean z3;
        Object objM6051Q5;
        ef5 ef5Var2;
        boolean zM6074h5;
        Object objM6051Q6;
        ef5 ef5Var3;
        Object next;
        w73Var.getClass();
        m83Var.getClass();
        k93Var.m6067d0(1234273019);
        int i3 = i | (k93Var.m6074h(w73Var) ? 4 : 2) | (k93Var.m6074h(m83Var) ? 32 : 16) | (k93Var.m6064c(f) ? 256 : 128) | 9216 | (k93Var.m6074h(m83Var2) ? 131072 : 65536) | (k93Var.m6074h(y73Var) ? 1048576 : 524288) | (k93Var.m6074h(y73Var2) ? 8388608 : 4194304);
        if (k93Var.m6053T(i3 & 1, (4793491 & i3) != 4793490)) {
            k93Var.m6058Y();
            int i4 = i & 1;
            C0769up c0769up2 = ti1.f33974a;
            if (i4 == 0 || k93Var.m6036B()) {
                pk9 pk9VarM13103a = zs4.m13103a(k93Var);
                if (pk9VarM13103a == null) {
                    fr2.m3619r("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                    return;
                }
                ir4Var3 = (ir4) x11.m11772I(fk7.m3566a(ir4.class), pk9VarM13103a.mo1183e(), null, kf2.m6234n(pk9VarM13103a), c84.m1626a(k93Var), null);
                qx7 qx7VarM1626a = c84.m1626a(k93Var);
                boolean zM6070f = k93Var.m6070f(null) | k93Var.m6070f(qx7VarM1626a);
                Object objM6051Q7 = k93Var.m6051Q();
                if (zM6070f || objM6051Q7 == c0769up2) {
                    objM6051Q7 = ov6.m8183k(v78.class, qx7VarM1626a, null, null, k93Var);
                }
                i2 = i3 & (-64513);
                v78Var3 = (v78) objM6051Q7;
            } else {
                k93Var.m6056W();
                ir4Var3 = ir4Var;
                i2 = i3 & (-64513);
                v78Var3 = v78Var;
            }
            k93Var.m6091q();
            ef5 ef5VarM3832u = fy5.m3832u(ir4Var3.f15052d, k93Var, 0);
            Object objM6051Q8 = k93Var.m6051Q();
            if (objM6051Q8 == c0769up2) {
                objM6051Q8 = i15.m4847q(Boolean.FALSE);
                k93Var.m6083l0(objM6051Q8);
            }
            ef5 ef5Var4 = (ef5) objM6051Q8;
            boolean zM6068e = k93Var.m6068e(((fr4) ef5VarM3832u.getValue()).f9854i);
            Object objM6051Q9 = k93Var.m6051Q();
            if (zM6068e || objM6051Q9 == c0769up2) {
                objM6051Q9 = i15.m4847q(null);
                k93Var.m6083l0(objM6051Q9);
            }
            ef5 ef5Var5 = (ef5) objM6051Q9;
            boolean z4 = (i2 & 29360128) == 8388608;
            Object objM6051Q10 = k93Var.m6051Q();
            if (z4 || objM6051Q10 == c0769up2) {
                objM6051Q10 = new C0534od(y73Var2, (byte) 9);
                k93Var.m6083l0(objM6051Q10);
            }
            r49 r49VarM2088y = cr4.m2088y((y73) objM6051Q10, k93Var);
            Long lValueOf = Long.valueOf(((fr4) ef5VarM3832u.getValue()).f9854i);
            boolean zM6070f2 = k93Var.m6070f(r49VarM2088y);
            Object objM6051Q11 = k93Var.m6051Q();
            if (zM6070f2) {
                c0769up = c0769up2;
            } else {
                c0769up = c0769up2;
                if (objM6051Q11 == c0769up) {
                }
                ni0.m7556k((m83) objM6051Q11, k93Var, lValueOf);
                if (((Boolean) ef5Var4.getValue()).booleanValue() || !ir4Var3.m5245t(((fr4) ef5VarM3832u.getValue()).f9854i)) {
                    z = false;
                    k93Var.m6065c0(1013383751);
                } else {
                    k93Var.m6065c0(725425002);
                    z = false;
                    cr4.m2067c(r49VarM2088y, k93Var, 0);
                }
                k93Var.m6090p(z);
                zM6074h = k93Var.m6074h(ir4Var3) | k93Var.m6070f(ef5Var5) | k93Var.m6070f(r49VarM2088y);
                objM6051Q = k93Var.m6051Q();
                if (!zM6074h || objM6051Q == c0769up) {
                    ir4 ir4Var5 = ir4Var3;
                    objM6051Q = new C0437lr(ir4Var5, ef5Var4, r49VarM2088y, ef5Var5, (byte) 13);
                    ir4Var4 = ir4Var5;
                    r49Var = r49VarM2088y;
                    ef5Var = ef5Var5;
                    k93Var.m6083l0(objM6051Q);
                } else {
                    r49Var = r49VarM2088y;
                    ir4Var4 = ir4Var3;
                    ef5Var = ef5Var5;
                }
                fy5.m3817f(ir4Var4, null, (y73) objM6051Q, k93Var, 8);
                fr4 fr4Var = (fr4) ef5VarM3832u.getValue();
                zM6074h2 = k93Var.m6074h(ir4Var4);
                objM6051Q2 = k93Var.m6051Q();
                if (zM6074h2 || objM6051Q2 == c0769up) {
                    objM6051Q2 = new vi3(0, ir4Var4, ir4.class, "refresh", "refresh()V", 0, (byte) 11);
                    k93Var.m6083l0(objM6051Q2);
                }
                w73 w73Var2 = (w73) ((x83) objM6051Q2);
                zM6074h3 = k93Var.m6074h(ir4Var4);
                objM6051Q3 = k93Var.m6051Q();
                if (zM6074h3 || objM6051Q3 == c0769up) {
                    objM6051Q3 = new vi3(0, ir4Var4, ir4.class, "loadMore", "loadMore()V", 0, (byte) 12);
                    k93Var.m6083l0(objM6051Q3);
                }
                w73 w73Var3 = (w73) ((x83) objM6051Q3);
                zM6074h4 = k93Var.m6074h(ir4Var4);
                objM6051Q4 = k93Var.m6051Q();
                if (zM6074h4 || objM6051Q4 == c0769up) {
                    objM6051Q4 = new vi3(0, ir4Var4, ir4.class, "retry", "retry()V", 0, (byte) 13);
                    k93Var.m6083l0(objM6051Q4);
                }
                w73 w73Var4 = (w73) ((x83) objM6051Q4);
                boolean zM6074h6 = k93Var.m6074h(ir4Var4) | k93Var.m6070f(ef5VarM3832u);
                if ((i2 & 112) == 32) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                z3 = zM6074h6 | z2;
                objM6051Q5 = k93Var.m6051Q();
                if (!z3 || objM6051Q5 == c0769up) {
                    ef5Var2 = ef5Var;
                    C0437lr c0437lr = new C0437lr(ir4Var4, ef5Var4, ef5VarM3832u, m83Var, (byte) 14);
                    k93Var.m6083l0(c0437lr);
                    objM6051Q5 = c0437lr;
                } else {
                    ef5Var2 = ef5Var;
                }
                y73 y73Var3 = (y73) objM6051Q5;
                zM6074h5 = k93Var.m6074h(ir4Var4) | k93Var.m6070f(ef5VarM3832u) | k93Var.m6070f(ef5Var2);
                objM6051Q6 = k93Var.m6051Q();
                if (!zM6074h5 || objM6051Q6 == c0769up) {
                    ef5 ef5Var6 = ef5Var2;
                    objM6051Q6 = new C0437lr(ir4Var4, ef5Var4, ef5VarM3832u, ef5Var6, (byte) 15);
                    ef5Var3 = ef5Var6;
                    k93Var.m6083l0(objM6051Q6);
                } else {
                    ef5Var3 = ef5Var2;
                }
                x83 x83Var = null;
                C0769up c0769up3 = c0769up;
                ar4.m556g(fr4Var, w73Var, w73Var2, w73Var3, w73Var4, y73Var3, (y73) objM6051Q6, f, null, 0L, null, null, k93Var, ((i2 << 3) & 112) | ((i2 << 15) & 29360128));
                k93Var2 = k93Var;
                if (((Boolean) ef5Var4.getValue()).booleanValue() || !ir4Var4.m5245t(((fr4) ef5VarM3832u.getValue()).f9854i)) {
                    k93Var2.m6065c0(1014957063);
                    k93Var2.m6090p(false);
                } else {
                    k93Var2.m6065c0(725462976);
                    Iterator it = ((fr4) ef5VarM3832u.getValue()).f9846a.iterator();
                    do {
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                    } while (!z14.m12812k(((eq4) next).f8198a, (String) ef5Var3.getValue()));
                    eq4 eq4Var = (eq4) next;
                    j39 j39VarM6959t = eq4Var != null ? lq4.m6959t(eq4Var) : null;
                    if (j39VarM6959t == null) {
                        k93Var2.m6065c0(1014515777);
                        k93Var2.m6090p(false);
                    } else {
                        k93Var2.m6065c0(1014515778);
                        boolean zM6074h7 = k93Var2.m6074h(v78Var3);
                        Object objM6051Q12 = k93Var2.m6051Q();
                        if (zM6074h7 || objM6051Q12 == c0769up3) {
                            objM6051Q12 = new d54(2, v78Var3, v78.class, "createTrackLink", "createTrackLink(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0, (byte) 13);
                            k93Var2.m6083l0(objM6051Q12);
                        }
                        w83 w83Var = (x83) objM6051Q12;
                        if (y73Var2 != null) {
                            k93Var2.m6065c0(-1362717462);
                            boolean zM6070f3 = k93Var2.m6070f(r49Var);
                            Object objM6051Q13 = k93Var2.m6051Q();
                            if (zM6070f3 || objM6051Q13 == c0769up3) {
                                objM6051Q13 = new v84(1, r49Var, r49.class, "open", "open(Ljava/util/List;)V", 0, (byte) 5);
                                k93Var2.m6083l0(objM6051Q13);
                            }
                            x83Var = (x83) objM6051Q13;
                        } else {
                            k93Var2.m6065c0(-1362685440);
                        }
                        k93Var2.m6090p(false);
                        boolean zM6070f4 = k93Var2.m6070f(ef5Var3);
                        Object objM6051Q14 = k93Var2.m6051Q();
                        if (zM6070f4 || objM6051Q14 == c0769up3) {
                            objM6051Q14 = new lh4(ef5Var3, (byte) 3);
                            k93Var2.m6083l0(objM6051Q14);
                        }
                        qr4.m8901d(j39VarM6959t, (w73) objM6051Q14, null, m83Var2, null, null, null, null, false, null, (m83) w83Var, false, y73Var, (y73) x83Var, null, null, null, k93Var, j39.f15649n | (i2 & 458752), ((i2 >> 6) & 57344) | 6, 469980);
                        k93Var2 = k93Var;
                        k93Var2.m6090p(false);
                    }
                    k93Var2.m6090p(false);
                }
                v78Var2 = v78Var3;
                ir4Var2 = ir4Var4;
            }
            objM6051Q11 = new C0935z6(r49VarM2088y, null, (byte) 13);
            k93Var.m6083l0(objM6051Q11);
            ni0.m7556k((m83) objM6051Q11, k93Var, lValueOf);
            if (((Boolean) ef5Var4.getValue()).booleanValue()) {
                z = false;
                k93Var.m6065c0(1013383751);
            } else {
                z = false;
                k93Var.m6065c0(1013383751);
            }
            k93Var.m6090p(z);
            zM6074h = k93Var.m6074h(ir4Var3) | k93Var.m6070f(ef5Var5) | k93Var.m6070f(r49VarM2088y);
            objM6051Q = k93Var.m6051Q();
            if (zM6074h) {
                ir4 ir4Var6 = ir4Var3;
                objM6051Q = new C0437lr(ir4Var6, ef5Var4, r49VarM2088y, ef5Var5, (byte) 13);
                ir4Var4 = ir4Var6;
                r49Var = r49VarM2088y;
                ef5Var = ef5Var5;
                k93Var.m6083l0(objM6051Q);
            } else {
                ir4 ir4Var7 = ir4Var3;
                objM6051Q = new C0437lr(ir4Var7, ef5Var4, r49VarM2088y, ef5Var5, (byte) 13);
                ir4Var4 = ir4Var7;
                r49Var = r49VarM2088y;
                ef5Var = ef5Var5;
                k93Var.m6083l0(objM6051Q);
            }
            fy5.m3817f(ir4Var4, null, (y73) objM6051Q, k93Var, 8);
            fr4 fr4Var2 = (fr4) ef5VarM3832u.getValue();
            zM6074h2 = k93Var.m6074h(ir4Var4);
            objM6051Q2 = k93Var.m6051Q();
            if (zM6074h2) {
                objM6051Q2 = new vi3(0, ir4Var4, ir4.class, "refresh", "refresh()V", 0, (byte) 11);
                k93Var.m6083l0(objM6051Q2);
            } else {
                objM6051Q2 = new vi3(0, ir4Var4, ir4.class, "refresh", "refresh()V", 0, (byte) 11);
                k93Var.m6083l0(objM6051Q2);
            }
            w73 w73Var5 = (w73) ((x83) objM6051Q2);
            zM6074h3 = k93Var.m6074h(ir4Var4);
            objM6051Q3 = k93Var.m6051Q();
            if (zM6074h3) {
                objM6051Q3 = new vi3(0, ir4Var4, ir4.class, "loadMore", "loadMore()V", 0, (byte) 12);
                k93Var.m6083l0(objM6051Q3);
            } else {
                objM6051Q3 = new vi3(0, ir4Var4, ir4.class, "loadMore", "loadMore()V", 0, (byte) 12);
                k93Var.m6083l0(objM6051Q3);
            }
            w73 w73Var6 = (w73) ((x83) objM6051Q3);
            zM6074h4 = k93Var.m6074h(ir4Var4);
            objM6051Q4 = k93Var.m6051Q();
            if (zM6074h4) {
                objM6051Q4 = new vi3(0, ir4Var4, ir4.class, "retry", "retry()V", 0, (byte) 13);
                k93Var.m6083l0(objM6051Q4);
            } else {
                objM6051Q4 = new vi3(0, ir4Var4, ir4.class, "retry", "retry()V", 0, (byte) 13);
                k93Var.m6083l0(objM6051Q4);
            }
            w73 w73Var7 = (w73) ((x83) objM6051Q4);
            boolean zM6074h8 = k93Var.m6074h(ir4Var4) | k93Var.m6070f(ef5VarM3832u);
            if ((i2 & 112) == 32) {
                z2 = true;
            } else {
                z2 = false;
            }
            z3 = zM6074h8 | z2;
            objM6051Q5 = k93Var.m6051Q();
            if (z3) {
                ef5Var2 = ef5Var;
                C0437lr c0437lr2 = new C0437lr(ir4Var4, ef5Var4, ef5VarM3832u, m83Var, (byte) 14);
                k93Var.m6083l0(c0437lr2);
                objM6051Q5 = c0437lr2;
            } else {
                ef5Var2 = ef5Var;
                C0437lr c0437lr3 = new C0437lr(ir4Var4, ef5Var4, ef5VarM3832u, m83Var, (byte) 14);
                k93Var.m6083l0(c0437lr3);
                objM6051Q5 = c0437lr3;
            }
            y73 y73Var4 = (y73) objM6051Q5;
            zM6074h5 = k93Var.m6074h(ir4Var4) | k93Var.m6070f(ef5VarM3832u) | k93Var.m6070f(ef5Var2);
            objM6051Q6 = k93Var.m6051Q();
            if (zM6074h5) {
                ef5 ef5Var7 = ef5Var2;
                objM6051Q6 = new C0437lr(ir4Var4, ef5Var4, ef5VarM3832u, ef5Var7, (byte) 15);
                ef5Var3 = ef5Var7;
                k93Var.m6083l0(objM6051Q6);
            } else {
                ef5 ef5Var8 = ef5Var2;
                objM6051Q6 = new C0437lr(ir4Var4, ef5Var4, ef5VarM3832u, ef5Var8, (byte) 15);
                ef5Var3 = ef5Var8;
                k93Var.m6083l0(objM6051Q6);
            }
            x83 x83Var2 = null;
            C0769up c0769up4 = c0769up;
            ar4.m556g(fr4Var2, w73Var, w73Var5, w73Var6, w73Var7, y73Var4, (y73) objM6051Q6, f, null, 0L, null, null, k93Var, ((i2 << 3) & 112) | ((i2 << 15) & 29360128));
            k93Var2 = k93Var;
            if (((Boolean) ef5Var4.getValue()).booleanValue()) {
                k93Var2.m6065c0(1014957063);
                k93Var2.m6090p(false);
            } else {
                k93Var2.m6065c0(1014957063);
                k93Var2.m6090p(false);
            }
            v78Var2 = v78Var3;
            ir4Var2 = ir4Var4;
        } else {
            k93Var2 = k93Var;
            k93Var2.m6056W();
            ir4Var2 = ir4Var;
            v78Var2 = v78Var;
        }
        hj7 hj7VarM6095u = k93Var2.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new pq4(w73Var, m83Var, f, ir4Var2, v78Var2, m83Var2, y73Var, y73Var2, i);
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m9384b(String str, boolean z, String str2, w73 w73Var, w73 w73Var2, ob5 ob5Var, k93 k93Var, int i) {
        int i2;
        ob5 ob5Var2;
        str.getClass();
        w73Var2.getClass();
        k93Var.m6067d0(-445724135);
        if ((i & 6) == 0) {
            i2 = (k93Var.m6070f(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= k93Var.m6072g(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= k93Var.m6070f(str2) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= k93Var.m6074h(w73Var) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= k93Var.m6074h(w73Var2) ? 16384 : 8192;
        }
        int i3 = i2 | 196608;
        if (k93Var.m6053T(i3 & 1, (74899 & i3) != 74898)) {
            Object objM6051Q = k93Var.m6051Q();
            C0769up c0769up = ti1.f33974a;
            if (objM6051Q == c0769up) {
                objM6051Q = new hy5(5);
                k93Var.m6083l0(objM6051Q);
            }
            hy5 hy5Var = (hy5) objM6051Q;
            Object objM6051Q2 = k93Var.m6051Q();
            if (objM6051Q2 == c0769up) {
                objM6051Q2 = new rz4(hy5Var, (nn1) null, (byte) 1);
                k93Var.m6083l0(objM6051Q2);
            }
            ni0.m7556k((m83) objM6051Q2, k93Var, dc9.f5870a);
            boolean z2 = hy5Var.m4727h() == 0 && !z;
            boolean z3 = ((i3 & 112) == 32) | ((57344 & i3) == 16384);
            Object objM6051Q3 = k93Var.m6051Q();
            if (z3 || objM6051Q3 == c0769up) {
                objM6051Q3 = new ln1((byte) 1, w73Var2, z);
                k93Var.m6083l0(objM6051Q3);
            }
            w73 w73Var3 = (w73) objM6051Q3;
            boolean z4 = !z;
            o82 o82Var = new o82(4, z4, z4);
            mt7 mt7VarM8136b = ot7.m8136b(28.0f);
            long jM5801h = jo7.m5801h(4279703319L);
            lb5 lb5Var = lb5.f19503i;
            ld0.m6748a(w73Var3, e72.m2831y(540993745, new gm0(z2, w73Var, z, hy5Var), k93Var), lb5Var, e72.m2831y(1049772559, new ap0(z, w73Var3), k93Var), iz1.f15391d, e72.m2831y(1812940780, new wn5(str, str2), k93Var), mt7VarM8136b, jM5801h, 0L, 0L, 0L, o82Var, k93Var, ((i3 >> 9) & 896) | 102435888, 384, 3600);
            ob5Var2 = lb5Var;
        } else {
            k93Var.m6056W();
            ob5Var2 = ob5Var;
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new qw0(str, z, str2, w73Var, w73Var2, ob5Var2, i, (byte) 6);
        }
    }

    /* JADX INFO: renamed from: c */
    public static final void m9385c(jk4 jk4Var, List list, y73 y73Var, w73 w73Var, zm7 zm7Var, l86 l86Var, k93 k93Var, int i) {
        zm7 zm7Var2;
        l86 l86Var2;
        int i2;
        l86 l86Var3;
        zm7 zm7Var3;
        int i3;
        zm7 zm7Var4;
        nn1 nn1Var;
        Object yp6Var;
        ef5 ef5Var;
        zm7 zm7Var5;
        jk4Var.getClass();
        list.getClass();
        y73Var.getClass();
        w73Var.getClass();
        k93Var.m6067d0(1412719591);
        int i4 = i | ((i & 8) == 0 ? k93Var.m6070f(jk4Var) : k93Var.m6074h(jk4Var) ? 4 : 2) | (k93Var.m6070f(list) ? 32 : 16) | (k93Var.m6074h(y73Var) ? 256 : 128) | (k93Var.m6074h(w73Var) ? 2048 : 1024) | 73728;
        if (k93Var.m6053T(i4 & 1, (74899 & i4) != 74898)) {
            k93Var.m6058Y();
            int i5 = i & 1;
            C0769up c0769up = ti1.f33974a;
            if (i5 == 0 || k93Var.m6036B()) {
                pk9 pk9VarM13103a = zs4.m13103a(k93Var);
                if (pk9VarM13103a == null) {
                    fr2.m3619r("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                    return;
                }
                zm7 zm7Var6 = (zm7) x11.m11772I(fk7.m3566a(zm7.class), pk9VarM13103a.mo1183e(), null, kf2.m6234n(pk9VarM13103a), c84.m1626a(k93Var), null);
                qx7 qx7VarM1626a = c84.m1626a(k93Var);
                boolean zM6070f = k93Var.m6070f(null) | k93Var.m6070f(qx7VarM1626a);
                Object objM6051Q = k93Var.m6051Q();
                if (zM6070f || objM6051Q == c0769up) {
                    objM6051Q = ov6.m8183k(l86.class, qx7VarM1626a, null, null, k93Var);
                }
                i2 = i4 & (-516097);
                l86Var3 = (l86) objM6051Q;
                zm7Var3 = zm7Var6;
            } else {
                k93Var.m6056W();
                i2 = i4 & (-516097);
                zm7Var3 = zm7Var;
                l86Var3 = l86Var;
            }
            k93Var.m6091q();
            ef5 ef5VarM3832u = fy5.m3832u(zm7Var3.f43601e, k93Var, 0);
            ef5 ef5VarM12515L = y95.m12515L(l86Var3, k93Var, 8);
            String str = jk4Var.f16351a;
            boolean zM6074h = k93Var.m6074h(zm7Var3) | ((i2 & 14) == 4 || ((i2 & 8) != 0 && k93Var.m6074h(jk4Var))) | ((i2 & 112) == 32);
            Object objM6051Q2 = k93Var.m6051Q();
            if (zM6074h || objM6051Q2 == c0769up) {
                i3 = i2;
                zm7Var4 = zm7Var3;
                Object yp6Var2 = new yp6(zm7Var4, jk4Var, list, null, (byte) 5);
                nn1Var = null;
                k93Var.m6083l0(yp6Var2);
                objM6051Q2 = yp6Var2;
            } else {
                i3 = i2;
                zm7Var4 = zm7Var3;
                nn1Var = null;
            }
            ni0.m7558l(zm7Var4, str, (m83) objM6051Q2, k93Var);
            ul6 ul6Var = ((xm7) ef5VarM3832u.getValue()).f40622m;
            Boolean boolValueOf = Boolean.valueOf(((xm7) ef5VarM3832u.getValue()).f40617h);
            boolean zM6070f2 = k93Var.m6070f(ef5VarM3832u) | k93Var.m6074h(zm7Var4) | ((i3 & 7168) == 2048);
            Object objM6051Q3 = k93Var.m6051Q();
            if (zM6070f2 || objM6051Q3 == c0769up) {
                ef5Var = ef5VarM3832u;
                zm7Var5 = zm7Var4;
                yp6Var = new yp6(zm7Var5, w73Var, ef5Var, nn1Var, (byte) 6);
                k93Var.m6083l0(yp6Var);
            } else {
                yp6Var = objM6051Q3;
                ef5Var = ef5VarM3832u;
                zm7Var5 = zm7Var4;
            }
            tl6 tl6Var = ul6.Companion;
            ni0.m7558l(ul6Var, boolValueOf, (m83) yp6Var, k93Var);
            boolean zM6074h2 = k93Var.m6074h(zm7Var5) | ((i3 & 896) == 256);
            Object objM6051Q4 = k93Var.m6051Q();
            if (zM6074h2 || objM6051Q4 == c0769up) {
                objM6051Q4 = new my6(zm7Var5, y73Var, (byte) 11);
                k93Var.m6083l0(objM6051Q4);
            }
            w73 w73Var2 = (w73) objM6051Q4;
            b04.m765c(w73Var2, new o82(!((xm7) ef5Var.getValue()).f40617h, false, false, false, 228), e72.m2831y(-812876738, new f47(zm7Var5, w73Var2, ef5Var, ef5VarM12515L), k93Var), k93Var, 384);
            l86Var2 = l86Var3;
            zm7Var2 = zm7Var5;
        } else {
            k93Var.m6056W();
            zm7Var2 = zm7Var;
            l86Var2 = l86Var;
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new zl0(jk4Var, list, y73Var, w73Var, zm7Var2, l86Var2, i);
        }
    }

    /* JADX WARN: Code duplicated, block: B:40:0x0070  */
    /* JADX WARN: Code duplicated, block: B:41:0x0072  */
    /* JADX WARN: Code duplicated, block: B:44:0x007a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:45:0x007c  */
    /* JADX WARN: Code duplicated, block: B:48:0x0086  */
    /* JADX WARN: Code duplicated, block: B:49:0x0088  */
    /* JADX WARN: Code duplicated, block: B:52:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:55:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:57:0x0108  */
    /* JADX WARN: Code duplicated, block: B:60:0x0113  */
    /* JADX WARN: Code duplicated, block: B:62:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: d */
    public static final void m9386d(final String str, final ob5 ob5Var, long j, boolean z, k93 k93Var, final int i, final int i2) {
        int i3;
        long jM8959o;
        boolean z2;
        boolean z3;
        final long j2;
        final boolean z4;
        hj7 hj7VarM6095u;
        boolean z5;
        Object objM6051Q;
        C0769up c0769up;
        ef5 ef5Var;
        Object objM6051Q2;
        str.getClass();
        k93Var.m6067d0(1485152384);
        if ((i & 6) == 0) {
            i3 = (k93Var.m6070f(str) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= k93Var.m6070f(ob5Var) ? 32 : 16;
        }
        int i4 = i2 & 4;
        if (i4 != 0) {
            i3 |= 384;
            jM8959o = j;
        } else {
            jM8959o = j;
            if ((i & 384) == 0) {
                i3 |= k93Var.m6068e(jM8959o) ? 256 : 128;
            }
        }
        int i5 = i2 & 8;
        if (i5 == 0) {
            if ((i & 3072) == 0) {
                z2 = z;
                i3 |= k93Var.m6072g(z2) ? 2048 : 1024;
            }
            if ((i3 & 1171) != 1170) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (k93Var.m6053T(i3 & 1, z3)) {
                if (i4 != 0) {
                    jM8959o = qu4.m8959o(18);
                }
                long j3 = jM8959o;
                if (i5 != 0) {
                    z5 = true;
                } else {
                    z5 = z2;
                }
                lx8 lx8Var = new lx8(bc1.f2451e, j3, null, null, cp4.m1996C(k93Var), 0L, null, null, 0, 0, 0L, null, 16777180);
                zw8 zw8VarM4226E = gp4.m4226E(2, 6, 0, k93Var);
                objM6051Q = k93Var.m6051Q();
                c0769up = ti1.f33974a;
                if (objM6051Q == c0769up) {
                    objM6051Q = i15.m4847q(Boolean.TRUE);
                    k93Var.m6083l0(objM6051Q);
                }
                ef5Var = (ef5) objM6051Q;
                objM6051Q2 = k93Var.m6051Q();
                if (objM6051Q2 == c0769up) {
                    objM6051Q2 = new cm7(ef5Var, null, (byte) 1);
                    k93Var.m6083l0(objM6051Q2);
                }
                ni0.m7556k((m83) objM6051Q2, k93Var, dc9.f5870a);
                C0863x8.m11953b(e72.m2815i(ob8.m7962f(ob5Var, 1.0f)), null, e72.m2831y(591016662, new ny6(zw8VarM4226E, str, lx8Var, z5, ((jj4) ((dm9) k93Var.m6078j(oj1.f25538u))).m5719b(), ef5Var), k93Var), k93Var, 3072, 6);
                z4 = z5;
                j2 = j3;
            } else {
                k93Var.m6056W();
                j2 = jM8959o;
                z4 = z2;
            }
            hj7VarM6095u = k93Var.m6095u();
            if (hj7VarM6095u != null) {
                hj7VarM6095u.f12920d = new m83() { // from class: p49
                    @Override // p000.m83
                    /* JADX INFO: renamed from: o */
                    public final Object mo5o(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        rq4.m9386d(str, ob5Var, j2, z4, (k93) obj, i15.m4828F(i | 1), i2);
                        return dc9.f5870a;
                    }
                };
            }
        }
        i3 |= 3072;
        z2 = z;
        if ((i3 & 1171) != 1170) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (k93Var.m6053T(i3 & 1, z3)) {
            if (i4 != 0) {
                jM8959o = qu4.m8959o(18);
            }
            long j4 = jM8959o;
            if (i5 != 0) {
                z5 = true;
            } else {
                z5 = z2;
            }
            lx8 lx8Var2 = new lx8(bc1.f2451e, j4, null, null, cp4.m1996C(k93Var), 0L, null, null, 0, 0, 0L, null, 16777180);
            zw8 zw8VarM4226E2 = gp4.m4226E(2, 6, 0, k93Var);
            objM6051Q = k93Var.m6051Q();
            c0769up = ti1.f33974a;
            if (objM6051Q == c0769up) {
                objM6051Q = i15.m4847q(Boolean.TRUE);
                k93Var.m6083l0(objM6051Q);
            }
            ef5Var = (ef5) objM6051Q;
            objM6051Q2 = k93Var.m6051Q();
            if (objM6051Q2 == c0769up) {
                objM6051Q2 = new cm7(ef5Var, null, (byte) 1);
                k93Var.m6083l0(objM6051Q2);
            }
            ni0.m7556k((m83) objM6051Q2, k93Var, dc9.f5870a);
            C0863x8.m11953b(e72.m2815i(ob8.m7962f(ob5Var, 1.0f)), null, e72.m2831y(591016662, new ny6(zw8VarM4226E2, str, lx8Var2, z5, ((jj4) ((dm9) k93Var.m6078j(oj1.f25538u))).m5719b(), ef5Var), k93Var), k93Var, 3072, 6);
            z4 = z5;
            j2 = j4;
        } else {
            k93Var.m6056W();
            j2 = jM8959o;
            z4 = z2;
        }
        hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new m83() { // from class: p49
                @Override // p000.m83
                /* JADX INFO: renamed from: o */
                public final Object mo5o(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    rq4.m9386d(str, ob5Var, j2, z4, (k93) obj, i15.m4828F(i | 1), i2);
                    return dc9.f5870a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: e */
    public static final void m9387e(be5 be5Var, int i) {
        if (be5Var.f2555b == 0 || !(be5Var.m1124c(0) == i || be5Var.m1124c(be5Var.f2555b - 1) == i)) {
            int i2 = be5Var.f2555b;
            be5Var.m1122a(i);
            while (i2 > 0) {
                int i3 = ((i2 + 1) >>> 1) - 1;
                int iM1124c = be5Var.m1124c(i3);
                if (i <= iM1124c) {
                    break;
                }
                be5Var.m1127f(i2, iM1124c);
                i2 = i3;
            }
            be5Var.m1127f(i2, i);
        }
    }

    /* JADX INFO: renamed from: f */
    public static final void m9388f(e44 e44Var, a74 a74Var, a74 a74Var2, String str) {
        g48 g48VarMo24e = a74Var2.mo24e();
        g48VarMo24e.getClass();
        e44Var.getClass();
        ld0.m6739G(e44Var, g48VarMo24e);
        if (iz1.m5365l(g48VarMo24e).contains(str)) {
            String strMo3220a = a74Var.mo24e().mo3220a();
            String strMo3220a2 = a74Var2.mo24e().mo3220a();
            throw new i54(ov6.m8187o(ml1.m7228p("Class '", strMo3220a2, "' cannot be serialized ", (e44Var.f7101a.f20841j == o91.f25015j && z14.m12812k(strMo3220a, strMo3220a2)) ? "in ALL_JSON_OBJECTS class discriminator mode" : tc5.m10166i('\'', "as base class '", strMo3220a), " because it has property name that conflicts with JSON class discriminator '"), str, "'."), "You can either change class discriminator in JsonConfiguration, or rename property with @SerialName annotation.");
        }
    }

    /* JADX INFO: renamed from: g */
    public static final void m9389g(yy4 yy4Var) {
        yy4Var.getClass();
        if (yy4Var instanceof k48) {
            fr2.m3619r("Enums cannot be serialized polymorphically with 'type' parameter. You can use 'JsonBuilder.useArrayPolymorphism' instead");
        } else if (yy4Var instanceof p37) {
            fr2.m3619r("Primitives cannot be serialized polymorphically with 'type' parameter. You can use 'JsonBuilder.useArrayPolymorphism' instead");
        } else if (yy4Var instanceof xt6) {
            fr2.m3619r("Actual serializer for polymorphic cannot be polymorphic itself");
        }
    }

    /* JADX INFO: renamed from: h */
    public static final String m9390h(e44 e44Var, g48 g48Var) {
        g48Var.getClass();
        e44Var.getClass();
        for (Annotation annotation : g48Var.getAnnotations()) {
            if (annotation instanceof l44) {
                return ((l44) annotation).discriminator();
            }
        }
        return e44Var.f7101a.f20838g;
    }

    /* JADX INFO: renamed from: i */
    public static long m9391i(long j, hf4 hf4Var) {
        int iM7604i;
        int iM7602g;
        int iM7605j;
        int iM7603h;
        if (hf4Var == hf4.f12702i) {
            iM7604i = nl1.m7605j(j);
            iM7602g = nl1.m7603h(j);
            iM7605j = nl1.m7604i(j);
            iM7603h = nl1.m7602g(j);
        } else {
            iM7604i = nl1.m7604i(j);
            iM7602g = nl1.m7602g(j);
            iM7605j = nl1.m7605j(j);
            iM7603h = nl1.m7603h(j);
        }
        return ol1.m8071a(iM7604i, iM7602g, iM7605j, iM7603h);
    }

    /* JADX INFO: renamed from: j */
    public static long m9392j(int i, long j) {
        return ol1.m8071a(0, nl1.m7603h(j), (i & 4) != 0 ? nl1.m7604i(j) : 0, nl1.m7602g(j));
    }

    /* JADX INFO: renamed from: k */
    public static final int m9393k(uk5 uk5Var) {
        uk5Var.getClass();
        if (uk5Var.equals(qk5.f28926i)) {
            return 23;
        }
        if (uk5Var.equals(sk5.f32500i)) {
            return 8;
        }
        if (uk5Var instanceof pk5) {
            return 6;
        }
        if (uk5Var instanceof rk5) {
            return 20;
        }
        if (uk5Var instanceof tk5) {
            return 13;
        }
        fr2.m3615n();
        return 0;
    }

    /* JADX INFO: renamed from: l */
    public static void m9394l(md2 md2Var, sw8 sw8Var, long j, long j2, float f, int i) {
        long j3 = (i & 2) != 0 ? bc1.f2455i : j;
        long j4 = (i & 4) != 0 ? 0L : j2;
        float fMo2153a = (i & 8) != 0 ? Float.NaN : f;
        ff8 ff8Var = sw8Var.f32982a.f31252b.f20533a;
        g78 g78Var = ff8Var.f9329n;
        ms8 ms8Var = ff8Var.f9328m;
        nd2 nd2Var = ff8Var.f9331p;
        oa1 oa1VarMo194y0 = md2Var.mo194y0();
        long jM7889E = oa1VarMo194y0.m7889E();
        oa1VarMo194y0.m7923v().mo9341i();
        try {
            ct7 ct7Var = (ct7) oa1VarMo194y0.f25076j;
            ct7Var.m2131x(Float.intBitsToFloat((int) (j4 >> 32)), Float.intBitsToFloat((int) (j4 & 4294967295L)));
            boolean zM9952e = sw8Var.m9952e();
            fd5 fd5Var = sw8Var.f32983b;
            rw8 rw8Var = sw8Var.f32982a;
            if (zM9952e && rw8Var.f31256f != 3) {
                long j5 = sw8Var.f32984c;
                ct7.m2109k(ct7Var, (int) (j5 >> 32), (int) (j5 & 4294967295L), 16);
            }
            lx8 lx8Var = rw8Var.f31252b;
            o01 o01VarM7013b = lx8Var.m7013b();
            if (o01VarM7013b == null || j3 != 16) {
                fd5Var.m3461i(md2Var.mo194y0().m7923v(), fy4.m3770p0(fMo2153a, j3 != 16 ? j3 : lx8Var.m7014c()), g78Var, ms8Var, nd2Var);
            } else {
                x61 x61VarM7923v = md2Var.mo194y0().m7923v();
                if (Float.isNaN(fMo2153a)) {
                    fMo2153a = lx8Var.f20533a.f9316a.mo2153a();
                }
                e65.m2798w(fd5Var, x61VarM7923v, o01VarM7013b, fMo2153a, g78Var, ms8Var, nd2Var);
            }
        } finally {
            ov6.m8194v(oa1VarMo194y0, jM7889E);
        }
    }

    /* JADX INFO: renamed from: m */
    public static final String m9395m(String str) {
        if (str != null && !nl8.m7654p0(str) && str.length() <= 256 && str.equals(nl8.m7639L0(str).toString())) {
            for (int i = 0; i < str.length(); i++) {
                char cCharAt = str.charAt(i);
                if (cCharAt >= ' ' && cCharAt != 127) {
                }
            }
            return str;
        }
        return null;
    }

    /* JADX INFO: renamed from: n */
    public static final C0733tq m9396n(qo1 qo1Var) {
        C0733tq c0733tq = (C0733tq) qo1Var.mo89O(hf3.f12670A);
        if (c0733tq != null) {
            return c0733tq;
        }
        fr2.m3619r("A MonotonicFrameClock is not available in this CoroutineContext. Callers should supply an appropriate MonotonicFrameClock using withContext.");
        return null;
    }

    /* JADX INFO: renamed from: o */
    public static Intent m9397o(Context context, ComponentName componentName) {
        String strM9398p = m9398p(context, componentName);
        if (strM9398p == null) {
            return null;
        }
        ComponentName componentName2 = new ComponentName(componentName.getPackageName(), strM9398p);
        return m9398p(context, componentName2) == null ? Intent.makeMainActivity(componentName2) : new Intent().setComponent(componentName2);
    }

    /* JADX INFO: renamed from: p */
    public static String m9398p(Context context, ComponentName componentName) throws PackageManager.NameNotFoundException {
        String string;
        ActivityInfo activityInfo = context.getPackageManager().getActivityInfo(componentName, Build.VERSION.SDK_INT >= 29 ? 269222528 : 787072);
        String str = activityInfo.parentActivityName;
        if (str != null) {
            return str;
        }
        Bundle bundle = activityInfo.metaData;
        if (bundle == null || (string = bundle.getString("android.support.PARENT_ACTIVITY")) == null) {
            return null;
        }
        if (string.charAt(0) != '.') {
            return string;
        }
        return context.getPackageName() + string;
    }

    /* JADX INFO: renamed from: q */
    public static final pr3 m9399q() {
        pr3 pr3Var = f31005a;
        if (pr3Var != null) {
            return pr3Var;
        }
        or3 or3Var = new or3("Filled.Shuffle", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = hi9.f12865a;
        te8 te8Var = new te8(bc1.f2448b);
        vk1 vk1Var = new vk1((byte) 14);
        vk1Var.m11052F(10.59f, 9.17f);
        vk1Var.m11049C(5.41f, 4.0f);
        vk1Var.m11049C(4.0f, 5.41f);
        vk1Var.m11050D(5.17f, 5.17f);
        vk1Var.m11050D(1.42f, -1.41f);
        vk1Var.m11064w();
        vk1Var.m11052F(14.5f, 4.0f);
        vk1Var.m11050D(2.04f, 2.04f);
        vk1Var.m11049C(4.0f, 18.59f);
        vk1Var.m11049C(5.41f, 20.0f);
        vk1Var.m11049C(17.96f, 7.46f);
        vk1Var.m11049C(20.0f, 9.5f);
        vk1Var.m11049C(20.0f, 4.0f);
        vk1Var.m11048B(-5.5f);
        vk1Var.m11064w();
        vk1Var.m11052F(14.83f, 13.41f);
        vk1Var.m11050D(-1.41f, 1.41f);
        vk1Var.m11050D(3.13f, 3.13f);
        vk1Var.m11049C(14.5f, 20.0f);
        vk1Var.m11049C(20.0f, 20.0f);
        vk1Var.m11061O(-5.5f);
        vk1Var.m11050D(-2.04f, 2.04f);
        vk1Var.m11050D(-3.13f, -3.13f);
        vk1Var.m11064w();
        or3.m8122d(or3Var, (ArrayList) vk1Var.f37208i, te8Var);
        pr3 pr3VarM8125e = or3Var.m8125e();
        f31005a = pr3VarM8125e;
        return pr3VarM8125e;
    }

    /* JADX INFO: renamed from: r */
    public static final co7 m9400r(sw8 sw8Var, int i) {
        rw8 rw8Var = sw8Var.f32982a;
        fd5 fd5Var = sw8Var.f32983b;
        if (rw8Var.f31251a.f32825j.length() != 0) {
            int iM3456d = fd5Var.m3456d(i);
            if ((i != 0 && iM3456d == fd5Var.m3456d(i - 1)) || (i != rw8Var.f31251a.f32825j.length() && iM3456d == fd5Var.m3456d(i + 1))) {
                return sw8Var.m9948a(i);
            }
        }
        return sw8Var.m9957j(i);
    }

    /* JADX INFO: renamed from: s */
    public static final oc7 m9401s(Map map) {
        String strM9395m;
        String strM9395m2;
        String strM9395m3;
        String str;
        Long lM10763a0;
        map.getClass();
        if (z14.m12812k(map.get("pushSchemaVersion"), "2") && (strM9395m = m9395m((String) map.get("notificationId"))) != null && (strM9395m2 = m9395m((String) map.get("recipientLaneId"))) != null && (strM9395m3 = m9395m((String) map.get("eventType"))) != null && (str = (String) map.get("sentAt")) != null) {
            if (str.length() <= 0 || str.length() > 19) {
                str = null;
                break;
            }
            for (int i = 0; i < str.length(); i++) {
                char cCharAt = str.charAt(i);
                if ('0' > cCharAt || cCharAt >= ':') {
                    str = null;
                    break;
                }
            }
            if (str != null && (lM10763a0 = ul8.m10763a0(10, str)) != null) {
                if (lM10763a0.longValue() <= 0) {
                    lM10763a0 = null;
                }
                if (lM10763a0 != null) {
                    return new oc7(lM10763a0.longValue(), strM9395m, strM9395m2, strM9395m3);
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: t */
    public static cq8 m9402t(ku7 ku7Var, String str) {
        long j;
        Map mapM3887c;
        e68 e68Var;
        ku7Var.getClass();
        qu7 qu7VarMo2194W = ku7Var.mo2194W("PRAGMA table_info(`" + str + "`)");
        try {
            long j2 = 0;
            if (qu7VarMo2194W.mo2568U()) {
                int iM6948g = lq4.m6948g(qu7VarMo2194W, "name");
                int iM6948g2 = lq4.m6948g(qu7VarMo2194W, "type");
                int iM6948g3 = lq4.m6948g(qu7VarMo2194W, "notnull");
                int iM6948g4 = lq4.m6948g(qu7VarMo2194W, "pk");
                int iM6948g5 = lq4.m6948g(qu7VarMo2194W, "dflt_value");
                g05 g05Var = new g05();
                while (true) {
                    String strMo2567G = qu7VarMo2194W.mo2567G(iM6948g);
                    j = j2;
                    g05Var.put(strMo2567G, new zp8((int) qu7VarMo2194W.getLong(iM6948g4), 2, strMo2567G, qu7VarMo2194W.mo2567G(iM6948g2), qu7VarMo2194W.isNull(iM6948g5) ? null : qu7VarMo2194W.mo2567G(iM6948g5), qu7VarMo2194W.getLong(iM6948g3) != j2));
                    if (!qu7VarMo2194W.mo2568U()) {
                        break;
                    }
                    j2 = j;
                }
                mapM3887c = g05Var.m3887c();
                kf2.m6232l(qu7VarMo2194W, null);
            } else {
                mapM3887c = xn2.f40641i;
                kf2.m6232l(qu7VarMo2194W, null);
                j = 0;
            }
            qu7 qu7VarMo2194W2 = ku7Var.mo2194W("PRAGMA foreign_key_list(`" + str + "`)");
            try {
                int iM6948g6 = lq4.m6948g(qu7VarMo2194W2, "id");
                int iM6948g7 = lq4.m6948g(qu7VarMo2194W2, "seq");
                int iM6948g8 = lq4.m6948g(qu7VarMo2194W2, "table");
                int iM6948g9 = lq4.m6948g(qu7VarMo2194W2, "on_delete");
                int iM6948g10 = lq4.m6948g(qu7VarMo2194W2, "on_update");
                List listM9488C = s05.m9488C(qu7VarMo2194W2);
                qu7VarMo2194W2.reset();
                e68 e68Var2 = new e68();
                while (qu7VarMo2194W2.mo2568U()) {
                    if (qu7VarMo2194W2.getLong(iM6948g7) == j) {
                        int i = (int) qu7VarMo2194W2.getLong(iM6948g6);
                        ArrayList arrayList = new ArrayList();
                        ArrayList arrayList2 = new ArrayList();
                        int i2 = iM6948g6;
                        ArrayList arrayList3 = new ArrayList();
                        for (Object obj : listM9488C) {
                            int i3 = iM6948g7;
                            List list = listM9488C;
                            if (((t13) obj).f33222i == i) {
                                arrayList3.add(obj);
                            }
                            iM6948g7 = i3;
                            listM9488C = list;
                        }
                        int i4 = iM6948g7;
                        List list2 = listM9488C;
                        int size = arrayList3.size();
                        int i5 = 0;
                        while (i5 < size) {
                            Object obj2 = arrayList3.get(i5);
                            i5++;
                            t13 t13Var = (t13) obj2;
                            arrayList.add(t13Var.f33224k);
                            arrayList2.add(t13Var.f33225l);
                            arrayList3 = arrayList3;
                        }
                        e68Var2.add(new aq8(qu7VarMo2194W2.mo2567G(iM6948g8), qu7VarMo2194W2.mo2567G(iM6948g9), qu7VarMo2194W2.mo2567G(iM6948g10), arrayList, arrayList2));
                        iM6948g6 = i2;
                        iM6948g7 = i4;
                        listM9488C = list2;
                    }
                }
                e68 e68VarM4836f = i15.m4836f(e68Var2);
                kf2.m6232l(qu7VarMo2194W2, null);
                qu7 qu7VarMo2194W3 = ku7Var.mo2194W("PRAGMA index_list(`" + str + "`)");
                try {
                    int iM6948g11 = lq4.m6948g(qu7VarMo2194W3, "name");
                    int iM6948g12 = lq4.m6948g(qu7VarMo2194W3, "origin");
                    int iM6948g13 = lq4.m6948g(qu7VarMo2194W3, "unique");
                    if (iM6948g11 == -1 || iM6948g12 == -1 || iM6948g13 == -1) {
                        kf2.m6232l(qu7VarMo2194W3, null);
                        e68Var = null;
                    } else {
                        e68 e68Var3 = new e68();
                        while (qu7VarMo2194W3.mo2568U()) {
                            if ("c".equals(qu7VarMo2194W3.mo2567G(iM6948g12))) {
                                bq8 bq8VarM9489D = s05.m9489D(ku7Var, qu7VarMo2194W3.mo2567G(iM6948g11), qu7VarMo2194W3.getLong(iM6948g13) == 1);
                                if (bq8VarM9489D == null) {
                                    kf2.m6232l(qu7VarMo2194W3, null);
                                    e68Var = null;
                                } else {
                                    e68Var3.add(bq8VarM9489D);
                                }
                            }
                        }
                        e68 e68VarM4836f2 = i15.m4836f(e68Var3);
                        kf2.m6232l(qu7VarMo2194W3, null);
                        e68Var = e68VarM4836f2;
                    }
                    return new cq8(str, mapM3887c, e68VarM4836f, e68Var);
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        kf2.m6232l(qu7VarMo2194W3, th);
                        throw th2;
                    }
                }
            } catch (Throwable th3) {
                try {
                    throw th3;
                } catch (Throwable th4) {
                    kf2.m6232l(qu7VarMo2194W2, th3);
                    throw th4;
                }
            }
        } catch (Throwable th5) {
            try {
                throw th5;
            } catch (Throwable th6) {
                kf2.m6232l(qu7VarMo2194W, th5);
                throw th6;
            }
        }
    }

    /* JADX INFO: renamed from: u */
    public static final void m9403u(c82 c82Var, u62 u62Var, String str, String str2, long j, Long l, int i, int i2, Integer num, String str3, Integer num2) {
        c82Var.getClass();
        str.getClass();
        str2.getClass();
        if (u62Var == null) {
            return;
        }
        c82Var.m1614n(new s62(j, 2, i, i2, str, (str3 == null || !y62.f41411a.m12222d(str3)) ? null : str3, str2, (String) null, (Integer) null, num, num2, (Integer) 245, l != null ? Long.valueOf(nv4.m7754m(j - l.longValue(), 0L, 86400000L)) : null, (Long) null, (Long) null, (Long) null, (Long) null, (Long) null, (Long) null, (b72) null, 2081537), u62Var);
    }

    /* JADX INFO: renamed from: v */
    public static final Object m9404v(rx7 rx7Var, boolean z, Object obj, m83 m83Var) throws Throwable {
        Object of1Var;
        Object objM890e0;
        try {
            if (m83Var == null) {
                of1Var = iz1.m5352V(m83Var, obj, rx7Var);
            } else {
                o99.m7877w(2, m83Var);
                of1Var = m83Var.mo5o(obj, rx7Var);
            }
        } catch (i92 e) {
            Throwable th = e.f14090i;
            rx7Var.m889d0(new of1(th, false));
            throw th;
        } catch (Throwable th2) {
            of1Var = new of1(th2, false);
        }
        ap1 ap1Var = ap1.f1423i;
        if (of1Var == ap1Var || (objM890e0 = rx7Var.m890e0(of1Var)) == AbstractC0021ak.f943u) {
            return ap1Var;
        }
        rx7Var.mo9443t0();
        if (!(objM890e0 instanceof of1)) {
            return AbstractC0021ak.m330H(objM890e0);
        }
        if (!z) {
            Throwable th3 = ((of1) objM890e0).f25289a;
            if ((th3 instanceof nz8) && ((nz8) th3).f24612i == rx7Var) {
                if (of1Var instanceof of1) {
                    throw ((of1) of1Var).f25289a;
                }
                return of1Var;
            }
        }
        throw ((of1) objM890e0).f25289a;
    }

    /* JADX INFO: renamed from: w */
    public static final int m9405w(be5 be5Var) {
        int iM1124c;
        int i = be5Var.f2555b;
        int iM1124c2 = be5Var.m1124c(0);
        while (be5Var.f2555b != 0 && be5Var.m1124c(0) == iM1124c2) {
            be5Var.m1127f(0, be5Var.m1125d());
            be5Var.m1126e(be5Var.f2555b - 1);
            int i2 = be5Var.f2555b;
            int i3 = i2 >>> 1;
            int i4 = 0;
            while (i4 < i3) {
                int iM1124c3 = be5Var.m1124c(i4);
                int i5 = (i4 + 1) << 1;
                int i6 = i5 - 1;
                int iM1124c4 = be5Var.m1124c(i6);
                if (i5 < i2 && (iM1124c = be5Var.m1124c(i5)) > iM1124c4) {
                    if (iM1124c <= iM1124c3) {
                        break;
                    }
                    be5Var.m1127f(i4, iM1124c);
                    be5Var.m1127f(i5, iM1124c3);
                    i4 = i5;
                } else {
                    if (iM1124c4 <= iM1124c3) {
                        break;
                    }
                    be5Var.m1127f(i4, iM1124c4);
                    be5Var.m1127f(i6, iM1124c3);
                    i4 = i6;
                }
            }
        }
        return iM1124c2;
    }

    /* JADX INFO: renamed from: x */
    public static final void m9406x(b54 b54Var, String str) {
        StringBuilder sbM8188p = ov6.m8188p("Class with serial name ", str, " cannot be serialized polymorphically because it is represented as ");
        sbM8188p.append(fk7.m3566a(b54Var.getClass()).m8338d());
        sbM8188p.append('.');
        throw new i54(sbM8188p.toString(), "Make sure that its JsonTransformingSerializer returns JsonObject, so class discriminator can be added to it.");
    }

    /* JADX INFO: renamed from: y */
    public static final void m9407y(int i, String str) {
        throw new SQLException(ov6.m8185m(i, "Error code: ").concat(", message: ".concat(str)));
    }

    /* JADX INFO: renamed from: z */
    public static final long m9408z(long j) {
        return ol1.m8071a(nl1.m7605j(j), nl1.m7603h(j), nl1.m7604i(j), nl1.m7602g(j));
    }
}

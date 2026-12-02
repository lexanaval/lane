package p000;

import android.app.ActivityOptions;
import android.app.PendingIntent;
import android.os.Build;
import android.util.Log;
import android.view.View;
import androidx.compose.p002ui.input.pointer.PointerInputEventHandler;
import com.skiy.lane.R;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class qu4 {

    /* JADX INFO: renamed from: a */
    public static pr3 f29369a;

    /* JADX INFO: renamed from: b */
    public static pr3 f29370b;

    /* JADX INFO: renamed from: c */
    public static pr3 f29371c;

    /* JADX INFO: renamed from: A */
    public static int m8944A(i1a i1aVar) {
        Iterator it = i1aVar.iterator();
        int iHashCode = 0;
        while (it.hasNext()) {
            Object next = it.next();
            iHashCode += next != null ? next.hashCode() : 0;
        }
        return iHashCode;
    }

    /* JADX INFO: renamed from: a */
    public static final void m8945a(String str, w73 w73Var, ob5 ob5Var, k93 k93Var, int i) {
        k93 k93Var2;
        k93Var.m6067d0(-1650496965);
        int i2 = i | (k93Var.m6070f(str) ? 4 : 2) | (k93Var.m6074h(w73Var) ? 32 : 16) | (k93Var.m6070f(ob5Var) ? 256 : 128);
        if (k93Var.m6053T(i2 & 1, (i2 & 147) != 146)) {
            ob5 ob5VarM11969p = C0863x8.m11969p(e72.m2814h(qp4.m8834C(ob8.m7964h(ob5Var, 52.0f), 0.97f, false, null, new tr7(0), w73Var, 6), ot7.m8136b(100.0f)), jo7.m5801h(4280624421L), e65.f7205r);
            s15 s15VarM9036c = qz0.m9036c(fv7.f10109n, false);
            int iHashCode = Long.hashCode(k93Var.f17470T);
            n16 n16VarM6082l = k93Var.m6082l();
            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var, ob5VarM11969p);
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
            pw8.m8565b(str, null, bc1.f2451e, m8959o(14), null, null, cp4.m1997D(k93Var), 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var, (i2 & 14) | 24960, 0, 261994);
            k93Var2 = k93Var;
            k93Var2.m6090p(true);
        } else {
            k93Var2 = k93Var;
            k93Var2.m6056W();
        }
        hj7 hj7VarM6095u = k93Var2.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new C0165ed(str, w73Var, ob5Var, i, (byte) 3);
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m8946b(bl6 bl6Var, c98 c98Var, bz0 bz0Var, w73 w73Var, w73 w73Var2, w73 w73Var3, k93 k93Var, int i) {
        k93Var.m6067d0(-1207634946);
        int i2 = i | (k93Var.m6070f(bl6Var) ? 4 : 2) | (k93Var.m6070f(c98Var) ? 32 : 16) | (k93Var.m6070f(bz0Var) ? 256 : 128) | (k93Var.m6074h(w73Var) ? 2048 : 1024) | (k93Var.m6074h(w73Var2) ? 16384 : 8192) | (k93Var.m6074h(w73Var3) ? 131072 : 65536);
        if (k93Var.m6053T(i2 & 1, (74899 & i2) != 74898)) {
            int i3 = i2 & 896;
            int i4 = 57344 & i2;
            int i5 = 458752 & i2;
            boolean z = (i3 == 256) | (i4 == 16384) | (i5 == 131072);
            Object objM6051Q = k93Var.m6051Q();
            C0769up c0769up = ti1.f33974a;
            if (z || objM6051Q == c0769up) {
                objM6051Q = new C0274hb(bz0Var, w73Var2, w73Var3, (byte) 8);
                k93Var.m6083l0(objM6051Q);
            }
            w73 w73Var4 = (w73) objM6051Q;
            mt7 mt7VarM8137c = ot7.m8137c(32.0f, 32.0f, 12);
            long jM5801h = jo7.m5801h(4279308561L);
            long jM1005c = bc1.m1005c(0.55f, bc1.f2448b);
            boolean z2 = (i5 == 131072) | (i4 == 16384);
            Object objM6051Q2 = k93Var.m6051Q();
            if (z2 || objM6051Q2 == c0769up) {
                objM6051Q2 = new C0311ib(w73Var3, w73Var2, (byte) 7);
                k93Var.m6083l0(objM6051Q2);
            }
            iz1.m5362i((w73) objM6051Q2, c98Var, bz0Var, null, null, 0.0f, false, mt7VarM8137c, jM5801h, 0L, jM1005c, null, new ff6((byte) 5), null, e72.m2831y(-350913430, new C0645rc(bl6Var, w73Var4, w73Var, (byte) 23), k93Var), k93Var, (i2 & 112) | 100663296 | i3, 197040, 18040);
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new C0422lc(bl6Var, c98Var, bz0Var, w73Var, w73Var2, w73Var3, i, (byte) 6);
        }
    }

    /* JADX INFO: renamed from: c */
    public static final void m8947c(String str, w73 w73Var, y73 y73Var, sh6 sh6Var, id0 id0Var, k93 k93Var, int i) {
        sh6 sh6Var2;
        id0 id0Var2;
        sh6 sh6Var3;
        id0 id0Var3;
        int i2;
        sh6 sh6Var4;
        int i3;
        y73 y73Var2;
        ef5 ef5Var;
        bz0 bz0Var;
        ef5 ef5Var2;
        k93 k93Var2 = k93Var;
        w73Var.getClass();
        y73Var.getClass();
        k93Var2.m6067d0(-1782870205);
        int i4 = i | (k93Var2.m6070f(str) ? 4 : 2) | (k93Var2.m6074h(w73Var) ? 32 : 16) | (k93Var2.m6074h(y73Var) ? 256 : 128) | 9216;
        if (k93Var2.m6053T(i4 & 1, (i4 & 9363) != 9362)) {
            k93Var2.m6058Y();
            int i5 = i & 1;
            C0769up c0769up = ti1.f33974a;
            if (i5 == 0 || k93Var2.m6036B()) {
                qx7 qx7VarM1626a = c84.m1626a(k93Var2);
                boolean zM6070f = k93Var2.m6070f(null) | k93Var2.m6070f(qx7VarM1626a);
                Object objM6051Q = k93Var2.m6051Q();
                if (zM6070f || objM6051Q == c0769up) {
                    objM6051Q = ov6.m8183k(sh6.class, qx7VarM1626a, null, null, k93Var2);
                }
                sh6Var3 = (sh6) objM6051Q;
                qx7 qx7VarM1626a2 = c84.m1626a(k93Var2);
                boolean zM6070f2 = k93Var2.m6070f(null) | k93Var2.m6070f(qx7VarM1626a2);
                Object objM6051Q2 = k93Var2.m6051Q();
                if (zM6070f2 || objM6051Q2 == c0769up) {
                    objM6051Q2 = ov6.m8183k(id0.class, qx7VarM1626a2, null, null, k93Var2);
                }
                id0Var3 = (id0) objM6051Q2;
                i2 = i4 & (-64513);
            } else {
                k93Var2.m6056W();
                i2 = i4 & (-64513);
                sh6Var3 = sh6Var;
                id0Var3 = id0Var;
            }
            k93Var2.m6091q();
            Object objM6051Q3 = k93Var2.m6051Q();
            if (objM6051Q3 == c0769up) {
                objM6051Q3 = ni0.m7578z(k93Var2);
                k93Var2.m6083l0(objM6051Q3);
            }
            zo1 zo1Var = (zo1) objM6051Q3;
            int i6 = i2 & 14;
            boolean zM6070f3 = (i6 == 4) | k93Var2.m6070f(sh6Var3) | k93Var2.m6070f(id0Var3);
            Object objM6051Q4 = k93Var2.m6051Q();
            if (zM6070f3 || objM6051Q4 == c0769up) {
                sh6Var4 = sh6Var3;
                i3 = i6;
                objM6051Q4 = new al6(zo1Var, new zh6(2, sh6Var4, sh6.class, "openInviteLink", "openInviteLink(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0, (byte) 5), new g84(id0Var3, (byte) 24), new g84(id0Var3, (byte) 25));
                k93Var2.m6083l0(objM6051Q4);
            } else {
                sh6Var4 = sh6Var3;
                i3 = i6;
            }
            al6 al6Var = (al6) objM6051Q4;
            ef5 ef5VarM3832u = fy5.m3832u(al6Var.f1028f, k93Var2, 0);
            ef5 ef5VarM3832u2 = fy5.m3832u(id0Var3.f14322p, k93Var2, 0);
            ef5 ef5VarM4851u = i15.m4851u(w73Var, k93Var2);
            boolean zM6074h = k93Var2.m6074h(al6Var);
            Object objM6051Q5 = k93Var2.m6051Q();
            if (zM6074h || objM6051Q5 == c0769up) {
                objM6051Q5 = new oy4(al6Var, (byte) 21);
                k93Var2.m6083l0(objM6051Q5);
            }
            ni0.m7542b(al6Var, (y73) objM6051Q5, k93Var2);
            boolean zM6074h2 = k93Var2.m6074h(al6Var) | (i3 == 4);
            Object objM6051Q6 = k93Var2.m6051Q();
            if (zM6074h2 || objM6051Q6 == c0769up) {
                objM6051Q6 = new yk6(al6Var, str, null, (byte) 0);
                k93Var2.m6083l0(objM6051Q6);
            }
            ni0.m7556k((m83) objM6051Q6, k93Var2, al6Var);
            t07 t07Var = (t07) ef5VarM3832u2.getValue();
            boolean zM6074h3 = k93Var2.m6074h(al6Var);
            Object objM6051Q7 = k93Var2.m6051Q();
            if (zM6074h3 || objM6051Q7 == c0769up) {
                y73Var2 = null;
                objM6051Q7 = new C0935z6(al6Var, null, (byte) 19);
                k93Var2.m6083l0(objM6051Q7);
            } else {
                y73Var2 = null;
            }
            ni0.m7558l(al6Var, t07Var, (m83) objM6051Q7, k93Var2);
            k93Var2.m6061a0(353714033, al6Var);
            c98 c98VarM4224C = gp4.m4224C(y73Var2, k93Var2, 6, 2);
            bz0 bz0VarM5341K = iz1.m5341K(c98VarM4224C, k93Var2, 0);
            boolean zM6074h4 = k93Var2.m6074h(al6Var);
            Object objM6051Q8 = k93Var2.m6051Q();
            if (zM6074h4 || objM6051Q8 == c0769up) {
                objM6051Q8 = new zj5(al6Var, (byte) 15);
                k93Var2.m6083l0(objM6051Q8);
            }
            w73 w73Var2 = (w73) objM6051Q8;
            uk5 uk5Var = ((bl6) ef5VarM3832u.getValue()).f2919c;
            boolean zM6070f4 = k93Var2.m6070f(ef5VarM3832u) | k93Var2.m6070f(bz0VarM5341K) | k93Var2.m6070f(ef5VarM4851u) | k93Var2.m6070f(w73Var2);
            Object objM6051Q9 = k93Var2.m6051Q();
            if (zM6070f4 || objM6051Q9 == c0769up) {
                ef5Var = ef5VarM3832u;
                objM6051Q9 = new C0240ge((byte) 6, (nn1) null, ef5Var, bz0VarM5341K, w73Var2, ef5VarM4851u);
                bz0Var = bz0VarM5341K;
                ef5Var2 = ef5VarM4851u;
                k93Var2.m6083l0(objM6051Q9);
            } else {
                bz0Var = bz0VarM5341K;
                ef5Var = ef5VarM3832u;
                ef5Var2 = ef5VarM4851u;
            }
            ni0.m7556k((m83) objM6051Q9, k93Var2, uk5Var);
            nk6 nk6Var = !bz0Var.m1382b() ? ((bl6) ef5Var.getValue()).f2918b : null;
            if (nk6Var != null) {
                k93Var2.m6065c0(-1919331778);
                du4.m2543c(nk6Var, w73Var, y73Var, null, k93Var2, i2 & 1008, 8);
                k93Var2.m6090p(false);
            } else {
                k93Var2.m6065c0(-1919223123);
                bl6 bl6Var = (bl6) ef5Var.getValue();
                boolean zM6074h5 = k93Var2.m6074h(al6Var);
                Object objM6051Q10 = k93Var2.m6051Q();
                if (zM6074h5 || objM6051Q10 == c0769up) {
                    objM6051Q10 = new uh6(0, al6Var, al6.class, "retry", "retry()V", 0, (byte) 4);
                    k93Var2.m6083l0(objM6051Q10);
                }
                w73 w73Var3 = (w73) ((x83) objM6051Q10);
                boolean zM6070f5 = k93Var2.m6070f(ef5Var2);
                Object objM6051Q11 = k93Var2.m6051Q();
                if (zM6070f5 || objM6051Q11 == c0769up) {
                    objM6051Q11 = new lx4(ef5Var2, (byte) 18);
                    k93Var2.m6083l0(objM6051Q11);
                }
                m8946b(bl6Var, c98VarM4224C, bz0Var, w73Var3, (w73) objM6051Q11, w73Var2, k93Var2, 0);
                k93Var2 = k93Var2;
                k93Var2.m6090p(false);
            }
            k93Var2.m6090p(false);
            id0Var2 = id0Var3;
            sh6Var2 = sh6Var4;
        } else {
            k93Var2.m6056W();
            sh6Var2 = sh6Var;
            id0Var2 = id0Var;
        }
        hj7 hj7VarM6095u = k93Var2.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new ek2(str, (Object) w73Var, (i83) y73Var, (Object) sh6Var2, (Object) id0Var2, i, (byte) 9);
        }
    }

    /* JADX INFO: renamed from: d */
    public static final void m8948d(yh8 yh8Var, w73 w73Var, y73 y73Var, float f, ob5 ob5Var, jy7 jy7Var, k93 k93Var, int i) {
        int i2;
        float f2;
        ob5 ob5Var2;
        jy7 jy7Var2;
        jy7 jy7VarM6740H;
        int i3;
        ob5 ob5Var3;
        yh8Var.getClass();
        w73Var.getClass();
        y73Var.getClass();
        k93Var.m6067d0(-335152966);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? k93Var.m6070f(yh8Var) : k93Var.m6074h(yh8Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= k93Var.m6074h(w73Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= k93Var.m6074h(y73Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            f2 = f;
            i2 |= k93Var.m6064c(f2) ? 2048 : 1024;
        } else {
            f2 = f;
        }
        int i4 = i2 | 24576;
        if ((196608 & i) == 0) {
            i4 = 90112 | i2;
        }
        if (k93Var.m6053T(i4 & 1, (74899 & i4) != 74898)) {
            k93Var.m6058Y();
            if ((i & 1) == 0 || k93Var.m6036B()) {
                jy7VarM6740H = ld0.m6740H(k93Var);
                i3 = i4 & (-458753);
                ob5Var3 = lb5.f19503i;
            } else {
                k93Var.m6056W();
                i3 = i4 & (-458753);
                ob5Var3 = ob5Var;
                jy7VarM6740H = jy7Var;
            }
            k93Var.m6091q();
            int i5 = (i3 & 112) | 100859904;
            int i6 = i3 >> 3;
            jy7 jy7Var3 = jy7VarM6740H;
            u68.m10642a(ec4.m2880a((dl8) tk8.f34261U.getValue(), new Object[0], k93Var), w73Var, f2, ob5Var3, jy7Var3, "storage_limit_compact_title", null, null, e72.m2831y(-489225401, new t87(yh8Var, y73Var, (byte) 6), k93Var), k93Var, i5 | (i6 & 896) | (i6 & 7168), 192);
            ob5Var2 = ob5Var3;
            jy7Var2 = jy7Var3;
        } else {
            k93Var.m6056W();
            ob5Var2 = ob5Var;
            jy7Var2 = jy7Var;
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new ma6(yh8Var, w73Var, y73Var, f, ob5Var2, jy7Var2, i);
        }
    }

    /* JADX INFO: renamed from: e */
    public static final void m8949e(t59 t59Var, Serializable serializable, w73 w73Var, ob5 ob5Var, bh1 bh1Var, k93 k93Var, int i) {
        int i2;
        dl8 dl8Var;
        float f;
        serializable.getClass();
        w73Var.getClass();
        k93Var.m6067d0(-660084917);
        if ((i & 6) == 0) {
            i2 = (k93Var.m6066d(t59Var.ordinal()) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= k93Var.m6074h(serializable) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= k93Var.m6074h(w73Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= k93Var.m6070f(ob5Var) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= k93Var.m6074h(bh1Var) ? 16384 : 8192;
        }
        if (k93Var.m6053T(i2 & 1, (i2 & 9363) != 9362)) {
            boolean z = t59Var == t59.f33409i;
            if (z) {
                dl8Var = (dl8) cj8.f4506y.getValue();
                f = 1.0f;
            } else {
                dl8Var = (dl8) ok8.f25791m.getValue();
                f = -1.0f;
            }
            String strM2880a = ec4.m2880a(dl8Var, new Object[0], k93Var);
            ji9 ji9VarM12262B = xo4.m12262B(z ? xo4.m12279n() : e72.m2820n(), k93Var);
            boolean zM6072g = k93Var.m6072g(z);
            Object objM6051Q = k93Var.m6051Q();
            Object obj = ti1.f33974a;
            if (zM6072g || objM6051Q == obj) {
                Object yx0Var = new yx0(z ? bc1.f2451e : bc1.f2448b, 5);
                k93Var.m6083l0(yx0Var);
                objM6051Q = yx0Var;
            }
            fc1 fc1Var = (fc1) objM6051Q;
            ef5 ef5VarM4851u = i15.m4851u(w73Var, k93Var);
            int iM8695a = qc4.m8695a((EnumC0218ft) k93Var.m6078j(qc4.f28609c), 160);
            int i3 = i2;
            boolean zM6070f = k93Var.m6070f(serializable) | ((i2 & 14) == 4) | k93Var.m6066d(iM8695a);
            Object objM6051Q2 = k93Var.m6051Q();
            if (zM6070f || objM6051Q2 == obj) {
                objM6051Q2 = new gy5(0.0f);
                k93Var.m6083l0(objM6051Q2);
            }
            gy5 gy5Var = (gy5) objM6051Q2;
            ob5 ob5VarM2815i = e72.m2815i(ob8.m7962f(ob5Var, 1.0f));
            boolean zM6070f2 = k93Var.m6070f(strM2880a) | k93Var.m6070f(ef5VarM4851u);
            Object objM6051Q3 = k93Var.m6051Q();
            if (zM6070f2 || objM6051Q3 == obj) {
                objM6051Q3 = new vp5(strM2880a, ef5VarM4851u, (byte) 1);
                k93Var.m6083l0(objM6051Q3);
            }
            ob5 ob5VarM2744b = e38.m2744b(ob5VarM2815i, false, (y73) objM6051Q3);
            Object[] objArr = {serializable, t59Var, Integer.valueOf(iM8695a)};
            boolean zM6064c = k93Var.m6064c(f) | k93Var.m6070f(ef5VarM4851u) | k93Var.m6070f(gy5Var) | k93Var.m6066d(iM8695a);
            Object objM6051Q4 = k93Var.m6051Q();
            if (zM6064c || objM6051Q4 == obj) {
                objM6051Q4 = new w59(f, ef5VarM4851u, gy5Var, iM8695a);
                k93Var.m6083l0(objM6051Q4);
            }
            ob5 ob5VarM1245c = bp8.m1245c(ob5VarM2744b, objArr, (PointerInputEventHandler) objM6051Q4);
            boolean zM6070f3 = k93Var.m6070f(gy5Var) | k93Var.m6072g(z) | k93Var.m6074h(ji9VarM12262B) | k93Var.m6070f(fc1Var);
            Object objM6051Q5 = k93Var.m6051Q();
            if (zM6070f3 || objM6051Q5 == obj) {
                objM6051Q5 = new C0435lp(z, gy5Var, ji9VarM12262B, fc1Var);
                k93Var.m6083l0(objM6051Q5);
            }
            ob5 ob5VarM6764q = ld0.m6764q(ob5VarM1245c, (y73) objM6051Q5);
            mx0 mx0Var = fv7.f10105j;
            s15 s15VarM9036c = qz0.m9036c(mx0Var, true);
            int iHashCode = Long.hashCode(k93Var.f17470T);
            n16 n16VarM6082l = k93Var.m6082l();
            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var, ob5VarM6764q);
            ni1.f23866d.getClass();
            k93Var.m6071f0();
            boolean z2 = k93Var.f17469S;
            w73 w73Var2 = te4.f33812a0;
            if (z2) {
                k93Var.m6080k(w73Var2);
            } else {
                k93Var.m6089o0();
            }
            qh1 qh1Var = fv7.f10075F;
            tt4.m10372G(qh1Var, k93Var, s15VarM9036c);
            qh1 qh1Var2 = fv7.f10074E;
            tt4.m10372G(qh1Var2, k93Var, n16VarM6082l);
            Integer numValueOf = Integer.valueOf(iHashCode);
            qh1 qh1Var3 = fv7.f10076G;
            tt4.m10372G(qh1Var3, k93Var, numValueOf);
            tt4.m10369D(k93Var);
            qh1 qh1Var4 = fv7.f10073D;
            tt4.m10372G(qh1Var4, k93Var, ob5VarM11941P);
            boolean zM6064c2 = k93Var.m6064c(f) | k93Var.m6070f(gy5Var);
            Object objM6051Q6 = k93Var.m6051Q();
            if (zM6064c2 || objM6051Q6 == obj) {
                objM6051Q6 = new ks1(f, gy5Var, (byte) 9);
                k93Var.m6083l0(objM6051Q6);
            }
            ob5 ob5VarM5805l = jo7.m5805l((y73) objM6051Q6);
            s15 s15VarM9036c2 = qz0.m9036c(mx0Var, true);
            int iHashCode2 = Long.hashCode(k93Var.f17470T);
            n16 n16VarM6082l2 = k93Var.m6082l();
            ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var, ob5VarM5805l);
            k93Var.m6071f0();
            if (k93Var.f17469S) {
                k93Var.m6080k(w73Var2);
            } else {
                k93Var.m6089o0();
            }
            tt4.m10372G(qh1Var, k93Var, s15VarM9036c2);
            tt4.m10372G(qh1Var2, k93Var, n16VarM6082l2);
            ml1.m7232t(iHashCode2, k93Var, qh1Var3, k93Var);
            tt4.m10372G(qh1Var4, k93Var, ob5VarM11941P2);
            bh1Var.mo5o(k93Var, Integer.valueOf((i3 >> 12) & 14));
            k93Var.m6090p(true);
            k93Var.m6090p(true);
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new C0830wc(t59Var, serializable, w73Var, ob5Var, bh1Var, i, (byte) 13);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: f */
    public static final Object m8950f(y47 y47Var, w73 w73Var, pn1 pn1Var) {
        w47 w47Var;
        if (pn1Var instanceof w47) {
            w47Var = (w47) pn1Var;
            int i = w47Var.f38191n;
            if ((i & Integer.MIN_VALUE) != 0) {
                w47Var.f38191n = i - Integer.MIN_VALUE;
            } else {
                w47Var = new w47(pn1Var);
            }
        } else {
            w47Var = new w47(pn1Var);
        }
        Object obj = w47Var.f38190m;
        int i2 = w47Var.f38191n;
        try {
            if (i2 == 0) {
                yy4.m12769w(obj);
                qo1 qo1Var = w47Var.f27540j;
                qo1Var.getClass();
                if (qo1Var.mo89O(ko3.f18367w) != y47Var) {
                    fr2.m3619r("awaitClose() can only be invoked from the producer context");
                    return null;
                }
                w47Var.f38189l = w73Var;
                w47Var.f38191n = 1;
                t61 t61Var = new t61(1, iz1.m5335C(w47Var));
                t61Var.m10088v();
                y47Var.m12434t0(new C0804vn(t61Var, (byte) 3));
                Object objM10086t = t61Var.m10086t();
                ap1 ap1Var = ap1.f1423i;
                if (objM10086t == ap1Var) {
                    return ap1Var;
                }
            } else {
                if (i2 != 1) {
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                w73Var = w47Var.f38189l;
                yy4.m12769w(obj);
            }
            w73Var.mo240b();
            return dc9.f5870a;
        } catch (Throwable th) {
            w73Var.mo240b();
            throw th;
        }
    }

    /* JADX INFO: renamed from: g */
    public static final void m8951g(long j) {
        sx8[] sx8VarArr = rx8.f31289b;
        if ((j & 1095216660480L) == 0) {
            uy3.m10832a("Cannot perform operation for Unspecified type.");
        }
    }

    /* JADX INFO: renamed from: h */
    public static final void m8952h(long j, long j2) {
        sx8[] sx8VarArr = rx8.f31289b;
        if ((j & 1095216660480L) == 0 || (1095216660480L & j2) == 0) {
            uy3.m10832a("Cannot perform operation for Unspecified type.");
        }
        if (sx8.m9962a(rx8.m9445b(j), rx8.m9445b(j2))) {
            return;
        }
        uy3.m10832a("Cannot perform operation for " + sx8.m9963b(rx8.m9445b(j)) + " and " + sx8.m9963b(rx8.m9445b(j2)));
    }

    /* JADX INFO: renamed from: i */
    public static void m8953i(Object obj, String str) {
        if (obj != null) {
            return;
        }
        fr2.m3614m(str);
    }

    /* JADX INFO: renamed from: j */
    public static final ay5 m8954j(cf3 cf3Var) {
        cf3 cf3Var2 = new cf3((byte) 1);
        for (String str : ((Map) cf3Var.f15247i).keySet()) {
            List listM5292d1 = cf3Var.m5292d1(str);
            if (listM5292d1 == null) {
                listM5292d1 = wn2.f38991i;
            }
            String strM6162d = kb1.m6162d(str, 0, 0, 15);
            ArrayList arrayList = new ArrayList(yb1.m12566V(listM5292d1, 10));
            Iterator it = listM5292d1.iterator();
            while (it.hasNext()) {
                arrayList.add(kb1.m6162d((String) it.next(), 0, 0, 11));
            }
            cf3Var2.mo5297j0(strM6162d, arrayList);
        }
        return new cy5((Map) cf3Var2.f15247i, true);
    }

    /* JADX INFO: renamed from: k */
    public static final pk9 m8955k(View view) {
        view.getClass();
        while (view != null) {
            Object tag = view.getTag(R.id.view_tree_view_model_store_owner);
            pk9 pk9Var = tag instanceof pk9 ? (pk9) tag : null;
            if (pk9Var != null) {
                return pk9Var;
            }
            Object objM5864l = jt4.m5864l(view);
            view = objM5864l instanceof View ? (View) objM5864l : null;
        }
        return null;
    }

    /* JADX INFO: renamed from: l */
    public static final w15 m8956l(nh4 nh4Var, int i, long j, sw5 sw5Var, long j2, lx0 lx0Var, ce4 ce4Var, int i2, ce5 ce5Var) {
        List list;
        Object objMo5699b = sw5Var.mo5699b(i);
        List list2 = (List) ce5Var.m7396b(i);
        if (list2 != null) {
            list = list2;
        } else {
            List listM7508a = nh4Var.m7508a(i);
            int size = listM7508a.size();
            ArrayList arrayList = new ArrayList(size);
            for (int i3 = 0; i3 < size; i3++) {
                arrayList.add(((o15) listM7508a.get(i3)).mo30s(j));
            }
            ce5Var.m1685i(i, arrayList);
            list = arrayList;
        }
        return new w15(i, i2, list, j2, objMo5699b, lx0Var, ce4Var);
    }

    /* JADX INFO: renamed from: m */
    public static final pr3 m8957m() {
        pr3 pr3Var = f29370b;
        if (pr3Var != null) {
            return pr3Var;
        }
        or3 or3Var = new or3("Outlined.RadioButtonUnchecked", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = hi9.f12865a;
        te8 te8Var = new te8(bc1.f2448b);
        vk1 vk1VarM7216d = ml1.m7216d(12.0f, 2.0f);
        vk1VarM7216d.m11065x(6.48f, 2.0f, 2.0f, 6.48f, 2.0f, 12.0f);
        vk1VarM7216d.m11056J(4.48f, 10.0f, 10.0f, 10.0f);
        vk1VarM7216d.m11056J(10.0f, -4.48f, 10.0f, -10.0f);
        vk1VarM7216d.m11055I(17.52f, 2.0f, 12.0f, 2.0f);
        vk1VarM7216d.m11064w();
        vk1VarM7216d.m11052F(12.0f, 20.0f);
        vk1VarM7216d.m11066y(-4.42f, 0.0f, -8.0f, -3.58f, -8.0f, -8.0f);
        vk1VarM7216d.m11056J(3.58f, -8.0f, 8.0f, -8.0f);
        vk1VarM7216d.m11056J(8.0f, 3.58f, 8.0f, 8.0f);
        vk1VarM7216d.m11056J(-3.58f, 8.0f, -8.0f, 8.0f);
        vk1VarM7216d.m11064w();
        or3.m8122d(or3Var, (ArrayList) vk1VarM7216d.f37208i, te8Var);
        pr3 pr3VarM8125e = or3Var.m8125e();
        f29370b = pr3VarM8125e;
        return pr3VarM8125e;
    }

    /* JADX INFO: renamed from: n */
    public static final long m8958n(double d) {
        return m8963s((float) d, 4294967296L);
    }

    /* JADX INFO: renamed from: o */
    public static final long m8959o(int i) {
        return m8963s(i, 4294967296L);
    }

    /* JADX INFO: renamed from: p */
    public static final long m8960p(long j) {
        if (j < 0) {
            C0769up c0769up = re2.f30351j;
            return re2.f30353l;
        }
        C0769up c0769up2 = re2.f30351j;
        return re2.f30352k;
    }

    /* JADX INFO: renamed from: q */
    public static final boolean m8961q(h38 h38Var) {
        c38 c38VarM4372k = h38Var.m4372k();
        return c38VarM4372k.f3627i.m12112c(l38.f19053B);
    }

    /* JADX INFO: renamed from: r */
    public static boolean m8962r(hz5 hz5Var) {
        return !ul8.m10754R(hz5Var.m4801b(), ".class", true);
    }

    /* JADX INFO: renamed from: s */
    public static final long m8963s(float f, long j) {
        long jFloatToRawIntBits = j | (((long) Float.floatToRawIntBits(f)) & 4294967295L);
        sx8[] sx8VarArr = rx8.f31289b;
        return jFloatToRawIntBits;
    }

    /* JADX INFO: renamed from: t */
    public static final xc6 m8964t(ox5 ox5Var, Object obj, int i, k93 k93Var, int i2, int i3) {
        ox5 ox5Var2;
        int i4 = (i3 & 4) != 0 ? 0 : i;
        boolean z = (i3 & 8) == 0;
        int i5 = (i3 & 16) != 0 ? 420 : 360;
        Object objM6051Q = k93Var.m6051Q();
        C0769up c0769up = ti1.f33974a;
        if (objM6051Q == c0769up) {
            objM6051Q = new xc6(ox5Var, obj);
            k93Var.m6083l0(objM6051Q);
        }
        xc6 xc6Var = (xc6) objM6051Q;
        int i6 = (i2 & 112) ^ 48;
        boolean zM6074h = k93Var.m6074h(ox5Var) | ((i6 > 32 && k93Var.m6074h(obj)) || (i2 & 48) == 32);
        Object objM6051Q2 = k93Var.m6051Q();
        if (zM6074h || objM6051Q2 == c0769up) {
            objM6051Q2 = new qw4(ox5Var, obj, xc6Var, (byte) 7);
            k93Var.m6083l0(objM6051Q2);
        }
        ni0.m7568q((w73) objM6051Q2, k93Var);
        boolean zM6074h2 = k93Var.m6074h(ox5Var) | ((i6 > 32 && k93Var.m6074h(obj)) || (i2 & 48) == 32) | ((((i2 & 896) ^ 384) > 256 && k93Var.m6066d(i4)) || (i2 & 384) == 256) | ((((i2 & 7168) ^ 3072) > 2048 && k93Var.m6072g(z)) || (i2 & 3072) == 2048) | ((((57344 & i2) ^ 24576) > 16384 && k93Var.m6066d(i5)) || (i2 & 24576) == 16384);
        Object objM6051Q3 = k93Var.m6051Q();
        if (zM6074h2 || objM6051Q3 == c0769up) {
            ox5Var2 = ox5Var;
            yc6 yc6Var = new yc6(ox5Var2, obj, xc6Var, i4, z, i5, null);
            k93Var.m6083l0(yc6Var);
            objM6051Q3 = yc6Var;
        } else {
            ox5Var2 = ox5Var;
        }
        ni0.m7556k((m83) objM6051Q3, k93Var, ox5Var2);
        return xc6Var;
    }

    /* JADX INFO: renamed from: u */
    public static hz5 m8965u(hz5 hz5Var, hz5 hz5Var2) {
        hz5Var.getClass();
        String strM6017r = hz5Var2.f13544i.m6017r();
        hz5 hz5Var3 = ko7.f18382n;
        String strReplace = nl8.m7661w0(hz5Var.f13544i.m6017r(), strM6017r).replace('\\', '/');
        strReplace.getClass();
        return hz5Var3.m4804e(strReplace);
    }

    /* JADX WARN: Code duplicated, block: B:50:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:59:0x012e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:60:0x012f  */
    /* JADX INFO: renamed from: v */
    public static final long m8966v(long j, long j2) {
        long j3;
        long j4;
        long jM9264j;
        ve2 ve2Var = ve2.NANOSECONDS;
        long jM9264j2 = re2.m9264j(j2, ve2Var);
        if (((j - 1) | 1) == Long.MAX_VALUE) {
            if (!re2.m9260f(j2) || (j ^ jM9264j2) >= 0) {
                return j;
            }
            fr2.m3618q("Summing infinities of different signs");
            return 0L;
        }
        if (((jM9264j2 - 1) | 1) != Long.MAX_VALUE) {
            long j5 = j + jM9264j2;
            if (((j ^ j5) & (jM9264j2 ^ j5)) < 0) {
                return j < 0 ? Long.MIN_VALUE : Long.MAX_VALUE;
            }
            return j5;
        }
        long jM11381r = re2.f30353l;
        long j6 = re2.f30352k;
        int i = ((int) j2) & 1;
        if (i != 0) {
            if (!re2.m9260f(j2)) {
                j3 = 1;
                j4 = Long.MAX_VALUE;
                long j7 = j2 >> 1;
                long j8 = j7 / 2;
                if (-4611686018426L > j8 || j8 >= 4611686018427L) {
                    jM11381r = C0823w5.m11381r(j8);
                } else {
                    jM11381r = C0823w5.m11382s((j8 * 1000000) + (((j7 - (j8 << 1)) * 1000000) / 2));
                }
            } else if (re2.m9260f(j2)) {
                jM11381r = j2;
            } else {
                j3 = 1;
                long j9 = j2 >> 1;
                j4 = Long.MAX_VALUE;
                if (i == 0) {
                    if (-2147483647L <= j9 && j9 < 2147483648L) {
                        jM11381r = C0823w5.m11382s(j9);
                    } else if (j9 == j9) {
                        jM11381r = (-4611686018426999999L > j9 || j9 >= 4611686018427000000L) ? C0823w5.m11381r(j9 / 1000000) : C0823w5.m11382s(j9);
                    } else {
                        long j10 = j9 / 1000000;
                        long j11 = ((j9 - (j10 * 1000000)) / 1000000) + j10;
                        if (j10 == j10 && (j10 ^ j11) >= 0) {
                            jM11381r = C0823w5.m11381r(nv4.m7755n(j11, new pu4(-4611686018427387903L, 4611686018427387903L)));
                        } else if (Long.signum(j9) > 0) {
                            jM11381r = j6;
                        }
                    }
                } else if (j9 == j9) {
                    jM11381r = C0823w5.m11381r(nv4.m7755n(j9, new pu4(-4611686018427387903L, 4611686018427387903L)));
                } else if (Long.signum(j9) > 0) {
                    jM11381r = j6;
                }
            }
            jM9264j = re2.m9264j(jM11381r, ve2Var);
            if (((jM9264j - j3) | j3) == j4) {
                return jM9264j;
            }
            return m8966v(m8966v(j, jM11381r), re2.m9263i(j2, re2.m9265k(jM11381r)));
        }
        jM11381r = C0823w5.m11382s((j2 >> 1) / 2);
        j3 = 1;
        j4 = Long.MAX_VALUE;
        jM9264j = re2.m9264j(jM11381r, ve2Var);
        if (((jM9264j - j3) | j3) == j4) {
            return jM9264j;
        }
        return m8966v(m8966v(j, jM11381r), re2.m9263i(j2, re2.m9265k(jM11381r)));
    }

    /* JADX INFO: renamed from: w */
    public static final long m8967w(long j, long j2) {
        long j3 = j - j2;
        long j4 = (j3 ^ j) & (~(j3 ^ j2));
        ve2 ve2Var = ve2.NANOSECONDS;
        if (j4 >= 0) {
            return C0823w5.m11360W(j3, ve2Var);
        }
        ve2 ve2Var2 = ve2.MILLISECONDS;
        if (ve2Var.compareTo(ve2Var2) >= 0) {
            return re2.m9265k(m8960p(j3));
        }
        long j5 = (j / 1000000) - (j2 / 1000000);
        long j6 = (j % 1000000) - (j2 % 1000000);
        C0769up c0769up = re2.f30351j;
        return re2.m9263i(C0823w5.m11360W(j5, ve2Var2), C0823w5.m11360W(j6, ve2Var));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: x */
    public static final Object m8968x(nm3 nm3Var, nn1 nn1Var) {
        sv7 sv7Var;
        if (nn1Var instanceof sv7) {
            sv7Var = (sv7) nn1Var;
            int i = sv7Var.f32942n;
            if ((i & Integer.MIN_VALUE) != 0) {
                sv7Var.f32942n = i - Integer.MIN_VALUE;
            } else {
                sv7Var = new sv7(nn1Var);
            }
        } else {
            sv7Var = new sv7(nn1Var);
        }
        Object objM7545d0 = sv7Var.f32941m;
        int i2 = sv7Var.f32942n;
        if (i2 == 0) {
            yy4.m12769w(objM7545d0);
            if (nm3Var instanceof zv7) {
                return nm3Var;
            }
            n31 n31VarM10858b = nm3Var.m7669e().m10858b();
            sv7Var.f32940l = nm3Var;
            sv7Var.f32942n = 1;
            objM7545d0 = ni0.m7545d0(n31VarM10858b, sv7Var);
            ap1 ap1Var = ap1.f1423i;
            if (objM7545d0 == ap1Var) {
                return ap1Var;
            }
        } else {
            if (i2 != 1) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            nm3Var = sv7Var.f32940l;
            yy4.m12769w(objM7545d0);
        }
        af8 af8Var = (af8) objM7545d0;
        af8Var.getClass();
        return new zv7(nm3Var.f24057i, nm3Var.m7668d(), nm3Var.m7669e(), ka5.m6127P(af8Var, -1));
    }

    /* JADX INFO: renamed from: y */
    public static void m8969y(PendingIntent pendingIntent) throws PendingIntent.CanceledException {
        int i = Build.VERSION.SDK_INT;
        if (i < 34) {
            pendingIntent.send();
            return;
        }
        try {
            ActivityOptions activityOptionsMakeBasic = ActivityOptions.makeBasic();
            if (i >= 36) {
                activityOptionsMakeBasic.setPendingIntentBackgroundActivityStartMode(4);
            } else {
                activityOptionsMakeBasic.setPendingIntentBackgroundActivityStartMode(1);
            }
            pendingIntent.send(activityOptionsMakeBasic.toBundle());
        } catch (PendingIntent.CanceledException e) {
            Log.e("TextClassification", "error sending pendingIntent: " + pendingIntent + " error: " + e);
        }
    }

    /* JADX INFO: renamed from: z */
    public static final tf8 m8970z(pc5 pc5Var, k93 k93Var) {
        ((e15) k93Var.m6078j(h15.f12043a)).getClass();
        oc5 oc5Var = oc5.f25210a;
        int iOrdinal = pc5Var.ordinal();
        if (iOrdinal == 0) {
            tf8 tf8Var = oc5.f25211b;
            tf8Var.getClass();
            return tf8Var;
        }
        if (iOrdinal == 1) {
            tf8 tf8Var2 = oc5.f25212c;
            tf8Var2.getClass();
            return tf8Var2;
        }
        if (iOrdinal == 2) {
            tf8 tf8Var3 = oc5.f25213d;
            tf8Var3.getClass();
            return tf8Var3;
        }
        if (iOrdinal == 3) {
            tf8 tf8Var4 = oc5.f25214e;
            tf8Var4.getClass();
            return tf8Var4;
        }
        if (iOrdinal == 4) {
            tf8 tf8Var5 = oc5.f25215f;
            tf8Var5.getClass();
            return tf8Var5;
        }
        if (iOrdinal != 5) {
            fr2.m3615n();
            return null;
        }
        tf8 tf8Var6 = oc5.f25216g;
        tf8Var6.getClass();
        return tf8Var6;
    }
}

package p000;

import java.util.Map;

/* JADX INFO: renamed from: qr */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0622qr {

    /* JADX INFO: renamed from: a */
    public static final tf8 f29245a = x11.m11775L(0.0f, 0.0f, null, 7);

    /* JADX INFO: renamed from: b */
    public static final tf8 f29246b;

    static {
        Map map = uk9.f35825a;
        f29246b = x11.m11775L(0.0f, 0.0f, new gb2(0.4f), 3);
    }

    /* JADX INFO: renamed from: a */
    public static final jg8 m8872a(float f, ev2 ev2Var, String str, k93 k93Var, int i, int i2) {
        if ((i2 & 2) != 0) {
            ev2Var = f29246b;
        }
        ev2 ev2Var2 = ev2Var;
        if ((i2 & 4) != 0) {
            str = "DpAnimation";
        }
        return m8874c(new gb2(f), kg3.f17823D, ev2Var2, null, str, k93Var, ((i << 3) & 896) | ((i << 6) & 57344), 8);
    }

    /* JADX INFO: renamed from: b */
    public static final jg8 m8873b(float f, ev2 ev2Var, String str, k93 k93Var, int i, int i2) {
        int i3 = i2 & 2;
        tf8 tf8Var = f29245a;
        if (i3 != 0) {
            ev2Var = tf8Var;
        }
        if ((i2 & 8) != 0) {
            str = "FloatAnimation";
        }
        String str2 = str;
        if (ev2Var == tf8Var) {
            k93Var.m6065c0(1144115775);
            boolean zM6064c = k93Var.m6064c(0.01f);
            Object objM6051Q = k93Var.m6051Q();
            if (zM6064c || objM6051Q == ti1.f33974a) {
                objM6051Q = x11.m11775L(0.0f, 0.0f, Float.valueOf(0.01f), 3);
                k93Var.m6083l0(objM6051Q);
            }
            ev2Var = (tf8) objM6051Q;
            k93Var.m6090p(false);
        } else {
            k93Var.m6065c0(1144225701);
            k93Var.m6090p(false);
        }
        return m8874c(Float.valueOf(f), kg3.f17821B, ev2Var, null, str2, k93Var, (i << 3) & 57344, 0);
    }

    /* JADX INFO: renamed from: c */
    public static final jg8 m8874c(Object obj, l99 l99Var, InterfaceC0181et interfaceC0181et, Float f, String str, k93 k93Var, int i, int i2) {
        if ((i2 & 8) != 0) {
            f = null;
        }
        Object objM6051Q = k93Var.m6051Q();
        Object obj2 = ti1.f33974a;
        if (objM6051Q == obj2) {
            objM6051Q = i15.m4847q(null);
            k93Var.m6083l0(objM6051Q);
        }
        ef5 ef5Var = (ef5) objM6051Q;
        Object objM6051Q2 = k93Var.m6051Q();
        if (objM6051Q2 == obj2) {
            objM6051Q2 = new C0585pr(obj, l99Var, f);
            k93Var.m6083l0(objM6051Q2);
        }
        C0585pr c0585pr = (C0585pr) objM6051Q2;
        Object objM4851u = i15.m4851u(null, k93Var);
        if (f != null && (interfaceC0181et instanceof tf8)) {
            tf8 tf8Var = (tf8) interfaceC0181et;
            if (!z14.m12812k(tf8Var.f33899c, f)) {
                interfaceC0181et = new tf8(tf8Var.f33897a, tf8Var.f33898b, f);
            }
        }
        Object objM4851u2 = i15.m4851u(interfaceC0181et, k93Var);
        Object objM6051Q3 = k93Var.m6051Q();
        if (objM6051Q3 == obj2) {
            objM6051Q3 = fy5.m3814c(-1, 6, null);
            k93Var.m6083l0(objM6051Q3);
        }
        Object obj3 = (u71) objM6051Q3;
        boolean zM6074h = k93Var.m6074h(obj3) | k93Var.m6074h(obj);
        Object objM6051Q4 = k93Var.m6051Q();
        if (zM6074h || objM6051Q4 == obj2) {
            objM6051Q4 = new C0058bh(obj3, obj, (byte) 6);
            k93Var.m6083l0(objM6051Q4);
        }
        ni0.m7568q((w73) objM6051Q4, k93Var);
        boolean zM6074h2 = k93Var.m6074h(obj3) | k93Var.m6074h(c0585pr) | k93Var.m6070f(objM4851u2) | k93Var.m6070f(objM4851u);
        Object objM6051Q5 = k93Var.m6051Q();
        if (zM6074h2 || objM6051Q5 == obj2) {
            Object c0879xo = new C0879xo(obj3, c0585pr, objM4851u2, objM4851u, (nn1) null, (byte) 1);
            k93Var.m6083l0(c0879xo);
            objM6051Q5 = c0879xo;
        }
        ni0.m7556k((m83) objM6051Q5, k93Var, obj3);
        jg8 jg8Var = (jg8) ef5Var.getValue();
        return jg8Var == null ? c0585pr.f27702c : jg8Var;
    }
}

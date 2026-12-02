package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ac7 {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int f527a = 0;

    static {
        int i = ur4.f36050a;
    }

    /* JADX INFO: renamed from: a */
    public static final void m232a(yw2 yw2Var, long j, k93 k93Var, int i) {
        k93 k93Var2;
        k93Var.m6067d0(-1353562852);
        int i2 = i | (k93Var.m6070f(yw2Var) ? 4 : 2) | (k93Var.m6068e(j) ? 32 : 16);
        if (k93Var.m6053T(i2 & 1, (i2 & 19) != 18)) {
            Object objM6051Q = k93Var.m6051Q();
            C0769up c0769up = ti1.f33974a;
            Object obj = objM6051Q;
            if (objM6051Q == c0769up) {
                C0951zm c0951zmM1818a = AbstractC0100cn.m1818a();
                c0951zmM1818a.m13060l(1);
                k93Var.m6083l0(c0951zmM1818a);
                obj = c0951zmM1818a;
            }
            C0951zm c0951zm = (C0951zm) obj;
            Object objM6051Q2 = k93Var.m6051Q();
            if (objM6051Q2 == c0769up) {
                objM6051Q2 = ae8.m271b(new zj5(yw2Var, (byte) 22));
                k93Var.m6083l0(objM6051Q2);
            }
            jg8 jg8VarM8873b = AbstractC0622qr.m8873b(((Number) ((jg8) objM6051Q2).getValue()).floatValue(), qu4.m8970z(pc5.f27111k, k93Var), null, k93Var, 0, 28);
            k93 k93Var3 = k93Var;
            int i3 = i2 & 14;
            boolean z = i3 == 4;
            Object objM6051Q3 = k93Var3.m6051Q();
            if (z || objM6051Q3 == c0769up) {
                objM6051Q3 = new j17(yw2Var, (byte) 6);
                k93Var3.m6083l0(objM6051Q3);
            }
            ob5 ob5VarM7970n = ob8.m7970n(e38.m2743a(lb5.f19503i, (y73) objM6051Q3), 16.0f);
            boolean zM6070f = (i3 == 4) | k93Var3.m6070f(jg8VarM8873b) | ((i2 & 112) == 32) | k93Var3.m6074h(c0951zm);
            Object objM6051Q4 = k93Var3.m6051Q();
            if (zM6070f || objM6051Q4 == c0769up) {
                objM6051Q4 = new ty0((Object) yw2Var, (Object) jg8VarM8873b, j, (Object) c0951zm, (byte) 5);
                k93Var3.m6083l0(objM6051Q4);
            }
            z14.m12803a(ob5VarM7970n, (y73) objM6051Q4, k93Var3, 0);
            k93Var2 = k93Var3;
        } else {
            k93 k93Var4 = k93Var;
            k93Var4.m6056W();
            k93Var2 = k93Var4;
        }
        hj7 hj7VarM6095u = k93Var2.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new C0430lk(yw2Var, j, i, (byte) 4);
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m233b(md2 md2Var, C0951zm c0951zm, uj7 uj7Var, long j, float f, s00 s00Var) {
        c0951zm.m13058j();
        c0951zm.m13056h(0.0f, 0.0f);
        float fMo859r0 = md2Var.mo859r0(10.0f);
        float f2 = s00Var.f31372b;
        c0951zm.m13055g((fMo859r0 * f2) / 2.0f, md2Var.mo859r0(5.0f) * f2);
        c0951zm.m13055g(md2Var.mo859r0(10.0f) * f2, 0.0f);
        float fMin = Math.min(uj7Var.f35801c - uj7Var.f35799a, uj7Var.f35802d - uj7Var.f35800b) / 2.0f;
        float fIntBitsToFloat = (Float.intBitsToFloat((int) (uj7Var.m10732f() >> 32)) + fMin) - ((md2Var.mo859r0(10.0f) * f2) / 2.0f);
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (uj7Var.m10732f() & 4294967295L)) - md2Var.mo859r0(2.5f);
        c0951zm.m13061m((((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) & 4294967295L));
        float fMo859r1 = s00Var.f31371a - md2Var.mo859r0(2.5f);
        long jMo7154K0 = md2Var.mo7154K0();
        oa1 oa1VarMo194y0 = md2Var.mo194y0();
        long jM7889E = oa1VarMo194y0.m7889E();
        oa1VarMo194y0.m7923v().mo9341i();
        try {
            ((ct7) oa1VarMo194y0.f25076j).m2127t(fMo859r1, jMo7154K0);
            md2.m7147Z0(md2Var, c0951zm, j, f, new vl8(md2Var.mo859r0(2.5f), 0.0f, 0, 0, null, 30), 48);
        } finally {
            ov6.m8194v(oa1VarMo194y0, jM7889E);
        }
    }

    /* JADX INFO: renamed from: c */
    public static ob5 m234c(ob5 ob5Var, boolean z, hc7 hc7Var, boolean z2, w73 w73Var) {
        return ob5Var.mo6714D(new zb7(z, w73Var, z2, hc7Var, yb7.f41648c));
    }

    /* JADX INFO: renamed from: d */
    public static final hc7 m235d(k93 k93Var) {
        Object[] objArr = new Object[0];
        Object objM6051Q = k93Var.m6051Q();
        if (objM6051Q == ti1.f33974a) {
            objM6051Q = new ct6((byte) 27);
            k93Var.m6083l0(objM6051Q);
        }
        return (hc7) cp4.m2008O(objArr, hc7.f12538b, (w73) objM6051Q, k93Var, 384);
    }
}

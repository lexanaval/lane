package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class qz0 {

    /* JADX INFO: renamed from: a */
    public static final xe5 f29580a = m9035b(true);

    /* JADX INFO: renamed from: b */
    public static final xe5 f29581b = m9035b(false);

    /* JADX INFO: renamed from: c */
    public static final C0801vk f29582c = C0801vk.f37197e;

    /* JADX INFO: renamed from: a */
    public static final void m9034a(ob5 ob5Var, k93 k93Var, int i) {
        int i2;
        k93Var.m6067d0(-211209833);
        if ((i & 6) == 0) {
            i2 = (k93Var.m6070f(ob5Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (k93Var.m6053T(i2 & 1, (i2 & 3) != 2)) {
            int iHashCode = Long.hashCode(k93Var.f17470T);
            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var, ob5Var);
            n16 n16VarM6082l = k93Var.m6082l();
            ni1.f23866d.getClass();
            k93Var.m6071f0();
            if (k93Var.f17469S) {
                k93Var.m6080k(te4.f33812a0);
            } else {
                k93Var.m6089o0();
            }
            tt4.m10372G(fv7.f10075F, k93Var, f29582c);
            tt4.m10372G(fv7.f10074E, k93Var, n16VarM6082l);
            tt4.m10369D(k93Var);
            tt4.m10372G(fv7.f10073D, k93Var, ob5VarM11941P);
            tt4.m10372G(fv7.f10076G, k93Var, Integer.valueOf(iHashCode));
            k93Var.m6090p(true);
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new pz0(ob5Var, i, (byte) 0);
        }
    }

    /* JADX INFO: renamed from: b */
    public static final xe5 m9035b(boolean z) {
        xe5 xe5Var = new xe5(9);
        mx0 mx0Var = fv7.f10105j;
        xe5Var.m12122m(mx0Var, new sz0(mx0Var, z));
        mx0 mx0Var2 = fv7.f10106k;
        xe5Var.m12122m(mx0Var2, new sz0(mx0Var2, z));
        mx0 mx0Var3 = fv7.f10107l;
        xe5Var.m12122m(mx0Var3, new sz0(mx0Var3, z));
        mx0 mx0Var4 = fv7.f10108m;
        xe5Var.m12122m(mx0Var4, new sz0(mx0Var4, z));
        mx0 mx0Var5 = fv7.f10109n;
        xe5Var.m12122m(mx0Var5, new sz0(mx0Var5, z));
        mx0 mx0Var6 = fv7.f10110o;
        xe5Var.m12122m(mx0Var6, new sz0(mx0Var6, z));
        mx0 mx0Var7 = fv7.f10111p;
        xe5Var.m12122m(mx0Var7, new sz0(mx0Var7, z));
        mx0 mx0Var8 = fv7.f10112q;
        xe5Var.m12122m(mx0Var8, new sz0(mx0Var8, z));
        mx0 mx0Var9 = fv7.f10113r;
        xe5Var.m12122m(mx0Var9, new sz0(mx0Var9, z));
        return xe5Var;
    }

    /* JADX INFO: renamed from: c */
    public static final s15 m9036c(InterfaceC0648rf interfaceC0648rf, boolean z) {
        s15 s15Var = (s15) (z ? f29580a : f29581b).m12116g(interfaceC0648rf);
        return s15Var == null ? new sz0(interfaceC0648rf, z) : s15Var;
    }

    /* JADX INFO: renamed from: d */
    public static final void m9037d(k36 k36Var, l36 l36Var, o15 o15Var, ce4 ce4Var, int i, int i2, InterfaceC0648rf interfaceC0648rf) {
        mx0 mx0Var;
        Object objMo31y = o15Var.mo31y();
        oz0 oz0Var = objMo31y instanceof oz0 ? (oz0) objMo31y : null;
        k36.m5997i(k36Var, l36Var, ((oz0Var == null || (mx0Var = oz0Var.f26499w) == null) ? interfaceC0648rf : mx0Var).mo5889a((((long) l36Var.f19043i) << 32) | (((long) l36Var.f19044j) & 4294967295L), (((long) i) << 32) | (((long) i2) & 4294967295L), ce4Var));
    }
}

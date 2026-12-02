package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class fx5 {

    /* JADX INFO: renamed from: a */
    public static final ex5 f10190a;

    /* JADX INFO: renamed from: b */
    public static final tw5 f10191b;

    static {
        ex5 ex5Var = new ex5((byte) 0);
        f10190a = ex5Var;
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        f10191b = new tw5(i, i2, i3, i4, 0, 0, ko3.f18348H, new ng4((byte) 2), iz1.m5358e(tn2.f34412i), ex5Var, ol1.m8072b(0, 0, 0, 0, 15));
    }

    /* JADX INFO: renamed from: a */
    public static final long m3709a(tw5 tw5Var, int i) {
        int i2 = tw5Var.f34775c;
        long j = (((((long) i) * ((long) (tw5Var.f34774b + i2))) + ((long) (-tw5Var.f34778f))) + ((long) tw5Var.f34776d)) - ((long) i2);
        int iM10422i = (int) (tw5Var.f34777e == bv5.f3295j ? tw5Var.m10422i() >> 32 : tw5Var.m10422i() & 4294967295L);
        tw5Var.f34786n.getClass();
        long jM7752k = j - ((long) (iM10422i - nv4.m7752k(0, 0, iM10422i)));
        if (jM7752k < 0) {
            return 0L;
        }
        return jM7752k;
    }

    /* JADX INFO: renamed from: b */
    public static final l12 m3710b(int i, w73 w73Var, k93 k93Var) {
        Object[] objArr = new Object[0];
        d65 d65Var = l12.f18901H;
        boolean zM6066d = k93Var.m6066d(i) | k93Var.m6064c(0.0f);
        Object objM6051Q = k93Var.m6051Q();
        if (zM6066d || objM6051Q == ti1.f33974a) {
            objM6051Q = new w50(i, (Object) w73Var, (byte) 2);
            k93Var.m6083l0(objM6051Q);
        }
        l12 l12Var = (l12) cp4.m2008O(objArr, d65Var, (w73) objM6051Q, k93Var, 0);
        l12Var.f18902G.setValue(w73Var);
        return l12Var;
    }
}

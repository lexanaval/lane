package p000;

import com.skiy.lane.R;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class zy0 {

    /* JADX INFO: renamed from: a */
    public static final zy0 f44072a = new zy0();

    /* JADX INFO: renamed from: b */
    public static final float f44073b = 640.0f;

    /* JADX INFO: renamed from: c */
    public static final float f44074c = 56.0f;

    /* JADX INFO: renamed from: d */
    public static final float f44075d = 125.0f;

    /* JADX INFO: renamed from: e */
    public static final float f44076e = 125.0f;

    /* JADX INFO: renamed from: a */
    public final void m13155a(ob5 ob5Var, float f, float f2, mt7 mt7Var, long j, k93 k93Var, final int i) {
        final ob5 ob5Var2;
        final float f3;
        final float f4;
        final mt7 mt7Var2;
        final long j2;
        long jM8382c;
        final float f5;
        final float f6;
        mt7 mt7Var3;
        ob5 ob5Var3;
        k93Var.m6067d0(-1364277227);
        int i2 = i | 9654;
        if (k93Var.m6053T(i2 & 1, (i2 & 9363) != 9362)) {
            k93Var.m6058Y();
            if ((i & 1) == 0 || k93Var.m6036B()) {
                float f7 = e72.f7261n;
                float f8 = e72.f7260m;
                mt7 mt7Var4 = ((e15) k93Var.m6078j(h15.f12043a)).f7020c.f24954e;
                jM8382c = pc1.m8382c(e72.f7259l, k93Var);
                f5 = f7;
                f6 = f8;
                mt7Var3 = mt7Var4;
                ob5Var3 = lb5.f19503i;
            } else {
                k93Var.m6056W();
                ob5Var3 = ob5Var;
                f5 = f;
                f6 = f2;
                mt7Var3 = mt7Var;
                jM8382c = j;
            }
            k93Var.m6091q();
            String strM3346n = f95.m3346n(R.string.m3c_bottom_sheet_drag_handle_description, k93Var);
            ob5 ob5VarM7531R = ni0.m7531R(ob5Var3, 0.0f, z88.f43022a, 1);
            boolean zM6070f = k93Var.m6070f(strM3346n);
            Object objM6051Q = k93Var.m6051Q();
            if (zM6070f || objM6051Q == ti1.f33974a) {
                objM6051Q = new C0712t5(strM3346n, (byte) 11);
                k93Var.m6083l0(objM6051Q);
            }
            long j3 = jM8382c;
            to8.m10351a(e38.m2744b(ob5VarM7531R, false, (y73) objM6051Q), mt7Var3, j3, 0L, 0.0f, 0.0f, null, e72.m2831y(-1039573072, new m83() { // from class: xy0
                @Override // p000.m83
                /* JADX INFO: renamed from: o */
                public final Object mo5o(Object obj, Object obj2) {
                    k93 k93Var2 = (k93) obj;
                    int iIntValue = ((Integer) obj2).intValue();
                    if (k93Var2.m6053T(iIntValue & 1, (iIntValue & 3) != 2)) {
                        qz0.m9034a(ob8.m7971o(lb5.f19503i, f5, f6), k93Var2, 0);
                    } else {
                        k93Var2.m6056W();
                    }
                    return dc9.f5870a;
                }
            }, k93Var), k93Var, 12582912, 120);
            mt7Var2 = mt7Var3;
            j2 = j3;
            ob5Var2 = ob5Var3;
            f3 = f5;
            f4 = f6;
        } else {
            k93Var.m6056W();
            ob5Var2 = ob5Var;
            f3 = f;
            f4 = f2;
            mt7Var2 = mt7Var;
            j2 = j;
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new m83(ob5Var2, f3, f4, mt7Var2, j2, i) { // from class: yy0

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ ob5 f42515j;

                /* JADX INFO: renamed from: k */
                public final /* synthetic */ float f42516k;

                /* JADX INFO: renamed from: l */
                public final /* synthetic */ float f42517l;

                /* JADX INFO: renamed from: m */
                public final /* synthetic */ mt7 f42518m;

                /* JADX INFO: renamed from: n */
                public final /* synthetic */ long f42519n;

                @Override // p000.m83
                /* JADX INFO: renamed from: o */
                public final Object mo5o(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM4828F = i15.m4828F(196609);
                    this.f42514i.m13155a(this.f42515j, this.f42516k, this.f42517l, this.f42518m, this.f42519n, (k93) obj, iM4828F);
                    return dc9.f5870a;
                }
            };
        }
    }
}

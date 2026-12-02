package p000;

/* JADX INFO: renamed from: y3 */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0895y3 {

    /* JADX INFO: renamed from: a */
    public static final long f41242a = jo7.m5801h(4286940549L);

    /* JADX INFO: renamed from: a */
    public static final void m12428a(final C0932z3 c0932z3, final w73 w73Var, final w73 w73Var2, final w73 w73Var3, final w73 w73Var4, final float f, ob5 ob5Var, jy7 jy7Var, final w73 w73Var5, k93 k93Var, final int i) {
        int i2;
        Object obj;
        Object obj2;
        final ob5 ob5Var2;
        final jy7 jy7Var2;
        int i3;
        ob5 ob5Var3;
        jy7 jy7Var3;
        c0932z3.getClass();
        w73Var.getClass();
        w73Var2.getClass();
        w73Var3.getClass();
        w73Var4.getClass();
        k93Var.m6067d0(-648162737);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? k93Var.m6070f(c0932z3) : k93Var.m6074h(c0932z3) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= k93Var.m6074h(w73Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            obj = w73Var2;
            i2 |= k93Var.m6074h(obj) ? 256 : 128;
        } else {
            obj = w73Var2;
        }
        if ((i & 3072) == 0) {
            obj2 = w73Var3;
            i2 |= k93Var.m6074h(obj2) ? 2048 : 1024;
        } else {
            obj2 = w73Var3;
        }
        if ((i & 24576) == 0) {
            i2 |= k93Var.m6074h(w73Var4) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= k93Var.m6064c(f) ? 131072 : 65536;
        }
        int i4 = 1572864 | i2;
        if ((12582912 & i) == 0) {
            i4 = 5767168 | i2;
        }
        if ((100663296 & i) == 0) {
            i4 |= k93Var.m6074h(w73Var5) ? 67108864 : 33554432;
        }
        if (k93Var.m6053T(i4 & 1, (38347923 & i4) != 38347922)) {
            k93Var.m6058Y();
            if ((i & 1) == 0 || k93Var.m6036B()) {
                jy7 jy7VarM6740H = ld0.m6740H(k93Var);
                i3 = i4 & (-29360129);
                ob5Var3 = lb5.f19503i;
                jy7Var3 = jy7VarM6740H;
            } else {
                k93Var.m6056W();
                i3 = i4 & (-29360129);
                ob5Var3 = ob5Var;
                jy7Var3 = jy7Var;
            }
            int i5 = i3;
            k93Var.m6091q();
            int i6 = (i5 & 112) | 100859904;
            int i7 = i5 >> 9;
            ob5 ob5Var4 = ob5Var3;
            jy7 jy7Var4 = jy7Var3;
            u68.m10642a(ec4.m2880a((dl8) cj8.f4468f.getValue(), new Object[0], k93Var), w73Var, f, ob5Var4, jy7Var4, "account_settings_compact_title", null, null, e72.m2831y(-580822436, new C0747u3(c0932z3, obj, obj2, w73Var4, w73Var5, (byte) 0), k93Var), k93Var, i6 | (i7 & 896) | (i7 & 7168), 192);
            ob5Var2 = ob5Var4;
            jy7Var2 = jy7Var4;
        } else {
            k93Var.m6056W();
            ob5Var2 = ob5Var;
            jy7Var2 = jy7Var;
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new m83() { // from class: v3
                @Override // p000.m83
                /* JADX INFO: renamed from: o */
                public final Object mo5o(Object obj3, Object obj4) {
                    ((Integer) obj4).getClass();
                    AbstractC0895y3.m12428a(c0932z3, w73Var, w73Var2, w73Var3, w73Var4, f, ob5Var2, jy7Var2, w73Var5, (k93) obj3, i15.m4828F(i | 1));
                    return dc9.f5870a;
                }
            };
        }
    }
}

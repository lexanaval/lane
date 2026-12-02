package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class hc9 {
    /* JADX INFO: renamed from: a */
    public static gc9 m4471a(Object obj) {
        t93 t93Var = (t93) obj;
        gc9 gc9Var = t93Var.unknownFields;
        if (gc9Var != gc9.f10873f) {
            return gc9Var;
        }
        gc9 gc9Var2 = new gc9(0, new int[8], new Object[8], true);
        t93Var.unknownFields = gc9Var2;
        return gc9Var2;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m4472b(int i, ob1 ob1Var, Object obj) throws k24 {
        int i2 = ob1Var.f25131b;
        nb1 nb1Var = (nb1) ob1Var.f25134e;
        int i3 = i2 >>> 3;
        int i4 = i2 & 7;
        if (i4 == 0) {
            ob1Var.m7956z(0);
            ((gc9) obj).m4020c(i3 << 3, Long.valueOf(nb1Var.mo6706s()));
            return true;
        }
        if (i4 == 1) {
            ob1Var.m7956z(1);
            ((gc9) obj).m4020c((i3 << 3) | 1, Long.valueOf(nb1Var.mo6703p()));
            return true;
        }
        if (i4 == 2) {
            ((gc9) obj).m4020c((i3 << 3) | 2, ob1Var.m7938h());
            return true;
        }
        if (i4 != 3) {
            if (i4 == 4) {
                return false;
            }
            if (i4 != 5) {
                throw k24.m5976b();
            }
            ob1Var.m7956z(5);
            ((gc9) obj).m4020c((i3 << 3) | 5, Integer.valueOf(nb1Var.mo6702o()));
            return true;
        }
        gc9 gc9Var = new gc9(0, new int[8], new Object[8], true);
        int i5 = i3 << 3;
        int i6 = i5 | 4;
        int i7 = i + 1;
        if (i7 >= 100) {
            throw new k24("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        while (ob1Var.m7932b() != Integer.MAX_VALUE && m4472b(i7, ob1Var, gc9Var)) {
        }
        if (i6 != ob1Var.f25131b) {
            throw new k24("Protocol message end-group tag did not match expected tag.");
        }
        if (gc9Var.f10878e) {
            gc9Var.f10878e = false;
        }
        ((gc9) obj).m4020c(i5 | 3, gc9Var);
        return true;
    }
}

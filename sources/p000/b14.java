package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class b14 {

    /* JADX INFO: renamed from: a */
    public Object f1949a;

    public b14(Object obj) {
        this.f1949a = obj;
    }

    /* JADX INFO: renamed from: a */
    public final void m820a(a14 a14Var) {
        Object obj = this.f1949a;
        if (obj == null) {
            this.f1949a = a14Var;
            return;
        }
        if (obj instanceof ye5) {
            ((ye5) obj).m12610a(a14Var);
            return;
        }
        if (obj.equals(a14Var)) {
            return;
        }
        ye5 ye5Var = hx7.f13446a;
        ye5 ye5Var2 = new ye5(2);
        ye5Var2.m12620k((a14) obj);
        ye5Var2.m12620k(a14Var);
        this.f1949a = ye5Var2;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x005a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:26:0x005c A[LOOP:0: B:15:0x0027->B:26:0x005c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:33:0x005f A[SYNTHETIC] */
    /* JADX INFO: renamed from: b */
    public final void m821b(a14 a14Var) {
        Object obj = this.f1949a;
        if (z14.m12812k(obj, a14Var)) {
            this.f1949a = null;
            return;
        }
        if (obj instanceof ye5) {
            ye5 ye5Var = (ye5) obj;
            ye5Var.m12621l(a14Var);
            int i = ye5Var.f41746d;
            if (i == 0) {
                this.f1949a = null;
                return;
            }
            if (i == 1) {
                Object[] objArr = ye5Var.f41744b;
                long[] jArr = ye5Var.f41743a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i2 = 0;
                    while (true) {
                        long j = jArr[i2];
                        if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i3 = 8 - ((~(i2 - length)) >>> 31);
                            for (int i4 = 0; i4 < i3; i4++) {
                                if ((255 & j) < 128) {
                                    this.f1949a = objArr[(i2 << 3) + i4];
                                    return;
                                }
                                j >>= 8;
                            }
                            if (i3 == 8) {
                                if (i2 != length) {
                                    i2++;
                                }
                            }
                        } else if (i2 != length) {
                            i2++;
                        }
                    }
                }
                px7.m8571h("The ScatterSet is empty");
            }
        }
    }
}

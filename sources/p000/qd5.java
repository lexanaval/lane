package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class qd5 {

    /* JADX INFO: renamed from: a */
    public final xe5 f28651a;

    public /* synthetic */ qd5(xe5 xe5Var) {
        this.f28651a = xe5Var;
    }

    /* JADX INFO: renamed from: a */
    public static final Object m8698a(xe5 xe5Var) {
        Object objM12116g = xe5Var.m12116g(null);
        if (objM12116g == null) {
            return null;
        }
        if (!(objM12116g instanceof pe5)) {
            xe5Var.m12120k(null);
            return objM12116g;
        }
        pe5 pe5Var = (pe5) objM12116g;
        if (pe5Var.m8401i()) {
            px7.m8571h("List is empty.");
            return null;
        }
        int i = pe5Var.f27194b - 1;
        Object objM8399g = pe5Var.m8399g(i);
        pe5Var.m8404l(i);
        objM8399g.getClass();
        if (pe5Var.m8401i()) {
            xe5Var.m12120k(null);
        }
        if (pe5Var.f27194b == 1) {
            xe5Var.m12122m(null, pe5Var.m8398f());
        }
        return objM8399g;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x005c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:22:0x005e A[LOOP:0: B:9:0x001c->B:22:0x005e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:25:0x0061 A[EDGE_INSN: B:25:0x0061->B:23:0x0061 BREAK  A[LOOP:0: B:9:0x001c->B:22:0x005e], SYNTHETIC] */
    /* JADX INFO: renamed from: b */
    public static final pe5 m8699b(xe5 xe5Var) {
        if (xe5Var.m12118i()) {
            pe5 pe5Var = bp5.f3095b;
            pe5Var.getClass();
            return pe5Var;
        }
        pe5 pe5Var2 = new pe5();
        Object[] objArr = xe5Var.f40202c;
        long[] jArr = xe5Var.f40200a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i = 0;
            while (true) {
                long j = jArr[i];
                if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                    if (i != length) {
                        break;
                        break;
                    }
                    i++;
                } else {
                    int i2 = 8 - ((~(i - length)) >>> 31);
                    for (int i3 = 0; i3 < i2; i3++) {
                        if ((255 & j) < 128) {
                            Object obj = objArr[(i << 3) + i3];
                            if (obj instanceof pe5) {
                                pe5Var2.m8394b((pe5) obj);
                            } else {
                                obj.getClass();
                                pe5Var2.m8393a(obj);
                            }
                        }
                        j >>= 8;
                    }
                    if (i2 != 8) {
                        break;
                    }
                    if (i != length) {
                        break;
                    }
                    i++;
                }
            }
        }
        return pe5Var2;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof qd5) {
            return this.f28651a.equals(((qd5) obj).f28651a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f28651a.hashCode();
    }

    public final String toString() {
        return "MultiValueMap(map=" + this.f28651a + ")";
    }
}

package p000;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class c38 implements o38, Iterable, s64 {

    /* JADX INFO: renamed from: i */
    public final xe5 f3627i;

    /* JADX INFO: renamed from: j */
    public r05 f3628j;

    /* JADX INFO: renamed from: k */
    public boolean f3629k;

    /* JADX INFO: renamed from: l */
    public boolean f3630l;

    public c38() {
        long[] jArr = gx7.f11914a;
        this.f3627i = new xe5();
    }

    @Override // p000.o38
    /* JADX INFO: renamed from: a */
    public final void mo1515a(n38 n38Var, Object obj) {
        boolean z = obj instanceof C0191f2;
        xe5 xe5Var = this.f3627i;
        if (z && xe5Var.m12112c(n38Var)) {
            Object objM12116g = xe5Var.m12116g(n38Var);
            objM12116g.getClass();
            C0191f2 c0191f2 = (C0191f2) objM12116g;
            C0191f2 c0191f3 = (C0191f2) obj;
            String str = c0191f3.f8731a;
            if (str == null) {
                str = c0191f2.f8731a;
            }
            i83 i83Var = c0191f3.f8732b;
            if (i83Var == null) {
                i83Var = c0191f2.f8732b;
            }
            xe5Var.m12122m(n38Var, new C0191f2(str, i83Var));
        } else {
            xe5Var.m12122m(n38Var, obj);
        }
        n38Var.getClass();
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0053 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:15:0x0055 A[LOOP:0: B:5:0x001c->B:15:0x0055, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:18:0x0058 A[EDGE_INSN: B:18:0x0058->B:16:0x0058 BREAK  A[LOOP:0: B:5:0x001c->B:15:0x0055], SYNTHETIC] */
    /* JADX INFO: renamed from: c */
    public final c38 m1516c() {
        c38 c38Var = new c38();
        c38Var.f3629k = this.f3629k;
        c38Var.f3630l = this.f3630l;
        xe5 xe5Var = this.f3627i;
        Object[] objArr = xe5Var.f40201b;
        Object[] objArr2 = xe5Var.f40202c;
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
                            int i4 = (i << 3) + i3;
                            c38Var.f3627i.m12122m(objArr[i4], objArr2[i4]);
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
        return c38Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c38)) {
            return false;
        }
        c38 c38Var = (c38) obj;
        return this.f3627i.equals(c38Var.f3627i) && this.f3629k == c38Var.f3629k && this.f3630l == c38Var.f3630l;
    }

    /* JADX INFO: renamed from: f */
    public final Object m1517f(n38 n38Var) {
        Object objM12116g = this.f3627i.m12116g(n38Var);
        if (objM12116g != null) {
            return objM12116g;
        }
        bf2.m1139i(n38Var, " - consider getOrElse or getOrNull", "Key not present: ");
        return null;
    }

    /* JADX INFO: renamed from: g */
    public final void m1518g(c38 c38Var) {
        xe5 xe5Var = c38Var.f3627i;
        Object[] objArr = xe5Var.f40201b;
        Object[] objArr2 = xe5Var.f40202c;
        long[] jArr = xe5Var.f40200a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i = 0;
        while (true) {
            long j = jArr[i];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i2 = 8 - ((~(i - length)) >>> 31);
                for (int i3 = 0; i3 < i2; i3++) {
                    if ((255 & j) < 128) {
                        int i4 = (i << 3) + i3;
                        Object obj = objArr[i4];
                        Object obj2 = objArr2[i4];
                        n38 n38Var = (n38) obj;
                        xe5 xe5Var2 = this.f3627i;
                        Object objM12116g = xe5Var2.m12116g(n38Var);
                        n38Var.getClass();
                        Object objMo5o = n38Var.f23183b.mo5o(objM12116g, obj2);
                        if (objMo5o != null) {
                            xe5Var2.m12122m(n38Var, objMo5o);
                        }
                    }
                    j >>= 8;
                }
                if (i2 != 8) {
                    return;
                }
            }
            if (i == length) {
                return;
            } else {
                i++;
            }
        }
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f3630l) + wv8.m11683b(this.f3627i.hashCode() * 31, 31, this.f3629k);
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        r05 r05Var = this.f3628j;
        if (r05Var == null) {
            r05Var = new r05(this.f3627i);
            this.f3628j = r05Var;
        }
        return ((zp2) r05Var.entrySet()).iterator();
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0078 A[DONT_INVERT, PHI: r2
  0x0078: PHI (r2v6 java.lang.String) = (r2v5 java.lang.String), (r2v7 java.lang.String) binds: [B:13:0x003f, B:20:0x0076] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:22:0x007a A[LOOP:0: B:12:0x0031->B:22:0x007a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:26:0x007d A[EDGE_INSN: B:26:0x007d->B:23:0x007d BREAK  A[LOOP:0: B:12:0x0031->B:22:0x007a], SYNTHETIC] */
    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        if (this.f3629k) {
            sb.append("mergeDescendants=true");
            str = ", ";
        } else {
            str = "";
        }
        if (this.f3630l) {
            sb.append(str);
            sb.append("isClearingSemantics=true");
            str = ", ";
        }
        xe5 xe5Var = this.f3627i;
        Object[] objArr = xe5Var.f40201b;
        Object[] objArr2 = xe5Var.f40202c;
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
                            int i4 = (i << 3) + i3;
                            Object obj = objArr[i4];
                            Object obj2 = objArr2[i4];
                            sb.append(str);
                            sb.append(((n38) obj).f23182a);
                            sb.append(" : ");
                            sb.append(obj2);
                            str = ", ";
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
        return j15.m5439G(this) + "{ " + ((Object) sb) + " }";
    }
}

package p000;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ge5 {

    /* JADX INFO: renamed from: a */
    public long[] f10966a;

    /* JADX INFO: renamed from: b */
    public int f10967b;

    public ge5(int i) {
        this.f10966a = i == 0 ? su4.f32891a : new long[i];
    }

    /* JADX INFO: renamed from: a */
    public final void m4049a(long j) {
        m4051c(this.f10967b + 1);
        long[] jArr = this.f10966a;
        int i = this.f10967b;
        jArr[i] = j;
        this.f10967b = i + 1;
    }

    /* JADX INFO: renamed from: b */
    public final void m4050b(int i, ge5 ge5Var) {
        int i2;
        ge5Var.getClass();
        if (i < 0 || i > (i2 = this.f10967b)) {
            fr2.m3616o("");
            return;
        }
        int i3 = ge5Var.f10967b;
        if (i3 == 0) {
            return;
        }
        m4051c(i2 + i3);
        long[] jArr = this.f10966a;
        int i4 = this.f10967b;
        if (i != i4) {
            r00.m9115u(jArr, jArr, ge5Var.f10967b + i, i, i4);
        }
        r00.m9115u(ge5Var.f10966a, jArr, i, 0, ge5Var.f10967b);
        this.f10967b += ge5Var.f10967b;
    }

    /* JADX INFO: renamed from: c */
    public final void m4051c(int i) {
        long[] jArr = this.f10966a;
        if (jArr.length < i) {
            this.f10966a = Arrays.copyOf(jArr, Math.max(i, (jArr.length * 3) / 2));
        }
    }

    /* JADX INFO: renamed from: d */
    public final long m4052d(int i) {
        if (i >= 0 && i < this.f10967b) {
            return this.f10966a[i];
        }
        fr2.m3616o("Index must be between 0 and size");
        return 0L;
    }

    /* JADX INFO: renamed from: e */
    public final void m4053e(int i, int i2) {
        int i3;
        if (i < 0 || i > (i3 = this.f10967b) || i2 < 0 || i2 > i3) {
            fr2.m3616o("Index must be between 0 and size");
            return;
        }
        if (i2 < i) {
            fr2.m3618q("The end index must be < start index");
        } else if (i2 != i) {
            if (i2 < i3) {
                long[] jArr = this.f10966a;
                r00.m9115u(jArr, jArr, i, i2, i3);
            }
            this.f10967b -= i2 - i;
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ge5) {
            ge5 ge5Var = (ge5) obj;
            int i = ge5Var.f10967b;
            int i2 = this.f10967b;
            if (i == i2) {
                long[] jArr = this.f10966a;
                long[] jArr2 = ge5Var.f10966a;
                s04 s04VarM7740D = nv4.m7740D(0, i2);
                int i3 = s04VarM7740D.f28185i;
                int i4 = s04VarM7740D.f28186j;
                if (i3 > i4) {
                    return true;
                }
                while (jArr[i3] == jArr2[i3]) {
                    if (i3 == i4) {
                        return true;
                    }
                    i3++;
                }
                return false;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public final void m4054f(int i, long j) {
        if (i < 0 || i >= this.f10967b) {
            fr2.m3616o("Index must be between 0 and size");
            return;
        }
        long[] jArr = this.f10966a;
        long j2 = jArr[i];
        jArr[i] = j;
    }

    public final int hashCode() {
        long[] jArr = this.f10966a;
        int i = this.f10967b;
        int iHashCode = 0;
        for (int i2 = 0; i2 < i; i2++) {
            iHashCode += Long.hashCode(jArr[i2]) * 31;
        }
        return iHashCode;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("[");
        long[] jArr = this.f10966a;
        int i = this.f10967b;
        for (int i2 = 0; i2 < i; i2++) {
            long j = jArr[i2];
            if (i2 == -1) {
                sb.append((CharSequence) "...");
                return sb.toString();
            }
            if (i2 != 0) {
                sb.append((CharSequence) ", ");
            }
            sb.append(j);
        }
        sb.append((CharSequence) "]");
        return sb.toString();
    }

    public /* synthetic */ ge5() {
        this(16);
    }
}

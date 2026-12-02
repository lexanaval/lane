package p000;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class hs3 implements Serializable {

    /* JADX INFO: renamed from: k */
    public static final hs3 f13274k = new hs3(new int[0]);

    /* JADX INFO: renamed from: i */
    public final int[] f13275i;

    /* JADX INFO: renamed from: j */
    public final int f13276j;

    public hs3(int[] iArr) {
        int length = iArr.length;
        this.f13275i = iArr;
        this.f13276j = length;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0012 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:12:0x0014 A[RETURN] */
    /* JADX INFO: renamed from: a */
    public final boolean m4701a(int i) {
        int i2 = 0;
        while (i2 < this.f13276j) {
            if (this.f13275i[i2] == i) {
                if (i2 >= 0) {
                    return true;
                }
                return false;
            }
            i2++;
        }
        i2 = -1;
        if (i2 >= 0) {
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    public final int m4702b(int i) {
        du4.m2556p(i, this.f13276j);
        return this.f13275i[i];
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof hs3) {
            hs3 hs3Var = (hs3) obj;
            int i = hs3Var.f13276j;
            int i2 = this.f13276j;
            if (i2 == i) {
                for (int i3 = 0; i3 < i2; i3++) {
                    if (m4702b(i3) == hs3Var.m4702b(i3)) {
                    }
                }
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i = 1;
        for (int i2 = 0; i2 < this.f13276j; i2++) {
            i = (i * 31) + this.f13275i[i2];
        }
        return i;
    }

    public final String toString() {
        int i = this.f13276j;
        if (i == 0) {
            return "[]";
        }
        StringBuilder sb = new StringBuilder(i * 5);
        sb.append('[');
        int[] iArr = this.f13275i;
        sb.append(iArr[0]);
        for (int i2 = 1; i2 < i; i2++) {
            sb.append(", ");
            sb.append(iArr[i2]);
        }
        sb.append(']');
        return sb.toString();
    }
}

package p000;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class be5 {

    /* JADX INFO: renamed from: a */
    public int[] f2554a;

    /* JADX INFO: renamed from: b */
    public int f2555b;

    public be5(int i) {
        this.f2554a = i == 0 ? w04.f37897a : new int[i];
    }

    /* JADX INFO: renamed from: a */
    public final void m1122a(int i) {
        m1123b(this.f2555b + 1);
        int[] iArr = this.f2554a;
        int i2 = this.f2555b;
        iArr[i2] = i;
        this.f2555b = i2 + 1;
    }

    /* JADX INFO: renamed from: b */
    public final void m1123b(int i) {
        int[] iArr = this.f2554a;
        if (iArr.length < i) {
            this.f2554a = Arrays.copyOf(iArr, Math.max(i, (iArr.length * 3) / 2));
        }
    }

    /* JADX INFO: renamed from: c */
    public final int m1124c(int i) {
        if (i >= 0 && i < this.f2555b) {
            return this.f2554a[i];
        }
        fr2.m3616o("Index must be between 0 and size");
        return 0;
    }

    /* JADX INFO: renamed from: d */
    public final int m1125d() {
        int i = this.f2555b;
        if (i != 0) {
            return this.f2554a[i - 1];
        }
        px7.m8571h("IntList is empty.");
        return 0;
    }

    /* JADX INFO: renamed from: e */
    public final void m1126e(int i) {
        int i2;
        if (i < 0 || i >= (i2 = this.f2555b)) {
            fr2.m3616o("Index must be between 0 and size");
            return;
        }
        int[] iArr = this.f2554a;
        int i3 = iArr[i];
        if (i != i2 - 1) {
            r00.m9107q(i, i + 1, i2, iArr, iArr);
        }
        this.f2555b--;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof be5) {
            be5 be5Var = (be5) obj;
            int i = be5Var.f2555b;
            int i2 = this.f2555b;
            if (i == i2) {
                int[] iArr = this.f2554a;
                int[] iArr2 = be5Var.f2554a;
                s04 s04VarM7740D = nv4.m7740D(0, i2);
                int i3 = s04VarM7740D.f28185i;
                int i4 = s04VarM7740D.f28186j;
                if (i3 > i4) {
                    return true;
                }
                while (iArr[i3] == iArr2[i3]) {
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
    public final void m1127f(int i, int i2) {
        if (i < 0 || i >= this.f2555b) {
            fr2.m3616o("Index must be between 0 and size");
            return;
        }
        int[] iArr = this.f2554a;
        int i3 = iArr[i];
        iArr[i] = i2;
    }

    public final int hashCode() {
        int[] iArr = this.f2554a;
        int i = this.f2555b;
        int iHashCode = 0;
        for (int i2 = 0; i2 < i; i2++) {
            iHashCode += Integer.hashCode(iArr[i2]) * 31;
        }
        return iHashCode;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("[");
        int[] iArr = this.f2554a;
        int i = this.f2555b;
        for (int i2 = 0; i2 < i; i2++) {
            int i3 = iArr[i2];
            if (i2 == -1) {
                sb.append((CharSequence) "...");
                return sb.toString();
            }
            if (i2 != 0) {
                sb.append((CharSequence) ", ");
            }
            sb.append(i3);
        }
        sb.append((CharSequence) "]");
        return sb.toString();
    }

    public /* synthetic */ be5() {
        this(16);
    }
}

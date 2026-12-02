package p000;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class yw8 {

    /* JADX INFO: renamed from: a */
    public final int[] f42477a;

    /* JADX INFO: renamed from: b */
    public final int f42478b;

    /* JADX INFO: renamed from: c */
    public final int f42479c;

    /* JADX INFO: renamed from: d */
    public final float f42480d;

    public yw8(int[] iArr, int i, int i2, float f) {
        this.f42477a = iArr;
        this.f42478b = i;
        this.f42479c = i2;
        this.f42480d = f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yw8)) {
            return false;
        }
        yw8 yw8Var = (yw8) obj;
        return this.f42477a.equals(yw8Var.f42477a) && this.f42478b == yw8Var.f42478b && this.f42479c == yw8Var.f42479c && Float.compare(this.f42480d, yw8Var.f42480d) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f42480d) + tc5.m10160c(this.f42479c, tc5.m10160c(this.f42478b, Arrays.hashCode(this.f42477a) * 31, 31), 31);
    }

    public final String toString() {
        return "TextMask(argb=" + Arrays.toString(this.f42477a) + ", width=" + this.f42478b + ", height=" + this.f42479c + ", logicalScale=" + this.f42480d + ")";
    }
}

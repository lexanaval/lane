package p000;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class tl7 {

    /* JADX INFO: renamed from: a */
    public final long f34350a;

    /* JADX INFO: renamed from: b */
    public final long f34351b;

    /* JADX INFO: renamed from: c */
    public final long f34352c;

    /* JADX INFO: renamed from: d */
    public final long f34353d;

    /* JADX INFO: renamed from: e */
    public final long f34354e;

    /* JADX INFO: renamed from: f */
    public final float[] f34355f;

    /* JADX INFO: renamed from: g */
    public final kh0 f34356g;

    public tl7(long j, long j2, long j3, long j4, long j5, float[] fArr, kh0 kh0Var) {
        this.f34350a = j;
        this.f34351b = j2;
        this.f34352c = j3;
        this.f34353d = j4;
        this.f34354e = j5;
        this.f34355f = fArr;
        this.f34356g = kh0Var;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0049  */
    public final boolean equals(Object obj) {
        boolean zEquals;
        if (this == obj) {
            return true;
        }
        if (obj != null && tl7.class == obj.getClass()) {
            tl7 tl7Var = (tl7) obj;
            if (this.f34350a == tl7Var.f34350a && this.f34351b == tl7Var.f34351b && this.f34354e == tl7Var.f34354e && p04.m8246b(this.f34352c, tl7Var.f34352c) && p04.m8246b(this.f34353d, tl7Var.f34353d)) {
                float[] fArr = tl7Var.f34355f;
                float[] fArr2 = this.f34355f;
                if (fArr2 == null) {
                    if (fArr == null) {
                        zEquals = true;
                    } else {
                        zEquals = false;
                    }
                } else if (fArr == null) {
                    zEquals = false;
                } else {
                    zEquals = fArr2.equals(fArr);
                }
                return zEquals && this.f34356g == tl7Var.f34356g;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iM10161d = tc5.m10161d(tc5.m10161d(tc5.m10161d(tc5.m10161d(Long.hashCode(this.f34350a) * 31, 31, this.f34351b), 31, this.f34354e), 31, this.f34352c), 31, this.f34353d);
        float[] fArr = this.f34355f;
        return this.f34356g.hashCode() + ((iM10161d + (fArr != null ? Arrays.hashCode(fArr) : 0)) * 31);
    }
}

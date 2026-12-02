package p000;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class a04 implements Comparable, Serializable {

    /* JADX INFO: renamed from: k */
    public static final a04 f11k = new a04(-31557014167219200L, 0);

    /* JADX INFO: renamed from: l */
    public static final a04 f12l = new a04(31556889864403199L, 999999999);

    /* JADX INFO: renamed from: i */
    public final long f13i;

    /* JADX INFO: renamed from: j */
    public final int f14j;

    public a04(long j, int i) {
        this.f13i = j;
        this.f14j = i;
        if (-31557014167219200L > j || j >= 31556889864403200L) {
            fr2.m3618q("Instant exceeds minimum or maximum instant");
            throw null;
        }
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final int compareTo(a04 a04Var) {
        a04Var.getClass();
        int iM12821u = z14.m12821u(this.f13i, a04Var.f13i);
        return iM12821u != 0 ? iM12821u : z14.m12820t(this.f14j, a04Var.f14j);
    }

    /* JADX INFO: renamed from: b */
    public final long m11b(a04 a04Var) {
        a04Var.getClass();
        C0769up c0769up = re2.f30351j;
        return re2.m9263i(C0823w5.m11360W(this.f13i - a04Var.f13i, ve2.SECONDS), C0823w5.m11359V(this.f14j - a04Var.f14j, ve2.NANOSECONDS));
    }

    /* JADX INFO: renamed from: c */
    public final long m12c() {
        long j = this.f13i;
        int i = this.f14j;
        long j2 = 1000;
        if (j >= 0) {
            if (j != 1) {
                if (j != 0) {
                    long j3 = j * 1000;
                    if (j3 / 1000 != j) {
                        return Long.MAX_VALUE;
                    }
                    j2 = j3;
                } else {
                    j2 = 0;
                }
            }
            long j4 = i / 1000000;
            long j5 = j2 + j4;
            if ((j2 ^ j5) >= 0 || (j2 ^ j4) < 0) {
                return j5;
            }
            return Long.MAX_VALUE;
        }
        long j6 = j + 1;
        if (j6 != 1) {
            if (j6 != 0) {
                long j7 = j6 * 1000;
                if (j7 / 1000 != j6) {
                    return Long.MIN_VALUE;
                }
                j2 = j7;
            } else {
                j2 = 0;
            }
        }
        long j8 = (i / 1000000) - 1000;
        long j9 = j2 + j8;
        if ((j2 ^ j9) >= 0 || (j2 ^ j8) < 0) {
            return j9;
        }
        return Long.MIN_VALUE;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a04)) {
            return false;
        }
        a04 a04Var = (a04) obj;
        return this.f13i == a04Var.f13i && this.f14j == a04Var.f14j;
    }

    public final int hashCode() {
        return (this.f14j * 51) + Long.hashCode(this.f13i);
    }

    public final String toString() {
        long j;
        int[] iArr;
        StringBuilder sb = new StringBuilder();
        long j2 = this.f13i;
        long j3 = j2 / 86400;
        if ((j2 ^ 86400) < 0 && j3 * 86400 != j2) {
            j3--;
        }
        long j4 = j2 % 86400;
        int i = (int) (j4 + ((((j4 ^ 86400) & ((-j4) | j4)) >> 63) & 86400));
        long j5 = 719468 + j3;
        if (j5 < 0) {
            long j6 = ((j3 + 719469) / 146097) - 1;
            j = j6 * 400;
            j5 += (-j6) * 146097;
        } else {
            j = 0;
        }
        long j7 = ((400 * j5) + 591) / 146097;
        long j8 = j5 - ((j7 / 400) + (((j7 / 4) + (365 * j7)) - (j7 / 100)));
        if (j8 < 0) {
            j7--;
            j8 = j5 - ((j7 / 400) + (((j7 / 4) + (365 * j7)) - (j7 / 100)));
        }
        int i2 = (int) j8;
        int i3 = ((i2 * 5) + 2) / 153;
        int i4 = ((i3 + 2) % 12) + 1;
        int i5 = (i2 - (((i3 * 306) + 5) / 10)) + 1;
        int i6 = (int) (j7 + j + ((long) (i3 / 10)));
        int i7 = i / 3600;
        int i8 = i - (i7 * 3600);
        int i9 = i8 / 60;
        int i10 = i8 - (i9 * 60);
        int i11 = 0;
        if (Math.abs(i6) < 1000) {
            StringBuilder sb2 = new StringBuilder();
            if (i6 >= 0) {
                sb2.append(i6 + 10000);
                sb2.deleteCharAt(0).getClass();
            } else {
                sb2.append(i6 - 10000);
                sb2.deleteCharAt(1).getClass();
            }
            sb.append((CharSequence) sb2);
        } else {
            if (i6 >= 10000) {
                sb.append('+');
            }
            sb.append(i6);
        }
        sb.append('-');
        ds7.m2459A(sb, sb, i4);
        sb.append('-');
        ds7.m2459A(sb, sb, i5);
        sb.append('T');
        ds7.m2459A(sb, sb, i7);
        sb.append(':');
        ds7.m2459A(sb, sb, i9);
        sb.append(':');
        ds7.m2459A(sb, sb, i10);
        int i12 = this.f14j;
        if (i12 != 0) {
            sb.append('.');
            while (true) {
                iArr = ds7.f6625g;
                int i13 = i11 + 1;
                if (i12 % iArr[i13] != 0) {
                    break;
                }
                i11 = i13;
            }
            int i14 = i11 - (i11 % 3);
            String strValueOf = String.valueOf((i12 / iArr[i14]) + iArr[9 - i14]);
            strValueOf.getClass();
            sb.append(strValueOf.substring(1));
        }
        sb.append('Z');
        return sb.toString();
    }
}

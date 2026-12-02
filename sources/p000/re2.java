package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class re2 implements Comparable {

    /* JADX INFO: renamed from: j */
    public static final C0769up f30351j = new C0769up((byte) 12);

    /* JADX INFO: renamed from: k */
    public static final long f30352k = C0823w5.m11381r(4611686018427387903L);

    /* JADX INFO: renamed from: l */
    public static final long f30353l = C0823w5.m11381r(-4611686018427387903L);

    /* JADX INFO: renamed from: m */
    public static final long f30354m = 9223372036854759646L;

    /* JADX INFO: renamed from: i */
    public final long f30355i;

    public /* synthetic */ re2(long j) {
        this.f30355i = j;
    }

    /* JADX INFO: renamed from: a */
    public static final long m9255a(long j, long j2) {
        long j3 = j2 / 1000000;
        long jM11372g = C0823w5.m11372g(j, j3);
        if (-4611686018426L > jM11372g || jM11372g >= 4611686018427L) {
            return C0823w5.m11381r(jM11372g);
        }
        return C0823w5.m11382s((jM11372g * 1000000) + (j2 - (j3 * 1000000)));
    }

    /* JADX INFO: renamed from: b */
    public static final void m9256b(StringBuilder sb, int i, int i2, int i3, String str, boolean z) {
        sb.append(i);
        if (i2 != 0) {
            sb.append('.');
            String strM7659u0 = nl8.m7659u0(i3, String.valueOf(i2));
            int i4 = -1;
            int length = strM7659u0.length() - 1;
            if (length >= 0) {
                while (true) {
                    int i5 = length - 1;
                    if (strM7659u0.charAt(length) == '0') {
                        if (i5 < 0) {
                            break;
                        } else {
                            length = i5;
                        }
                    } else {
                        i4 = length;
                        break;
                    }
                }
            }
            int i6 = i4 + 1;
            if (z || i6 >= 3) {
                sb.append((CharSequence) strM7659u0, 0, ((i4 + 3) / 3) * 3);
            } else {
                sb.append((CharSequence) strM7659u0, 0, i6);
            }
        }
        sb.append(str);
    }

    /* JADX INFO: renamed from: c */
    public static int m9257c(long j, long j2) {
        long j3 = j ^ j2;
        if (j3 < 0 || (((int) j3) & 1) == 0) {
            return z14.m12821u(j, j2);
        }
        int i = (((int) j) & 1) - (((int) j2) & 1);
        return m9261g(j) ? -i : i;
    }

    /* JADX INFO: renamed from: d */
    public static final long m9258d(long j) {
        return ((((int) j) & 1) != 1 || m9260f(j)) ? m9264j(j, ve2.MILLISECONDS) : j >> 1;
    }

    /* JADX INFO: renamed from: e */
    public static final int m9259e(long j) {
        if (m9260f(j)) {
            return 0;
        }
        int i = ((int) j) & 1;
        long j2 = j >> 1;
        return (int) (i == 1 ? (j2 % 1000) * 1000000 : j2 % 1000000000);
    }

    /* JADX INFO: renamed from: f */
    public static final boolean m9260f(long j) {
        return j == f30352k || j == f30353l;
    }

    /* JADX INFO: renamed from: g */
    public static final boolean m9261g(long j) {
        return j < 0;
    }

    /* JADX INFO: renamed from: h */
    public static final boolean m9262h(long j) {
        return j > 0;
    }

    /* JADX INFO: renamed from: i */
    public static final long m9263i(long j, long j2) {
        int i = ((int) j) & 1;
        if (i != (((int) j2) & 1)) {
            return i == 1 ? m9255a(j >> 1, j2 >> 1) : m9255a(j2 >> 1, j >> 1);
        }
        long j3 = j >> 1;
        long j4 = j2 >> 1;
        if (i == 0) {
            long j5 = j3 + j4;
            return (-4611686018426999999L > j5 || j5 >= 4611686018427000000L) ? C0823w5.m11381r(j5 / 1000000) : C0823w5.m11382s(j5);
        }
        long jM11372g = C0823w5.m11372g(j3, j4);
        if (jM11372g == 9223372036854759646L) {
            fr2.m3618q("Summing infinite durations of different signs yields an undefined result.");
            return 0L;
        }
        if (jM11372g == 4611686018427387903L || jM11372g == -4611686018427387903L) {
            return C0823w5.m11381r(jM11372g);
        }
        return (-4611686018426L > jM11372g || jM11372g >= 4611686018427L) ? C0823w5.m11381r(nv4.m7754m(jM11372g, -4611686018427387903L, 4611686018427387903L)) : C0823w5.m11382s(jM11372g * 1000000);
    }

    /* JADX INFO: renamed from: j */
    public static final long m9264j(long j, ve2 ve2Var) {
        if (j == f30352k) {
            return Long.MAX_VALUE;
        }
        if (j == f30353l) {
            return Long.MIN_VALUE;
        }
        return ve2Var.f36965i.convert(j >> 1, ((((int) j) & 1) == 0 ? ve2.NANOSECONDS : ve2.MILLISECONDS).f36965i);
    }

    /* JADX INFO: renamed from: k */
    public static final long m9265k(long j) {
        long j2 = ((-(j >> 1)) << 1) + ((long) (((int) j) & 1));
        int i = te2.f33801a;
        return j2;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return m9257c(this.f30355i, ((re2) obj).f30355i);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof re2) {
            return this.f30355i == ((re2) obj).f30355i;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f30355i);
    }

    public final String toString() {
        long jM9265k = this.f30355i;
        if (jM9265k == 0) {
            return "0s";
        }
        if (jM9265k == f30352k) {
            return "Infinity";
        }
        if (jM9265k == f30353l) {
            return "-Infinity";
        }
        boolean zM9261g = m9261g(jM9265k);
        StringBuilder sb = new StringBuilder();
        if (zM9261g) {
            sb.append('-');
        }
        if (m9261g(jM9265k)) {
            jM9265k = m9265k(jM9265k);
        }
        long jM9264j = m9264j(jM9265k, ve2.DAYS);
        int i = 0;
        int iM9264j = m9260f(jM9265k) ? 0 : (int) (m9264j(jM9265k, ve2.HOURS) % 24);
        int iM9264j2 = m9260f(jM9265k) ? 0 : (int) (m9264j(jM9265k, ve2.MINUTES) % 60);
        int iM9264j3 = m9260f(jM9265k) ? 0 : (int) (m9264j(jM9265k, ve2.SECONDS) % 60);
        int iM9259e = m9259e(jM9265k);
        boolean z = jM9264j != 0;
        boolean z2 = iM9264j != 0;
        boolean z3 = iM9264j2 != 0;
        boolean z4 = (iM9264j3 == 0 && iM9259e == 0) ? false : true;
        if (z) {
            sb.append(jM9264j);
            sb.append('d');
            i = 1;
        }
        if (z2 || (z && (z3 || z4))) {
            int i2 = i + 1;
            if (i > 0) {
                sb.append(' ');
            }
            sb.append(iM9264j);
            sb.append('h');
            i = i2;
        }
        if (z3 || (z4 && (z2 || z))) {
            int i3 = i + 1;
            if (i > 0) {
                sb.append(' ');
            }
            sb.append(iM9264j2);
            sb.append('m');
            i = i3;
        }
        if (z4) {
            int i4 = i + 1;
            if (i > 0) {
                sb.append(' ');
            }
            if (iM9264j3 != 0 || z || z2 || z3) {
                m9256b(sb, iM9264j3, iM9259e, 9, "s", false);
            } else if (iM9259e >= 1000000) {
                m9256b(sb, iM9259e / 1000000, iM9259e % 1000000, 6, "ms", false);
            } else if (iM9259e >= 1000) {
                m9256b(sb, iM9259e / 1000, iM9259e % 1000, 3, "us", false);
            } else {
                sb.append(iM9259e);
                sb.append("ns");
            }
            i = i4;
        }
        if (zM9261g && i > 1) {
            sb.insert(1, '(').append(')');
        }
        return sb.toString();
    }
}

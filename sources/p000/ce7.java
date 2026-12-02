package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ce7 {

    /* JADX INFO: renamed from: i */
    public static final be7 f4135i = new be7();

    /* JADX INFO: renamed from: j */
    public static final AbstractC0374k1 f4136j;

    static {
        Integer num = i34.f13687a;
        f4136j = (num == null || num.intValue() >= 34) ? new k56() : new bt2();
    }

    /* JADX INFO: renamed from: a */
    public int mo1686a(int i) {
        return f4136j.mo1686a(i);
    }

    /* JADX INFO: renamed from: b */
    public float mo1128b() {
        return mo1686a(24) / 1.6777216E7f;
    }

    /* JADX INFO: renamed from: c */
    public int mo1687c() {
        return f4136j.mo1687c();
    }

    /* JADX INFO: renamed from: d */
    public int mo1129d(int i) {
        return mo1130e(i);
    }

    /* JADX INFO: renamed from: e */
    public int mo1130e(int i) {
        int iMo1687c;
        int i2;
        if (i <= 0) {
            fr2.m3611j(bv4.m1342j(0, Integer.valueOf(i)));
            return 0;
        }
        if (i > 0 || i == Integer.MIN_VALUE) {
            if (((-i) & i) == i) {
                return mo1686a(31 - Integer.numberOfLeadingZeros(i));
            }
            do {
                iMo1687c = mo1687c() >>> 1;
                i2 = iMo1687c % i;
            } while ((i - 1) + (iMo1687c - i2) < 0);
            return i2;
        }
        while (true) {
            int iMo1687c2 = mo1687c();
            if (iMo1687c2 >= 0 && iMo1687c2 < i) {
                return iMo1687c2;
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public long mo1131f() {
        return (((long) mo1687c()) << 32) + ((long) mo1687c());
    }

    /* JADX INFO: renamed from: g */
    public long mo1132g(long j, long j2) {
        long jMo1131f;
        long j3;
        long jMo1687c;
        int iMo1687c;
        if (j2 <= j) {
            fr2.m3611j(bv4.m1342j(Long.valueOf(j), Long.valueOf(j2)));
            return 0L;
        }
        long j4 = j2 - j;
        if (j4 > 0) {
            if (((-j4) & j4) == j4) {
                int i = (int) j4;
                int i2 = (int) (j4 >>> 32);
                if (i != 0) {
                    iMo1687c = mo1686a(31 - Integer.numberOfLeadingZeros(i));
                } else if (i2 == 1) {
                    iMo1687c = mo1687c();
                } else {
                    jMo1687c = (((long) mo1687c()) & 4294967295L) + (((long) mo1686a(31 - Integer.numberOfLeadingZeros(i2))) << 32);
                }
                jMo1687c = ((long) iMo1687c) & 4294967295L;
            } else {
                do {
                    jMo1131f = mo1131f() >>> 1;
                    j3 = jMo1131f % j4;
                } while ((j4 - 1) + (jMo1131f - j3) < 0);
                jMo1687c = j3;
            }
            return j + jMo1687c;
        }
        while (true) {
            long jMo1131f2 = mo1131f();
            if (j <= jMo1131f2 && jMo1131f2 < j2) {
                return jMo1131f2;
            }
        }
    }

    /* JADX INFO: renamed from: h */
    public long mo1133h() {
        return mo1132g(0L, 1000L);
    }
}

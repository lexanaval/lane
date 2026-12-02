package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class jd5 {

    /* JADX INFO: renamed from: a */
    public static final long f16074a = qu4.m8959o(14);

    /* JADX INFO: renamed from: a */
    public static final long m5646a(long j, long j2) {
        if (!rx8.m9447d(j2)) {
            fr2.m3618q(ml1.m7224l("The multiplier must be in em, but was ", rx8.m9448e(j2), "."));
            return 0L;
        }
        if (rx8.m9447d(j)) {
            fr2.m3619r(ml1.m7224l("Cannot convert Em to Px when style.fontSize is Em (", rx8.m9448e(j2), "). Please declare the style.fontSize with Sp units instead."));
            return 0L;
        }
        long j3 = j & 1095216660480L;
        if (j3 != 0) {
            float fM9446c = rx8.m9446c(j2);
            qu4.m8951g(j);
            return qu4.m8963s(rx8.m9446c(j) * fM9446c, j3);
        }
        float fM9446c2 = rx8.m9446c(j2);
        long j4 = f16074a;
        qu4.m8951g(j4);
        return qu4.m8963s(rx8.m9446c(j4) * fM9446c2, 1095216660480L & j4);
    }
}

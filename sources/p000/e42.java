package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public interface e42 {
    /* JADX INFO: renamed from: G */
    default float mo848G(long j) {
        if (!sx8.m9962a(rx8.m9445b(j), 4294967296L)) {
            uy3.m10833b("Only Sp can convert to Px");
        }
        float[] fArr = h13.f12040a;
        if (mo188k0() < 1.03f) {
            return mo188k0() * rx8.m9446c(j);
        }
        g13 g13VarM4353a = h13.m4353a(mo188k0());
        if (g13VarM4353a != null) {
            return g13VarM4353a.mo3898b(rx8.m9446c(j));
        }
        return mo188k0() * rx8.m9446c(j);
    }

    /* JADX INFO: renamed from: H0 */
    default int mo849H0(float f) {
        float fMo859r0 = mo859r0(f);
        if (Float.isInfinite(fMo859r0)) {
            return Integer.MAX_VALUE;
        }
        return Math.round(fMo859r0);
    }

    /* JADX INFO: renamed from: P0 */
    default long mo850P0(long j) {
        if (j == 9205357640488583168L) {
            return 9205357640488583168L;
        }
        float fMo859r0 = mo859r0(jb2.m5558b(j));
        float fMo859r1 = mo859r0(jb2.m5557a(j));
        return (((long) Float.floatToRawIntBits(fMo859r0)) << 32) | (((long) Float.floatToRawIntBits(fMo859r1)) & 4294967295L);
    }

    /* JADX INFO: renamed from: S0 */
    default float mo851S0(long j) {
        if (!sx8.m9962a(rx8.m9445b(j), 4294967296L)) {
            uy3.m10833b("Only Sp can convert to Px");
        }
        return mo859r0(mo848G(j));
    }

    /* JADX INFO: renamed from: U */
    default long mo852U(float f) {
        return mo860v(mo858e0(f));
    }

    /* JADX INFO: renamed from: b */
    float mo184b();

    /* JADX INFO: renamed from: b0 */
    default float mo854b0(int i) {
        return i / mo184b();
    }

    /* JADX INFO: renamed from: e0 */
    default float mo858e0(float f) {
        return f / mo184b();
    }

    /* JADX INFO: renamed from: k0 */
    float mo188k0();

    /* JADX INFO: renamed from: r0 */
    default float mo859r0(float f) {
        return mo184b() * f;
    }

    /* JADX INFO: renamed from: v */
    default long mo860v(float f) {
        float[] fArr = h13.f12040a;
        if (mo188k0() < 1.03f) {
            return qu4.m8963s(f / mo188k0(), 4294967296L);
        }
        g13 g13VarM4353a = h13.m4353a(mo188k0());
        return qu4.m8963s(g13VarM4353a != null ? g13VarM4353a.mo3897a(f) : f / mo188k0(), 4294967296L);
    }

    /* JADX INFO: renamed from: w */
    default long mo861w(long j) {
        if (j != 9205357640488583168L) {
            return AbstractC0021ak.m336e(mo858e0(Float.intBitsToFloat((int) (j >> 32))), mo858e0(Float.intBitsToFloat((int) (j & 4294967295L))));
        }
        return 9205357640488583168L;
    }

    /* JADX INFO: renamed from: z0 */
    default int mo862z0(long j) {
        return Math.round(mo851S0(j));
    }
}

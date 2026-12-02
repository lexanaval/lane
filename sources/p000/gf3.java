package p000;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class gf3 {

    /* JADX INFO: renamed from: a */
    public long f11006a;

    /* JADX INFO: renamed from: b */
    public Object f11007b;

    public gf3(w73 w73Var) {
        w73Var.getClass();
        this.f11007b = w73Var;
    }

    /* JADX INFO: renamed from: a */
    public static long m4070a(gf3 gf3Var, long j, float f) {
        long jM7695g = nq5.m7695g(gf3Var.f11006a, j);
        gf3Var.f11006a = jM7695g;
        float fM7692d = ((bv5) gf3Var.f11007b) == null ? nq5.m7692d(jM7695g) : Math.abs(gf3Var.m4071b(jM7695g));
        if (fM7692d <= 0.0f || fM7692d < f) {
            return 9205357640488583168L;
        }
        bv5 bv5Var = (bv5) gf3Var.f11007b;
        long j2 = gf3Var.f11006a;
        if (bv5Var == null) {
            return nq5.m7694f(gf3Var.f11006a, nq5.m7696h(f, nq5.m7690b(nq5.m7692d(j2), j2)));
        }
        float fM4071b = gf3Var.m4071b(j2) - (Math.signum(gf3Var.m4071b(gf3Var.f11006a)) * f);
        long j3 = gf3Var.f11006a;
        bv5 bv5Var2 = (bv5) gf3Var.f11007b;
        bv5 bv5Var3 = bv5.f3295j;
        float fIntBitsToFloat = Float.intBitsToFloat((int) (bv5Var2 == bv5Var3 ? j3 & 4294967295L : j3 >> 32));
        if (((bv5) gf3Var.f11007b) == bv5Var3) {
            return (((long) Float.floatToRawIntBits(fM4071b)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat)) & 4294967295L);
        }
        return (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(fM4071b)) & 4294967295L);
    }

    /* JADX INFO: renamed from: b */
    public final float m4071b(long j) {
        return Float.intBitsToFloat((int) (((bv5) this.f11007b) == bv5.f3295j ? j >> 32 : j & 4294967295L));
    }

    /* JADX INFO: renamed from: c */
    public final af3 m4072c() {
        ArrayList arrayList = new ArrayList(20);
        while (true) {
            String strM10710w = ((ue7) this.f11007b).m10710w(this.f11006a);
            this.f11006a -= (long) strM10710w.length();
            if (strM10710w.length() == 0) {
                return new af3((String[]) arrayList.toArray(new String[0]));
            }
            int iM7651m0 = nl8.m7651m0(strM10710w, ':', 1, 4);
            if (iM7651m0 != -1) {
                String strSubstring = strM10710w.substring(0, iM7651m0);
                String strSubstring2 = strM10710w.substring(iM7651m0 + 1);
                arrayList.add(strSubstring);
                arrayList.add(nl8.m7639L0(strSubstring2).toString());
            } else if (strM10710w.charAt(0) == ':') {
                String strSubstring3 = strM10710w.substring(1);
                arrayList.add("");
                arrayList.add(nl8.m7639L0(strSubstring3).toString());
            } else {
                arrayList.add("");
                arrayList.add(nl8.m7639L0(strM10710w).toString());
            }
        }
    }

    public gf3(bv5 bv5Var) {
        this(0L, bv5Var);
    }

    public gf3(long j, bv5 bv5Var) {
        this.f11007b = bv5Var;
        this.f11006a = j;
    }
}

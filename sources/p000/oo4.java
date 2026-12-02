package p000;

import android.graphics.Shader;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class oo4 extends d78 implements q14 {

    /* JADX INFO: renamed from: d */
    public final List f25993d;

    /* JADX INFO: renamed from: e */
    public final ArrayList f25994e;

    /* JADX INFO: renamed from: f */
    public final long f25995f;

    /* JADX INFO: renamed from: g */
    public final long f25996g;

    /* JADX INFO: renamed from: h */
    public final int f25997h;

    public oo4(List list, ArrayList arrayList, long j, long j2, int i) {
        this.f25993d = list;
        this.f25994e = arrayList;
        this.f25995f = j;
        this.f25996g = j2;
        this.f25997h = i;
    }

    @Override // p000.q14
    /* JADX INFO: renamed from: b */
    public final Object mo4656b(float f, Object obj) {
        oo4 oo4Var = this;
        Object te8Var = obj == null ? new te8(bc1.f2454h) : obj;
        boolean z = te8Var instanceof te8;
        ArrayList arrayList = oo4Var.f25994e;
        List list = oo4Var.f25993d;
        if (z) {
            ArrayList arrayList2 = new ArrayList(list.size());
            int size = list.size();
            for (int i = 0; i < size; i++) {
                long j = ((bc1) list.get(i)).f2457a;
                arrayList2.add(new bc1(((te8) te8Var).f33868a));
            }
            te8Var = new oo4(arrayList2, arrayList, oo4Var.f25995f, oo4Var.f25996g, oo4Var.f25997h);
        }
        if (!(te8Var instanceof oo4)) {
            return null;
        }
        oo4 oo4Var2 = (oo4) te8Var;
        ArrayList arrayListM5466v = j15.m5466v(list, oo4Var2.f25993d, f);
        ArrayList arrayListM5467w = j15.m5467w(arrayList, oo4Var2.f25994e, f);
        long jM5468x = j15.m5468x(oo4Var.f25995f, oo4Var2.f25995f, f);
        long jM5468x2 = j15.m5468x(oo4Var.f25996g, oo4Var2.f25996g, f);
        if (f >= 0.5f) {
            oo4Var = oo4Var2;
        }
        return new oo4(arrayListM5466v, arrayListM5467w, jM5468x, jM5468x2, oo4Var.f25997h);
    }

    @Override // p000.d78
    /* JADX INFO: renamed from: c */
    public final Shader mo321c(long j) {
        long j2 = this.f25995f;
        int i = (int) (j2 >> 32);
        if (Float.intBitsToFloat(i) == Float.POSITIVE_INFINITY) {
            i = (int) (j >> 32);
        }
        float fIntBitsToFloat = Float.intBitsToFloat(i);
        int i2 = (int) (j2 & 4294967295L);
        if (Float.intBitsToFloat(i2) == Float.POSITIVE_INFINITY) {
            i2 = (int) (j & 4294967295L);
        }
        float fIntBitsToFloat2 = Float.intBitsToFloat(i2);
        long j3 = this.f25996g;
        int i3 = (int) (j3 >> 32);
        if (Float.intBitsToFloat(i3) == Float.POSITIVE_INFINITY) {
            i3 = (int) (j >> 32);
        }
        float fIntBitsToFloat3 = Float.intBitsToFloat(i3);
        int i4 = (int) (j3 & 4294967295L);
        if (Float.intBitsToFloat(i4) == Float.POSITIVE_INFINITY) {
            i4 = (int) (j & 4294967295L);
        }
        float fIntBitsToFloat4 = Float.intBitsToFloat(i4);
        return o99.m7855a((((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) & 4294967295L), (((long) Float.floatToRawIntBits(fIntBitsToFloat3)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat4)) & 4294967295L), this.f25993d, this.f25994e, this.f25997h);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof oo4)) {
            return false;
        }
        oo4 oo4Var = (oo4) obj;
        return z14.m12812k(this.f25993d, oo4Var.f25993d) && z14.m12812k(this.f25994e, oo4Var.f25994e) && nq5.m7691c(this.f25995f, oo4Var.f25995f) && nq5.m7691c(this.f25996g, oo4Var.f25996g) && this.f25997h == oo4Var.f25997h;
    }

    public final int hashCode() {
        int iHashCode = this.f25993d.hashCode() * 31;
        ArrayList arrayList = this.f25994e;
        return Integer.hashCode(this.f25997h) + tc5.m10161d(tc5.m10161d((iHashCode + (arrayList != null ? arrayList.hashCode() : 0)) * 31, 31, this.f25995f), 31, this.f25996g);
    }

    public final String toString() {
        long j = this.f25995f;
        String strM7224l = ((((j & 9187343241974906880L) ^ 9187343241974906880L) - 4294967297L) & (-9223372034707292160L)) == 0 ? ml1.m7224l("start=", nq5.m7697i(j), ", ") : "";
        long j2 = this.f25996g;
        String strM7224l2 = ((((j2 & 9187343241974906880L) ^ 9187343241974906880L) - 4294967297L) & (-9223372034707292160L)) == 0 ? ml1.m7224l("end=", nq5.m7697i(j2), ", ") : "";
        String strM1408v = bz4.m1408v(this.f25997h);
        StringBuilder sb = new StringBuilder("LinearGradient(colors=");
        sb.append(this.f25993d);
        sb.append(", stops=");
        sb.append(this.f25994e);
        sb.append(", ");
        ml1.m7235w(sb, strM7224l, strM7224l2, "tileMode=", strM1408v);
        sb.append(")");
        return sb.toString();
    }
}

package p000;

import android.graphics.Shader;
import android.graphics.SweepGradient;
import android.os.Build;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class hp8 extends d78 implements q14 {

    /* JADX INFO: renamed from: d */
    public final long f13182d;

    /* JADX INFO: renamed from: e */
    public final ArrayList f13183e;

    /* JADX INFO: renamed from: f */
    public final ArrayList f13184f;

    public hp8(long j, ArrayList arrayList, ArrayList arrayList2) {
        this.f13182d = j;
        this.f13183e = arrayList;
        this.f13184f = arrayList2;
    }

    @Override // p000.q14
    /* JADX INFO: renamed from: b */
    public final Object mo4656b(float f, Object obj) {
        if (obj == null) {
            obj = new te8(bc1.f2454h);
        }
        boolean z = obj instanceof te8;
        ArrayList arrayList = this.f13184f;
        ArrayList arrayList2 = this.f13183e;
        long j = this.f13182d;
        if (z) {
            ArrayList arrayList3 = new ArrayList(arrayList2.size());
            int size = arrayList2.size();
            for (int i = 0; i < size; i++) {
                long j2 = ((bc1) arrayList2.get(i)).f2457a;
                arrayList3.add(new bc1(((te8) obj).f33868a));
            }
            obj = new hp8(j, arrayList3, arrayList);
        }
        if (!(obj instanceof hp8)) {
            return null;
        }
        hp8 hp8Var = (hp8) obj;
        return new hp8(k15.m5958o(j, hp8Var.f13182d, f), j15.m5466v(arrayList2, hp8Var.f13183e, f), j15.m5467w(arrayList, hp8Var.f13184f, f));
    }

    @Override // p000.d78
    /* JADX INFO: renamed from: c */
    public final Shader mo321c(long j) {
        long jFloatToRawIntBits;
        long j2 = this.f13182d;
        if ((9223372034707292159L & j2) == 9205357640488583168L) {
            jFloatToRawIntBits = tt4.m10396v(j);
        } else {
            int i = (int) (j2 >> 32);
            if (Float.intBitsToFloat(i) == Float.POSITIVE_INFINITY) {
                i = (int) (j >> 32);
            }
            float fIntBitsToFloat = Float.intBitsToFloat(i);
            int i2 = (int) (j2 & 4294967295L);
            float fIntBitsToFloat2 = Float.intBitsToFloat(i2) == Float.POSITIVE_INFINITY ? Float.intBitsToFloat((int) (j & 4294967295L)) : Float.intBitsToFloat(i2);
            jFloatToRawIntBits = (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) & 4294967295L) | (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32);
        }
        ArrayList arrayList = this.f13183e;
        ArrayList arrayList2 = this.f13184f;
        o99.m7853X(arrayList, arrayList2);
        if (Build.VERSION.SDK_INT >= 29) {
            return xc3.f40099a.m12087c(jFloatToRawIntBits, o99.m7852W(arrayList), arrayList2 != null ? xb1.m12038R0(arrayList2) : null);
        }
        return new SweepGradient(Float.intBitsToFloat((int) (jFloatToRawIntBits >> 32)), Float.intBitsToFloat((int) (jFloatToRawIntBits & 4294967295L)), o99.m7842M(arrayList), o99.m7843N(arrayList2, arrayList));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hp8)) {
            return false;
        }
        hp8 hp8Var = (hp8) obj;
        return nq5.m7691c(this.f13182d, hp8Var.f13182d) && this.f13183e.equals(hp8Var.f13183e) && z14.m12812k(this.f13184f, hp8Var.f13184f);
    }

    public final int hashCode() {
        int iHashCode = (this.f13183e.hashCode() + (Long.hashCode(this.f13182d) * 31)) * 31;
        ArrayList arrayList = this.f13184f;
        return iHashCode + (arrayList != null ? arrayList.hashCode() : 0);
    }

    public final String toString() {
        long j = this.f13182d;
        return "SweepGradient(" + ((9223372034707292159L & j) != 9205357640488583168L ? ml1.m7224l("center=", nq5.m7697i(j), ", ") : "") + "colors=" + this.f13183e + ", stops=" + this.f13184f + ")";
    }
}

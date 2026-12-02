package p000;

import android.graphics.RadialGradient;
import android.graphics.Shader;
import android.os.Build;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class yd7 extends d78 implements q14 {

    /* JADX INFO: renamed from: d */
    public final List f41718d;

    /* JADX INFO: renamed from: e */
    public final ArrayList f41719e;

    /* JADX INFO: renamed from: f */
    public final long f41720f;

    /* JADX INFO: renamed from: g */
    public final float f41721g;

    /* JADX INFO: renamed from: h */
    public final int f41722h;

    public yd7(List list, ArrayList arrayList, long j, float f, int i) {
        this.f41718d = list;
        this.f41719e = arrayList;
        this.f41720f = j;
        this.f41721g = f;
        this.f41722h = i;
    }

    @Override // p000.q14
    /* JADX INFO: renamed from: b */
    public final Object mo4656b(float f, Object obj) {
        yd7 yd7Var = this;
        Object te8Var = obj == null ? new te8(bc1.f2454h) : obj;
        boolean z = te8Var instanceof te8;
        ArrayList arrayList = yd7Var.f41719e;
        List list = yd7Var.f41718d;
        if (z) {
            ArrayList arrayList2 = new ArrayList(list.size());
            int size = list.size();
            for (int i = 0; i < size; i++) {
                long j = ((bc1) list.get(i)).f2457a;
                arrayList2.add(new bc1(((te8) te8Var).f33868a));
            }
            te8Var = new yd7(arrayList2, arrayList, yd7Var.f41720f, yd7Var.f41721g, yd7Var.f41722h);
        }
        if (!(te8Var instanceof yd7)) {
            return null;
        }
        yd7 yd7Var2 = (yd7) te8Var;
        ArrayList arrayListM5466v = j15.m5466v(list, yd7Var2.f41718d, f);
        ArrayList arrayListM5467w = j15.m5467w(arrayList, yd7Var2.f41719e, f);
        long jM5958o = k15.m5958o(yd7Var.f41720f, yd7Var2.f41720f, f);
        float fM4843m = i15.m4843m(yd7Var.f41721g, yd7Var2.f41721g, f);
        if (f >= 0.5f) {
            yd7Var = yd7Var2;
        }
        return new yd7(arrayListM5466v, arrayListM5467w, jM5958o, fM4843m, yd7Var.f41722h);
    }

    @Override // p000.d78
    /* JADX INFO: renamed from: c */
    public final Shader mo321c(long j) {
        float fIntBitsToFloat;
        float fIntBitsToFloat2;
        long j2 = this.f41720f;
        if ((9223372034707292159L & j2) == 9205357640488583168L) {
            long jM10396v = tt4.m10396v(j);
            fIntBitsToFloat = Float.intBitsToFloat((int) (jM10396v >> 32));
            fIntBitsToFloat2 = Float.intBitsToFloat((int) (jM10396v & 4294967295L));
        } else {
            int i = (int) (j2 >> 32);
            if (Float.intBitsToFloat(i) == Float.POSITIVE_INFINITY) {
                i = (int) (j >> 32);
            }
            fIntBitsToFloat = Float.intBitsToFloat(i);
            int i2 = (int) (j2 & 4294967295L);
            if (Float.intBitsToFloat(i2) == Float.POSITIVE_INFINITY) {
                i2 = (int) (j & 4294967295L);
            }
            fIntBitsToFloat2 = Float.intBitsToFloat(i2);
        }
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) & 4294967295L);
        float fM4954c = this.f41721g;
        if (fM4954c == Float.POSITIVE_INFINITY) {
            fM4954c = ib8.m4954c(j) / 2.0f;
        }
        float f = fM4954c;
        List list = this.f41718d;
        ArrayList arrayList = this.f41719e;
        o99.m7853X(list, arrayList);
        int i3 = Build.VERSION.SDK_INT;
        int i4 = this.f41722h;
        if (i3 >= 29) {
            return xc3.f40099a.m12086b(jFloatToRawIntBits, f, o99.m7852W(list), arrayList != null ? xb1.m12038R0(arrayList) : null, i4);
        }
        return new RadialGradient(Float.intBitsToFloat((int) (jFloatToRawIntBits >> 32)), Float.intBitsToFloat((int) (jFloatToRawIntBits & 4294967295L)), f, o99.m7842M(list), o99.m7843N(arrayList, list), ni0.m7557k0(i4));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yd7)) {
            return false;
        }
        yd7 yd7Var = (yd7) obj;
        return this.f41718d.equals(yd7Var.f41718d) && z14.m12812k(this.f41719e, yd7Var.f41719e) && nq5.m7691c(this.f41720f, yd7Var.f41720f) && this.f41721g == yd7Var.f41721g && this.f41722h == yd7Var.f41722h;
    }

    public final int hashCode() {
        int iHashCode = this.f41718d.hashCode() * 31;
        ArrayList arrayList = this.f41719e;
        return Integer.hashCode(this.f41722h) + ml1.m7213a(this.f41721g, tc5.m10161d((iHashCode + (arrayList != null ? arrayList.hashCode() : 0)) * 31, 31, this.f41720f), 31);
    }

    public final String toString() {
        long j = this.f41720f;
        String strM7224l = (9223372034707292159L & j) != 9205357640488583168L ? ml1.m7224l("center=", nq5.m7697i(j), ", ") : "";
        float f = this.f41721g;
        String strM8184l = (Float.floatToRawIntBits(f) & Integer.MAX_VALUE) < 2139095040 ? ov6.m8184l(f, "radius=", ", ") : "";
        String strM1408v = bz4.m1408v(this.f41722h);
        StringBuilder sb = new StringBuilder("RadialGradient(colors=");
        sb.append(this.f41718d);
        sb.append(", stops=");
        sb.append(this.f41719e);
        sb.append(", ");
        ml1.m7235w(sb, strM7224l, strM8184l, "tileMode=", strM1408v);
        sb.append(")");
        return sb.toString();
    }
}

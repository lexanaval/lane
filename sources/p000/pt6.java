package p000;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class pt6 {

    /* JADX INFO: renamed from: a */
    public final long f27855a;

    /* JADX INFO: renamed from: b */
    public final long f27856b;

    /* JADX INFO: renamed from: c */
    public final long f27857c;

    /* JADX INFO: renamed from: d */
    public final long f27858d;

    /* JADX INFO: renamed from: e */
    public final boolean f27859e;

    /* JADX INFO: renamed from: f */
    public final float f27860f;

    /* JADX INFO: renamed from: g */
    public final byte f27861g;

    /* JADX INFO: renamed from: h */
    public final boolean f27862h;

    /* JADX INFO: renamed from: i */
    public final ArrayList f27863i;

    /* JADX INFO: renamed from: j */
    public final long f27864j;

    /* JADX INFO: renamed from: k */
    public final float f27865k;

    /* JADX INFO: renamed from: l */
    public final long f27866l;

    /* JADX INFO: renamed from: m */
    public final long f27867m;

    /* JADX WARN: Multi-variable type inference failed */
    public pt6(long j, long j2, long j3, long j4, boolean z, float f, int i, boolean z2, ArrayList arrayList, long j5, float f2, long j6, long j7) {
        this.f27855a = j;
        this.f27856b = j2;
        this.f27857c = j3;
        this.f27858d = j4;
        this.f27859e = z;
        this.f27860f = f;
        this.f27861g = i;
        this.f27862h = z2;
        this.f27863i = arrayList;
        this.f27864j = j5;
        this.f27865k = f2;
        this.f27866l = j6;
        this.f27867m = j7;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pt6)) {
            return false;
        }
        pt6 pt6Var = (pt6) obj;
        return mt6.m7329a(this.f27855a, pt6Var.f27855a) && this.f27856b == pt6Var.f27856b && nq5.m7691c(this.f27857c, pt6Var.f27857c) && nq5.m7691c(this.f27858d, pt6Var.f27858d) && this.f27859e == pt6Var.f27859e && Float.compare(this.f27860f, pt6Var.f27860f) == 0 && this.f27861g == pt6Var.f27861g && this.f27862h == pt6Var.f27862h && this.f27863i.equals(pt6Var.f27863i) && nq5.m7691c(this.f27864j, pt6Var.f27864j) && Float.compare(this.f27865k, pt6Var.f27865k) == 0 && nq5.m7691c(this.f27866l, pt6Var.f27866l) && nq5.m7691c(this.f27867m, pt6Var.f27867m);
    }

    public final int hashCode() {
        return Long.hashCode(this.f27867m) + tc5.m10161d(ml1.m7213a(this.f27865k, tc5.m10161d((this.f27863i.hashCode() + wv8.m11683b(tc5.m10160c(this.f27861g, ml1.m7213a(this.f27860f, wv8.m11683b(tc5.m10161d(tc5.m10161d(tc5.m10161d(Long.hashCode(this.f27855a) * 31, 31, this.f27856b), 31, this.f27857c), 31, this.f27858d), 31, this.f27859e), 31), 31), 31, this.f27862h)) * 31, 31, this.f27864j), 31), 31, this.f27866l);
    }

    public final String toString() {
        String strM7330b = mt6.m7330b(this.f27855a);
        String strM7697i = nq5.m7697i(this.f27857c);
        String strM7697i2 = nq5.m7697i(this.f27858d);
        String strM11106a = vt6.m11106a(this.f27861g);
        String strM7697i3 = nq5.m7697i(this.f27864j);
        String strM7697i4 = nq5.m7697i(this.f27866l);
        String strM7697i5 = nq5.m7697i(this.f27867m);
        StringBuilder sbM10177t = tc5.m10177t(this.f27856b, "PointerInputEventData(id=", strM7330b, ", uptime=");
        ml1.m7235w(sbM10177t, ", positionOnScreen=", strM7697i, ", position=", strM7697i2);
        sbM10177t.append(", down=");
        sbM10177t.append(this.f27859e);
        sbM10177t.append(", pressure=");
        sbM10177t.append(this.f27860f);
        sbM10177t.append(", type=");
        sbM10177t.append(strM11106a);
        sbM10177t.append(", activeHover=");
        sbM10177t.append(this.f27862h);
        sbM10177t.append(", historical=");
        sbM10177t.append(this.f27863i);
        sbM10177t.append(", scrollDelta=");
        sbM10177t.append(strM7697i3);
        sbM10177t.append(", scaleGestureFactor=");
        sbM10177t.append(this.f27865k);
        sbM10177t.append(", panGestureOffset=");
        sbM10177t.append(strM7697i4);
        return tc5.m10173p(sbM10177t, ", originalEventPosition=", strM7697i5, ")");
    }
}

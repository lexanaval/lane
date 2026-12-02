package p000;

import java.util.List;

/* JADX INFO: renamed from: l6 */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0416l6 {

    /* JADX INFO: renamed from: a */
    public final boolean f19187a;

    /* JADX INFO: renamed from: b */
    public final String f19188b;

    /* JADX INFO: renamed from: c */
    public final List f19189c;

    public C0416l6(boolean z, String str, List list) {
        this.f19187a = z;
        this.f19188b = str;
        this.f19189c = list;
    }

    /* JADX INFO: renamed from: a */
    public static C0416l6 m6572a(C0416l6 c0416l6, boolean z, String str, List list, int i) {
        if ((i & 1) != 0) {
            z = c0416l6.f19187a;
        }
        if ((i & 2) != 0) {
            str = c0416l6.f19188b;
        }
        if ((i & 4) != 0) {
            list = c0416l6.f19189c;
        }
        c0416l6.getClass();
        return new C0416l6(z, str, list);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0416l6)) {
            return false;
        }
        C0416l6 c0416l6 = (C0416l6) obj;
        return this.f19187a == c0416l6.f19187a && z14.m12812k(this.f19188b, c0416l6.f19188b) && this.f19189c.equals(c0416l6.f19189c);
    }

    public final int hashCode() {
        int iHashCode = Boolean.hashCode(this.f19187a) * 31;
        String str = this.f19188b;
        return this.f19189c.hashCode() + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31);
    }

    public final String toString() {
        return "ActivityDeliveryState(running=" + this.f19187a + ", diagnosticCode=" + this.f19188b + ", diagnostics=" + this.f19189c + ")";
    }
}

package p000;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class od0 {
    public static final nd0 Companion = new nd0();

    /* JADX INFO: renamed from: d */
    public static final kf4[] f25228d = {null, null, o99.m7840K(hj4.f12910j, new u50((byte) 9))};

    /* JADX INFO: renamed from: a */
    public final int f25229a;

    /* JADX INFO: renamed from: b */
    public final String f25230b;

    /* JADX INFO: renamed from: c */
    public final List f25231c;

    public /* synthetic */ od0(int i, int i2, String str, List list) {
        if (6 != (i & 6)) {
            s85.m9651F(i, 6, md0.f22029a.mo24e());
            throw null;
        }
        if ((i & 1) == 0) {
            this.f25229a = 3;
        } else {
            this.f25229a = i2;
        }
        this.f25230b = str;
        this.f25231c = list;
    }

    /* JADX INFO: renamed from: a */
    public static od0 m7984a(od0 od0Var, ArrayList arrayList) {
        int i = od0Var.f25229a;
        String str = od0Var.f25230b;
        od0Var.getClass();
        str.getClass();
        return new od0(i, str, arrayList);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof od0)) {
            return false;
        }
        od0 od0Var = (od0) obj;
        return this.f25229a == od0Var.f25229a && z14.m12812k(this.f25230b, od0Var.f25230b) && z14.m12812k(this.f25231c, od0Var.f25231c);
    }

    public final int hashCode() {
        return this.f25231c.hashCode() + wv8.m11684c(Integer.hashCode(this.f25229a) * 31, this.f25230b, 31);
    }

    public final String toString() {
        StringBuilder sbM7226n = ml1.m7226n(this.f25229a, "AuthSessionsPage(maxDevices=", ", currentSessionId=", this.f25230b, ", sessions=");
        sbM7226n.append(this.f25231c);
        sbM7226n.append(")");
        return sbM7226n.toString();
    }

    public od0(int i, String str, List list) {
        this.f25229a = i;
        this.f25230b = str;
        this.f25231c = list;
    }
}

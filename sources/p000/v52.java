package p000;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class v52 {

    /* JADX INFO: renamed from: j */
    public static final byte f36604j;

    /* JADX INFO: renamed from: a */
    public final od0 f36605a;

    /* JADX INFO: renamed from: b */
    public final boolean f36606b;

    /* JADX INFO: renamed from: c */
    public final boolean f36607c;

    /* JADX INFO: renamed from: d */
    public final uk5 f36608d;

    /* JADX INFO: renamed from: e */
    public final uk5 f36609e;

    /* JADX INFO: renamed from: f */
    public final String f36610f;

    /* JADX INFO: renamed from: g */
    public final boolean f36611g;

    /* JADX INFO: renamed from: h */
    public final k52 f36612h;

    /* JADX INFO: renamed from: i */
    public final long f36613i;

    static {
        nd0 nd0Var = od0.Companion;
        f36604j = (byte) 8;
    }

    public /* synthetic */ v52(long j, int i) {
        this(null, (i & 2) != 0, false, (i & 8) != 0 ? null : sk5.f32500i, null, null, false, null, j);
    }

    /* JADX INFO: renamed from: a */
    public static v52 m10953a(v52 v52Var, od0 od0Var, boolean z, boolean z2, uk5 uk5Var, uk5 uk5Var2, String str, boolean z3, k52 k52Var, int i) {
        if ((i & 1) != 0) {
            od0Var = v52Var.f36605a;
        }
        od0 od0Var2 = od0Var;
        if ((i & 2) != 0) {
            z = v52Var.f36606b;
        }
        boolean z4 = z;
        boolean z5 = (i & 4) != 0 ? v52Var.f36607c : z2;
        uk5 uk5Var3 = (i & 8) != 0 ? v52Var.f36608d : uk5Var;
        uk5 uk5Var4 = (i & 16) != 0 ? v52Var.f36609e : uk5Var2;
        String str2 = (i & 32) != 0 ? v52Var.f36610f : str;
        boolean z6 = (i & 64) != 0 ? v52Var.f36611g : z3;
        k52 k52Var2 = (i & 128) != 0 ? v52Var.f36612h : k52Var;
        long j = v52Var.f36613i;
        v52Var.getClass();
        return new v52(od0Var2, z4, z5, uk5Var3, uk5Var4, str2, z6, k52Var2, j);
    }

    /* JADX INFO: renamed from: b */
    public final ArrayList m10954b() {
        od0 od0Var = this.f36605a;
        List list = od0Var != null ? od0Var.f25231c : null;
        if (list == null) {
            list = wn2.f38991i;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            n52 n52Var = (n52) obj;
            if (!z14.m12812k(n52Var.f23252a, od0Var != null ? od0Var.f25230b : null) && !n52Var.f23262k) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m10955c() {
        return this.f36606b || this.f36607c || this.f36610f != null || this.f36611g;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v52)) {
            return false;
        }
        v52 v52Var = (v52) obj;
        return z14.m12812k(this.f36605a, v52Var.f36605a) && this.f36606b == v52Var.f36606b && this.f36607c == v52Var.f36607c && z14.m12812k(this.f36608d, v52Var.f36608d) && z14.m12812k(this.f36609e, v52Var.f36609e) && z14.m12812k(this.f36610f, v52Var.f36610f) && this.f36611g == v52Var.f36611g && z14.m12812k(this.f36612h, v52Var.f36612h) && this.f36613i == v52Var.f36613i;
    }

    public final int hashCode() {
        od0 od0Var = this.f36605a;
        int iM11683b = wv8.m11683b(wv8.m11683b((od0Var == null ? 0 : od0Var.hashCode()) * 31, 31, this.f36606b), 31, this.f36607c);
        uk5 uk5Var = this.f36608d;
        int iHashCode = (iM11683b + (uk5Var == null ? 0 : uk5Var.hashCode())) * 31;
        uk5 uk5Var2 = this.f36609e;
        int iHashCode2 = (iHashCode + (uk5Var2 == null ? 0 : uk5Var2.hashCode())) * 31;
        String str = this.f36610f;
        int iM11683b2 = wv8.m11683b((iHashCode2 + (str == null ? 0 : str.hashCode())) * 31, 31, this.f36611g);
        k52 k52Var = this.f36612h;
        return Long.hashCode(this.f36613i) + ((iM11683b2 + (k52Var != null ? k52Var.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DevicesSettingsUiState(page=");
        sb.append(this.f36605a);
        sb.append(", isLoading=");
        sb.append(this.f36606b);
        sb.append(", isRefreshing=");
        sb.append(this.f36607c);
        sb.append(", error=");
        sb.append(this.f36608d);
        sb.append(", actionError=");
        sb.append(this.f36609e);
        sb.append(", revokingSessionId=");
        sb.append(this.f36610f);
        sb.append(", revokingOthers=");
        sb.append(this.f36611g);
        sb.append(", confirmation=");
        sb.append(this.f36612h);
        sb.append(", sessionRevision=");
        return ml1.m7223k(this.f36613i, ")", sb);
    }

    public v52(od0 od0Var, boolean z, boolean z2, uk5 uk5Var, uk5 uk5Var2, String str, boolean z3, k52 k52Var, long j) {
        this.f36605a = od0Var;
        this.f36606b = z;
        this.f36607c = z2;
        this.f36608d = uk5Var;
        this.f36609e = uk5Var2;
        this.f36610f = str;
        this.f36611g = z3;
        this.f36612h = k52Var;
        this.f36613i = j;
    }
}

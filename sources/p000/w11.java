package p000;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class w11 {

    /* JADX INFO: renamed from: a */
    public final List f37926a;

    /* JADX INFO: renamed from: b */
    public final Set f37927b;

    /* JADX INFO: renamed from: c */
    public final Set f37928c;

    /* JADX INFO: renamed from: d */
    public final Set f37929d;

    /* JADX INFO: renamed from: e */
    public final boolean f37930e;

    /* JADX INFO: renamed from: f */
    public final boolean f37931f;

    /* JADX INFO: renamed from: g */
    public final boolean f37932g;

    /* JADX INFO: renamed from: h */
    public final boolean f37933h;

    /* JADX INFO: renamed from: i */
    public final boolean f37934i;

    /* JADX INFO: renamed from: j */
    public final uk5 f37935j;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ w11(int i, uk5 uk5Var) {
        boolean z = (i & 16) != 0;
        boolean z2 = (i & 256) == 0;
        uk5 uk5Var2 = (i & 512) != 0 ? null : uk5Var;
        wn2 wn2Var = wn2.f38991i;
        co2 co2Var = co2.f4694i;
        this(wn2Var, co2Var, co2Var, co2Var, z, false, false, false, z2, uk5Var2);
    }

    /* JADX INFO: renamed from: a */
    public static w11 m11231a(w11 w11Var, ArrayList arrayList, LinkedHashSet linkedHashSet, LinkedHashSet linkedHashSet2, LinkedHashSet linkedHashSet3, boolean z, boolean z2, boolean z3, boolean z4, uk5 uk5Var, int i) {
        List list = arrayList;
        if ((i & 1) != 0) {
            list = w11Var.f37926a;
        }
        List list2 = list;
        Set set = linkedHashSet;
        if ((i & 2) != 0) {
            set = w11Var.f37927b;
        }
        Set set2 = set;
        Set set3 = linkedHashSet2;
        if ((i & 4) != 0) {
            set3 = w11Var.f37928c;
        }
        Set set4 = set3;
        Set set5 = linkedHashSet3;
        if ((i & 8) != 0) {
            set5 = w11Var.f37929d;
        }
        Set set6 = set5;
        boolean z5 = (i & 16) != 0 ? w11Var.f37930e : z;
        boolean z6 = (i & 32) != 0 ? w11Var.f37931f : z2;
        boolean z7 = (i & 64) != 0 ? w11Var.f37932g : z3;
        boolean z8 = (i & 128) != 0 ? w11Var.f37933h : z4;
        boolean z9 = w11Var.f37934i;
        uk5 uk5Var2 = (i & 512) != 0 ? w11Var.f37935j : uk5Var;
        w11Var.getClass();
        list2.getClass();
        set2.getClass();
        set4.getClass();
        set6.getClass();
        return new w11(list2, set2, set4, set6, z5, z6, z7, z8, z9, uk5Var2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w11)) {
            return false;
        }
        w11 w11Var = (w11) obj;
        return z14.m12812k(this.f37926a, w11Var.f37926a) && z14.m12812k(this.f37927b, w11Var.f37927b) && z14.m12812k(this.f37928c, w11Var.f37928c) && z14.m12812k(this.f37929d, w11Var.f37929d) && this.f37930e == w11Var.f37930e && this.f37931f == w11Var.f37931f && this.f37932g == w11Var.f37932g && this.f37933h == w11Var.f37933h && this.f37934i == w11Var.f37934i && z14.m12812k(this.f37935j, w11Var.f37935j);
    }

    public final int hashCode() {
        int iM11683b = wv8.m11683b(wv8.m11683b(wv8.m11683b(wv8.m11683b(wv8.m11683b(ov6.m8175c(this.f37929d, ov6.m8175c(this.f37928c, ov6.m8175c(this.f37927b, this.f37926a.hashCode() * 31, 31), 31), 31), 31, this.f37930e), 31, this.f37931f), 31, this.f37932g), 31, this.f37933h), 31, this.f37934i);
        uk5 uk5Var = this.f37935j;
        return iM11683b + (uk5Var == null ? 0 : uk5Var.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BulkTrackPlaylistPickerUiState(destinations=");
        sb.append(this.f37926a);
        sb.append(", selectedIds=");
        sb.append(this.f37927b);
        sb.append(", completedIds=");
        sb.append(this.f37928c);
        sb.append(", attemptedIds=");
        sb.append(this.f37929d);
        sb.append(", isLoading=");
        tc5.m10157B(sb, this.f37930e, ", isSubmitting=", this.f37931f, ", isComplete=");
        tc5.m10157B(sb, this.f37932g, ", selectionRequired=", this.f37933h, ", sessionChanged=");
        sb.append(this.f37934i);
        sb.append(", error=");
        sb.append(this.f37935j);
        sb.append(")");
        return sb.toString();
    }

    public w11(List list, Set set, Set set2, Set set3, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, uk5 uk5Var) {
        this.f37926a = list;
        this.f37927b = set;
        this.f37928c = set2;
        this.f37929d = set3;
        this.f37930e = z;
        this.f37931f = z2;
        this.f37932g = z3;
        this.f37933h = z4;
        this.f37934i = z5;
        this.f37935j = uk5Var;
    }
}

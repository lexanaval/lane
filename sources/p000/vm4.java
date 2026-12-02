package p000;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class vm4 {

    /* JADX INFO: renamed from: a */
    public final List f37279a;

    /* JADX INFO: renamed from: b */
    public final long f37280b;

    /* JADX INFO: renamed from: c */
    public final boolean f37281c;

    /* JADX INFO: renamed from: d */
    public final String f37282d;

    /* JADX INFO: renamed from: e */
    public final sm4 f37283e;

    /* JADX INFO: renamed from: f */
    public final boolean f37284f;

    public /* synthetic */ vm4(ArrayList arrayList, long j, boolean z, String str, sm4 sm4Var, int i) {
        this((i & 1) != 0 ? wn2.f38991i : arrayList, (i & 2) != 0 ? 0L : j, (i & 4) != 0 ? true : z, (i & 8) != 0 ? null : str, (i & 16) != 0 ? sm4.f32550j : sm4Var, false);
    }

    /* JADX INFO: renamed from: a */
    public static vm4 m11077a(vm4 vm4Var, List list, String str, sm4 sm4Var, boolean z, int i) {
        if ((i & 1) != 0) {
            list = vm4Var.f37279a;
        }
        List list2 = list;
        long j = vm4Var.f37280b;
        boolean z2 = (i & 4) != 0 ? vm4Var.f37281c : false;
        if ((i & 8) != 0) {
            str = vm4Var.f37282d;
        }
        String str2 = str;
        if ((i & 16) != 0) {
            sm4Var = vm4Var.f37283e;
        }
        sm4 sm4Var2 = sm4Var;
        if ((i & 32) != 0) {
            z = vm4Var.f37284f;
        }
        vm4Var.getClass();
        list2.getClass();
        sm4Var2.getClass();
        return new vm4(list2, j, z2, str2, sm4Var2, z);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vm4)) {
            return false;
        }
        vm4 vm4Var = (vm4) obj;
        return z14.m12812k(this.f37279a, vm4Var.f37279a) && this.f37280b == vm4Var.f37280b && this.f37281c == vm4Var.f37281c && z14.m12812k(this.f37282d, vm4Var.f37282d) && this.f37283e == vm4Var.f37283e && this.f37284f == vm4Var.f37284f;
    }

    public final int hashCode() {
        int iM11683b = wv8.m11683b(tc5.m10161d(this.f37279a.hashCode() * 31, 31, this.f37280b), 31, this.f37281c);
        String str = this.f37282d;
        return Boolean.hashCode(this.f37284f) + ((this.f37283e.hashCode() + ((iM11683b + (str == null ? 0 : str.hashCode())) * 31)) * 31);
    }

    public final String toString() {
        return "LibraryUiState(items=" + this.f37279a + ", likedTracksCount=" + this.f37280b + ", isLoading=" + this.f37281c + ", errorMessage=" + this.f37282d + ", sortOrder=" + this.f37283e + ", isOffline=" + this.f37284f + ")";
    }

    public vm4(List list, long j, boolean z, String str, sm4 sm4Var, boolean z2) {
        sm4Var.getClass();
        this.f37279a = list;
        this.f37280b = j;
        this.f37281c = z;
        this.f37282d = str;
        this.f37283e = sm4Var;
        this.f37284f = z2;
    }
}

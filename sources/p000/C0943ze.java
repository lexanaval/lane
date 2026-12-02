package p000;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: ze */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0943ze {

    /* JADX INFO: renamed from: m */
    public static final int f43202m;

    /* JADX INFO: renamed from: a */
    public final za4 f43203a;

    /* JADX INFO: renamed from: b */
    public final fb4 f43204b;

    /* JADX INFO: renamed from: c */
    public final List f43205c;

    /* JADX INFO: renamed from: d */
    public final boolean f43206d;

    /* JADX INFO: renamed from: e */
    public final boolean f43207e;

    /* JADX INFO: renamed from: f */
    public final boolean f43208f;

    /* JADX INFO: renamed from: g */
    public final boolean f43209g;

    /* JADX INFO: renamed from: h */
    public final boolean f43210h;

    /* JADX INFO: renamed from: i */
    public final String f43211i;

    /* JADX INFO: renamed from: j */
    public final boolean f43212j;

    /* JADX INFO: renamed from: k */
    public final boolean f43213k;

    /* JADX INFO: renamed from: l */
    public final boolean f43214l;

    static {
        int i = fb4.f9148q;
        ya4 ya4Var = za4.Companion;
        f43202m = i;
    }

    public C0943ze(za4 za4Var, fb4 fb4Var, List list, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, String str, boolean z6, boolean z7, boolean z8) {
        this.f43203a = za4Var;
        this.f43204b = fb4Var;
        this.f43205c = list;
        this.f43206d = z;
        this.f43207e = z2;
        this.f43208f = z3;
        this.f43209g = z4;
        this.f43210h = z5;
        this.f43211i = str;
        this.f43212j = z6;
        this.f43213k = z7;
        this.f43214l = z8;
    }

    /* JADX INFO: renamed from: a */
    public static C0943ze m12920a(C0943ze c0943ze, za4 za4Var, fb4 fb4Var, ArrayList arrayList, boolean z, boolean z2, boolean z3, boolean z4, String str, boolean z5, boolean z6, boolean z7, int i) {
        if ((i & 1) != 0) {
            za4Var = c0943ze.f43203a;
        }
        za4 za4Var2 = za4Var;
        if ((i & 2) != 0) {
            fb4Var = c0943ze.f43204b;
        }
        fb4 fb4Var2 = fb4Var;
        List list = (i & 4) != 0 ? c0943ze.f43205c : arrayList;
        boolean z8 = (i & 8) != 0 ? c0943ze.f43206d : false;
        boolean z9 = (i & 16) != 0 ? c0943ze.f43207e : z;
        boolean z10 = (i & 32) != 0 ? c0943ze.f43208f : z2;
        boolean z11 = (i & 64) != 0 ? c0943ze.f43209g : z3;
        boolean z12 = (i & 128) != 0 ? c0943ze.f43210h : z4;
        String str2 = (i & 256) != 0 ? c0943ze.f43211i : str;
        boolean z13 = (i & 512) != 0 ? c0943ze.f43212j : z5;
        boolean z14 = (i & 1024) != 0 ? c0943ze.f43213k : z6;
        boolean z15 = (i & 2048) != 0 ? c0943ze.f43214l : z7;
        c0943ze.getClass();
        list.getClass();
        return new C0943ze(za4Var2, fb4Var2, list, z8, z9, z10, z11, z12, str2, z13, z14, z15);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0943ze)) {
            return false;
        }
        C0943ze c0943ze = (C0943ze) obj;
        return z14.m12812k(this.f43203a, c0943ze.f43203a) && z14.m12812k(this.f43204b, c0943ze.f43204b) && z14.m12812k(this.f43205c, c0943ze.f43205c) && this.f43206d == c0943ze.f43206d && this.f43207e == c0943ze.f43207e && this.f43208f == c0943ze.f43208f && this.f43209g == c0943ze.f43209g && this.f43210h == c0943ze.f43210h && z14.m12812k(this.f43211i, c0943ze.f43211i) && this.f43212j == c0943ze.f43212j && this.f43213k == c0943ze.f43213k && this.f43214l == c0943ze.f43214l;
    }

    public final int hashCode() {
        za4 za4Var = this.f43203a;
        int iHashCode = (za4Var == null ? 0 : za4Var.hashCode()) * 31;
        fb4 fb4Var = this.f43204b;
        int iM11683b = wv8.m11683b(wv8.m11683b(wv8.m11683b(wv8.m11683b(wv8.m11683b(wv8.m11682a((iHashCode + (fb4Var == null ? 0 : fb4Var.hashCode())) * 31, 31, this.f43205c), 31, this.f43206d), 31, this.f43207e), 31, this.f43208f), 31, this.f43209g), 31, this.f43210h);
        String str = this.f43211i;
        return Boolean.hashCode(this.f43214l) + wv8.m11683b(wv8.m11683b((iM11683b + (str != null ? str.hashCode() : 0)) * 31, 31, this.f43212j), 31, this.f43213k);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AlbumUiState(album=");
        sb.append(this.f43203a);
        sb.append(", primaryArtist=");
        sb.append(this.f43204b);
        sb.append(", tracks=");
        sb.append(this.f43205c);
        sb.append(", isLoading=");
        sb.append(this.f43206d);
        sb.append(", isLoadingMore=");
        tc5.m10157B(sb, this.f43207e, ", isLoadingAllTracks=", this.f43208f, ", hasMoreTracks=");
        tc5.m10157B(sb, this.f43209g, ", loadMoreError=", this.f43210h, ", errorMessage=");
        tc5.m10183z(sb, this.f43211i, ", playInProgress=", this.f43212j, ", isSaved=");
        sb.append(this.f43213k);
        sb.append(", saveInProgress=");
        sb.append(this.f43214l);
        sb.append(")");
        return sb.toString();
    }

    public /* synthetic */ C0943ze() {
        this(null, null, wn2.f38991i, true, false, false, false, false, null, false, false, false);
    }
}

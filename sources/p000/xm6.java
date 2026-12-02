package p000;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class xm6 {

    /* JADX INFO: renamed from: a */
    public final String f40601a;

    /* JADX INFO: renamed from: b */
    public final List f40602b;

    /* JADX INFO: renamed from: c */
    public final boolean f40603c;

    /* JADX INFO: renamed from: d */
    public final boolean f40604d;

    /* JADX INFO: renamed from: e */
    public final String f40605e;

    /* JADX INFO: renamed from: f */
    public final boolean f40606f;

    /* JADX INFO: renamed from: g */
    public final boolean f40607g;

    /* JADX INFO: renamed from: h */
    public final boolean f40608h;

    public /* synthetic */ xm6(int i, String str) {
        this((i & 1) != 0 ? null : str, wn2.f38991i, (i & 4) == 0, false, null, false, false, false);
    }

    /* JADX INFO: renamed from: a */
    public static xm6 m12239a(xm6 xm6Var, ArrayList arrayList, boolean z, boolean z2, String str, boolean z3, boolean z4, boolean z5, int i) {
        List list = arrayList;
        String str2 = xm6Var.f40601a;
        if ((i & 2) != 0) {
            list = xm6Var.f40602b;
        }
        if ((i & 4) != 0) {
            z = xm6Var.f40603c;
        }
        if ((i & 8) != 0) {
            z2 = xm6Var.f40604d;
        }
        if ((i & 16) != 0) {
            str = xm6Var.f40605e;
        }
        if ((i & 32) != 0) {
            z3 = xm6Var.f40606f;
        }
        if ((i & 64) != 0) {
            z4 = xm6Var.f40607g;
        }
        if ((i & 128) != 0) {
            z5 = xm6Var.f40608h;
        }
        boolean z6 = z5;
        xm6Var.getClass();
        list.getClass();
        boolean z7 = z4;
        boolean z8 = z3;
        String str3 = str;
        boolean z9 = z2;
        return new xm6(str2, list, z, z9, str3, z8, z7, z6);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xm6)) {
            return false;
        }
        xm6 xm6Var = (xm6) obj;
        return z14.m12812k(this.f40601a, xm6Var.f40601a) && z14.m12812k(this.f40602b, xm6Var.f40602b) && this.f40603c == xm6Var.f40603c && this.f40604d == xm6Var.f40604d && z14.m12812k(this.f40605e, xm6Var.f40605e) && this.f40606f == xm6Var.f40606f && this.f40607g == xm6Var.f40607g && this.f40608h == xm6Var.f40608h;
    }

    public final int hashCode() {
        String str = this.f40601a;
        int iM11683b = wv8.m11683b(wv8.m11683b(wv8.m11682a((str == null ? 0 : str.hashCode()) * 31, 31, this.f40602b), 31, this.f40603c), 31, this.f40604d);
        String str2 = this.f40605e;
        return Boolean.hashCode(this.f40608h) + wv8.m11683b(wv8.m11683b((iM11683b + (str2 != null ? str2.hashCode() : 0)) * 31, 31, this.f40606f), 31, this.f40607g);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PlaylistRecommendationsUiState(playlistId=");
        sb.append(this.f40601a);
        sb.append(", tracks=");
        sb.append(this.f40602b);
        sb.append(", isLoading=");
        tc5.m10157B(sb, this.f40603c, ", loadFailed=", this.f40604d, ", addingTrackId=");
        tc5.m10183z(sb, this.f40605e, ", addFailed=", this.f40606f, ", canRefresh=");
        sb.append(this.f40607g);
        sb.append(", isUnavailable=");
        sb.append(this.f40608h);
        sb.append(")");
        return sb.toString();
    }

    public xm6(String str, List list, boolean z, boolean z2, String str2, boolean z3, boolean z4, boolean z5) {
        this.f40601a = str;
        this.f40602b = list;
        this.f40603c = z;
        this.f40604d = z2;
        this.f40605e = str2;
        this.f40606f = z3;
        this.f40607g = z4;
        this.f40608h = z5;
    }
}

package p000;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: gx */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0259gx {

    /* JADX INFO: renamed from: a */
    public final String f11890a;

    /* JADX INFO: renamed from: b */
    public final List f11891b;

    /* JADX INFO: renamed from: c */
    public final boolean f11892c;

    /* JADX INFO: renamed from: d */
    public final boolean f11893d;

    /* JADX INFO: renamed from: e */
    public final EnumC0222fx f11894e;

    public C0259gx(String str, List list, boolean z, boolean z2, EnumC0222fx enumC0222fx) {
        this.f11890a = str;
        this.f11891b = list;
        this.f11892c = z;
        this.f11893d = z2;
        this.f11894e = enumC0222fx;
    }

    /* JADX INFO: renamed from: a */
    public static C0259gx m4317a(C0259gx c0259gx, String str, ArrayList arrayList, boolean z, EnumC0222fx enumC0222fx, int i) {
        if ((i & 1) != 0) {
            str = c0259gx.f11890a;
        }
        String str2 = str;
        List list = arrayList;
        if ((i & 2) != 0) {
            list = c0259gx.f11891b;
        }
        List list2 = list;
        boolean z2 = (i & 4) != 0 ? c0259gx.f11892c : true;
        if ((i & 8) != 0) {
            z = c0259gx.f11893d;
        }
        boolean z3 = z;
        if ((i & 16) != 0) {
            enumC0222fx = c0259gx.f11894e;
        }
        c0259gx.getClass();
        return new C0259gx(str2, list2, z2, z3, enumC0222fx);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0259gx)) {
            return false;
        }
        C0259gx c0259gx = (C0259gx) obj;
        return z14.m12812k(this.f11890a, c0259gx.f11890a) && this.f11891b.equals(c0259gx.f11891b) && this.f11892c == c0259gx.f11892c && this.f11893d == c0259gx.f11893d && this.f11894e == c0259gx.f11894e;
    }

    public final int hashCode() {
        String str = this.f11890a;
        int iM11683b = wv8.m11683b(wv8.m11683b(wv8.m11682a((str == null ? 0 : str.hashCode()) * 31, 31, this.f11891b), 31, this.f11892c), 31, this.f11893d);
        EnumC0222fx enumC0222fx = this.f11894e;
        return iM11683b + (enumC0222fx != null ? enumC0222fx.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ApiRegionSettingsState(preferredOrigin=");
        sb.append(this.f11890a);
        sb.append(", options=");
        sb.append(this.f11891b);
        sb.append(", isLoaded=");
        tc5.m10157B(sb, this.f11892c, ", isSaving=", this.f11893d, ", error=");
        sb.append(this.f11894e);
        sb.append(")");
        return sb.toString();
    }
}

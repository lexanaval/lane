package p000;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class d62 {
    public static final c62 Companion = new c62();

    /* JADX INFO: renamed from: i */
    public static final kf4[] f5562i = {null, null, null, null, null, null, null, o99.m7840K(hj4.f12910j, new u42((byte) 3))};

    /* JADX INFO: renamed from: a */
    public final int f5563a;

    /* JADX INFO: renamed from: b */
    public final String f5564b;

    /* JADX INFO: renamed from: c */
    public final String f5565c;

    /* JADX INFO: renamed from: d */
    public final String f5566d;

    /* JADX INFO: renamed from: e */
    public final String f5567e;

    /* JADX INFO: renamed from: f */
    public final String f5568f;

    /* JADX INFO: renamed from: g */
    public final String f5569g;

    /* JADX INFO: renamed from: h */
    public final List f5570h;

    public /* synthetic */ d62(int i, int i2, String str, String str2, String str3, String str4, String str5, String str6, List list) {
        if (254 != (i & 254)) {
            s85.m9651F(i, 254, b62.f2167a.mo24e());
            throw null;
        }
        if ((i & 1) == 0) {
            this.f5563a = 2;
        } else {
            this.f5563a = i2;
        }
        this.f5564b = str;
        this.f5565c = str2;
        this.f5566d = str3;
        this.f5567e = str4;
        this.f5568f = str5;
        this.f5569g = str6;
        this.f5570h = list;
    }

    /* JADX INFO: renamed from: a */
    public static d62 m2243a(d62 d62Var, String str, ArrayList arrayList, int i) {
        int i2 = d62Var.f5563a;
        if ((i & 2) != 0) {
            str = d62Var.f5564b;
        }
        String str2 = str;
        String str3 = d62Var.f5565c;
        String str4 = d62Var.f5566d;
        String str5 = d62Var.f5567e;
        String str6 = d62Var.f5568f;
        String str7 = d62Var.f5569g;
        d62Var.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        str5.getClass();
        str6.getClass();
        str7.getClass();
        arrayList.getClass();
        return new d62(i2, str2, str3, str4, str5, str6, str7, arrayList);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d62)) {
            return false;
        }
        d62 d62Var = (d62) obj;
        return this.f5563a == d62Var.f5563a && z14.m12812k(this.f5564b, d62Var.f5564b) && z14.m12812k(this.f5565c, d62Var.f5565c) && z14.m12812k(this.f5566d, d62Var.f5566d) && z14.m12812k(this.f5567e, d62Var.f5567e) && z14.m12812k(this.f5568f, d62Var.f5568f) && z14.m12812k(this.f5569g, d62Var.f5569g) && z14.m12812k(this.f5570h, d62Var.f5570h);
    }

    public final int hashCode() {
        return this.f5570h.hashCode() + wv8.m11684c(wv8.m11684c(wv8.m11684c(wv8.m11684c(wv8.m11684c(wv8.m11684c(Integer.hashCode(this.f5563a) * 31, this.f5564b, 31), this.f5565c, 31), this.f5566d, 31), this.f5567e, 31), this.f5568f, 31), this.f5569g, 31);
    }

    public final String toString() {
        StringBuilder sbM7226n = ml1.m7226n(this.f5563a, "DiagnosticBatch(schemaVersion=", ", batchId=", this.f5564b, ", installationId=");
        ml1.m7235w(sbM7226n, this.f5565c, ", appVersion=", this.f5566d, ", platform=");
        ml1.m7235w(sbM7226n, this.f5567e, ", osVersion=", this.f5568f, ", deviceModel=");
        sbM7226n.append(this.f5569g);
        sbM7226n.append(", events=");
        sbM7226n.append(this.f5570h);
        sbM7226n.append(")");
        return sbM7226n.toString();
    }

    public d62(int i, String str, String str2, String str3, String str4, String str5, String str6, List list) {
        str.getClass();
        str2.getClass();
        str4.getClass();
        str5.getClass();
        str6.getClass();
        this.f5563a = i;
        this.f5564b = str;
        this.f5565c = str2;
        this.f5566d = str3;
        this.f5567e = str4;
        this.f5568f = str5;
        this.f5569g = str6;
        this.f5570h = list;
    }

    public /* synthetic */ d62(String str, String str2, String str3, String str4, String str5, String str6, ArrayList arrayList) {
        this(2, str, str2, str3, str4, str5, str6, arrayList);
    }
}

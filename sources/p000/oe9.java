package p000;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class oe9 {
    public static final ne9 Companion = new ne9();

    /* JADX INFO: renamed from: k */
    public static final kf4[] f25261k = {null, null, null, null, null, null, null, null, o99.m7840K(hj4.f12910j, new w39((byte) 21)), null};

    /* JADX INFO: renamed from: a */
    public final int f25262a;

    /* JADX INFO: renamed from: b */
    public final long f25263b;

    /* JADX INFO: renamed from: c */
    public final String f25264c;

    /* JADX INFO: renamed from: d */
    public final String f25265d;

    /* JADX INFO: renamed from: e */
    public final String f25266e;

    /* JADX INFO: renamed from: f */
    public final String f25267f;

    /* JADX INFO: renamed from: g */
    public final boolean f25268g;

    /* JADX INFO: renamed from: h */
    public final Long f25269h;

    /* JADX INFO: renamed from: i */
    public final List f25270i;

    /* JADX INFO: renamed from: j */
    public final String f25271j;

    public /* synthetic */ oe9(int i, int i2, long j, String str, String str2, String str3, String str4, boolean z, Long l, List list, String str5) {
        if (270 != (i & 270)) {
            s85.m9651F(i, 270, me9.f22126a.mo24e());
            throw null;
        }
        this.f25262a = (i & 1) == 0 ? 3 : i2;
        this.f25263b = j;
        this.f25264c = str;
        this.f25265d = str2;
        if ((i & 16) == 0) {
            this.f25266e = null;
        } else {
            this.f25266e = str3;
        }
        if ((i & 32) == 0) {
            this.f25267f = "ready";
        } else {
            this.f25267f = str4;
        }
        if ((i & 64) == 0) {
            this.f25268g = false;
        } else {
            this.f25268g = z;
        }
        if ((i & 128) == 0) {
            this.f25269h = null;
        } else {
            this.f25269h = l;
        }
        this.f25270i = list;
        if ((i & 512) == 0) {
            this.f25271j = null;
        } else {
            this.f25271j = str5;
        }
    }

    /* JADX INFO: renamed from: a */
    public static oe9 m8001a(oe9 oe9Var, ArrayList arrayList, String str, int i) {
        int i2 = oe9Var.f25262a;
        long j = oe9Var.f25263b;
        String str2 = oe9Var.f25264c;
        String str3 = oe9Var.f25265d;
        String str4 = oe9Var.f25266e;
        String str5 = oe9Var.f25267f;
        boolean z = oe9Var.f25268g;
        Long l = oe9Var.f25269h;
        List list = arrayList;
        if ((i & 256) != 0) {
            list = oe9Var.f25270i;
        }
        List list2 = list;
        if ((i & 512) != 0) {
            str = oe9Var.f25271j;
        }
        str2.getClass();
        str3.getClass();
        str5.getClass();
        list2.getClass();
        return new oe9(i2, j, str2, str3, str4, str5, z, l, list2, str);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof oe9)) {
            return false;
        }
        oe9 oe9Var = (oe9) obj;
        return this.f25262a == oe9Var.f25262a && this.f25263b == oe9Var.f25263b && z14.m12812k(this.f25264c, oe9Var.f25264c) && z14.m12812k(this.f25265d, oe9Var.f25265d) && z14.m12812k(this.f25266e, oe9Var.f25266e) && z14.m12812k(this.f25267f, oe9Var.f25267f) && this.f25268g == oe9Var.f25268g && z14.m12812k(this.f25269h, oe9Var.f25269h) && z14.m12812k(this.f25270i, oe9Var.f25270i) && z14.m12812k(this.f25271j, oe9Var.f25271j);
    }

    public final int hashCode() {
        int iM11684c = wv8.m11684c(wv8.m11684c(tc5.m10161d(Integer.hashCode(this.f25262a) * 31, 31, this.f25263b), this.f25264c, 31), this.f25265d, 31);
        String str = this.f25266e;
        int iM11683b = wv8.m11683b(wv8.m11684c((iM11684c + (str == null ? 0 : str.hashCode())) * 31, this.f25267f, 31), 31, this.f25268g);
        Long l = this.f25269h;
        int iM11682a = wv8.m11682a((iM11683b + (l == null ? 0 : l.hashCode())) * 31, 31, this.f25270i);
        String str2 = this.f25271j;
        return iM11682a + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("UserHomeFeed(schemaVersion=");
        sb.append(this.f25262a);
        sb.append(", lastUpdated=");
        sb.append(this.f25263b);
        ml1.m7235w(sb, ", snapshotId=", this.f25264c, ", modelVersion=", this.f25265d);
        ml1.m7235w(sb, ", requestId=", this.f25266e, ", status=", this.f25267f);
        sb.append(", partial=");
        sb.append(this.f25268g);
        sb.append(", retryAfterMs=");
        sb.append(this.f25269h);
        sb.append(", sections=");
        sb.append(this.f25270i);
        sb.append(", nextCursor=");
        sb.append(this.f25271j);
        sb.append(")");
        return sb.toString();
    }

    public oe9(int i, long j, String str, String str2, String str3, String str4, boolean z, Long l, List list, String str5) {
        this.f25262a = i;
        this.f25263b = j;
        this.f25264c = str;
        this.f25265d = str2;
        this.f25266e = str3;
        this.f25267f = str4;
        this.f25268g = z;
        this.f25269h = l;
        this.f25270i = list;
        this.f25271j = str5;
    }
}

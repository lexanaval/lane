package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class hd9 {
    public static final gd9 Companion = new gd9();

    /* JADX INFO: renamed from: a */
    public final String f12590a;

    /* JADX INFO: renamed from: b */
    public final long f12591b;

    /* JADX INFO: renamed from: c */
    public final String f12592c;

    /* JADX INFO: renamed from: d */
    public final long f12593d;

    /* JADX INFO: renamed from: e */
    public final boolean f12594e;

    /* JADX INFO: renamed from: f */
    public final boolean f12595f;

    public /* synthetic */ hd9(int i, String str, long j, String str2, long j2, boolean z, boolean z2) {
        int length;
        if (31 != (i & 31)) {
            s85.m9651F(i, 31, fd9.f9255a.mo24e());
            throw null;
        }
        this.f12590a = str;
        this.f12591b = j;
        this.f12592c = str2;
        this.f12593d = j2;
        this.f12594e = z;
        if ((i & 32) == 0) {
            this.f12595f = false;
        } else {
            this.f12595f = z2;
        }
        int length2 = str.length();
        if (1 > length2 || length2 >= 129) {
            fr2.m3618q("Failed requirement.");
            throw null;
        }
        if (j < 0) {
            fr2.m3618q("Failed requirement.");
            throw null;
        }
        if (str2 != null && (1 > (length = str2.length()) || length >= 513)) {
            fr2.m3618q("Failed requirement.");
            throw null;
        }
        if (0 > j2 || j2 >= 604800001) {
            fr2.m3618q("Failed requirement.");
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hd9)) {
            return false;
        }
        hd9 hd9Var = (hd9) obj;
        return z14.m12812k(this.f12590a, hd9Var.f12590a) && this.f12591b == hd9Var.f12591b && z14.m12812k(this.f12592c, hd9Var.f12592c) && this.f12593d == hd9Var.f12593d && this.f12594e == hd9Var.f12594e && this.f12595f == hd9Var.f12595f;
    }

    public final int hashCode() {
        int iM10161d = tc5.m10161d(this.f12590a.hashCode() * 31, 31, this.f12591b);
        String str = this.f12592c;
        return Boolean.hashCode(this.f12595f) + wv8.m11683b(tc5.m10161d((iM10161d + (str == null ? 0 : str.hashCode())) * 31, 31, this.f12593d), 31, this.f12594e);
    }

    public final String toString() {
        StringBuilder sbM10177t = tc5.m10177t(this.f12591b, "UpdatePresenceRequest(sessionId=", this.f12590a, ", sequence=");
        sbM10177t.append(", trackId=");
        sbM10177t.append(this.f12592c);
        sbM10177t.append(", positionMs=");
        sbM10177t.append(this.f12593d);
        sbM10177t.append(", isPaused=");
        sbM10177t.append(this.f12594e);
        sbM10177t.append(", isBackground=");
        sbM10177t.append(this.f12595f);
        sbM10177t.append(")");
        return sbM10177t.toString();
    }

    public hd9(String str, long j, String str2, long j2, boolean z, boolean z2) {
        int length;
        str.getClass();
        this.f12590a = str;
        this.f12591b = j;
        this.f12592c = str2;
        this.f12593d = j2;
        this.f12594e = z;
        this.f12595f = z2;
        int length2 = str.length();
        if (1 > length2 || length2 >= 129) {
            fr2.m3618q("Failed requirement.");
            throw null;
        }
        if (j < 0) {
            fr2.m3618q("Failed requirement.");
            throw null;
        }
        if (str2 != null && (1 > (length = str2.length()) || length >= 513)) {
            fr2.m3618q("Failed requirement.");
            throw null;
        }
        if (0 > j2 || j2 >= 604800001) {
            fr2.m3618q("Failed requirement.");
            throw null;
        }
    }
}

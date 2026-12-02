package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class s62 {
    public static final r62 Companion = new r62();

    /* JADX INFO: renamed from: a */
    public final String f31660a;

    /* JADX INFO: renamed from: b */
    public final long f31661b;

    /* JADX INFO: renamed from: c */
    public final int f31662c;

    /* JADX INFO: renamed from: d */
    public final int f31663d;

    /* JADX INFO: renamed from: e */
    public final int f31664e;

    /* JADX INFO: renamed from: f */
    public final String f31665f;

    /* JADX INFO: renamed from: g */
    public final String f31666g;

    /* JADX INFO: renamed from: h */
    public final String f31667h;

    /* JADX INFO: renamed from: i */
    public final String f31668i;

    /* JADX INFO: renamed from: j */
    public final Integer f31669j;

    /* JADX INFO: renamed from: k */
    public final Integer f31670k;

    /* JADX INFO: renamed from: l */
    public final Integer f31671l;

    /* JADX INFO: renamed from: m */
    public final Integer f31672m;

    /* JADX INFO: renamed from: n */
    public final Long f31673n;

    /* JADX INFO: renamed from: o */
    public final Long f31674o;

    /* JADX INFO: renamed from: p */
    public final Long f31675p;

    /* JADX INFO: renamed from: q */
    public final Long f31676q;

    /* JADX INFO: renamed from: r */
    public final Long f31677r;

    /* JADX INFO: renamed from: s */
    public final Long f31678s;

    /* JADX INFO: renamed from: t */
    public final Long f31679t;

    /* JADX INFO: renamed from: u */
    public final b72 f31680u;

    public s62(int i, String str, long j, int i2, int i3, int i4, String str2, String str3, String str4, String str5, Integer num, Integer num2, Integer num3, Integer num4, Long l, Long l2, Long l3, Long l4, Long l5, Long l6, Long l7, b72 b72Var) {
        if (28 != (i & 28)) {
            s85.m9651F(i, 28, q62.f28423a.mo24e());
            throw null;
        }
        this.f31660a = (i & 1) == 0 ? f95.m3330B().toString() : str;
        if ((i & 2) == 0) {
            this.f31661b = c04.f3512a.mo6876m().m12c();
        } else {
            this.f31661b = j;
        }
        this.f31662c = i2;
        this.f31663d = i3;
        this.f31664e = i4;
        if ((i & 32) == 0) {
            this.f31665f = null;
        } else {
            this.f31665f = str2;
        }
        if ((i & 64) == 0) {
            this.f31666g = null;
        } else {
            this.f31666g = str3;
        }
        if ((i & 128) == 0) {
            this.f31667h = null;
        } else {
            this.f31667h = str4;
        }
        if ((i & 256) == 0) {
            this.f31668i = null;
        } else {
            this.f31668i = str5;
        }
        if ((i & 512) == 0) {
            this.f31669j = null;
        } else {
            this.f31669j = num;
        }
        if ((i & 1024) == 0) {
            this.f31670k = null;
        } else {
            this.f31670k = num2;
        }
        if ((i & 2048) == 0) {
            this.f31671l = null;
        } else {
            this.f31671l = num3;
        }
        if ((i & 4096) == 0) {
            this.f31672m = null;
        } else {
            this.f31672m = num4;
        }
        if ((i & 8192) == 0) {
            this.f31673n = null;
        } else {
            this.f31673n = l;
        }
        if ((i & 16384) == 0) {
            this.f31674o = null;
        } else {
            this.f31674o = l2;
        }
        if ((32768 & i) == 0) {
            this.f31675p = null;
        } else {
            this.f31675p = l3;
        }
        if ((65536 & i) == 0) {
            this.f31676q = null;
        } else {
            this.f31676q = l4;
        }
        if ((131072 & i) == 0) {
            this.f31677r = null;
        } else {
            this.f31677r = l5;
        }
        if ((262144 & i) == 0) {
            this.f31678s = null;
        } else {
            this.f31678s = l6;
        }
        if ((524288 & i) == 0) {
            this.f31679t = null;
        } else {
            this.f31679t = l7;
        }
        if ((i & 1048576) == 0) {
            this.f31680u = null;
        } else {
            this.f31680u = b72Var;
        }
    }

    /* JADX INFO: renamed from: a */
    public static s62 m9637a(s62 s62Var, String str, String str2, String str3, Integer num, Integer num2, Integer num3, b72 b72Var, int i) {
        String str4 = (i & 1) != 0 ? s62Var.f31660a : str;
        long j = s62Var.f31661b;
        int i2 = s62Var.f31662c;
        int i3 = s62Var.f31663d;
        int i4 = s62Var.f31664e;
        String str5 = (i & 32) != 0 ? s62Var.f31665f : str2;
        String str6 = (i & 64) != 0 ? s62Var.f31666g : str3;
        String str7 = s62Var.f31667h;
        String str8 = s62Var.f31668i;
        Integer num4 = (i & 512) != 0 ? s62Var.f31669j : num;
        Integer num5 = (i & 1024) != 0 ? s62Var.f31670k : num2;
        Integer num6 = (i & 2048) != 0 ? s62Var.f31671l : num3;
        Integer num7 = s62Var.f31672m;
        Long l = s62Var.f31673n;
        Long l2 = s62Var.f31674o;
        Long l3 = s62Var.f31675p;
        Long l4 = s62Var.f31676q;
        Long l5 = s62Var.f31677r;
        Long l6 = s62Var.f31678s;
        Long l7 = s62Var.f31679t;
        s62Var.getClass();
        str4.getClass();
        return new s62(str4, j, i2, i3, i4, str5, str6, str7, str8, num4, num5, num6, num7, l, l2, l3, l4, l5, l6, l7, b72Var);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s62)) {
            return false;
        }
        s62 s62Var = (s62) obj;
        return z14.m12812k(this.f31660a, s62Var.f31660a) && this.f31661b == s62Var.f31661b && this.f31662c == s62Var.f31662c && this.f31663d == s62Var.f31663d && this.f31664e == s62Var.f31664e && z14.m12812k(this.f31665f, s62Var.f31665f) && z14.m12812k(this.f31666g, s62Var.f31666g) && z14.m12812k(this.f31667h, s62Var.f31667h) && z14.m12812k(this.f31668i, s62Var.f31668i) && z14.m12812k(this.f31669j, s62Var.f31669j) && z14.m12812k(this.f31670k, s62Var.f31670k) && z14.m12812k(this.f31671l, s62Var.f31671l) && z14.m12812k(this.f31672m, s62Var.f31672m) && z14.m12812k(this.f31673n, s62Var.f31673n) && z14.m12812k(this.f31674o, s62Var.f31674o) && z14.m12812k(this.f31675p, s62Var.f31675p) && z14.m12812k(this.f31676q, s62Var.f31676q) && z14.m12812k(this.f31677r, s62Var.f31677r) && z14.m12812k(this.f31678s, s62Var.f31678s) && z14.m12812k(this.f31679t, s62Var.f31679t) && z14.m12812k(this.f31680u, s62Var.f31680u);
    }

    public final int hashCode() {
        int iM10160c = tc5.m10160c(this.f31664e, tc5.m10160c(this.f31663d, tc5.m10160c(this.f31662c, tc5.m10161d(this.f31660a.hashCode() * 31, 31, this.f31661b), 31), 31), 31);
        String str = this.f31665f;
        int iHashCode = (iM10160c + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f31666g;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f31667h;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f31668i;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Integer num = this.f31669j;
        int iHashCode5 = (iHashCode4 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.f31670k;
        int iHashCode6 = (iHashCode5 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.f31671l;
        int iHashCode7 = (iHashCode6 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.f31672m;
        int iHashCode8 = (iHashCode7 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Long l = this.f31673n;
        int iHashCode9 = (iHashCode8 + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.f31674o;
        int iHashCode10 = (iHashCode9 + (l2 == null ? 0 : l2.hashCode())) * 31;
        Long l3 = this.f31675p;
        int iHashCode11 = (iHashCode10 + (l3 == null ? 0 : l3.hashCode())) * 31;
        Long l4 = this.f31676q;
        int iHashCode12 = (iHashCode11 + (l4 == null ? 0 : l4.hashCode())) * 31;
        Long l5 = this.f31677r;
        int iHashCode13 = (iHashCode12 + (l5 == null ? 0 : l5.hashCode())) * 31;
        Long l6 = this.f31678s;
        int iHashCode14 = (iHashCode13 + (l6 == null ? 0 : l6.hashCode())) * 31;
        Long l7 = this.f31679t;
        int iHashCode15 = (iHashCode14 + (l7 == null ? 0 : l7.hashCode())) * 31;
        b72 b72Var = this.f31680u;
        return iHashCode15 + (b72Var != null ? b72Var.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbM10177t = tc5.m10177t(this.f31661b, "DiagnosticEvent(id=", this.f31660a, ", occurredAt=");
        sbM10177t.append(", category=");
        sbM10177t.append(this.f31662c);
        sbM10177t.append(", stage=");
        sbM10177t.append(this.f31663d);
        sbM10177t.append(", outcome=");
        sbM10177t.append(this.f31664e);
        sbM10177t.append(", attemptId=");
        sbM10177t.append(this.f31665f);
        ml1.m7235w(sbM10177t, ", requestId=", this.f31666g, ", trackId=", this.f31667h);
        sbM10177t.append(", host=");
        sbM10177t.append(this.f31668i);
        sbM10177t.append(", route=");
        sbM10177t.append(this.f31669j);
        sbM10177t.append(", httpStatus=");
        sbM10177t.append(this.f31670k);
        sbM10177t.append(", errorCode=");
        sbM10177t.append(this.f31671l);
        sbM10177t.append(", nativeCode=");
        sbM10177t.append(this.f31672m);
        sbM10177t.append(", durationMs=");
        sbM10177t.append(this.f31673n);
        sbM10177t.append(", dnsMs=");
        sbM10177t.append(this.f31674o);
        sbM10177t.append(", connectMs=");
        sbM10177t.append(this.f31675p);
        sbM10177t.append(", tlsMs=");
        sbM10177t.append(this.f31676q);
        sbM10177t.append(", firstByteMs=");
        sbM10177t.append(this.f31677r);
        sbM10177t.append(", receivedBytes=");
        sbM10177t.append(this.f31678s);
        sbM10177t.append(", totalBytes=");
        sbM10177t.append(this.f31679t);
        sbM10177t.append(", tls=");
        sbM10177t.append(this.f31680u);
        sbM10177t.append(")");
        return sbM10177t.toString();
    }

    public s62(String str, long j, int i, int i2, int i3, String str2, String str3, String str4, String str5, Integer num, Integer num2, Integer num3, Integer num4, Long l, Long l2, Long l3, Long l4, Long l5, Long l6, Long l7, b72 b72Var) {
        this.f31660a = str;
        this.f31661b = j;
        this.f31662c = i;
        this.f31663d = i2;
        this.f31664e = i3;
        this.f31665f = str2;
        this.f31666g = str3;
        this.f31667h = str4;
        this.f31668i = str5;
        this.f31669j = num;
        this.f31670k = num2;
        this.f31671l = num3;
        this.f31672m = num4;
        this.f31673n = l;
        this.f31674o = l2;
        this.f31675p = l3;
        this.f31676q = l4;
        this.f31677r = l5;
        this.f31678s = l6;
        this.f31679t = l7;
        this.f31680u = b72Var;
    }

    public s62(long j, int i, int i2, int i3, String str, String str2, String str3, String str4, Integer num, Integer num2, Integer num3, Integer num4, Long l, Long l2, Long l3, Long l4, Long l5, Long l6, Long l7, b72 b72Var, int i4) {
        this(f95.m3330B().toString(), (i4 & 2) != 0 ? c04.f3512a.mo6876m().m12c() : j, i, i2, i3, (i4 & 32) != 0 ? null : str, (i4 & 64) != 0 ? null : str2, (i4 & 128) != 0 ? null : str3, (i4 & 256) != 0 ? null : str4, (i4 & 512) != 0 ? null : num, (i4 & 1024) != 0 ? null : num2, (i4 & 2048) != 0 ? null : num3, (i4 & 4096) != 0 ? null : num4, (i4 & 8192) != 0 ? null : l, (i4 & 16384) != 0 ? null : l2, (32768 & i4) != 0 ? null : l3, (65536 & i4) != 0 ? null : l4, (131072 & i4) != 0 ? null : l5, (262144 & i4) != 0 ? null : l6, (524288 & i4) != 0 ? null : l7, (i4 & 1048576) != 0 ? null : b72Var);
    }
}

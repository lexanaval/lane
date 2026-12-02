package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class gb6 implements fe9 {
    public static final fb6 Companion = new fb6();

    /* JADX INFO: renamed from: m */
    public static final kf4[] f10817m;

    /* JADX INFO: renamed from: a */
    public final String f10818a;

    /* JADX INFO: renamed from: b */
    public final String f10819b;

    /* JADX INFO: renamed from: c */
    public final long f10820c;

    /* JADX INFO: renamed from: d */
    public final String f10821d;

    /* JADX INFO: renamed from: e */
    public final String f10822e;

    /* JADX INFO: renamed from: f */
    public final long f10823f;

    /* JADX INFO: renamed from: g */
    public final long f10824g;

    /* JADX INFO: renamed from: h */
    public final o86 f10825h;

    /* JADX INFO: renamed from: i */
    public final ra6 f10826i;

    /* JADX INFO: renamed from: j */
    public final String f10827j;

    /* JADX INFO: renamed from: k */
    public final C0563p5 f10828k;

    /* JADX INFO: renamed from: l */
    public final String f10829l;

    static {
        v96 v96Var = new v96((byte) 8);
        hj4 hj4Var = hj4.f12910j;
        f10817m = new kf4[]{null, null, null, null, null, null, null, o99.m7840K(hj4Var, v96Var), o99.m7840K(hj4Var, new v96((byte) 9)), null, null, null};
    }

    public /* synthetic */ gb6(int i, String str, String str2, long j, String str3, String str4, long j2, long j3, o86 o86Var, ra6 ra6Var, String str5, C0563p5 c0563p5, String str6) {
        if (2047 != (i & 2047)) {
            s85.m9651F(i, 2047, eb6.f7433a.mo24e());
            throw null;
        }
        this.f10818a = str;
        this.f10819b = str2;
        this.f10820c = j;
        this.f10821d = str3;
        this.f10822e = str4;
        this.f10823f = j2;
        this.f10824g = j3;
        this.f10825h = o86Var;
        this.f10826i = ra6Var;
        this.f10827j = str5;
        this.f10828k = c0563p5;
        if ((i & 2048) == 0) {
            this.f10829l = null;
        } else {
            this.f10829l = str6;
        }
    }

    @Override // p000.fe9
    /* JADX INFO: renamed from: a */
    public final long mo3485a() {
        return this.f10820c;
    }

    @Override // p000.fe9
    /* JADX INFO: renamed from: b */
    public final String mo3486b() {
        return this.f10818a;
    }

    @Override // p000.fe9
    /* JADX INFO: renamed from: c */
    public final String mo3487c() {
        return this.f10819b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gb6)) {
            return false;
        }
        gb6 gb6Var = (gb6) obj;
        return z14.m12812k(this.f10818a, gb6Var.f10818a) && z14.m12812k(this.f10819b, gb6Var.f10819b) && this.f10820c == gb6Var.f10820c && z14.m12812k(this.f10821d, gb6Var.f10821d) && z14.m12812k(this.f10822e, gb6Var.f10822e) && this.f10823f == gb6Var.f10823f && this.f10824g == gb6Var.f10824g && this.f10825h == gb6Var.f10825h && this.f10826i == gb6Var.f10826i && z14.m12812k(this.f10827j, gb6Var.f10827j) && z14.m12812k(this.f10828k, gb6Var.f10828k) && z14.m12812k(this.f10829l, gb6Var.f10829l);
    }

    public final int hashCode() {
        int iHashCode = (this.f10828k.hashCode() + wv8.m11684c((this.f10826i.hashCode() + ((this.f10825h.hashCode() + tc5.m10161d(tc5.m10161d(wv8.m11684c(wv8.m11684c(tc5.m10161d(wv8.m11684c(this.f10818a.hashCode() * 31, this.f10819b, 31), 31, this.f10820c), this.f10821d, 31), this.f10822e, 31), 31, this.f10823f), 31, this.f10824g)) * 31)) * 31, this.f10827j, 31)) * 31;
        String str = this.f10829l;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sbM7228p = ml1.m7228p("PlaybackSummaryEvent(eventId=", this.f10818a, ", sessionId=", this.f10819b, ", occurredAt=");
        tc5.m10181x(sbM7228p, this.f10820c, ", trackId=", this.f10821d);
        sbM7228p.append(", playbackId=");
        sbM7228p.append(this.f10822e);
        sbM7228p.append(", startedAt=");
        sbM7228p.append(this.f10823f);
        tc5.m10182y(sbM7228p, ", playedMs=", this.f10824g, ", endReason=");
        sbM7228p.append(this.f10825h);
        sbM7228p.append(", startedBy=");
        sbM7228p.append(this.f10826i);
        sbM7228p.append(", playbackToken=");
        sbM7228p.append(this.f10827j);
        sbM7228p.append(", context=");
        sbM7228p.append(this.f10828k);
        sbM7228p.append(", trackingToken=");
        return ov6.m8187o(sbM7228p, this.f10829l, ")");
    }

    public gb6(String str, String str2, long j, String str3, String str4, long j2, long j3, o86 o86Var, ra6 ra6Var, String str5, C0563p5 c0563p5, String str6) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        o86Var.getClass();
        ra6Var.getClass();
        str5.getClass();
        c0563p5.getClass();
        this.f10818a = str;
        this.f10819b = str2;
        this.f10820c = j;
        this.f10821d = str3;
        this.f10822e = str4;
        this.f10823f = j2;
        this.f10824g = j3;
        this.f10825h = o86Var;
        this.f10826i = ra6Var;
        this.f10827j = str5;
        this.f10828k = c0563p5;
        this.f10829l = str6;
    }
}

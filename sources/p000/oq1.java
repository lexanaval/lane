package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class oq1 {
    public static final nq1 Companion = new nq1();

    /* JADX INFO: renamed from: a */
    public final String f26070a;

    /* JADX INFO: renamed from: b */
    public final String f26071b;

    /* JADX INFO: renamed from: c */
    public final String f26072c;

    public /* synthetic */ oq1(int i, String str, String str2, String str3) {
        if (1 != (i & 1)) {
            s85.m9651F(i, 1, mq1.f22617a.mo24e());
            throw null;
        }
        this.f26070a = str;
        if ((i & 2) == 0) {
            this.f26071b = null;
        } else {
            this.f26071b = str2;
        }
        if ((i & 4) == 0) {
            this.f26072c = null;
        } else {
            this.f26072c = str3;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof oq1)) {
            return false;
        }
        oq1 oq1Var = (oq1) obj;
        return z14.m12812k(this.f26070a, oq1Var.f26070a) && z14.m12812k(this.f26071b, oq1Var.f26071b) && z14.m12812k(this.f26072c, oq1Var.f26072c);
    }

    public final int hashCode() {
        int iHashCode = this.f26070a.hashCode() * 31;
        String str = this.f26071b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f26072c;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        return ov6.m8187o(ml1.m7228p("CreateReply(text=", this.f26070a, ", attachment=", this.f26071b, ", replyToUserId="), this.f26072c, ")");
    }

    public oq1(String str, String str2, String str3) {
        str.getClass();
        this.f26070a = str;
        this.f26071b = str2;
        this.f26072c = str3;
    }
}

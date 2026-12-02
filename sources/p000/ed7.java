package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class ed7 {
    public static final dd7 Companion = new dd7();

    /* JADX INFO: renamed from: a */
    public final int f7551a;

    /* JADX INFO: renamed from: b */
    public final String f7552b;

    /* JADX INFO: renamed from: c */
    public final String f7553c;

    /* JADX INFO: renamed from: d */
    public final String f7554d;

    /* JADX INFO: renamed from: e */
    public final String f7555e;

    /* JADX INFO: renamed from: f */
    public final boolean f7556f;

    /* JADX INFO: renamed from: g */
    public final long f7557g;

    public /* synthetic */ ed7(int i, int i2, String str, String str2, String str3, String str4, boolean z, long j) {
        if (127 != (i & 127)) {
            s85.m9651F(i, 127, cd7.f4112a.mo24e());
            throw null;
        }
        this.f7551a = i2;
        this.f7552b = str;
        this.f7553c = str2;
        this.f7554d = str3;
        this.f7555e = str4;
        this.f7556f = z;
        this.f7557g = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ed7)) {
            return false;
        }
        ed7 ed7Var = (ed7) obj;
        return this.f7551a == ed7Var.f7551a && z14.m12812k(this.f7552b, ed7Var.f7552b) && z14.m12812k(this.f7553c, ed7Var.f7553c) && z14.m12812k(this.f7554d, ed7Var.f7554d) && z14.m12812k(this.f7555e, ed7Var.f7555e) && this.f7556f == ed7Var.f7556f && this.f7557g == ed7Var.f7557g;
    }

    public final int hashCode() {
        return Long.hashCode(this.f7557g) + wv8.m11683b(wv8.m11684c(wv8.m11684c(wv8.m11684c(wv8.m11684c(Integer.hashCode(this.f7551a) * 31, this.f7552b, 31), this.f7553c, 31), this.f7554d, 31), this.f7555e, 31), 31, this.f7556f);
    }

    public final String toString() {
        StringBuilder sbM7226n = ml1.m7226n(this.f7551a, "PushRegistrationReceipt(registrationVersion=", ", registrationId=", this.f7552b, ", installationId=");
        ml1.m7235w(sbM7226n, this.f7553c, ", provider=", this.f7554d, ", platform=");
        tc5.m10183z(sbM7226n, this.f7555e, ", enabled=", this.f7556f, ", revision=");
        return ml1.m7223k(this.f7557g, ")", sbM7226n);
    }
}

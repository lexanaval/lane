package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class ld7 {
    public static final kd7 Companion = new kd7();

    /* JADX INFO: renamed from: a */
    public final int f19609a;

    /* JADX INFO: renamed from: b */
    public final String f19610b;

    /* JADX INFO: renamed from: c */
    public final String f19611c;

    /* JADX INFO: renamed from: d */
    public final String f19612d;

    /* JADX INFO: renamed from: e */
    public final boolean f19613e;

    public /* synthetic */ ld7(int i, int i2, String str, String str2, String str3, boolean z) {
        if (31 != (i & 31)) {
            s85.m9651F(i, 31, jd7.f16078a.mo24e());
            throw null;
        }
        this.f19609a = i2;
        this.f19610b = str;
        this.f19611c = str2;
        this.f19612d = str3;
        this.f19613e = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ld7)) {
            return false;
        }
        ld7 ld7Var = (ld7) obj;
        return this.f19609a == ld7Var.f19609a && z14.m12812k(this.f19610b, ld7Var.f19610b) && z14.m12812k(this.f19611c, ld7Var.f19611c) && z14.m12812k(this.f19612d, ld7Var.f19612d) && this.f19613e == ld7Var.f19613e;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f19613e) + wv8.m11684c(wv8.m11684c(wv8.m11684c(Integer.hashCode(this.f19609a) * 31, this.f19610b, 31), this.f19611c, 31), this.f19612d, 31);
    }

    public final String toString() {
        return "PushRegistrationRequest(redacted)";
    }

    public ld7(String str) {
        str.getClass();
        this.f19609a = 2;
        this.f19610b = "fcm";
        this.f19611c = "android";
        this.f19612d = str;
        this.f19613e = true;
    }
}

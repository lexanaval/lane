package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class f26 {
    public static final e26 Companion = new e26();

    /* JADX INFO: renamed from: a */
    public final String f8753a;

    /* JADX INFO: renamed from: b */
    public final String f8754b;

    public /* synthetic */ f26(int i, String str, String str2) {
        if (3 != (i & 3)) {
            s85.m9651F(i, 3, d26.f5386a.mo24e());
            throw null;
        }
        this.f8753a = str;
        this.f8754b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f26)) {
            return false;
        }
        f26 f26Var = (f26) obj;
        return z14.m12812k(this.f8753a, f26Var.f8753a) && z14.m12812k(this.f8754b, f26Var.f8754b);
    }

    public final int hashCode() {
        return this.f8754b.hashCode() + (this.f8753a.hashCode() * 31);
    }

    public final String toString() {
        return tc5.m10170m("PersonalWaveBatchKey(waveId=", this.f8753a, ", cursor=", this.f8754b, ")");
    }

    public f26(String str, String str2) {
        str.getClass();
        str2.getClass();
        this.f8753a = str;
        this.f8754b = str2;
    }
}

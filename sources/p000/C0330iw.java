package p000;

/* JADX INFO: renamed from: iw */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class C0330iw {
    public static final C0295hw Companion = new C0295hw();

    /* JADX INFO: renamed from: a */
    public final String f15283a;

    /* JADX INFO: renamed from: b */
    public final String f15284b;

    public /* synthetic */ C0330iw(int i, String str, String str2) {
        if ((i & 1) == 0) {
            this.f15283a = null;
        } else {
            this.f15283a = str;
        }
        if ((i & 2) == 0) {
            this.f15284b = null;
        } else {
            this.f15284b = str2;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0330iw)) {
            return false;
        }
        C0330iw c0330iw = (C0330iw) obj;
        return z14.m12812k(this.f15283a, c0330iw.f15283a) && z14.m12812k(this.f15284b, c0330iw.f15284b);
    }

    public final int hashCode() {
        String str = this.f15283a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f15284b;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        return tc5.m10170m("ApiErrorBody(code=", this.f15283a, ", message=", this.f15284b, ")");
    }
}

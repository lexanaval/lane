package p000;

/* JADX INFO: renamed from: m6 */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0453m6 {

    /* JADX INFO: renamed from: a */
    public final String f20928a;

    /* JADX INFO: renamed from: b */
    public final String f20929b;

    public C0453m6(String str, String str2) {
        this.f20928a = str;
        this.f20929b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0453m6)) {
            return false;
        }
        C0453m6 c0453m6 = (C0453m6) obj;
        return this.f20928a.equals(c0453m6.f20928a) && z14.m12812k(this.f20929b, c0453m6.f20929b);
    }

    public final int hashCode() {
        int iHashCode = this.f20928a.hashCode() * 31;
        String str = this.f20929b;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return tc5.m10170m("ActivityDiagnostic(code=", this.f20928a, ", eventId=", this.f20929b, ")");
    }
}

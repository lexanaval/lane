package p000;

/* JADX INFO: renamed from: t6 */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class C0713t6 {
    public static final C0676s6 Companion = new C0676s6();

    /* JADX INFO: renamed from: a */
    public final String f33412a;

    /* JADX INFO: renamed from: b */
    public final String f33413b;

    public /* synthetic */ C0713t6(int i, String str, String str2) {
        if (3 != (i & 3)) {
            s85.m9651F(i, 3, C0639r6.f30045a.mo24e());
            throw null;
        }
        this.f33412a = str;
        this.f33413b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0713t6)) {
            return false;
        }
        C0713t6 c0713t6 = (C0713t6) obj;
        return z14.m12812k(this.f33412a, c0713t6.f33412a) && z14.m12812k(this.f33413b, c0713t6.f33413b);
    }

    public final int hashCode() {
        return this.f33413b.hashCode() + (this.f33412a.hashCode() * 31);
    }

    public final String toString() {
        return tc5.m10170m("ActivityEventRejection(eventId=", this.f33412a, ", code=", this.f33413b, ")");
    }
}

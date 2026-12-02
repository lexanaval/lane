package p000;

/* JADX INFO: renamed from: l9 */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class C0419l9 {
    public static final C0382k9 Companion = new C0382k9();

    /* JADX INFO: renamed from: a */
    public final String f19409a;

    /* JADX INFO: renamed from: b */
    public final String f19410b;

    /* JADX INFO: renamed from: c */
    public final String f19411c;

    public /* synthetic */ C0419l9(int i, String str, String str2, String str3) {
        if (7 != (i & 7)) {
            s85.m9651F(i, 7, C0344j9.f15909a.mo24e());
            throw null;
        }
        this.f19409a = str;
        this.f19410b = str2;
        this.f19411c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0419l9)) {
            return false;
        }
        C0419l9 c0419l9 = (C0419l9) obj;
        return z14.m12812k(this.f19409a, c0419l9.f19409a) && z14.m12812k(this.f19410b, c0419l9.f19410b) && z14.m12812k(this.f19411c, c0419l9.f19411c);
    }

    public final int hashCode() {
        return this.f19411c.hashCode() + wv8.m11684c(this.f19409a.hashCode() * 31, this.f19410b, 31);
    }

    public final String toString() {
        return ov6.m8187o(ml1.m7228p("ActorInfo(laneId=", this.f19409a, ", displayedName=", this.f19410b, ", avatarUrl="), this.f19411c, ")");
    }

    public C0419l9(String str, String str2, String str3) {
        tc5.m10180w(str, str2, str3);
        this.f19409a = str;
        this.f19410b = str2;
        this.f19411c = str3;
    }
}

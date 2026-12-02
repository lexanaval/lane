package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class yf0 {

    /* JADX INFO: renamed from: a */
    public String f41783a;

    /* JADX INFO: renamed from: b */
    public int f41784b;

    /* JADX INFO: renamed from: c */
    public String f41785c;

    /* JADX INFO: renamed from: d */
    public String f41786d;

    /* JADX INFO: renamed from: e */
    public long f41787e;

    /* JADX INFO: renamed from: f */
    public long f41788f;

    /* JADX INFO: renamed from: g */
    public String f41789g;

    /* JADX INFO: renamed from: h */
    public byte f41790h;

    /* JADX INFO: renamed from: a */
    public final zf0 m12631a() {
        if (this.f41790h == 3 && this.f41784b != 0) {
            return new zf0(this.f41783a, this.f41784b, this.f41785c, this.f41786d, this.f41787e, this.f41788f, this.f41789g);
        }
        StringBuilder sb = new StringBuilder();
        if (this.f41784b == 0) {
            sb.append(" registrationStatus");
        }
        if ((this.f41790h & 1) == 0) {
            sb.append(" expiresInSecs");
        }
        if ((this.f41790h & 2) == 0) {
            sb.append(" tokenCreationEpochInSecs");
        }
        b85.m951u(sb, "Missing required properties:");
        return null;
    }
}

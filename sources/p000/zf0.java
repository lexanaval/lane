package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class zf0 {

    /* JADX INFO: renamed from: h */
    public static final /* synthetic */ int f43268h = 0;

    /* JADX INFO: renamed from: a */
    public final String f43269a;

    /* JADX INFO: renamed from: b */
    public final int f43270b;

    /* JADX INFO: renamed from: c */
    public final String f43271c;

    /* JADX INFO: renamed from: d */
    public final String f43272d;

    /* JADX INFO: renamed from: e */
    public final long f43273e;

    /* JADX INFO: renamed from: f */
    public final long f43274f;

    /* JADX INFO: renamed from: g */
    public final String f43275g;

    static {
        byte b = (byte) (((byte) (0 | 2)) | 1);
        if (b == 3) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        if ((b & 1) == 0) {
            sb.append(" expiresInSecs");
        }
        if ((b & 2) == 0) {
            sb.append(" tokenCreationEpochInSecs");
        }
        b85.m951u(sb, "Missing required properties:");
    }

    public zf0(String str, int i, String str2, String str3, long j, long j2, String str4) {
        this.f43269a = str;
        this.f43270b = i;
        this.f43271c = str2;
        this.f43272d = str3;
        this.f43273e = j;
        this.f43274f = j2;
        this.f43275g = str4;
    }

    /* JADX INFO: renamed from: a */
    public final yf0 m12925a() {
        yf0 yf0Var = new yf0();
        yf0Var.f41783a = this.f43269a;
        yf0Var.f41784b = this.f43270b;
        yf0Var.f41785c = this.f43271c;
        yf0Var.f41786d = this.f43272d;
        yf0Var.f41787e = this.f43273e;
        yf0Var.f41788f = this.f43274f;
        yf0Var.f41789g = this.f43275g;
        yf0Var.f41790h = (byte) 3;
        return yf0Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zf0)) {
            return false;
        }
        zf0 zf0Var = (zf0) obj;
        String str = zf0Var.f43269a;
        String str2 = this.f43269a;
        if (str2 == null) {
            if (str != null) {
                return false;
            }
        } else if (!str2.equals(str)) {
            return false;
        }
        if (!ov6.m8173a(this.f43270b, zf0Var.f43270b)) {
            return false;
        }
        String str3 = zf0Var.f43271c;
        String str4 = this.f43271c;
        if (str4 == null) {
            if (str3 != null) {
                return false;
            }
        } else if (!str4.equals(str3)) {
            return false;
        }
        String str5 = zf0Var.f43272d;
        String str6 = this.f43272d;
        if (str6 == null) {
            if (str5 != null) {
                return false;
            }
        } else if (!str6.equals(str5)) {
            return false;
        }
        if (this.f43273e != zf0Var.f43273e || this.f43274f != zf0Var.f43274f) {
            return false;
        }
        String str7 = zf0Var.f43275g;
        String str8 = this.f43275g;
        if (str8 == null) {
            return str7 == null;
        }
        return str8.equals(str7);
    }

    public final int hashCode() {
        String str = this.f43269a;
        int iHashCode = ((((str == null ? 0 : str.hashCode()) ^ 1000003) * 1000003) ^ ov6.m8171B(this.f43270b)) * 1000003;
        String str2 = this.f43271c;
        int iHashCode2 = (iHashCode ^ (str2 == null ? 0 : str2.hashCode())) * 1000003;
        String str3 = this.f43272d;
        int iHashCode3 = (iHashCode2 ^ (str3 == null ? 0 : str3.hashCode())) * 1000003;
        long j = this.f43273e;
        int i = (iHashCode3 ^ ((int) ((j >>> 32) ^ j))) * 1000003;
        long j2 = this.f43274f;
        int i2 = (i ^ ((int) ((j2 >>> 32) ^ j2))) * 1000003;
        String str4 = this.f43275g;
        return i2 ^ (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("PersistedInstallationEntry{firebaseInstallationId=");
        sb.append(this.f43269a);
        sb.append(", registrationStatus=");
        int i = this.f43270b;
        if (i == 1) {
            str = "ATTEMPT_MIGRATION";
        } else if (i == 2) {
            str = "NOT_GENERATED";
        } else if (i == 3) {
            str = "UNREGISTERED";
        } else if (i != 4) {
            str = i != 5 ? "null" : "REGISTER_ERROR";
        } else {
            str = "REGISTERED";
        }
        sb.append(str);
        sb.append(", authToken=");
        sb.append(this.f43271c);
        sb.append(", refreshToken=");
        sb.append(this.f43272d);
        sb.append(", expiresInSecs=");
        sb.append(this.f43273e);
        sb.append(", tokenCreationEpochInSecs=");
        sb.append(this.f43274f);
        sb.append(", fisError=");
        return ov6.m8187o(sb, this.f43275g, "}");
    }
}

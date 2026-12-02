package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class f76 {

    /* JADX INFO: renamed from: a */
    public final String f8935a;

    /* JADX INFO: renamed from: b */
    public final r26 f8936b;

    /* JADX INFO: renamed from: c */
    public final String f8937c;

    public f76(String str, r26 r26Var, String str2) {
        str.getClass();
        r26Var.getClass();
        str2.getClass();
        this.f8935a = str;
        this.f8936b = r26Var;
        this.f8937c = str2;
    }

    /* JADX INFO: renamed from: a */
    public static f76 m3318a(f76 f76Var, r26 r26Var) {
        String str = f76Var.f8935a;
        String str2 = f76Var.f8937c;
        f76Var.getClass();
        str.getClass();
        str2.getClass();
        return new f76(str, r26Var, str2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f76)) {
            return false;
        }
        f76 f76Var = (f76) obj;
        return z14.m12812k(this.f8935a, f76Var.f8935a) && z14.m12812k(this.f8936b, f76Var.f8936b) && z14.m12812k(this.f8937c, f76Var.f8937c);
    }

    public final int hashCode() {
        return this.f8937c.hashCode() + ((this.f8936b.hashCode() + (this.f8935a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("OwnedPersonalWaveSession(ownerKey=");
        sb.append(this.f8935a);
        sb.append(", session=");
        sb.append(this.f8936b);
        sb.append(", storageOwnerKey=");
        return ov6.m8187o(sb, this.f8937c, ")");
    }
}

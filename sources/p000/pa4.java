package p000;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class pa4 {

    /* JADX INFO: renamed from: c */
    public static final String f26998c;

    /* JADX INFO: renamed from: d */
    public static final String f26999d;

    /* JADX INFO: renamed from: a */
    public final String f27000a;

    /* JADX INFO: renamed from: b */
    public final String f27001b;

    static {
        String str = fh9.f9454a;
        f26998c = "0";
        f26999d = "1";
    }

    public pa4(String str, String str2) {
        this.f27000a = fh9.m3529d(str);
        this.f27001b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && pa4.class == obj.getClass()) {
            pa4 pa4Var = (pa4) obj;
            if (Objects.equals(this.f27000a, pa4Var.f27000a) && Objects.equals(this.f27001b, pa4Var.f27001b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = this.f27001b.hashCode() * 31;
        String str = this.f27000a;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("{ lang=");
        sb.append(this.f27000a);
        sb.append(", '");
        return ov6.m8187o(sb, this.f27001b, "' }");
    }
}

package p000;

import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class zp8 {

    /* JADX INFO: renamed from: a */
    public final String f43730a;

    /* JADX INFO: renamed from: b */
    public final String f43731b;

    /* JADX INFO: renamed from: c */
    public final boolean f43732c;

    /* JADX INFO: renamed from: d */
    public final int f43733d;

    /* JADX INFO: renamed from: e */
    public final String f43734e;

    /* JADX INFO: renamed from: f */
    public final byte f43735f;

    /* JADX INFO: renamed from: g */
    public final byte f43736g;

    /* JADX WARN: Multi-variable type inference failed */
    public zp8(int i, int i2, String str, String str2, String str3, boolean z) {
        str.getClass();
        str2.getClass();
        this.f43730a = str;
        this.f43731b = str2;
        this.f43732c = z;
        this.f43733d = i;
        this.f43734e = str3;
        this.f43735f = i2;
        String upperCase = str2.toUpperCase(Locale.ROOT);
        upperCase.getClass();
        this.f43736g = nl8.m7641c0(upperCase, "INT", false) ? (byte) 3 : (nl8.m7641c0(upperCase, "CHAR", false) || nl8.m7641c0(upperCase, "CLOB", false) || nl8.m7641c0(upperCase, "TEXT", false)) ? (byte) 2 : nl8.m7641c0(upperCase, "BLOB", false) ? (byte) 5 : (nl8.m7641c0(upperCase, "REAL", false) || nl8.m7641c0(upperCase, "FLOA", false) || nl8.m7641c0(upperCase, "DOUB", false)) ? (byte) 4 : (byte) 1;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof zp8) {
                boolean z = this.f43733d > 0;
                zp8 zp8Var = (zp8) obj;
                byte b = zp8Var.f43735f;
                if (z == (zp8Var.f43733d > 0) && z14.m12812k(this.f43730a, zp8Var.f43730a) && this.f43732c == zp8Var.f43732c) {
                    String str = zp8Var.f43734e;
                    byte b2 = this.f43735f;
                    String str2 = this.f43734e;
                    if ((b2 != 1 || b != 2 || str2 == null || cr4.m2072h(str2, str)) && ((b2 != 2 || b != 1 || str == null || cr4.m2072h(str, str2)) && ((b2 == 0 || b2 != b || (str2 == null ? str == null : cr4.m2072h(str2, str))) && this.f43736g == zp8Var.f43736g))) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return (((((this.f43730a.hashCode() * 31) + this.f43736g) * 31) + (this.f43732c ? 1231 : 1237)) * 31) + this.f43733d;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("\n            |Column {\n            |   name = '");
        sb.append(this.f43730a);
        sb.append("',\n            |   type = '");
        sb.append(this.f43731b);
        sb.append("',\n            |   affinity = '");
        sb.append((int) this.f43736g);
        sb.append("',\n            |   notNull = '");
        sb.append(this.f43732c);
        sb.append("',\n            |   primaryKeyPosition = '");
        sb.append(this.f43733d);
        sb.append("',\n            |   defaultValue = '");
        String str = this.f43734e;
        if (str == null) {
            str = "undefined";
        }
        sb.append(str);
        sb.append("'\n            |}\n        ");
        return ol8.m8083I(ol8.m8085K(sb.toString()));
    }
}

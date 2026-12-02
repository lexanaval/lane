package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class yd6 {

    /* JADX INFO: renamed from: h */
    public static final int f41710h;

    /* JADX INFO: renamed from: a */
    public final e19 f41711a;

    /* JADX INFO: renamed from: b */
    public final e19 f41712b;

    /* JADX INFO: renamed from: c */
    public final String f41713c;

    /* JADX INFO: renamed from: d */
    public final s86 f41714d;

    /* JADX INFO: renamed from: e */
    public final String f41715e;

    /* JADX INFO: renamed from: f */
    public final e19 f41716f;

    /* JADX INFO: renamed from: g */
    public final r86 f41717g;

    static {
        byte b = r86.f30129c;
        List list = s86.f31793b;
        f41710h = 8;
    }

    public yd6(e19 e19Var, e19 e19Var2, String str, s86 s86Var, String str2, e19 e19Var3, r86 r86Var) {
        e19Var.getClass();
        s86Var.getClass();
        this.f41711a = e19Var;
        this.f41712b = e19Var2;
        this.f41713c = str;
        this.f41714d = s86Var;
        this.f41715e = str2;
        this.f41716f = e19Var3;
        this.f41717g = r86Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yd6)) {
            return false;
        }
        yd6 yd6Var = (yd6) obj;
        return this.f41711a == yd6Var.f41711a && this.f41712b == yd6Var.f41712b && z14.m12812k(this.f41713c, yd6Var.f41713c) && z14.m12812k(this.f41714d, yd6Var.f41714d) && z14.m12812k(this.f41715e, yd6Var.f41715e) && this.f41716f == yd6Var.f41716f && z14.m12812k(this.f41717g, yd6Var.f41717g);
    }

    public final int hashCode() {
        int iHashCode = this.f41711a.hashCode() * 31;
        e19 e19Var = this.f41712b;
        int iHashCode2 = (iHashCode + (e19Var == null ? 0 : e19Var.hashCode())) * 31;
        String str = this.f41713c;
        int iHashCode3 = (this.f41714d.f31794a.hashCode() + ((iHashCode2 + (str == null ? 0 : str.hashCode())) * 31)) * 31;
        String str2 = this.f41715e;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        e19 e19Var2 = this.f41716f;
        int iHashCode5 = (iHashCode4 + (e19Var2 == null ? 0 : e19Var2.hashCode())) * 31;
        r86 r86Var = this.f41717g;
        return iHashCode5 + (r86Var != null ? r86Var.hashCode() : 0);
    }

    public final String toString() {
        return "PlayerEffectsUiState(selected=" + this.f41711a + ", pending=" + this.f41712b + ", error=" + this.f41713c + ", equalizer=" + this.f41714d + ", trackId=" + this.f41715e + ", limitReachedEffect=" + this.f41716f + ", equalizerPreset=" + this.f41717g + ")";
    }
}

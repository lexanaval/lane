package p000;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class pe6 {

    /* JADX INFO: renamed from: a */
    public final ArrayList f27196a;

    /* JADX INFO: renamed from: b */
    public final boolean f27197b;

    /* JADX INFO: renamed from: c */
    public final String f27198c;

    /* JADX INFO: renamed from: d */
    public final String f27199d;

    public pe6(ArrayList arrayList, boolean z, String str, String str2) {
        str.getClass();
        this.f27196a = arrayList;
        this.f27197b = z;
        this.f27198c = str;
        this.f27199d = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pe6)) {
            return false;
        }
        pe6 pe6Var = (pe6) obj;
        return this.f27196a.equals(pe6Var.f27196a) && this.f27197b == pe6Var.f27197b && z14.m12812k(this.f27198c, pe6Var.f27198c) && z14.m12812k(this.f27199d, pe6Var.f27199d);
    }

    public final int hashCode() {
        int iM11684c = wv8.m11684c(wv8.m11683b(this.f27196a.hashCode() * 31, 31, this.f27197b), this.f27198c, 31);
        String str = this.f27199d;
        return iM11684c + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PlayerLyricsDocument(lines=");
        sb.append(this.f27196a);
        sb.append(", isSynced=");
        sb.append(this.f27197b);
        sb.append(", provider=");
        return ml1.m7225m(sb, this.f27198c, ", language=", this.f27199d, ")");
    }
}

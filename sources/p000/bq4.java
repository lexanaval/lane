package p000;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class bq4 {

    /* JADX INFO: renamed from: a */
    public final bs4 f3121a;

    /* JADX INFO: renamed from: b */
    public final String f3122b;

    /* JADX INFO: renamed from: c */
    public final ArrayList f3123c;

    public bq4(bs4 bs4Var, String str, ArrayList arrayList) {
        bs4Var.getClass();
        str.getClass();
        this.f3121a = bs4Var;
        this.f3122b = str;
        this.f3123c = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bq4)) {
            return false;
        }
        bq4 bq4Var = (bq4) obj;
        return z14.m12812k(this.f3121a, bq4Var.f3121a) && z14.m12812k(this.f3122b, bq4Var.f3122b) && this.f3123c.equals(bq4Var.f3123c);
    }

    public final int hashCode() {
        return this.f3123c.hashCode() + wv8.m11684c(this.f3121a.f3198i.hashCode() * 31, this.f3122b, 31);
    }

    public final String toString() {
        return "ListeningHistoryDay(date=" + this.f3121a + ", title=" + this.f3122b + ", entries=" + this.f3123c + ")";
    }
}

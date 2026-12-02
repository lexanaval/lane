package p000;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class jh3 {
    public static final ih3 Companion = new ih3();

    /* JADX INFO: renamed from: h */
    public static final kf4[] f16235h;

    /* JADX INFO: renamed from: a */
    public final String f16236a;

    /* JADX INFO: renamed from: b */
    public final String f16237b;

    /* JADX INFO: renamed from: c */
    public final String f16238c;

    /* JADX INFO: renamed from: d */
    public final List f16239d;

    /* JADX INFO: renamed from: e */
    public final ug3 f16240e;

    /* JADX INFO: renamed from: f */
    public final String f16241f;

    /* JADX INFO: renamed from: g */
    public final qh3 f16242g;

    static {
        yi7 yi7Var = zi7.Companion;
        f16235h = new kf4[]{null, null, null, o99.m7840K(hj4.f12910j, new xj2((byte) 27)), null, null, null};
    }

    public /* synthetic */ jh3(int i, String str, String str2, String str3, List list, ug3 ug3Var, String str4, qh3 qh3Var) {
        if (11 != (i & 11)) {
            s85.m9651F(i, 11, hh3.f12800a.mo24e());
            throw null;
        }
        this.f16236a = str;
        this.f16237b = str2;
        if ((i & 4) == 0) {
            this.f16238c = "mixed";
        } else {
            this.f16238c = str3;
        }
        this.f16239d = list;
        if ((i & 16) == 0) {
            this.f16240e = null;
        } else {
            this.f16240e = ug3Var;
        }
        if ((i & 32) == 0) {
            this.f16241f = "horizontal_list";
        } else {
            this.f16241f = str4;
        }
        if ((i & 64) == 0) {
            this.f16242g = null;
        } else {
            this.f16242g = qh3Var;
        }
    }

    /* JADX INFO: renamed from: a */
    public static jh3 m5697a(jh3 jh3Var, ArrayList arrayList, qh3 qh3Var, int i) {
        String str = jh3Var.f16236a;
        String str2 = jh3Var.f16237b;
        String str3 = jh3Var.f16238c;
        List list = arrayList;
        if ((i & 8) != 0) {
            list = jh3Var.f16239d;
        }
        List list2 = list;
        ug3 ug3Var = jh3Var.f16240e;
        String str4 = jh3Var.f16241f;
        if ((i & 64) != 0) {
            qh3Var = jh3Var.f16242g;
        }
        str.getClass();
        str2.getClass();
        str3.getClass();
        list2.getClass();
        str4.getClass();
        return new jh3(str, str2, str3, list2, ug3Var, str4, qh3Var);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jh3)) {
            return false;
        }
        jh3 jh3Var = (jh3) obj;
        return z14.m12812k(this.f16236a, jh3Var.f16236a) && z14.m12812k(this.f16237b, jh3Var.f16237b) && z14.m12812k(this.f16238c, jh3Var.f16238c) && z14.m12812k(this.f16239d, jh3Var.f16239d) && z14.m12812k(this.f16240e, jh3Var.f16240e) && z14.m12812k(this.f16241f, jh3Var.f16241f) && z14.m12812k(this.f16242g, jh3Var.f16242g);
    }

    public final int hashCode() {
        int iM11682a = wv8.m11682a(wv8.m11684c(wv8.m11684c(this.f16236a.hashCode() * 31, this.f16237b, 31), this.f16238c, 31), 31, this.f16239d);
        ug3 ug3Var = this.f16240e;
        int iM11684c = wv8.m11684c((iM11682a + (ug3Var == null ? 0 : ug3Var.hashCode())) * 31, this.f16241f, 31);
        qh3 qh3Var = this.f16242g;
        return iM11684c + (qh3Var != null ? qh3Var.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbM7228p = ml1.m7228p("HomeFeedSection(id=", this.f16236a, ", title=", this.f16237b, ", type=");
        sbM7228p.append(this.f16238c);
        sbM7228p.append(", content=");
        sbM7228p.append(this.f16239d);
        sbM7228p.append(", context=");
        sbM7228p.append(this.f16240e);
        sbM7228p.append(", renderType=");
        sbM7228p.append(this.f16241f);
        sbM7228p.append(", personalWave=");
        sbM7228p.append(this.f16242g);
        sbM7228p.append(")");
        return sbM7228p.toString();
    }

    public jh3(String str, String str2, String str3, List list, ug3 ug3Var, String str4, qh3 qh3Var) {
        this.f16236a = str;
        this.f16237b = str2;
        this.f16238c = str3;
        this.f16239d = list;
        this.f16240e = ug3Var;
        this.f16241f = str4;
        this.f16242g = qh3Var;
    }
}

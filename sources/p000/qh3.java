package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class qh3 {
    public static final ph3 Companion = new ph3();

    /* JADX INFO: renamed from: j */
    public static final kf4[] f28807j;

    /* JADX INFO: renamed from: a */
    public final String f28808a;

    /* JADX INFO: renamed from: b */
    public final String f28809b;

    /* JADX INFO: renamed from: c */
    public final String f28810c;

    /* JADX INFO: renamed from: d */
    public final String f28811d;

    /* JADX INFO: renamed from: e */
    public final long f28812e;

    /* JADX INFO: renamed from: f */
    public final long f28813f;

    /* JADX INFO: renamed from: g */
    public final zi7 f28814g;

    /* JADX INFO: renamed from: h */
    public final ti7 f28815h;

    /* JADX INFO: renamed from: i */
    public final List f28816i;

    static {
        yi7 yi7Var = zi7.Companion;
        xj2 xj2Var = new xj2((byte) 28);
        hj4 hj4Var = hj4.f12910j;
        f28807j = new kf4[]{null, null, null, null, null, null, null, o99.m7840K(hj4Var, xj2Var), o99.m7840K(hj4Var, new xj2((byte) 29))};
    }

    public /* synthetic */ qh3(int i, String str, String str2, String str3, String str4, long j, long j2, zi7 zi7Var, ti7 ti7Var, List list) {
        if (255 != (i & 255)) {
            s85.m9651F(i, 255, oh3.f25388a.mo24e());
            throw null;
        }
        this.f28808a = str;
        this.f28809b = str2;
        this.f28810c = str3;
        this.f28811d = str4;
        this.f28812e = j;
        this.f28813f = j2;
        this.f28814g = zi7Var;
        this.f28815h = ti7Var;
        if ((i & 256) == 0) {
            this.f28816i = wn2.f38991i;
        } else {
            this.f28816i = list;
        }
    }

    /* JADX INFO: renamed from: a */
    public static qh3 m8715a(qh3 qh3Var, ti7 ti7Var, List list, int i) {
        String str = qh3Var.f28808a;
        String str2 = qh3Var.f28809b;
        String str3 = qh3Var.f28810c;
        String str4 = qh3Var.f28811d;
        long j = qh3Var.f28812e;
        long j2 = qh3Var.f28813f;
        zi7 zi7Var = qh3Var.f28814g;
        if ((i & 128) != 0) {
            ti7Var = qh3Var.f28815h;
        }
        ti7 ti7Var2 = ti7Var;
        if ((i & 256) != 0) {
            list = qh3Var.f28816i;
        }
        List list2 = list;
        qh3Var.getClass();
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        zi7Var.getClass();
        ti7Var2.getClass();
        list2.getClass();
        return new qh3(str, str2, str3, str4, j, j2, zi7Var, ti7Var2, list2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qh3)) {
            return false;
        }
        qh3 qh3Var = (qh3) obj;
        return z14.m12812k(this.f28808a, qh3Var.f28808a) && z14.m12812k(this.f28809b, qh3Var.f28809b) && z14.m12812k(this.f28810c, qh3Var.f28810c) && z14.m12812k(this.f28811d, qh3Var.f28811d) && this.f28812e == qh3Var.f28812e && this.f28813f == qh3Var.f28813f && z14.m12812k(this.f28814g, qh3Var.f28814g) && this.f28815h == qh3Var.f28815h && z14.m12812k(this.f28816i, qh3Var.f28816i);
    }

    public final int hashCode() {
        return this.f28816i.hashCode() + ((this.f28815h.hashCode() + ((this.f28814g.hashCode() + tc5.m10161d(tc5.m10161d(wv8.m11684c(wv8.m11684c(wv8.m11684c(this.f28808a.hashCode() * 31, this.f28809b, 31), this.f28810c, 31), this.f28811d, 31), 31, this.f28812e), 31, this.f28813f)) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sbM7228p = ml1.m7228p("HomePersonalWave(id=", this.f28808a, ", period=", this.f28809b, ", timezone=");
        ml1.m7235w(sbM7228p, this.f28810c, ", greeting=", this.f28811d, ", periodStartedAt=");
        sbM7228p.append(this.f28812e);
        tc5.m10182y(sbM7228p, ", refreshAt=", this.f28813f, ", source=");
        sbM7228p.append(this.f28814g);
        sbM7228p.append(", mode=");
        sbM7228p.append(this.f28815h);
        sbM7228p.append(", artworks=");
        sbM7228p.append(this.f28816i);
        sbM7228p.append(")");
        return sbM7228p.toString();
    }

    public qh3(String str, String str2, String str3, String str4, long j, long j2, zi7 zi7Var, ti7 ti7Var, List list) {
        this.f28808a = str;
        this.f28809b = str2;
        this.f28810c = str3;
        this.f28811d = str4;
        this.f28812e = j;
        this.f28813f = j2;
        this.f28814g = zi7Var;
        this.f28815h = ti7Var;
        this.f28816i = list;
    }
}

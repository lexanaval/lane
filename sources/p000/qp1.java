package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class qp1 {
    public static final pp1 Companion = new pp1();

    /* JADX INFO: renamed from: a */
    public final String f29177a;

    /* JADX INFO: renamed from: b */
    public final String f29178b;

    /* JADX INFO: renamed from: c */
    public final d46 f29179c;

    public /* synthetic */ qp1(int i, String str, String str2, d46 d46Var) {
        if (7 != (i & 7)) {
            s85.m9651F(i, 7, op1.f26033a.mo24e());
            throw null;
        }
        this.f29177a = str;
        this.f29178b = str2;
        this.f29179c = d46Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qp1)) {
            return false;
        }
        qp1 qp1Var = (qp1) obj;
        return z14.m12812k(this.f29177a, qp1Var.f29177a) && z14.m12812k(this.f29178b, qp1Var.f29178b) && z14.m12812k(this.f29179c, qp1Var.f29179c);
    }

    public final int hashCode() {
        return this.f29179c.hashCode() + wv8.m11684c(this.f29177a.hashCode() * 31, this.f29178b, 31);
    }

    public final String toString() {
        StringBuilder sbM7228p = ml1.m7228p("CreatePlatformImportRequest(importId=", this.f29177a, ", platform=", this.f29178b, ", source=");
        sbM7228p.append(this.f29179c);
        sbM7228p.append(")");
        return sbM7228p.toString();
    }

    public qp1(String str, String str2, d46 d46Var) {
        str.getClass();
        this.f29177a = str;
        this.f29178b = str2;
        this.f29179c = d46Var;
    }
}

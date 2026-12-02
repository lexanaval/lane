package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class k42 {

    /* JADX INFO: renamed from: a */
    public final qd7 f17262a;

    /* JADX INFO: renamed from: b */
    public final byte f17263b;

    /* JADX INFO: renamed from: c */
    public final boolean f17264c;

    /* JADX WARN: Multi-variable type inference failed */
    public k42(qd7 qd7Var, int i, int i2) {
        this.f17262a = qd7Var;
        this.f17263b = i;
        this.f17264c = i2;
    }

    /* JADX INFO: renamed from: a */
    public static k42 m6018a(Class cls) {
        return new k42(1, 0, cls);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof k42)) {
            return false;
        }
        k42 k42Var = (k42) obj;
        return this.f17262a.equals(k42Var.f17262a) && this.f17263b == k42Var.f17263b && this.f17264c == k42Var.f17264c;
    }

    public final int hashCode() {
        return (((((this.f17262a.hashCode() ^ 1000003) * 1000003) ^ this.f17263b) * 1000003) ^ (this.f17264c ? 1 : 0)) == true ? 1 : 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String toString() {
        String str;
        String str2;
        StringBuilder sb = new StringBuilder("Dependency{anInterface=");
        sb.append(this.f17262a);
        sb.append(", type=");
        byte b = this.f17263b;
        if (b == 1) {
            str = "required";
        } else {
            str = b == 0 ? "optional" : "set";
        }
        sb.append(str);
        sb.append(", injection=");
        boolean z = this.f17264c;
        if (z == 0) {
            str2 = "direct";
        } else if (z == 1) {
            str2 = "provider";
        } else {
            if (z != 2) {
                throw new AssertionError(ov6.m8185m(z ? 1 : 0, "Unsupported injection: "));
            }
            str2 = "deferred";
        }
        return ov6.m8187o(sb, str2, "}");
    }

    public k42(int i, int i2, Class cls) {
        this(qd7.m8700a(cls), i, i2);
    }
}

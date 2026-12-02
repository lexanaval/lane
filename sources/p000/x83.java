package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public class x83 extends y51 implements w83, p64, i83 {

    /* JADX INFO: renamed from: o */
    public final byte f39951o;

    /* JADX WARN: Multi-variable type inference failed */
    public x83(int i, Object obj, Class cls, String str, String str2, int i2) {
        super(obj, cls, str, str2, (i2 & 1) == 1);
        this.f39951o = i;
    }

    @Override // p000.w83
    /* JADX INFO: renamed from: d */
    public final int mo7280d() {
        return this.f39951o;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.Object] */
    public final boolean equals(Object obj) {
        ?? r2;
        if (obj == this) {
            return true;
        }
        if (obj instanceof x83) {
            x83 x83Var = (x83) obj;
            return this.f41332l.equals(x83Var.f41332l) && this.f41333m.equals(x83Var.f41333m) && z14.m12812k(this.f41330j, x83Var.f41330j) && m12435h().equals(x83Var.m12435h());
        }
        if (!(obj instanceof x83)) {
            return false;
        }
        p64 p64Var = this.f41329i;
        if (p64Var == null) {
            mo8688e();
            this.f41329i = this;
            this = this;
        } else {
            r2 = p64Var;
        }
        return obj.equals(r2);
    }

    public final int hashCode() {
        m12435h();
        return this.f41333m.hashCode() + wv8.m11684c(m12435h().hashCode() * 31, this.f41332l, 31);
    }

    public final String toString() {
        p64 p64Var = this.f41329i;
        if (p64Var == null) {
            mo8688e();
            this.f41329i = this;
            p64Var = this;
        }
        if (p64Var != this) {
            return p64Var.toString();
        }
        String str = this.f41332l;
        return "<init>".equals(str) ? "constructor (Kotlin reflection is not available)" : ml1.m7224l("function ", str, " (Kotlin reflection is not available)");
    }

    public x83(int i, Class cls, String str, String str2, int i2) {
        this(i, x51.f39749i, cls, str, str2, i2);
    }
}

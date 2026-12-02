package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ra7 extends y51 implements z64 {

    /* JADX INFO: renamed from: o */
    public final boolean f30228o;

    public ra7(Object obj, Class cls, String str, String str2, int i) {
        super(obj, cls, str, str2, (i & 1) == 1);
        this.f30228o = false;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ra7) {
            ra7 ra7Var = (ra7) obj;
            return m12435h().equals(ra7Var.m12435h()) && this.f41332l.equals(ra7Var.f41332l) && this.f41333m.equals(ra7Var.f41333m) && z14.m12812k(this.f41330j, ra7Var.f41330j);
        }
        if (obj instanceof z64) {
            return obj.equals(m9227i());
        }
        return false;
    }

    public final int hashCode() {
        return this.f41333m.hashCode() + wv8.m11684c(m12435h().hashCode() * 31, this.f41332l, 31);
    }

    /* JADX INFO: renamed from: i */
    public final p64 m9227i() {
        if (this.f30228o) {
            return this;
        }
        p64 p64Var = this.f41329i;
        if (p64Var != null) {
            return p64Var;
        }
        p64 p64VarMo8688e = mo8688e();
        this.f41329i = p64VarMo8688e;
        return p64VarMo8688e;
    }

    /* JADX INFO: renamed from: j */
    public final z64 m9228j() {
        if (this.f30228o) {
            px7.m8575l("Kotlin reflection is not yet supported for synthetic Java properties. Please follow/upvote https://youtrack.jetbrains.com/issue/KT-55980");
            return null;
        }
        p64 p64VarM9227i = m9227i();
        if (p64VarM9227i != this) {
            return (z64) p64VarM9227i;
        }
        throw new dp1("Kotlin reflection implementation is not found at runtime. Make sure you have kotlin-reflect.jar in the classpath");
    }

    public final String toString() {
        p64 p64VarM9227i = m9227i();
        return p64VarM9227i != this ? p64VarM9227i.toString() : ov6.m8187o(new StringBuilder("property "), this.f41332l, " (Kotlin reflection is not available)");
    }
}

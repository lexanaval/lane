package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class r37 implements g48 {

    /* JADX INFO: renamed from: a */
    public final String f29920a;

    /* JADX INFO: renamed from: b */
    public final p37 f29921b;

    public r37(String str, p37 p37Var) {
        p37Var.getClass();
        this.f29920a = str;
        this.f29921b = p37Var;
    }

    @Override // p000.g48
    /* JADX INFO: renamed from: a */
    public final String mo3220a() {
        return this.f29920a;
    }

    /* JADX INFO: renamed from: b */
    public final void m9186b() {
        throw new IllegalStateException(ov6.m8187o(new StringBuilder("Primitive descriptor "), this.f29920a, " does not have elements"));
    }

    @Override // p000.g48
    /* JADX INFO: renamed from: d */
    public final int mo3926d(String str) {
        str.getClass();
        m9186b();
        throw null;
    }

    @Override // p000.g48
    /* JADX INFO: renamed from: e */
    public final yy4 mo536e() {
        return this.f29921b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r37)) {
            return false;
        }
        r37 r37Var = (r37) obj;
        return this.f29920a.equals(r37Var.f29920a) && z14.m12812k(this.f29921b, r37Var.f29921b);
    }

    @Override // p000.g48
    /* JADX INFO: renamed from: f */
    public final int mo3927f() {
        return 0;
    }

    @Override // p000.g48
    /* JADX INFO: renamed from: g */
    public final String mo3928g(int i) {
        m9186b();
        throw null;
    }

    public final int hashCode() {
        return (this.f29921b.hashCode() * 31) + this.f29920a.hashCode();
    }

    @Override // p000.g48
    /* JADX INFO: renamed from: i */
    public final List mo3930i(int i) {
        m9186b();
        throw null;
    }

    @Override // p000.g48
    /* JADX INFO: renamed from: j */
    public final g48 mo537j(int i) {
        m9186b();
        throw null;
    }

    @Override // p000.g48
    /* JADX INFO: renamed from: k */
    public final boolean mo3931k(int i) {
        m9186b();
        throw null;
    }

    public final String toString() {
        return tc5.m10172o(new StringBuilder("PrimitiveDescriptor("), this.f29920a, ')');
    }
}

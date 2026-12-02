package p000;

import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class h48 implements g48, i51 {

    /* JADX INFO: renamed from: a */
    public final g48 f12175a;

    /* JADX INFO: renamed from: b */
    public final String f12176b;

    /* JADX INFO: renamed from: c */
    public final Set f12177c;

    public h48(g48 g48Var) {
        g48Var.getClass();
        this.f12175a = g48Var;
        this.f12176b = g48Var.mo3220a() + '?';
        this.f12177c = iz1.m5365l(g48Var);
    }

    @Override // p000.g48
    /* JADX INFO: renamed from: a */
    public final String mo3220a() {
        return this.f12176b;
    }

    @Override // p000.i51
    /* JADX INFO: renamed from: b */
    public final Set mo4380b() {
        return this.f12177c;
    }

    @Override // p000.g48
    /* JADX INFO: renamed from: c */
    public final boolean mo3925c() {
        return true;
    }

    @Override // p000.g48
    /* JADX INFO: renamed from: d */
    public final int mo3926d(String str) {
        str.getClass();
        return this.f12175a.mo3926d(str);
    }

    @Override // p000.g48
    /* JADX INFO: renamed from: e */
    public final yy4 mo536e() {
        return this.f12175a.mo536e();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof h48) {
            return z14.m12812k(this.f12175a, ((h48) obj).f12175a);
        }
        return false;
    }

    @Override // p000.g48
    /* JADX INFO: renamed from: f */
    public final int mo3927f() {
        return this.f12175a.mo3927f();
    }

    @Override // p000.g48
    /* JADX INFO: renamed from: g */
    public final String mo3928g(int i) {
        return this.f12175a.mo3928g(i);
    }

    @Override // p000.g48
    public final List getAnnotations() {
        return this.f12175a.getAnnotations();
    }

    @Override // p000.g48
    /* JADX INFO: renamed from: h */
    public final boolean mo3929h() {
        return this.f12175a.mo3929h();
    }

    public final int hashCode() {
        return this.f12175a.hashCode() * 31;
    }

    @Override // p000.g48
    /* JADX INFO: renamed from: i */
    public final List mo3930i(int i) {
        return this.f12175a.mo3930i(i);
    }

    @Override // p000.g48
    /* JADX INFO: renamed from: j */
    public final g48 mo537j(int i) {
        return this.f12175a.mo537j(i);
    }

    @Override // p000.g48
    /* JADX INFO: renamed from: k */
    public final boolean mo3931k(int i) {
        return this.f12175a.mo3931k(i);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f12175a);
        sb.append('?');
        return sb.toString();
    }
}

package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class hn1 implements g48 {

    /* JADX INFO: renamed from: a */
    public final i48 f13050a;

    /* JADX INFO: renamed from: b */
    public final p91 f13051b;

    /* JADX INFO: renamed from: c */
    public final String f13052c;

    public hn1(i48 i48Var, p91 p91Var) {
        this.f13050a = i48Var;
        this.f13051b = p91Var;
        this.f13052c = i48Var.f13755a + '<' + p91Var.m8338d() + '>';
    }

    @Override // p000.g48
    /* JADX INFO: renamed from: a */
    public final String mo3220a() {
        return this.f13052c;
    }

    @Override // p000.g48
    /* JADX INFO: renamed from: c */
    public final boolean mo3925c() {
        return false;
    }

    @Override // p000.g48
    /* JADX INFO: renamed from: d */
    public final int mo3926d(String str) {
        str.getClass();
        return this.f13050a.mo3926d(str);
    }

    @Override // p000.g48
    /* JADX INFO: renamed from: e */
    public final yy4 mo536e() {
        return this.f13050a.f13756b;
    }

    public final boolean equals(Object obj) {
        hn1 hn1Var = obj instanceof hn1 ? (hn1) obj : null;
        return hn1Var != null && this.f13050a.equals(hn1Var.f13050a) && hn1Var.f13051b.equals(this.f13051b);
    }

    @Override // p000.g48
    /* JADX INFO: renamed from: f */
    public final int mo3927f() {
        return this.f13050a.f13757c;
    }

    @Override // p000.g48
    /* JADX INFO: renamed from: g */
    public final String mo3928g(int i) {
        return this.f13050a.f13760f[i];
    }

    @Override // p000.g48
    public final List getAnnotations() {
        return this.f13050a.f13758d;
    }

    @Override // p000.g48
    /* JADX INFO: renamed from: h */
    public final boolean mo3929h() {
        return false;
    }

    public final int hashCode() {
        return this.f13052c.hashCode() + (this.f13051b.hashCode() * 31);
    }

    @Override // p000.g48
    /* JADX INFO: renamed from: i */
    public final List mo3930i(int i) {
        return this.f13050a.f13762h[i];
    }

    @Override // p000.g48
    /* JADX INFO: renamed from: j */
    public final g48 mo537j(int i) {
        return this.f13050a.f13761g[i];
    }

    @Override // p000.g48
    /* JADX INFO: renamed from: k */
    public final boolean mo3931k(int i) {
        return this.f13050a.f13763i[i];
    }

    public final String toString() {
        return "ContextDescriptor(kClass: " + this.f13051b + ", original: " + this.f13050a + ')';
    }
}

package p000;

import java.lang.reflect.Method;
import java.util.concurrent.LinkedBlockingQueue;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class tn8 implements qt4 {

    /* JADX INFO: renamed from: i */
    public final String f34426i;

    /* JADX INFO: renamed from: j */
    public volatile qt4 f34427j;

    /* JADX INFO: renamed from: k */
    public Boolean f34428k;

    /* JADX INFO: renamed from: l */
    public Method f34429l;

    /* JADX INFO: renamed from: m */
    public mr2 f34430m;

    /* JADX INFO: renamed from: n */
    public final LinkedBlockingQueue f34431n;

    /* JADX INFO: renamed from: o */
    public final boolean f34432o;

    public tn8(String str, LinkedBlockingQueue linkedBlockingQueue, boolean z) {
        this.f34426i = str;
        this.f34431n = linkedBlockingQueue;
        this.f34432o = z;
    }

    @Override // p000.qt4
    /* JADX INFO: renamed from: a */
    public final boolean mo7281a() {
        return m10346j().mo7281a();
    }

    @Override // p000.qt4
    /* JADX INFO: renamed from: b */
    public final boolean mo7282b() {
        return m10346j().mo7282b();
    }

    @Override // p000.qt4
    /* JADX INFO: renamed from: c */
    public final boolean mo7283c() {
        return m10346j().mo7283c();
    }

    @Override // p000.qt4
    /* JADX INFO: renamed from: d */
    public final boolean mo7284d() {
        return m10346j().mo7284d();
    }

    @Override // p000.qt4
    /* JADX INFO: renamed from: e */
    public final boolean mo7285e() {
        return m10346j().mo7285e();
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return obj != null && tn8.class == obj.getClass() && this.f34426i.equals(((tn8) obj).f34426i);
        }
        return true;
    }

    @Override // p000.qt4
    /* JADX INFO: renamed from: f */
    public final void mo7286f(String str, Throwable th) {
        m10346j().mo7286f(str, th);
    }

    @Override // p000.qt4
    /* JADX INFO: renamed from: g */
    public final void mo7287g(String str) {
        m10346j().mo7287g(str);
    }

    @Override // p000.qt4
    /* JADX INFO: renamed from: h */
    public final void mo7288h(String str) {
        m10346j().mo7288h(str);
    }

    public final int hashCode() {
        return this.f34426i.hashCode();
    }

    @Override // p000.qt4
    /* JADX INFO: renamed from: i */
    public final boolean mo8934i(int i) {
        return m10346j().mo8934i(i);
    }

    /* JADX INFO: renamed from: j */
    public final qt4 m10346j() {
        if (this.f34427j != null) {
            return this.f34427j;
        }
        if (this.f34432o) {
            return yf5.f41814i;
        }
        mr2 mr2Var = this.f34430m;
        if (mr2Var != null) {
            return mr2Var;
        }
        LinkedBlockingQueue linkedBlockingQueue = this.f34431n;
        mr2 mr2Var2 = new mr2();
        mr2Var2.f22664i = this;
        mr2Var2.f22665j = linkedBlockingQueue;
        this.f34430m = mr2Var2;
        return mr2Var2;
    }

    /* JADX INFO: renamed from: k */
    public final boolean m10347k() {
        Boolean bool;
        Boolean bool2 = this.f34428k;
        if (bool2 != null) {
            return bool2.booleanValue();
        }
        try {
            this.f34429l = this.f34427j.getClass().getMethod("log", un8.class);
            bool = Boolean.TRUE;
            this.f34428k = bool;
        } catch (NoSuchMethodException unused) {
            bool = Boolean.FALSE;
            this.f34428k = bool;
        }
        return bool.booleanValue();
    }
}

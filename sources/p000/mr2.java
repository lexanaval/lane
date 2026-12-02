package p000;

import java.io.Serializable;
import java.util.concurrent.LinkedBlockingQueue;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class mr2 implements qt4, Serializable {

    /* JADX INFO: renamed from: i */
    public tn8 f22664i;

    /* JADX INFO: renamed from: j */
    public LinkedBlockingQueue f22665j;

    @Override // p000.qt4
    /* JADX INFO: renamed from: a */
    public final boolean mo7281a() {
        return true;
    }

    @Override // p000.qt4
    /* JADX INFO: renamed from: b */
    public final boolean mo7282b() {
        return true;
    }

    @Override // p000.qt4
    /* JADX INFO: renamed from: c */
    public final boolean mo7283c() {
        return true;
    }

    @Override // p000.qt4
    /* JADX INFO: renamed from: d */
    public final boolean mo7284d() {
        return true;
    }

    @Override // p000.qt4
    /* JADX INFO: renamed from: e */
    public final boolean mo7285e() {
        return true;
    }

    @Override // p000.qt4
    /* JADX INFO: renamed from: f */
    public final void mo7286f(String str, Throwable th) {
        m7289j(4);
    }

    @Override // p000.qt4
    /* JADX INFO: renamed from: g */
    public final void mo7287g(String str) {
        m7289j(2);
    }

    @Override // p000.qt4
    /* JADX INFO: renamed from: h */
    public final void mo7288h(String str) {
        m7289j(5);
    }

    /* JADX INFO: renamed from: j */
    public final void m7289j(int i) {
        un8 un8Var = new un8();
        System.currentTimeMillis();
        un8Var.f35932a = i;
        un8Var.f35933b = this.f22664i;
        Thread.currentThread().getName();
        this.f22665j.add(un8Var);
    }
}

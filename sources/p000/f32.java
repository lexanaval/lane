package p000;

import java.util.List;
import javax.net.ssl.SSLSocket;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class f32 implements ke8 {

    /* JADX INFO: renamed from: a */
    public final e32 f8774a;

    /* JADX INFO: renamed from: b */
    public ke8 f8775b;

    public f32(e32 e32Var) {
        this.f8774a = e32Var;
    }

    @Override // p000.ke8
    /* JADX INFO: renamed from: a */
    public final boolean mo3208a() {
        return true;
    }

    @Override // p000.ke8
    /* JADX INFO: renamed from: b */
    public final boolean mo3209b(SSLSocket sSLSocket) {
        return this.f8774a.mo2179b(sSLSocket);
    }

    @Override // p000.ke8
    /* JADX INFO: renamed from: c */
    public final String mo3210c(SSLSocket sSLSocket) {
        ke8 ke8VarM3296e = m3296e(sSLSocket);
        if (ke8VarM3296e != null) {
            return ke8VarM3296e.mo3210c(sSLSocket);
        }
        return null;
    }

    @Override // p000.ke8
    /* JADX INFO: renamed from: d */
    public final void mo3211d(SSLSocket sSLSocket, String str, List list) {
        ke8 ke8VarM3296e = m3296e(sSLSocket);
        if (ke8VarM3296e != null) {
            ke8VarM3296e.mo3211d(sSLSocket, str, list);
        }
    }

    /* JADX INFO: renamed from: e */
    public final synchronized ke8 m3296e(SSLSocket sSLSocket) {
        if (this.f8775b == null && this.f8774a.mo2179b(sSLSocket)) {
            this.f8775b = this.f8774a.mo2180h(sSLSocket);
        }
        return this.f8775b;
    }
}

package p000;

import javax.net.ssl.SSLSocket;
import org.conscrypt.Conscrypt;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class gl1 implements e32 {
    @Override // p000.e32
    /* JADX INFO: renamed from: b */
    public final boolean mo2179b(SSLSocket sSLSocket) {
        return il1.f14719b && Conscrypt.isConscrypt(sSLSocket);
    }

    @Override // p000.e32
    /* JADX INFO: renamed from: h */
    public final ke8 mo2180h(SSLSocket sSLSocket) {
        return new il1();
    }
}

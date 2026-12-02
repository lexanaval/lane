package p000;

import java.util.List;
import javax.net.ssl.SSLSocket;
import org.bouncycastle.jsse.BCSSLParameters;
import org.bouncycastle.jsse.BCSSLSocket;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ez0 implements ke8 {

    /* JADX INFO: renamed from: a */
    public static final cz0 f8606a = new cz0();

    /* JADX INFO: renamed from: b */
    public static final boolean f8607b;

    static {
        boolean z = false;
        try {
            Class.forName("org.bouncycastle.jsse.provider.BouncyCastleJsseProvider", false, dz0.class.getClassLoader());
            z = true;
        } catch (ClassNotFoundException unused) {
        }
        f8607b = z;
    }

    @Override // p000.ke8
    /* JADX INFO: renamed from: a */
    public final boolean mo3208a() {
        return f8607b;
    }

    @Override // p000.ke8
    /* JADX INFO: renamed from: b */
    public final boolean mo3209b(SSLSocket sSLSocket) {
        return false;
    }

    @Override // p000.ke8
    /* JADX INFO: renamed from: c */
    public final String mo3210c(SSLSocket sSLSocket) {
        String applicationProtocol = ((BCSSLSocket) sSLSocket).getApplicationProtocol();
        if (applicationProtocol == null || applicationProtocol.equals("")) {
            return null;
        }
        return applicationProtocol;
    }

    @Override // p000.ke8
    /* JADX INFO: renamed from: d */
    public final void mo3211d(SSLSocket sSLSocket, String str, List list) {
        if (mo3209b(sSLSocket)) {
            BCSSLSocket bCSSLSocket = (BCSSLSocket) sSLSocket;
            BCSSLParameters parameters = bCSSLSocket.getParameters();
            r36 r36Var = r36.f29918a;
            parameters.setApplicationProtocols((String[]) C0958zt.m13109m(list).toArray(new String[0]));
            bCSSLSocket.setParameters(parameters);
        }
    }
}

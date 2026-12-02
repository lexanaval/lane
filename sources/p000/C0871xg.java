package p000;

import android.net.ssl.SSLSockets;
import android.os.Build;
import java.io.IOException;
import java.util.List;
import javax.net.ssl.SSLParameters;
import javax.net.ssl.SSLSocket;

/* JADX INFO: renamed from: xg */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0871xg implements ke8 {
    @Override // p000.ke8
    /* JADX INFO: renamed from: a */
    public final boolean mo3208a() {
        r36 r36Var = r36.f29918a;
        return Build.VERSION.SDK_INT >= 29;
    }

    @Override // p000.ke8
    /* JADX INFO: renamed from: b */
    public final boolean mo3209b(SSLSocket sSLSocket) {
        return SSLSockets.isSupportedSocket(sSLSocket);
    }

    @Override // p000.ke8
    /* JADX INFO: renamed from: c */
    public final String mo3210c(SSLSocket sSLSocket) {
        try {
            String applicationProtocol = sSLSocket.getApplicationProtocol();
            if (applicationProtocol == null || applicationProtocol.equals("")) {
                return null;
            }
            return applicationProtocol;
        } catch (UnsupportedOperationException unused) {
            return null;
        }
    }

    @Override // p000.ke8
    /* JADX INFO: renamed from: d */
    public final void mo3211d(SSLSocket sSLSocket, String str, List list) throws IOException {
        try {
            SSLSockets.setUseSessionTickets(sSLSocket, true);
            SSLParameters sSLParameters = sSLSocket.getSSLParameters();
            r36 r36Var = r36.f29918a;
            sSLParameters.setApplicationProtocols((String[]) C0958zt.m13109m(list).toArray(new String[0]));
            sSLSocket.setSSLParameters(sSLParameters);
        } catch (IllegalArgumentException e) {
            throw new IOException("Android internal error", e);
        }
    }
}

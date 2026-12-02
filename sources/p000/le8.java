package p000;

import java.io.IOException;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.util.logging.Level;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class le8 extends p80 {

    /* JADX INFO: renamed from: n */
    public final Socket f19652n;

    public le8(Socket socket) {
        this.f19652n = socket;
    }

    @Override // p000.p80
    /* JADX INFO: renamed from: j */
    public final void mo6784j() {
        Socket socket = this.f19652n;
        try {
            socket.close();
        } catch (AssertionError e) {
            if (!or9.m8129a(e)) {
                throw e;
            }
            or9.f26153a.log(Level.WARNING, "Failed to close timed out socket " + socket, (Throwable) e);
        } catch (Exception e2) {
            or9.f26153a.log(Level.WARNING, "Failed to close timed out socket " + socket, (Throwable) e2);
        }
    }

    /* JADX INFO: renamed from: k */
    public final IOException m6785k(IOException iOException) {
        SocketTimeoutException socketTimeoutException = new SocketTimeoutException("timeout");
        if (iOException != null) {
            socketTimeoutException.initCause(iOException);
        }
        return socketTimeoutException;
    }
}

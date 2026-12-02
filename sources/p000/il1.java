package p000;

import java.util.List;
import javax.net.ssl.SSLSocket;
import org.conscrypt.Conscrypt;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class il1 implements ke8 {

    /* JADX INFO: renamed from: a */
    public static final gl1 f14718a = new gl1();

    /* JADX INFO: renamed from: b */
    public static final boolean f14719b;

    static {
        boolean z = false;
        try {
            Class.forName("org.conscrypt.Conscrypt$Version", false, hl1.class.getClassLoader());
            if (Conscrypt.isAvailable() && hl1.m4598a()) {
                z = true;
            }
        } catch (ClassNotFoundException | NoClassDefFoundError unused) {
        }
        f14719b = z;
    }

    @Override // p000.ke8
    /* JADX INFO: renamed from: a */
    public final boolean mo3208a() {
        return f14719b;
    }

    @Override // p000.ke8
    /* JADX INFO: renamed from: b */
    public final boolean mo3209b(SSLSocket sSLSocket) {
        return Conscrypt.isConscrypt(sSLSocket);
    }

    @Override // p000.ke8
    /* JADX INFO: renamed from: c */
    public final String mo3210c(SSLSocket sSLSocket) {
        if (mo3209b(sSLSocket)) {
            return Conscrypt.getApplicationProtocol(sSLSocket);
        }
        return null;
    }

    @Override // p000.ke8
    /* JADX INFO: renamed from: d */
    public final void mo3211d(SSLSocket sSLSocket, String str, List list) {
        if (mo3209b(sSLSocket)) {
            Conscrypt.setUseSessionTickets(sSLSocket, true);
            r36 r36Var = r36.f29918a;
            Conscrypt.setApplicationProtocols(sSLSocket, (String[]) C0958zt.m13109m(list).toArray(new String[0]));
        }
    }
}

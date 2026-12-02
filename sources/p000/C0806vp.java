package p000;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.List;
import javax.net.ssl.SSLSocket;

/* JADX INFO: renamed from: vp */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public class C0806vp implements ke8 {

    /* JADX INFO: renamed from: e */
    public static final C0769up f37388e = new C0769up(0);

    /* JADX INFO: renamed from: a */
    public final Class f37389a;

    /* JADX INFO: renamed from: b */
    public final Method f37390b;

    /* JADX INFO: renamed from: c */
    public final Method f37391c;

    /* JADX INFO: renamed from: d */
    public final Method f37392d;

    public C0806vp(Class cls) throws NoSuchMethodException {
        this.f37389a = cls;
        Method declaredMethod = cls.getDeclaredMethod("setUseSessionTickets", Boolean.TYPE);
        declaredMethod.getClass();
        this.f37390b = declaredMethod;
        cls.getMethod("setHostname", String.class);
        this.f37391c = cls.getMethod("getAlpnSelectedProtocol", null);
        this.f37392d = cls.getMethod("setAlpnProtocols", byte[].class);
    }

    @Override // p000.ke8
    /* JADX INFO: renamed from: a */
    public final boolean mo3208a() {
        return C0175en.f8006e;
    }

    @Override // p000.ke8
    /* JADX INFO: renamed from: b */
    public final boolean mo3209b(SSLSocket sSLSocket) {
        return this.f37389a.isInstance(sSLSocket);
    }

    @Override // p000.ke8
    /* JADX INFO: renamed from: c */
    public final String mo3210c(SSLSocket sSLSocket) {
        if (this.f37389a.isInstance(sSLSocket)) {
            try {
                byte[] bArr = (byte[]) this.f37391c.invoke(sSLSocket, null);
                if (bArr != null) {
                    return new String(bArr, z81.f43002a);
                }
            } catch (IllegalAccessException e) {
                throw new AssertionError(e);
            } catch (InvocationTargetException e2) {
                Throwable cause = e2.getCause();
                if (!(cause instanceof NullPointerException) || !z14.m12812k(((NullPointerException) cause).getMessage(), "ssl == null")) {
                    throw new AssertionError(e2);
                }
            }
        }
        return null;
    }

    @Override // p000.ke8
    /* JADX INFO: renamed from: d */
    public final void mo3211d(SSLSocket sSLSocket, String str, List list) {
        if (this.f37389a.isInstance(sSLSocket)) {
            try {
                this.f37390b.invoke(sSLSocket, Boolean.TRUE);
                Method method = this.f37392d;
                r36 r36Var = r36.f29918a;
                method.invoke(sSLSocket, C0958zt.m13110p(list));
            } catch (IllegalAccessException e) {
                throw new AssertionError(e);
            } catch (InvocationTargetException e2) {
                throw new AssertionError(e2);
            }
        }
    }
}

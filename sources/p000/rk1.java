package p000;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import javax.net.ssl.SSLSocket;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class rk1 {

    /* JADX INFO: renamed from: e */
    public static final rk1 f30664e;

    /* JADX INFO: renamed from: f */
    public static final rk1 f30665f;

    /* JADX INFO: renamed from: a */
    public final boolean f30666a;

    /* JADX INFO: renamed from: b */
    public final boolean f30667b;

    /* JADX INFO: renamed from: c */
    public final String[] f30668c;

    /* JADX INFO: renamed from: d */
    public final String[] f30669d;

    static {
        m91 m91Var = m91.f21057r;
        m91 m91Var2 = m91.f21058s;
        m91 m91Var3 = m91.f21059t;
        m91 m91Var4 = m91.f21051l;
        m91 m91Var5 = m91.f21053n;
        m91 m91Var6 = m91.f21052m;
        m91 m91Var7 = m91.f21054o;
        m91 m91Var8 = m91.f21056q;
        m91 m91Var9 = m91.f21055p;
        List listM13005E = zl5.m13005E(m91Var, m91Var2, m91Var3, m91Var4, m91Var5, m91Var6, m91Var7, m91Var8, m91Var9);
        List listM13005E2 = zl5.m13005E(m91Var, m91Var2, m91Var3, m91Var4, m91Var5, m91Var6, m91Var7, m91Var8, m91Var9, m91.f21049j, m91.f21050k, m91.f21047h, m91.f21048i, m91.f21045f, m91.f21046g, m91.f21044e);
        qk1 qk1Var = new qk1();
        m91[] m91VarArr = (m91[]) listM13005E.toArray(new m91[0]);
        qk1Var.m8741c((m91[]) Arrays.copyOf(m91VarArr, m91VarArr.length));
        sz8 sz8Var = sz8.f33137k;
        sz8 sz8Var2 = sz8.f33138l;
        qk1Var.m8742d(sz8Var, sz8Var2);
        qk1Var.f28917j = true;
        qk1Var.m8740a();
        qk1 qk1Var2 = new qk1();
        m91[] m91VarArr2 = (m91[]) listM13005E2.toArray(new m91[0]);
        qk1Var2.m8741c((m91[]) Arrays.copyOf(m91VarArr2, m91VarArr2.length));
        qk1Var2.m8742d(sz8Var, sz8Var2);
        qk1Var2.f28917j = true;
        f30664e = qk1Var2.m8740a();
        qk1 qk1Var3 = new qk1();
        m91[] m91VarArr3 = (m91[]) listM13005E2.toArray(new m91[0]);
        qk1Var3.m8741c((m91[]) Arrays.copyOf(m91VarArr3, m91VarArr3.length));
        qk1Var3.m8742d(sz8Var, sz8Var2, sz8.f33139m, sz8.f33140n);
        qk1Var3.f28917j = true;
        qk1Var3.m8740a();
        f30665f = new rk1(false, false, null, null);
    }

    public rk1(boolean z, boolean z2, String[] strArr, String[] strArr2) {
        this.f30666a = z;
        this.f30667b = z2;
        this.f30668c = strArr;
        this.f30669d = strArr2;
    }

    /* JADX INFO: renamed from: a */
    public final void m9304a(SSLSocket sSLSocket, boolean z) {
        String[] enabledProtocols;
        String[] enabledCipherSuites = sSLSocket.getEnabledCipherSuites();
        enabledCipherSuites.getClass();
        String[] strArr = this.f30668c;
        if (strArr != null) {
            enabledCipherSuites = ux9.m10827j(strArr, enabledCipherSuites, m91.f21042c);
        }
        String[] strArr2 = this.f30669d;
        if (strArr2 != null) {
            String[] enabledProtocols2 = sSLSocket.getEnabledProtocols();
            enabledProtocols2.getClass();
            enabledProtocols = ux9.m10827j(enabledProtocols2, strArr2, yh5.f41882j);
        } else {
            enabledProtocols = sSLSocket.getEnabledProtocols();
        }
        String[] supportedCipherSuites = sSLSocket.getSupportedCipherSuites();
        supportedCipherSuites.getClass();
        c03 c03Var = m91.f21042c;
        byte[] bArr = ux9.f36267a;
        int length = supportedCipherSuites.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                i = -1;
                break;
            } else if (c03Var.compare(supportedCipherSuites[i], "TLS_FALLBACK_SCSV") == 0) {
                break;
            } else {
                i++;
            }
        }
        if (z && i != -1) {
            String str = supportedCipherSuites[i];
            str.getClass();
            enabledCipherSuites.getClass();
            enabledCipherSuites = (String[]) Arrays.copyOf(enabledCipherSuites, enabledCipherSuites.length + 1);
            enabledCipherSuites[enabledCipherSuites.length - 1] = str;
        }
        String[] strArr3 = (String[]) Arrays.copyOf(enabledCipherSuites, enabledCipherSuites.length);
        boolean z2 = this.f30666a;
        if (!z2) {
            fr2.m3618q("no cipher suites for cleartext connections");
            return;
        }
        if (strArr3.length == 0) {
            fr2.m3618q("At least one cipher suite is required");
            return;
        }
        String[] strArr4 = (String[]) Arrays.copyOf(strArr3, strArr3.length);
        String[] strArr5 = (String[]) Arrays.copyOf(enabledProtocols, enabledProtocols.length);
        if (!z2) {
            fr2.m3618q("no TLS versions for cleartext connections");
            return;
        }
        if (strArr5.length == 0) {
            fr2.m3618q("At least one TLS version is required");
            return;
        }
        rk1 rk1Var = new rk1(z2, this.f30667b, strArr4, (String[]) Arrays.copyOf(strArr5, strArr5.length));
        if (rk1Var.m9306c() != null) {
            sSLSocket.setEnabledProtocols(rk1Var.f30669d);
        }
        if (rk1Var.m9305b() != null) {
            sSLSocket.setEnabledCipherSuites(rk1Var.f30668c);
        }
    }

    /* JADX INFO: renamed from: b */
    public final ArrayList m9305b() {
        String[] strArr = this.f30668c;
        if (strArr == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str : strArr) {
            arrayList.add(m91.f21041b.m10784t(str));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: c */
    public final ArrayList m9306c() {
        String[] strArr = this.f30669d;
        if (strArr == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str : strArr) {
            sz8.f33136j.getClass();
            arrayList.add(kj7.m6317b(str));
        }
        return arrayList;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof rk1)) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        rk1 rk1Var = (rk1) obj;
        boolean z = rk1Var.f30666a;
        boolean z2 = this.f30666a;
        if (z2 != z) {
            return false;
        }
        if (z2) {
            return Arrays.equals(this.f30668c, rk1Var.f30668c) && Arrays.equals(this.f30669d, rk1Var.f30669d) && this.f30667b == rk1Var.f30667b;
        }
        return true;
    }

    public final int hashCode() {
        if (!this.f30666a) {
            return 17;
        }
        String[] strArr = this.f30668c;
        int iHashCode = (527 + (strArr != null ? Arrays.hashCode(strArr) : 0)) * 31;
        String[] strArr2 = this.f30669d;
        return ((iHashCode + (strArr2 != null ? Arrays.hashCode(strArr2) : 0)) * 31) + (!this.f30667b ? 1 : 0);
    }

    public final String toString() {
        if (!this.f30666a) {
            return "ConnectionSpec()";
        }
        return "ConnectionSpec(cipherSuites=" + Objects.toString(m9305b(), "[all enabled]") + ", tlsVersions=" + Objects.toString(m9306c(), "[all enabled]") + ", supportsTlsExtensions=" + this.f30667b + ')';
    }
}

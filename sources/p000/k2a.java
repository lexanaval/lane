package p000;

import java.io.IOException;
import java.math.RoundingMode;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public class k2a {

    /* JADX INFO: renamed from: d */
    public static final i2a f17207d;

    /* JADX INFO: renamed from: a */
    public final h2a f17208a;

    /* JADX INFO: renamed from: b */
    public final Character f17209b;

    /* JADX INFO: renamed from: c */
    public volatile k2a f17210c;

    static {
        new j2a("base64()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/");
        new j2a("base64Url()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789-_");
        new k2a("base32()", "ABCDEFGHIJKLMNOPQRSTUVWXYZ234567");
        new k2a("base32Hex()", "0123456789ABCDEFGHIJKLMNOPQRSTUV");
        f17207d = new i2a(new h2a("base16()", new char[]{'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'}));
    }

    public k2a(h2a h2aVar, Character ch) {
        this.f17208a = h2aVar;
        if (ch != null) {
            byte[] bArr = h2aVar.f12102g;
            if (bArr.length > 61 && bArr[61] != -1) {
                fr2.m3618q(tt4.m10374I("Padding character %s was already in alphabet", ch));
                throw null;
            }
        }
        this.f17209b = ch;
    }

    /* JADX INFO: renamed from: a */
    public void mo4862a(StringBuilder sb, byte[] bArr, int i) {
        int i2 = 0;
        jt4.m5851G(0, i, bArr.length);
        while (i2 < i) {
            h2a h2aVar = this.f17208a;
            m5980b(sb, bArr, i2, Math.min(h2aVar.f12101f, i - i2));
            i2 += h2aVar.f12101f;
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m5980b(StringBuilder sb, byte[] bArr, int i, int i2) {
        jt4.m5851G(i, i + i2, bArr.length);
        h2a h2aVar = this.f17208a;
        int i3 = h2aVar.f12101f;
        int i4 = h2aVar.f12099d;
        if (i2 > i3) {
            px7.m8572i();
            return;
        }
        int i5 = 0;
        long j = 0;
        for (int i6 = 0; i6 < i2; i6++) {
            j = (j | ((long) (bArr[i + i6] & 255))) << 8;
        }
        int i7 = (i2 + 1) << 3;
        while (i5 < (i2 << 3)) {
            sb.append(h2aVar.f12097b[((int) (j >>> ((i7 - i4) - i5))) & h2aVar.f12098c]);
            i5 += i4;
        }
        if (this.f17209b != null) {
            while (i5 < (h2aVar.f12101f << 3)) {
                sb.append('=');
                i5 += i4;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final String m5981c(int i, byte[] bArr) {
        jt4.m5851G(0, i, bArr.length);
        h2a h2aVar = this.f17208a;
        int i2 = h2aVar.f12101f;
        RoundingMode roundingMode = RoundingMode.CEILING;
        StringBuilder sb = new StringBuilder(h2aVar.f12100e * nv4.m7741E(i, i2));
        try {
            mo4862a(sb, bArr, i);
            return sb.toString();
        } catch (IOException e) {
            throw new AssertionError(e);
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof k2a) {
            k2a k2aVar = (k2a) obj;
            if (this.f17208a.equals(k2aVar.f17208a) && Objects.equals(this.f17209b, k2aVar.f17209b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f17208a.hashCode() ^ Objects.hashCode(this.f17209b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BaseEncoding.");
        h2a h2aVar = this.f17208a;
        sb.append(h2aVar);
        if (8 % h2aVar.f12099d != 0) {
            Character ch = this.f17209b;
            if (ch == null) {
                sb.append(".omitPadding()");
            } else {
                sb.append(".withPadChar('");
                sb.append(ch);
                sb.append("')");
            }
        }
        return sb.toString();
    }

    public k2a(String str, String str2) {
        this(new h2a(str, str2.toCharArray()), (Character) '=');
    }
}

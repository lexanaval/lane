package p000;

import android.os.Bundle;
import android.util.Base64;
import android.util.Log;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class de7 implements jr1, o88, zd8, po1, ab1, on1 {

    /* JADX INFO: renamed from: j */
    public static de7 f6018j;

    /* JADX INFO: renamed from: k */
    public static de7 f6019k;

    /* JADX INFO: renamed from: l */
    public static final /* synthetic */ de7 f6020l = new de7(14);

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f6021i;

    public /* synthetic */ de7(byte b) {
        this.f6021i = b;
    }

    /* JADX INFO: renamed from: c */
    public static String m2371c() {
        UUID uuidRandomUUID = UUID.randomUUID();
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[17]);
        byteBufferWrap.putLong(uuidRandomUUID.getMostSignificantBits());
        byteBufferWrap.putLong(uuidRandomUUID.getLeastSignificantBits());
        byte[] bArrArray = byteBufferWrap.array();
        byte b = bArrArray[0];
        bArrArray[16] = b;
        bArrArray[0] = (byte) ((15 & b) | 112);
        return new String(Base64.encode(bArrArray, 11), Charset.defaultCharset()).substring(0, 22);
    }

    @Override // p000.o88
    /* JADX INFO: renamed from: a */
    public final ex2 mo2372a(dn8 dn8Var) {
        return new iw1(m88.f21013i, (byte) 5);
    }

    @Override // p000.ab1
    /* JADX INFO: renamed from: b */
    public final long mo213b() {
        return System.currentTimeMillis();
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0038 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:24:0x0039 A[RETURN] */
    @Override // p000.zd8
    /* JADX INFO: renamed from: h */
    public final boolean mo2373h(Object obj, Object obj2) {
        boolean z;
        fu8 fu8Var = (fu8) obj;
        fu8 fu8Var2 = (fu8) obj2;
        if (fu8Var == null) {
            z = true;
        } else {
            if (fu8Var2 != null) {
                if (fu8Var.f10045a == fu8Var2.f10045a && z14.m12812k(fu8Var.f10046b, fu8Var2.f10046b) && fu8Var.f10047c == fu8Var2.f10047c && fu8Var.f10048d == fu8Var2.f10048d && fu8Var.f10049e == fu8Var2.f10049e) {
                    return true;
                }
                return false;
            }
            z = false;
        }
        if (z ^ (fu8Var2 == null)) {
            return false;
        }
        return true;
    }

    @Override // p000.on1
    /* JADX INFO: renamed from: j */
    public final /* synthetic */ Object mo127j(z3a z3aVar) throws IOException {
        if (z3aVar.m12881i()) {
            return (Bundle) z3aVar.m12879g();
        }
        if (Log.isLoggable("Rpc", 3)) {
            Log.d("Rpc", "Error making request: ".concat(String.valueOf(z3aVar.m12878f())));
        }
        throw new IOException("SERVICE_NOT_AVAILABLE", z3aVar.m12878f());
    }

    public final String toString() {
        switch (this.f6021i) {
            case 2:
                int iHashCode = hashCode();
                vv6.m11125k(16);
                String string = Integer.toString(iHashCode, 16);
                string.getClass();
                return "CreationExtras.Key@" + string + '<' + fk7.m3566a(Bundle.class).m8338d() + '>';
            case 3:
            default:
                return super.toString();
            case 4:
                return "SharingStarted.Eagerly";
        }
    }
}

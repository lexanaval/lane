package p000;

import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import java.io.UnsupportedEncodingException;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class i3a extends cy9 implements IInterface {

    /* JADX INFO: renamed from: e */
    public final int f13699e;

    public i3a(byte[] bArr) {
        super("com.google.android.gms.common.internal.ICertData", (byte) 2);
        tt4.m10383i(bArr.length == 25);
        this.f13699e = Arrays.hashCode(bArr);
    }

    /* JADX INFO: renamed from: E0 */
    public static byte[] m4865E0(String str) {
        try {
            return str.getBytes("ISO-8859-1");
        } catch (UnsupportedEncodingException e) {
            throw new AssertionError(e);
        }
    }

    @Override // p000.cy9
    /* JADX INFO: renamed from: C0 */
    public final boolean mo2178C0(int i, Parcel parcel, Parcel parcel2) {
        if (i != 1) {
            if (i != 2) {
                return false;
            }
            parcel2.writeNoException();
            parcel2.writeInt(this.f13699e);
            return true;
        }
        ep5 ep5Var = new ep5(mo4866D0());
        parcel2.writeNoException();
        int i2 = a1a.f49a;
        parcel2.writeStrongBinder(ep5Var);
        return true;
    }

    /* JADX INFO: renamed from: D0 */
    public abstract byte[] mo4866D0();

    public final boolean equals(Object obj) {
        if (obj instanceof i3a) {
            try {
                i3a i3aVar = (i3a) obj;
                if (i3aVar.f13699e == this.f13699e) {
                    return Arrays.equals(mo4866D0(), new ep5(i3aVar.mo4866D0()).f8168e);
                }
            } catch (RemoteException e) {
                Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e);
                return false;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f13699e;
    }
}

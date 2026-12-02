package p000;

import android.os.BadParcelableException;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class cy9 extends Binder implements IInterface {

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ byte f5279d;

    public cy9(String str, byte b) {
        this.f5279d = b;
        switch (b) {
            case 1:
                attachInterface(this, str);
                break;
            case 2:
                attachInterface(this, str);
                break;
            default:
                attachInterface(this, str);
                break;
        }
    }

    /* JADX INFO: renamed from: z0 */
    public static void m2175z0(Parcel parcel) {
        int i = b1a.f1956a;
        int iDataAvail = parcel.dataAvail();
        if (iDataAvail <= 0) {
            return;
        }
        StringBuilder sb = new StringBuilder(String.valueOf(iDataAvail).length() + 45);
        sb.append("Parcel data not fully consumed, unread size: ");
        sb.append(iDataAvail);
        throw new BadParcelableException(sb.toString());
    }

    /* JADX INFO: renamed from: A0 */
    public boolean mo2176A0(int i, Parcel parcel, Parcel parcel2) {
        switch (i) {
            case 3:
                ly9.m7027b(parcel);
                break;
            case 4:
                ly9.m7027b(parcel);
                break;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
            default:
                return false;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                ly9.m7027b(parcel);
                break;
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                ly9.m7027b(parcel);
                break;
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                ez9 ez9Var = (ez9) ly9.m7026a(parcel, ez9.CREATOR);
                ly9.m7027b(parcel);
                ny9 ny9Var = (ny9) this;
                ny9Var.f24580f.post(new a93(ny9Var, ez9Var, false, (byte) 11));
                break;
            case 9:
                ly9.m7027b(parcel);
                break;
        }
        parcel2.writeNoException();
        return true;
    }

    /* JADX INFO: renamed from: B0 */
    public abstract boolean mo2177B0(int i, Parcel parcel, Parcel parcel2);

    /* JADX INFO: renamed from: C0 */
    public boolean mo2178C0(int i, Parcel parcel, Parcel parcel2) {
        return false;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        byte b = this.f5279d;
        return this;
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
        boolean zOnTransact;
        switch (this.f5279d) {
            case 0:
                if (i <= 16777215) {
                    parcel.enforceInterface(getInterfaceDescriptor());
                } else if (super.onTransact(i, parcel, parcel2, i2)) {
                    return true;
                }
                return mo2176A0(i, parcel, parcel2);
            case 1:
                if (i <= 16777215) {
                    parcel.enforceInterface(getInterfaceDescriptor());
                } else if (super.onTransact(i, parcel, parcel2, i2)) {
                    return true;
                }
                return mo2177B0(i, parcel, parcel2);
            case 2:
                if (i <= 16777215) {
                    parcel.enforceInterface(getInterfaceDescriptor());
                } else if (super.onTransact(i, parcel, parcel2, i2)) {
                    return true;
                }
                return mo2178C0(i, parcel, parcel2);
            default:
                if (i > 16777215) {
                    zOnTransact = super.onTransact(i, parcel, parcel2, i2);
                } else {
                    parcel.enforceInterface(getInterfaceDescriptor());
                    zOnTransact = false;
                }
                if (zOnTransact) {
                    return true;
                }
                m14 m14Var = (m14) this;
                switch (i) {
                    case 1:
                        Status status = (Status) b1a.m828a(parcel, Status.CREATOR);
                        w06 w06Var = (w06) b1a.m828a(parcel, w06.CREATOR);
                        m2175z0(parcel);
                        status.getClass();
                        tt4.m10373H(status, w06Var, m14Var.f20670e);
                        return true;
                    case 2:
                        Status status2 = (Status) b1a.m828a(parcel, Status.CREATOR);
                        m2175z0(parcel);
                        status2.getClass();
                        fr2.m3607c();
                        break;
                    case 3:
                        Status status3 = (Status) b1a.m828a(parcel, Status.CREATOR);
                        m2175z0(parcel);
                        status3.getClass();
                        fr2.m3607c();
                        break;
                    case 4:
                        Status status4 = (Status) b1a.m828a(parcel, Status.CREATOR);
                        m2175z0(parcel);
                        status4.getClass();
                        fr2.m3607c();
                        break;
                    case pv6.STRING_FIELD_NUMBER /* 5 */:
                        Status status5 = (Status) b1a.m828a(parcel, Status.CREATOR);
                        m2175z0(parcel);
                        status5.getClass();
                        fr2.m3607c();
                        break;
                    case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                        Status status6 = (Status) b1a.m828a(parcel, Status.CREATOR);
                        m2175z0(parcel);
                        status6.getClass();
                        fr2.m3607c();
                        break;
                    case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                        Status status7 = (Status) b1a.m828a(parcel, Status.CREATOR);
                        m2175z0(parcel);
                        status7.getClass();
                        throw new UnsupportedOperationException();
                    case pv6.BYTES_FIELD_NUMBER /* 8 */:
                        Status status8 = (Status) b1a.m828a(parcel, Status.CREATOR);
                        m2175z0(parcel);
                        status8.getClass();
                        fr2.m3607c();
                        break;
                    case 9:
                        Status status9 = (Status) b1a.m828a(parcel, Status.CREATOR);
                        m2175z0(parcel);
                        status9.getClass();
                        throw new UnsupportedOperationException();
                    case 10:
                        Status status10 = (Status) b1a.m828a(parcel, Status.CREATOR);
                        m2175z0(parcel);
                        status10.getClass();
                        throw new UnsupportedOperationException();
                    case 11:
                        Status status11 = (Status) b1a.m828a(parcel, Status.CREATOR);
                        m2175z0(parcel);
                        status11.getClass();
                        fr2.m3607c();
                        break;
                    case 12:
                        Status status12 = (Status) b1a.m828a(parcel, Status.CREATOR);
                        m2175z0(parcel);
                        status12.getClass();
                        fr2.m3607c();
                        break;
                    case 13:
                        Status status13 = (Status) b1a.m828a(parcel, Status.CREATOR);
                        m2175z0(parcel);
                        status13.getClass();
                        fr2.m3607c();
                        break;
                    case 14:
                        Status status14 = (Status) b1a.m828a(parcel, Status.CREATOR);
                        m2175z0(parcel);
                        status14.getClass();
                        fr2.m3607c();
                        break;
                    case 15:
                        Status status15 = (Status) b1a.m828a(parcel, Status.CREATOR);
                        m2175z0(parcel);
                        status15.getClass();
                        fr2.m3607c();
                        break;
                }
                return false;
        }
    }
}

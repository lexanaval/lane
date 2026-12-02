package p000;

import android.accounts.Account;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Scope;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class m3a implements Parcelable.Creator {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ byte f20793a;

    /* JADX INFO: renamed from: a */
    public static void m7103a(la3 la3Var, Parcel parcel, int i) {
        int iM5849E = jt4.m5849E(parcel, 20293);
        int i2 = la3Var.f19444i;
        jt4.m5848D(parcel, 1, 4);
        parcel.writeInt(i2);
        int i3 = la3Var.f19445j;
        jt4.m5848D(parcel, 2, 4);
        parcel.writeInt(i3);
        int i4 = la3Var.f19446k;
        jt4.m5848D(parcel, 3, 4);
        parcel.writeInt(i4);
        jt4.m5878z(parcel, 4, la3Var.f19447l);
        IBinder iBinder = la3Var.f19448m;
        if (iBinder != null) {
            int iM5849E2 = jt4.m5849E(parcel, 5);
            parcel.writeStrongBinder(iBinder);
            jt4.m5850F(parcel, iM5849E2);
        }
        jt4.m5845A(parcel, 6, la3Var.f19449n, i);
        jt4.m5875w(parcel, 7, la3Var.f19450o);
        jt4.m5877y(parcel, 8, la3Var.f19451p, i);
        jt4.m5845A(parcel, 10, la3Var.f19452q, i);
        jt4.m5845A(parcel, 11, la3Var.f19453r, i);
        boolean z = la3Var.f19454s;
        jt4.m5848D(parcel, 12, 4);
        parcel.writeInt(z ? 1 : 0);
        int i5 = la3Var.f19455t;
        jt4.m5848D(parcel, 13, 4);
        parcel.writeInt(i5);
        boolean z2 = la3Var.f19456u;
        jt4.m5848D(parcel, 14, 4);
        parcel.writeInt(z2 ? 1 : 0);
        jt4.m5878z(parcel, 15, la3Var.f19457v);
        jt4.m5850F(parcel, iM5849E);
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iM8923z = 0;
        switch (this.f20793a) {
            case 0:
                int iM8894J = qr4.m8894J(parcel);
                boolean zM8922y = false;
                boolean zM8922y2 = false;
                int iM8923z2 = 0;
                dt7 dt7Var = null;
                int[] iArrCreateIntArray = null;
                int[] iArrCreateIntArray2 = null;
                while (parcel.dataPosition() < iM8894J) {
                    int i = parcel.readInt();
                    switch ((char) i) {
                        case 1:
                            dt7Var = (dt7) qr4.m8908k(parcel, i, dt7.CREATOR);
                            break;
                        case 2:
                            zM8922y = qr4.m8922y(parcel, i);
                            break;
                        case 3:
                            zM8922y2 = qr4.m8922y(parcel, i);
                            break;
                        case 4:
                            int iM8886B = qr4.m8886B(parcel, i);
                            int iDataPosition = parcel.dataPosition();
                            if (iM8886B != 0) {
                                iArrCreateIntArray = parcel.createIntArray();
                                parcel.setDataPosition(iDataPosition + iM8886B);
                            } else {
                                iArrCreateIntArray = null;
                            }
                            break;
                        case pv6.STRING_FIELD_NUMBER /* 5 */:
                            iM8923z2 = qr4.m8923z(parcel, i);
                            break;
                        case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                            int iM8886B2 = qr4.m8886B(parcel, i);
                            int iDataPosition2 = parcel.dataPosition();
                            if (iM8886B2 != 0) {
                                iArrCreateIntArray2 = parcel.createIntArray();
                                parcel.setDataPosition(iDataPosition2 + iM8886B2);
                            } else {
                                iArrCreateIntArray2 = null;
                            }
                            break;
                        default:
                            qr4.m8889E(parcel, i);
                            break;
                    }
                }
                qr4.m8915r(parcel, iM8894J);
                return new uk1(dt7Var, zM8922y, zM8922y2, iArrCreateIntArray, iM8923z2, iArrCreateIntArray2);
            case 1:
                int iM8894J2 = qr4.m8894J(parcel);
                String strM8909l = null;
                int iM8923z3 = 0;
                while (parcel.dataPosition() < iM8894J2) {
                    int i2 = parcel.readInt();
                    char c = (char) i2;
                    if (c == 2) {
                        iM8923z = qr4.m8923z(parcel, i2);
                    } else if (c == 3) {
                        strM8909l = qr4.m8909l(parcel, i2);
                    } else if (c != 4) {
                        qr4.m8889E(parcel, i2);
                    } else {
                        iM8923z3 = qr4.m8923z(parcel, i2);
                    }
                }
                qr4.m8915r(parcel, iM8894J2);
                return new be0(iM8923z, strM8909l, iM8923z3);
            case 2:
                int iM8894J3 = qr4.m8894J(parcel);
                int iM8923z4 = 0;
                int iM8923z5 = 0;
                int iM8923z6 = 0;
                boolean zM8922y3 = false;
                int iM8923z7 = 0;
                boolean zM8922y4 = false;
                String strM8909l2 = null;
                IBinder iBinder = null;
                Account account = null;
                String strM8909l3 = null;
                Bundle bundle = new Bundle();
                Scope[] scopeArr = la3.f19442w;
                kt2[] kt2VarArr = la3.f19443x;
                kt2[] kt2VarArr2 = kt2VarArr;
                while (parcel.dataPosition() < iM8894J3) {
                    int i3 = parcel.readInt();
                    switch ((char) i3) {
                        case 1:
                            iM8923z4 = qr4.m8923z(parcel, i3);
                            break;
                        case 2:
                            iM8923z5 = qr4.m8923z(parcel, i3);
                            break;
                        case 3:
                            iM8923z6 = qr4.m8923z(parcel, i3);
                            break;
                        case 4:
                            strM8909l2 = qr4.m8909l(parcel, i3);
                            break;
                        case pv6.STRING_FIELD_NUMBER /* 5 */:
                            int iM8886B3 = qr4.m8886B(parcel, i3);
                            int iDataPosition3 = parcel.dataPosition();
                            if (iM8886B3 != 0) {
                                IBinder strongBinder = parcel.readStrongBinder();
                                parcel.setDataPosition(iDataPosition3 + iM8886B3);
                                iBinder = strongBinder;
                            } else {
                                iBinder = null;
                            }
                            break;
                        case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                            scopeArr = (Scope[]) qr4.m8910m(parcel, i3, Scope.CREATOR);
                            break;
                        case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                            bundle = qr4.m8906i(parcel, i3);
                            break;
                        case pv6.BYTES_FIELD_NUMBER /* 8 */:
                            account = (Account) qr4.m8908k(parcel, i3, Account.CREATOR);
                            break;
                        case '\t':
                        default:
                            qr4.m8889E(parcel, i3);
                            break;
                        case '\n':
                            kt2VarArr = (kt2[]) qr4.m8910m(parcel, i3, kt2.CREATOR);
                            break;
                        case 11:
                            kt2VarArr2 = (kt2[]) qr4.m8910m(parcel, i3, kt2.CREATOR);
                            break;
                        case '\f':
                            zM8922y3 = qr4.m8922y(parcel, i3);
                            break;
                        case '\r':
                            iM8923z7 = qr4.m8923z(parcel, i3);
                            break;
                        case 14:
                            zM8922y4 = qr4.m8922y(parcel, i3);
                            break;
                        case 15:
                            strM8909l3 = qr4.m8909l(parcel, i3);
                            break;
                    }
                }
                qr4.m8915r(parcel, iM8894J3);
                return new la3(iM8923z4, iM8923z5, iM8923z6, strM8909l2, iBinder, scopeArr, bundle, account, kt2VarArr, kt2VarArr2, zM8922y3, iM8923z7, zM8922y4, strM8909l3);
            case 3:
                try {
                    return ar2.m549a(parcel.readInt());
                } catch (yq2 e) {
                    throw new IllegalArgumentException(e);
                }
            default:
                int iM8894J4 = qr4.m8894J(parcel);
                int iM8923z8 = 0;
                String strM8909l4 = null;
                String strM8909l5 = null;
                String strM8909l6 = null;
                String strM8909l7 = null;
                String strM8909l8 = null;
                String strM8909l9 = null;
                while (parcel.dataPosition() < iM8894J4) {
                    int i4 = parcel.readInt();
                    switch ((char) i4) {
                        case 1:
                            strM8909l4 = qr4.m8909l(parcel, i4);
                            break;
                        case 2:
                            strM8909l5 = qr4.m8909l(parcel, i4);
                            break;
                        case 3:
                            strM8909l6 = qr4.m8909l(parcel, i4);
                            break;
                        case 4:
                            strM8909l7 = qr4.m8909l(parcel, i4);
                            break;
                        case pv6.STRING_FIELD_NUMBER /* 5 */:
                            strM8909l8 = qr4.m8909l(parcel, i4);
                            break;
                        case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                            iM8923z8 = qr4.m8923z(parcel, i4);
                            break;
                        case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                            strM8909l9 = qr4.m8909l(parcel, i4);
                            break;
                        default:
                            qr4.m8889E(parcel, i4);
                            break;
                    }
                }
                qr4.m8915r(parcel, iM8894J4);
                return new cl7(iM8923z8, strM8909l4, strM8909l5, strM8909l6, strM8909l7, strM8909l8, strM8909l9);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        switch (this.f20793a) {
            case 0:
                return new uk1[i];
            case 1:
                return new be0[i];
            case 2:
                return new la3[i];
            case 3:
                return new ar2[i];
            default:
                return new cl7[i];
        }
    }
}

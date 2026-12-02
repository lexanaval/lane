package p000;

import android.accounts.Account;
import android.app.PendingIntent;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.auth.api.signin.SignInAccount;
import com.google.android.gms.auth.api.signin.internal.SignInConfiguration;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.api.Status;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class kz9 implements Parcelable.Creator {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ byte f18872a;

    public /* synthetic */ kz9(byte b) {
        this.f18872a = b;
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iM8923z = 0;
        int iM8923z2 = 0;
        boolean zM8922y = false;
        boolean zM8922y2 = false;
        int iM8923z3 = 0;
        int iM8923z4 = 0;
        int iM8923z5 = 0;
        int iM8923z6 = 0;
        boolean zM8922y3 = false;
        boolean zM8922y4 = false;
        boolean zM8922y5 = false;
        Account account = null;
        Bundle bundleM8906i = null;
        String strM8909l = null;
        String strM8909l2 = null;
        ArrayList arrayListM8911n = null;
        Intent intent = null;
        String strM8909l3 = null;
        byte[] bArrM8907j = null;
        String strM8909l4 = null;
        PendingIntent pendingIntent = null;
        GoogleSignInAccount googleSignInAccount = null;
        switch (this.f18872a) {
            case 0:
                int iM8894J = qr4.m8894J(parcel);
                int iM8923z7 = 0;
                GoogleSignInAccount googleSignInAccount2 = null;
                while (parcel.dataPosition() < iM8894J) {
                    int i = parcel.readInt();
                    char c = (char) i;
                    if (c == 1) {
                        iM8923z = qr4.m8923z(parcel, i);
                    } else if (c == 2) {
                        account = (Account) qr4.m8908k(parcel, i, Account.CREATOR);
                    } else if (c == 3) {
                        iM8923z7 = qr4.m8923z(parcel, i);
                    } else if (c != 4) {
                        qr4.m8889E(parcel, i);
                    } else {
                        googleSignInAccount2 = (GoogleSignInAccount) qr4.m8908k(parcel, i, GoogleSignInAccount.CREATOR);
                    }
                }
                qr4.m8915r(parcel, iM8894J);
                return new jz9(iM8923z, account, iM8923z7, googleSignInAccount2);
            case 1:
                int iM8894J2 = qr4.m8894J(parcel);
                int iM8923z8 = 0;
                boolean zM8922y6 = false;
                boolean zM8922y7 = false;
                IBinder strongBinder = null;
                ok1 ok1Var = null;
                while (parcel.dataPosition() < iM8894J2) {
                    int i2 = parcel.readInt();
                    char c2 = (char) i2;
                    if (c2 == 1) {
                        iM8923z8 = qr4.m8923z(parcel, i2);
                    } else if (c2 == 2) {
                        int iM8886B = qr4.m8886B(parcel, i2);
                        int iDataPosition = parcel.dataPosition();
                        if (iM8886B == 0) {
                            strongBinder = null;
                        } else {
                            strongBinder = parcel.readStrongBinder();
                            parcel.setDataPosition(iDataPosition + iM8886B);
                        }
                    } else if (c2 == 3) {
                        ok1Var = (ok1) qr4.m8908k(parcel, i2, ok1.CREATOR);
                    } else if (c2 == 4) {
                        zM8922y6 = qr4.m8922y(parcel, i2);
                    } else if (c2 != 5) {
                        qr4.m8889E(parcel, i2);
                    } else {
                        zM8922y7 = qr4.m8922y(parcel, i2);
                    }
                }
                qr4.m8915r(parcel, iM8894J2);
                return new lz9(iM8923z8, strongBinder, ok1Var, zM8922y6, zM8922y7);
            case 2:
                int iM8894J3 = qr4.m8894J(parcel);
                String strM8909l5 = "";
                String strM8909l6 = "";
                while (parcel.dataPosition() < iM8894J3) {
                    int i3 = parcel.readInt();
                    char c3 = (char) i3;
                    if (c3 == 4) {
                        strM8909l5 = qr4.m8909l(parcel, i3);
                    } else if (c3 == 7) {
                        googleSignInAccount = (GoogleSignInAccount) qr4.m8908k(parcel, i3, GoogleSignInAccount.CREATOR);
                    } else if (c3 != '\b') {
                        qr4.m8889E(parcel, i3);
                    } else {
                        strM8909l6 = qr4.m8909l(parcel, i3);
                    }
                }
                qr4.m8915r(parcel, iM8894J3);
                return new SignInAccount(strM8909l5, googleSignInAccount, strM8909l6);
            case 3:
                int iM8894J4 = qr4.m8894J(parcel);
                boolean zM8922y8 = false;
                int iM8923z9 = 0;
                boolean zM8922y9 = false;
                ex0 ex0Var = null;
                bx0 bx0Var = null;
                String strM8909l7 = null;
                dx0 dx0Var = null;
                cx0 cx0Var = null;
                while (parcel.dataPosition() < iM8894J4) {
                    int i4 = parcel.readInt();
                    switch ((char) i4) {
                        case 1:
                            ex0Var = (ex0) qr4.m8908k(parcel, i4, ex0.CREATOR);
                            break;
                        case 2:
                            bx0Var = (bx0) qr4.m8908k(parcel, i4, bx0.CREATOR);
                            break;
                        case 3:
                            strM8909l7 = qr4.m8909l(parcel, i4);
                            break;
                        case 4:
                            zM8922y8 = qr4.m8922y(parcel, i4);
                            break;
                        case pv6.STRING_FIELD_NUMBER /* 5 */:
                            iM8923z9 = qr4.m8923z(parcel, i4);
                            break;
                        case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                            dx0Var = (dx0) qr4.m8908k(parcel, i4, dx0.CREATOR);
                            break;
                        case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                            cx0Var = (cx0) qr4.m8908k(parcel, i4, cx0.CREATOR);
                            break;
                        case pv6.BYTES_FIELD_NUMBER /* 8 */:
                            zM8922y9 = qr4.m8922y(parcel, i4);
                            break;
                        default:
                            qr4.m8889E(parcel, i4);
                            break;
                    }
                }
                qr4.m8915r(parcel, iM8894J4);
                return new fx0(ex0Var, bx0Var, strM8909l7, zM8922y8, iM8923z9, dx0Var, cx0Var, zM8922y9);
            case 4:
                int iM8894J5 = qr4.m8894J(parcel);
                while (parcel.dataPosition() < iM8894J5) {
                    int i5 = parcel.readInt();
                    if (((char) i5) != 1) {
                        qr4.m8889E(parcel, i5);
                    } else {
                        pendingIntent = (PendingIntent) qr4.m8908k(parcel, i5, PendingIntent.CREATOR);
                    }
                }
                qr4.m8915r(parcel, iM8894J5);
                return new gx0(pendingIntent);
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                int iM8894J6 = qr4.m8894J(parcel);
                boolean zM8922y10 = false;
                int iM8923z10 = 0;
                String strM8909l8 = null;
                String strM8909l9 = null;
                String strM8909l10 = null;
                String strM8909l11 = null;
                while (parcel.dataPosition() < iM8894J6) {
                    int i6 = parcel.readInt();
                    switch ((char) i6) {
                        case 1:
                            strM8909l8 = qr4.m8909l(parcel, i6);
                            break;
                        case 2:
                            strM8909l9 = qr4.m8909l(parcel, i6);
                            break;
                        case 3:
                            strM8909l10 = qr4.m8909l(parcel, i6);
                            break;
                        case 4:
                            strM8909l11 = qr4.m8909l(parcel, i6);
                            break;
                        case pv6.STRING_FIELD_NUMBER /* 5 */:
                            zM8922y10 = qr4.m8922y(parcel, i6);
                            break;
                        case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                            iM8923z10 = qr4.m8923z(parcel, i6);
                            break;
                        default:
                            qr4.m8889E(parcel, i6);
                            break;
                    }
                }
                qr4.m8915r(parcel, iM8894J6);
                return new ma3(strM8909l8, strM8909l9, strM8909l10, strM8909l11, zM8922y10, iM8923z10);
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                int iM8894J7 = qr4.m8894J(parcel);
                boolean zM8922y11 = false;
                boolean zM8922y12 = false;
                boolean zM8922y13 = false;
                String strM8909l12 = null;
                String strM8909l13 = null;
                String strM8909l14 = null;
                ArrayList<String> arrayList = null;
                while (parcel.dataPosition() < iM8894J7) {
                    int i7 = parcel.readInt();
                    switch ((char) i7) {
                        case 1:
                            zM8922y11 = qr4.m8922y(parcel, i7);
                            break;
                        case 2:
                            strM8909l12 = qr4.m8909l(parcel, i7);
                            break;
                        case 3:
                            strM8909l13 = qr4.m8909l(parcel, i7);
                            break;
                        case 4:
                            zM8922y12 = qr4.m8922y(parcel, i7);
                            break;
                        case pv6.STRING_FIELD_NUMBER /* 5 */:
                            strM8909l14 = qr4.m8909l(parcel, i7);
                            break;
                        case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                            int iM8886B2 = qr4.m8886B(parcel, i7);
                            int iDataPosition2 = parcel.dataPosition();
                            if (iM8886B2 != 0) {
                                ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
                                parcel.setDataPosition(iDataPosition2 + iM8886B2);
                                arrayList = arrayListCreateStringArrayList;
                            } else {
                                arrayList = null;
                            }
                            break;
                        case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                            zM8922y13 = qr4.m8922y(parcel, i7);
                            break;
                        default:
                            qr4.m8889E(parcel, i7);
                            break;
                    }
                }
                qr4.m8915r(parcel, iM8894J7);
                return new bx0(zM8922y11, strM8909l12, strM8909l13, zM8922y12, strM8909l14, arrayList, zM8922y13);
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                int iM8894J8 = qr4.m8894J(parcel);
                while (parcel.dataPosition() < iM8894J8) {
                    int i8 = parcel.readInt();
                    char c4 = (char) i8;
                    if (c4 == 1) {
                        zM8922y5 = qr4.m8922y(parcel, i8);
                    } else if (c4 != 2) {
                        qr4.m8889E(parcel, i8);
                    } else {
                        strM8909l4 = qr4.m8909l(parcel, i8);
                    }
                }
                qr4.m8915r(parcel, iM8894J8);
                return new cx0(zM8922y5, strM8909l4);
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                int iM8894J9 = qr4.m8894J(parcel);
                String strM8909l15 = null;
                while (parcel.dataPosition() < iM8894J9) {
                    int i9 = parcel.readInt();
                    char c5 = (char) i9;
                    if (c5 == 1) {
                        zM8922y4 = qr4.m8922y(parcel, i9);
                    } else if (c5 == 2) {
                        bArrM8907j = qr4.m8907j(parcel, i9);
                    } else if (c5 != 3) {
                        qr4.m8889E(parcel, i9);
                    } else {
                        strM8909l15 = qr4.m8909l(parcel, i9);
                    }
                }
                qr4.m8915r(parcel, iM8894J9);
                return new dx0(strM8909l15, zM8922y4, bArrM8907j);
            case 9:
                int iM8894J10 = qr4.m8894J(parcel);
                while (parcel.dataPosition() < iM8894J10) {
                    int i10 = parcel.readInt();
                    if (((char) i10) != 1) {
                        qr4.m8889E(parcel, i10);
                    } else {
                        zM8922y3 = qr4.m8922y(parcel, i10);
                    }
                }
                qr4.m8915r(parcel, iM8894J10);
                return new ex0(zM8922y3);
            case 10:
                int iM8894J11 = qr4.m8894J(parcel);
                GoogleSignInOptions googleSignInOptions = null;
                while (parcel.dataPosition() < iM8894J11) {
                    int i11 = parcel.readInt();
                    char c6 = (char) i11;
                    if (c6 == 2) {
                        strM8909l3 = qr4.m8909l(parcel, i11);
                    } else if (c6 != 5) {
                        qr4.m8889E(parcel, i11);
                    } else {
                        googleSignInOptions = (GoogleSignInOptions) qr4.m8908k(parcel, i11, GoogleSignInOptions.CREATOR);
                    }
                }
                qr4.m8915r(parcel, iM8894J11);
                return new SignInConfiguration(strM8909l3, googleSignInOptions);
            case 11:
                int iM8894J12 = qr4.m8894J(parcel);
                String strM8909l16 = null;
                String strM8909l17 = null;
                String strM8909l18 = null;
                String strM8909l19 = null;
                Uri uri = null;
                String strM8909l20 = null;
                String strM8909l21 = null;
                String strM8909l22 = null;
                ob7 ob7Var = null;
                while (parcel.dataPosition() < iM8894J12) {
                    int i12 = parcel.readInt();
                    switch ((char) i12) {
                        case 1:
                            strM8909l16 = qr4.m8909l(parcel, i12);
                            break;
                        case 2:
                            strM8909l17 = qr4.m8909l(parcel, i12);
                            break;
                        case 3:
                            strM8909l18 = qr4.m8909l(parcel, i12);
                            break;
                        case 4:
                            strM8909l19 = qr4.m8909l(parcel, i12);
                            break;
                        case pv6.STRING_FIELD_NUMBER /* 5 */:
                            uri = (Uri) qr4.m8908k(parcel, i12, Uri.CREATOR);
                            break;
                        case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                            strM8909l20 = qr4.m8909l(parcel, i12);
                            break;
                        case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                            strM8909l21 = qr4.m8909l(parcel, i12);
                            break;
                        case pv6.BYTES_FIELD_NUMBER /* 8 */:
                            strM8909l22 = qr4.m8909l(parcel, i12);
                            break;
                        case '\t':
                            ob7Var = (ob7) qr4.m8908k(parcel, i12, ob7.CREATOR);
                            break;
                        default:
                            qr4.m8889E(parcel, i12);
                            break;
                    }
                }
                qr4.m8915r(parcel, iM8894J12);
                return new x98(strM8909l16, strM8909l17, strM8909l18, strM8909l19, uri, strM8909l20, strM8909l21, strM8909l22, ob7Var);
            case 12:
                int iM8894J13 = qr4.m8894J(parcel);
                int iM8923z11 = 0;
                int iM8923z12 = 0;
                PendingIntent pendingIntent2 = null;
                String strM8909l23 = null;
                Integer numValueOf = null;
                while (parcel.dataPosition() < iM8894J13) {
                    int i13 = parcel.readInt();
                    char c7 = (char) i13;
                    if (c7 == 1) {
                        iM8923z11 = qr4.m8923z(parcel, i13);
                    } else if (c7 == 2) {
                        iM8923z12 = qr4.m8923z(parcel, i13);
                    } else if (c7 == 3) {
                        pendingIntent2 = (PendingIntent) qr4.m8908k(parcel, i13, PendingIntent.CREATOR);
                    } else if (c7 == 4) {
                        strM8909l23 = qr4.m8909l(parcel, i13);
                    } else if (c7 != 5) {
                        qr4.m8889E(parcel, i13);
                    } else {
                        int iM8886B3 = qr4.m8886B(parcel, i13);
                        if (iM8886B3 == 0) {
                            numValueOf = null;
                        } else {
                            if (iM8886B3 != 4) {
                                String hexString = Integer.toHexString(iM8886B3);
                                StringBuilder sb = new StringBuilder(String.valueOf(hexString).length() + String.valueOf(4).length() + 19 + String.valueOf(iM8886B3).length() + 4 + 1);
                                sb.append("Expected size ");
                                sb.append(4);
                                sb.append(" got ");
                                sb.append(iM8886B3);
                                throw new sf1(tc5.m10173p(sb, " (0x", hexString, ")"), parcel);
                            }
                            numValueOf = Integer.valueOf(parcel.readInt());
                        }
                    }
                }
                qr4.m8915r(parcel, iM8894J13);
                return new ok1(iM8923z11, iM8923z12, pendingIntent2, strM8909l23, numValueOf);
            case 13:
                int iM8894J14 = qr4.m8894J(parcel);
                while (parcel.dataPosition() < iM8894J14) {
                    int i14 = parcel.readInt();
                    if (((char) i14) != 1) {
                        qr4.m8889E(parcel, i14);
                    } else {
                        intent = (Intent) qr4.m8908k(parcel, i14, Intent.CREATOR);
                    }
                }
                qr4.m8915r(parcel, iM8894J14);
                return new jb1(intent);
            case 14:
                int iM8894J15 = qr4.m8894J(parcel);
                int iM8923z13 = 0;
                boolean zM8922y14 = false;
                boolean zM8922y15 = false;
                int iM8923z14 = 0;
                int iM8923z15 = 0;
                while (parcel.dataPosition() < iM8894J15) {
                    int i15 = parcel.readInt();
                    char c8 = (char) i15;
                    if (c8 == 1) {
                        iM8923z13 = qr4.m8923z(parcel, i15);
                    } else if (c8 == 2) {
                        zM8922y14 = qr4.m8922y(parcel, i15);
                    } else if (c8 == 3) {
                        zM8922y15 = qr4.m8922y(parcel, i15);
                    } else if (c8 == 4) {
                        iM8923z14 = qr4.m8923z(parcel, i15);
                    } else if (c8 != 5) {
                        qr4.m8889E(parcel, i15);
                    } else {
                        iM8923z15 = qr4.m8923z(parcel, i15);
                    }
                }
                qr4.m8915r(parcel, iM8894J15);
                return new dt7(iM8923z13, zM8922y14, zM8922y15, iM8923z14, iM8923z15);
            case 15:
                int iM8894J16 = qr4.m8894J(parcel);
                String strM8909l24 = null;
                String strM8909l25 = null;
                byte[] bArrM8907j2 = null;
                ae0 ae0Var = null;
                zd0 zd0Var = null;
                be0 be0Var = null;
                xd0 xd0Var = null;
                String strM8909l26 = null;
                while (parcel.dataPosition() < iM8894J16) {
                    int i16 = parcel.readInt();
                    switch ((char) i16) {
                        case 1:
                            strM8909l24 = qr4.m8909l(parcel, i16);
                            break;
                        case 2:
                            strM8909l25 = qr4.m8909l(parcel, i16);
                            break;
                        case 3:
                            bArrM8907j2 = qr4.m8907j(parcel, i16);
                            break;
                        case 4:
                            ae0Var = (ae0) qr4.m8908k(parcel, i16, ae0.CREATOR);
                            break;
                        case pv6.STRING_FIELD_NUMBER /* 5 */:
                            zd0Var = (zd0) qr4.m8908k(parcel, i16, zd0.CREATOR);
                            break;
                        case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                            be0Var = (be0) qr4.m8908k(parcel, i16, be0.CREATOR);
                            break;
                        case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                            xd0Var = (xd0) qr4.m8908k(parcel, i16, xd0.CREATOR);
                            break;
                        case pv6.BYTES_FIELD_NUMBER /* 8 */:
                            strM8909l26 = qr4.m8909l(parcel, i16);
                            break;
                        case '\t':
                            qr4.m8909l(parcel, i16);
                            break;
                        default:
                            qr4.m8889E(parcel, i16);
                            break;
                    }
                }
                qr4.m8915r(parcel, iM8894J16);
                return new ob7(strM8909l24, strM8909l25, bArrM8907j2, ae0Var, zd0Var, be0Var, xd0Var, strM8909l26);
            case 16:
                int iM8894J17 = qr4.m8894J(parcel);
                int iM8923z16 = 0;
                boolean zM8922y16 = false;
                String strM8909l27 = null;
                long jM8885A = -1;
                while (parcel.dataPosition() < iM8894J17) {
                    int i17 = parcel.readInt();
                    char c9 = (char) i17;
                    if (c9 == 1) {
                        strM8909l27 = qr4.m8909l(parcel, i17);
                    } else if (c9 == 2) {
                        iM8923z16 = qr4.m8923z(parcel, i17);
                    } else if (c9 == 3) {
                        jM8885A = qr4.m8885A(parcel, i17);
                    } else if (c9 != 4) {
                        qr4.m8889E(parcel, i17);
                    } else {
                        zM8922y16 = qr4.m8922y(parcel, i17);
                    }
                }
                qr4.m8915r(parcel, iM8894J17);
                return new kt2(iM8923z16, jM8885A, strM8909l27, zM8922y16);
            case 17:
                return new a2a(parcel.readStrongBinder());
            case 18:
                int iM8894J18 = qr4.m8894J(parcel);
                while (parcel.dataPosition() < iM8894J18) {
                    int i18 = parcel.readInt();
                    if (((char) i18) != 1) {
                        qr4.m8889E(parcel, i18);
                    } else {
                        arrayListM8911n = qr4.m8911n(parcel, i18, wh9.CREATOR);
                    }
                }
                qr4.m8915r(parcel, iM8894J18);
                return new vh9(arrayListM8911n);
            case 19:
                int iM8894J19 = qr4.m8894J(parcel);
                short s = 0;
                short s2 = 0;
                while (parcel.dataPosition() < iM8894J19) {
                    int i19 = parcel.readInt();
                    char c10 = (char) i19;
                    if (c10 == 1) {
                        iM8923z6 = qr4.m8923z(parcel, i19);
                    } else if (c10 == 2) {
                        qr4.m8896L(parcel, i19, 4);
                        s = (short) parcel.readInt();
                    } else if (c10 != 3) {
                        qr4.m8889E(parcel, i19);
                    } else {
                        qr4.m8896L(parcel, i19, 4);
                        s2 = (short) parcel.readInt();
                    }
                }
                qr4.m8915r(parcel, iM8894J19);
                return new wh9(iM8923z6, s, s2);
            case 20:
                int iM8894J20 = qr4.m8894J(parcel);
                int iM8923z17 = 0;
                int iM8923z18 = 0;
                boolean zM8922y17 = true;
                while (parcel.dataPosition() < iM8894J20) {
                    int i20 = parcel.readInt();
                    char c11 = (char) i20;
                    if (c11 == 1) {
                        iM8923z5 = qr4.m8923z(parcel, i20);
                    } else if (c11 == 2) {
                        iM8923z17 = qr4.m8923z(parcel, i20);
                    } else if (c11 == 3) {
                        iM8923z18 = qr4.m8923z(parcel, i20);
                    } else if (c11 != 4) {
                        qr4.m8889E(parcel, i20);
                    } else {
                        zM8922y17 = qr4.m8922y(parcel, i20);
                    }
                }
                qr4.m8915r(parcel, iM8894J20);
                return new wf1(iM8923z5, iM8923z17, iM8923z18, zM8922y17);
            case 21:
                int iM8894J21 = qr4.m8894J(parcel);
                vh9 vh9Var = null;
                e2a e2aVar = null;
                yd0 yd0Var = null;
                r2a r2aVar = null;
                String strM8909l28 = null;
                while (parcel.dataPosition() < iM8894J21) {
                    int i21 = parcel.readInt();
                    char c12 = (char) i21;
                    if (c12 == 1) {
                        vh9Var = (vh9) qr4.m8908k(parcel, i21, vh9.CREATOR);
                    } else if (c12 == 2) {
                        e2aVar = (e2a) qr4.m8908k(parcel, i21, e2a.CREATOR);
                    } else if (c12 == 3) {
                        yd0Var = (yd0) qr4.m8908k(parcel, i21, yd0.CREATOR);
                    } else if (c12 == 4) {
                        r2aVar = (r2a) qr4.m8908k(parcel, i21, r2a.CREATOR);
                    } else if (c12 != 5) {
                        qr4.m8889E(parcel, i21);
                    } else {
                        strM8909l28 = qr4.m8909l(parcel, i21);
                    }
                }
                qr4.m8915r(parcel, iM8894J21);
                return new xd0(vh9Var, e2aVar, yd0Var, r2aVar, strM8909l28);
            case 22:
                int iM8894J22 = qr4.m8894J(parcel);
                while (parcel.dataPosition() < iM8894J22) {
                    int i22 = parcel.readInt();
                    char c13 = (char) i22;
                    if (c13 == 1) {
                        iM8923z4 = qr4.m8923z(parcel, i22);
                    } else if (c13 != 2) {
                        qr4.m8889E(parcel, i22);
                    } else {
                        strM8909l2 = qr4.m8909l(parcel, i22);
                    }
                }
                qr4.m8915r(parcel, iM8894J22);
                return new Scope(iM8923z4, strM8909l2);
            case 23:
                int iM8894J23 = qr4.m8894J(parcel);
                PendingIntent pendingIntent3 = null;
                ok1 ok1Var2 = null;
                while (parcel.dataPosition() < iM8894J23) {
                    int i23 = parcel.readInt();
                    char c14 = (char) i23;
                    if (c14 == 1) {
                        iM8923z3 = qr4.m8923z(parcel, i23);
                    } else if (c14 == 2) {
                        strM8909l = qr4.m8909l(parcel, i23);
                    } else if (c14 == 3) {
                        pendingIntent3 = (PendingIntent) qr4.m8908k(parcel, i23, PendingIntent.CREATOR);
                    } else if (c14 != 4) {
                        qr4.m8889E(parcel, i23);
                    } else {
                        ok1Var2 = (ok1) qr4.m8908k(parcel, i23, ok1.CREATOR);
                    }
                }
                qr4.m8915r(parcel, iM8894J23);
                return new Status(iM8923z3, strM8909l, pendingIntent3, ok1Var2);
            case 24:
                int iM8894J24 = qr4.m8894J(parcel);
                while (parcel.dataPosition() < iM8894J24) {
                    int i24 = parcel.readInt();
                    if (((char) i24) != 1) {
                        qr4.m8889E(parcel, i24);
                    } else {
                        zM8922y2 = qr4.m8922y(parcel, i24);
                    }
                }
                qr4.m8915r(parcel, iM8894J24);
                return new yd0(zM8922y2);
            case 25:
                int iM8894J25 = qr4.m8894J(parcel);
                byte[] bArrM8907j3 = null;
                byte[] bArrM8907j4 = null;
                while (parcel.dataPosition() < iM8894J25) {
                    int i25 = parcel.readInt();
                    char c15 = (char) i25;
                    if (c15 == 1) {
                        bArrM8907j3 = qr4.m8907j(parcel, i25);
                    } else if (c15 != 2) {
                        qr4.m8889E(parcel, i25);
                    } else {
                        bArrM8907j4 = qr4.m8907j(parcel, i25);
                    }
                }
                qr4.m8915r(parcel, iM8894J25);
                return new e2a(bArrM8907j3 == null ? null : q2a.m8633j(bArrM8907j3.length, bArrM8907j3), bArrM8907j4 != null ? q2a.m8633j(bArrM8907j4.length, bArrM8907j4) : null);
            case 26:
                int iM8894J26 = qr4.m8894J(parcel);
                byte[] bArrM8907j5 = null;
                while (parcel.dataPosition() < iM8894J26) {
                    int i26 = parcel.readInt();
                    char c16 = (char) i26;
                    if (c16 == 1) {
                        zM8922y = qr4.m8922y(parcel, i26);
                    } else if (c16 != 2) {
                        qr4.m8889E(parcel, i26);
                    } else {
                        bArrM8907j5 = qr4.m8907j(parcel, i26);
                    }
                }
                qr4.m8915r(parcel, iM8894J26);
                return new r2a(zM8922y, bArrM8907j5 != null ? q2a.m8633j(bArrM8907j5.length, bArrM8907j5) : null);
            case 27:
                int iM8894J27 = qr4.m8894J(parcel);
                byte[] bArrM8907j6 = null;
                byte[] bArrM8907j7 = null;
                byte[] bArrM8907j8 = null;
                byte[] bArrM8907j9 = null;
                byte[] bArrM8907j10 = null;
                while (parcel.dataPosition() < iM8894J27) {
                    int i27 = parcel.readInt();
                    char c17 = (char) i27;
                    if (c17 == 2) {
                        bArrM8907j6 = qr4.m8907j(parcel, i27);
                    } else if (c17 == 3) {
                        bArrM8907j7 = qr4.m8907j(parcel, i27);
                    } else if (c17 == 4) {
                        bArrM8907j8 = qr4.m8907j(parcel, i27);
                    } else if (c17 == 5) {
                        bArrM8907j9 = qr4.m8907j(parcel, i27);
                    } else if (c17 != 6) {
                        qr4.m8889E(parcel, i27);
                    } else {
                        bArrM8907j10 = qr4.m8907j(parcel, i27);
                    }
                }
                qr4.m8915r(parcel, iM8894J27);
                return new zd0(bArrM8907j6, bArrM8907j7, bArrM8907j8, bArrM8907j9, bArrM8907j10);
            case 28:
                int iM8894J28 = qr4.m8894J(parcel);
                kt2[] kt2VarArr = null;
                uk1 uk1Var = null;
                while (parcel.dataPosition() < iM8894J28) {
                    int i28 = parcel.readInt();
                    char c18 = (char) i28;
                    if (c18 == 1) {
                        bundleM8906i = qr4.m8906i(parcel, i28);
                    } else if (c18 == 2) {
                        kt2VarArr = (kt2[]) qr4.m8910m(parcel, i28, kt2.CREATOR);
                    } else if (c18 == 3) {
                        iM8923z2 = qr4.m8923z(parcel, i28);
                    } else if (c18 != 4) {
                        qr4.m8889E(parcel, i28);
                    } else {
                        uk1Var = (uk1) qr4.m8908k(parcel, i28, uk1.CREATOR);
                    }
                }
                qr4.m8915r(parcel, iM8894J28);
                j3a j3aVar = new j3a();
                j3aVar.f15664i = bundleM8906i;
                j3aVar.f15665j = kt2VarArr;
                j3aVar.f15666k = iM8923z2;
                j3aVar.f15667l = uk1Var;
                return j3aVar;
            default:
                int iM8894J29 = qr4.m8894J(parcel);
                byte[] bArrM8907j11 = null;
                byte[] bArrM8907j12 = null;
                byte[] bArrM8907j13 = null;
                String[] strArr = null;
                while (parcel.dataPosition() < iM8894J29) {
                    int i29 = parcel.readInt();
                    char c19 = (char) i29;
                    if (c19 == 2) {
                        bArrM8907j11 = qr4.m8907j(parcel, i29);
                    } else if (c19 == 3) {
                        bArrM8907j12 = qr4.m8907j(parcel, i29);
                    } else if (c19 == 4) {
                        bArrM8907j13 = qr4.m8907j(parcel, i29);
                    } else if (c19 != 5) {
                        qr4.m8889E(parcel, i29);
                    } else {
                        int iM8886B4 = qr4.m8886B(parcel, i29);
                        int iDataPosition3 = parcel.dataPosition();
                        if (iM8886B4 == 0) {
                            strArr = null;
                        } else {
                            String[] strArrCreateStringArray = parcel.createStringArray();
                            parcel.setDataPosition(iDataPosition3 + iM8886B4);
                            strArr = strArrCreateStringArray;
                        }
                    }
                }
                qr4.m8915r(parcel, iM8894J29);
                return new ae0(bArrM8907j11, bArrM8907j12, bArrM8907j13, strArr);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        switch (this.f18872a) {
            case 0:
                return new jz9[i];
            case 1:
                return new lz9[i];
            case 2:
                return new SignInAccount[i];
            case 3:
                return new fx0[i];
            case 4:
                return new gx0[i];
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                return new ma3[i];
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                return new bx0[i];
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                return new cx0[i];
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                return new dx0[i];
            case 9:
                return new ex0[i];
            case 10:
                return new SignInConfiguration[i];
            case 11:
                return new x98[i];
            case 12:
                return new ok1[i];
            case 13:
                return new jb1[i];
            case 14:
                return new dt7[i];
            case 15:
                return new ob7[i];
            case 16:
                return new kt2[i];
            case 17:
                return new a2a[i];
            case 18:
                return new vh9[i];
            case 19:
                return new wh9[i];
            case 20:
                return new wf1[i];
            case 21:
                return new xd0[i];
            case 22:
                return new Scope[i];
            case 23:
                return new Status[i];
            case 24:
                return new yd0[i];
            case 25:
                return new e2a[i];
            case 26:
                return new r2a[i];
            case 27:
                return new zd0[i];
            case 28:
                return new j3a[i];
            default:
                return new ae0[i];
        }
    }
}

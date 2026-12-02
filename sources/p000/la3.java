package p000;

import android.accounts.Account;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.api.Scope;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class la3 extends AbstractC0745u1 {
    public static final Parcelable.Creator<la3> CREATOR = new m3a((byte) 2);

    /* JADX INFO: renamed from: w */
    public static final Scope[] f19442w = new Scope[0];

    /* JADX INFO: renamed from: x */
    public static final kt2[] f19443x = new kt2[0];

    /* JADX INFO: renamed from: i */
    public final int f19444i;

    /* JADX INFO: renamed from: j */
    public final int f19445j;

    /* JADX INFO: renamed from: k */
    public final int f19446k;

    /* JADX INFO: renamed from: l */
    public String f19447l;

    /* JADX INFO: renamed from: m */
    public IBinder f19448m;

    /* JADX INFO: renamed from: n */
    public Scope[] f19449n;

    /* JADX INFO: renamed from: o */
    public Bundle f19450o;

    /* JADX INFO: renamed from: p */
    public Account f19451p;

    /* JADX INFO: renamed from: q */
    public kt2[] f19452q;

    /* JADX INFO: renamed from: r */
    public kt2[] f19453r;

    /* JADX INFO: renamed from: s */
    public final boolean f19454s;

    /* JADX INFO: renamed from: t */
    public final int f19455t;

    /* JADX INFO: renamed from: u */
    public boolean f19456u;

    /* JADX INFO: renamed from: v */
    public final String f19457v;

    public la3(int i, int i2, int i3, String str, IBinder iBinder, Scope[] scopeArr, Bundle bundle, Account account, kt2[] kt2VarArr, kt2[] kt2VarArr2, boolean z, int i4, boolean z2, String str2) {
        scopeArr = scopeArr == null ? f19442w : scopeArr;
        bundle = bundle == null ? new Bundle() : bundle;
        kt2[] kt2VarArr3 = f19443x;
        kt2VarArr = kt2VarArr == null ? kt2VarArr3 : kt2VarArr;
        kt2VarArr2 = kt2VarArr2 == null ? kt2VarArr3 : kt2VarArr2;
        this.f19444i = i;
        this.f19445j = i2;
        this.f19446k = i3;
        if ("com.google.android.gms".equals(str)) {
            this.f19447l = "com.google.android.gms";
        } else {
            this.f19447l = str;
        }
        if (i < 2) {
            Account accountM11814k = null;
            if (iBinder != null) {
                int i5 = AbstractBinderC0413l3.f19031e;
                IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                rp3 x3aVar = iInterfaceQueryLocalInterface instanceof rp3 ? (rp3) iInterfaceQueryLocalInterface : new x3a(iBinder);
                long jClearCallingIdentity = Binder.clearCallingIdentity();
                try {
                    try {
                        accountM11814k = ((x3a) x3aVar).m11814k();
                    } catch (RemoteException unused) {
                        Log.w("AccountAccessor", "Remote account accessor probably died");
                    }
                    Binder.restoreCallingIdentity(jClearCallingIdentity);
                } catch (Throwable th) {
                    Binder.restoreCallingIdentity(jClearCallingIdentity);
                    throw th;
                }
            }
            this.f19451p = accountM11814k;
        } else {
            this.f19448m = iBinder;
            this.f19451p = account;
        }
        this.f19449n = scopeArr;
        this.f19450o = bundle;
        this.f19452q = kt2VarArr;
        this.f19453r = kt2VarArr2;
        this.f19454s = z;
        this.f19455t = i4;
        this.f19456u = z2;
        this.f19457v = str2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        m3a.m7103a(this, parcel, i);
    }
}

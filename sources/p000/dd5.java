package p000;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import androidx.room.MultiInstanceInvalidationService;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class dd5 extends Binder implements gq3 {

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ MultiInstanceInvalidationService f5923d;

    public dd5(MultiInstanceInvalidationService multiInstanceInvalidationService) {
        this.f5923d = multiInstanceInvalidationService;
        attachInterface(this, gq3.f11622b);
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        String str = gq3.f11622b;
        if (i >= 1 && i <= 16777215) {
            parcel.enforceInterface(str);
        }
        if (i == 1598968902) {
            parcel2.writeString(str);
            return true;
        }
        int i3 = 0;
        fq3 fq3Var = null;
        fq3 fq3Var2 = null;
        if (i == 1) {
            IBinder strongBinder = parcel.readStrongBinder();
            if (strongBinder != null) {
                IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface(fq3.f9800a);
                if (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof fq3)) {
                    eq3 eq3Var = new eq3();
                    eq3Var.f8196d = strongBinder;
                    fq3Var = eq3Var;
                } else {
                    fq3Var = (fq3) iInterfaceQueryLocalInterface;
                }
            }
            String string = parcel.readString();
            fq3Var.getClass();
            if (string != null) {
                MultiInstanceInvalidationService multiInstanceInvalidationService = this.f5923d;
                synchronized (multiInstanceInvalidationService.f1364k) {
                    int i4 = multiInstanceInvalidationService.f1362i + 1;
                    multiInstanceInvalidationService.f1362i = i4;
                    if (multiInstanceInvalidationService.f1364k.register(fq3Var, Integer.valueOf(i4))) {
                        multiInstanceInvalidationService.f1363j.put(Integer.valueOf(i4), string);
                        i3 = i4;
                    } else {
                        multiInstanceInvalidationService.f1362i--;
                    }
                }
            }
            parcel2.writeNoException();
            parcel2.writeInt(i3);
            return true;
        }
        if (i == 2) {
            IBinder strongBinder2 = parcel.readStrongBinder();
            if (strongBinder2 != null) {
                IInterface iInterfaceQueryLocalInterface2 = strongBinder2.queryLocalInterface(fq3.f9800a);
                if (iInterfaceQueryLocalInterface2 == null || !(iInterfaceQueryLocalInterface2 instanceof fq3)) {
                    eq3 eq3Var2 = new eq3();
                    eq3Var2.f8196d = strongBinder2;
                    fq3Var2 = eq3Var2;
                } else {
                    fq3Var2 = (fq3) iInterfaceQueryLocalInterface2;
                }
            }
            int i5 = parcel.readInt();
            fq3Var2.getClass();
            MultiInstanceInvalidationService multiInstanceInvalidationService2 = this.f5923d;
            synchronized (multiInstanceInvalidationService2.f1364k) {
                multiInstanceInvalidationService2.f1364k.unregister(fq3Var2);
            }
            parcel2.writeNoException();
            return true;
        }
        if (i != 3) {
            return super.onTransact(i, parcel, parcel2, i2);
        }
        int i6 = parcel.readInt();
        String[] strArrCreateStringArray = parcel.createStringArray();
        strArrCreateStringArray.getClass();
        MultiInstanceInvalidationService multiInstanceInvalidationService3 = this.f5923d;
        synchronized (multiInstanceInvalidationService3.f1364k) {
            String str2 = (String) multiInstanceInvalidationService3.f1363j.get(Integer.valueOf(i6));
            if (str2 == null) {
                Log.w("ROOM", "Remote invalidation client ID not registered");
            } else {
                int iBeginBroadcast = multiInstanceInvalidationService3.f1364k.beginBroadcast();
                while (i3 < iBeginBroadcast) {
                    try {
                        Object broadcastCookie = multiInstanceInvalidationService3.f1364k.getBroadcastCookie(i3);
                        broadcastCookie.getClass();
                        Integer num = (Integer) broadcastCookie;
                        int iIntValue = num.intValue();
                        String str3 = (String) multiInstanceInvalidationService3.f1363j.get(num);
                        if (i6 != iIntValue && str2.equals(str3)) {
                            try {
                                ((fq3) multiInstanceInvalidationService3.f1364k.getBroadcastItem(i3)).mo3141l(strArrCreateStringArray);
                            } catch (RemoteException e) {
                                Log.w("ROOM", "Error invoking a remote callback", e);
                            }
                        }
                        i3++;
                    } catch (Throwable th) {
                        multiInstanceInvalidationService3.f1364k.finishBroadcast();
                        throw th;
                    }
                }
                multiInstanceInvalidationService3.f1364k.finishBroadcast();
            }
        }
        return true;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }
}

package p000;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class y11 extends Binder {

    /* JADX INFO: renamed from: d */
    public final ms3 f41123d;

    public y11(List list) {
        this.f41123d = ms3.m7321k(list);
    }

    /* JADX INFO: renamed from: a */
    public static ms3 m12384a(IBinder iBinder) {
        int i;
        if (iBinder instanceof y11) {
            return ((y11) iBinder).f41123d;
        }
        js3 js3Var = ms3.f22705j;
        j15.m5454j(4, "initialCapacity");
        Object[] objArrCopyOf = new Object[4];
        int i2 = 0;
        int i3 = 0;
        int i4 = 1;
        while (i4 != 0) {
            Parcel parcelObtain = Parcel.obtain();
            Parcel parcelObtain2 = Parcel.obtain();
            try {
                parcelObtain.writeInt(i2);
                try {
                    iBinder.transact(1, parcelObtain, parcelObtain2, 0);
                    while (true) {
                        i = parcelObtain2.readInt();
                        if (i == 1) {
                            Bundle bundle = parcelObtain2.readBundle();
                            bundle.getClass();
                            int i5 = i3 + 1;
                            int iM5258e = is3.m5258e(objArrCopyOf.length, i5);
                            if (iM5258e > objArrCopyOf.length) {
                                objArrCopyOf = Arrays.copyOf(objArrCopyOf, iM5258e);
                            }
                            objArrCopyOf[i3] = bundle;
                            i2++;
                            i3 = i5;
                        }
                    }
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    i4 = i;
                } catch (RemoteException e) {
                    throw new RuntimeException(e);
                }
            } catch (Throwable th) {
                parcelObtain2.recycle();
                parcelObtain.recycle();
                throw th;
            }
        }
        return ms3.m7320j(i3, objArrCopyOf);
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        if (i != 1) {
            return super.onTransact(i, parcel, parcel2, i2);
        }
        int i3 = 0;
        if (parcel2 == null) {
            return false;
        }
        ms3 ms3Var = this.f41123d;
        int size = ms3Var.size();
        for (int i4 = parcel.readInt(); i4 < size; i4++) {
            if (parcel2.dataSize() >= o41.f24808a) {
                i3 = 2;
                break;
            }
            parcel2.writeInt(1);
            parcel2.writeBundle((Bundle) ms3Var.get(i4));
        }
        parcel2.writeInt(i3);
        return true;
    }
}

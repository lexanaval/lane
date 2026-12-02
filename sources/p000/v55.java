package p000;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.SystemClock;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class v55 extends Binder implements cq3 {

    /* JADX INFO: renamed from: e */
    public static final /* synthetic */ int f36620e = 0;

    /* JADX INFO: renamed from: d */
    public final WeakReference f36621d;

    public v55(w55 w55Var) {
        attachInterface(this, "android.support.v4.media.session.IMediaSession");
        this.f36621d = new WeakReference(w55Var);
    }

    @Override // p000.cq3
    /* JADX INFO: renamed from: d0 */
    public final void mo538d0(zp3 zp3Var) {
        w55 w55Var = (w55) this.f36621d.get();
        if (w55Var == null || zp3Var == null) {
            return;
        }
        w55Var.f38240f.register(zp3Var, new i75(Binder.getCallingPid(), "android.media.session.MediaController", Binder.getCallingUid()));
        synchronized (w55Var.f38238d) {
        }
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        long j;
        int i3;
        Bundle bundle;
        zp3 zp3Var = null;
        bundle = null;
        Bundle bundle2 = null;
        ua6 ua6Var = null;
        zp3 zp3Var2 = null;
        if (i == 3) {
            parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
            IBinder strongBinder = parcel.readStrongBinder();
            if (strongBinder != null) {
                IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("android.support.v4.media.session.IMediaControllerCallback");
                if (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof zp3)) {
                    yp3 yp3Var = new yp3();
                    yp3Var.f42190d = strongBinder;
                    zp3Var = yp3Var;
                } else {
                    zp3Var = (zp3) iInterfaceQueryLocalInterface;
                }
            }
            mo538d0(zp3Var);
            parcel2.getClass();
            parcel2.writeNoException();
            return true;
        }
        if (i == 4) {
            parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
            IBinder strongBinder2 = parcel.readStrongBinder();
            if (strongBinder2 != null) {
                IInterface iInterfaceQueryLocalInterface2 = strongBinder2.queryLocalInterface("android.support.v4.media.session.IMediaControllerCallback");
                if (iInterfaceQueryLocalInterface2 == null || !(iInterfaceQueryLocalInterface2 instanceof zp3)) {
                    yp3 yp3Var2 = new yp3();
                    yp3Var2.f42190d = strongBinder2;
                    zp3Var2 = yp3Var2;
                } else {
                    zp3Var2 = (zp3) iInterfaceQueryLocalInterface2;
                }
            }
            w55 w55Var = (w55) this.f36621d.get();
            if (w55Var != null && zp3Var2 != null) {
                w55Var.f38240f.unregister(zp3Var2);
                Binder.getCallingPid();
                Binder.getCallingUid();
                synchronized (w55Var.f38238d) {
                }
            }
            parcel2.getClass();
            parcel2.writeNoException();
            return true;
        }
        if (i != 28) {
            if (i == 37) {
                parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                w55 w55Var2 = (w55) this.f36621d.get();
                i3 = w55Var2 != null ? w55Var2.f38244j : -1;
                parcel2.getClass();
                parcel2.writeNoException();
                parcel2.writeInt(i3);
                return true;
            }
            if (i == 45) {
                parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                parcel2.getClass();
                parcel2.writeNoException();
                parcel2.writeInt(0);
                return true;
            }
            if (i == 47) {
                parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                w55 w55Var3 = (w55) this.f36621d.get();
                i3 = w55Var3 != null ? w55Var3.f38245k : -1;
                parcel2.getClass();
                parcel2.writeNoException();
                parcel2.writeInt(i3);
                return true;
            }
            if (i != 50) {
                if (i != 1598968902) {
                    return super.onTransact(i, parcel, parcel2, i2);
                }
                parcel2.getClass();
                parcel2.writeString("android.support.v4.media.session.IMediaSession");
                return true;
            }
            parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
            w55 w55Var4 = (w55) this.f36621d.get();
            if (w55Var4 != null && (bundle = w55Var4.f38239e) != null) {
                bundle2 = new Bundle(bundle);
            }
            parcel2.getClass();
            parcel2.writeNoException();
            if (bundle2 == null) {
                parcel2.writeInt(0);
                return true;
            }
            parcel2.writeInt(1);
            bundle2.writeToParcel(parcel2, 1);
            return true;
        }
        parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
        w55 w55Var5 = (w55) this.f36621d.get();
        if (w55Var5 != null) {
            ua6Var = w55Var5.f38241g;
            y45 y45Var = w55Var5.f38243i;
            if (ua6Var != null) {
                float f = ua6Var.f35349l;
                long j2 = ua6Var.f35353p;
                int i4 = ua6Var.f35346i;
                long j3 = ua6Var.f35347j;
                long j4 = -1;
                if (j3 != -1 && ((i4 == 3 || i4 == 4 || i4 == 5) && j2 > 0)) {
                    long jElapsedRealtime = SystemClock.elapsedRealtime();
                    long j5 = ((long) (f * (jElapsedRealtime - j2))) + j3;
                    if (y45Var != null) {
                        Bundle bundle3 = y45Var.f41294i;
                        if (bundle3.containsKey("android.media.metadata.DURATION")) {
                            j4 = bundle3.getLong("android.media.metadata.DURATION", 0L);
                        }
                    }
                    if (j4 < 0 || j5 <= j4) {
                        j = j5 < 0 ? 0L : j5;
                    } else {
                        j = j4;
                    }
                    ArrayList arrayList = new ArrayList();
                    long j6 = ua6Var.f35348k;
                    long j7 = ua6Var.f35350m;
                    int i5 = ua6Var.f35351n;
                    CharSequence charSequence = ua6Var.f35352o;
                    List list = ua6Var.f35354q;
                    if (list != null) {
                        arrayList.addAll(list);
                    }
                    ua6Var = new ua6(ua6Var.f35346i, j, j6, ua6Var.f35349l, j7, i5, charSequence, jElapsedRealtime, arrayList, ua6Var.f35355r, ua6Var.f35356s);
                }
            }
        }
        parcel2.getClass();
        parcel2.writeNoException();
        if (ua6Var == null) {
            parcel2.writeInt(0);
            return true;
        }
        parcel2.writeInt(1);
        ua6Var.writeToParcel(parcel2, 1);
        return true;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }
}

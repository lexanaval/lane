package p000;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Parcel;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class gl9 implements xr5, fm7 {

    /* JADX INFO: renamed from: i */
    public final Object f11458i;

    /* JADX INFO: renamed from: j */
    public final Object f11459j;

    public gl9() {
        this.f11458i = new kf5(0, new Reference[16]);
        this.f11459j = new ReferenceQueue();
    }

    @Override // p000.fm7
    public final void accept(Object obj, Object obj2) {
        int i;
        n14 n14Var = (n14) this.f11458i;
        y1a y1aVar = (y1a) obj;
        f3a f3aVar = new f3a(n14Var, (vq8) obj2);
        Context context = n14Var.f5832a;
        try {
            i = lq9.m6968a(context).f36134a.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode;
        } catch (PackageManager.NameNotFoundException unused) {
            i = 0;
        }
        cl7 cl7Var = (cl7) this.f11459j;
        cl7Var.f4629n = i;
        c2a c2aVar = (c2a) y1aVar.m1946h();
        C0627qw c0627qw = new C0627qw(new wf1(-1, -1, 0, true), true);
        c0627qw.f29423k = false;
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken("com.google.android.gms.cloudmessaging.internal.ICloudMessagingService");
        int i2 = z0a.f42592a;
        parcelObtain.writeStrongBinder(f3aVar);
        parcelObtain.writeInt(1);
        cl7Var.writeToParcel(parcelObtain, 0);
        parcelObtain.writeInt(1);
        c0627qw.writeToParcel(parcelObtain, 0);
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            c2aVar.f3583d.transact(1, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain.recycle();
            parcelObtain2.recycle();
        }
    }

    @Override // p000.xr5
    /* JADX INFO: renamed from: e */
    public final void mo2695e(z3a z3aVar) {
        ((Map) ((gm9) this.f11459j).f11498c).remove((vq8) this.f11458i);
    }

    public gl9(gm9 gm9Var, vq8 vq8Var) {
        this.f11458i = vq8Var;
        Objects.requireNonNull(gm9Var);
        this.f11459j = gm9Var;
    }

    public /* synthetic */ gl9(Object obj, Object obj2) {
        this.f11458i = obj;
        this.f11459j = obj2;
    }
}

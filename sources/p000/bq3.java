package p000;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.view.Surface;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class bq3 implements dq3 {

    /* JADX INFO: renamed from: d */
    public IBinder f3120d;

    @Override // p000.dq3
    /* JADX INFO: renamed from: A */
    public final void mo1247A(xp3 xp3Var, int i, int i2, Bundle bundle) {
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
            parcelObtain.writeStrongInterface(xp3Var);
            parcelObtain.writeInt(i);
            parcelObtain.writeInt(i2);
            C0863x8.m11956c0(parcelObtain, bundle);
            this.f3120d.transact(3030, parcelObtain, null, 1);
        } finally {
            parcelObtain.recycle();
        }
    }

    @Override // p000.dq3
    /* JADX INFO: renamed from: C */
    public final void mo1248C(xp3 xp3Var, int i, int i2) {
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
            parcelObtain.writeStrongInterface(xp3Var);
            parcelObtain.writeInt(i);
            parcelObtain.writeInt(i2);
            this.f3120d.transact(3052, parcelObtain, null, 1);
        } finally {
            parcelObtain.recycle();
        }
    }

    @Override // p000.dq3
    /* JADX INFO: renamed from: D */
    public final void mo1249D(xp3 xp3Var, int i) {
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
            parcelObtain.writeStrongInterface(xp3Var);
            parcelObtain.writeInt(i);
            this.f3120d.transact(3040, parcelObtain, null, 1);
        } finally {
            parcelObtain.recycle();
        }
    }

    @Override // p000.dq3
    /* JADX INFO: renamed from: F */
    public final void mo1250F(xp3 xp3Var, int i, int i2) {
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
            parcelObtain.writeStrongInterface(xp3Var);
            parcelObtain.writeInt(i);
            parcelObtain.writeInt(i2);
            this.f3120d.transact(3053, parcelObtain, null, 1);
        } finally {
            parcelObtain.recycle();
        }
    }

    @Override // p000.dq3
    /* JADX INFO: renamed from: G */
    public final void mo1251G(xp3 xp3Var, int i, IBinder iBinder, boolean z) {
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
            parcelObtain.writeStrongInterface(xp3Var);
            parcelObtain.writeInt(i);
            parcelObtain.writeStrongBinder(iBinder);
            parcelObtain.writeInt(1);
            this.f3120d.transact(3011, parcelObtain, null, 1);
        } finally {
            parcelObtain.recycle();
        }
    }

    @Override // p000.dq3
    /* JADX INFO: renamed from: H */
    public final void mo1252H(xp3 xp3Var, int i, int i2, int i3) {
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
            parcelObtain.writeStrongInterface(xp3Var);
            parcelObtain.writeInt(i);
            parcelObtain.writeInt(i2);
            parcelObtain.writeInt(i3);
            this.f3120d.transact(3020, parcelObtain, null, 1);
        } finally {
            parcelObtain.recycle();
        }
    }

    @Override // p000.dq3
    /* JADX INFO: renamed from: I */
    public final void mo1253I(xp3 xp3Var, int i, int i2) {
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
            parcelObtain.writeStrongInterface(xp3Var);
            parcelObtain.writeInt(i);
            parcelObtain.writeInt(i2);
            this.f3120d.transact(3019, parcelObtain, null, 1);
        } finally {
            parcelObtain.recycle();
        }
    }

    @Override // p000.dq3
    /* JADX INFO: renamed from: K */
    public final void mo1254K(xp3 xp3Var, int i, int i2, int i3, IBinder iBinder) {
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
            parcelObtain.writeStrongInterface(xp3Var);
            parcelObtain.writeInt(i);
            parcelObtain.writeInt(i2);
            parcelObtain.writeInt(i3);
            parcelObtain.writeStrongBinder(iBinder);
            this.f3120d.transact(3056, parcelObtain, null, 1);
        } finally {
            parcelObtain.recycle();
        }
    }

    @Override // p000.dq3
    /* JADX INFO: renamed from: L */
    public final void mo1255L(xp3 xp3Var, int i, int i2, int i3) {
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
            parcelObtain.writeStrongInterface(xp3Var);
            parcelObtain.writeInt(i);
            parcelObtain.writeInt(i2);
            parcelObtain.writeInt(i3);
            this.f3120d.transact(3062, parcelObtain, null, 1);
        } finally {
            parcelObtain.recycle();
        }
    }

    @Override // p000.dq3
    /* JADX INFO: renamed from: M */
    public final void mo1256M(xp3 xp3Var, int i) {
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
            parcelObtain.writeStrongInterface(xp3Var);
            parcelObtain.writeInt(i);
            this.f3120d.transact(3047, parcelObtain, null, 1);
        } finally {
            parcelObtain.recycle();
        }
    }

    @Override // p000.dq3
    /* JADX INFO: renamed from: N */
    public final void mo1257N(xp3 xp3Var, int i, int i2, long j) {
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
            parcelObtain.writeStrongInterface(xp3Var);
            parcelObtain.writeInt(i);
            parcelObtain.writeInt(i2);
            parcelObtain.writeLong(j);
            this.f3120d.transact(3039, parcelObtain, null, 1);
        } finally {
            parcelObtain.recycle();
        }
    }

    @Override // p000.dq3
    /* JADX INFO: renamed from: O */
    public final void mo1258O(xp3 xp3Var, int i, IBinder iBinder) {
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
            parcelObtain.writeStrongInterface(xp3Var);
            parcelObtain.writeInt(i);
            parcelObtain.writeStrongBinder(iBinder);
            this.f3120d.transact(3031, parcelObtain, null, 1);
        } finally {
            parcelObtain.recycle();
        }
    }

    @Override // p000.dq3
    /* JADX INFO: renamed from: Q */
    public final void mo1259Q(xp3 xp3Var, int i) {
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
            parcelObtain.writeStrongInterface(xp3Var);
            parcelObtain.writeInt(i);
            this.f3120d.transact(3036, parcelObtain, null, 1);
        } finally {
            parcelObtain.recycle();
        }
    }

    @Override // p000.dq3
    /* JADX INFO: renamed from: S */
    public final void mo1260S(xp3 xp3Var, int i, int i2, IBinder iBinder) {
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
            parcelObtain.writeStrongInterface(xp3Var);
            parcelObtain.writeInt(i);
            parcelObtain.writeInt(i2);
            parcelObtain.writeStrongBinder(iBinder);
            this.f3120d.transact(3032, parcelObtain, null, 1);
        } finally {
            parcelObtain.recycle();
        }
    }

    @Override // p000.dq3
    /* JADX INFO: renamed from: T */
    public final void mo1261T(xp3 xp3Var, int i) {
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
            parcelObtain.writeStrongInterface(xp3Var);
            parcelObtain.writeInt(i);
            this.f3120d.transact(3042, parcelObtain, null, 1);
        } finally {
            parcelObtain.recycle();
        }
    }

    @Override // p000.dq3
    /* JADX INFO: renamed from: V */
    public final void mo1262V(xp3 xp3Var, int i, long j) {
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
            parcelObtain.writeStrongInterface(xp3Var);
            parcelObtain.writeInt(i);
            parcelObtain.writeLong(j);
            this.f3120d.transact(3038, parcelObtain, null, 1);
        } finally {
            parcelObtain.recycle();
        }
    }

    @Override // p000.dq3
    /* JADX INFO: renamed from: W */
    public final void mo1263W(xp3 xp3Var, int i) {
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
            parcelObtain.writeStrongInterface(xp3Var);
            parcelObtain.writeInt(i);
            this.f3120d.transact(3026, parcelObtain, null, 1);
        } finally {
            parcelObtain.recycle();
        }
    }

    @Override // p000.dq3
    /* JADX INFO: renamed from: X */
    public final void mo1264X(xp3 xp3Var, int i, int i2) {
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
            parcelObtain.writeStrongInterface(xp3Var);
            parcelObtain.writeInt(i);
            parcelObtain.writeInt(i2);
            this.f3120d.transact(3037, parcelObtain, null, 1);
        } finally {
            parcelObtain.recycle();
        }
    }

    @Override // p000.dq3
    /* JADX INFO: renamed from: Z */
    public final void mo1265Z(xp3 xp3Var, int i) {
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
            parcelObtain.writeStrongInterface(xp3Var);
            parcelObtain.writeInt(i);
            this.f3120d.transact(3005, parcelObtain, null, 1);
        } finally {
            parcelObtain.recycle();
        }
    }

    @Override // p000.dq3
    /* JADX INFO: renamed from: a0 */
    public final void mo1266a0(xp3 xp3Var, int i, boolean z) {
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
            parcelObtain.writeStrongInterface(xp3Var);
            parcelObtain.writeInt(i);
            parcelObtain.writeInt(z ? 1 : 0);
            this.f3120d.transact(3013, parcelObtain, null, 1);
        } finally {
            parcelObtain.recycle();
        }
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f3120d;
    }

    @Override // p000.dq3
    /* JADX INFO: renamed from: b0 */
    public final void mo1267b0(xp3 xp3Var, int i, Bundle bundle) {
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
            parcelObtain.writeStrongInterface(xp3Var);
            parcelObtain.writeInt(i);
            C0863x8.m11956c0(parcelObtain, bundle);
            this.f3120d.transact(3007, parcelObtain, null, 1);
        } finally {
            parcelObtain.recycle();
        }
    }

    @Override // p000.dq3
    /* JADX INFO: renamed from: c0 */
    public final void mo1268c0(xp3 xp3Var, int i) {
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
            parcelObtain.writeStrongInterface(xp3Var);
            parcelObtain.writeInt(i);
            this.f3120d.transact(3035, parcelObtain, null, 1);
        } finally {
            parcelObtain.recycle();
        }
    }

    @Override // p000.dq3
    /* JADX INFO: renamed from: e */
    public final void mo1269e(xp3 xp3Var, int i, Bundle bundle) {
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
            parcelObtain.writeStrongInterface(xp3Var);
            parcelObtain.writeInt(i);
            C0863x8.m11956c0(parcelObtain, bundle);
            this.f3120d.transact(3014, parcelObtain, null, 1);
        } finally {
            parcelObtain.recycle();
        }
    }

    @Override // p000.dq3
    /* JADX INFO: renamed from: e0 */
    public final void mo1270e0(xp3 xp3Var, int i, Surface surface) {
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
            parcelObtain.writeStrongInterface(xp3Var);
            parcelObtain.writeInt(i);
            C0863x8.m11956c0(parcelObtain, surface);
            this.f3120d.transact(3044, parcelObtain, null, 1);
        } finally {
            parcelObtain.recycle();
        }
    }

    @Override // p000.dq3
    /* JADX INFO: renamed from: f */
    public final void mo1271f(xp3 xp3Var, int i, Bundle bundle, boolean z) {
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
            parcelObtain.writeStrongInterface(xp3Var);
            parcelObtain.writeInt(i);
            C0863x8.m11956c0(parcelObtain, bundle);
            parcelObtain.writeInt(z ? 1 : 0);
            this.f3120d.transact(3057, parcelObtain, null, 1);
        } finally {
            parcelObtain.recycle();
        }
    }

    @Override // p000.dq3
    /* JADX INFO: renamed from: f0 */
    public final void mo1272f0(xp3 xp3Var, int i, Bundle bundle) {
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
            parcelObtain.writeStrongInterface(xp3Var);
            parcelObtain.writeInt(i);
            C0863x8.m11956c0(parcelObtain, bundle);
            this.f3120d.transact(3015, parcelObtain, null, 1);
        } finally {
            parcelObtain.recycle();
        }
    }

    @Override // p000.dq3
    /* JADX INFO: renamed from: g */
    public final void mo1273g(xp3 xp3Var, int i) {
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
            parcelObtain.writeStrongInterface(xp3Var);
            parcelObtain.writeInt(i);
            this.f3120d.transact(3025, parcelObtain, null, 1);
        } finally {
            parcelObtain.recycle();
        }
    }

    @Override // p000.dq3
    /* JADX INFO: renamed from: g0 */
    public final void mo1274g0(xp3 xp3Var, int i, Bundle bundle, boolean z) {
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
            parcelObtain.writeStrongInterface(xp3Var);
            parcelObtain.writeInt(i);
            C0863x8.m11956c0(parcelObtain, bundle);
            parcelObtain.writeInt(1);
            this.f3120d.transact(3009, parcelObtain, null, 1);
        } finally {
            parcelObtain.recycle();
        }
    }

    @Override // p000.dq3
    /* JADX INFO: renamed from: h0 */
    public final void mo1275h0(xp3 xp3Var) {
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
            parcelObtain.writeStrongInterface(xp3Var);
            this.f3120d.transact(3045, parcelObtain, null, 1);
        } finally {
            parcelObtain.recycle();
        }
    }

    @Override // p000.dq3
    /* JADX INFO: renamed from: i */
    public final void mo1276i(xp3 xp3Var, int i) {
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
            parcelObtain.writeStrongInterface(xp3Var);
            parcelObtain.writeInt(i);
            this.f3120d.transact(3058, parcelObtain, null, 1);
        } finally {
            parcelObtain.recycle();
        }
    }

    @Override // p000.dq3
    /* JADX INFO: renamed from: i0 */
    public final void mo1277i0(xp3 xp3Var, int i, int i2) {
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
            parcelObtain.writeStrongInterface(xp3Var);
            parcelObtain.writeInt(i);
            parcelObtain.writeInt(i2);
            this.f3120d.transact(3003, parcelObtain, null, 1);
        } finally {
            parcelObtain.recycle();
        }
    }

    @Override // p000.dq3
    /* JADX INFO: renamed from: j */
    public final void mo1278j(xp3 xp3Var, int i, Bundle bundle, long j) {
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
            parcelObtain.writeStrongInterface(xp3Var);
            parcelObtain.writeInt(i);
            C0863x8.m11956c0(parcelObtain, bundle);
            parcelObtain.writeLong(j);
            this.f3120d.transact(3008, parcelObtain, null, 1);
        } finally {
            parcelObtain.recycle();
        }
    }

    @Override // p000.dq3
    /* JADX INFO: renamed from: j0 */
    public final void mo1279j0(xp3 xp3Var, int i, Bundle bundle) {
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
            parcelObtain.writeStrongInterface(xp3Var);
            parcelObtain.writeInt(i);
            C0863x8.m11956c0(parcelObtain, bundle);
            this.f3120d.transact(3027, parcelObtain, null, 1);
        } finally {
            parcelObtain.recycle();
        }
    }

    @Override // p000.dq3
    /* JADX INFO: renamed from: k0 */
    public final void mo1280k0(xp3 xp3Var, int i, Bundle bundle, Bundle bundle2) {
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
            parcelObtain.writeStrongInterface(xp3Var);
            parcelObtain.writeInt(i);
            C0863x8.m11956c0(parcelObtain, bundle);
            C0863x8.m11956c0(parcelObtain, bundle2);
            this.f3120d.transact(3016, parcelObtain, null, 1);
        } finally {
            parcelObtain.recycle();
        }
    }

    @Override // p000.dq3
    /* JADX INFO: renamed from: l0 */
    public final void mo1281l0(xp3 xp3Var, int i) {
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
            parcelObtain.writeStrongInterface(xp3Var);
            parcelObtain.writeInt(i);
            this.f3120d.transact(3021, parcelObtain, null, 1);
        } finally {
            parcelObtain.recycle();
        }
    }

    @Override // p000.dq3
    /* JADX INFO: renamed from: m */
    public final void mo1282m(xp3 xp3Var, int i) {
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
            parcelObtain.writeStrongInterface(xp3Var);
            parcelObtain.writeInt(i);
            this.f3120d.transact(3059, parcelObtain, null, 1);
        } finally {
            parcelObtain.recycle();
        }
    }

    @Override // p000.dq3
    /* JADX INFO: renamed from: m0 */
    public final void mo1283m0(xp3 xp3Var, int i, boolean z, int i2) {
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
            parcelObtain.writeStrongInterface(xp3Var);
            parcelObtain.writeInt(i);
            parcelObtain.writeInt(z ? 1 : 0);
            parcelObtain.writeInt(i2);
            this.f3120d.transact(3054, parcelObtain, null, 1);
        } finally {
            parcelObtain.recycle();
        }
    }

    @Override // p000.dq3
    /* JADX INFO: renamed from: n */
    public final void mo1284n(xp3 xp3Var, int i) {
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
            parcelObtain.writeStrongInterface(xp3Var);
            parcelObtain.writeInt(i);
            this.f3120d.transact(3024, parcelObtain, null, 1);
        } finally {
            parcelObtain.recycle();
        }
    }

    @Override // p000.dq3
    /* JADX INFO: renamed from: n0 */
    public final void mo1285n0(xp3 xp3Var, int i, Bundle bundle) {
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
            parcelObtain.writeStrongInterface(xp3Var);
            parcelObtain.writeInt(i);
            C0863x8.m11956c0(parcelObtain, bundle);
            this.f3120d.transact(3033, parcelObtain, null, 1);
        } finally {
            parcelObtain.recycle();
        }
    }

    @Override // p000.dq3
    /* JADX INFO: renamed from: o0 */
    public final void mo1286o0(xp3 xp3Var, int i, Surface surface, int i2, int i3) {
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
            parcelObtain.writeStrongInterface(xp3Var);
            parcelObtain.writeInt(i);
            C0863x8.m11956c0(parcelObtain, surface);
            parcelObtain.writeInt(i2);
            parcelObtain.writeInt(i3);
            this.f3120d.transact(3061, parcelObtain, null, 1);
        } finally {
            parcelObtain.recycle();
        }
    }

    @Override // p000.dq3
    /* JADX INFO: renamed from: p */
    public final void mo1287p(xp3 xp3Var, int i, Bundle bundle, Bundle bundle2, boolean z) {
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
            parcelObtain.writeStrongInterface(xp3Var);
            parcelObtain.writeInt(i);
            C0863x8.m11956c0(parcelObtain, bundle);
            C0863x8.m11956c0(parcelObtain, bundle2);
            parcelObtain.writeInt(z ? 1 : 0);
            this.f3120d.transact(3060, parcelObtain, null, 1);
        } finally {
            parcelObtain.recycle();
        }
    }

    @Override // p000.dq3
    /* JADX INFO: renamed from: p0 */
    public final void mo1288p0(xp3 xp3Var, int i) {
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
            parcelObtain.writeStrongInterface(xp3Var);
            parcelObtain.writeInt(i);
            this.f3120d.transact(3046, parcelObtain, null, 1);
        } finally {
            parcelObtain.recycle();
        }
    }

    @Override // p000.dq3
    /* JADX INFO: renamed from: q */
    public final void mo1289q(xp3 xp3Var, int i, int i2, int i3) {
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
            parcelObtain.writeStrongInterface(xp3Var);
            parcelObtain.writeInt(i);
            parcelObtain.writeInt(i2);
            parcelObtain.writeInt(i3);
            this.f3120d.transact(3051, parcelObtain, null, 1);
        } finally {
            parcelObtain.recycle();
        }
    }

    @Override // p000.dq3
    /* JADX INFO: renamed from: q0 */
    public final void mo1290q0(xp3 xp3Var, int i, boolean z) {
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
            parcelObtain.writeStrongInterface(xp3Var);
            parcelObtain.writeInt(i);
            parcelObtain.writeInt(z ? 1 : 0);
            this.f3120d.transact(3006, parcelObtain, null, 1);
        } finally {
            parcelObtain.recycle();
        }
    }

    @Override // p000.dq3
    /* JADX INFO: renamed from: r */
    public final void mo1291r(xp3 xp3Var, int i, IBinder iBinder, int i2, long j) {
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
            parcelObtain.writeStrongInterface(xp3Var);
            parcelObtain.writeInt(i);
            parcelObtain.writeStrongBinder(iBinder);
            parcelObtain.writeInt(i2);
            parcelObtain.writeLong(j);
            this.f3120d.transact(3012, parcelObtain, null, 1);
        } finally {
            parcelObtain.recycle();
        }
    }

    @Override // p000.dq3
    /* JADX INFO: renamed from: r0 */
    public final void mo1292r0(xp3 xp3Var, int i) {
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
            parcelObtain.writeStrongInterface(xp3Var);
            parcelObtain.writeInt(i);
            this.f3120d.transact(3034, parcelObtain, null, 1);
        } finally {
            parcelObtain.recycle();
        }
    }

    @Override // p000.dq3
    /* JADX INFO: renamed from: s */
    public final void mo1293s(xp3 xp3Var, int i) {
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
            parcelObtain.writeStrongInterface(xp3Var);
            parcelObtain.writeInt(i);
            this.f3120d.transact(3043, parcelObtain, null, 1);
        } finally {
            parcelObtain.recycle();
        }
    }

    @Override // p000.dq3
    /* JADX INFO: renamed from: s0 */
    public final void mo1294s0(xp3 xp3Var, int i, int i2) {
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
            parcelObtain.writeStrongInterface(xp3Var);
            parcelObtain.writeInt(i);
            parcelObtain.writeInt(i2);
            this.f3120d.transact(3017, parcelObtain, null, 1);
        } finally {
            parcelObtain.recycle();
        }
    }

    @Override // p000.dq3
    /* JADX INFO: renamed from: t */
    public final void mo1295t(xp3 xp3Var, int i, float f) {
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
            parcelObtain.writeStrongInterface(xp3Var);
            parcelObtain.writeInt(i);
            parcelObtain.writeFloat(f);
            this.f3120d.transact(3028, parcelObtain, null, 1);
        } finally {
            parcelObtain.recycle();
        }
    }

    @Override // p000.dq3
    /* JADX INFO: renamed from: t0 */
    public final void mo1296t0(xp3 xp3Var, int i, int i2, int i3, int i4) {
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
            parcelObtain.writeStrongInterface(xp3Var);
            parcelObtain.writeInt(i);
            parcelObtain.writeInt(i2);
            parcelObtain.writeInt(i3);
            parcelObtain.writeInt(i4);
            this.f3120d.transact(3023, parcelObtain, null, 1);
        } finally {
            parcelObtain.recycle();
        }
    }

    @Override // p000.dq3
    /* JADX INFO: renamed from: u */
    public final void mo1297u(xp3 xp3Var, int i, float f) {
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
            parcelObtain.writeStrongInterface(xp3Var);
            parcelObtain.writeInt(i);
            parcelObtain.writeFloat(f);
            this.f3120d.transact(3002, parcelObtain, null, 1);
        } finally {
            parcelObtain.recycle();
        }
    }

    @Override // p000.dq3
    /* JADX INFO: renamed from: u0 */
    public final void mo1298u0(xp3 xp3Var, int i, int i2, int i3) {
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
            parcelObtain.writeStrongInterface(xp3Var);
            parcelObtain.writeInt(i);
            parcelObtain.writeInt(i2);
            parcelObtain.writeInt(i3);
            this.f3120d.transact(3022, parcelObtain, null, 1);
        } finally {
            parcelObtain.recycle();
        }
    }

    @Override // p000.dq3
    /* JADX INFO: renamed from: v */
    public final void mo1299v(xp3 xp3Var, int i) {
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
            parcelObtain.writeStrongInterface(xp3Var);
            parcelObtain.writeInt(i);
            this.f3120d.transact(3004, parcelObtain, null, 1);
        } finally {
            parcelObtain.recycle();
        }
    }

    @Override // p000.dq3
    /* JADX INFO: renamed from: v0 */
    public final void mo1300v0(xp3 xp3Var, int i, int i2, Bundle bundle) {
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
            parcelObtain.writeStrongInterface(xp3Var);
            parcelObtain.writeInt(i);
            parcelObtain.writeInt(i2);
            C0863x8.m11956c0(parcelObtain, bundle);
            this.f3120d.transact(3055, parcelObtain, null, 1);
        } finally {
            parcelObtain.recycle();
        }
    }

    @Override // p000.dq3
    /* JADX INFO: renamed from: w0 */
    public final void mo1301w0(xp3 xp3Var, int i, boolean z) {
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
            parcelObtain.writeStrongInterface(xp3Var);
            parcelObtain.writeInt(i);
            parcelObtain.writeInt(z ? 1 : 0);
            this.f3120d.transact(3018, parcelObtain, null, 1);
        } finally {
            parcelObtain.recycle();
        }
    }

    @Override // p000.dq3
    /* JADX INFO: renamed from: x */
    public final void mo1302x(xp3 xp3Var, int i, Bundle bundle) {
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
            parcelObtain.writeStrongInterface(xp3Var);
            parcelObtain.writeInt(i);
            C0863x8.m11956c0(parcelObtain, bundle);
            this.f3120d.transact(3048, parcelObtain, null, 1);
        } finally {
            parcelObtain.recycle();
        }
    }

    @Override // p000.dq3
    /* JADX INFO: renamed from: y */
    public final void mo1303y(xp3 xp3Var, int i) {
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
            parcelObtain.writeStrongInterface(xp3Var);
            parcelObtain.writeInt(i);
            this.f3120d.transact(3041, parcelObtain, null, 1);
        } finally {
            parcelObtain.recycle();
        }
    }
}

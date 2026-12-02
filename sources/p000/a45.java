package p000;

import android.app.PendingIntent;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class a45 extends Binder implements xp3 {

    /* JADX INFO: renamed from: d */
    public final WeakReference f146d;

    /* JADX INFO: renamed from: e */
    public int f147e;

    public a45(r35 r35Var) {
        attachInterface(this, "androidx.media3.session.IMediaController");
        this.f146d = new WeakReference(r35Var);
        this.f147e = -1;
    }

    /* JADX INFO: renamed from: k */
    public static xp3 m106k(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("androidx.media3.session.IMediaController");
        if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof xp3)) {
            return (xp3) iInterfaceQueryLocalInterface;
        }
        wp3 wp3Var = new wp3();
        wp3Var.f39100d = iBinder;
        return wp3Var;
    }

    @Override // p000.xp3
    /* JADX INFO: renamed from: B */
    public final void mo107B(int i, Bundle bundle, Bundle bundle2) {
        if (bundle == null || bundle2 == null) {
            C0863x8.m11952a0("MediaControllerStub", "Ignoring custom command with null args.");
            return;
        }
        try {
            m110P(new y35(i, w58.m11395a(bundle), bundle2));
        } catch (RuntimeException e) {
            C0863x8.m11954b0("MediaControllerStub", "Ignoring malformed Bundle for SessionCommand", e);
        }
    }

    @Override // p000.xp3
    /* JADX INFO: renamed from: E */
    public final void mo108E(int i, Bundle bundle, Bundle bundle2) {
        int i2;
        if (bundle == null || bundle2 == null || (i2 = this.f147e) == -1) {
            return;
        }
        try {
            try {
                m110P(new rg1(de6.m2352q(i2, bundle), new be6(bundle2.getBoolean(be6.f2557d, false), bundle2.getBoolean(be6.f2558e, false)), (byte) 10));
            } catch (RuntimeException e) {
                C0863x8.m11954b0("MediaControllerStub", "Ignoring malformed Bundle for BundlingExclusions", e);
            }
        } catch (RuntimeException e2) {
            C0863x8.m11954b0("MediaControllerStub", "Ignoring malformed Bundle for PlayerInfo", e2);
        }
    }

    @Override // p000.xp3
    /* JADX INFO: renamed from: J */
    public final void mo109J(int i, Bundle bundle) {
        int i2;
        if (bundle == null || (i2 = this.f147e) == -1) {
            return;
        }
        try {
            m111R(i, gm4.m4149a(i2, bundle));
        } catch (RuntimeException e) {
            C0863x8.m11954b0("MediaControllerStub", "Ignoring malformed Bundle for LibraryResult", e);
        }
    }

    /* JADX INFO: renamed from: P */
    public final void m110P(z35 z35Var) {
        long jClearCallingIdentity = Binder.clearCallingIdentity();
        try {
            r35 r35Var = (r35) this.f146d.get();
            if (r35Var != null) {
                fh9.m3531f(r35Var.f29892a.f18998m, new RunnableC0172ek((Object) r35Var, (Object) z35Var, (byte) 21));
            }
        } finally {
            Binder.restoreCallingIdentity(jClearCallingIdentity);
        }
    }

    /* JADX INFO: renamed from: R */
    public final void m111R(int i, Object obj) {
        long jClearCallingIdentity = Binder.clearCallingIdentity();
        try {
            r35 r35Var = (r35) this.f146d.get();
            if (r35Var != null) {
                r35Var.f29893b.m11609g(i, obj);
                r35Var.f29892a.m6506j0(new RunnableC0293hu(r35Var, i, (byte) 2));
            }
        } finally {
            Binder.restoreCallingIdentity(jClearCallingIdentity);
        }
    }

    @Override // p000.xp3
    /* JADX INFO: renamed from: Y */
    public final void mo112Y(Bundle bundle, int i, boolean z) {
        Bundle bundle2 = new Bundle();
        bundle2.putBoolean(be6.f2557d, z);
        bundle2.putBoolean(be6.f2558e, true);
        mo108E(i, bundle, bundle2);
    }

    @Override // p000.xp3
    /* JADX INFO: renamed from: a */
    public final void mo113a(int i) {
        m110P(new x35((byte) 1));
    }

    @Override // p000.xp3
    /* JADX INFO: renamed from: c */
    public final void mo114c(int i, int i2, int i3) {
        m110P(new g35(i2, i3, (byte) 1));
    }

    @Override // p000.xp3
    /* JADX INFO: renamed from: d */
    public final void mo115d() {
        m110P(new x35((byte) 2));
    }

    @Override // p000.xp3
    /* JADX INFO: renamed from: o */
    public final void mo116o(int i, Bundle bundle) {
        if (bundle == null) {
            return;
        }
        try {
            tk1 tk1VarM10331a = tk1.m10331a(bundle);
            this.f147e = tk1VarM10331a.f34199b;
            m110P(new C0161e9((Object) tk1VarM10331a, (byte) 12));
        } catch (RuntimeException e) {
            C0863x8.m11954b0("MediaControllerStub", "Malformed Bundle for ConnectionResult. Disconnected from the session.", e);
            mo115d();
        }
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        final byte b = 1;
        if (i >= 1 && i <= 16777215) {
            parcel.enforceInterface("androidx.media3.session.IMediaController");
        }
        if (i == 1598968902) {
            parcel2.writeString("androidx.media3.session.IMediaController");
            return true;
        }
        byte b2 = 3;
        if (i == 4001) {
            parcel.readInt();
            String string = parcel.readString();
            int i3 = parcel.readInt();
            Bundle bundle = (Bundle) b04.m752P(parcel, Bundle.CREATOR);
            if (TextUtils.isEmpty(string)) {
                C0863x8.m11952a0("MediaControllerStub", "onChildrenChanged(): Ignoring empty parentId");
            } else if (i3 < 0) {
                C0863x8.m11952a0("MediaControllerStub", "onChildrenChanged(): Ignoring negative itemCount: " + i3);
            } else {
                if (bundle != null) {
                    try {
                        u45.m10606a(bundle);
                    } catch (RuntimeException e) {
                        C0863x8.m11954b0("MediaControllerStub", "Ignoring malformed Bundle for LibraryParams", e);
                    }
                }
                m110P(new x35(b2));
            }
        } else if (i != 4002) {
            byte b3 = 0;
            byte b4 = 0;
            byte b5 = 0;
            byte b6 = 0;
            switch (i) {
                case 3001:
                    mo116o(parcel.readInt(), (Bundle) b04.m752P(parcel, Bundle.CREATOR));
                    return true;
                case 3002:
                    mo118x0(parcel.readInt(), (Bundle) b04.m752P(parcel, Bundle.CREATOR));
                    return true;
                case 3003:
                    mo109J(parcel.readInt(), (Bundle) b04.m752P(parcel, Bundle.CREATOR));
                    return true;
                case 3004:
                    final int i4 = parcel.readInt();
                    ArrayList arrayListCreateTypedArrayList = parcel.createTypedArrayList(Bundle.CREATOR);
                    if (arrayListCreateTypedArrayList != null && this.f147e != -1) {
                        try {
                            final fl7 fl7VarM11800v = x11.m11800v(new u83(this) { // from class: t35

                                /* JADX INFO: renamed from: b */
                                public final /* synthetic */ a45 f33307b;

                                {
                                    this.f33307b = this;
                                }

                                @Override // p000.u83
                                public final Object apply(Object obj) {
                                    byte b7 = b;
                                    a45 a45Var = this.f33307b;
                                    Bundle bundle2 = (Bundle) obj;
                                    switch (b7) {
                                        case 0:
                                            break;
                                    }
                                    return kd1.m6176h(a45Var.f147e, bundle2);
                                }
                            }, arrayListCreateTypedArrayList);
                            final byte b7 = b3 == true ? 1 : 0;
                            m110P(new z35() { // from class: v35
                                @Override // p000.z35
                                /* JADX INFO: renamed from: a */
                                public final void mo2860a(r35 r35Var) {
                                    byte b8 = b7;
                                    y82 y82Var = y82.f41511i;
                                    int i5 = i4;
                                    switch (b8) {
                                        case 0:
                                            if (r35Var.m9178p()) {
                                                fl7 fl7Var = r35Var.f29911t;
                                                fl7 fl7Var2 = r35Var.f29912u;
                                                fl7 fl7Var3 = fl7VarM11800v;
                                                r35Var.f29909r = ms3.m7321k(fl7Var3);
                                                fl7 fl7VarM9147E = r35.m9147E(r35Var.f29910s, fl7Var3, r35Var.f29913v, r35Var.f29916y, r35Var.f29891H);
                                                r35Var.f29911t = fl7VarM9147E;
                                                r35Var.f29912u = r35.m9146D(fl7VarM9147E, fl7Var3, r35Var.f29891H, r35Var.f29913v, r35Var.f29916y, r35Var.m9177o());
                                                boolean zEquals = r35Var.f29911t.equals(fl7Var);
                                                r35Var.f29912u.equals(fl7Var2);
                                                l25 l25Var = r35Var.f29892a;
                                                l25Var.getClass();
                                                du4.m2560t(Looper.myLooper() == l25Var.f18998m.getLooper());
                                                f55 f55Var = l25Var.f18997l;
                                                f55Var.getClass();
                                                cs3 cs3VarM351t = AbstractC0021ak.m351t(new b68(-6));
                                                if (!zEquals) {
                                                    f55Var.m3310J();
                                                }
                                                cs3VarM351t.mo2098a(new hg1(r35Var, cs3VarM351t, i5), y82Var);
                                            }
                                            break;
                                        default:
                                            if (r35Var.m9178p()) {
                                                fl7 fl7Var4 = r35Var.f29911t;
                                                fl7 fl7Var5 = r35Var.f29912u;
                                                fl7 fl7Var6 = fl7VarM11800v;
                                                r35Var.f29910s = ms3.m7321k(fl7Var6);
                                                fl7 fl7VarM9147E2 = r35.m9147E(fl7Var6, r35Var.f29909r, r35Var.f29913v, r35Var.f29916y, r35Var.f29891H);
                                                r35Var.f29911t = fl7VarM9147E2;
                                                r35Var.f29912u = r35.m9146D(fl7VarM9147E2, r35Var.f29909r, r35Var.f29891H, r35Var.f29913v, r35Var.f29916y, r35Var.m9177o());
                                                boolean zEquals2 = r35Var.f29911t.equals(fl7Var4);
                                                r35Var.f29912u.equals(fl7Var5);
                                                l25 l25Var2 = r35Var.f29892a;
                                                l25Var2.getClass();
                                                du4.m2560t(Looper.myLooper() == l25Var2.f18998m.getLooper());
                                                f55 f55Var2 = l25Var2.f18997l;
                                                f55Var2.getClass();
                                                cs3 cs3VarM351t2 = AbstractC0021ak.m351t(new b68(-6));
                                                if (!zEquals2) {
                                                    f55Var2.m3310J();
                                                }
                                                cs3VarM351t2.mo2098a(new hg1(r35Var, cs3VarM351t2, i5), y82Var);
                                            }
                                            break;
                                    }
                                }
                            });
                        } catch (RuntimeException e2) {
                            C0863x8.m11954b0("MediaControllerStub", "Ignoring malformed Bundle for CommandButton", e2);
                        }
                    }
                    break;
                case 3005:
                    int i5 = parcel.readInt();
                    Parcelable.Creator creator = Bundle.CREATOR;
                    mo107B(i5, (Bundle) b04.m752P(parcel, creator), (Bundle) b04.m752P(parcel, creator));
                    return true;
                case 3006:
                    parcel.readInt();
                    mo115d();
                    return true;
                case 3007:
                    mo112Y((Bundle) b04.m752P(parcel, Bundle.CREATOR), parcel.readInt(), parcel.readInt() != 0);
                    return true;
                case 3008:
                    mo119z(parcel.readInt(), (Bundle) b04.m752P(parcel, Bundle.CREATOR));
                    return true;
                case 3009:
                    mo117w(parcel.readInt(), (Bundle) b04.m752P(parcel, Bundle.CREATOR));
                    return true;
                case 3010:
                    parcel.readInt();
                    Parcelable.Creator creator2 = Bundle.CREATOR;
                    Bundle bundle2 = (Bundle) b04.m752P(parcel, creator2);
                    Bundle bundle3 = (Bundle) b04.m752P(parcel, creator2);
                    if (bundle2 != null && bundle3 != null) {
                        try {
                            try {
                                m110P(new rg1(x58.m11898b(bundle2), xb6.m12076b(bundle3), (byte) 11));
                            } catch (RuntimeException e3) {
                                C0863x8.m11954b0("MediaControllerStub", "Ignoring malformed Bundle for Commands", e3);
                            }
                        } catch (RuntimeException e4) {
                            C0863x8.m11954b0("MediaControllerStub", "Ignoring malformed Bundle for SessionCommands", e4);
                        }
                    }
                    break;
                case 3011:
                    mo113a(parcel.readInt());
                    return true;
                case 3012:
                    parcel.readInt();
                    Bundle bundleM3526a = fh9.m3526a((Bundle) b04.m752P(parcel, Bundle.CREATOR));
                    if (bundleM3526a == null) {
                        C0863x8.m11952a0("MediaControllerStub", "Ignoring null Bundle for extras");
                        return true;
                    }
                    m110P(new u35(bundleM3526a, b4 == true ? 1 : 0));
                    return true;
                case 3013:
                    int i6 = parcel.readInt();
                    Parcelable.Creator creator3 = Bundle.CREATOR;
                    mo108E(i6, (Bundle) b04.m752P(parcel, creator3), (Bundle) b04.m752P(parcel, creator3));
                    return true;
                case 3014:
                    m110P(new C0161e9(parcel.readInt(), (PendingIntent) b04.m752P(parcel, PendingIntent.CREATOR)));
                    return true;
                case 3015:
                    parcel.readInt();
                    try {
                        y58.m12446a((Bundle) b04.m752P(parcel, Bundle.CREATOR));
                        m110P(new x35(b5 == true ? 1 : 0));
                    } catch (RuntimeException e5) {
                        C0863x8.m11954b0("MediaControllerStub", "Ignoring malformed Bundle for SessionError", e5);
                    }
                    break;
                case 3016:
                    final int i7 = parcel.readInt();
                    ArrayList arrayListCreateTypedArrayList2 = parcel.createTypedArrayList(Bundle.CREATOR);
                    if (arrayListCreateTypedArrayList2 != null && this.f147e != -1) {
                        try {
                            final byte b8 = b6 == true ? 1 : 0;
                            final fl7 fl7VarM11800v2 = x11.m11800v(new u83(this) { // from class: t35

                                /* JADX INFO: renamed from: b */
                                public final /* synthetic */ a45 f33307b;

                                {
                                    this.f33307b = this;
                                }

                                @Override // p000.u83
                                public final Object apply(Object obj) {
                                    byte b9 = b8;
                                    a45 a45Var = this.f33307b;
                                    Bundle bundle4 = (Bundle) obj;
                                    switch (b9) {
                                        case 0:
                                            break;
                                    }
                                    return kd1.m6176h(a45Var.f147e, bundle4);
                                }
                            }, arrayListCreateTypedArrayList2);
                            m110P(new z35() { // from class: v35
                                @Override // p000.z35
                                /* JADX INFO: renamed from: a */
                                public final void mo2860a(r35 r35Var) {
                                    byte b9 = b;
                                    y82 y82Var = y82.f41511i;
                                    int i8 = i7;
                                    switch (b9) {
                                        case 0:
                                            if (r35Var.m9178p()) {
                                                fl7 fl7Var = r35Var.f29911t;
                                                fl7 fl7Var2 = r35Var.f29912u;
                                                fl7 fl7Var3 = fl7VarM11800v2;
                                                r35Var.f29909r = ms3.m7321k(fl7Var3);
                                                fl7 fl7VarM9147E = r35.m9147E(r35Var.f29910s, fl7Var3, r35Var.f29913v, r35Var.f29916y, r35Var.f29891H);
                                                r35Var.f29911t = fl7VarM9147E;
                                                r35Var.f29912u = r35.m9146D(fl7VarM9147E, fl7Var3, r35Var.f29891H, r35Var.f29913v, r35Var.f29916y, r35Var.m9177o());
                                                boolean zEquals = r35Var.f29911t.equals(fl7Var);
                                                r35Var.f29912u.equals(fl7Var2);
                                                l25 l25Var = r35Var.f29892a;
                                                l25Var.getClass();
                                                du4.m2560t(Looper.myLooper() == l25Var.f18998m.getLooper());
                                                f55 f55Var = l25Var.f18997l;
                                                f55Var.getClass();
                                                cs3 cs3VarM351t = AbstractC0021ak.m351t(new b68(-6));
                                                if (!zEquals) {
                                                    f55Var.m3310J();
                                                }
                                                cs3VarM351t.mo2098a(new hg1(r35Var, cs3VarM351t, i8), y82Var);
                                            }
                                            break;
                                        default:
                                            if (r35Var.m9178p()) {
                                                fl7 fl7Var4 = r35Var.f29911t;
                                                fl7 fl7Var5 = r35Var.f29912u;
                                                fl7 fl7Var6 = fl7VarM11800v2;
                                                r35Var.f29910s = ms3.m7321k(fl7Var6);
                                                fl7 fl7VarM9147E2 = r35.m9147E(fl7Var6, r35Var.f29909r, r35Var.f29913v, r35Var.f29916y, r35Var.f29891H);
                                                r35Var.f29911t = fl7VarM9147E2;
                                                r35Var.f29912u = r35.m9146D(fl7VarM9147E2, r35Var.f29909r, r35Var.f29891H, r35Var.f29913v, r35Var.f29916y, r35Var.m9177o());
                                                boolean zEquals2 = r35Var.f29911t.equals(fl7Var4);
                                                r35Var.f29912u.equals(fl7Var5);
                                                l25 l25Var2 = r35Var.f29892a;
                                                l25Var2.getClass();
                                                du4.m2560t(Looper.myLooper() == l25Var2.f18998m.getLooper());
                                                f55 f55Var2 = l25Var2.f18997l;
                                                f55Var2.getClass();
                                                cs3 cs3VarM351t2 = AbstractC0021ak.m351t(new b68(-6));
                                                if (!zEquals2) {
                                                    f55Var2.m3310J();
                                                }
                                                cs3VarM351t2.mo2098a(new hg1(r35Var, cs3VarM351t2, i8), y82Var);
                                            }
                                            break;
                                    }
                                }
                            });
                        } catch (RuntimeException e6) {
                            C0863x8.m11954b0("MediaControllerStub", "Ignoring malformed Bundle for CommandButton", e6);
                        }
                    }
                    break;
                case 3017:
                    int i8 = parcel.readInt();
                    Parcelable.Creator creator4 = Bundle.CREATOR;
                    Bundle bundle4 = (Bundle) b04.m752P(parcel, creator4);
                    Bundle bundle5 = (Bundle) b04.m752P(parcel, creator4);
                    Bundle bundle6 = (Bundle) b04.m752P(parcel, creator4);
                    if (bundle4 == null || bundle5 == null) {
                        C0863x8.m11952a0("MediaControllerStub", "Ignoring custom command progress update with null args.");
                    } else {
                        try {
                            m110P(new h35(i8, w58.m11395a(bundle4), bundle5, bundle6));
                        } catch (RuntimeException e7) {
                            C0863x8.m11954b0("MediaControllerStub", "Ignoring malformed Bundle for SessionCommand", e7);
                        }
                    }
                    break;
                case 3018:
                    mo114c(parcel.readInt(), parcel.readInt(), parcel.readInt());
                    return true;
                default:
                    return super.onTransact(i, parcel, parcel2, i2);
            }
        } else {
            parcel.readInt();
            String string2 = parcel.readString();
            int i9 = parcel.readInt();
            Bundle bundle7 = (Bundle) b04.m752P(parcel, Bundle.CREATOR);
            if (TextUtils.isEmpty(string2)) {
                C0863x8.m11952a0("MediaControllerStub", "onSearchResultChanged(): Ignoring empty query");
            } else if (i9 < 0) {
                C0863x8.m11952a0("MediaControllerStub", "onSearchResultChanged(): Ignoring negative itemCount: " + i9);
            } else {
                if (bundle7 != null) {
                    try {
                        u45.m10606a(bundle7);
                    } catch (RuntimeException e8) {
                        C0863x8.m11954b0("MediaControllerStub", "Ignoring malformed Bundle for LibraryParams", e8);
                    }
                }
                m110P(new x35(b2));
            }
        }
        return true;
    }

    @Override // p000.xp3
    /* JADX INFO: renamed from: w */
    public final void mo117w(int i, Bundle bundle) {
        if (bundle == null) {
            return;
        }
        try {
            m110P(new w35(xb6.m12076b(bundle)));
        } catch (RuntimeException e) {
            C0863x8.m11954b0("MediaControllerStub", "Ignoring malformed Bundle for Commands", e);
        }
    }

    @Override // p000.xp3
    /* JADX INFO: renamed from: x0 */
    public final void mo118x0(int i, Bundle bundle) {
        if (bundle == null) {
            return;
        }
        try {
            m111R(i, b68.m923a(bundle));
        } catch (RuntimeException e) {
            C0863x8.m11954b0("MediaControllerStub", "Ignoring malformed Bundle for SessionResult", e);
        }
    }

    @Override // p000.xp3
    /* JADX INFO: renamed from: z */
    public final void mo119z(int i, Bundle bundle) {
        int i2;
        if (bundle == null || (i2 = this.f147e) == -1) {
            return;
        }
        try {
            m110P(new C0161e9((Object) a68.m172b(i2, bundle), (byte) 13));
        } catch (RuntimeException e) {
            C0863x8.m11954b0("MediaControllerStub", "Ignoring malformed Bundle for SessionPositionInfo", e);
        }
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }
}

package p000;

import android.R;
import android.os.Bundle;
import android.os.Message;
import android.os.Messenger;
import android.os.Parcel;
import android.os.RemoteException;
import android.support.v4.media.MediaBrowserCompat$MediaItem;
import android.util.Log;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import androidx.profileinstaller.ProfileInstallReceiver;
import com.google.android.gms.common.internal.AbstractC0102a;
import com.google.android.gms.identitycredentials.GetCredentialRequest;
import java.io.IOException;
import java.io.Serializable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public class ct7 implements gv0, cn1, InterfaceC0789v8, hb7, xq7, l87, tr2, InterfaceC0513nt, fm7 {

    /* JADX INFO: renamed from: k */
    public static ct7 f5079k;

    /* JADX INFO: renamed from: l */
    public static final dt7 f5080l = new dt7(0, false, false, 0, 0);

    /* JADX INFO: renamed from: m */
    public static final ct7 f5081m = new ct7(new float[]{0.8951f, -0.7502f, 0.0389f, 0.2664f, 1.7135f, -0.0685f, -0.1614f, 0.0367f, 1.0296f}, (byte) 1);

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f5082i;

    /* JADX INFO: renamed from: j */
    public Object f5083j;

    public ct7(byte b) {
        this.f5082i = b;
        switch (b) {
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                this.f5083j = a25.m51e(qb9.f28582b);
                break;
            case 13:
                b05 b05Var = new b05();
                this.f5083j = b05Var;
                if (!b05Var.f1930j) {
                    if (b05Var.f1931k) {
                        zu6.m13146a("ManagedValuesStore tried to enter composition twice. Did you attempt to install the same store multiple times or into two compositions?");
                    }
                    b05Var.m789a();
                    b05Var.f1931k = true;
                }
                break;
            case 19:
                this.f5083j = new LinkedHashSet();
                break;
            default:
                this.f5083j = new C0004a3(this);
                break;
        }
    }

    /* JADX INFO: renamed from: k */
    public static void m2109k(ct7 ct7Var, float f, float f2, int i) {
        oa1 oa1Var = (oa1) ct7Var.f5083j;
        if ((i & 4) != 0) {
            f = Float.intBitsToFloat((int) (oa1Var.m7889E() >> 32));
        }
        float f3 = f;
        if ((i & 8) != 0) {
            f2 = Float.intBitsToFloat((int) (oa1Var.m7889E() & 4294967295L));
        }
        ct7Var.m2114d(0.0f, 0.0f, f3, f2, 1);
    }

    /* JADX INFO: renamed from: o */
    public static synchronized ct7 m2110o() {
        ct7 ct7Var;
        ct7Var = f5079k;
        if (ct7Var == null) {
            ct7Var = new ct7((byte) 0, false);
            f5079k = ct7Var;
        }
        return ct7Var;
    }

    @Override // p000.gv0
    /* JADX INFO: renamed from: a */
    public final void mo2111a(ok1 ok1Var) {
        boolean z = ok1Var.f25698j == 0;
        AbstractC0102a abstractC0102a = (AbstractC0102a) this.f5083j;
        if (z) {
            abstractC0102a.m1945g(null, abstractC0102a.f4829x);
            return;
        }
        jl9 jl9Var = abstractC0102a.f4820o;
        if (jl9Var != null) {
            ((hc3) jl9Var.f16407j).mo3854k(ok1Var);
        }
    }

    @Override // p000.fm7
    public final void accept(Object obj, Object obj2) {
        vq8 vq8Var = (vq8) obj2;
        switch (this.f5082i) {
            case 27:
                az9 az9Var = (az9) ((by9) obj).m1946h();
                ay9 ay9Var = (ay9) this.f5083j;
                Parcel parcelObtain = Parcel.obtain();
                parcelObtain.writeInterfaceToken(az9Var.f41047f);
                int i = ly9.f20587a;
                parcelObtain.writeInt(1);
                ay9Var.writeToParcel(parcelObtain, 0);
                try {
                    az9Var.f41046e.transact(1, parcelObtain, null, 1);
                    parcelObtain.recycle();
                    vq8Var.m11094b(null);
                    return;
                } catch (Throwable th) {
                    parcelObtain.recycle();
                    throw th;
                }
            default:
                GetCredentialRequest getCredentialRequest = (GetCredentialRequest) this.f5083j;
                m14 m14Var = new m14(vq8Var);
                up3 up3Var = (up3) ((mq3) obj).m1946h();
                C0627qw c0627qw = new C0627qw(new wf1(-1, -1, 0, true), false);
                c0627qw.f29423k = false;
                sp3 sp3Var = (sp3) up3Var;
                Parcel parcelObtain2 = Parcel.obtain();
                parcelObtain2.writeInterfaceToken("com.google.android.gms.identitycredentials.internal.IIdentityCredentialService");
                int i2 = b1a.f1956a;
                parcelObtain2.writeStrongBinder(m14Var);
                b1a.m829b(parcelObtain2, getCredentialRequest);
                b1a.m829b(parcelObtain2, c0627qw);
                Parcel parcelObtain3 = Parcel.obtain();
                try {
                    sp3Var.f32683d.transact(1, parcelObtain2, parcelObtain3, 0);
                    parcelObtain3.readException();
                    return;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain3.recycle();
                }
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m2113c(C0951zm c0951zm, int i) {
        ((oa1) this.f5083j).m7923v().mo9336d(c0951zm, i);
    }

    /* JADX INFO: renamed from: d */
    public final void m2114d(float f, float f2, float f3, float f4, int i) {
        ((oa1) this.f5083j).m7923v().mo9346n(f, f2, f3, f4, i);
    }

    @Override // p000.l87
    /* JADX INFO: renamed from: e */
    public final void mo2115e(int i, Serializable serializable) {
        String str;
        switch (i) {
            case 1:
                str = "RESULT_INSTALL_SUCCESS";
                break;
            case 2:
                str = "RESULT_ALREADY_INSTALLED";
                break;
            case 3:
                str = "RESULT_UNSUPPORTED_ART_VERSION";
                break;
            case 4:
                str = "RESULT_NOT_WRITABLE";
                break;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                str = "RESULT_DESIRED_FORMAT_UNSUPPORTED";
                break;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                str = "RESULT_BASELINE_PROFILE_NOT_FOUND";
                break;
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                str = "RESULT_IO_EXCEPTION";
                break;
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                str = "RESULT_PARSE_EXCEPTION";
                break;
            case 9:
            default:
                str = "";
                break;
            case 10:
                str = "RESULT_INSTALL_SKIP_FILE_SUCCESS";
                break;
            case 11:
                str = "RESULT_DELETE_SKIP_FILE_SUCCESS";
                break;
        }
        if (i == 6 || i == 7 || i == 8) {
            Log.e("ProfileInstaller", str, (Throwable) serializable);
        } else {
            Log.d("ProfileInstaller", str);
        }
        ((ProfileInstallReceiver) this.f5083j).setResultCode(i);
    }

    @Override // p000.tr2
    /* JADX INFO: renamed from: f */
    public final ze7 mo2116f() throws Throwable {
        IOException iOException = null;
        while (!((lf7) this.f5083j).f19695k.f41779y) {
            try {
                wt7 wt7VarM6809b = ((lf7) this.f5083j).m6809b();
                if (!wt7VarM6809b.mo586c()) {
                    vt7 vt7VarMo587d = wt7VarM6809b.mo587d();
                    if (vt7VarMo587d.f37561b == null && vt7VarMo587d.f37562c == null) {
                        vt7VarMo587d = wt7VarM6809b.mo588g();
                    }
                    ck1 ck1Var = vt7VarMo587d.f37561b;
                    Throwable th = vt7VarMo587d.f37562c;
                    if (th != null) {
                        throw th;
                    }
                    if (ck1Var != null) {
                        ((lf7) this.f5083j).f19700p.addFirst(ck1Var);
                    }
                }
                return wt7VarM6809b.mo585b();
            } catch (IOException e) {
                if (iOException == null) {
                    iOException = e;
                } else {
                    kf2.m6228h(iOException, e);
                }
                if (!((lf7) this.f5083j).m6808a(null)) {
                    throw iOException;
                }
            }
        }
        bf2.m1141l("Canceled");
        return null;
    }

    @Override // p000.InterfaceC0789v8
    /* JADX INFO: renamed from: g */
    public final void mo2117g(Object obj) {
        Map map = (Map) obj;
        w23 w23Var = (w23) this.f5083j;
        ArrayList arrayList = new ArrayList(map.values());
        int[] iArr = new int[arrayList.size()];
        for (int i = 0; i < arrayList.size(); i++) {
            iArr[i] = ((Boolean) arrayList.get(i)).booleanValue() ? 0 : -1;
        }
        s23 s23Var = (s23) w23Var.f37992F.pollFirst();
        if (s23Var == null) {
            Log.w("FragmentManager", "No permissions were requested for " + this);
        } else {
            String str = s23Var.f31455i;
            if (w23Var.f38005c.m9597E(str) == null) {
                Log.w("FragmentManager", "Permission request result delivered for unknown Fragment " + str);
            }
        }
    }

    @Override // p000.InterfaceC0513nt
    public final tw2 get(int i) {
        return (tw2) this.f5083j;
    }

    @Override // p000.tr2
    /* JADX INFO: renamed from: h */
    public final lf7 mo2118h() {
        return (lf7) this.f5083j;
    }

    @Override // p000.cn1
    /* JADX INFO: renamed from: i */
    public final boolean mo1820i(an1 an1Var) {
        an1Var.getClass();
        return an1Var.m420a1((an1) this.f5083j);
    }

    @Override // p000.l87
    /* JADX INFO: renamed from: j */
    public final void mo2119j() {
        Log.d("ProfileInstaller", "DIAGNOSTIC_PROFILE_IS_COMPRESSED");
    }

    /* JADX INFO: renamed from: l */
    public C0931z2 mo2120l(int i) {
        return null;
    }

    /* JADX INFO: renamed from: m */
    public C0931z2 mo2121m(int i) {
        return null;
    }

    /* JADX INFO: renamed from: n */
    public final ig8 m2122n() {
        return (ig8) ((mg8) this.f5083j).getValue();
    }

    /* JADX INFO: renamed from: p */
    public void mo2123p() {
        View view = (View) this.f5083j;
        if (view != null) {
            ((InputMethodManager) view.getContext().getSystemService("input_method")).hideSoftInputFromWindow(view.getWindowToken(), 0);
        }
    }

    /* JADX INFO: renamed from: q */
    public final void m2124q(float f, float f2, float f3, float f4) {
        oa1 oa1Var = (oa1) this.f5083j;
        x61 x61VarM7923v = oa1Var.m7923v();
        float fIntBitsToFloat = Float.intBitsToFloat((int) (oa1Var.m7889E() >> 32)) - (f3 + f);
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (oa1Var.m7889E() & 4294967295L)) - (f4 + f2);
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) & 4294967295L);
        if (Float.intBitsToFloat((int) (jFloatToRawIntBits >> 32)) < 0.0f || Float.intBitsToFloat((int) (4294967295L & jFloatToRawIntBits)) < 0.0f) {
            ry3.m9449a("Width and height must be greater than or equal to zero");
        }
        oa1Var.m7907Y(jFloatToRawIntBits);
        x61VarM7923v.mo9347o(f, f2);
    }

    /* JADX INFO: renamed from: r */
    public final void m2125r(Bundle bundle, String str, List list) throws RemoteException {
        Bundle bundle2 = new Bundle();
        bundle2.putString("data_media_item_id", str);
        bundle2.putBundle("data_options", bundle);
        bundle2.putBundle("data_notify_children_changed_options", null);
        if (list != null) {
            bundle2.putParcelableArrayList("data_media_item_list", r00.m9101n(list, MediaBrowserCompat$MediaItem.CREATOR));
        }
        Message messageObtain = Message.obtain();
        messageObtain.what = 3;
        messageObtain.arg1 = 2;
        messageObtain.setData(bundle2);
        ((Messenger) this.f5083j).send(messageObtain);
    }

    /* JADX INFO: renamed from: s */
    public boolean mo2126s(int i, int i2, Bundle bundle) {
        return false;
    }

    /* JADX INFO: renamed from: t */
    public final void m2127t(float f, long j) {
        x61 x61VarM7923v = ((oa1) this.f5083j).m7923v();
        int i = (int) (j >> 32);
        int i2 = (int) (j & 4294967295L);
        x61VarM7923v.mo9347o(Float.intBitsToFloat(i), Float.intBitsToFloat(i2));
        x61VarM7923v.mo9334b(f);
        x61VarM7923v.mo9347o(-Float.intBitsToFloat(i), -Float.intBitsToFloat(i2));
    }

    public final String toString() {
        switch (this.f5082i) {
            case 1:
                return "Bradford";
            default:
                return super.toString();
        }
    }

    /* JADX INFO: renamed from: u */
    public final void m2128u(long j, float f, float f2) {
        x61 x61VarM7923v = ((oa1) this.f5083j).m7923v();
        int i = (int) (j >> 32);
        int i2 = (int) (j & 4294967295L);
        x61VarM7923v.mo9347o(Float.intBitsToFloat(i), Float.intBitsToFloat(i2));
        x61VarM7923v.mo9333a(f, f2);
        x61VarM7923v.mo9347o(-Float.intBitsToFloat(i), -Float.intBitsToFloat(i2));
    }

    /* JADX INFO: renamed from: v */
    public void mo2129v() {
        View viewFindViewById;
        View view = (View) this.f5083j;
        if (view != null) {
            if (view.isInEditMode() || view.onCheckIsTextEditor()) {
                view.requestFocus();
                viewFindViewById = view;
            } else {
                viewFindViewById = view.getRootView().findFocus();
            }
            if (viewFindViewById == null) {
                viewFindViewById = view.getRootView().findViewById(R.id.content);
            }
            if (viewFindViewById == null || !viewFindViewById.hasWindowFocus()) {
                return;
            }
            viewFindViewById.post(new RunnableC0001a0(viewFindViewById, (byte) 22));
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00a1, code lost:
    
        if (r11 != r5) goto L30;
     */
    /* JADX INFO: renamed from: w */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m2130w(p000.km3 r7, p000.y73 r8, p000.n99 r9, java.lang.String r10, p000.nn1 r11) {
        /*
            Method dump skipped, instruction units count: 231
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.ct7.m2130w(km3, y73, n99, java.lang.String, nn1):java.lang.Object");
    }

    /* JADX INFO: renamed from: x */
    public final void m2131x(float f, float f2) {
        ((oa1) this.f5083j).m7923v().mo9347o(f, f2);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x003a  */
    /* JADX INFO: renamed from: y */
    public final void m2132y(ig8 ig8Var) {
        Object value;
        ig8 ig8Var2;
        ig8Var.getClass();
        mg8 mg8Var = (mg8) this.f5083j;
        do {
            value = mg8Var.getValue();
            ig8Var2 = (ig8) value;
            if ((ig8Var2 instanceof ne7) || z14.m12812k(ig8Var2, qb9.f28582b)) {
                ig8Var2 = ig8Var;
            } else if (ig8Var2 instanceof wu1) {
                if (ig8Var.f14550a > ((wu1) ig8Var2).f14550a) {
                    ig8Var2 = ig8Var;
                }
            } else if (!(ig8Var2 instanceof av2)) {
                if (ig8Var2 instanceof cm5) {
                    fr2.m3619r("This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542");
                    return;
                } else {
                    fr2.m3615n();
                    return;
                }
            }
        } while (!mg8Var.m7179k(value, ig8Var2));
    }

    @Override // p000.hb7
    public final Object get() {
        return this.f5083j;
    }

    public /* synthetic */ ct7(Object obj, byte b) {
        this.f5082i = b;
        this.f5083j = obj;
    }

    public ct7(AbstractC0102a abstractC0102a) {
        this.f5082i = (byte) 3;
        Objects.requireNonNull(abstractC0102a);
        this.f5083j = abstractC0102a;
    }

    public ct7(jv7 jv7Var) {
        this.f5082i = (byte) 25;
        this.f5083j = new WeakReference(jv7Var);
    }

    public /* synthetic */ ct7(byte b, boolean z) {
        this.f5082i = b;
    }

    public ct7(vx9 vx9Var) {
        this.f5082i = (byte) 22;
        this.f5083j = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60L, TimeUnit.SECONDS, new SynchronousQueue(), vx9Var);
    }

    /* JADX INFO: renamed from: b */
    public void mo2112b(int i, C0931z2 c0931z2, String str, Bundle bundle) {
    }
}

package p000;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.media.browse.MediaBrowser;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.service.media.MediaBrowserService;
import android.text.method.KeyListener;
import android.text.method.NumberKeyListener;
import android.util.Log;
import android.webkit.WebView;
import androidx.sqlite.driver.bundled.BundledSQLiteConnectionKt;
import androidx.sqlite.driver.bundled.BundledSQLiteDriverKt;
import java.lang.reflect.InvocationHandler;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import org.chromium.support_lib_boundary.JsReplyProxyBoundaryInterface;
import org.chromium.support_lib_boundary.WebMessageBoundaryInterface;
import org.chromium.support_lib_boundary.WebMessageListenerBoundaryInterface;
import org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface;
import org.chromium.support_lib_boundary.WebMessagePortBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class jl9 implements WebMessageListenerBoundaryInterface, lu7, bv1, bt8, gp1, InterfaceC0513nt, fm7, xr5 {

    /* JADX INFO: renamed from: k */
    public static final q93 f16405k = new q93((byte) 1);

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f16406i;

    /* JADX INFO: renamed from: j */
    public Object f16407j;

    public jl9(byte b) {
        u95 u95Var;
        this.f16406i = b;
        switch (b) {
            case 4:
                this.f16407j = new LinkedHashMap();
                break;
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                this.f16407j = new d65((byte) 12);
                break;
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                this.f16407j = new ConcurrentHashMap(16);
                break;
            case 17:
                this.f16407j = new HashMap();
                break;
            case 18:
                this.f16407j = Build.VERSION.SDK_INT >= 28 ? new C0769up((byte) 26) : new C0958zt((byte) 26);
                break;
            default:
                xa7 xa7Var = xa7.f40023c;
                try {
                    u95Var = (u95) Class.forName("androidx.datastore.preferences.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
                } catch (Exception unused) {
                    u95Var = f16405k;
                }
                u95[] u95VarArr = {q93.f28539b, u95Var};
                c05 c05Var = new c05();
                c05Var.f3513a = u95VarArr;
                Charset charset = i14.f13605a;
                this.f16407j = c05Var;
                break;
        }
    }

    /* JADX INFO: renamed from: h */
    public static wh4 m5734h(int i, jl9 jl9Var) {
        yi4 yi4Var = (yi4) jl9Var.f16407j;
        nd8 nd8VarM4155c = gm7.m4155c();
        y73 y73VarMo1705e = nd8VarM4155c != null ? nd8VarM4155c.mo1705e() : null;
        nd8 nd8VarM4156d = gm7.m4156d(nd8VarM4155c);
        try {
            ri4 ri4Var = (ri4) yi4Var.f41917f.getValue();
            return yi4Var.f41928q.m12144a(i, ri4Var.f30564j, yi4Var.f41915d, new ui4(i, ri4Var));
        } finally {
            gm7.m4158f(nd8VarM4155c, nd8VarM4156d, y73VarMo1705e);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m5735a() {
        ((cj1) this.f16407j).getClass();
    }

    @Override // p000.fm7
    public final void accept(Object obj, Object obj2) {
        mz9 mz9Var = new mz9((vq8) obj2, (byte) 0);
        e0a e0aVar = (e0a) ((pz9) obj).m1946h();
        fx0 fx0Var = (fx0) this.f16407j;
        Parcel parcelM12347k = e0aVar.m12347k();
        int i = tz9.f34915a;
        parcelM12347k.writeStrongBinder(mz9Var);
        tz9.m10596c(parcelM12347k, fx0Var);
        e0aVar.m12346P(parcelM12347k, 1);
    }

    /* JADX INFO: renamed from: b */
    public final y85 m5736b(br3 br3Var, x85 x85Var, hb8 hb8Var, dx7 dx7Var) {
        y85 y85Var;
        int iAbs;
        y85 y85Var2;
        w41 w41Var = br3Var.f3167k;
        tu6 tu6Var = br3Var.f3172p;
        if (w41Var.f38104i) {
            jf7 jf7VarM3495c = ((ff7) this.f16407j).m3495c();
            if (jf7VarM3495c != null) {
                synchronized (jf7VarM3495c.f16166c) {
                    of7 of7Var = (of7) ((LinkedHashMap) ((h66) jf7VarM3495c.f16164a.f13377c).f12248k).get(x85Var);
                    y85Var = of7Var != null ? new y85(of7Var.f25320a, of7Var.f25321b) : null;
                    if (y85Var == null) {
                        tf1 tf1Var = jf7VarM3495c.f16165b;
                        ArrayList arrayList = (ArrayList) ((LinkedHashMap) tf1Var.f33881k).get(x85Var);
                        if (arrayList == null) {
                            y85Var = null;
                        } else {
                            int size = arrayList.size();
                            int i = 0;
                            while (true) {
                                if (i >= size) {
                                    y85Var2 = null;
                                    break;
                                }
                                qf7 qf7Var = (qf7) arrayList.get(i);
                                oq3 oq3Var = (oq3) qf7Var.f28712a.get();
                                y85Var2 = oq3Var != null ? new y85(oq3Var, qf7Var.f28713b) : null;
                                if (y85Var2 != null) {
                                    break;
                                }
                                i++;
                            }
                            tf1Var.m10277c();
                            y85Var = y85Var2;
                        }
                    }
                    if (y85Var != null && !y85Var.f41516a.mo3995c()) {
                        jf7VarM3495c.m5688a(x85Var);
                    }
                }
            } else {
                y85Var = null;
            }
            if (y85Var != null) {
                oq3 oq3Var2 = y85Var.f41516a;
                sx0 sx0Var = oq3Var2 instanceof sx0 ? (sx0) oq3Var2 : null;
                if (sx0Var != null) {
                    Bitmap.Config config = sx0Var.f32993a.getConfig();
                    if (config == null) {
                        config = Bitmap.Config.ARGB_8888;
                    }
                    if (C0823w5.m11387z(config) && !((Boolean) C0863x8.m11932G(br3Var, er3.f8263f)).booleanValue()) {
                        return null;
                    }
                }
                String str = (String) x85Var.f39955b.get("coil#size");
                if (str == null) {
                    Object obj = y85Var.f41517b.get("coil#is_sampled");
                    Boolean bool = obj instanceof Boolean ? (Boolean) obj : null;
                    if ((bool != null ? bool.booleanValue() : false) || (!z14.m12812k(hb8Var, hb8.f12501c) && tu6Var != tu6.f34696j)) {
                        int iMo3994b = oq3Var2.mo3994b();
                        int iMo3993a = oq3Var2.mo3993a();
                        hb8 hb8Var2 = oq3Var2 instanceof sx0 ? (hb8) C0863x8.m11932G(br3Var, dr3.f6559b) : hb8.f12501c;
                        w82 w82Var = hb8Var.f12502a;
                        int i2 = w82Var instanceof u82 ? ((u82) w82Var).f35270a : Integer.MAX_VALUE;
                        w82 w82Var2 = hb8Var2.f12502a;
                        int iMin = Math.min(i2, w82Var2 instanceof u82 ? ((u82) w82Var2).f35270a : Integer.MAX_VALUE);
                        w82 w82Var3 = hb8Var.f12503b;
                        int i3 = w82Var3 instanceof u82 ? ((u82) w82Var3).f35270a : Integer.MAX_VALUE;
                        w82 w82Var4 = hb8Var2.f12503b;
                        int iMin2 = Math.min(i3, w82Var4 instanceof u82 ? ((u82) w82Var4).f35270a : Integer.MAX_VALUE);
                        double d = ((double) iMin) / ((double) iMo3994b);
                        double d2 = ((double) iMin2) / ((double) iMo3993a);
                        int iOrdinal = ((iMin == Integer.MAX_VALUE || iMin2 == Integer.MAX_VALUE) ? dx7.f6866j : dx7Var).ordinal();
                        if (iOrdinal != 0) {
                            if (iOrdinal != 1) {
                                fr2.m3615n();
                                return null;
                            }
                            if (d < d2) {
                                iAbs = Math.abs(iMin - iMo3994b);
                            } else {
                                iAbs = Math.abs(iMin2 - iMo3993a);
                                d = d2;
                            }
                        } else if (d > d2) {
                            iAbs = Math.abs(iMin - iMo3994b);
                        } else {
                            iAbs = Math.abs(iMin2 - iMo3993a);
                            d = d2;
                        }
                        if (iAbs > 1) {
                            int iOrdinal2 = tu6Var.ordinal();
                            if (iOrdinal2 != 0) {
                                if (iOrdinal2 != 1) {
                                    fr2.m3615n();
                                    return null;
                                }
                                if (d <= 1.0d) {
                                }
                            } else if (d == 1.0d) {
                            }
                        }
                    }
                    return y85Var;
                }
                if (str.equals(hb8Var.toString())) {
                    return y85Var;
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public final KeyListener m5737c(KeyListener keyListener) {
        if ((keyListener instanceof NumberKeyListener) || (keyListener instanceof en2)) {
            return keyListener;
        }
        if (keyListener == null) {
            return null;
        }
        return keyListener instanceof NumberKeyListener ? keyListener : new en2(keyListener);
    }

    /* JADX WARN: Code duplicated, block: B:29:0x00d3  */
    /* JADX INFO: renamed from: d */
    public final x85 m5738d(br3 br3Var, Object obj, yu5 yu5Var, hf3 hf3Var) {
        String str;
        String strM2564x;
        w41 w41Var = br3Var.f3167k;
        Map map = br3Var.f3160d;
        if (w41Var != w41.f38102n) {
            List list = ((ff7) this.f16407j).f9314c.f35631c;
            int size = list.size();
            int i = 0;
            while (true) {
                if (i < size) {
                    ox5 ox5Var = (ox5) list.get(i);
                    C0324ip c0324ip = (C0324ip) ox5Var.f26456i;
                    if (((p91) ox5Var.f26457j).m8339e(obj)) {
                        c0324ip.getClass();
                        switch (c0324ip.f14988a) {
                            case 0:
                                rd9 rd9Var = (rd9) obj;
                                if (!z14.m12812k(rd9Var.f30338c, "android.resource")) {
                                    str = null;
                                } else {
                                    Configuration configuration = yu5Var.f42367a.getResources().getConfiguration();
                                    Bitmap.Config[] configArr = qh9.f28839a;
                                    str = rd9Var + ":" + (configuration.uiMode & 48);
                                }
                                break;
                            case 1:
                                rd9 rd9Var2 = (rd9) obj;
                                String str2 = rd9Var2.f30338c;
                                if (!(str2 == null || str2.equals("file")) || rd9Var2.f30340e == null) {
                                    str = null;
                                } else {
                                    Bitmap.Config[] configArr2 = qh9.f28839a;
                                    if ((z14.m12812k(rd9Var2.f30338c, "file") && z14.m12812k(xb1.m12060k0(du4.m2531B(rd9Var2)), "android_asset")) || !((Boolean) C0863x8.m11933H(yu5Var, dr3.f6560c)).booleanValue() || (strM2564x = du4.m2564x(rd9Var2)) == null) {
                                        str = null;
                                    } else {
                                        ku2 ku2Var = yu5Var.f42372f;
                                        String str3 = hz5.f13543j;
                                        str = rd9Var2 + "-" + ((Long) ku2Var.m6392A(C0431ll.m6871q(strM2564x)).f1684g);
                                    }
                                }
                                break;
                            default:
                                str = ((rd9) obj).f30336a;
                                break;
                        }
                        if (str == null) {
                        }
                    }
                    i++;
                } else {
                    str = null;
                }
            }
            if (str != null) {
                if (((List) C0863x8.m11932G(br3Var, dr3.f6558a)).isEmpty()) {
                    return new x85(str, map);
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap(map);
                linkedHashMap.put("coil#size", yu5Var.f42368b.toString());
                return new x85(str, linkedHashMap);
            }
        }
        return null;
    }

    @Override // p000.xr5
    /* JADX INFO: renamed from: e */
    public final /* synthetic */ void mo2695e(z3a z3aVar) {
        ((CountDownLatch) this.f16407j).countDown();
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0092 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:32:0x0094 A[LOOP:0: B:20:0x004f->B:32:0x0094, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:50:0x0097 A[EDGE_INSN: B:50:0x0097->B:33:0x0097 BREAK  A[LOOP:0: B:20:0x004f->B:32:0x0094], SYNTHETIC] */
    /* JADX INFO: renamed from: f */
    public final Object m5739f(u71 u71Var, w73 w73Var) {
        xa8 xa8Var;
        u71 u71Var2;
        if (((iv0) this.f16407j) == null) {
            yu6.m12720b("Called runAndWatch on a manager that has been disposed of");
        }
        iv0 iv0Var = (iv0) this.f16407j;
        if ((iv0Var instanceof xa8) && (u71Var2 = (xa8Var = (xa8) iv0Var).f40030n) != null && !u71Var2.equals(u71Var)) {
            pd5 pd5Var = new pd5();
            u71 u71Var3 = xa8Var.f40030n;
            if (u71Var3 == null) {
                yu6.m12720b("promote must only be called when a manager is managing subscriptions for one channel and needs to start managing them for a second");
            }
            ye5 ye5Var = xa8Var.f40028l;
            ArrayList arrayList = pd5Var.f27155k;
            if (ye5Var != null) {
                Object[] objArr = ye5Var.f41744b;
                long[] jArr = ye5Var.f41743a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i = 0;
                    while (true) {
                        long j = jArr[i];
                        if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                            if (i != length) {
                                break;
                                break;
                            }
                            i++;
                        } else {
                            int i2 = 8;
                            int i3 = 8 - ((~(i - length)) >>> 31);
                            int i4 = 0;
                            while (i4 < i3) {
                                if ((j & 255) < 128) {
                                    arrayList.add(new md5(objArr[(i << 3) + i4], u71Var3));
                                }
                                j >>= i2;
                                i4++;
                                i2 = i2;
                            }
                            if (i3 != i2) {
                                break;
                            }
                            if (i != length) {
                                break;
                            }
                            i++;
                        }
                    }
                }
            } else {
                Object obj = xa8Var.f40026j;
                obj.getClass();
                arrayList.add(new md5(obj, u71Var3));
            }
            pd5Var.mo5287Y0();
            xa8Var.mo5289a1();
            this.f16407j = pd5Var;
        }
        iv0 iv0Var2 = (iv0) this.f16407j;
        iv0Var2.getClass();
        nd8 nd8VarMo1714u = sd8.m9761h().mo1714u(iv0Var2.mo5308t1(u71Var));
        iv0Var2.mo5286X0(u71Var);
        try {
            nd8 nd8VarM7469j = nd8VarMo1714u.m7469j();
            try {
                Object objMo240b = w73Var.mo240b();
                nd8.m7467q(nd8VarM7469j);
                nd8VarMo1714u.mo1704c();
                iv0Var2.mo5287Y0();
                return objMo240b;
            } catch (Throwable th) {
                nd8.m7467q(nd8VarM7469j);
                throw th;
            }
        } catch (Throwable th2) {
            nd8VarMo1714u.mo1704c();
            throw th2;
        }
    }

    @Override // p000.gp1
    /* JADX INFO: renamed from: g */
    public final Object mo4221g(fp1 fp1Var) {
        return ((j34) this.f16407j).mo37c(fp1Var);
    }

    @Override // p000.InterfaceC0513nt
    public final tw2 get(int i) {
        return ((bx2[]) this.f16407j)[i];
    }

    @Override // org.chromium.support_lib_boundary.FeatureFlagHolderBoundaryInterface
    public final String[] getSupportedFeatures() {
        return new String[]{"WEB_MESSAGE_LISTENER", "WEB_MESSAGE_ARRAY_BUFFER"};
    }

    @Override // p000.bt8
    /* JADX INFO: renamed from: i */
    public final void mo803i(bh1 bh1Var, k93 k93Var, int i) {
        k93Var.m6067d0(-1134468957);
        int i2 = (k93Var.m6070f(this) ? 32 : 16) | i;
        if (k93Var.m6053T(i2 & 1, (i2 & 19) != 18)) {
            em2.m3015b(((vv8) this.f16407j).m11142b().f37527k.toString(), bh1Var, k93Var, 48);
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new C0090cd(this, bh1Var, i, (byte) 19);
        }
    }

    @Override // p000.lu7
    /* JADX INFO: renamed from: j */
    public final ku7 mo2698j(String str) {
        int i = e21.f7046a;
        d21 d21Var = new d21(BundledSQLiteDriverKt.nativeOpen(str, 6));
        try {
            for (Map.Entry entry : ((LinkedHashMap) this.f16407j).entrySet()) {
                String str2 = (String) entry.getKey();
                String str3 = (String) entry.getValue();
                str2.getClass();
                if (d21Var.f5380j) {
                    rq4.m9407y(21, "connection is closed");
                    throw null;
                }
                BundledSQLiteConnectionKt.nativeLoadExtension(d21Var.f5379i, str2, str3);
            }
            return d21Var;
        } catch (Throwable th) {
            d21Var.close();
            throw th;
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m5740k(Object obj) {
        MediaBrowserService.Result result = (MediaBrowserService.Result) this.f16407j;
        if (!(obj instanceof List)) {
            if (!(obj instanceof Parcel)) {
                result.sendResult(null);
                return;
            }
            Parcel parcel = (Parcel) obj;
            parcel.setDataPosition(0);
            result.sendResult(MediaBrowser.MediaItem.CREATOR.createFromParcel(parcel));
            parcel.recycle();
            return;
        }
        List<Parcel> list = (List) obj;
        ArrayList arrayList = new ArrayList(list.size());
        for (Parcel parcel2 : list) {
            parcel2.setDataPosition(0);
            arrayList.add((MediaBrowser.MediaItem) MediaBrowser.MediaItem.CREATOR.createFromParcel(parcel2));
            parcel2.recycle();
        }
        result.sendResult(arrayList);
    }

    /* JADX INFO: renamed from: l */
    public final void m5741l(boolean z) {
        nn2 nn2Var = (nn2) ((dz3) ((vk1) this.f16407j).f37208i).f6938k;
        if (nn2Var.f24091k != z) {
            if (nn2Var.f24090j != null) {
                vm2 vm2VarM11068a = vm2.m11068a();
                mn2 mn2Var = nn2Var.f24090j;
                vm2VarM11068a.getClass();
                bv4.m1343k(mn2Var, "initCallback cannot be null");
                ReentrantReadWriteLock reentrantReadWriteLock = vm2VarM11068a.f37269a;
                reentrantReadWriteLock.writeLock().lock();
                try {
                    vm2VarM11068a.f37270b.remove(mn2Var);
                    reentrantReadWriteLock.writeLock().unlock();
                } catch (Throwable th) {
                    reentrantReadWriteLock.writeLock().unlock();
                    throw th;
                }
            }
            nn2Var.f24091k = z;
            if (z) {
                nn2.m7675a(nn2Var.f24089i, vm2.m11068a().m11071c());
            }
        }
    }

    /* JADX INFO: renamed from: m */
    public final nr1 m5742m() throws PackageManager.NameNotFoundException {
        String string;
        kc3 kc3Var = (kc3) this.f16407j;
        PackageInfo packageInfo = kc3Var.getPackageManager().getPackageInfo(kc3Var.getPackageName(), 132);
        ArrayList arrayList = new ArrayList();
        ServiceInfo[] serviceInfoArr = packageInfo.services;
        if (serviceInfoArr != null) {
            for (ServiceInfo serviceInfo : serviceInfoArr) {
                Bundle bundle = serviceInfo.metaData;
                if (bundle != null && (string = bundle.getString("androidx.credentials.CREDENTIAL_PROVIDER_KEY")) != null) {
                    arrayList.add(string);
                }
            }
        }
        List listM12040T0 = xb1.m12040T0(arrayList);
        if (listM12040T0.isEmpty()) {
            return null;
        }
        Iterator it = listM12040T0.iterator();
        nr1 nr1Var = null;
        while (it.hasNext()) {
            try {
                Object objNewInstance = Class.forName((String) it.next()).getConstructor(Context.class).newInstance(kc3Var);
                objNewInstance.getClass();
                nr1 nr1Var2 = (nr1) objNewInstance;
                if (!nr1Var2.isAvailableOnDevice()) {
                    continue;
                } else {
                    if (nr1Var != null) {
                        Log.i("CredProviderFactory", "Only one active OEM CredentialProvider allowed");
                        return null;
                    }
                    nr1Var = nr1Var2;
                }
            } catch (Throwable unused) {
            }
        }
        return nr1Var;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x006a  */
    /* JADX WARN: Code duplicated, block: B:19:0x0092 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:20:0x0094  */
    /* JADX WARN: Code duplicated, block: B:22:0x0098  */
    /* JADX WARN: Code duplicated, block: B:24:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:26:0x00b2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:27:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:28:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:29:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:32:0x00c6 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:34:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:35:? A[RETURN, SYNTHETIC] */
    @Override // org.chromium.support_lib_boundary.WebMessageListenerBoundaryInterface
    public final void onPostMessage(WebView webView, InvocationHandler invocationHandler, Uri uri, boolean z, InvocationHandler invocationHandler2) {
        js7 js7Var;
        js7 js7Var2;
        C0867xc c0867xc;
        boolean z2;
        String str;
        String str2;
        WebMessageBoundaryInterface webMessageBoundaryInterface = (WebMessageBoundaryInterface) hz0.m4774f0(WebMessageBoundaryInterface.class, invocationHandler);
        InvocationHandler[] ports = webMessageBoundaryInterface.getPorts();
        vk1[] vk1VarArr = new vk1[ports.length];
        for (int i = 0; i < ports.length; i++) {
            InvocationHandler invocationHandler3 = ports[i];
            vk1 vk1Var = new vk1();
            vk1Var.f37208i = (WebMessagePortBoundaryInterface) hz0.m4774f0(WebMessagePortBoundaryInterface.class, invocationHandler3);
            vk1VarArr[i] = vk1Var;
        }
        if (sl9.f32521a.mo8199b()) {
            WebMessagePayloadBoundaryInterface webMessagePayloadBoundaryInterface = (WebMessagePayloadBoundaryInterface) hz0.m4774f0(WebMessagePayloadBoundaryInterface.class, webMessageBoundaryInterface.getMessagePayload());
            int type = webMessagePayloadBoundaryInterface.getType();
            if (type != 0) {
                if (type != 1) {
                    js7Var2 = null;
                } else {
                    js7Var = new js7(webMessagePayloadBoundaryInterface.getAsArrayBuffer());
                }
                if (js7Var2 != null) {
                    JsReplyProxyBoundaryInterface jsReplyProxyBoundaryInterface = (JsReplyProxyBoundaryInterface) hz0.m4774f0(JsReplyProxyBoundaryInterface.class, invocationHandler2);
                    n34 n34Var = (n34) jsReplyProxyBoundaryInterface.getOrCreatePeer(new m34(jsReplyProxyBoundaryInterface, (byte) 0));
                    c0867xc = (C0867xc) ((C0161e9) this.f16407j).f7334j;
                    webView.getClass();
                    uri.getClass();
                    n34Var.getClass();
                    z2 = js7Var2.f16746b;
                    if (z2) {
                    }
                    if (z2) {
                        StringBuilder sb = new StringBuilder("Wrong data accessor type detected. ");
                        if (z2) {
                            str = "String";
                        } else if (!z2) {
                            str = "Unknown";
                        } else {
                            str = "ArrayBuffer";
                        }
                        throw new IllegalStateException(ov6.m8187o(sb, str, " expected, but got String"));
                    }
                    str2 = js7Var2.f16745a;
                    if (str2 != null) {
                        String string = uri.toString();
                        string.getClass();
                        c0867xc.mo25g(str2, string, Boolean.valueOf(z));
                        return;
                    }
                    return;
                }
            }
            js7Var = new js7(webMessagePayloadBoundaryInterface.getAsString());
        } else {
            js7Var = new js7(webMessageBoundaryInterface.getData());
        }
        js7Var2 = js7Var;
        if (js7Var2 != null) {
            JsReplyProxyBoundaryInterface jsReplyProxyBoundaryInterface2 = (JsReplyProxyBoundaryInterface) hz0.m4774f0(JsReplyProxyBoundaryInterface.class, invocationHandler2);
            n34 n34Var2 = (n34) jsReplyProxyBoundaryInterface2.getOrCreatePeer(new m34(jsReplyProxyBoundaryInterface2, (byte) 0));
            c0867xc = (C0867xc) ((C0161e9) this.f16407j).f7334j;
            webView.getClass();
            uri.getClass();
            n34Var2.getClass();
            z2 = js7Var2.f16746b;
            if (z2) {
                if (z2) {
                    str2 = js7Var2.f16745a;
                    if (str2 != null) {
                        String string2 = uri.toString();
                        string2.getClass();
                        c0867xc.mo25g(str2, string2, Boolean.valueOf(z));
                        return;
                    }
                    return;
                }
                StringBuilder sb2 = new StringBuilder("Wrong data accessor type detected. ");
                if (z2) {
                    str = "String";
                } else if (!z2) {
                    str = "Unknown";
                } else {
                    str = "ArrayBuffer";
                }
                throw new IllegalStateException(ov6.m8187o(sb2, str, " expected, but got String"));
            }
        }
    }

    public final String toString() {
        switch (this.f16406i) {
            case 23:
                return tc5.m10172o(new StringBuilder("<"), (String) this.f16407j, '>');
            default:
                return super.toString();
        }
    }

    public /* synthetic */ jl9(Object obj, byte b) {
        this.f16406i = b;
        this.f16407j = obj;
    }

    public /* synthetic */ jl9(oz9 oz9Var, fx0 fx0Var) {
        this.f16406i = (byte) 28;
        this.f16407j = fx0Var;
    }

    public jl9(ff7 ff7Var, d65 d65Var) {
        this.f16406i = (byte) 16;
        this.f16407j = ff7Var;
    }

    public jl9(boolean z) {
        this.f16406i = (byte) 3;
        this.f16407j = new AtomicBoolean(z);
    }

    public jl9(AbstractC0591px abstractC0591px) {
        this.f16406i = (byte) 2;
        vk1 vk1Var = new vk1();
        vk1Var.f37208i = new dz3(abstractC0591px);
        this.f16407j = vk1Var;
    }

    public /* synthetic */ jl9(byte b, boolean z) {
        this.f16406i = b;
    }

    public jl9(C0297hy c0297hy) {
        this.f16406i = (byte) 10;
        this.f16407j = new ln2(c0297hy);
    }

    public jl9(f11 f11Var) {
        this.f16406i = (byte) 21;
        b11 b11Var = b11.f1946p;
        c11 c11Var = c11.f3525p;
        this.f16407j = f11Var;
    }

    public jl9(AbstractC0476mt abstractC0476mt, float f, float f2) {
        this.f16406i = (byte) 25;
        int iMo5842b = abstractC0476mt.mo5842b();
        bx2[] bx2VarArr = new bx2[iMo5842b];
        for (int i = 0; i < iMo5842b; i++) {
            bx2VarArr[i] = new bx2(f, f2, abstractC0476mt.mo4703a(i));
        }
        this.f16407j = bx2VarArr;
    }
}

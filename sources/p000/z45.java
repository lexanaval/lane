package p000;

import android.graphics.Bitmap;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class z45 implements Runnable {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f42846i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ Object f42847j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ Object f42848k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ Object f42849l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ Object f42850m;

    public /* synthetic */ z45(g55 g55Var, q55 q55Var, String str, Bundle bundle, l25 l25Var) {
        this.f42846i = (byte) 0;
        this.f42847j = g55Var;
        this.f42848k = str;
        this.f42849l = bundle;
        this.f42850m = l25Var;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:123:0x0245  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        Bitmap bitmap;
        Bundle bundle;
        Bundle bundle2;
        Bundle bundle3;
        CharSequence charSequence;
        Bitmap bitmap2 = null;
        int i = 0;
        switch (this.f42846i) {
            case 0:
                g55 g55Var = (g55) this.f42847j;
                g55Var.f10526e.execute(new RunnableC0065bo(g55Var, (l25) this.f42850m, (String) this.f42848k, (Bundle) this.f42849l));
                return;
            case 1:
                g55 g55Var2 = (g55) this.f42847j;
                p25 p25Var = (p25) this.f42848k;
                f55 f55Var = (f55) this.f42849l;
                q55 q55Var = (q55) this.f42850m;
                try {
                    l25 l25Var = (l25) p25Var.get(0L, TimeUnit.MILLISECONDS);
                    if (g55Var2.m3937e(q55Var)) {
                        f55Var.f8845a.m7822l(f55Var.f8846b, false);
                    }
                    l25Var.mo1084p(f55Var);
                    return;
                } catch (InterruptedException | CancellationException | ExecutionException | TimeoutException unused) {
                    g55Var2.f10522a.m7823m(q55Var);
                    return;
                }
            case 2:
                n65 n65Var = (n65) this.f42847j;
                zn7 zn7Var = (zn7) this.f42848k;
                try {
                    zn7Var.m13074l(n65Var.m7426c((o55) this.f42849l, (C0161e9) this.f42850m));
                    return;
                } catch (RuntimeException e) {
                    zn7Var.m10001k(e);
                    return;
                }
            case 3:
                dt2 dt2Var = (dt2) this.f42847j;
                AtomicInteger atomicInteger = (AtomicInteger) this.f42848k;
                ArrayList arrayList = (ArrayList) this.f42849l;
                ArrayList arrayList2 = (ArrayList) this.f42850m;
                if (atomicInteger.incrementAndGet() == arrayList.size()) {
                    ArrayList arrayList3 = new ArrayList();
                    int i2 = 0;
                    while (i2 < arrayList2.size()) {
                        up4 up4Var = (up4) arrayList2.get(i2);
                        if (up4Var != null) {
                            try {
                                bitmap = (Bitmap) AbstractC0021ak.m347p(up4Var);
                            } catch (CancellationException | ExecutionException e2) {
                                synchronized (C0863x8.f39932k) {
                                    Log.d("MediaSessionLegacyStub", C0863x8.m11964k("Failed to get bitmap", e2));
                                    break;
                                }
                                bitmap = bitmap2;
                            }
                        } else {
                            bitmap = bitmap2;
                        }
                        s45 s45Var = (s45) arrayList.get(i2);
                        int i3 = mj4.f22315a;
                        String str = s45Var.f31564a.equals("") ? bitmap2 : s45Var.f31564a;
                        w45 w45Var = s45Var.f31567d;
                        Bitmap bitmap3 = bitmap != null ? bitmap : bitmap2;
                        Bundle bundle4 = w45Var.f38161K;
                        CharSequence charSequence2 = w45Var.f38163a;
                        CharSequence charSequence3 = w45Var.f38169g;
                        CharSequence charSequence4 = w45Var.f38168f;
                        ms3 ms3Var = w45Var.f38162L;
                        Integer num = w45Var.f38160J;
                        int i4 = i;
                        Integer num2 = w45Var.f38179q;
                        if (bundle4 != null) {
                            bundle4 = new Bundle(bundle4);
                        }
                        Bundle bundle5 = bundle4;
                        int i5 = (num2 == null || num2.intValue() == -1) ? i4 : 1;
                        int i6 = num != null ? 1 : i4;
                        if (i5 == 0 && i6 == 0) {
                            bundle = bundle5;
                        } else {
                            if (bundle5 == null) {
                                bundle5 = new Bundle();
                            }
                            Bundle bundle6 = bundle5;
                            if (i5 != 0) {
                                num2.getClass();
                                bundle6.putLong("android.media.extra.BT_FOLDER_TYPE", mj4.m7198a(num2.intValue()));
                            }
                            if (i6 != 0) {
                                num.getClass();
                                bundle6.putLong("androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT", num.intValue());
                            }
                            bundle = bundle6;
                        }
                        if (!ms3Var.isEmpty()) {
                            if (bundle == null) {
                                bundle = new Bundle();
                            }
                            bundle.putStringArrayList("androidx.media.utils.extras.CUSTOM_BROWSER_ACTION_ID_LIST", new ArrayList<>(ms3Var));
                        }
                        CharSequence charSequence5 = w45Var.f38167e;
                        if (charSequence5 != null) {
                            if (bundle == null) {
                                bundle = new Bundle();
                            }
                            bundle.putCharSequence("androidx.media3.mediadescriptioncompat.title", charSequence2);
                            bundle3 = bundle;
                        } else {
                            int i7 = 3;
                            CharSequence[] charSequenceArr = new CharSequence[3];
                            int i8 = i4;
                            int i9 = i8;
                            while (true) {
                                int i10 = 2;
                                if (i8 < i7) {
                                    String[] strArr = y45.f41293l;
                                    bundle2 = bundle;
                                    if (i9 < strArr.length) {
                                        int i11 = i9 + 1;
                                        String str2 = strArr[i9];
                                        str2.getClass();
                                        switch (str2.hashCode()) {
                                            case -1853648227:
                                                if (!str2.equals("android.media.metadata.ARTIST")) {
                                                    i10 = -1;
                                                } else {
                                                    i10 = i4;
                                                }
                                                break;
                                            case -1224124471:
                                                if (!str2.equals("android.media.metadata.WRITER")) {
                                                    i10 = -1;
                                                } else {
                                                    i10 = 1;
                                                }
                                                break;
                                            case 194702059:
                                                if (!str2.equals("android.media.metadata.DISPLAY_SUBTITLE")) {
                                                    i10 = -1;
                                                }
                                                break;
                                            case 1058837545:
                                                if (!str2.equals("android.media.metadata.DISPLAY_DESCRIPTION")) {
                                                    i10 = -1;
                                                } else {
                                                    i10 = 3;
                                                }
                                                break;
                                            case 1684534006:
                                                if (!str2.equals("android.media.metadata.COMPOSER")) {
                                                    i10 = -1;
                                                } else {
                                                    i10 = 4;
                                                }
                                                break;
                                            case 1879671865:
                                                if (!str2.equals("android.media.metadata.ALBUM")) {
                                                    i10 = -1;
                                                } else {
                                                    i10 = 5;
                                                }
                                                break;
                                            case 1897146402:
                                                if (!str2.equals("android.media.metadata.TITLE")) {
                                                    i10 = -1;
                                                } else {
                                                    i10 = 6;
                                                }
                                                break;
                                            case 1965214221:
                                                if (!str2.equals("android.media.metadata.ALBUM_ARTIST")) {
                                                    i10 = -1;
                                                } else {
                                                    i10 = 7;
                                                }
                                                break;
                                            default:
                                                i10 = -1;
                                                break;
                                        }
                                        switch (i10) {
                                            case 0:
                                                charSequence = w45Var.f38164b;
                                                break;
                                            case 1:
                                                charSequence = w45Var.f38151A;
                                                break;
                                            case 2:
                                                charSequence = charSequence4;
                                                break;
                                            case 3:
                                                charSequence = charSequence3;
                                                break;
                                            case 4:
                                                charSequence = w45Var.f38152B;
                                                break;
                                            case pv6.STRING_FIELD_NUMBER /* 5 */:
                                                charSequence = w45Var.f38165c;
                                                break;
                                            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                                                charSequence = charSequence2;
                                                break;
                                            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                                                charSequence = w45Var.f38166d;
                                                break;
                                            default:
                                                charSequence = null;
                                                break;
                                        }
                                        if (!TextUtils.isEmpty(charSequence)) {
                                            charSequenceArr[i8] = charSequence;
                                            i8++;
                                        }
                                        i9 = i11;
                                        bundle = bundle2;
                                        i7 = 3;
                                    }
                                } else {
                                    bundle2 = bundle;
                                }
                            }
                            charSequence5 = charSequenceArr[i4];
                            charSequence4 = charSequenceArr[1];
                            charSequence3 = charSequenceArr[2];
                            bundle3 = bundle2;
                        }
                        arrayList3.add(new a65(null, new e45(str, charSequence5, charSequence4, charSequence3, bitmap3, w45Var.f38176n, bundle3, s45Var.f31569f.f24823a), i2 == -1 ? -1L : i2));
                        i2++;
                        bitmap2 = null;
                        i = i4;
                        break;
                    }
                    ((h75) dt2Var.f6673m).f12316o.m2246A(arrayList3);
                    return;
                }
                return;
            case 4:
                p75 p75Var = (p75) this.f42847j;
                o55 o55Var = (o55) this.f42848k;
                AtomicReference atomicReference = (AtomicReference) this.f42849l;
                yj1 yj1Var = (yj1) this.f42850m;
                up4 up4VarM7436o = p75Var.f26916r.m7436o(o55Var);
                up4VarM7436o.mo2098a(new a93(up4VarM7436o, new ep3(atomicReference, yj1Var, (byte) 17), (byte) 0), y82.f41511i);
                return;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                p75 p75Var2 = (p75) this.f42847j;
                i75 i75Var = (i75) this.f42848k;
                o55 o55Var2 = (o55) this.f42849l;
                m55 m55Var = (m55) this.f42850m;
                if (p75Var2.f26916r.m7434l()) {
                    return;
                }
                p75Var2.f26917s.m7911f(i75Var, o55Var2, m55Var.f20914b, m55Var.f20915c);
                return;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                n65 n65Var2 = (n65) this.f42847j;
                r68 r68Var = (r68) this.f42848k;
                tl1 tl1Var = (tl1) this.f42849l;
                up4 up4Var2 = (up4) this.f42850m;
                if (n65Var2.m7434l()) {
                    r68Var.m10853k(null);
                    return;
                }
                try {
                    tl1Var.accept(up4Var2);
                    r68Var.m10853k(null);
                    return;
                } catch (Throwable th) {
                    r68Var.m10854l(th);
                    return;
                }
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                n65 n65Var3 = (n65) this.f42847j;
                l85 l85Var = (l85) this.f42848k;
                o55 o55Var3 = (o55) this.f42849l;
                List list = (List) this.f42850m;
                if (n65Var3.m7434l()) {
                    return;
                }
                n65Var3.m7445x();
                l85Var.mo6591b(n65Var3.f23357t, o55Var3, list);
                return;
            default:
                q85 q85Var = (q85) this.f42847j;
                n65 n65Var4 = (n65) this.f42848k;
                o55 o55Var4 = (o55) this.f42849l;
                xp3 xp3Var = (xp3) this.f42850m;
                if (n65Var4.m7434l()) {
                    q85Var.f28502f.remove(o55Var4);
                    s05.m9514m(xp3Var);
                    return;
                } else {
                    up4 up4VarM7436o2 = n65Var4.m7436o(o55Var4);
                    up4VarM7436o2.mo2098a(new a93(up4VarM7436o2, new s58(q85Var, o55Var4, n65Var4, xp3Var), (byte) 0), new ExecutorC0060bj(q85Var, (byte) 6));
                    return;
                }
        }
    }

    public /* synthetic */ z45(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.f42846i = b;
        this.f42847j = obj;
        this.f42848k = obj2;
        this.f42849l = obj3;
        this.f42850m = obj4;
    }
}

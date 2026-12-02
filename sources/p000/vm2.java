package p000;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.Spanned;
import android.view.inputmethod.EditorInfo;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class vm2 {

    /* JADX INFO: renamed from: j */
    public static final Object f37267j = new Object();

    /* JADX INFO: renamed from: k */
    public static volatile vm2 f37268k;

    /* JADX INFO: renamed from: a */
    public final ReentrantReadWriteLock f37269a;

    /* JADX INFO: renamed from: b */
    public final p00 f37270b;

    /* JADX INFO: renamed from: c */
    public volatile byte f37271c;

    /* JADX INFO: renamed from: d */
    public final Handler f37272d;

    /* JADX INFO: renamed from: e */
    public final rm2 f37273e;

    /* JADX INFO: renamed from: f */
    public final um2 f37274f;

    /* JADX INFO: renamed from: g */
    public final C0958zt f37275g;

    /* JADX INFO: renamed from: h */
    public final boolean f37276h;

    /* JADX INFO: renamed from: i */
    public final p02 f37277i;

    public vm2(w03 w03Var) {
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        this.f37269a = reentrantReadWriteLock;
        this.f37271c = (byte) 3;
        um2 um2Var = w03Var.f37894a;
        this.f37274f = um2Var;
        boolean z = w03Var.f37895b;
        this.f37276h = z;
        this.f37277i = w03Var.f37896c;
        this.f37272d = new Handler(Looper.getMainLooper());
        this.f37270b = new p00(0);
        this.f37275g = new C0958zt((byte) 12);
        rm2 rm2Var = new rm2(this);
        this.f37273e = rm2Var;
        reentrantReadWriteLock.writeLock().lock();
        if (!z) {
            try {
                this.f37271c = (byte) 0;
            } catch (Throwable th) {
                this.f37269a.writeLock().unlock();
                throw th;
            }
        }
        reentrantReadWriteLock.writeLock().unlock();
        if (m11071c() == 0) {
            try {
                um2Var.mo5727a(new qm2(rm2Var));
            } catch (Throwable th2) {
                m11073f(th2);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static vm2 m11068a() {
        vm2 vm2Var;
        synchronized (f37267j) {
            vm2Var = f37268k;
            bv4.m1344l("EmojiCompat is not initialized.\n\nYou must initialize EmojiCompat prior to referencing the EmojiCompat instance.\n\nThe most likely cause of this error is disabling the EmojiCompatInitializer\neither explicitly in AndroidManifest.xml, or by including\nandroidx.emoji2:emoji2-bundled.\n\nAutomatic initialization is typically performed by EmojiCompatInitializer. If\nyou are not expecting to initialize EmojiCompat manually in your application,\nplease check to ensure it has not been removed from your APK's manifest. You can\ndo this in Android Studio using Build > Analyze APK.\n\nIn the APK Analyzer, ensure that the startup entry for\nEmojiCompatInitializer and InitializationProvider is present in\n AndroidManifest.xml. If it is missing or contains tools:node=\"remove\", and you\nintend to use automatic configuration, verify:\n\n  1. Your application does not include emoji2-bundled\n  2. All modules do not contain an exclusion manifest rule for\n     EmojiCompatInitializer or InitializationProvider. For more information\n     about manifest exclusions see the documentation for the androidx startup\n     library.\n\nIf you intend to use emoji2-bundled, please call EmojiCompat.init. You can\nlearn more in the documentation for BundledEmojiCompatConfig.\n\nIf you intended to perform manual configuration, it is recommended that you call\nEmojiCompat.init immediately on application startup.\n\nIf you still cannot resolve this issue, please open a bug with your specific\nconfiguration to help improve error message.", vm2Var != null);
        }
        return vm2Var;
    }

    /* JADX INFO: renamed from: d */
    public static boolean m11069d() {
        return f37268k != null;
    }

    /* JADX INFO: renamed from: b */
    public final int m11070b(CharSequence charSequence, int i) {
        bv4.m1344l("Not initialized yet", m11071c() == 1);
        bv4.m1343k(charSequence, "charSequence cannot be null");
        oa1 oa1Var = this.f37273e.f30735b;
        oa1Var.getClass();
        if (i < 0 || i >= charSequence.length()) {
            return -1;
        }
        if (charSequence instanceof Spanned) {
            Spanned spanned = (Spanned) charSequence;
            z99[] z99VarArr = (z99[]) spanned.getSpans(i, i + 1, z99.class);
            if (z99VarArr.length > 0) {
                return spanned.getSpanStart(z99VarArr[0]);
            }
        }
        return ((gn2) oa1Var.m7897N(charSequence, Math.max(0, i - 16), Math.min(charSequence.length(), i + 16), Integer.MAX_VALUE, true, new gn2(i))).f11510j;
    }

    /* JADX INFO: renamed from: c */
    public final int m11071c() {
        this.f37269a.readLock().lock();
        try {
            return this.f37271c;
        } finally {
            this.f37269a.readLock().unlock();
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m11072e() {
        bv4.m1344l("Set metadataLoadStrategy to LOAD_STRATEGY_MANUAL to execute manual loading", this.f37276h);
        if (m11071c() == 1) {
            return;
        }
        this.f37269a.writeLock().lock();
        try {
            if (this.f37271c == 0) {
                this.f37269a.writeLock().unlock();
                return;
            }
            this.f37271c = (byte) 0;
            this.f37269a.writeLock().unlock();
            rm2 rm2Var = this.f37273e;
            vm2 vm2Var = rm2Var.f30734a;
            try {
                vm2Var.f37274f.mo5727a(new qm2(rm2Var));
            } catch (Throwable th) {
                vm2Var.m11073f(th);
            }
        } catch (Throwable th2) {
            this.f37269a.writeLock().unlock();
            throw th2;
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m11073f(Throwable th) {
        ArrayList arrayList = new ArrayList();
        this.f37269a.writeLock().lock();
        try {
            this.f37271c = (byte) 2;
            arrayList.addAll(this.f37270b);
            this.f37270b.clear();
            this.f37269a.writeLock().unlock();
            this.f37272d.post(new tm2(arrayList, this.f37271c, th));
        } catch (Throwable th2) {
            this.f37269a.writeLock().unlock();
            throw th2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:103:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:50:0x0094 A[Catch: all -> 0x00b2, TryCatch #1 {all -> 0x00b2, blocks: (B:36:0x005a, B:44:0x0084, B:46:0x008e, B:48:0x0091, B:50:0x0094, B:52:0x00a4, B:53:0x00a7, B:40:0x0067, B:42:0x0074), top: B:96:0x004d }] */
    /* JADX WARN: Code duplicated, block: B:52:0x00a4 A[Catch: all -> 0x00b2, TryCatch #1 {all -> 0x00b2, blocks: (B:36:0x005a, B:44:0x0084, B:46:0x008e, B:48:0x0091, B:50:0x0094, B:52:0x00a4, B:53:0x00a7, B:40:0x0067, B:42:0x0074), top: B:96:0x004d }] */
    /* JADX WARN: Code duplicated, block: B:73:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:80:0x00f7  */
    /* JADX INFO: renamed from: g */
    public final CharSequence m11074g(int i, int i2, int i3, CharSequence charSequence) throws Throwable {
        Throwable th;
        CharSequence charSequence2;
        int i4;
        int i5;
        z99[] z99VarArr;
        int spanStart;
        bv4.m1344l("Not initialized yet", m11071c() == 1);
        mc9 mc9Var = null;
        if (i < 0) {
            fr2.m3618q("start cannot be negative");
            return null;
        }
        if (i2 < 0) {
            fr2.m3618q("end cannot be negative");
            return null;
        }
        if (!(i <= i2)) {
            fr2.m3618q("start should be <= than end");
            return null;
        }
        if (charSequence == null) {
            return null;
        }
        if (!(i <= charSequence.length())) {
            fr2.m3618q("start should be < than charSequence length");
            return null;
        }
        if (!(i2 <= charSequence.length())) {
            fr2.m3618q("end should be < than charSequence length");
            return null;
        }
        if (charSequence.length() == 0 || i == i2) {
            return charSequence;
        }
        boolean z = i3 == 1;
        oa1 oa1Var = this.f37273e.f30735b;
        oa1Var.getClass();
        boolean z2 = charSequence instanceof if8;
        try {
            if (!z2) {
                try {
                    if (!(charSequence instanceof Spannable)) {
                        if ((charSequence instanceof Spanned) && ((Spanned) charSequence).nextSpanTransition(i - 1, i2 + 1, z99.class) <= i2) {
                            mc9Var = new mc9();
                            mc9Var.f22014i = false;
                            mc9Var.f22015j = new SpannableString(charSequence);
                        }
                    }
                    if (mc9Var != null && (z99VarArr = (z99[]) mc9Var.f22015j.getSpans(i, i2, z99.class)) != null && z99VarArr.length > 0) {
                        for (z99 z99Var : z99VarArr) {
                            spanStart = mc9Var.f22015j.getSpanStart(z99Var);
                            int spanEnd = mc9Var.f22015j.getSpanEnd(z99Var);
                            if (spanStart != i2) {
                                mc9Var.removeSpan(z99Var);
                            }
                            i = Math.min(spanStart, i);
                            i2 = Math.max(spanEnd, i2);
                        }
                    }
                    i4 = i;
                    i5 = i2;
                    if (i4 != i5 || i4 >= charSequence.length()) {
                        charSequence2 = charSequence;
                        if (!z2) {
                            return charSequence2;
                        }
                    } else {
                        charSequence2 = charSequence;
                        try {
                            mc9 mc9Var2 = (mc9) oa1Var.m7897N(charSequence2, i4, i5, Integer.MAX_VALUE, z, new d65(mc9Var, (C0958zt) oa1Var.f25076j, (byte) 10));
                            if (mc9Var2 != null) {
                                Spannable spannable = mc9Var2.f22015j;
                                if (z2) {
                                    ((if8) charSequence2).m5052b();
                                }
                                return spannable;
                            }
                            if (!z2) {
                                return charSequence2;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            th = th;
                            if (z2) {
                                throw th;
                            }
                            ((if8) charSequence2).m5052b();
                            throw th;
                        }
                    }
                    ((if8) charSequence2).m5052b();
                    return charSequence2;
                } catch (Throwable th3) {
                    th = th3;
                    charSequence2 = charSequence;
                    th = th;
                    if (z2) {
                        throw th;
                    }
                    ((if8) charSequence2).m5052b();
                    throw th;
                }
            }
            ((if8) charSequence).m5051a();
            mc9Var = new mc9((Spannable) charSequence);
            if (mc9Var != null) {
                while (i < r2) {
                    spanStart = mc9Var.f22015j.getSpanStart(z99Var);
                    int spanEnd2 = mc9Var.f22015j.getSpanEnd(z99Var);
                    if (spanStart != i2) {
                        mc9Var.removeSpan(z99Var);
                    }
                    i = Math.min(spanStart, i);
                    i2 = Math.max(spanEnd2, i2);
                }
            }
            i4 = i;
            i5 = i2;
            if (i4 != i5) {
                charSequence2 = charSequence;
                if (!z2) {
                    return charSequence2;
                }
            } else {
                charSequence2 = charSequence;
                if (!z2) {
                    return charSequence2;
                }
            }
            ((if8) charSequence2).m5052b();
            return charSequence2;
        } catch (Throwable th4) {
            th = th4;
            charSequence2 = charSequence;
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m11075h(sm2 sm2Var) {
        bv4.m1343k(sm2Var, "initCallback cannot be null");
        this.f37269a.writeLock().lock();
        try {
            if (this.f37271c == 1 || this.f37271c == 2) {
                this.f37272d.post(new tm2(Arrays.asList(sm2Var), this.f37271c, null));
            } else {
                this.f37270b.add(sm2Var);
            }
        } finally {
            this.f37269a.writeLock().unlock();
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m11076i(EditorInfo editorInfo) {
        if (m11071c() != 1 || editorInfo == null) {
            return;
        }
        if (editorInfo.extras == null) {
            editorInfo.extras = new Bundle();
        }
        rm2 rm2Var = this.f37273e;
        rm2Var.getClass();
        Bundle bundle = editorInfo.extras;
        ja5 ja5Var = (ja5) rm2Var.f30736c.f31635j;
        int iM3227a = ja5Var.m3227a(4);
        bundle.putInt("android.support.text.emoji.emojiCompat_metadataVersion", iM3227a != 0 ? ((ByteBuffer) ja5Var.f8666l).getInt(iM3227a + ja5Var.f8663i) : 0);
        editorInfo.extras.putBoolean("android.support.text.emoji.emojiCompat_replaceAll", false);
    }
}

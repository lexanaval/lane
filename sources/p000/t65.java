package p000;

import android.graphics.Bitmap;
import android.os.Bundle;
import android.text.TextUtils;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class t65 implements g75 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ h75 f33435a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ e45 f33436b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f33437c;

    public /* synthetic */ t65(h75 h75Var, e45 e45Var, int i) {
        this.f33435a = h75Var;
        this.f33436b = e45Var;
        this.f33437c = i;
    }

    /* JADX WARN: Code duplicated, block: B:57:0x00e8  */
    @Override // p000.g75
    /* JADX INFO: renamed from: a */
    public final void mo195a(o55 o55Var) {
        byte[] bArr;
        e45 e45Var = this.f33436b;
        if (TextUtils.isEmpty(e45Var.f7104i)) {
            C0863x8.m11952a0("MediaSessionLegacyStub", "onAddQueueItem(): Media ID shouldn't be empty");
            return;
        }
        int i = mj4.f22315a;
        String str = e45Var.f7104i;
        g45 g45Var = new g45();
        js3 js3Var = ms3.f22705j;
        fl7 fl7Var = fl7.f9570m;
        List list = Collections.EMPTY_LIST;
        js3 js3Var2 = ms3.f22705j;
        fl7 fl7Var2 = fl7.f9570m;
        l45 l45Var = new l45();
        o45 o45Var = o45.f24819d;
        if (str == null) {
            str = "";
        }
        String str2 = str;
        byte b = 1;
        j05 j05Var = new j05(b, false);
        j05Var.f15462j = e45Var.f7112q;
        o45 o45Var2 = new o45(j05Var);
        CharSequence charSequence = e45Var.f7105j;
        v45 v45Var = new v45();
        v45Var.f36544f = e45Var.f7106k;
        v45Var.f36545g = e45Var.f7107l;
        v45Var.f36552n = e45Var.f7110o;
        v45Var.f36547i = mj4.m7200c(null);
        Bitmap bitmap = e45Var.f7108m;
        if (bitmap == null) {
            bArr = null;
        } else {
            if (e45Var.f7109n == null) {
                try {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    try {
                        bitmap.compress(Bitmap.CompressFormat.PNG, 0, byteArrayOutputStream);
                        e45Var.f7109n = byteArrayOutputStream.toByteArray();
                        byteArrayOutputStream.close();
                    } catch (Throwable th) {
                        try {
                            byteArrayOutputStream.close();
                            throw th;
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                            throw th;
                        }
                    }
                } catch (IOException e) {
                    C0863x8.m11954b0("MediaDescriptionCompat", "Failed to compress MediaDescriptionCompat artwork", e);
                }
            }
            bArr = e45Var.f7109n;
        }
        if (bArr != null) {
            v45Var.m10950a(bArr, 3);
        }
        Bundle bundle = e45Var.f7111p;
        Bundle bundle2 = bundle != null ? new Bundle(bundle) : null;
        byte b2 = 5;
        if (bundle2 != null && bundle2.containsKey("android.media.extra.BT_FOLDER_TYPE")) {
            long j = bundle2.getLong("android.media.extra.BT_FOLDER_TYPE");
            if (j == 0) {
                b = 0;
            } else if (j != 1) {
                if (j == 2) {
                    b = 2;
                } else if (j == 3) {
                    b = 3;
                } else if (j == 4) {
                    b = 4;
                } else if (j == 5) {
                    b = 5;
                } else if (j == 6) {
                    b = 6;
                } else {
                    b = 0;
                }
            }
            v45Var.f36555q = Integer.valueOf(b);
            bundle2.remove("android.media.extra.BT_FOLDER_TYPE");
        }
        v45Var.f36556r = Boolean.FALSE;
        if (bundle2 != null && bundle2.containsKey("androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT")) {
            v45Var.f36536I = Integer.valueOf((int) bundle2.getLong("androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT"));
            bundle2.remove("androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT");
        }
        if (bundle2 != null && bundle2.containsKey("androidx.media.utils.extras.CUSTOM_BROWSER_ACTION_ID_LIST")) {
            ArrayList<String> stringArrayList = bundle2.getStringArrayList("androidx.media.utils.extras.CUSTOM_BROWSER_ACTION_ID_LIST");
            stringArrayList.getClass();
            v45Var.f36538K = ms3.m7321k(ms3.m7321k(stringArrayList));
        }
        if (bundle2 == null || !bundle2.containsKey("androidx.media3.mediadescriptioncompat.title")) {
            v45Var.f36539a = charSequence;
        } else {
            v45Var.f36539a = bundle2.getCharSequence("androidx.media3.mediadescriptioncompat.title");
            v45Var.f36543e = charSequence;
            bundle2.remove("androidx.media3.mediadescriptioncompat.title");
        }
        if (bundle2 != null && !bundle2.isEmpty()) {
            v45Var.f36537J = bundle2;
        }
        v45Var.f36557s = Boolean.TRUE;
        s45 s45Var = new s45(str2, new i45(g45Var), null, new m45(l45Var), new w45(v45Var), o45Var2);
        h75 h75Var = this.f33435a;
        up4 up4VarM7435n = h75Var.f12310i.m7435n(o55Var, ms3.m7323n(s45Var));
        up4VarM7435n.mo2098a(new a93(up4VarM7435n, new C0950zl(h75Var, o55Var, this.f33437c), 0 == true ? 1 : 0), new ExecutorC0060bj(h75Var, b2));
    }
}

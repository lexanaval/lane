package p000;

import android.util.SparseBooleanArray;
import com.google.android.gms.auth.api.signin.internal.SignInHubActivity;
import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public class xa1 implements hp5 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f40002i;

    /* JADX INFO: renamed from: j */
    public boolean f40003j;

    /* JADX INFO: renamed from: k */
    public Object f40004k;

    public xa1(byte b) {
        this.f40002i = b;
        switch (b) {
            case 3:
                this.f40003j = true;
                this.f40004k = Collections.singletonList(null);
                break;
            case 4:
            default:
                this.f40004k = new SparseBooleanArray();
                break;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                break;
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m11993a(int i) {
        du4.m2560t(!this.f40003j);
        ((SparseBooleanArray) this.f40004k).append(i, true);
    }

    /* JADX INFO: renamed from: b */
    public final void m11994b(mw2 mw2Var) {
        for (int i = 0; i < mw2Var.f22858a.size(); i++) {
            m11993a(mw2Var.m7341b(i));
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m11995c(int... iArr) {
        for (int i : iArr) {
            m11993a(i);
        }
    }

    /* JADX INFO: renamed from: d */
    public final mw2 m11996d() {
        du4.m2560t(!this.f40003j);
        this.f40003j = true;
        return new mw2((SparseBooleanArray) this.f40004k);
    }

    /* JADX INFO: renamed from: e */
    public final void m11997e() {
        this.f40003j = false;
    }

    /* JADX INFO: renamed from: f */
    public void mo11528f(byte b) {
        ((tf1) this.f40004k).m10295z(String.valueOf(b));
    }

    @Override // p000.hp5
    /* JADX INFO: renamed from: g */
    public final void mo801g(Object obj) {
        this.f40003j = true;
        SignInHubActivity signInHubActivity = (SignInHubActivity) ((ct7) this.f40004k).f5083j;
        signInHubActivity.setResult(signInHubActivity.f4780K, signInHubActivity.f4781L);
        signInHubActivity.finish();
    }

    /* JADX INFO: renamed from: h */
    public final void m11998h(char c) {
        tf1 tf1Var = (tf1) this.f40004k;
        tf1Var.m10282k(tf1Var.f33880j, 1);
        char[] cArr = (char[]) tf1Var.f33881k;
        int i = tf1Var.f33880j;
        tf1Var.f33880j = i + 1;
        cArr[i] = c;
    }

    /* JADX INFO: renamed from: i */
    public void mo11529i(int i) {
        ((tf1) this.f40004k).m10295z(String.valueOf(i));
    }

    /* JADX INFO: renamed from: j */
    public void mo11530j(long j) {
        ((tf1) this.f40004k).m10295z(String.valueOf(j));
    }

    /* JADX INFO: renamed from: k */
    public void mo11531k(short s) {
        ((tf1) this.f40004k).m10295z(String.valueOf(s));
    }

    /* JADX INFO: renamed from: l */
    public void mo11033l(String str) {
        byte b;
        str.getClass();
        tf1 tf1Var = (tf1) this.f40004k;
        tf1Var.m10282k(tf1Var.f33880j, str.length() + 2);
        char[] cArr = (char[]) tf1Var.f33881k;
        int i = tf1Var.f33880j;
        int i2 = i + 1;
        cArr[i] = '\"';
        int length = str.length();
        str.getChars(0, length, cArr, i2);
        int i3 = length + i2;
        int i4 = i2;
        while (i4 < i3) {
            char c = cArr[i4];
            byte[] bArr = bl8.f2921b;
            if (c < bArr.length && bArr[c] != 0) {
                int length2 = str.length();
                for (int i5 = i4 - i2; i5 < length2; i5++) {
                    tf1Var.m10282k(i4, 2);
                    char cCharAt = str.charAt(i5);
                    byte[] bArr2 = bl8.f2921b;
                    if (cCharAt >= bArr2.length || (b = bArr2[cCharAt]) == 0) {
                        int i6 = i4 + 1;
                        ((char[]) tf1Var.f33881k)[i4] = cCharAt;
                        i4 = i6;
                    } else if (b == 1) {
                        String str2 = bl8.f2920a[cCharAt];
                        str2.getClass();
                        tf1Var.m10282k(i4, str2.length());
                        str2.getChars(0, str2.length(), (char[]) tf1Var.f33881k, i4);
                        int length3 = str2.length() + i4;
                        tf1Var.f33880j = length3;
                        i4 = length3;
                    } else {
                        char[] cArr2 = (char[]) tf1Var.f33881k;
                        cArr2[i4] = '\\';
                        cArr2[i4 + 1] = (char) b;
                        i4 += 2;
                        tf1Var.f33880j = i4;
                    }
                }
                tf1Var.m10282k(i4, 1);
                ((char[]) tf1Var.f33881k)[i4] = '\"';
                tf1Var.f33880j = i4 + 1;
                return;
            }
            i4++;
        }
        cArr[i3] = '\"';
        tf1Var.f33880j = i3 + 1;
    }

    public final String toString() {
        switch (this.f40002i) {
            case 4:
                return ((ct7) this.f40004k).toString();
            default:
                return super.toString();
        }
    }

    /* JADX INFO: renamed from: m */
    public final void m11999m() {
    }

    /* JADX INFO: renamed from: n */
    public final void m12000n() {
    }

    public xa1(tf1 tf1Var) {
        this.f40002i = (byte) 1;
        this.f40004k = tf1Var;
        this.f40003j = true;
    }

    public xa1(pv8 pv8Var, boolean z) {
        this.f40002i = (byte) 6;
        this.f40004k = pv8Var;
        this.f40003j = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public xa1(s89 s89Var, int i) {
        this.f40002i = (byte) 7;
        this.f40004k = s89Var;
        this.f40003j = i;
    }

    public xa1(va1 va1Var) {
        this.f40002i = (byte) 0;
        this.f40004k = va1Var;
    }

    public xa1(sz9 sz9Var, ct7 ct7Var) {
        this.f40002i = (byte) 4;
        this.f40003j = false;
        this.f40004k = ct7Var;
    }

    public xa1(ArrayList arrayList) {
        this.f40002i = (byte) 3;
        this.f40003j = false;
        this.f40004k = arrayList;
    }
}

package p000;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class jf0 {

    /* JADX INFO: renamed from: a */
    public final String f16139a;

    /* JADX INFO: renamed from: b */
    public final Integer f16140b;

    /* JADX INFO: renamed from: c */
    public final do2 f16141c;

    /* JADX INFO: renamed from: d */
    public final long f16142d;

    /* JADX INFO: renamed from: e */
    public final long f16143e;

    /* JADX INFO: renamed from: f */
    public final HashMap f16144f;

    /* JADX INFO: renamed from: g */
    public final Integer f16145g;

    /* JADX INFO: renamed from: h */
    public final String f16146h;

    /* JADX INFO: renamed from: i */
    public final byte[] f16147i;

    /* JADX INFO: renamed from: j */
    public final byte[] f16148j;

    /* JADX INFO: renamed from: k */
    public final ArrayList f16149k;

    /* JADX INFO: renamed from: l */
    public final String f16150l;

    public jf0(String str, Integer num, do2 do2Var, long j, long j2, HashMap map, Integer num2, String str2, byte[] bArr, byte[] bArr2, ArrayList arrayList, String str3) {
        this.f16139a = str;
        this.f16140b = num;
        this.f16141c = do2Var;
        this.f16142d = j;
        this.f16143e = j2;
        this.f16144f = map;
        this.f16145g = num2;
        this.f16146h = str2;
        this.f16147i = bArr;
        this.f16148j = bArr2;
        this.f16149k = arrayList;
        this.f16150l = str3;
    }

    /* JADX INFO: renamed from: a */
    public final String m5683a(String str) {
        String str2 = (String) this.f16144f.get(str);
        return str2 == null ? "" : str2;
    }

    /* JADX INFO: renamed from: b */
    public final int m5684b(String str) {
        String str2 = (String) this.f16144f.get(str);
        if (str2 == null) {
            return 0;
        }
        return Integer.valueOf(str2).intValue();
    }

    /* JADX INFO: renamed from: c */
    public final C0194f5 m5685c() {
        C0194f5 c0194f5 = new C0194f5();
        String str = this.f16139a;
        if (str == null) {
            fr2.m3614m("Null transportName");
            return null;
        }
        c0194f5.f8818a = str;
        c0194f5.f8819b = this.f16140b;
        c0194f5.f8824g = this.f16145g;
        c0194f5.f8825h = this.f16146h;
        c0194f5.f8826i = this.f16147i;
        c0194f5.f8827j = this.f16148j;
        c0194f5.f8828k = this.f16149k;
        c0194f5.f8829l = this.f16150l;
        do2 do2Var = this.f16141c;
        if (do2Var == null) {
            fr2.m3614m("Null encodedPayload");
            return null;
        }
        c0194f5.f8820c = do2Var;
        c0194f5.f8821d = Long.valueOf(this.f16142d);
        c0194f5.f8822e = Long.valueOf(this.f16143e);
        c0194f5.f8823f = new HashMap(this.f16144f);
        return c0194f5;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof jf0)) {
            return false;
        }
        jf0 jf0Var = (jf0) obj;
        if (!this.f16139a.equals(jf0Var.f16139a)) {
            return false;
        }
        Integer num = jf0Var.f16140b;
        Integer num2 = this.f16140b;
        if (num2 == null) {
            if (num != null) {
                return false;
            }
        } else if (!num2.equals(num)) {
            return false;
        }
        if (!this.f16141c.equals(jf0Var.f16141c) || this.f16142d != jf0Var.f16142d || this.f16143e != jf0Var.f16143e || !this.f16144f.equals(jf0Var.f16144f)) {
            return false;
        }
        Integer num3 = jf0Var.f16145g;
        Integer num4 = this.f16145g;
        if (num4 == null) {
            if (num3 != null) {
                return false;
            }
        } else if (!num4.equals(num3)) {
            return false;
        }
        String str = jf0Var.f16146h;
        String str2 = this.f16146h;
        if (str2 == null) {
            if (str != null) {
                return false;
            }
        } else if (!str2.equals(str)) {
            return false;
        }
        if (!Arrays.equals(this.f16147i, jf0Var.f16147i) || !Arrays.equals(this.f16148j, jf0Var.f16148j)) {
            return false;
        }
        ArrayList arrayList = jf0Var.f16149k;
        ArrayList arrayList2 = this.f16149k;
        if (arrayList2 == null) {
            if (arrayList != null) {
                return false;
            }
        } else if (!arrayList2.equals(arrayList)) {
            return false;
        }
        String str3 = jf0Var.f16150l;
        String str4 = this.f16150l;
        if (str4 == null) {
            return str3 == null;
        }
        return str4.equals(str3);
    }

    public final int hashCode() {
        int iHashCode = (this.f16139a.hashCode() ^ 1000003) * 1000003;
        Integer num = this.f16140b;
        int iHashCode2 = (((iHashCode ^ (num == null ? 0 : num.hashCode())) * 1000003) ^ this.f16141c.hashCode()) * 1000003;
        long j = this.f16142d;
        int i = (iHashCode2 ^ ((int) ((j >>> 32) ^ j))) * 1000003;
        long j2 = this.f16143e;
        int iHashCode3 = (((i ^ ((int) ((j2 >>> 32) ^ j2))) * 1000003) ^ this.f16144f.hashCode()) * 1000003;
        Integer num2 = this.f16145g;
        int iHashCode4 = (iHashCode3 ^ (num2 == null ? 0 : num2.hashCode())) * 1000003;
        String str = this.f16146h;
        int iHashCode5 = (((((iHashCode4 ^ (str == null ? 0 : str.hashCode())) * 1000003) ^ Arrays.hashCode(this.f16147i)) * 1000003) ^ Arrays.hashCode(this.f16148j)) * 1000003;
        ArrayList arrayList = this.f16149k;
        int iHashCode6 = (iHashCode5 ^ (arrayList == null ? 0 : arrayList.hashCode())) * 1000003;
        String str2 = this.f16150l;
        return iHashCode6 ^ (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("EventInternal{transportName=");
        sb.append(this.f16139a);
        sb.append(", code=");
        sb.append(this.f16140b);
        sb.append(", encodedPayload=");
        sb.append(this.f16141c);
        sb.append(", eventMillis=");
        sb.append(this.f16142d);
        sb.append(", uptimeMillis=");
        sb.append(this.f16143e);
        sb.append(", autoMetadata=");
        sb.append(this.f16144f);
        sb.append(", productId=");
        sb.append(this.f16145g);
        sb.append(", pseudonymousId=");
        sb.append(this.f16146h);
        sb.append(", experimentIdsClear=");
        sb.append(Arrays.toString(this.f16147i));
        sb.append(", experimentIdsEncrypted=");
        sb.append(Arrays.toString(this.f16148j));
        sb.append(", experimentIdsEncryptedList=");
        sb.append(this.f16149k);
        sb.append(", pseudonymousIdUpdateReceiverClassName=");
        return ov6.m8187o(sb, this.f16150l, "}");
    }
}

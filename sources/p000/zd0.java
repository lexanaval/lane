package p000;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class zd0 extends ce0 {
    public static final Parcelable.Creator<zd0> CREATOR = new kz9((byte) 27);

    /* JADX INFO: renamed from: i */
    public final q2a f43165i;

    /* JADX INFO: renamed from: j */
    public final q2a f43166j;

    /* JADX INFO: renamed from: k */
    public final q2a f43167k;

    /* JADX INFO: renamed from: l */
    public final q2a f43168l;

    /* JADX INFO: renamed from: m */
    public final q2a f43169m;

    public zd0(byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, byte[] bArr5) {
        tt4.m10387m(bArr);
        q2a q2aVarM8633j = q2a.m8633j(bArr.length, bArr);
        tt4.m10387m(bArr2);
        q2a q2aVarM8633j2 = q2a.m8633j(bArr2.length, bArr2);
        tt4.m10387m(bArr3);
        q2a q2aVarM8633j3 = q2a.m8633j(bArr3.length, bArr3);
        tt4.m10387m(bArr4);
        q2a q2aVarM8633j4 = q2a.m8633j(bArr4.length, bArr4);
        q2a q2aVarM8633j5 = bArr5 == null ? null : q2a.m8633j(bArr5.length, bArr5);
        this.f43165i = q2aVarM8633j;
        this.f43166j = q2aVarM8633j2;
        this.f43167k = q2aVarM8633j3;
        this.f43168l = q2aVarM8633j4;
        this.f43169m = q2aVarM8633j5;
    }

    /* JADX INFO: renamed from: b */
    public final JSONObject m12917b() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("clientDataJSON", ds7.m2505x(this.f43166j.m8635k()));
            jSONObject.put("authenticatorData", ds7.m2505x(this.f43167k.m8635k()));
            jSONObject.put("signature", ds7.m2505x(this.f43168l.m8635k()));
            q2a q2aVar = this.f43169m;
            if (q2aVar != null) {
                jSONObject.put("userHandle", ds7.m2505x(q2aVar == null ? null : q2aVar.m8635k()));
            }
            return jSONObject;
        } catch (JSONException e) {
            b85.m943m("Error encoding AuthenticatorAssertionResponse to JSON object", e);
            return null;
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zd0)) {
            return false;
        }
        zd0 zd0Var = (zd0) obj;
        return sd5.m9716B(this.f43165i, zd0Var.f43165i) && sd5.m9716B(this.f43166j, zd0Var.f43166j) && sd5.m9716B(this.f43167k, zd0Var.f43167k) && sd5.m9716B(this.f43168l, zd0Var.f43168l) && sd5.m9716B(this.f43169m, zd0Var.f43169m);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(Arrays.hashCode(new Object[]{this.f43165i})), Integer.valueOf(Arrays.hashCode(new Object[]{this.f43166j})), Integer.valueOf(Arrays.hashCode(new Object[]{this.f43167k})), Integer.valueOf(Arrays.hashCode(new Object[]{this.f43168l})), Integer.valueOf(Arrays.hashCode(new Object[]{this.f43169m}))});
    }

    public final String toString() {
        j05 j05Var = new j05(getClass().getSimpleName(), (byte) 27);
        i2a i2aVar = k2a.f17207d;
        byte[] bArrM8635k = this.f43165i.m8635k();
        j05Var.m5400E(i2aVar.m5981c(bArrM8635k.length, bArrM8635k), "keyHandle");
        byte[] bArrM8635k2 = this.f43166j.m8635k();
        j05Var.m5400E(i2aVar.m5981c(bArrM8635k2.length, bArrM8635k2), "clientDataJSON");
        byte[] bArrM8635k3 = this.f43167k.m8635k();
        j05Var.m5400E(i2aVar.m5981c(bArrM8635k3.length, bArrM8635k3), "authenticatorData");
        byte[] bArrM8635k4 = this.f43168l.m8635k();
        j05Var.m5400E(i2aVar.m5981c(bArrM8635k4.length, bArrM8635k4), "signature");
        q2a q2aVar = this.f43169m;
        byte[] bArrM8635k5 = q2aVar == null ? null : q2aVar.m8635k();
        if (bArrM8635k5 != null) {
            j05Var.m5400E(i2aVar.m5981c(bArrM8635k5.length, bArrM8635k5), "userHandle");
        }
        return j05Var.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM5849E = jt4.m5849E(parcel, 20293);
        jt4.m5876x(parcel, 2, this.f43165i.m8635k());
        jt4.m5876x(parcel, 3, this.f43166j.m8635k());
        jt4.m5876x(parcel, 4, this.f43167k.m8635k());
        jt4.m5876x(parcel, 5, this.f43168l.m8635k());
        q2a q2aVar = this.f43169m;
        jt4.m5876x(parcel, 6, q2aVar == null ? null : q2aVar.m8635k());
        jt4.m5850F(parcel, iM5849E);
    }
}
